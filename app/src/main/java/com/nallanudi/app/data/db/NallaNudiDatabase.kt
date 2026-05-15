package com.nallanudi.app.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.nallanudi.app.data.model.Term
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [Term::class], version = 1, exportSchema = false)
abstract class NallaNudiDatabase : RoomDatabase() {

    abstract fun termDao(): TermDao

    companion object {
        @Volatile
        private var INSTANCE: NallaNudiDatabase? = null

        fun getDatabase(context: Context): NallaNudiDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    NallaNudiDatabase::class.java,
                    "nallanudi_db"
                ).addCallback(object : Callback() {
                    override fun onCreate(db: SupportSQLiteDatabase) {
                        super.onCreate(db)
                        INSTANCE?.let { database ->
                            CoroutineScope(Dispatchers.IO).launch {
                                database.termDao().insertAll(PREPOPULATE_DATA)
                            }
                        }
                    }
                }).build()
                INSTANCE = instance
                instance
            }
        }

        val PREPOPULATE_DATA = listOf(
            // ── SCIENCE ──────────────────────────────────────────────
            Term(englishWord = "Photosynthesis", kannadaWord = "ದ್ಯುತಿಸಂಶ್ಲೇಷಣೆ",
                kannadaExplanation = "ಸಸ್ಯಗಳು ಸೂರ್ಯನ ಬೆಳಕನ್ನು ಉಪಯೋಗಿಸಿ ನೀರು ಮತ್ತು ಇಂಗಾಲದ ಡೈಆಕ್ಸೈಡ್‌ನಿಂದ ತಮ್ಮ ಆಹಾರವನ್ನು ತಯಾರಿಸಿಕೊಳ್ಳುವ ಪ್ರಕ್ರಿಯೆ.",
                example = "ಮರದ ಎಲೆಗಳು ಹಸಿರಾಗಿ ಕಾಣಿಸುವುದು ಇದೇ ಪ್ರಕ್ರಿಯೆಯಿಂದ.",
                subject = "SCIENCE", phonetic = "foh-toh-SIN-thuh-sis"),
            Term(englishWord = "Gravity", kannadaWord = "ಗುರುತ್ವಾಕರ್ಷಣೆ",
                kannadaExplanation = "ಭೂಮಿಯು ಪ್ರತಿಯೊಂದು ವಸ್ತುವನ್ನು ತನ್ನ ಕಡೆಗೆ ಸೆಳೆಯುವ ಶಕ್ತಿ.",
                example = "ನಾವು ಎಸೆದ ಚೆಂಡು ಮೇಲೆ ಹೋಗಿ ಕೆಳಗೆ ಬೀಳುವುದು ಗುರುತ್ವಾಕರ್ಷಣೆಯಿಂದ.",
                subject = "SCIENCE", phonetic = "GRAV-ih-tee"),
            Term(englishWord = "Osmosis", kannadaWord = "ಅಭಿಸರಣ",
                kannadaExplanation = "ನೀರಿನ ಅಣುಗಳು ಅರೆ-ಪ್ರವೇಶ್ಯ ಪೊರೆಯ ಮೂಲಕ ಕಡಿಮೆ ಸಾಂದ್ರತೆಯಿಂದ ಹೆಚ್ಚು ಸಾಂದ್ರತೆಯ ಕಡೆಗೆ ಚಲಿಸುವ ಪ್ರಕ್ರಿಯೆ.",
                example = "ಬದನೆಕಾಯಿಯನ್ನು ಉಪ್ಪಿನ ನೀರಿನಲ್ಲಿ ಹಾಕಿದಾಗ ಅದರ ನೀರು ಹೊರಗೆ ಬರುವುದು ಅಭಿಸರಣ.",
                subject = "SCIENCE", phonetic = "oz-MOH-sis"),
            Term(englishWord = "Mitosis", kannadaWord = "ಸಮ ವಿಭಜನೆ",
                kannadaExplanation = "ಒಂದು ಜೀವಕೋಶವು ಎರಡು ಸಮಾನ ಜೀವಕೋಶಗಳಾಗಿ ವಿಭಜನೆ ಹೊಂದುವ ಪ್ರಕ್ರಿಯೆ.",
                example = "ನಮ್ಮ ದೇಹದ ಗಾಯ ಗುಣವಾಗುವಾಗ ಹೊಸ ಕೋಶಗಳು ಮಿಟೋಸಿಸ್ ಮೂಲಕ ರೂಪಗೊಳ್ಳುತ್ತವೆ.",
                subject = "SCIENCE", phonetic = "my-TOH-sis"),
            Term(englishWord = "Evaporation", kannadaWord = "ಆವಿಯಾಗುವಿಕೆ",
                kannadaExplanation = "ದ್ರವ ರೂಪದ ನೀರು ಶಾಖದಿಂದ ಆವಿಯ ರೂಪಕ್ಕೆ ಬದಲಾಗುವ ಪ್ರಕ್ರಿಯೆ.",
                example = "ಬಿಸಿಲಿನಲ್ಲಿ ಒದ್ದೆ ಬಟ್ಟೆ ಒಣಗುವುದು ಆವಿಯಾಗುವಿಕೆಗೆ ಉದಾಹರಣೆ.",
                subject = "SCIENCE", phonetic = "ih-vap-uh-RAY-shun"),
            Term(englishWord = "Condensation", kannadaWord = "ತನಿಯಾಗುವಿಕೆ",
                kannadaExplanation = "ಆವಿ ಅಥವಾ ಅನಿಲ ತಂಪಾಗಿ ದ್ರವ ರೂಪಕ್ಕೆ ಬದಲಾಗುವ ಪ್ರಕ್ರಿಯೆ.",
                example = "ತಣ್ಣೀರಿನ ಲೋಟದ ಮೇಲೆ ನೀರಿನ ಹನಿ ಕಾಣಿಸುವುದು ತನಿಯಾಗುವಿಕೆ.",
                subject = "SCIENCE", phonetic = "kon-den-SAY-shun"),
            Term(englishWord = "Friction", kannadaWord = "ಘರ್ಷಣೆ",
                kannadaExplanation = "ಎರಡು ವಸ್ತುಗಳು ಒಂದರ ಮೇಲೊಂದು ತಿಕ್ಕಾಡುವಾಗ ಉಂಟಾಗುವ ವಿರೋಧಿ ಶಕ್ತಿ.",
                example = "ಬ್ರೇಕ್ ಹಾಕಿದಾಗ ವಾಹನ ನಿಲ್ಲುವುದು ಘರ್ಷಣೆಯಿಂದ.",
                subject = "SCIENCE", phonetic = "FRIK-shun"),
            Term(englishWord = "Atom", kannadaWord = "ಪರಮಾಣು",
                kannadaExplanation = "ಯಾವುದೇ ವಸ್ತುವಿನ ಅತ್ಯಂತ ಚಿಕ್ಕ ಘಟಕ, ಇದನ್ನು ಮತ್ತಷ್ಟು ವಿಭಜಿಸಲು ಸಾಧ್ಯವಿಲ್ಲ.",
                example = "ನೀರು H₂O ಆಗಿದ್ದು ಎರಡು ಹೈಡ್ರೋಜನ್ ಮತ್ತು ಒಂದು ಆಮ್ಲಜನಕ ಪರಮಾಣುಗಳಿಂದ ಆಗಿದೆ.",
                subject = "SCIENCE", phonetic = "AT-um"),
            Term(englishWord = "Nucleus", kannadaWord = "ಕೇಂದ್ರಕ",
                kannadaExplanation = "ಜೀವಕೋಶದ ಅಥವಾ ಪರಮಾಣುವಿನ ಕೇಂದ್ರ ಭಾಗ, ಇಲ್ಲಿ ವಂಶ ಮಾಹಿತಿ (DNA) ಇರುತ್ತದೆ.",
                example = "ಶಾಲೆಯಲ್ಲಿ ಪ್ರಾಂಶುಪಾಲರ ಕಛೇರಿಯಂತೆ ಕೇಂದ್ರಕ ಜೀವಕೋಶವನ್ನು ನಿಯಂತ್ರಿಸುತ್ತದೆ.",
                subject = "SCIENCE", phonetic = "NYOO-klee-us"),
            Term(englishWord = "Ecosystem", kannadaWord = "ಪರಿಸರ ವ್ಯವಸ್ಥೆ",
                kannadaExplanation = "ಒಂದು ಪ್ರದೇಶದ ಎಲ್ಲಾ ಜೀವಿಗಳು ಮತ್ತು ಅವುಗಳ ಪರಿಸರ ಒಟ್ಟಾಗಿ ಕೆಲಸ ಮಾಡುವ ವ್ಯವಸ್ಥೆ.",
                example = "ಕೆರೆಯಲ್ಲಿ ಮೀನು, ಕಪ್ಪೆ, ಪಾಚಿ ಮತ್ತು ನೀರು ಸೇರಿ ಒಂದು ಪರಿಸರ ವ್ಯವಸ್ಥೆ.",
                subject = "SCIENCE", phonetic = "EE-koh-sis-tem"),
            Term(englishWord = "Vaccine", kannadaWord = "ಲಸಿಕೆ",
                kannadaExplanation = "ರೋಗಗಳಿಂದ ರಕ್ಷಿಸಲು ದೇಹದ ರೋಗ ನಿರೋಧಕ ಶಕ್ತಿಯನ್ನು ಹೆಚ್ಚಿಸಲು ಕೊಡುವ ಔಷಧ.",
                example = "ಮಕ್ಕಳಿಗೆ ಪೋಲಿಯೊ ತಡೆಯಲು ಕೊಡುವ ಲಸಿಕೆ.",
                subject = "SCIENCE", phonetic = "VAK-seen"),
            Term(englishWord = "Chromosome", kannadaWord = "ವರ್ಣತಂತು",
                kannadaExplanation = "ಜೀವಕೋಶದ ಕೇಂದ್ರಕದಲ್ಲಿ ಇರುವ ದಾರದ ಆಕಾರದ ರಚನೆ, ಇದರಲ್ಲಿ ವಂಶವಾಹಿ (gene) ಮಾಹಿತಿ ಇರುತ್ತದೆ.",
                example = "ಮನುಷ್ಯನಲ್ಲಿ 46 ವರ್ಣತಂತುಗಳಿವೆ.",
                subject = "SCIENCE", phonetic = "KROH-muh-sohm"),
            Term(englishWord = "Refraction", kannadaWord = "ವಕ್ರೀಭವನ",
                kannadaExplanation = "ಬೆಳಕು ಒಂದು ಮಾಧ್ಯಮದಿಂದ ಇನ್ನೊಂದಕ್ಕೆ ಹಾದುಹೋಗುವಾಗ ದಿಕ್ಕು ಬದಲಾಗುವ ಪ್ರಕ್ರಿಯೆ.",
                example = "ನೀರಲ್ಲಿ ಇಟ್ಟ ಪೆನ್ಸಿಲ್ ಮುರಿದಂತೆ ಕಾಣುವುದು ವಕ್ರೀಭವನ.",
                subject = "SCIENCE", phonetic = "rih-FRAK-shun"),
            Term(englishWord = "Magnetic Field", kannadaWord = "ಕಾಂತ ಕ್ಷೇತ್ರ",
                kannadaExplanation = "ಆಯಸ್ಕಾಂತದ ಸುತ್ತ ಇರುವ ಅದೃಶ್ಯ ಶಕ್ತಿ ಪ್ರದೇಶ, ಇಲ್ಲಿ ಕಬ್ಬಿಣದ ವಸ್ತುಗಳು ಆಕರ್ಷಿತವಾಗುತ್ತವೆ.",
                example = "ಕಂಪಾಸ್ ಸೂಜಿ ಯಾವಾಗಲೂ ಉತ್ತರ-ದಕ್ಷಿಣ ತೋರಿಸುವುದು ಭೂಮಿಯ ಕಾಂತ ಕ್ಷೇತ್ರದಿಂದ.",
                subject = "SCIENCE", phonetic = "mag-NET-ik FEELD"),
            Term(englishWord = "Biodiversity", kannadaWord = "ಜೀವ ವೈವಿಧ್ಯತೆ",
                kannadaExplanation = "ಒಂದು ಪ್ರದೇಶದಲ್ಲಿ ವಿವಿಧ ಪ್ರಕಾರದ ಸಸ್ಯ, ಪ್ರಾಣಿ ಮತ್ತು ಜೀವಿಗಳ ವೈವಿಧ್ಯ.",
                example = "ಅರಣ್ಯದಲ್ಲಿ ಹಲವು ಜಾತಿಯ ಮರ, ಪ್ರಾಣಿ, ಪಕ್ಷಿ ಇರುವುದು ಜೀವ ವೈವಿಧ್ಯತೆ.",
                subject = "SCIENCE", phonetic = "by-oh-dye-VUR-sih-tee"),

            // ── MATH ─────────────────────────────────────────────────
            Term(englishWord = "Trigonometry", kannadaWord = "ತ್ರಿಕೋನಮಿತಿ",
                kannadaExplanation = "ತ್ರಿಕೋಣಗಳ ಕೋನ ಮತ್ತು ಬಾಹುಗಳ ನಡುವಿನ ಸಂಬಂಧವನ್ನು ಅಧ್ಯಯನ ಮಾಡುವ ಗಣಿತ ಶಾಖೆ.",
                example = "sin, cos, tan ಮೌಲ್ಯಗಳು ತ್ರಿಕೋನಮಿತಿಯ ಭಾಗ.",
                subject = "MATH", phonetic = "trig-uh-NOM-uh-tree"),
            Term(englishWord = "Quadratic Equation", kannadaWord = "ದ್ವಿಘಾತ ಸಮೀಕರಣ",
                kannadaExplanation = "x² ಯನ್ನು ಒಳಗೊಂಡ ಸಮೀಕರಣ. ax² + bx + c = 0 ರೂಪದಲ್ಲಿ ಇರುತ್ತದೆ.",
                example = "x² - 5x + 6 = 0 ಒಂದು ದ್ವಿಘಾತ ಸಮೀಕರಣ.",
                subject = "MATH", phonetic = "kwod-RAT-ik ih-KWAY-zhun"),
            Term(englishWord = "Probability", kannadaWord = "ಸಂಭಾವ್ಯತೆ",
                kannadaExplanation = "ಒಂದು ಘಟನೆ ಸಂಭವಿಸುವ ಸಾಧ್ಯತೆಯನ್ನು 0 ರಿಂದ 1 ರ ನಡುವೆ ಸಂಖ್ಯೆಯಲ್ಲಿ ವ್ಯಕ್ತಪಡಿಸುವ ರೀತಿ.",
                example = "ನಾಣ್ಯ ಎಸೆದಾಗ ತಲೆ ಬರುವ ಸಂಭಾವ್ಯತೆ ½ ಅಥವಾ 0.5.",
                subject = "MATH", phonetic = "prob-uh-BIL-ih-tee"),
            Term(englishWord = "Algebra", kannadaWord = "ಬೀಜಗಣಿತ",
                kannadaExplanation = "ಸಂಖ್ಯೆಗಳ ಬದಲು ಅಕ್ಷರಗಳನ್ನು (a, b, x, y) ಬಳಸಿ ಸಮಸ್ಯೆ ಬಿಡಿಸುವ ಗಣಿತ ಶಾಖೆ.",
                example = "x + 5 = 12 ಎಂದರೆ x = 7. ಇಲ್ಲಿ x ಅಜ್ಞಾತ ಸಂಖ್ಯೆ.",
                subject = "MATH", phonetic = "AL-jih-bruh"),
            Term(englishWord = "Geometry", kannadaWord = "ರೇಖಾಗಣಿತ",
                kannadaExplanation = "ಆಕಾರ, ಗಾತ್ರ, ಮತ್ತು ವಸ್ತುಗಳ ಸ್ಥಾನವನ್ನು ಅಧ್ಯಯನ ಮಾಡುವ ಗಣಿತ ಶಾಖೆ.",
                example = "ತ್ರಿಕೋಣ, ವೃತ್ತ, ಚತುರ್ಭುಜ ಇವು ರೇಖಾಗಣಿತದ ಆಕಾರಗಳು.",
                subject = "MATH", phonetic = "jee-OM-uh-tree"),
            Term(englishWord = "Integer", kannadaWord = "ಪೂರ್ಣಾಂಕ",
                kannadaExplanation = "ದಶಾಂಶ ಅಥವಾ ಭಿನ್ನ ಸಂಖ್ಯೆ ಇಲ್ಲದ ಸಂಪೂರ್ಣ ಸಂಖ್ಯೆ (ಧನ, ಋಣ ಅಥವಾ ಶೂನ್ಯ).",
                example = "...-3, -2, -1, 0, 1, 2, 3... ಎಲ್ಲವೂ ಪೂರ್ಣಾಂಕಗಳು.",
                subject = "MATH", phonetic = "IN-tih-jer"),
            Term(englishWord = "Fraction", kannadaWord = "ಭಿನ್ನ ಸಂಖ್ಯೆ",
                kannadaExplanation = "ಒಂದು ಸಂಪೂರ್ಣ ವಸ್ತುವಿನ ಭಾಗವನ್ನು ಸಂಖ್ಯೆಯಲ್ಲಿ ತೋರಿಸುವ ರೀತಿ.",
                example = "ಕಿತ್ತಳೆಯನ್ನು 4 ಭಾಗ ಮಾಡಿ 1 ತಿಂದರೆ ¼ ಭಿನ್ನ ಸಂಖ್ಯೆ.",
                subject = "MATH", phonetic = "FRAK-shun"),
            Term(englishWord = "Permutation", kannadaWord = "ಕ್ರಮಜೋಡಣೆ",
                kannadaExplanation = "ವಸ್ತುಗಳನ್ನು ಒಂದು ನಿರ್ದಿಷ್ಟ ಕ್ರಮದಲ್ಲಿ ಜೋಡಿಸುವ ವಿಧಾನಗಳ ಸಂಖ್ಯೆ.",
                example = "A, B, C ಮೂರು ಅಕ್ಷರಗಳನ್ನು ಜೋಡಿಸಲು 6 ಕ್ರಮಜೋಡಣೆಗಳಿವೆ.",
                subject = "MATH", phonetic = "pur-myoo-TAY-shun"),
            Term(englishWord = "Combination", kannadaWord = "ಸಂಯೋಜನೆ",
                kannadaExplanation = "ಕ್ರಮ ಲೆಕ್ಕಿಸದೆ ವಸ್ತುಗಳನ್ನು ಆಯ್ದುಕೊಳ್ಳುವ ವಿಧಾನಗಳ ಸಂಖ್ಯೆ.",
                example = "5 ಜನರಲ್ಲಿ 3 ಜನ ತಂಡ ಆಯ್ಕೆ - ಕ್ರಮ ಮುಖ್ಯವಲ್ಲ.",
                subject = "MATH", phonetic = "kom-bih-NAY-shun"),
            Term(englishWord = "Polynomial", kannadaWord = "ಬಹುಪದ",
                kannadaExplanation = "ಒಂದಕ್ಕಿಂತ ಹೆಚ್ಚು ಪದಗಳನ್ನು ಒಳಗೊಂಡ ಬೀಜಗಣಿತ ಅಭಿವ್ಯಕ್ತಿ.",
                example = "3x² + 2x - 5 ಒಂದು ಬಹುಪದ.",
                subject = "MATH", phonetic = "pol-ee-NOH-mee-ul"),
            Term(englishWord = "Logarithm", kannadaWord = "ಲಾಗರಿದಮ್",
                kannadaExplanation = "ಒಂದು ಸಂಖ್ಯೆಯನ್ನು ಪಡೆಯಲು ಮೂಲ ಸಂಖ್ಯೆಯನ್ನು ಎಷ್ಟು ಬಾರಿ ಗುಣಿಸಬೇಕು ಎಂದು ತೋರಿಸುವ ಗಣಿತ.",
                example = "log₁₀(100) = 2, ಅಂದರೆ 10² = 100.",
                subject = "MATH", phonetic = "LOG-uh-rith-um"),
            Term(englishWord = "Matrix", kannadaWord = "ಮ್ಯಾಟ್ರಿಕ್ಸ್ (ಸಾರಣಿ)",
                kannadaExplanation = "ಸಂಖ್ಯೆಗಳನ್ನು ಸಾಲು ಮತ್ತು ಅಂಕಣಗಳಲ್ಲಿ ಜೋಡಿಸಿ ಬರೆಯುವ ರೀತಿ.",
                example = "ಪ್ರಶ್ನೆ ಪತ್ರಿಕೆಯ ಅಂಕ ಪಟ್ಟಿ ಒಂದು ಸರಳ ಮ್ಯಾಟ್ರಿಕ್ಸ್.",
                subject = "MATH", phonetic = "MAY-triks"),
            Term(englishWord = "Derivative", kannadaWord = "ವ್ಯುತ್ಪನ್ನ",
                kannadaExplanation = "ಒಂದು ಫಲನದ ಬದಲಾಗುವ ವೇಗ ಅಥವಾ ಇಳಿಜಾರನ್ನು ಅಳೆಯುವ ಸೂತ್ರ.",
                example = "ವಾಹನದ ವೇಗ ಹೆಚ್ಚಾಗುವ ದರ ವ್ಯುತ್ಪನ್ನದ ಉದಾಹರಣೆ.",
                subject = "MATH", phonetic = "dih-RIV-uh-tiv"),
            Term(englishWord = "Hypothesis", kannadaWord = "ಊಹೆ / ಅನುಮಾನ",
                kannadaExplanation = "ಸಾಬೀತಾಗಬೇಕಾದ ಒಂದು ಊಹೆ ಅಥವಾ ಪ್ರಶ್ನೆ.",
                example = "\"ಹೆಚ್ಚು ಓದಿದರೆ ಹೆಚ್ಚು ಅಂಕ ಬರುತ್ತದೆ\" ಇದೊಂದು ಊಹೆ.",
                subject = "MATH", phonetic = "hy-POTH-uh-sis"),
            Term(englishWord = "Arithmetic", kannadaWord = "ಅಂಕಗಣಿತ",
                kannadaExplanation = "ಕೂಡಿಸುವುದು, ಕಳೆಯುವುದು, ಗುಣಿಸುವುದು ಮತ್ತು ಭಾಗಿಸುವುದು - ಮೂಲ ಗಣಿತ ಕ್ರಿಯೆಗಳ ಅಧ್ಯಯನ.",
                example = "2 + 3 = 5, 10 ÷ 2 = 5 ಅಂಕಗಣಿತದ ಉದಾಹರಣೆಗಳು.",
                subject = "MATH", phonetic = "uh-RITH-muh-tik"),

            // ── COMMERCE ─────────────────────────────────────────────
            Term(englishWord = "Depreciation", kannadaWord = "ಮೌಲ್ಯ ಕ್ಷೀಣತೆ",
                kannadaExplanation = "ಕಾಲಾಂತರದಲ್ಲಿ ಒಂದು ವಸ್ತುವಿನ ಬೆಲೆ ಕಡಿಮೆ ಆಗುವ ಪ್ರಕ್ರಿಯೆ.",
                example = "ಹೊಸ ಕಾರು ಕೊಂಡ 5 ವರ್ಷ ನಂತರ ಅದರ ಬೆಲೆ ಕಡಿಮೆ ಆಗುವುದು.",
                subject = "COMMERCE", phonetic = "dih-pree-shee-AY-shun"),
            Term(englishWord = "Balance Sheet", kannadaWord = "ಶೇಷ ಪತ್ರಿಕೆ",
                kannadaExplanation = "ಒಂದು ನಿರ್ದಿಷ್ಟ ದಿನದಂದು ವ್ಯಾಪಾರದ ಆಸ್ತಿ ಮತ್ತು ಹೊಣೆಗಾರಿಕೆ ತೋರಿಸುವ ಲೆಕ್ಕ ಪಟ್ಟಿ.",
                example = "ಅಂಗಡಿಯಲ್ಲಿ ಇರುವ ಸಾಮಾನು ಮತ್ತು ಸಾಲ ಎಷ್ಟು ಎಂದು ಶೇಷ ಪತ್ರಿಕೆ ತೋರಿಸುತ್ತದೆ.",
                subject = "COMMERCE", phonetic = "BAL-uns SHEET"),
            Term(englishWord = "Dividend", kannadaWord = "ಲಾಭಾಂಶ",
                kannadaExplanation = "ಕಂಪನಿಯ ಲಾಭದಲ್ಲಿ ಷೇರುದಾರರಿಗೆ ಕೊಡಲಾಗುವ ಪಾಲು.",
                example = "₹100 ಷೇರಿಗೆ ₹10 ಲಾಭಾಂಶ ಕೊಟ್ಟರೆ 10% ಲಾಭಾಂಶ.",
                subject = "COMMERCE", phonetic = "DIV-ih-dend"),
            Term(englishWord = "Inflation", kannadaWord = "ಹಣದುಬ್ಬರ",
                kannadaExplanation = "ಕಾಲಾಂತರದಲ್ಲಿ ವಸ್ತುಗಳ ಬೆಲೆ ಸಾಮಾನ್ಯವಾಗಿ ಹೆಚ್ಚಾಗುವ ಪ್ರಕ್ರಿಯೆ.",
                example = "5 ವರ್ಷ ಹಿಂದೆ ₹20 ಕ್ಕೆ ಸಿಗುತ್ತಿದ್ದ ಮಸಾಲೆ ದೋಸೆ ಈಗ ₹50 ಆಗಿದೆ.",
                subject = "COMMERCE", phonetic = "in-FLAY-shun"),
            Term(englishWord = "Liability", kannadaWord = "ಹೊಣೆಗಾರಿಕೆ / ಸಾಲ",
                kannadaExplanation = "ವ್ಯಾಪಾರ ಅಥವಾ ವ್ಯಕ್ತಿ ಇತರರಿಗೆ ಕೊಡಬೇಕಾದ ಹಣ ಅಥವಾ ಜವಾಬ್ದಾರಿ.",
                example = "ಬ್ಯಾಂಕ್‌ನಿಂದ ತೆಗೆದ ಸಾಲ ಒಂದು ಹೊಣೆಗಾರಿಕೆ.",
                subject = "COMMERCE", phonetic = "ly-uh-BIL-ih-tee"),
            Term(englishWord = "Asset", kannadaWord = "ಆಸ್ತಿ",
                kannadaExplanation = "ವ್ಯಾಪಾರ ಅಥವಾ ವ್ಯಕ್ತಿ ಹೊಂದಿರುವ ಮೌಲ್ಯವಿರುವ ವಸ್ತು ಅಥವಾ ಆಸ್ತಿ.",
                example = "ಕಟ್ಟಡ, ಯಂತ್ರ, ಹಣ - ಇವೆಲ್ಲ ವ್ಯಾಪಾರದ ಆಸ್ತಿ.",
                subject = "COMMERCE", phonetic = "AS-et"),
            Term(englishWord = "Revenue", kannadaWord = "ಆದಾಯ",
                kannadaExplanation = "ವ್ಯಾಪಾರ ಮಾಡಿ ಸಿಕ್ಕ ಒಟ್ಟು ಹಣ, ಖರ್ಚು ಕಳೆಯುವ ಮೊದಲು.",
                example = "ಅಂಗಡಿಯಲ್ಲಿ ಒಂದು ದಿನ ₹5000 ಮಾರಾಟ ಆದರೆ ₹5000 ಆದಾಯ.",
                subject = "COMMERCE", phonetic = "REV-eh-nyoo"),
            Term(englishWord = "Audit", kannadaWord = "ಲೆಕ್ಕ ಪರಿಶೀಲನೆ",
                kannadaExplanation = "ಸ್ವತಂತ್ರ ತಜ್ಞರು ವ್ಯಾಪಾರದ ಆರ್ಥಿಕ ದಾಖಲೆಗಳನ್ನು ಪರಿಶೀಲಿಸುವ ಪ್ರಕ್ರಿಯೆ.",
                example = "ಸರ್ಕಾರ ಪ್ರತಿ ವರ್ಷ ಕಂಪನಿಗಳ ಲೆಕ್ಕ ಪರಿಶೀಲನೆ ಮಾಡಿಸುತ್ತದೆ.",
                subject = "COMMERCE", phonetic = "AW-dit"),
            Term(englishWord = "Debit", kannadaWord = "ಡೆಬಿಟ್ (ಖರ್ಚು ಕಡೆ)",
                kannadaExplanation = "ಲೆಕ್ಕ ಪುಸ್ತಕದಲ್ಲಿ ಹಣ ಬಂದಾಗ ಅಥವಾ ಸ್ವತ್ತು ಹೆಚ್ಚಾದಾಗ ಬರೆಯುವ ಕಡೆ.",
                example = "ಬ್ಯಾಂಕ್ ಖಾತೆಯಿಂದ ₹500 ತೆಗೆದರೆ ಡೆಬಿಟ್.",
                subject = "COMMERCE", phonetic = "DEB-it"),
            Term(englishWord = "Credit", kannadaWord = "ಕ್ರೆಡಿಟ್ (ಆದಾಯ ಕಡೆ)",
                kannadaExplanation = "ಲೆಕ್ಕ ಪುಸ್ತಕದಲ್ಲಿ ಹಣ ಹೋದಾಗ ಅಥವಾ ಹೊಣೆ ಹೆಚ್ಚಾದಾಗ ಬರೆಯುವ ಕಡೆ.",
                example = "ಬ್ಯಾಂಕ್ ಖಾತೆಗೆ ₹1000 ಜಮೆ ಆದರೆ ಕ್ರೆಡಿಟ್.",
                subject = "COMMERCE", phonetic = "KRED-it"),
            Term(englishWord = "Capital", kannadaWord = "ಬಂಡವಾಳ",
                kannadaExplanation = "ವ್ಯಾಪಾರ ಶುರು ಮಾಡಲು ಹಾಕಿದ ಹಣ ಅಥವಾ ಮಾಲೀಕ ಹೂಡಿದ ಹಣ.",
                example = "ಅಂಗಡಿ ಶುರು ಮಾಡಲು ₹50,000 ತಂದರೆ ಅದು ಬಂಡವಾಳ.",
                subject = "COMMERCE", phonetic = "KAP-ih-tul"),
            Term(englishWord = "GST", kannadaWord = "ಸರಕು ಮತ್ತು ಸೇವಾ ತೆರಿಗೆ",
                kannadaExplanation = "ಭಾರತದಲ್ಲಿ ಸರಕು ಮತ್ತು ಸೇವೆಗಳ ಮೇಲೆ ವಿಧಿಸಲಾಗುವ ಒಂದು ತೆರಿಗೆ.",
                example = "ಅಂಗಡಿಯಲ್ಲಿ ₹100 ವಸ್ತು ಕೊಂಡರೆ 18% GST ಸೇರಿ ₹118 ತೆರಬೇಕು.",
                subject = "COMMERCE", phonetic = "jee-es-tee"),
            Term(englishWord = "Interest Rate", kannadaWord = "ಬಡ್ಡಿ ದರ",
                kannadaExplanation = "ಸಾಲ ಪಡೆದ ಹಣದ ಮೇಲೆ ಕೊಡಬೇಕಾದ ಹೆಚ್ಚುವರಿ ಹಣದ ಶೇಕಡಾವಾರು.",
                example = "₹10,000 ಸಾಲಕ್ಕೆ 10% ಬಡ್ಡಿ ದರ ಅಂದರೆ ₹1000 ಬಡ್ಡಿ.",
                subject = "COMMERCE", phonetic = "IN-trest RAYT"),
            Term(englishWord = "Monopoly", kannadaWord = "ಏಕಸ್ವಾಮ್ಯ",
                kannadaExplanation = "ಒಂದೇ ವ್ಯಾಪಾರಸ್ಥ ಅಥವಾ ಕಂಪನಿ ಇಡೀ ಮಾರುಕಟ್ಟೆಯನ್ನು ನಿಯಂತ್ರಿಸುವ ಸ್ಥಿತಿ.",
                example = "ಹಿಂದೆ ಭಾರತದಲ್ಲಿ ದೂರಸಂಪರ್ಕ ಸೇವೆ BSNL ಒಂದೇ ಇತ್ತು - ಅದು ಏಕಸ್ವಾಮ್ಯ.",
                subject = "COMMERCE", phonetic = "muh-NOP-uh-lee")
        )
    }
}
