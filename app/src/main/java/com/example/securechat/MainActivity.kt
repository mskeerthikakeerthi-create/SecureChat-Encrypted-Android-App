package com.example.securechat

import android.os.Bundle
import android.util.Base64
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.security.Key
import javax.crypto.Cipher
import javax.crypto.spec.SecretKeySpec

class MainActivity : AppCompatActivity() {

    lateinit var messageBox: EditText
    lateinit var sendBtn: Button
    lateinit var chatView: TextView

    val AES = "AES"
    val secretKey = "1234567891234567"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        messageBox = findViewById(R.id.messageBox)
        sendBtn = findViewById(R.id.sendBtn)
        chatView = findViewById(R.id.chatView)

        sendBtn.setOnClickListener {

            try {

                val message = messageBox.text.toString()

                val encrypted = encrypt(message)

                val decrypted = decrypt(encrypted)

                chatView.text =
                    "Encrypted:\n\n$encrypted\n\nDecrypted:\n\n$decrypted"

            } catch (e: Exception) {

                chatView.text = "Error: ${e.message}"
            }
        }
    }

    private fun encrypt(data: String): String {

        val key: Key = SecretKeySpec(secretKey.toByteArray(), AES)

        val cipher = Cipher.getInstance(AES)

        cipher.init(Cipher.ENCRYPT_MODE, key)

        val encVal = cipher.doFinal(data.toByteArray())

        return Base64.encodeToString(encVal, Base64.DEFAULT)
    }

    private fun decrypt(encryptedData: String): String {

        val key: Key = SecretKeySpec(secretKey.toByteArray(), AES)

        val cipher = Cipher.getInstance(AES)

        cipher.init(Cipher.DECRYPT_MODE, key)

        val decodedValue = Base64.decode(encryptedData, Base64.DEFAULT)

        val decValue = cipher.doFinal(decodedValue)

        return String(decValue)
    }
}