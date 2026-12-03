package com.example.nguyendangthang_2415053122339

data class VatTu(
    val maVatTu_2339: String,
    val tenVatTu_2339: String,
    val tonDau_2339: Int,
    val tenVietTat_2339: String,
    val nhomTonKho_2339: String,
    val daCachLy_2339: Int = 0,
    val soDot_2339: Int = 0,
    val ghiChu_2339: String = ""
)
fun String.chuanHoaTen_2339(): String {
    return this.trim()
}
fun String.vietTatTen_2339(): String {
    val tuList = this.trim().split("\\s+".toRegex()).filter { it.isNotEmpty() }
    if (tuList.isEmpty()) return ""
    return tuList.joinToString("") { tu ->
        tu.first().uppercase()
    }
}
object QuyTacVatTu_2339 {
    fun taoMaVatTu_2339(soThuTu: Int): String {
        return "VT$soThuTu"
    }
    fun phanLoai_2339(soLuong: Int): String {
        return when (soLuong) {
            in 1..3 -> "Tồn ít"
            in 4..6 -> "Tồn vừa"
            in 7..9 -> "Tồn nhiều"
            else -> "Không hợp lệ"
        }
    }
}