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
                        ContactEntity(name = "Rahul Sharma", phone = "9876543210"),
                        ContactEntity(name = "Amit Kumar", phone = "9123456789"),
                        ContactEntity(name = "Priya Verma", phone = "9988776655"),
                        ContactEntity(name = "Vikram Singh", phone = "9811223344"),
                        ContactEntity(name = "Neha Gupta", phone = "9722334455"),
                        ContactEntity(name = "Deepak Patel", phone = "9633445566"),
                        ContactEntity(name = "Pooja Mishra", phone = "9544556677"),
                        ContactEntity(name = "Rajesh Kumar", phone = "9455667788"),
                        ContactEntity(name = "Sunita Yadav", phone = "9366778899"),
                        ContactEntity(name = "Ankit Verma", phone = "9277889900")
                    )
                    for (contact in initialContacts) {
                        dao.insertContact(contact)
                    }
                }
            }
        }
    }
}
