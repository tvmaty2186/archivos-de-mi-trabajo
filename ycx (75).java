package com.bytedance.sdk.openadsdk.pmi.ycx;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.utils.thx;
import com.bytedance.sdk.openadsdk.oty.sya;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx extends SQLiteOpenHelper {
    private static volatile ycx zb;
    final Context ycx;

    private ycx(Context context, String str) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
        this.ycx = context;
    }

    private static ycx sya() {
        if (zb == null) {
            synchronized (ycx.class) {
                try {
                    if (zb == null) {
                        if (thx.ycx(com.bytedance.sdk.openadsdk.pmi.ycx.ycx())) {
                            zb = new ycx(com.bytedance.sdk.openadsdk.pmi.ycx.ycx(), "pag_monitor.db");
                        } else {
                            zb = new ycx(com.bytedance.sdk.openadsdk.pmi.ycx.ycx(), "pag_monitor_" + thx.sya(com.bytedance.sdk.openadsdk.pmi.ycx.ycx()) + ".db");
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zb;
    }

    private void ycx(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> arrayListZb = zb(sQLiteDatabase);
        if (arrayListZb == null || arrayListZb.size() <= 0) {
            return;
        }
        int size = arrayListZb.size();
        int i2 = 0;
        while (i2 < size) {
            String str = arrayListZb.get(i2);
            i2++;
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str + " ;");
        }
    }

    private ArrayList<String> zb(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("select name from sqlite_master where type='table' order by name", null);
            if (cursorRawQuery != null) {
                while (cursorRawQuery.moveToNext()) {
                    String string = cursorRawQuery.getString(0);
                    if (!string.equals("android_metadata") && !string.equals("sqlite_sequence")) {
                        arrayList.add(string);
                    }
                }
                cursorRawQuery.close();
            }
            return arrayList;
        } catch (Exception e) {
            sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EeriFP4T/bB74=", "duEjnBeze/SxZt5JiT6wLVXGKJkTuXs=", "V+c+gSeeXcaCRtJO", 179);
            htf.sya("MonitorSQLiteOpenHelper", e.getMessage());
            return arrayList;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS monitor_table (_id INTEGER PRIMARY KEY AUTOINCREMENT,sdk_version TEXT ,scene TEXT ,start_count INTEGER default 0 , success_count INTEGER default 0  , fail_count INTEGER default 0  , rit TEXT  , tag TEXT  , label TEXT  , timestamp INTEGER default 0 ,mediation TEXT  , is_init INTEGER , extra TEXT )");
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EeriFP4T/bB74=", "duEjnBeze/SxZt5JiT6wLVXGKJkTuXs=", "VOAOhwa9fcI=", Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
            Log.e("MonitorSQLiteOpenHelper", th.getMessage());
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        try {
            if (i2 <= i3) {
                onCreate(sQLiteDatabase);
            } else {
                ycx(sQLiteDatabase);
                onCreate(sQLiteDatabase);
            }
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EeriFP4T/bB74=", "duEjnBeze/SxZt5JiT6wLVXGKJkTuXs=", "VOAJmhSybtWBTtI=", 147);
        }
    }

    public static SQLiteDatabase ycx() {
        try {
            ycx ycxVarSya = sya();
            if (ycxVarSya == null) {
                return null;
            }
            SQLiteDatabase writableDatabase = ycxVarSya.getWritableDatabase();
            if (writableDatabase.isOpen()) {
                return writableDatabase;
            }
            return null;
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EeriFP4T/bB74=", "duEjnBeze/SxZt5JiT6wLVXGKJkTuXs=", "XOs5uAyyYNOPWOBPhQWhKlfrCZQXvWvGk08=", 75);
            Log.i("MonitorSQLiteOpenHelper", th.getMessage());
            return null;
        }
    }

    public static SQLiteDatabase zb() {
        try {
            ycx ycxVarSya = sya();
            if (ycxVarSya == null) {
                return null;
            }
            SQLiteDatabase readableDatabase = ycxVarSya.getReadableDatabase();
            if (readableDatabase.isOpen()) {
                return readableDatabase;
            }
            return null;
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EeriFP4T/bB74=", "duEjnBeze/SxZt5JiT6wLVXGKJkTuXs=", "XOs5uAyyYNOPWOVYjRWhKlfrCZQXvWvGk08=", 91);
            Log.i("MonitorSQLiteOpenHelper", th.getMessage());
            return null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
    }
}
