package id.dancuk.rewarded

import android.app.Activity
import android.content.pm.ApplicationInfo
import android.os.Bundle
import android.util.Log
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.rewarded.RewardedAd
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback

class MainActivity : Activity() {
    private var rewardedAd: RewardedAd? = null
    private lateinit var status: TextView
    private lateinit var watchButton: Button

    // The Vivo V25e was registered as a test device in the AdMob dashboard.
    // Use the publisher's Rewarded Ad Unit ID; AdMob serves test ads to registered test devices.
    private val rewardedAdUnitId = "ca-app-pub-7115042622358641/8997895210"

    private val isDebugBuild: Boolean
        get() = (applicationInfo.flags and ApplicationInfo.FLAG_DEBUGGABLE) != 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        status = TextView(this).apply {
            text = "Menyiapkan iklan…"
            textSize = 16f
            gravity = Gravity.CENTER
        }
        watchButton = Button(this).apply {
            text = "Memuat iklan…"
            isEnabled = false
            setOnClickListener { loadRewardedAd() }
        }

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            addView(status, LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ))
            addView(watchButton, LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ))

            if (isDebugBuild) {
                addView(Button(this@MainActivity).apply {
                    text = "Periksa iklan (Ad Inspector)"
                    setOnClickListener {
                        MobileAds.openAdInspector(this@MainActivity) { error ->
                            runOnUiThread {
                                status.text = if (error == null) {
                                    "Pemeriksaan iklan selesai."
                                } else {
                                    "Ad Inspector gagal dibuka: $error"
                                }
                            }
                        }
                    }
                }, LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                ))
            }
        }
        setContentView(layout)

        MobileAds.initialize(this) {
            runOnUiThread { loadRewardedAd() }
        }
    }

    private fun loadRewardedAd() {
        watchButton.isEnabled = false
        watchButton.text = "Memuat iklan…"
        status.text = "Memuat iklan Rewarded…"
        RewardedAd.load(
            this,
            rewardedAdUnitId,
            AdRequest.Builder().build(),
            object : RewardedAdLoadCallback() {
                override fun onAdLoaded(ad: RewardedAd) {
                    rewardedAd = ad
                    status.text = "Iklan berhasil dimuat. Tekan tombol untuk menontonnya."
                    watchButton.text = "Tonton iklan"
                    watchButton.isEnabled = true
                    watchButton.setOnClickListener { showRewardedAd() }
                    Log.d("DancukAds", "Rewarded ad loaded. Unit: $rewardedAdUnitId")
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    rewardedAd = null
                    status.text = "Gagal memuat iklan. Kode: ${error.code}\nDomain: ${error.domain}\nPesan: ${error.message}"
                    watchButton.text = "Coba lagi"
                    watchButton.isEnabled = true
                    watchButton.setOnClickListener { loadRewardedAd() }
                    Log.e("DancukAds", "Rewarded ad failed: $error")
                }
            }
        )
    }

    private fun showRewardedAd() {
        val ad = rewardedAd
        if (ad == null) {
            loadRewardedAd()
            return
        }

        watchButton.isEnabled = false
        rewardedAd = null
        ad.fullScreenContentCallback = object : FullScreenContentCallback() {
            override fun onAdDismissedFullScreenContent() {
                status.text = "Iklan ditutup. Tekan tombol untuk memuat iklan berikutnya."
                watchButton.text = "Muat iklan berikutnya"
                watchButton.isEnabled = true
                watchButton.setOnClickListener { loadRewardedAd() }
            }

            override fun onAdFailedToShowFullScreenContent(error: AdError) {
                status.text = "Iklan gagal ditampilkan: ${error.code} — ${error.message}"
                watchButton.text = "Coba lagi"
                watchButton.isEnabled = true
                watchButton.setOnClickListener { loadRewardedAd() }
                Log.e("DancukAds", "Rewarded ad failed to show: $error")
            }
        }
        ad.show(this) {
            status.text = "Reward diberikan oleh AdMob."
        }
    }
}
