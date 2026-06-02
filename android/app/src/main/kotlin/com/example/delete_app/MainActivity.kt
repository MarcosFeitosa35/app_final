package com.example.delete_app

import android.app.admin.DevicePolicyManager
import android.content.ComponentName
import android.content.Context
import io.flutter.embedding.android.FlutterActivity
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.plugin.common.MethodChannel

class MainActivity: FlutterActivity() {
    // Configurando o canal com o mesmo nome do arquivo Dart
    private val CHANNEL = "br.edu.ifb/seguranca"

    override fun configureFlutterEngine(flutterEngine: FlutterEngine) {
        super.configureFlutterEngine(flutterEngine)
        
        MethodChannel(flutterEngine.dartExecutor.binaryMessenger, CHANNEL).setMethodCallHandler { call, result ->
            if (call.method == "dispararWipeNativo") {
                val executou = executarWipeDeFabrica()
                if (executou) {
                    result.success(null)
                } else {
                    result.error("PERMISSAO_NEGADA", "O aplicativo não é Administrador do Dispositivo.", null)
                }
            } else {
                result.notImplemented()
            }
        }
    }

    private fun executarWipeDeFabrica(): Boolean {
        val dpm = getSystemService(Context.DEVICE_POLICY_SERVICE) as DevicePolicyManager
        val componentName = ComponentName(this, DeviceAdminReceiver::class.java)

        // Verifica se o usuário ativou o app como Administrador nas configurações do Android
        if (dpm.isAdminActive(componentName)) {
            // 💥 O COMANDO DO RESET REAL DO SYSTEMA OPERACIONAL:
            dpm.wipeData(0)
            return true
        }
        return false
    }
}