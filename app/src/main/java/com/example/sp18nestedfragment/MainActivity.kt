package com.example.sp18nestedfragment

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

// Главная активити, к которой будут привязаны наши фрагменты
class MainActivity : AppCompatActivity(), SongNameProvider { // используем интерфейс

    override fun getSongName(): String = "Ягода малинка, ооо" // переиспользуем метод интерфейса и сразу присваиваем ему название песни

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        if (savedInstanceState == null) {
            /**
             * Отображаем родительский фрагмент, в который дальше добавим переключение между
             * вложенными фрагментами.
             */
            supportFragmentManager.beginTransaction()
                .add(R.id.fragment_container, FragmentA.newInstance(getSongName()))
                .commit()
        }
    }
}