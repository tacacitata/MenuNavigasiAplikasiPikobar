package project.android.pikobarapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class ProfilViewModel : ViewModel() {

    // LiveData ini akan berfungsi sebagai event.
    // Nilainya akan diamati oleh View untuk trigger aksi.
    private val _logoutEvent = MutableLiveData<Boolean>()
    val logoutEvent: LiveData<Boolean> = _logoutEvent

    fun onLogoutClicked() {
        // Di sini Anda bisa menambahkan logika lain sebelum logout,
        // seperti membersihkan session atau data pengguna.

        // Memicu event logout
        _logoutEvent.value = true
    }

    // Fungsi untuk mereset event setelah ditangani, agar tidak terpanggil lagi
    // misalnya saat rotasi layar.
    fun onLogoutEventHandled() {
        _logoutEvent.value = false
    }
}