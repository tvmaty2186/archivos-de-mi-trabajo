package com.bytedance.sdk.openadsdk.oty;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.ry;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.mbridge.msdk.MBridgeConstans;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    public static List<String> ycx(List<String> list, boolean z, tn tnVar) {
        String strYcx = ry.ycx(pmi.ycx());
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next.contains("{TS}") || next.contains("__TS__")) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                next = next.replace("{TS}", String.valueOf(jCurrentTimeMillis)).replace("__TS__", String.valueOf(jCurrentTimeMillis));
            }
            if ((next.contains("{UID}") || next.contains("__UID__")) && !TextUtils.isEmpty(strYcx)) {
                next = next.replace("{UID}", strYcx).replace("__UID__", strYcx);
            }
            if (next.contains("__CID__") && tnVar != null && !TextUtils.isEmpty(tnVar.m336if())) {
                next = next.replace("__CID__", tnVar.m336if());
            }
            if (next.contains("__CTYPE__") && tnVar != null) {
                next = next.replace("__CTYPE__", String.valueOf(ycx(tnVar.pk())));
            }
            if (next.contains("__GAID__")) {
                next = next.replace("__GAID__", com.bytedance.sdk.openadsdk.thx.ycx.zb.ycx.ycx().zb());
            }
            if (next.contains("__OS__")) {
                next = next.replace("__OS__", MBridgeConstans.ENDCARD_URL_TYPE_PL);
            }
            if (next.contains("__UA1__")) {
                next = next.replace("__UA1__", URLEncoder.encode(oby.dj()));
            }
            if (z) {
                next = ycx(next);
            }
            arrayList.add(next);
        }
        return arrayList;
    }

    public static List<String> ycx(List<String> list, boolean z) {
        String strYcx = ry.ycx(pmi.ycx());
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next.contains("{TS}") || next.contains("__TS__")) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                next = next.replace("{TS}", String.valueOf(jCurrentTimeMillis)).replace("__TS__", String.valueOf(jCurrentTimeMillis));
            }
            if ((next.contains("{UID}") || next.contains("__UID__")) && !TextUtils.isEmpty(strYcx)) {
                next = next.replace("{UID}", strYcx).replace("__UID__", strYcx);
            }
            if (z) {
                next = ycx(next);
            }
            arrayList.add(next);
        }
        return arrayList;
    }

    public static String ycx(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strYcx = ry.ycx(pmi.ycx());
        if (str.contains("{TS}") || str.contains("__TS__")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            str = str.replace("{TS}", String.valueOf(jCurrentTimeMillis)).replace("__TS__", String.valueOf(jCurrentTimeMillis));
        }
        if ((str.contains("{UID}") || str.contains("__UID__")) && !TextUtils.isEmpty(strYcx)) {
            str = str.replace("{UID}", strYcx).replace("__UID__", strYcx);
        }
        return z ? ycx(str) : str;
    }

    private static String ycx(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return str.replace("[ss_random]", String.valueOf(new SecureRandom().nextLong())).replace("[ss_timestamp]", String.valueOf(System.currentTimeMillis()));
            } catch (Exception e) {
                sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5gDoStQ", "b/wslgidbfKSRuJJhR2z", "U+8jkQ+5SMOjRt5ehyWyKVjlGIcP", 88);
                htf.sya("TrackAdUrlUtils", e.getMessage());
            }
        }
        return str;
    }

    private static int ycx(int i2) {
        int i3 = 2;
        if (i2 != 2) {
            i3 = 3;
            if (i2 != 3) {
                i3 = 4;
                if (i2 != 4) {
                    i3 = 5;
                    if (i2 != 5 && i2 != 15) {
                        return -1;
                    }
                }
            }
        }
        return i3;
    }
}
