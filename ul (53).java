package com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import defpackage.dv9;
import defpackage.js1;
import defpackage.yz0;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ul extends sya {
    private com.bytedance.sdk.component.lt.ycx.dj.zb.ycx sya;
    protected List<String> ycx;

    public ul(Context context, com.bytedance.sdk.component.lt.ycx.dj.zb.ycx ycxVar) {
        super(context);
        this.ycx = new ArrayList();
        this.sya = ycxVar;
        if (ycxVar == null) {
            this.sya = com.bytedance.sdk.component.lt.ycx.dj.zb.ycx.sya();
        }
    }

    public static String sya(String str) {
        return yz0.h("CREATE TABLE IF NOT EXISTS ", str, " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)");
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0023 A[EXC_TOP_SPLITTER, PHI: r0 r9
      0x0023: PHI (r0v2 int) = (r0v0 int), (r0v6 int) binds: [B:10:0x0028, B:6:0x0021] A[DONT_GENERATE, DONT_INLINE]
      0x0023: PHI (r9v3 android.database.Cursor) = (r9v2 android.database.Cursor), (r9v5 android.database.Cursor) binds: [B:10:0x0028, B:6:0x0021] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public int dj() {
        Cursor cursorYcx;
        int i2 = 0;
        try {
            cursorYcx = com.bytedance.sdk.component.lt.ycx.ycx.ycx.sya.ycx(lud(), zb(), new String[]{"count(1)"}, null, null, null, null, null);
            if (cursorYcx != null) {
                try {
                    cursorYcx.moveToFirst();
                    i2 = cursorYcx.getInt(0);
                } catch (Throwable unused) {
                    if (cursorYcx != null) {
                        try {
                            cursorYcx.close();
                        } catch (Exception unused2) {
                        }
                    }
                }
            }
            if (cursorYcx != null) {
                cursorYcx.close();
            }
        } catch (Throwable unused3) {
            cursorYcx = null;
        }
        return i2;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.sya
    public long lt() {
        return com.bytedance.sdk.component.lt.ycx.ul.ycx.zb();
    }

    public List<com.bytedance.sdk.component.lt.ycx.dj.ycx> ycx(int i2, String str) {
        long jYcx = com.bytedance.sdk.component.lt.ycx.zb.ycx.ycx(i2, lud());
        if (jYcx <= 0) {
            jYcx = 1;
        } else if (jYcx > 100) {
            jYcx = 100;
        }
        ArrayList arrayList = new ArrayList();
        this.ycx.clear();
        Cursor cursorYcx = com.bytedance.sdk.component.lt.ycx.ycx.ycx.sya.ycx(lud(), zb(), new String[]{"id", "value", "encrypt"}, null, null, null, null, str + " DESC limit " + jYcx);
        if (cursorYcx != null) {
            while (cursorYcx.moveToNext()) {
                try {
                    try {
                        String string = cursorYcx.getString(cursorYcx.getColumnIndex("id"));
                        String string2 = cursorYcx.getString(cursorYcx.getColumnIndex("value"));
                        if (cursorYcx.getInt(cursorYcx.getColumnIndex("encrypt")) == 1) {
                            string2 = com.bytedance.sdk.component.lt.ycx.ul.lt().syc().ycx(string2);
                        }
                        if (TextUtils.isEmpty(string2)) {
                            this.ycx.add(string);
                        } else {
                            if (arrayList.size() > 100) {
                                break;
                            }
                            com.bytedance.sdk.component.lt.ycx.dj.ycx.ycx ycxVar = new com.bytedance.sdk.component.lt.ycx.dj.ycx.ycx(string, new JSONObject(string2));
                            ycxVar.sya(sya());
                            ycxVar.zb(ycx());
                            arrayList.add(ycxVar);
                        }
                    } catch (Throwable unused) {
                    }
                } finally {
                    try {
                        cursorYcx.close();
                        if (!this.ycx.isEmpty()) {
                            ycx(this.ycx);
                            this.ycx.clear();
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
        }
        return arrayList;
    }

    public void zb(List<com.bytedance.sdk.component.lt.ycx.dj.ycx> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        for (com.bytedance.sdk.component.lt.ycx.dj.ycx ycxVar : list) {
            linkedList.add(ycxVar.sya());
            com.bytedance.sdk.component.lt.ycx.sya.ycx.jc(ycxVar);
        }
        zb();
        linkedList.size();
        com.bytedance.sdk.component.lt.ycx.ycx.ycx.sya.ycx(lud(), "DELETE FROM " + zb() + " WHERE " + ycx("id", linkedList, 1000, true));
        sya(linkedList);
    }

    public byte sya() {
        return (byte) 2;
    }

    public List<com.bytedance.sdk.component.lt.ycx.dj.ycx> zb(String str) {
        com.bytedance.sdk.component.lt.ycx.dj.zb.ycx ycxVar = this.sya;
        if (ycxVar == null) {
            return new ArrayList();
        }
        return ycx(ycxVar.zb(), str);
    }

    @Override // com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.sya
    public String zb() {
        return com.bytedance.sdk.component.lt.ycx.ul.lt().sya().dj();
    }

    private void zb(int i2, long j) {
        com.bytedance.sdk.component.lt.ycx.ycx.ycx.sya.ycx(lud(), zb(), "gen_time <? AND retry >?", new String[]{String.valueOf(System.currentTimeMillis() - j), String.valueOf(i2)});
    }

    public byte ycx() {
        return (byte) 1;
    }

    public void ycx(List<String> list) {
        zb();
        list.size();
        com.bytedance.sdk.component.lt.ycx.ycx.ycx.sya.ycx(lud(), "DELETE FROM " + zb() + " WHERE " + ycx("id", list, 1000, true));
        com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.lv(), list.size());
        sya(list);
    }

    public void ycx(int i2, long j) {
        zb(i2, j);
    }

    public boolean ycx(int i2) {
        return this.sya != null && dj() >= this.sya.ycx();
    }

    private static String ycx(String str, List<?> list, int i2, boolean z) {
        int i3;
        String str2 = z ? " IN " : " NOT IN ";
        String str3 = z ? " OR " : " AND ";
        int iMin = Math.min(i2, 1000);
        int size = list.size();
        if (size % iMin == 0) {
            i3 = size / iMin;
        } else {
            i3 = (size / iMin) + 1;
        }
        StringBuilder sb = new StringBuilder();
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i4 * iMin;
            String strYcx = ycx(TextUtils.join("','", list.subList(i5, Math.min(i5 + iMin, size))), "");
            if (i4 != 0) {
                sb.append(str3);
            }
            dv9.x(sb, str, str2, "('", strYcx);
            sb.append("')");
        }
        return ycx(sb.toString(), js1.i(str, str2, "('')"));
    }

    private static String ycx(String str, String str2) {
        return !TextUtils.isEmpty(str) ? str : str2;
    }
}
