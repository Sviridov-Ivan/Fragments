package com.example.sp18nestedfragment

import android.os.Bundle
import android.text.TextUtils.replace
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.sp18nestedfragment.databinding.FragmentANestedBinding
import androidx.fragment.app.commit
// Первый вложенный фрагмент
class NestedFragmentA : Fragment() {

    private var  _binding: FragmentANestedBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        contanier: ViewGroup?,
        saveInstanceState: Bundle?
    ): View {
        _binding = FragmentANestedBinding.inflate(inflater, contanier, false)
        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Установка названия песни - передача данных Activity
        binding.songText.text = (requireActivity() as SongNameProvider).getSongName()
            .plus(other = " | A") // Функция plus чисто информативная, чтобы не запутаться где какой у нас фрагмент на экране
        /**
         * При нажатии на кнопку заменяем фрагмент, который находится внутри контейнера
         * "fragment_child_container", на новый
         */
//        binding.button.setOnClickListener {
//
//            parentFragmentManager.commit {
//                replace(R.id.fragment_child_container, NestedFragmentB())
//                addToBackStack(null) // добавление в BackStack
//            }
//        }
        // Заставляем наш ViewPager переключиться на следующую страницу
        binding.button.setOnClickListener {
            (parentFragment as? SelectPage)?.navigateTo(page = 1)
        }
    }
}