package com.example.nguyendangthang_2415053122339

import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.nguyendangthang_2415053122339.databinding.ActivityMainBinding
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val danhSachVatTu_2339 = mutableListOf<VatTu>()
    private lateinit var adapter_2339: VatTuAdapter
    private var demMa_2339: Int = 0
    private var maDangChon_2339: String? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        adapter_2339 = VatTuAdapter(danhSachVatTu_2339) { itemClicked ->
            val vatTuHienTai = danhSachVatTu_2339.find { it.maVatTu_2339 == itemClicked.maVatTu_2339 } ?: itemClicked
            maDangChon_2339 = vatTuHienTai.maVatTu_2339
            capNhatTxtDangChon_2339()
            hienDialogChiTiet_2339(vatTuHienTai)
        }
        binding.rvVatTu.layoutManager = LinearLayoutManager(this)
        binding.rvVatTu.adapter = adapter_2339
        binding.btnThem.setOnClickListener {
            themVatTu_2339()
        }
    }
    private fun capNhatTxtDangChon_2339() {
        val vt = danhSachVatTu_2339.find { it.maVatTu_2339 == maDangChon_2339 }
        if (vt != null) {
            binding.txtDangChon.text = "Đang chọn: ${vt.maVatTu_2339} · ${vt.tenVatTu_2339} · tồn đầu ${vt.tonDau_2339}"
        } else {
            binding.txtDangChon.text = "Đang chọn: Chưa chọn vật tư"
        }
    }
    private fun capNhatTongKho_2339() {
        val tongVatLy = danhSachVatTu_2339.sumOf { it.tonDau_2339 }
        val tongCachLy = danhSachVatTu_2339.sumOf { it.daCachLy_2339 }
        val tongKhaDung = tongVatLy - tongCachLy
        binding.txtTong.text = "Tổng vật lý: $tongVatLy | Khả dụng: $tongKhaDung | Cách ly: $tongCachLy"
    }

    private fun hienDialogChiTiet_2339(vt: VatTu) {
        val noiDung = """
            Mã vật tư: ${vt.maVatTu_2339}
            Tên đầy đủ: ${vt.tenVatTu_2339}
            Tên viết tắt: ${vt.tenVietTat_2339}
            Số lượng ban đầu: ${vt.tonDau_2339}
            Nhóm phân loại: ${vt.nhomTonKho_2339}
        """.trimIndent()
        AlertDialog.Builder(this)
            .setTitle("Chi tiết vật tư")
            .setMessage(noiDung)
            .setPositiveButton("Đóng", null)
            .show()
    }
    fun themVatTu_2339() {
        binding.edtTenVatTu.error = null
        binding.edtTonDau.error = null

        val tenChuan = binding.edtTenVatTu.text.toString().chuanHoaTen_2339()
        val tonDau = binding.edtTonDau.text.toString().trim().toIntOrNull()

        var hopLe = true
        if (tenChuan.length !in 2..40) {
            binding.edtTenVatTu.error = "Tên vật tư phải từ 2 đến 40 ký tự"
            hopLe = false
        }
        if (tonDau == null || tonDau !in 1..9 || QuyTacVatTu_2339.phanLoai_2339(tonDau) == "Không hợp lệ") {
            binding.edtTonDau.error = "Tồn đầu phải là số nguyên từ 1 đến 9"
            hopLe = false
        }
        if (!hopLe) return

        demMa_2339++
        val maMoi = QuyTacVatTu_2339.taoMaVatTu_2339(demMa_2339)
        val vietTat = tenChuan.vietTatTen_2339()
        val nhom = QuyTacVatTu_2339.phanLoai_2339(tonDau!!)
        val vatTuMoi = VatTu(
            maVatTu_2339 = maMoi,
            tenVatTu_2339 = tenChuan,
            tonDau_2339 = tonDau,
            tenVietTat_2339 = vietTat,
            nhomTonKho_2339 = nhom
        )
        danhSachVatTu_2339.add(vatTuMoi)
        adapter_2339.notifyItemInserted(danhSachVatTu_2339.size - 1)

        binding.edtTenVatTu.text.clear()
        binding.edtTonDau.text.clear()
        binding.edtTenVatTu.error = null
        binding.edtTonDau.error = null
    }
    fun xuLyKho_2339() {
        binding.edtSoXuLy.error = null
        binding.edtGhiChu.error = null

        val maChon = maDangChon_2339
        if (maChon == null) {
            binding.edtSoXuLy.error = "Vui lòng chọn vật tư cần cách ly"
            return
        }
        val viTri = danhSachVatTu_2339.indexOfFirst { it.maVatTu_2339 == maChon }
        if (viTri == -1) return

        val hienTai = danhSachVatTu_2339[viTri]
        val khaDungHienTai = hienTai.tonDau_2339 - hienTai.daCachLy_2339

        if (khaDungHienTai <= 0) {
            binding.edtSoXuLy.error = "Vật tư đã Cách ly toàn bộ, không thể xử lý thêm"
            return
        }
        val soXuLy = binding.edtSoXuLy.text.toString().trim().toIntOrNull()
        val ghiChuMoi = binding.edtGhiChu.text.toString().trim()
        var hopLe = true

        if (soXuLy == null || soXuLy <= 0) {
            binding.edtSoXuLy.error = "Số xử lý phải là số nguyên dương (> 0)"
            hopLe = false
        } else if (soXuLy > khaDungHienTai) {
            binding.edtSoXuLy.error = "Không được vượt quá số khả dụng ($khaDungHienTai)"
            hopLe = false
        }
        if (ghiChuMoi.length !in 3..40) {
            binding.edtGhiChu.error = "Ghi chú nguyên nhân phải từ 3 đến 40 ký tự"
            hopLe = false
        }

        if (!hopLe) return
        danhSachVatTu_2339[viTri] = hienTai.copy(
            daCachLy_2339 = hienTai.daCachLy_2339 + soXuLy!!,
            soDot_2339 = hienTai.soDot_2339 + 1,
            ghiChu_2339 = ghiChuMoi
        )
        adapter_2339.notifyItemChanged(viTri)
        capNhatTxtDangChon_2339()
        capNhatTongKho_2339()

        binding.edtSoXuLy.text.clear()
        binding.edtGhiChu.text.clear()
        binding.edtSoXuLy.error = null
        binding.edtGhiChu.error = null}
        }
    