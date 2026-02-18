package com.example.descargasimulada

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Variables de la interfaz
    private lateinit var btnStartDownload: Button
    private lateinit var btnPause: Button
    private lateinit var btnStop: Button
    private lateinit var progressBar: ProgressBar
    private lateinit var progressBarCircular: ProgressBar
    private lateinit var tvStatus: TextView
    private lateinit var tvMegabytes: TextView
    private lateinit var ivDownloadedImage: ImageView

    private var progressBarStatus = 0

    @Volatile private var isPaused = false
    @Volatile private var isCancelled = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Enlazamos las variables
        btnStartDownload = findViewById(R.id.btnStartDownload)
        btnPause = findViewById(R.id.btnPause)
        btnStop = findViewById(R.id.btnStop)
        progressBar = findViewById(R.id.progressBar)
        progressBarCircular = findViewById(R.id.progressBarCircular)
        tvStatus = findViewById(R.id.tvStatus)
        tvMegabytes = findViewById(R.id.tvMegabytes)
        ivDownloadedImage = findViewById(R.id.ivDownloadedImage)

        // Configurar los clics
        btnStartDownload.setOnClickListener { startDownload() }

        btnPause.setOnClickListener {
            isPaused = !isPaused
            btnPause.text = if (isPaused) "Reanudar" else "Pausar"
            if (isPaused) tvStatus.text = "Descarga pausada..."
        }

        btnStop.setOnClickListener {
            isCancelled = true
        }
    }

    private fun startDownload() {
        progressBarStatus = 0
        progressBar.progress = 0
        isPaused = false
        isCancelled = false

        btnStartDownload.isEnabled = false
        btnPause.isEnabled = true
        btnStop.isEnabled = true
        btnPause.text = "Pausar"

        tvMegabytes.text = "0,00 MB/5,0 MB"
        progressBarCircular.visibility = View.VISIBLE
        ivDownloadedImage.visibility = View.GONE

        Thread(Runnable {
            while (progressBarStatus < 100 && !isCancelled) {

                while (isPaused && !isCancelled) {
                    Thread.sleep(100)
                }

                if (isCancelled) break

                progressBarStatus += 10

                // NUEVO: Calculamos los Megabytes
                val megabytes = (progressBarStatus * 5.0) / 100.0

                val handler = Handler(Looper.getMainLooper())
                handler.post {
                    progressBar.progress = progressBarStatus
                    tvStatus.text = "Descargando: $progressBarStatus%"
                    // Actualizamos el texto de los MB en pantalla
                    tvMegabytes.text = String.format("%.2f MB/5,0 MB", megabytes)
                }

                try {
                    Thread.sleep(1000)
                } catch (e: InterruptedException) {
                    e.printStackTrace()
                }
            }

            val handler = Handler(Looper.getMainLooper())
            handler.post {
                progressBarCircular.visibility = View.GONE
                btnStartDownload.isEnabled = true
                btnPause.isEnabled = false
                btnStop.isEnabled = false

                if (isCancelled) {
                    tvStatus.text = "¡Descarga cancelada!"
                    tvMegabytes.text = "0,00 MB/5,0 MB"
                    progressBar.progress = 0
                } else {
                    tvStatus.text = "¡Descarga completada!"
                    ivDownloadedImage.visibility = View.VISIBLE
                }
            }
        }).start()
    }
}