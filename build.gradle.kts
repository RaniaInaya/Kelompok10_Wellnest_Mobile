// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    // MATERI BARU 7 - KSP diperlukan Room untuk menghasilkan implementasi DAO.
    // Modul praktikum memakai KSP lama 1.9.10; versi ini disesuaikan dengan AGP 9.x.
    id("com.google.devtools.ksp") version "2.3.4" apply false
}