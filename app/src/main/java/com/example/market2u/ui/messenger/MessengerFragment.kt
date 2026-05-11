package com.example.market2u.ui.messenger

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.market2u.R

class MessengerFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val root = inflater.inflate(R.layout.fragment_placeholder, container, false)
        val textView: TextView = root.findViewById(R.id.text_placeholder)
        textView.text = "Messenger"
        return root
    }
}
