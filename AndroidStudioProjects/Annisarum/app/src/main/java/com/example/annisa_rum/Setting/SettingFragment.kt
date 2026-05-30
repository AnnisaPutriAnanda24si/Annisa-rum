package com.example.annisa_rum.Setting

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ListView
import android.widget.SimpleAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.annisa_rum.R

class SettingFragment : Fragment() {
    private val settingDataList = listOf(
        mapOf("title" to "Account Profile", "icon" to android.R.drawable.ic_menu_myplaces),
        mapOf("title" to "Security & Password", "icon" to android.R.drawable.ic_lock_idle_lock),
        mapOf("title" to "Notifications Settings", "icon" to android.R.drawable.ic_popup_reminder),
        mapOf("title" to "Privacy Controls", "icon" to android.R.drawable.ic_secure),
        mapOf("title" to "Language Options", "icon" to android.R.drawable.ic_menu_search),
        mapOf("title" to "Theme Mode", "icon" to android.R.drawable.ic_menu_gallery),
        mapOf("title" to "Storage & Cache", "icon" to android.R.drawable.ic_menu_save),
        mapOf("title" to "Help Center & FAQ", "icon" to android.R.drawable.ic_menu_help),
        mapOf("title" to "Terms of Service", "icon" to android.R.drawable.ic_menu_info_details),
        mapOf("title" to "Logout Account", "icon" to android.R.drawable.ic_lock_power_off)
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_setting, container, false)
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val listViewItems = view.findViewById<ListView>(R.id.listViewItems)

        val adapter = SimpleAdapter(
            requireContext(),
            settingDataList,
            R.layout.item_setting,
            arrayOf("title", "icon"),
            intArrayOf(R.id.txtTitleSetting, R.id.imgIconSetting)
        )

        listViewItems.adapter = adapter

        listViewItems.setOnItemClickListener { _, _, position, _ ->
            val selectedItem = settingDataList[position]
            val title = selectedItem["title"]

            Toast.makeText(
                requireContext(),
                "Kamu memilih: $title",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}