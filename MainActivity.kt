package com.example.gemma4npu

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.google.ai.edge.litertlm.Backend
import com.google.ai.edge.litertlm.ConversationConfig
import com.google.ai.edge.litertlm.Engine
import com.google.ai.edge.litertlm.EngineConfig

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Set layout here if needed
        
        initializeModel()
    }

    private fun initializeModel() {
        val libDir = "/data/local/tmp/gemma/litertl"
        
        try {
            // Setting library paths is crucial for Qualcomm QNN and NPU execution
            android.system.Os.setenv("LD_LIBRARY_PATH", libDir, true)
            android.system.Os.setenv("ADSP_LIBRARY_PATH", libDir, true)
            Log.i("GemmaNPU", "Set LD_LIBRARY_PATH and ADSP_LIBRARY_PATH to $libDir")
        } catch (e: Exception) {
            Log.e("GemmaNPU", "Failed to set env vars: ${e.message}")
        }
        
        try {
            System.loadLibrary("QnnSystem")
            System.loadLibrary("QnnHtp")
            System.loadLibrary("QnnHtpV79Stub")
            System.loadLibrary("GemmaModelConstraintProvider")
            System.loadLibrary("LiteRt")
            System.loadLibrary("LiteRtDispatch_Qualcomm")
            System.loadLibrary("LiteRtGpuAccelerator")
            System.loadLibrary("LiteRtOpenClAccelerator")
            Log.i("GemmaNPU", "Successfully loaded LiteRT and QNN libraries")
        } catch (e: UnsatisfiedLinkError) {
            Log.e("GemmaNPU", "Failed to load libraries: ${e.message}")
        }
        
        val modelPath = "/sdcard/Download/gemma-4-E2B-it.litertlm"
        
        // Define NPU backend referencing the library dir for AOT payload 
        val backend = Backend.NPU(nativeLibraryDir = libDir)
        
        val engineConfig = EngineConfig(
            modelPath = modelPath,
            backend = backend,
            cacheDir = cacheDir.path
        )
        
        try {
            val engine = Engine(engineConfig)
            engine.initialize()
            Log.i("GemmaNPU", "Engine initialized successfully with NPU backend.")
        } catch (e: Throwable) {
            Log.e("GemmaNPU", "Engine initialization failed: ${e.message}")
        }
    }
}
