package com.example.demoproject.presentation.screens.swipedismiss.model

import android.content.Context
import com.example.demoproject.R

data class Email(val id: Int, val subject: String, val text: String) {
    companion object {

        fun getSampleEmails(context: Context): Array<Email> {
            return arrayOf(
                Email(
                    id = 1,
                    subject = context.getString(R.string.subject_format, 1),
                    text = context.getString(R.string.description_1)
                ),
                Email(
                    id = 2,
                    subject = context.getString(R.string.subject_format, 2),
                    text = context.getString(R.string.description_2)
                ),
                Email(
                    id = 3,
                    subject = context.getString(R.string.subject_format, 3),
                    text = context.getString(R.string.description_3)
                ),
                Email(
                    id = 4,
                    subject = context.getString(R.string.subject_format, 4),
                    text = context.getString(R.string.description_4)
                ),
                Email(
                    id = 5,
                    subject = context.getString(R.string.subject_format, 5),
                    text = context.getString(R.string.description_5)
                ),
                Email(
                    id = 6,
                    subject = context.getString(R.string.subject_format, 6),
                    text = context.getString(R.string.description_6)
                ),
                Email(
                    id = 7,
                    subject = context.getString(R.string.subject_format, 7),
                    text = context.getString(R.string.description_7)
                ),
                Email(
                    id = 8,
                    subject = context.getString(R.string.subject_format, 8),
                    text = context.getString(R.string.description_8)
                ),
                Email(
                    id = 9,
                    subject = context.getString(R.string.subject_format, 9),
                    text = context.getString(R.string.description_9)
                ),
                Email(
                    id = 10,
                    subject = context.getString(R.string.subject_format, 10),
                    text = context.getString(R.string.description_10)
                ),
                Email(
                    id = 11,
                    subject = context.getString(R.string.subject_format, 11),
                    text = context.getString(R.string.description_11)
                )
            )
        }
    }
}
