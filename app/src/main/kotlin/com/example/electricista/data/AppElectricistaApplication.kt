package com.example.electricista.data

import android.app.Application
import com.example.electricista.data.ElectricistaDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

class AppElectricistaApplication : Application() {

    val job: Job = Job()
    val coroutineScope = CoroutineScope(Dispatchers.IO + job)

    override fun onCreate() {
        super.onCreate()
        ElectricistaDatabase.getDatabase(this)

        coroutineScope.launch {
            ElectricistaDatabase.inicializarDatosPredeterminados(this@AppElectricistaApplication)
        }
    }
}
