package com.example.nguyendangthang_2415053122339

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
class VatTuAdapter(
    private val dsVatTu: List<VatTu>,
    private val onItemClick: (VatTu) -> Unit
) : RecyclerView.Adapter<VatTuAdapter.VatTuViewHolder>() {
    class VatTuViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtDongChinh: TextView = itemView.findViewById(R.id.txtDongChinh)
        val txtDongPhu: TextView = itemView.findViewById(R.id.txtDongPhu)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VatTuViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_vat_tu, parent, false)
        return VatTuViewHolder(view)
    }
    override fun onBindViewHolder(holder: VatTuViewHolder, position: Int) {
        val item = dsVatTu[position]
        holder.txtDongChinh.text = "${item.maVatTu_2339} · ${item.tenVatTu_2339} · tồn đầu ${item.tonDau_2339}"
        holder.txtDongPhu.text = "Viết tắt: ${item.tenVietTat_2339} | Nhóm: ${item.nhomTonKho_2339}"
        holder.itemView.setOnClickListener {
            onItemClick(item)
        }
    }
    override fun onBindViewHolder(holder: VatTuViewHolder, position: Int) {
        val item = dsVatTu[position]
        val khaDung = item.tonDau_2339 - item.daCachLy_2339
        val trangThai = if (khaDung == 0) " [Cách ly toàn bộ]" else ""
        val ghiChuText = if (item.ghiChu_2339.isEmpty()) "Chưa có" else item.ghiChu_2339
        holder.txtDongChinh.text = "${item.maVatTu_2339} · ${item.tenVatTu_2339}$trangThai"
        holder.txtDongPhu.text = "Gốc: ${item.tonDau_2339} | Cách ly: ${item.daCachLy_2339} | Khả dụng: $khaDung | Đợt: ${item.soDot_2339}\nViết tắt: ${item.tenVietTat_2339} | Nhóm: ${item.nhomTonKho_2339} | Ghi chú: $ghiChuText"
        holder.itemView.setOnClickListener {
            onItemClick(item)
        }
    }

        override fun getItemCount(): Int = dsVatTu.size
}