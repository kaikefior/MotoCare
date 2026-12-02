// Esta classe guarda, consulta e encerra a sessão do usuário.
package com.example.motocare.session

import android.app.Activity
import android.content.Context
import android.content.Intent
import com.example.motocare.MainActivity

class SessionManager(context: Context) {
    // SESSÃO: guarda localmente o ID do usuário que entrou no app.
    private val preferences = context.getSharedPreferences("motocare_session", Context.MODE_PRIVATE)

    val usuarioId: Long?
        get() = preferences.getLong("usuario_id", -1L).takeIf { it > 0 }

    fun entrar(usuarioId: Long) {
        // Salva o ID para reconhecer o usuário nas próximas telas.
        require(usuarioId > 0)
        preferences.edit().putLong("usuario_id", usuarioId).apply()
    }

    fun exigirUsuario(activity: Activity): Long? {
        // Devolve o usuário atual ou encerra a sessão e volta ao login.
        val id = usuarioId
        if (id == null) sair(activity)
        return id
    }

    fun sair(activity: Activity) {
        // Limpa a sessão e reinicia o fluxo pela tela de login.
        preferences.edit().clear().apply()
        activity.startActivity(Intent(activity, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        })
        activity.finish()
    }
}
