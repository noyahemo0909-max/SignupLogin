package com.example.siguploginapp

import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.widget.*
import android.text.InputType

object AuthUi {

    fun layout(activity: android.app.Activity): LinearLayout {
        return LinearLayout(activity).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(40, 30, 40, 30)
            setBackgroundColor(Color.WHITE)
        }
    }

    fun title(activity: android.app.Activity, text: String): TextView {
        return TextView(activity).apply {
            this.text = text
            textSize = 28f
            setTextColor(Color.BLACK)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 30)
        }
    }

    fun field(
        activity: android.app.Activity,
        hint: String,
        password: Boolean = false
    ): EditText {
        return EditText(activity).apply {
            this.hint = hint
            textSize = 16f
            setSingleLine(true)
            inputType = if (password) {
                InputType.TYPE_CLASS_TEXT or
                        InputType.TYPE_TEXT_VARIATION_PASSWORD
            } else if (hint.contains("Email", true)) {
                InputType.TYPE_CLASS_TEXT or
                        InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS
            } else {
                InputType.TYPE_CLASS_TEXT
            }

            setPadding(20, 15, 20, 15)
        }
    }

    fun button(
        activity: android.app.Activity,
        text: String
    ): Button {
        return Button(activity).apply {
            this.text = text
            isAllCaps = false
        }
    }
}