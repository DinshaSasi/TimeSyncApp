package com.retechnoxwebview.timesyncapp.test

import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.retechnoxwebview.timesyncapp.adapter.SyncTimeAdapter
import com.retechnoxwebview.timesyncapp.data.SyncTime

class TimeAdapter(private var timeList:List<SyncTime>):
    RecyclerView.Adapter<TimeAdapter.ViewHolder>() {

}