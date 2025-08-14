package edu.projek8.suweorajamuapps.data.model

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Index
import androidx.room.ForeignKey
import kotlinx.parcelize.Parcelize


@Parcelize
@Entity(tableName = "transaksi",
    foreignKeys = [
        ForeignKey(
            entity = Barang::class,
            parentColumns = ["id"],
            childColumns = ["barangId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("barangId")]
)
data class Transaksi(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val barangId: Int,
    val jumlah: Int,
    val tanggal: String
): Parcelable
