package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [ContactEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun contactDao(): ContactDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "jhp_directory_database"
                )
                    .addCallback(DatabaseCallback())
                    .build()
                INSTANCE = instance
                instance
            }
        }

        private class DatabaseCallback : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    CoroutineScope(Dispatchers.IO).launch {
                        populateInitialData(database.contactDao())
                    }
                }
            }

            private suspend fun populateInitialData(dao: ContactDao) {
                if (dao.getCount() == 0) {
                    val initialContacts = listOf(
                        ContactEntity(name = "Rahul Sharma", phone = "+91 98765 43210", phoneClean = "9876543210", createdAt = "2026-11-28 10:00:00"),
                        ContactEntity(name = "Amit Kumar", phone = "+91 91234 56789", phoneClean = "9123456789", createdAt = "2026-11-28 10:30:00"),
                        ContactEntity(name = "Priya Verma", phone = "+91 99887 76655", phoneClean = "9988776655", createdAt = "2026-11-28 11:00:00"),
                        ContactEntity(name = "Vikram Singh", phone = "+91 98112 23344", phoneClean = "9811223344", createdAt = "2026-11-28 11:15:00"),
                        ContactEntity(name = "Neha Gupta", phone = "+91 97223 34455", phoneClean = "9722334455", createdAt = "2026-11-28 12:00:00"),
                        ContactEntity(name = "Deepak Patel", phone = "+91 96334 45566", phoneClean = "9633445566", createdAt = "2026-11-28 12:45:00"),
                        ContactEntity(name = "Pooja Mishra", phone = "+91 95445 56677", phoneClean = "9544556677", createdAt = "2026-11-28 13:20:00"),
                        ContactEntity(name = "Rajesh Kumar", phone = "+91 94556 67788", phoneClean = "9455667788", createdAt = "2026-11-28 14:00:00"),
                        ContactEntity(name = "Sunita Yadav", phone = "+91 93667 78899", phoneClean = "9366778899", createdAt = "2026-11-28 14:30:00"),
                        ContactEntity(name = "Ankit Verma", phone = "+91 92778 89900", phoneClean = "9277889900", createdAt = "2026-11-28 15:00:00")
                    )
                    for (contact in initialContacts) {
                        dao.insertContact(contact)
                    }
                }
            }
        }
    }
}
