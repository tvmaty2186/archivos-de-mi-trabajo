package com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.appsflyer.AppsFlyerProperties;
import defpackage.dv9;
import defpackage.js1;
import defpackage.yz0;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx extends sya {
    private com.bytedance.sdk.component.lt.ycx.dj.zb.ycx dj;
    private final Context sya;
    protected List<String> ycx;

    public ycx(Context context, com.bytedance.sdk.component.lt.ycx.dj.zb.ycx ycxVar) {
        super(context);
        this.ycx = new ArrayList();
        this.sya = context;
        this.dj = ycxVar;
        if (ycxVar == null) {
            this.dj = com.bytedance.sdk.component.lt.ycx.dj.zb.ycx.sya();
        }
    }

    public byte dj() {
        return (byte) 0;
    }

    public byte sya() {
        return (byte) 2;
    }

    public List<com.bytedance.sdk.component.lt.ycx.dj.ycx> ycx(int i2, String str) {
        String str2;
        String[] strArr;
        String str3;
        byte b;
        Cursor cursorYcx;
        long jYcx = com.bytedance.sdk.component.lt.ycx.zb.ycx.ycx(i2, lud());
        zb();
        if (jYcx <= 0) {
            jYcx = 1;
        } else if (jYcx > 100) {
            jYcx = 100;
        }
        String str4 = str + " DESC limit " + jYcx;
        ArrayList arrayList = new ArrayList();
        this.ycx.clear();
        long jDy = com.bytedance.sdk.component.lt.ycx.ul.lt().dy();
        if (jDy > 0) {
            strArr = new String[]{String.valueOf(System.currentTimeMillis() - jDy)};
            str2 = "gen_time>?";
        } else {
            str2 = null;
            strArr = null;
        }
        if (com.bytedance.sdk.component.lt.ycx.sya.ycx.dj() && dj() == 3) {
            str3 = "id";
            b = 3;
            cursorYcx = com.bytedance.sdk.component.lt.ycx.ycx.ycx.sya.ycx(lud(), zb(), new String[]{"id", "value", "encrypt", AppsFlyerProperties.CHANNEL}, str2, strArr, null, null, str4);
        } else {
            str3 = "id";
            b = 3;
            cursorYcx = com.bytedance.sdk.component.lt.ycx.ycx.ycx.sya.ycx(lud(), zb(), new String[]{str3, "value", "encrypt"}, str2, strArr, null, null, str4);
        }
        Cursor cursor = cursorYcx;
        if (cursor != null) {
            try {
                com.bytedance.sdk.component.lt.ycx.lud ludVarSyc = com.bytedance.sdk.component.lt.ycx.ul.lt().syc();
                while (cursor.moveToNext()) {
                    try {
                        String string = cursor.getString(cursor.getColumnIndex(str3));
                        String string2 = cursor.getString(cursor.getColumnIndex("value"));
                        int i3 = cursor.getInt(cursor.getColumnIndex("encrypt"));
                        int i4 = (com.bytedance.sdk.component.lt.ycx.sya.ycx.dj() && dj() == b) ? cursor.getInt(cursor.getColumnIndex(AppsFlyerProperties.CHANNEL)) : 0;
                        if (i3 == 1) {
                            try {
                                string2 = ludVarSyc.ycx(string2);
                            } catch (Throwable th) {
                                th = th;
                                th.getMessage();
                            }
                        }
                        if (TextUtils.isEmpty(string2)) {
                            this.ycx.add(string);
                        } else {
                            if (arrayList.size() > 100) {
                                break;
                            }
                            JSONObject jSONObject = new JSONObject(string2);
                            com.bytedance.sdk.component.lt.ycx.dj.ycx.ycx ycxVar = new com.bytedance.sdk.component.lt.ycx.dj.ycx.ycx(string, jSONObject);
                            ycxVar.zb(dj());
                            ycxVar.sya(sya());
                            if (com.bytedance.sdk.component.lt.ycx.sya.ycx.dj() && dj() == b) {
                                ycxVar.ycx(i4);
                            }
                            com.bytedance.sdk.component.lt.ycx.sya.ycx.ycx(jSONObject, ycxVar);
                            arrayList.add(ycxVar);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                try {
                    cursor.close();
                    if (!this.ycx.isEmpty()) {
                        ycx(this.ycx);
                        this.ycx.clear();
                    }
                } catch (Exception unused) {
                }
            } catch (Throwable th3) {
                try {
                    cursor.close();
                    if (!this.ycx.isEmpty()) {
                        ycx(this.ycx);
                        this.ycx.clear();
                    }
                } catch (Exception unused2) {
                }
                throw th3;
            }
        }
        zb();
        arrayList.size();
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

    @Override // com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.sya
    public String zb() {
        com.bytedance.sdk.component.lt.ycx.ycx.lud ludVarSya = com.bytedance.sdk.component.lt.ycx.ul.lt().sya();
        if (ludVarSya != null) {
            return ludVarSya.zb();
        }
        return null;
    }

    private void zb(int i2, long j) {
        if (j > 0 || i2 > 0) {
            com.bytedance.sdk.component.lt.ycx.ycx.ycx.sya.ycx(lud(), zb(), "gen_time <? OR retry >?", new String[]{String.valueOf(System.currentTimeMillis() - j), String.valueOf(i2)});
            zb();
        }
    }

    public static String zb(String str) {
        return yz0.h("CREATE TABLE IF NOT EXISTS ", str, " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0028 A[DONT_GENERATE, EXC_TOP_SPLITTER, PHI: r0 r1
      0x0028: PHI (r0v3 int) = (r0v0 int), (r0v5 int) binds: [B:15:0x0032, B:9:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x0028: PHI (r1v3 android.database.Cursor) = (r1v2 android.database.Cursor), (r1v4 android.database.Cursor) binds: [B:15:0x0032, B:9:0x0026] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public int ycx() {
        Cursor cursorYcx = null;
        int i2 = 0;
        try {
            cursorYcx = com.bytedance.sdk.component.lt.ycx.ycx.ycx.sya.ycx(lud(), zb(), new String[]{"count(1)"}, null, null, null, null, null);
            if (cursorYcx != null) {
                cursorYcx.moveToFirst();
                i2 = cursorYcx.getInt(0);
            }
        } catch (Exception unused) {
        } finally {
            if (cursorYcx != null) {
                try {
                    cursorYcx.close();
                } catch (Exception unused2) {
                }
            }
        }
        return i2;
    }

    public List<com.bytedance.sdk.component.lt.ycx.dj.ycx> ycx(String str) {
        com.bytedance.sdk.component.lt.ycx.dj.zb.ycx ycxVar = this.dj;
        if (ycxVar == null) {
            return new ArrayList();
        }
        return ycx(ycxVar.zb(), str);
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
        if (this.dj == null) {
            return false;
        }
        int iYcx = ycx();
        int iYcx2 = this.dj.ycx();
        zb();
        if (com.bytedance.sdk.component.lt.ycx.sya.ycx.sya() && (i2 == 1 || i2 == 2)) {
            return iYcx > 0;
        }
        return iYcx >= iYcx2;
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
