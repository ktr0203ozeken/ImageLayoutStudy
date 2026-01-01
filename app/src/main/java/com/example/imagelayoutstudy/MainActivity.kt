package com.example.imagelayoutstudy

import android.R.attr.height
import android.R.attr.width
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.net.toUri
import com.bumptech.glide.Glide
import com.example.imagelayoutstudy.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 縦横px, 縦横比
        val metrics = resources.displayMetrics
        val screenWidth = metrics.widthPixels
        val screenHeight = metrics.heightPixels
        val aspectRatio = screenHeight.toFloat() / screenWidth.toFloat()
        Log.d("", width.toString())
        Log.d("", height.toString())

        // View
        val imageList = binding.imageList
        val image1 = binding.imageView1
        val image2 = binding.imageView2
        val image3 = binding.imageView3
        val image4 = binding.imageView4
        val images = listOf(image1, image2, image3, image4)
        loadImage(
            this,
            "https://awsimgsrc.dmm.com/dig/dmmtv/video/dvw10qm4jw9jto1g4g62fzbaq/epshot_1.jpg",
            image1
        )
        loadImage(
            this,
            "https://awsimgsrc.dmm.com/dig/dmmtv/video/afzx85y9tnjwcskd4n79i91ny/epshot_1.jpg",
            image2
        )
        loadImage(
            this,
            "https://awsimgsrc.dmm.com/dig/dmmtv/video/4p71606x67p0efiq4stdewmak/epshot_1.jpg",
            image3
        )
        loadImage(
            this,
            "https://awsimgsrc.dmm.com/dig/dmmtv/video/vkxmuwhvdyf0um2h1i7wacab/epshot_1.jpg",
            image4
        )
        openPage(image1,"https://tv.dmm.com/vod/playback/on-demand/?season=enb5ij2ehpcnjnae48uavn04f&content=dvw10qm4jw9jto1g4g62fzbaq")
        openPage(image2,"https://tv.dmm.com/vod/playback/on-demand/?season=enb5ij2ehpcnjnae48uavn04f&content=afzx85y9tnjwcskd4n79i91ny")
        openPage(image3,"https://tv.dmm.com/vod/playback/on-demand/?season=enb5ij2ehpcnjnae48uavn04f&content=4p71606x67p0efiq4stdewmak")
        openPage(image4,"https://tv.dmm.com/vod/playback/on-demand/?season=enb5ij2ehpcnjnae48uavn04f&content=4p71606x67p0efiq4stdewmak")
        for (image in images) {
            val imageParams = ConstraintLayout.LayoutParams(
                screenWidth / 2,
                ConstraintLayout.LayoutParams.WRAP_CONTENT,
            ).apply {
                if (image == image1) {
                    topMargin = 200
                    topToTop = imageList.id
                    bottomToTop = image3.id
                    endToStart = image2.id
                    startToStart = imageList.id
                }
                if (image == image2) {
                    topMargin = 200
                    topToTop = imageList.id
                    bottomToTop = image4.id
                    startToEnd = image1.id
                    endToEnd = imageList.id
                }
                if (image == image3) {
                    topToBottom = image1.id
                    startToStart = imageList.id
                    endToStart = image4.id
                }
                if (image == image4) {
                    topToBottom = image2.id
                    startToEnd = image3.id
                    endToEnd = imageList.id
                }
            }
            image.layoutParams = imageParams
        }
    }

    fun loadImage(context: Context, uri: String, imageView: ImageView): ImageView {
        Glide.with(context)
            .load(uri)
            .into(imageView)
        return imageView
    }

    fun openPage(imageView: ImageView, uri: String) {
        imageView.setOnClickListener {
            val uri = uri.toUri()
            startActivity(
                Intent(Intent.ACTION_VIEW, uri)
            )
        }
    }
}