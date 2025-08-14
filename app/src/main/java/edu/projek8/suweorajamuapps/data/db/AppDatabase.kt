package edu.projek8.suweorajamuapps.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import edu.projek8.suweorajamuapps.data.dao.BarangDao
import edu.projek8.suweorajamuapps.data.dao.TransaksiDao
import edu.projek8.suweorajamuapps.data.model.Barang
import edu.projek8.suweorajamuapps.data.model.Transaksi

@Database(
    entities = [Barang::class, Transaksi::class],
    version = 2,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase(){
    abstract fun barangDao(): BarangDao

    abstract fun transaksiDao(): TransaksiDao
}