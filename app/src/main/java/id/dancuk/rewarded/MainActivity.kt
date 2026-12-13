package id.dancuk.rewarded

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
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

    // Google official test ad unit. Do not use test ads to generate revenue.
    private val rewardedAdUnitId = "ca-app-pub-3940256099942544/5224354917"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        status = TextView(this).apply {
            text = "Menyiapkan iklan demo…"
            textSize = 16f
            gravity = Gravity.CENTER
        }
        watchButton = Button(this).apply {
            text = "Muat iklan"
            isEnabled = false
            setOnClickListener { showRewardedAd() }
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
        }
        setContentView(layout)

        MobileAds.initialize(this) {
            loadRewardedAd()
        }
    }

    private fun loadRewardedAd() {
        watchButton.isEnabled = false
        status.text = "Memuat iklan demo…"
        RewardedAd.load(
            this,
            rewardedAdUnitId,
            AdRequest.Builder().build(),
            object : RewardedAdLoadCallback() {
                override fun onAdLoaded(ad: RewardedAd) {
                    rewardedAd = ad
                    status.text = "Iklan demo siap. Tekan tombol jika ingin menonton."
                    watchButton.text = "Tonton iklan demo"
                    watchButton.isEnabled = true
                    watchButton.setOnClickListener { showRewardedAd() }
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    rewardedAd = null
                    status.text = "Iklan belum tersedia. Coba muat ulang nanti."
                    watchButton.text = "Coba muat ulang"
                    watchButton.isEnabled = true
                    watchButton.setOnClickListener { loadRewardedAd() }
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
                status.text = "Iklan ditutup. Kamu bisa memilih apakah ingin menonton lagi."
                watchButton.text = "Memuat iklan demo…"
                loadRewardedAd()
            }

            override fun onAdFailedToShowFullScreenContent(error: com.google.android.gms.ads.AdError) {
                status.text = "Iklan tidak dapat ditampilkan. Silakan coba lagi nanti."
                loadRewardedAd()
            }
        }
        ad.show(this) {
            status.text = "Reward demo diberikan oleh callback setelah iklan selesai."
        }
    }
}
