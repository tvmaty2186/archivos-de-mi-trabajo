package com.bytedance.ycx.ycx;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import defpackage.ij6;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya extends SQLiteOpenHelper {
    private final Context ycx;
    private final ConcurrentHashMap<Class<? extends com.bytedance.ycx.ycx>, ul<? extends com.bytedance.ycx.ycx>> zb;

    public sya(Context context, zb zbVar, com.bytedance.ycx.sya.lud ludVar) {
        super(context, ycx("events_" + ludVar.sya()), (SQLiteDatabase.CursorFactory) null, 1);
        this.ycx = context;
        this.zb = zbVar.zb();
        setWriteAheadLoggingEnabled(ludVar.lt());
    }

    private void ycx(SQLiteDatabase sQLiteDatabase) {
        for (ul<? extends com.bytedance.ycx.ycx> ulVar : this.zb.values()) {
            try {
                sQLiteDatabase.execSQL(ulVar.ul());
                String strFby = ulVar.fby();
                String str = "CREATE INDEX IF NOT EXISTS idx_" + strFby + "_data_id ON " + strFby + " (data_id);";
                String str2 = "CREATE INDEX IF NOT EXISTS idx_" + strFby + "_create_time ON " + strFby + " (create_time);";
                sQLiteDatabase.execSQL(str);
                sQLiteDatabase.execSQL(str2);
                sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS idx_" + strFby + "_priority ON " + strFby + " (priority);");
            } catch (Exception unused) {
            }
        }
    }

    private void zb(SQLiteDatabase sQLiteDatabase) {
        Iterator<ul<? extends com.bytedance.ycx.ycx>> it = this.zb.values().iterator();
        while (it.hasNext()) {
            try {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS ".concat(String.valueOf(it.next().fby())));
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
        super.onConfigure(sQLiteDatabase);
        try {
            if (sQLiteDatabase.isWriteAheadLoggingEnabled()) {
                sQLiteDatabase.execSQL("PRAGMA synchronous = NORMAL;");
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        ycx(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        if (i2 > i3) {
            zb(sQLiteDatabase);
            ycx(sQLiteDatabase);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        if (i2 > i3) {
            zb(sQLiteDatabase);
        }
        ycx(sQLiteDatabase);
    }

    private static String ycx(String str) {
        StringBuilder sbS = ij6.s(str, "_");
        sbS.append(com.bytedance.ycx.ycx.zb.zb.ycx());
        return sbS.toString();
    }
}
