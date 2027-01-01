package com.bytedance.sdk.component.ul.sya;

import android.net.Uri;
import android.text.TextUtils;
import defpackage.v10;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya {
    private static final sya ycx = new sya();
    private final Object zb = new Object();
    private volatile List<String> sya = new ArrayList();
    private final ConcurrentHashMap<String, Integer> dj = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Long> lud = new ConcurrentHashMap<>();
    private volatile boolean lt = false;
    private volatile int ul = 10;
    private volatile long fby = 1800000;

    private sya() {
    }

    private boolean zb(List<String> list, String str) {
        if (!list.contains(str)) {
            list.add(str);
            return true;
        }
        if (((String) v10.c(1, list)).equals(str)) {
            return false;
        }
        list.remove(str);
        list.add(str);
        return true;
    }

    public void ycx(String str, String str2, boolean z) {
        if ((z || com.bytedance.sdk.component.ul.ycx.ul()) && this.lt && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String strYcx = ycx(str);
            String strYcx2 = ycx(str2);
            if (strYcx == null || strYcx2 == null) {
                return;
            }
            boolean zEquals = str.equals(str2);
            synchronized (this.zb) {
                try {
                    ArrayList arrayList = new ArrayList(this.sya);
                    boolean zZb = false;
                    if (zEquals) {
                        if (z) {
                            this.dj.remove(strYcx2);
                            this.lud.remove(strYcx2);
                            zZb = ycx(arrayList, strYcx2);
                        } else {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            Long l = this.lud.get(strYcx2);
                            if (l == null || jCurrentTimeMillis >= l.longValue()) {
                                Integer num = this.dj.get(strYcx2);
                                int iIntValue = (num == null ? 0 : num.intValue()) + 1;
                                this.dj.put(strYcx2, Integer.valueOf(iIntValue));
                                if (iIntValue >= this.ul) {
                                    this.lud.put(strYcx2, Long.valueOf(jCurrentTimeMillis + this.fby));
                                    zZb = zb(arrayList, strYcx2);
                                    this.dj.remove(strYcx2);
                                }
                            } else {
                                zZb = zb(arrayList, strYcx2);
                            }
                        }
                    } else if (z) {
                        Long l2 = this.lud.get(strYcx2);
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        if (l2 != null && l2.longValue() > jCurrentTimeMillis2) {
                            zZb = ycx(arrayList, strYcx);
                        }
                    } else {
                        zZb = zb(arrayList, strYcx);
                    }
                    if (zZb) {
                        while (arrayList.size() > 15) {
                            arrayList.remove(arrayList.size() - 1);
                        }
                        this.sya = arrayList;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private List<String> zb(String str, List<String> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        if (list != null) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    public void ycx(lud ludVar) {
        if (this.lt == ludVar.ycx && this.ul == ludVar.zb && this.fby == ludVar.sya) {
            return;
        }
        this.lt = ludVar.ycx;
        this.ul = ludVar.zb;
        this.fby = ludVar.sya;
        String.format("Config updated: enable=%b, K=%d, Cooldown=%dms", Boolean.valueOf(this.lt), Integer.valueOf(this.ul), Long.valueOf(this.fby));
    }

    private String ycx(String str) {
        if (str == null) {
            return null;
        }
        try {
            Uri uri = Uri.parse(str);
            String host = uri.getHost();
            String path = uri.getPath();
            if (host != null && path != null) {
                if (path.isEmpty()) {
                    path = "/";
                }
                return host.concat(path);
            }
            return null;
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZO+iSZEA==", "f+EglAqyRdWVZ9ZTjRalOg==", "XOs5pQKoYeyFUw==", 74);
            return null;
        }
    }

    private String ycx(String str, String str2, List<String> list) {
        if (str.equals(ycx(str2))) {
            return str2;
        }
        for (String str3 : list) {
            if (str.equals(ycx(str3))) {
                return str3;
            }
        }
        return null;
    }

    public List<String> ycx(String str, List<String> list) {
        if (list != null && !list.isEmpty()) {
            if (!this.lt) {
                return zb(str, list);
            }
            String strYcx = ycx(str);
            if (strYcx == null) {
                return zb(str, list);
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            List<String> list2 = this.sya;
            Iterator<String> it = list2.iterator();
            while (it.hasNext()) {
                String strYcx2 = ycx(it.next(), str, list);
                if (strYcx2 != null && !arrayList.contains(strYcx2)) {
                    arrayList.add(strYcx2);
                }
            }
            for (String str2 : list) {
                if (!list2.contains(ycx(str2)) && !arrayList.contains(str2)) {
                    arrayList2.add(str2);
                }
            }
            if (!arrayList.isEmpty() && !arrayList2.isEmpty()) {
                arrayList.addAll(1, arrayList2);
            } else if (arrayList.isEmpty() && !arrayList2.isEmpty()) {
                arrayList.addAll(arrayList2);
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet(arrayList);
            linkedHashSet.add(str);
            linkedHashSet.addAll(list);
            ArrayList arrayList3 = new ArrayList(linkedHashSet);
            Long l = this.lud.get(strYcx);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if ((l == null || jCurrentTimeMillis >= l.longValue()) && arrayList3.remove(str)) {
                arrayList3.add(0, str);
            }
            arrayList3.toString();
            return arrayList3;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(str);
        return arrayList4;
    }

    public static sya ycx() {
        return ycx;
    }

    private boolean ycx(List<String> list, String str) {
        if (!list.isEmpty() && list.get(0).equals(str)) {
            return false;
        }
        list.remove(str);
        list.add(0, str);
        return true;
    }
}
