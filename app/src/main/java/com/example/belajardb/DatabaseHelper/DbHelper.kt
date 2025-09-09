package com.example.belajardb.DatabaseHelper

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.belajardb.Models.Biodata
import com.example.belajardb.Models.Users

class DbHelper(context: Context): SQLiteOpenHelper(context, "biodataDb", null, 4) {
    override fun onCreate(db: SQLiteDatabase?) {
        db?.execSQL("""
            CREATE TABLE biodata(
                id INTEGER PRIMARY KEY,
                nama TEXT,
                kelas TEXT,
                tanggal_lahir TEXT,
                gender TEXT,
                alamat TEXT,
                hobi TEXT,
                makanan_favorit,
                bb INT,
                tb INT
                )
        """.trimIndent())

        db?.execSQL(
            """
                CREATE table users(
                    id integer primary key,
                    email text,
                    username text,
                    password text
                )
            """.trimIndent()
        )

        db?.execSQL("""
            INSERT INTO biodata (nama, kelas, tanggal_lahir, gender, alamat, hobi, makanan_favorit, bb, tb) VALUES
            ('Farr', '11 PPLG 1', '2008-01-10', 'Laki-laki', 'Bandung', 'Ngoding', 'Nasi Goreng', 55, 165),
            ('Shirley', '11 PPLG 2', '2008-02-12', 'Perempuan', 'Jakarta', 'Membaca', 'Bakso', 48, 158),
            ('Habibi', '11 PPLG 1', '2007-11-25', 'Laki-laki', 'Surabaya', 'Futsal', 'Mie Ayam', 60, 170),
            ('Fadhil', '11 PPLG 3', '2008-05-07', 'Perempuan', 'Yogyakarta', 'Menyanyi', 'Sate', 50, 160),
            ('Sultan', '11 PPLG 2', '2007-09-15', 'Laki-laki', 'Semarang', 'Bermain Game', 'Ayam Geprek', 62, 172),
            ('Magfi', '11 PPLG 1', '2008-04-20', 'Perempuan', 'Medan', 'MC', 'Rendang', 52, 162),
            ('Fawwaz', '11 PPLG 3', '2007-12-30', 'Laki-laki', 'Bandung', 'Basket', 'Soto', 65, 175)
        """.trimIndent())
        db?.execSQL(
            """
                    INSERT INTO users (email, username, password) 
                    VALUES ('admin@example.com', 'farr', '123')
                """.trimIndent()
        )
    }

    override fun onUpgrade(
        db: SQLiteDatabase?,
        oldVersion: Int,
        newVersion: Int
    ) {
        db?.execSQL("DROP TABLE IF EXISTS biodata")
        db?.execSQL("DROP TABLE IF EXISTS users")
        onCreate(db)
    }

    fun registUser(email: String, username:String, password:String) : Long {
        val db = writableDatabase
        val cv = ContentValues().apply {
            put("email", email)
            put("username", username)
            put("password", password)
        }

        return db.insert("users", null, cv)
    }

    fun loginUsers(username: String, password: String) : Users?{
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * from users where username = ? AND password = ?", arrayOf(username, password))

        var user:Users?=null

        if(cursor.moveToFirst()){
            user = Users(
                id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                email = cursor.getString(cursor.getColumnIndexOrThrow("email")),
                username = cursor.getString(cursor.getColumnIndexOrThrow("username")),
                password = cursor.getString(cursor.getColumnIndexOrThrow("password"))
            )
        }
        cursor.close()
        return user
    }

    fun GetBiodata() : List<Biodata>{
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM biodata", null)
        val data = mutableListOf<Biodata>()

        if(cursor.moveToFirst()){
            do {
                data.add(
                    Biodata(
                        id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                        nama = cursor.getString(cursor.getColumnIndexOrThrow("nama")),
                        kelas = cursor.getString(cursor.getColumnIndexOrThrow("kelas")),
                        tanggal_lahir = cursor.getString(cursor.getColumnIndexOrThrow("tanggal_lahir")),
                        gender = cursor.getString(cursor.getColumnIndexOrThrow("gender")),
                        alamat = cursor.getString(cursor.getColumnIndexOrThrow("alamat")),
                        hobi = cursor.getString(cursor.getColumnIndexOrThrow("hobi")),
                        makanan_favorit = cursor.getString(cursor.getColumnIndexOrThrow("makanan_favorit")),
                        bb = cursor.getInt(cursor.getColumnIndexOrThrow("bb")),
                        tb = cursor.getInt(cursor.getColumnIndexOrThrow("tb"))
                    )
                )
            } while (cursor.moveToNext())
        }

        cursor.close()
        return data
    }

    fun InsertBiodata(nama: String, tanggal: String, jenisKelamin: String, gender:String, alamat:String, hobi:String, makanan_favorit:String, bb:Int, tb: Int) : Long{
        val db = writableDatabase
        val values = ContentValues().apply {
            put("nama", nama)
            put("kelas", tanggal)
            put("tanggal_lahir", jenisKelamin)
            put("gender", gender)
            put("alamat", alamat)
            put("hobi", hobi)
            put("makanan_favorit", makanan_favorit)
            put("bb", bb)
            put("tb", tb)
        }

        return db.insert("biodata", null, values)
    }

    fun updateBiodata(id: Int, nama: String, tanggal: String, jenisKelamin: String, gender:String, alamat:String, hobi:String, makanan_favorit:String, bb:Int, tb:Int) : Int{
        val db = writableDatabase
        val values = ContentValues().apply {
            put("nama", nama)
            put("kelas", tanggal)
            put("tanggal_lahir", jenisKelamin)
            put("gender", gender)
            put("alamat", alamat)
            put("hobi", hobi)
            put("makanan_favorit", makanan_favorit)
            put("bb", bb)
            put("tb", tb)
        }

        return db.update("biodata", values, "id = ?", arrayOf(id.toString()))
    }

    fun deleteBiodata(id: Int) : Int{
        val db = writableDatabase
        return db.delete("biodata", "id = ?", arrayOf(id.toString()))
    }

}