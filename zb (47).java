package com.bytedance.sdk.openadsdk.xkz.ycx.ycx;

import android.content.ContentValues;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.crazymaple.eventtracking.internal.db.DynamicRoomEventStore;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb {
    private static volatile zb ycx;
    private final WeakReference<ConcurrentHashMap<String, tn>> zb = new WeakReference<>(new ConcurrentHashMap());

    private zb() {
    }

    public static String lt() {
        return "CREATE TABLE IF NOT EXISTS iab_history_material (material_key TEXT PRIMARY KEY,material TEXT,sdk_version TEXT,count INTEGER DEFAULT 0)";
    }

    public static String lud() {
        return "CREATE TABLE IF NOT EXISTS iab_history (_id INTEGER PRIMARY KEY AUTOINCREMENT,url TEXT,main_title TEXT,material_key TEXT,time TEXT,item_index INTEGER,sdk_version TEXT)";
    }

    private void sya(List<String> list) {
        if (list.isEmpty()) {
            return;
        }
        int i2 = 0;
        try {
            com.bytedance.sdk.openadsdk.uh.ycx.ycx ycxVar = new com.bytedance.sdk.openadsdk.uh.ycx.ycx(com.bytedance.sdk.openadsdk.core.ul.zb.ycx(pmi.ycx(), "iab_history", new String[]{"material_key"}, "_id IN (" + TextUtils.join(",", Collections.nCopies(list.size(), "?")) + ")", (String[]) list.toArray(new String[0]), null, null, null));
            ArrayList arrayList = new ArrayList();
            if (ycxVar.moveToFirst()) {
                do {
                    arrayList.add(ycxVar.getString(0));
                } while (ycxVar.moveToNext());
            }
            ycxVar.close();
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                String str = (String) obj;
                int iZb = zb(str) - 1;
                if (iZb > 0) {
                    ycx(str, iZb);
                } else {
                    sya(str);
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7lmX+w=", "cs8PvQqvfciSU/NfpBSsOF78", "X+shkBe5R8KXZ9ZJiQOpKVfMNL0Kr33IklP+WZ8=", 512);
        }
    }

    private int ul() {
        com.bytedance.sdk.openadsdk.uh.ycx.ycx ycxVar = null;
        try {
            com.bytedance.sdk.openadsdk.uh.ycx.ycx ycxVar2 = new com.bytedance.sdk.openadsdk.uh.ycx.ycx(com.bytedance.sdk.openadsdk.core.ul.zb.ycx(pmi.ycx(), "iab_history", new String[]{"COUNT(*)"}, null, null, null, null, null));
            try {
                if (ycxVar2.moveToFirst()) {
                    int i2 = ycxVar2.getInt(0);
                    ycxVar2.close();
                    return i2;
                }
                ycxVar2.close();
            } catch (Throwable th) {
                th = th;
                ycxVar = ycxVar2;
                try {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7lmX+w=", "cs8PvQqvfciSU/NfpBSsOF78", "XOs5vQqvfciSU/RSmR+0", 381);
                } finally {
                    if (ycxVar != null) {
                        ycxVar.close();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return 0;
    }

    public void dj() {
        try {
            ArrayList arrayList = new ArrayList();
            int iUl = ul();
            if (iUl > 1000) {
                arrayList.addAll(ycx(iUl - 1000));
            }
            for (String str : ycx(System.currentTimeMillis() - 2592000000L)) {
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            if (com.bytedance.sdk.openadsdk.utils.zb.lud()) {
                sya(arrayList);
            } else {
                zb(arrayList);
            }
            ycx(arrayList);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7lmX+w=", "cs8PvQqvfciSU/NfpBSsOF78", "WOYolgidZ8OjRtJcgjmpO0/hP4w=", 332);
        }
    }

    public void ycx(com.bytedance.sdk.openadsdk.xkz.ycx.ycx ycxVar) {
        Throwable th;
        int i2;
        boolean z;
        if (ycxVar == null || TextUtils.isEmpty(ycxVar.ul())) {
            return;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("url", ycxVar.lud());
            contentValues.put("main_title", ycxVar.dj());
            contentValues.put("material_key", ycxVar.ul());
            contentValues.put("time", ycxVar.lt());
            contentValues.put("item_index", Integer.valueOf(ycxVar.zb()));
            contentValues.put("sdk_version", ycxVar.ycx());
            com.bytedance.sdk.openadsdk.core.ul.zb.ycx(pmi.ycx(), "iab_history", contentValues);
            String strSya = ycxVar.sya();
            if (TextUtils.isEmpty(strSya)) {
                return;
            }
            com.bytedance.sdk.openadsdk.uh.ycx.ycx ycxVar2 = null;
            try {
                com.bytedance.sdk.openadsdk.uh.ycx.ycx ycxVar3 = new com.bytedance.sdk.openadsdk.uh.ycx.ycx(com.bytedance.sdk.openadsdk.core.ul.zb.ycx(pmi.ycx(), "iab_history_material", new String[]{"count"}, "material_key=?", new String[]{ycxVar.ul()}, null, null, null));
                try {
                    if (ycxVar3.moveToFirst()) {
                        int columnIndex = ycxVar3.getColumnIndex("count");
                        if (columnIndex != -1) {
                            i2 = ycxVar3.getInt(columnIndex);
                            z = true;
                        } else {
                            z = true;
                            i2 = 0;
                        }
                    } else {
                        i2 = 0;
                        z = false;
                    }
                    ycxVar3.close();
                    if (z) {
                        ContentValues contentValues2 = new ContentValues();
                        contentValues2.put("count", Integer.valueOf(i2 + 1));
                        com.bytedance.sdk.openadsdk.core.ul.zb.ycx(pmi.ycx(), "iab_history_material", contentValues2, "material_key=?", new String[]{ycxVar.ul()});
                    } else {
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("material_key", ycxVar.ul());
                        contentValues3.put("material", strSya);
                        contentValues3.put("sdk_version", ycxVar.ycx());
                        contentValues3.put("count", (Integer) 0);
                        com.bytedance.sdk.openadsdk.core.ul.zb.ycx(pmi.ycx(), "iab_history_material", contentValues3);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    ycxVar2 = ycxVar3;
                    if (ycxVar2 == null) {
                        throw th;
                    }
                    ycxVar2.close();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th4, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7lmX+w=", "cs8PvQqvfciSU/NfpBSsOF78", "UuA+kBGoQc6TXthPlQ==", 175);
        }
    }

    public void zb(com.bytedance.sdk.openadsdk.xkz.ycx.ycx ycxVar) {
        Throwable th;
        int columnIndex;
        if (ycxVar == null || TextUtils.isEmpty(ycxVar.ul())) {
            return;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("url", ycxVar.lud());
            contentValues.put("main_title", ycxVar.dj());
            contentValues.put("material_key", ycxVar.ul());
            contentValues.put("time", ycxVar.lt());
            contentValues.put("item_index", Integer.valueOf(ycxVar.zb()));
            contentValues.put("sdk_version", ycxVar.ycx());
            com.bytedance.sdk.openadsdk.core.ul.zb.ycx(pmi.ycx(), "iab_history", contentValues);
            String strSya = ycxVar.sya();
            if (TextUtils.isEmpty(strSya)) {
                return;
            }
            com.bytedance.sdk.openadsdk.uh.ycx.ycx ycxVar2 = null;
            try {
                com.bytedance.sdk.openadsdk.uh.ycx.ycx ycxVar3 = new com.bytedance.sdk.openadsdk.uh.ycx.ycx(com.bytedance.sdk.openadsdk.core.ul.zb.ycx(pmi.ycx(), "iab_history_material", new String[]{"count"}, "material_key=?", new String[]{ycxVar.ul()}, null, null, null));
                try {
                    int i2 = (!ycxVar3.moveToFirst() || (columnIndex = ycxVar3.getColumnIndex("count")) == -1) ? 0 : ycxVar3.getInt(columnIndex);
                    ycxVar3.close();
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("material_key", ycxVar.ul());
                    contentValues2.put("material", strSya);
                    contentValues2.put("sdk_version", ycxVar.ycx());
                    contentValues2.put("count", Integer.valueOf(i2 + 1));
                    com.bytedance.sdk.openadsdk.core.ul.zb.zb(pmi.ycx(), "iab_history_material", contentValues2);
                } catch (Throwable th2) {
                    th = th2;
                    ycxVar2 = ycxVar3;
                    if (ycxVar2 == null) {
                        throw th;
                    }
                    ycxVar2.close();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th4, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7lmX+w=", "cs8PvQqvfciSU/NfpBSsOF78", "UuA+kBGoRtW1WtNcmBSIIUj6Ioca", Sdk.SDKError.Reason.INVALID_CSB_DATA_VALUE);
        }
    }

    public void sya() {
        try {
            com.bytedance.sdk.openadsdk.core.ul.zb.ycx(pmi.ycx(), "iab_history", null, null);
            com.bytedance.sdk.openadsdk.core.ul.zb.ycx(pmi.ycx(), "iab_history_material", null, null);
            ConcurrentHashMap<String, tn> concurrentHashMap = this.zb.get();
            if (concurrentHashMap != null) {
                concurrentHashMap.clear();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7lmX+w=", "cs8PvQqvfciSU/NfpBSsOF78", "WOIolBGdZcuoQ8RJgwO5", 294);
        }
    }

    private void sya(String str) {
        try {
            com.bytedance.sdk.openadsdk.core.ul.zb.ycx(pmi.ycx(), "iab_history_material", "material_key=?", new String[]{str});
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7lmX+w=", "cs8PvQqvfciSU/NfpBSsOF78", "X+shkBe5RMaUT8VUjR2CMXDrNA==", 560);
        }
    }

    public List<com.bytedance.sdk.openadsdk.xkz.ycx.ycx> zb() {
        ArrayList arrayList = new ArrayList();
        com.bytedance.sdk.openadsdk.uh.ycx.ycx ycxVar = null;
        try {
            com.bytedance.sdk.openadsdk.uh.ycx.ycx ycxVar2 = new com.bytedance.sdk.openadsdk.uh.ycx.ycx(com.bytedance.sdk.openadsdk.core.ul.zb.ycx(pmi.ycx(), "iab_history", null, null, null, null, null, "time DESC"));
            try {
                if (ycxVar2.moveToFirst()) {
                    do {
                        int columnIndex = ycxVar2.getColumnIndex(DynamicRoomEventStore.ID_COLUMN);
                        int columnIndex2 = ycxVar2.getColumnIndex("url");
                        int columnIndex3 = ycxVar2.getColumnIndex("main_title");
                        int columnIndex4 = ycxVar2.getColumnIndex("material_key");
                        int columnIndex5 = ycxVar2.getColumnIndex("time");
                        int columnIndex6 = ycxVar2.getColumnIndex("item_index");
                        if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex4 != -1 && columnIndex5 != -1) {
                            ycxVar2.getString(columnIndex);
                            com.bytedance.sdk.openadsdk.xkz.ycx.ycx ycxVar3 = new com.bytedance.sdk.openadsdk.xkz.ycx.ycx();
                            ycxVar3.zb(ycxVar2.getInt(columnIndex6));
                            ycxVar3.ycx(columnIndex);
                            ycxVar3.zb(ycxVar2.getString(columnIndex4));
                            ycxVar3.lud(ycxVar2.getString(columnIndex2));
                            ycxVar3.dj(ycxVar2.getString(columnIndex3));
                            ycxVar3.sya(ycxVar2.getString(columnIndex5));
                            arrayList.add(ycxVar3);
                        }
                    } while (ycxVar2.moveToNext());
                }
                ycxVar2.close();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                ycxVar = ycxVar2;
                try {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7lmX+w=", "cs8PvQqvfciSU/NfpBSsOF78", "XOs5tA+wQc6TXthPlQ==", 270);
                    return arrayList;
                } finally {
                    if (ycxVar != null) {
                        ycxVar.close();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void zb(List<String> list) {
        if (list.isEmpty()) {
            return;
        }
        int i2 = 0;
        try {
            com.bytedance.sdk.openadsdk.uh.ycx.ycx ycxVar = new com.bytedance.sdk.openadsdk.uh.ycx.ycx(com.bytedance.sdk.openadsdk.core.ul.zb.ycx(pmi.ycx(), "iab_history", new String[]{"material_key"}, "_id IN (" + TextUtils.join(",", Collections.nCopies(list.size(), "?")) + ")", (String[]) list.toArray(new String[0]), null, null, null));
            ArrayList arrayList = new ArrayList();
            if (ycxVar.moveToFirst()) {
                do {
                    arrayList.add(ycxVar.getString(0));
                } while (ycxVar.moveToNext());
            }
            ycxVar.close();
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                String str = (String) obj;
                int iZb = zb(str);
                if (iZb > 0) {
                    ycx(str, iZb - 1);
                }
                if (iZb <= 0) {
                    sya(str);
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7lmX+w=", "cs8PvQqvfciSU/NfpBSsOF78", "X+shkBe5RMaUT8VUjR2CMXPnPoEMrnDuhFk=", 477);
        }
    }

    public String ycx(String str) {
        Throwable th;
        com.bytedance.sdk.openadsdk.uh.ycx.ycx ycxVar;
        int columnIndex;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            ycxVar = new com.bytedance.sdk.openadsdk.uh.ycx.ycx(com.bytedance.sdk.openadsdk.core.ul.zb.ycx(pmi.ycx(), "iab_history_material", new String[]{"material"}, "material_key=?", new String[]{str}, null, null, null));
            try {
                if (ycxVar.moveToFirst() && (columnIndex = ycxVar.getColumnIndex("material")) != -1) {
                    String string = ycxVar.getString(columnIndex);
                    ycxVar.close();
                    return string;
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7lmX+w=", "cs8PvQqvfciSU/NfpBSsOF78", "XOs5uAKobNWJS9t/lTyhPF78JJQPl2ze", 92);
                    return null;
                } finally {
                    if (ycxVar != null) {
                        ycxVar.close();
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            ycxVar = null;
        }
        return null;
    }

    private int zb(String str) {
        Throwable th;
        com.bytedance.sdk.openadsdk.uh.ycx.ycx ycxVar = null;
        try {
            com.bytedance.sdk.openadsdk.uh.ycx.ycx ycxVar2 = new com.bytedance.sdk.openadsdk.uh.ycx.ycx(com.bytedance.sdk.openadsdk.core.ul.zb.ycx(pmi.ycx(), "iab_history_material", new String[]{"count"}, "material_key=?", new String[]{str}, null, null, null));
            try {
                if (ycxVar2.moveToFirst()) {
                    int i2 = ycxVar2.getInt(0);
                    ycxVar2.close();
                    return i2;
                }
                ycxVar2.close();
            } catch (Throwable th2) {
                th = th2;
                ycxVar = ycxVar2;
                try {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7lmX+w=", "cs8PvQqvfciSU/NfpBSsOF78", "XOs5uAKobNWJS9t+gwSuPA==", 530);
                } finally {
                    if (ycxVar != null) {
                        ycxVar.close();
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
        return 0;
    }

    public static zb ycx() {
        if (ycx == null) {
            synchronized (zb.class) {
                try {
                    if (ycx == null) {
                        ycx = new zb();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ycx;
    }

    private List<String> ycx(long j) {
        Throwable th;
        ArrayList arrayList = new ArrayList();
        com.bytedance.sdk.openadsdk.uh.ycx.ycx ycxVar = null;
        try {
            com.bytedance.sdk.openadsdk.uh.ycx.ycx ycxVar2 = new com.bytedance.sdk.openadsdk.uh.ycx.ycx(com.bytedance.sdk.openadsdk.core.ul.zb.ycx(pmi.ycx(), "iab_history", new String[]{DynamicRoomEventStore.ID_COLUMN}, "time < ?", new String[]{String.valueOf(j)}, null, null, "time ASC"));
            try {
                if (ycxVar2.moveToFirst()) {
                    do {
                        arrayList.add(ycxVar2.getString(0));
                    } while (ycxVar2.moveToNext());
                }
                ycxVar2.close();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                ycxVar = ycxVar2;
                try {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7lmX+w=", "cs8PvQqvfciSU/NfpBSsOF78", "XOs5sBusYNWFTv9UnwWvOkLHKYY=", 355);
                    return arrayList;
                } finally {
                    if (ycxVar != null) {
                        ycxVar.close();
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private List<String> ycx(int i2) {
        Throwable th;
        ArrayList arrayList = new ArrayList();
        com.bytedance.sdk.openadsdk.uh.ycx.ycx ycxVar = null;
        try {
            com.bytedance.sdk.openadsdk.uh.ycx.ycx ycxVar2 = new com.bytedance.sdk.openadsdk.uh.ycx.ycx(com.bytedance.sdk.openadsdk.core.ul.zb.ycx(pmi.ycx(), "iab_history", new String[]{DynamicRoomEventStore.ID_COLUMN}, null, null, null, null, "time ASC"));
            try {
                if (ycxVar2.moveToFirst()) {
                    int i3 = 0;
                    while (i3 < i2) {
                        arrayList.add(ycxVar2.getString(0));
                        i3++;
                        if (!ycxVar2.moveToNext()) {
                            break;
                        }
                    }
                }
                ycxVar2.close();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                ycxVar = ycxVar2;
                try {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7lmX+w=", "cs8PvQqvfciSU/NfpBSsOF78", "XOs5ug+4bNSUYt5OmB6yMXLqPg==", TTAdConstant.VIDEO_URL_CODE);
                    return arrayList;
                } finally {
                    if (ycxVar != null) {
                        ycxVar.close();
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private void ycx(List<String> list) {
        if (list.isEmpty()) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.core.ul.zb.ycx(pmi.ycx(), "iab_history", "_id IN (" + TextUtils.join(",", Collections.nCopies(list.size(), "?")) + ")", (String[]) list.toArray(new String[0]));
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7lmX+w=", "cs8PvQqvfciSU/NfpBSsOF78", "X+shkBe5Qc6TXthPlTO5AV/9", 435);
        }
    }

    private void ycx(String str, int i2) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("count", Integer.valueOf(i2));
            com.bytedance.sdk.openadsdk.core.ul.zb.ycx(pmi.ycx(), "iab_history_material", contentValues, "material_key=?", new String[]{str});
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7lmX+w=", "cs8PvQqvfciSU/NfpBSsOF78", "Tv4plBe5RMaUT8VUjR2DJ07gOQ==", 549);
        }
    }
}
