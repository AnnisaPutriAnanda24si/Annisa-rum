package com.example.annisa_rum.Home.TabLayout.Tabs

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.GridLayoutManager
import com.example.annisa_rum.Home.TabLayout.TabAdapter
import com.example.annisa_rum.Home.TabLayout.TabModel
import com.example.annisa_rum.R
import com.example.annisa_rum.databinding.FragmentTabCBinding

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [TabCFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class TabCFragment : Fragment() {
    private var _binding: FragmentTabCBinding? = null
    private val binding get() = _binding!!
    private val tabList = listOf(

        TabModel(
            "Jl. Mawar No. 12",
            "250 m²",
            "https://picsum.photos/id/1018/400/300"
        ),

        TabModel(
            "Jl. Melati No. 7",
            "180 m²",
            "https://picsum.photos/id/1015/400/300"
        ),

        TabModel(
            "Jl. Kenanga No. 21",
            "320 m²",
            "https://picsum.photos/id/1019/400/300"
        ),

        TabModel(
            "Jl. Anggrek No. 5",
            "275 m²",
            "https://picsum.photos/id/1020/400/300"
        ),

        TabModel(
            "Jl. Flamboyan No. 18",
            "400 m²",
            "https://picsum.photos/id/1024/400/300"
        ),

        TabModel(
            "Jl. Dahlia No. 30",
            "150 m²",
            "https://picsum.photos/id/1025/400/300"
        ),

        TabModel(
            "Jl. Cemara No. 14",
            "500 m²",
            "https://picsum.photos/id/1031/400/300"
        ),

        TabModel(
            "Jl. Teratai No. 9",
            "210 m²",
            "https://picsum.photos/id/1033/400/300"
        ),

        TabModel(
            "Jl. Sakura No. 11",
            "350 m²",
            "https://picsum.photos/id/1035/400/300"
        ),

        TabModel(
            "Jl. Bougenville No. 6",
            "290 m²",
            "https://picsum.photos/id/1037/400/300"
        )
    )
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentTabCBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = TabAdapter(tabList) { selectedItem ->
            Toast.makeText(
                requireContext(),
                "Anda memilih ${selectedItem.address}",
                Toast.LENGTH_SHORT
            ).show()
        }
        binding.rvItems.apply {
            /** Mode Grid **/
            layoutManager = GridLayoutManager(requireContext(), 2)

            /** Jika ingin model Linear **/
            //layoutManager = LinearLayoutManager(requireContext())

            this.adapter = adapter
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}