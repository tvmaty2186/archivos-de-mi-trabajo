package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.SystemClock;
import com.newleaf.app.android.victor.config.ExtrasKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class kdc extends ucc {
    public final wac d;
    public boolean e;

    public kdc(oec oecVar) {
        super(oecVar);
        this.d = new wac(this, ((oec) this.b).a);
    }

    public static long P(SQLiteDatabase sQLiteDatabase) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = sQLiteDatabase.query("messages", new String[]{"rowid"}, "type=?", new String[]{ExtrasKt.KISS_TYPE_COMIC_STR}, null, null, "rowid desc", "1");
            if (!cursorQuery.moveToFirst()) {
                cursorQuery.close();
                return -1L;
            }
            long j = cursorQuery.getLong(0);
            cursorQuery.close();
            return j;
        } catch (Throwable th) {
            if (cursorQuery == null) {
                throw th;
            }
            cursorQuery.close();
            throw th;
        }
    }

    @Override // defpackage.ucc
    public final boolean M() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x015e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0163  */
    /* JADX WARN: Code duplicated, block: B:110:0x00fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x007d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x009f A[Catch: all -> 0x0060, SQLiteException -> 0x0064, SQLiteDatabaseLockedException -> 0x0068, SQLiteFullException -> 0x00c7, TRY_LEAVE, TryCatch #0 {all -> 0x0060, blocks: (B:25:0x0055, B:27:0x005b, B:40:0x007d, B:42:0x009f, B:44:0x00a7, B:46:0x00af, B:58:0x00cf), top: B:107:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:60:0x00da  */
    /* JADX WARN: Code duplicated, block: B:75:0x0103 A[Catch: all -> 0x0107, TryCatch #4 {all -> 0x0107, blocks: (B:73:0x00fd, B:75:0x0103, B:78:0x010b), top: B:110:0x00fd }] */
    /* JADX WARN: Code duplicated, block: B:80:0x011c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0121  */
    /* JADX WARN: Code duplicated, block: B:88:0x0130  */
    /* JADX WARN: Code duplicated, block: B:90:0x0135  */
    /* JADX WARN: Code duplicated, block: B:95:0x014d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0152  */
    public final boolean Q(int i2, byte[] bArr) {
        SQLiteDatabase sQLiteDatabaseT;
        boolean z;
        boolean z2;
        Cursor cursorRawQuery;
        long j;
        long j2;
        long jDelete;
        I();
        boolean z3 = false;
        z3 = false;
        if (!this.e) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("type", Integer.valueOf(i2));
            contentValues.put("entry", bArr);
            int i3 = 0;
            int i4 = 5;
            for (int i5 = 5; i3 < i5; i5 = 5) {
                Cursor cursor = null;
                cursor = null;
                cursor = null;
                cursor = null;
                cursor = null;
                Cursor cursor2 = null;
                Cursor cursor3 = null;
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    sQLiteDatabaseT = T();
                    if (sQLiteDatabaseT != null) {
                        try {
                            try {
                                sQLiteDatabaseT.beginTransaction();
                                cursorRawQuery = sQLiteDatabaseT.rawQuery("select count(1) from messages", null);
                                if (cursorRawQuery == null) {
                                    j = 0;
                                    if (j >= 100000) {
                                        zzj().g.a("Data loss, local db full");
                                        j2 = 100001 - j;
                                        jDelete = sQLiteDatabaseT.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", new String[]{Long.toString(j2)});
                                        if (jDelete != j2) {
                                            pdc pdcVar = zzj().g;
                                            z = z3 ? 1 : 0;
                                            z2 = true;
                                            pdcVar.d("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j2), Long.valueOf(jDelete), Long.valueOf(j2 - jDelete));
                                        } else {
                                            z = z3 ? 1 : 0;
                                            z2 = true;
                                        }
                                    } else {
                                        z = z3 ? 1 : 0;
                                        z2 = true;
                                    }
                                    sQLiteDatabaseT.insertOrThrow("messages", null, contentValues);
                                    sQLiteDatabaseT.setTransactionSuccessful();
                                    sQLiteDatabaseT.endTransaction();
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    sQLiteDatabaseT.close();
                                    return z2;
                                }
                                try {
                                    try {
                                        try {
                                            if (cursorRawQuery.moveToFirst()) {
                                                j = cursorRawQuery.getLong(z3 ? 1 : 0);
                                            } else {
                                                j = 0;
                                            }
                                            if (j >= 100000) {
                                                try {
                                                    zzj().g.a("Data loss, local db full");
                                                    j2 = 100001 - j;
                                                    jDelete = sQLiteDatabaseT.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", new String[]{Long.toString(j2)});
                                                    if (jDelete != j2) {
                                                        pdc pdcVar2 = zzj().g;
                                                        z = z3 ? 1 : 0;
                                                        try {
                                                            try {
                                                                z2 = true;
                                                                try {
                                                                    pdcVar2.d("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j2), Long.valueOf(jDelete), Long.valueOf(j2 - jDelete));
                                                                } catch (SQLiteFullException e) {
                                                                    e = e;
                                                                    cursor3 = cursorRawQuery;
                                                                    zzj().g.b("Error writing entry; local database full", e);
                                                                    this.e = true;
                                                                    if (cursor3 != null) {
                                                                        cursor3.close();
                                                                    }
                                                                    if (sQLiteDatabaseT != null) {
                                                                        sQLiteDatabaseT.close();
                                                                    }
                                                                    i3++;
                                                                    z3 = z;
                                                                } catch (SQLiteException e2) {
                                                                    e = e2;
                                                                    sQLiteDatabase = sQLiteDatabaseT;
                                                                    if (sQLiteDatabase != null) {
                                                                        if (sQLiteDatabase.inTransaction()) {
                                                                            sQLiteDatabase.endTransaction();
                                                                        }
                                                                    }
                                                                    zzj().g.b("Error writing entry to local database", e);
                                                                    this.e = z2;
                                                                    if (cursorRawQuery != null) {
                                                                        cursorRawQuery.close();
                                                                    }
                                                                    if (sQLiteDatabase != null) {
                                                                        sQLiteDatabase.close();
                                                                    }
                                                                    i3++;
                                                                    z3 = z;
                                                                }
                                                            } catch (SQLiteDatabaseLockedException unused) {
                                                                cursor2 = cursorRawQuery;
                                                                SystemClock.sleep(i4);
                                                                i4 += 20;
                                                                if (cursor2 != null) {
                                                                    cursor2.close();
                                                                }
                                                                if (sQLiteDatabaseT != null) {
                                                                    sQLiteDatabaseT.close();
                                                                }
                                                                i3++;
                                                                z3 = z;
                                                            }
                                                        } catch (SQLiteFullException e3) {
                                                            e = e3;
                                                            cursor3 = cursorRawQuery;
                                                            zzj().g.b("Error writing entry; local database full", e);
                                                            this.e = true;
                                                            if (cursor3 != null) {
                                                                cursor3.close();
                                                            }
                                                            if (sQLiteDatabaseT != null) {
                                                                sQLiteDatabaseT.close();
                                                            }
                                                            i3++;
                                                            z3 = z;
                                                        } catch (SQLiteException e4) {
                                                            e = e4;
                                                            z2 = true;
                                                            sQLiteDatabase = sQLiteDatabaseT;
                                                            if (sQLiteDatabase != null) {
                                                                if (sQLiteDatabase.inTransaction()) {
                                                                    sQLiteDatabase.endTransaction();
                                                                }
                                                            }
                                                            zzj().g.b("Error writing entry to local database", e);
                                                            this.e = z2;
                                                            if (cursorRawQuery != null) {
                                                                cursorRawQuery.close();
                                                            }
                                                            if (sQLiteDatabase != null) {
                                                                sQLiteDatabase.close();
                                                            }
                                                            i3++;
                                                            z3 = z;
                                                        }
                                                    } else {
                                                        z = z3 ? 1 : 0;
                                                        z2 = true;
                                                    }
                                                } catch (SQLiteFullException e5) {
                                                    e = e5;
                                                    z = z3 ? 1 : 0;
                                                }
                                            } else {
                                                z = z3 ? 1 : 0;
                                                z2 = true;
                                            }
                                            sQLiteDatabaseT.insertOrThrow("messages", null, contentValues);
                                            sQLiteDatabaseT.setTransactionSuccessful();
                                            sQLiteDatabaseT.endTransaction();
                                            if (cursorRawQuery != null) {
                                                cursorRawQuery.close();
                                            }
                                            sQLiteDatabaseT.close();
                                            return z2;
                                        } catch (Throwable th) {
                                            th = th;
                                            cursor = cursorRawQuery;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            if (sQLiteDatabaseT != null) {
                                                sQLiteDatabaseT.close();
                                            }
                                            throw th;
                                        }
                                    } catch (SQLiteFullException e6) {
                                        e = e6;
                                        z = z3 ? 1 : 0;
                                        cursor3 = cursorRawQuery;
                                        zzj().g.b("Error writing entry; local database full", e);
                                        this.e = true;
                                        if (cursor3 != null) {
                                            cursor3.close();
                                        }
                                        if (sQLiteDatabaseT != null) {
                                            sQLiteDatabaseT.close();
                                        }
                                        i3++;
                                        z3 = z;
                                    }
                                } catch (SQLiteDatabaseLockedException unused2) {
                                    z = z3 ? 1 : 0;
                                    cursor2 = cursorRawQuery;
                                    SystemClock.sleep(i4);
                                    i4 += 20;
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    if (sQLiteDatabaseT != null) {
                                        sQLiteDatabaseT.close();
                                    }
                                    i3++;
                                    z3 = z;
                                } catch (SQLiteException e7) {
                                    e = e7;
                                    z = z3 ? 1 : 0;
                                    z2 = true;
                                    sQLiteDatabase = sQLiteDatabaseT;
                                    if (sQLiteDatabase != null) {
                                        if (sQLiteDatabase.inTransaction()) {
                                            sQLiteDatabase.endTransaction();
                                        }
                                    }
                                    zzj().g.b("Error writing entry to local database", e);
                                    this.e = z2;
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    if (sQLiteDatabase != null) {
                                        sQLiteDatabase.close();
                                    }
                                    i3++;
                                    z3 = z;
                                }
                            } catch (SQLiteDatabaseLockedException unused3) {
                                z = z3 ? 1 : 0;
                            }
                        } catch (SQLiteFullException e8) {
                            e = e8;
                            z = z3 ? 1 : 0;
                        } catch (SQLiteException e9) {
                            e = e9;
                            z = z3 ? 1 : 0;
                            z2 = true;
                            cursorRawQuery = null;
                        }
                        if (cursor != null) {
                            cursor.close();
                        }
                        if (sQLiteDatabaseT != null) {
                            sQLiteDatabaseT.close();
                        }
                        throw th;
                    }
                    try {
                        try {
                            this.e = true;
                            if (sQLiteDatabaseT != null) {
                                sQLiteDatabaseT.close();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (SQLiteFullException e10) {
                        e = e10;
                        z = z3 ? 1 : 0;
                        zzj().g.b("Error writing entry; local database full", e);
                        this.e = true;
                        if (cursor3 != null) {
                            cursor3.close();
                        }
                        if (sQLiteDatabaseT != null) {
                            sQLiteDatabaseT.close();
                        }
                        i3++;
                        z3 = z;
                    } catch (SQLiteException e11) {
                        e = e11;
                        z = z3 ? 1 : 0;
                        cursorRawQuery = null;
                        z2 = true;
                        sQLiteDatabase = sQLiteDatabaseT;
                        if (sQLiteDatabase != null) {
                            try {
                                if (sQLiteDatabase.inTransaction()) {
                                    sQLiteDatabase.endTransaction();
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                sQLiteDatabaseT = sQLiteDatabase;
                                cursor = cursorRawQuery;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                if (sQLiteDatabaseT != null) {
                                    sQLiteDatabaseT.close();
                                }
                                throw th;
                            }
                        }
                        zzj().g.b("Error writing entry to local database", e);
                        this.e = z2;
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        if (sQLiteDatabase != null) {
                            sQLiteDatabase.close();
                        }
                        i3++;
                        z3 = z;
                    }
                    z = z3 ? 1 : 0;
                } catch (SQLiteDatabaseLockedException unused4) {
                    z = z3 ? 1 : 0;
                    sQLiteDatabaseT = null;
                } catch (SQLiteFullException e12) {
                    e = e12;
                    z = z3 ? 1 : 0;
                    sQLiteDatabaseT = null;
                } catch (SQLiteException e13) {
                    e = e13;
                    z = z3 ? 1 : 0;
                    z2 = true;
                    cursorRawQuery = null;
                } catch (Throwable th4) {
                    th = th4;
                    sQLiteDatabaseT = null;
                }
                SystemClock.sleep(i4);
                i4 += 20;
                if (cursor2 != null) {
                    cursor2.close();
                }
                if (sQLiteDatabaseT != null) {
                    sQLiteDatabaseT.close();
                }
                i3++;
                z3 = z;
            }
            boolean z4 = z3 ? 1 : 0;
            zzj().o.a("Failed to write entry to local database");
            return z4;
        }
        return z3;
    }

    public final void R() {
        int iDelete;
        I();
        try {
            SQLiteDatabase sQLiteDatabaseT = T();
            if (sQLiteDatabaseT == null || (iDelete = sQLiteDatabaseT.delete("messages", null, null)) <= 0) {
                return;
            }
            zzj().o.b("Reset local analytics data. records", Integer.valueOf(iDelete));
        } catch (SQLiteException e) {
            zzj().g.b("Error resetting local analytics data. error", e);
        }
    }

    public final boolean S() {
        I();
        if (!this.e && ((oec) this.b).a.getDatabasePath("google_app_measurement_local.db").exists()) {
            int i2 = 5;
            for (int i3 = 0; i3 < 5; i3++) {
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    try {
                        try {
                            SQLiteDatabase sQLiteDatabaseT = T();
                            if (sQLiteDatabaseT != null) {
                                sQLiteDatabaseT.beginTransaction();
                                sQLiteDatabaseT.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                                sQLiteDatabaseT.setTransactionSuccessful();
                                sQLiteDatabaseT.endTransaction();
                                sQLiteDatabaseT.close();
                                return true;
                            }
                            this.e = true;
                            if (sQLiteDatabaseT != null) {
                                sQLiteDatabaseT.close();
                            }
                        } catch (SQLiteException e) {
                            if (0 != 0) {
                                try {
                                    if (sQLiteDatabase.inTransaction()) {
                                        sQLiteDatabase.endTransaction();
                                    }
                                } catch (Throwable th) {
                                    if (0 != 0) {
                                        sQLiteDatabase.close();
                                    }
                                    throw th;
                                }
                            }
                            zzj().g.b("Error deleting app launch break from local database", e);
                            this.e = true;
                            if (0 != 0) {
                                sQLiteDatabase.close();
                            }
                        }
                    } catch (SQLiteDatabaseLockedException unused) {
                        SystemClock.sleep(i2);
                        i2 += 20;
                        if (0 != 0) {
                            sQLiteDatabase.close();
                        }
                    }
                } catch (SQLiteFullException e2) {
                    zzj().g.b("Error deleting app launch break from local database", e2);
                    this.e = true;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                }
            }
            zzj().j.a("Error deleting app launch break from local database in reasonable time");
            return false;
        }
        return false;
    }

    public final SQLiteDatabase T() {
        if (this.e) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.d.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.e = true;
        return null;
    }
}
