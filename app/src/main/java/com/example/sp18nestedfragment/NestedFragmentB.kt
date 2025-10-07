package com.example.sp18nestedfragment

import android.os.Bundle
import android.text.TextUtils.replace
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.sp18nestedfragment.databinding.FragmentBNestedBinding
import androidx.fragment.app.commit

// Второй вложенный фрагмент
class NestedFragmentB : Fragment() {

    private var _binding: FragmentBNestedBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBNestedBinding.inflate(inflater, container, false)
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
            .plus(other = " | B") // Функция plus чисто информативная, чтобы не запутаться где какой у нас фрагмент на экране

        /**
         * Тут также при нажатии на кнопку заменяем фрагмент из "fragment_child_container" на
         * другой.
         */
//        binding.button.setOnClickListener {
//            parentFragmentManager.commit {
//                replace(R.id.fragment_child_container, NestedFragmentA())
//            }
//        }
        // Заставляем наш ViewPager переключиться на следующую страницу
        binding.button.setOnClickListener {
            (parentFragment as? SelectPage)?.navigateTo(page = 1)
        }
    }
}