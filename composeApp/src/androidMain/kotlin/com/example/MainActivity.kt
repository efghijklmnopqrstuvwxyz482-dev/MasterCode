package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.local.AcademyDatabase
import com.example.data.local.SettingsDataStore
import com.example.data.repository.RoomAcademyRepository
import com.example.ui.CodeMasterAcademyApp
import com.example.ui.viewmodel.AcademyViewModel

class MainActivity : ComponentActivity() {

    private val academyRepository: RoomAcademyRepository by lazy {
        val db = AcademyDatabase.getInstance(applicationContext)
        val settingsStore = SettingsDataStore(applicationContext)
        RoomAcademyRepository(
            learningDao = db.learningDao(),
            settingsDataStore = settingsStore,
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: AcademyViewModel = viewModel(
                factory = AcademyViewModel.provideFactory(academyRepository),
            )
            CodeMasterAcademyApp(viewModel = viewModel)
        }
    }
}
