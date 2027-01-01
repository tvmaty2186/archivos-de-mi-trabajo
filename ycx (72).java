package com.bytedance.sdk.openadsdk.pmi;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.sdk.component.fby.ycx.lt;
import com.bytedance.sdk.openadsdk.BusMonitorDependWrapper;
import com.crazymaple.eventtracking.internal.db.DynamicRoomEventStore;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    private static Context dj;
    private Boolean fby;
    private zb lt;
    private com.bytedance.sdk.openadsdk.pmi.sya.ycx ul;
    public static final long ycx = com.bytedance.sdk.openadsdk.pmi.dj.ycx.ycx();
    private static final String[] zb = {DynamicRoomEventStore.ID_COLUMN, "sdk_version", "scene", "start_count", "success_count", "fail_count", "rit", "tag", "label", "timestamp", "mediation", "is_init", "extra"};
    private static final long sya = System.currentTimeMillis();
    private final ArrayList<dj> lud = new ArrayList<>();
    private final Runnable jw = new Runnable() { // from class: com.bytedance.sdk.openadsdk.pmi.ycx.1
        @Override // java.lang.Runnable
        public void run() {
            if (!ycx.this.dj() || ycx.this.lud.isEmpty()) {
                return;
            }
            ycx ycxVar = ycx.this;
            ycxVar.ycx(ycxVar.lud);
            ycx.this.lud.clear();
        }
    };
    private int jc = 0;
    private long ea = -1;
    private final Runnable ok = new Runnable() { // from class: com.bytedance.sdk.openadsdk.pmi.ycx.4
        @Override // java.lang.Runnable
        public void run() {
            int i2;
            int i3;
            int i4;
            try {
                SQLiteDatabase sQLiteDatabaseZb = com.bytedance.sdk.openadsdk.pmi.ycx.ycx.zb();
                if (sQLiteDatabaseZb != null) {
                    String[] strArr = {String.valueOf(ycx.this.lt.getOnceLogInterval() < 86400000 ? ycx.sya : ycx.ycx)};
                    int iMax = Math.max(10, ycx.this.lt.getOnceLogCount());
                    int i5 = iMax > 100 ? 10 : iMax;
                    Cursor cursorQuery = sQLiteDatabaseZb.query("monitor_table", ycx.zb, "timestamp < ?", strArr, null, null, "_id ASC", String.valueOf(i5));
                    if (cursorQuery != null) {
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int columnIndex = cursorQuery.getColumnIndex(DynamicRoomEventStore.ID_COLUMN);
                        int columnIndex2 = cursorQuery.getColumnIndex("sdk_version");
                        int columnIndex3 = cursorQuery.getColumnIndex("scene");
                        int columnIndex4 = cursorQuery.getColumnIndex("start_count");
                        int columnIndex5 = cursorQuery.getColumnIndex("success_count");
                        int columnIndex6 = cursorQuery.getColumnIndex("fail_count");
                        int columnIndex7 = cursorQuery.getColumnIndex("rit");
                        int columnIndex8 = cursorQuery.getColumnIndex("tag");
                        int columnIndex9 = cursorQuery.getColumnIndex("label");
                        int columnIndex10 = cursorQuery.getColumnIndex("timestamp");
                        int columnIndex11 = cursorQuery.getColumnIndex("mediation");
                        int i6 = i5;
                        int columnIndex12 = cursorQuery.getColumnIndex("is_init");
                        ArrayList arrayList3 = arrayList;
                        int columnIndex13 = cursorQuery.getColumnIndex("extra");
                        while (cursorQuery.moveToNext()) {
                            int i7 = columnIndex13;
                            com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVar = new com.bytedance.sdk.openadsdk.pmi.zb.ycx();
                            if (columnIndex >= 0) {
                                long j = cursorQuery.getLong(columnIndex);
                                if (j == ycx.this.ea && j > 0) {
                                    break;
                                }
                                ycxVar.ycx(j);
                                arrayList2.add(String.valueOf(j));
                            }
                            if (columnIndex2 >= 0) {
                                ycxVar.ycx(cursorQuery.getString(columnIndex2));
                            }
                            if (columnIndex3 >= 0) {
                                ycxVar.zb(cursorQuery.getString(columnIndex3));
                            }
                            if (columnIndex4 >= 0) {
                                ycxVar.ycx(cursorQuery.getInt(columnIndex4));
                            }
                            if (columnIndex5 >= 0) {
                                ycxVar.zb(cursorQuery.getInt(columnIndex5));
                            }
                            if (columnIndex6 >= 0) {
                                ycxVar.sya(cursorQuery.getInt(columnIndex6));
                            }
                            if (columnIndex7 >= 0) {
                                ycxVar.sya(cursorQuery.getString(columnIndex7));
                            }
                            if (columnIndex8 >= 0) {
                                ycxVar.dj(cursorQuery.getString(columnIndex8));
                            }
                            if (columnIndex9 >= 0) {
                                ycxVar.lud(cursorQuery.getString(columnIndex9));
                            }
                            if (columnIndex10 >= 0) {
                                i2 = columnIndex10;
                                ycxVar.zb(cursorQuery.getLong(i2));
                            } else {
                                i2 = columnIndex10;
                            }
                            if (columnIndex11 >= 0) {
                                i3 = columnIndex11;
                                ycxVar.lt(cursorQuery.getString(i3));
                            } else {
                                i3 = columnIndex11;
                            }
                            if (columnIndex12 >= 0) {
                                ycxVar.dj(cursorQuery.getInt(columnIndex12));
                            }
                            if (i7 >= 0) {
                                i4 = i7;
                                ycxVar.ul(cursorQuery.getString(i4));
                            } else {
                                i4 = i7;
                            }
                            ArrayList arrayList4 = arrayList3;
                            arrayList4.add(ycxVar);
                            arrayList3 = arrayList4;
                            columnIndex13 = i4;
                            columnIndex = columnIndex;
                            columnIndex11 = i3;
                            columnIndex10 = i2;
                        }
                        ArrayList arrayList5 = arrayList3;
                        cursorQuery.close();
                        if (arrayList5.isEmpty()) {
                            return;
                        }
                        ycx.this.lt.onMonitorUpload(arrayList5);
                        SQLiteDatabase sQLiteDatabaseYcx = com.bytedance.sdk.openadsdk.pmi.ycx.ycx.ycx();
                        if (sQLiteDatabaseYcx != null && sQLiteDatabaseYcx.isOpen()) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("_id IN (");
                            for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                                sb.append("?");
                                if (i8 < arrayList2.size() - 1) {
                                    sb.append(",");
                                }
                            }
                            sb.append(")");
                            sQLiteDatabaseYcx.delete("monitor_table", sb.toString(), (String[]) arrayList2.toArray(new String[0]));
                            if (ycx.this.ul != null) {
                                ycx.this.ul.ycx(ycx.sya);
                            }
                        }
                        if (arrayList5.size() < i6 || ycx.this.jc > 1000) {
                            return;
                        }
                        ycx.this.ycx(false);
                    }
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EeriFP4T8=", "efs+uAyyYNOPWPRYggWlOh+6", "Sfsj", 468);
            }
        }
    };

    private ycx(zb zbVar) {
        try {
            this.lt = new BusMonitorDependWrapper(zbVar);
            this.ul = new com.bytedance.sdk.openadsdk.pmi.sya.ycx(zbVar.getContext());
            dj = zbVar.getContext();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EeriFP4T8=", "efs+uAyyYNOPWPRYggWlOg==", "B+cjnBfi", 104);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean dj() {
        if (this.fby == null) {
            zb zbVar = this.lt;
            this.fby = Boolean.valueOf((zbVar == null || zbVar.getContext() == null || !this.lt.isMonitorOpen() || this.lt.getHandler() == null) ? false : true);
        }
        return this.fby.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(List<dj> list) {
        com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarYcx;
        if (list == null || list.isEmpty()) {
            return;
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseYcx = com.bytedance.sdk.openadsdk.pmi.ycx.ycx.ycx();
                if (sQLiteDatabaseYcx != null) {
                    try {
                        sQLiteDatabaseYcx.beginTransaction();
                        for (int i2 = 0; i2 < list.size(); i2++) {
                            dj djVar = list.get(i2);
                            if (djVar != null && (ycxVarYcx = djVar.ycx()) != null) {
                                Cursor cursorQuery = sQLiteDatabaseYcx.query("monitor_table", zb, "sdk_version = ? AND scene = ? AND rit = ? AND tag = ? AND label = ? AND mediation = ? AND is_init = ? AND timestamp = ? AND extra = ?", new String[]{ycxVarYcx.zb(), ycxVarYcx.sya(), ycxVarYcx.ul(), ycxVarYcx.fby(), ycxVarYcx.jw(), ycxVarYcx.ea(), String.valueOf(ycxVarYcx.ok()), String.valueOf(ycxVarYcx.jc()), ycxVarYcx.ry()}, null, null, null);
                                if (cursorQuery != null) {
                                    if (cursorQuery.moveToNext()) {
                                        int columnIndex = cursorQuery.getColumnIndex(DynamicRoomEventStore.ID_COLUMN);
                                        if (columnIndex >= 0) {
                                            ycxVarYcx.ycx(cursorQuery.getLong(columnIndex));
                                        }
                                        int columnIndex2 = cursorQuery.getColumnIndex("start_count");
                                        if (columnIndex2 >= 0) {
                                            ycxVarYcx.ycx(cursorQuery.getInt(columnIndex2) + ycxVarYcx.dj());
                                        }
                                        int columnIndex3 = cursorQuery.getColumnIndex("success_count");
                                        if (columnIndex3 >= 0) {
                                            ycxVarYcx.zb(cursorQuery.getInt(columnIndex3) + ycxVarYcx.lud());
                                        }
                                        int columnIndex4 = cursorQuery.getColumnIndex("fail_count");
                                        if (columnIndex4 >= 0) {
                                            ycxVarYcx.sya(cursorQuery.getInt(columnIndex4) + ycxVarYcx.lt());
                                        }
                                    }
                                    cursorQuery.close();
                                }
                                ContentValues contentValues = new ContentValues();
                                if (ycxVarYcx.ycx() > 0) {
                                    contentValues.put(DynamicRoomEventStore.ID_COLUMN, Long.valueOf(ycxVarYcx.ycx()));
                                }
                                contentValues.put("sdk_version", ycxVarYcx.zb());
                                contentValues.put("scene", ycxVarYcx.sya());
                                contentValues.put("start_count", Integer.valueOf(ycxVarYcx.dj()));
                                contentValues.put("success_count", Integer.valueOf(ycxVarYcx.lud()));
                                contentValues.put("fail_count", Integer.valueOf(ycxVarYcx.lt()));
                                contentValues.put("rit", ycxVarYcx.ul());
                                contentValues.put("tag", ycxVarYcx.fby());
                                contentValues.put("label", ycxVarYcx.jw());
                                contentValues.put("timestamp", Long.valueOf(ycxVarYcx.jc()));
                                contentValues.put("mediation", ycxVarYcx.ea());
                                contentValues.put("is_init", Integer.valueOf(ycxVarYcx.ok()));
                                contentValues.put("extra", ycxVarYcx.ry());
                                long jInsertWithOnConflict = sQLiteDatabaseYcx.insertWithOnConflict("monitor_table", null, contentValues, 5);
                                if (jInsertWithOnConflict > 0 && this.ea < 0 && ycxVarYcx.ycx() < 0) {
                                    this.ea = jInsertWithOnConflict;
                                }
                            }
                        }
                        sQLiteDatabaseYcx.setTransactionSuccessful();
                    } catch (Throwable th) {
                        th = th;
                        sQLiteDatabase = sQLiteDatabaseYcx;
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EeriFP4T8=", "efs+uAyyYNOPWPRYggWlOg==", "XvYoljC9f8KyT9RSnhU=", 239);
                        if (sQLiteDatabase != null) {
                            sQLiteDatabase.endTransaction();
                            return;
                        }
                        return;
                    }
                }
                if (sQLiteDatabaseYcx != null) {
                    sQLiteDatabaseYcx.endTransaction();
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EeriFP4T8=", "efs+uAyyYNOPWPRYggWlOg==", "XvYoljC9f8KyT9RSnhU=", 248);
        }
    }

    public static /* synthetic */ int dj(ycx ycxVar) {
        int i2 = ycxVar.jc;
        ycxVar.jc = i2 + 1;
        return i2;
    }

    public static ycx ycx(zb zbVar) {
        return new ycx(zbVar);
    }

    public static Context ycx() {
        Context context = dj;
        return context != null ? context : BusMonitorDependWrapper.getReflectContext();
    }

    public void ycx(final dj djVar) {
        if (djVar == null || !dj()) {
            return;
        }
        final lt handler = this.lt.getHandler();
        handler.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pmi.ycx.2
            @Override // java.lang.Runnable
            public void run() {
                ycx.this.lud.add(djVar);
                if (ycx.this.lud.size() >= 10) {
                    handler.zb(ycx.this.jw);
                    ycx ycxVar = ycx.this;
                    ycxVar.ycx(ycxVar.lud);
                    ycx.this.lud.clear();
                }
            }
        });
        handler.zb(this.jw);
        handler.ycx(this.jw, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    public void ycx(final boolean z) {
        final lt handler = this.lt.getHandler();
        zb zbVar = this.lt;
        if (zbVar == null || handler == null || zbVar.getContext() == null || this.ul == null || !dj()) {
            return;
        }
        handler.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pmi.ycx.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ycx.dj(ycx.this);
                    if (z) {
                        long jYcx = ycx.this.ul.ycx();
                        if (jYcx == 0) {
                            ycx.this.ul.ycx(System.currentTimeMillis());
                            return;
                        } else if (com.bytedance.sdk.openadsdk.pmi.dj.ycx.ycx(jYcx) && System.currentTimeMillis() - jYcx < ycx.this.lt.getUploadIntervalTime()) {
                            return;
                        }
                    }
                    handler.ycx(ycx.this.ok);
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EeriFP4T8=", "efs+uAyyYNOPWPRYggWlOh+9", "Sfsj", Sdk.SDKError.Reason.GENERATE_JSON_DATA_ERROR_VALUE);
                }
            }
        }, Math.max(this.lt.getOnceLogInterval(), 10000));
    }
}
