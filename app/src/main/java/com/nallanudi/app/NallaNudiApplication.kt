package com.nallanudi.app

import android.app.Application
import com.nallanudi.app.data.db.NallaNudiDatabase
import com.nallanudi.app.data.repository.TermRepository

class NallaNudiApplication : Application() {
    val database by lazy { NallaNudiDatabase.getDatabase(this) }
    val repository by lazy { TermRepository(database.termDao()) }
}
