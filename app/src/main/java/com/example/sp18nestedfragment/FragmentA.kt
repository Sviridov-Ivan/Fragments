package com.example.sp18nestedfragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import com.example.sp18nestedfragment.databinding.FragmentABinding

// Родительский класс, в который положим вложенные классы NestedFragmentA и NestedFragmentB.
class FragmentA : Fragment() {

    private var _binding: FragmentABinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentABinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Установка названия песни и передача данных через аргументы
        binding.songText.text = requireArguments().getString(SONG_NAME_KEY) // через аргументы
            .plus(other = " | Parent") // Функция plus чисто информативная, чтобы не запутаться где какой у нас фрагмент на экране

        // Таким образом происходит установка адаптера нашему ViewPager
        val adapter = PagerAdapter(hostFragment = this)
        binding.pager.adapter = adapter

//        // Добавляем первый вложенный фрагмент
//        childFragmentManager.beginTransaction()
//            .add(R.id.fragment_child_container, NestedFragmentA())
//            .commit()
    }

    fun navigateTo(page: Int) {
        binding.pager.currentItem = page
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object { // для создания ключа и функция для получения имени песни из активити через аргументы
        private const val SONG_NAME_KEY = "SONG_NAME_KEY"

        fun newInstance(songName: String): FragmentA = FragmentA().apply {
            arguments = bundleOf(SONG_NAME_KEY to songName)
        }
    }
}