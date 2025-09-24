package com.example.multimedia

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Build
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import com.example.multimediaapp.MediaItem
import com.example.multimediaapp.MediaType
import com.example.multimediaapp.R
import java.io.File
import java.io.FileOutputStream

class MediaAdapter(
    private val context: Context,
    private val items: List<MediaItem>
) : BaseAdapter() {

    override fun getCount(): Int = items.size
    override fun getItem(position: Int): Any = items[position]
    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val item = items[position]

        val view: LinearLayout = convertView as? LinearLayout ?: LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(8, 8, 8, 8)

            // Фон с закруглением и тенью
            val bg = GradientDrawable()
            bg.cornerRadius = 24f
            bg.setColor(
                if (item.type == MediaType.AUDIO) Color.parseColor("#FFE0B2")
                else Color.parseColor("#B3E5FC")
            )
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                elevation = 8f
            }
            background = bg

            // Иконка
            val img = ImageView(context).apply {
                setImageResource(
                    if (item.type == MediaType.AUDIO) R.drawable.ic_audio
                    else R.drawable.ic_video
                )
                layoutParams = LinearLayout.LayoutParams(150, 150)
                scaleType = ImageView.ScaleType.CENTER_INSIDE
            }
            addView(img)

            // Название
            val txt = TextView(context).apply {
                text = item.title
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
                setPadding(0, 8, 0, 0)
                setTextColor(Color.BLACK)
                textSize = 14f
            }
            addView(txt)

            // Подсветка при нажатии
            setOnTouchListener { v, event ->
                v.alpha = 0.7f
                v.performClick()
                v.postDelayed({ v.alpha = 1f }, 100)
                false
            }

            // Клик на элемент
            setOnClickListener {
                val inputStream = context.assets.open(item.fileName)
                val outFile = File(context.cacheDir, item.fileName)
                if (!outFile.exists()) {
                    val out = FileOutputStream(outFile)
                    inputStream.copyTo(out)
                    inputStream.close()
                }
                val uri: Uri = FileProvider.getUriForFile(
                    context,
                    "${context.packageName}.provider",
                    outFile
                )
                val intent = Intent(Intent.ACTION_VIEW)
                intent.setDataAndType(
                    uri,
                    if (item.type == MediaType.AUDIO) "audio/*" else "video/*"
                )
                intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                context.startActivity(intent)
            }
        }

        return view
    }
}
