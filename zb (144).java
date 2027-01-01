package com.bytedance.sdk.component.lt.ycx.ycx.ycx;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.appsflyer.AppsFlyerProperties;
import com.bytedance.sdk.component.lt.ycx.ul;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
class zb {
    private C0073zb ycx;
    private Context zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class ycx extends AbstractCursor {
        private ycx() {
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String[] getColumnNames() {
            return new String[0];
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getCount() {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public double getDouble(int i2) {
            return 0.0d;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public float getFloat(int i2) {
            return 0.0f;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getInt(int i2) {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public long getLong(int i2) {
            return 0L;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public short getShort(int i2) {
            return (short) 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String getString(int i2) {
            return null;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public boolean isNull(int i2) {
            return true;
        }
    }

    public zb(Context context) {
        try {
            this.zb = context.getApplicationContext();
            if (this.ycx == null) {
                this.ycx = new C0073zb();
            }
        } catch (Throwable unused) {
        }
    }

    public C0073zb ycx() {
        return this.ycx;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.lt.ycx.ycx.ycx.zb$zb, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class C0073zb {
        private volatile SQLiteDatabase zb = null;

        public C0073zb() {
        }

        private boolean zb() {
            SQLiteDatabase sQLiteDatabase = this.zb;
            return sQLiteDatabase != null && sQLiteDatabase.inTransaction();
        }

        public synchronized void ycx(String str, String str2, List<com.bytedance.sdk.component.lt.ycx.dj.ycx> list) {
            JSONObject jSONObjectLt;
            try {
                try {
                    ycx();
                    this.zb.beginTransaction();
                    ContentValues contentValues = new ContentValues();
                    for (int i2 = 0; i2 < list.size(); i2++) {
                        com.bytedance.sdk.component.lt.ycx.dj.ycx ycxVar = list.get(i2);
                        if (ycxVar != null && (jSONObjectLt = ycxVar.lt()) != null) {
                            contentValues.put("id", ycxVar.sya());
                            String strZb = ul.lt().syc().zb(jSONObjectLt.toString());
                            if (!TextUtils.isEmpty(strZb)) {
                                contentValues.put("value", strZb);
                                contentValues.put("gen_time", Long.valueOf(System.currentTimeMillis()));
                                contentValues.put("retry", (Integer) 0);
                                contentValues.put("encrypt", (Integer) 1);
                                if (com.bytedance.sdk.component.lt.ycx.sya.ycx.dj() && ycxVar.jw() > 0 && (ycxVar.dj() == 0 || ycxVar.dj() == 3)) {
                                    contentValues.put(AppsFlyerProperties.CHANNEL, Integer.valueOf(ycxVar.jw()));
                                }
                                this.zb.insert(str, str2, contentValues);
                            }
                            contentValues.clear();
                        }
                    }
                    this.zb.setTransactionSuccessful();
                    list.size();
                    if (this.zb != null) {
                        this.zb.endTransaction();
                    }
                } catch (Exception e) {
                    list.size();
                    if (zb()) {
                        throw e;
                    }
                    if (this.zb != null) {
                        this.zb.endTransaction();
                    }
                }
            } catch (Throwable th) {
                if (this.zb != null) {
                    this.zb.endTransaction();
                }
                throw th;
            }
        }

        public void ycx(String str) throws SQLException {
            try {
                ycx();
                this.zb.execSQL(str);
            } catch (Throwable th) {
                if (zb()) {
                    throw th;
                }
            }
        }

        public Cursor ycx(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
            try {
                ycx();
                return this.zb.query(str, strArr, str2, strArr2, str3, str4, str5);
            } catch (Throwable th) {
                ycx ycxVar = new ycx();
                if (zb()) {
                    throw th;
                }
                return ycxVar;
            }
        }

        public int ycx(String str, ContentValues contentValues, String str2, String[] strArr) throws Exception {
            try {
                ycx();
                return this.zb.update(str, contentValues, str2, strArr);
            } catch (Exception e) {
                if (zb()) {
                    throw e;
                }
                return 0;
            }
        }

        public long ycx(String str, String str2, ContentValues contentValues) throws Exception {
            try {
                ycx();
                return this.zb.insert(str, str2, contentValues);
            } catch (Exception e) {
                if (zb()) {
                    throw e;
                }
                return -1L;
            }
        }

        /* JADX WARN: Bottom block not found for handler: all -> 0x000d */
        /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void ycx() {
            /*
                r2 = this;
                android.database.sqlite.SQLiteDatabase r0 = r2.zb     // Catch: java.lang.Throwable -> Ld
                if (r0 == 0) goto Lf
                android.database.sqlite.SQLiteDatabase r0 = r2.zb     // Catch: java.lang.Throwable -> Ld
                boolean r0 = r0.isOpen()     // Catch: java.lang.Throwable -> Ld
                if (r0 != 0) goto L45
                goto Lf
            Ld:
                r0 = move-exception
                goto L3f
            Lf:
                monitor-enter(r2)     // Catch: java.lang.Throwable -> Ld
                android.database.sqlite.SQLiteDatabase r0 = r2.zb     // Catch: java.lang.Throwable -> L1d
                if (r0 == 0) goto L1f
                android.database.sqlite.SQLiteDatabase r0 = r2.zb     // Catch: java.lang.Throwable -> L1d
                boolean r0 = r0.isOpen()     // Catch: java.lang.Throwable -> L1d
                if (r0 != 0) goto L3b
                goto L1f
            L1d:
                r0 = move-exception
                goto L3d
            L1f:
                com.bytedance.sdk.component.lt.ycx.ul r0 = com.bytedance.sdk.component.lt.ycx.ul.lt()     // Catch: java.lang.Throwable -> L1d
                com.bytedance.sdk.component.lt.ycx.ycx.lud r0 = r0.sya()     // Catch: java.lang.Throwable -> L1d
                com.bytedance.sdk.component.lt.ycx.ul r1 = com.bytedance.sdk.component.lt.ycx.ul.lt()     // Catch: java.lang.Throwable -> L1d
                android.content.Context r1 = r1.lud()     // Catch: java.lang.Throwable -> L1d
                android.database.sqlite.SQLiteDatabase r0 = r0.ycx(r1)     // Catch: java.lang.Throwable -> L1d
                r2.zb = r0     // Catch: java.lang.Throwable -> L1d
                android.database.sqlite.SQLiteDatabase r0 = r2.zb     // Catch: java.lang.Throwable -> L1d
                r1 = 0
                r0.setLockingEnabled(r1)     // Catch: java.lang.Throwable -> L1d
            L3b:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L1d
                return
            L3d:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> Ld
                throw r0     // Catch: java.lang.Throwable -> Ld
            L3f:
                boolean r2 = r2.zb()
                if (r2 != 0) goto L46
            L45:
                return
            L46:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.lt.ycx.ycx.ycx.zb.C0073zb.ycx():void");
        }

        public int ycx(String str, String str2, String[] strArr) throws Exception {
            try {
                ycx();
                return this.zb.delete(str, str2, strArr);
            } catch (Exception e) {
                if (zb()) {
                    throw e;
                }
                return 0;
            }
        }
    }
}
