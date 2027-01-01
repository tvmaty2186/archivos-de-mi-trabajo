package io.bidmachine;

import android.text.TextUtils;
import defpackage.ac3;
import defpackage.az5;
import defpackage.ce;
import defpackage.eb0;
import defpackage.rf9;
import defpackage.sga;
import defpackage.yz0;
import defpackage.yz6;
import io.bidmachine.core.NetworkRequest$Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class s {
    public static String a(Object obj, String str, String str2) {
        return str.replace(yz0.h("${", str2, "}"), String.valueOf(obj)).replace(yz0.h("%24%7B", str2, "%7D"), String.valueOf(obj));
    }

    public static String b(String str, sga sgaVar, int i2, int i3, ac3 ac3Var) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strA = a(Integer.valueOf(i3), a(Integer.valueOf(i2), a(Integer.valueOf(i2), str, "BM_EVENT_CODE"), "BM_ACTION_CODE"), "BM_ERROR_REASON");
        if (ac3Var != null) {
            String str2 = ac3Var.b;
            if (str2 != null) {
                strA = a(str2, strA, "AUCTION_SEAT_ID");
            }
            Double d = ac3Var.c;
            if (d != null) {
                strA = a(d, strA, "AUCTION_PRICE");
            }
        }
        if (sgaVar != null) {
            strA = a(Long.valueOf(sgaVar.b), a(Long.valueOf(sgaVar.a), strA, "BM_ACTION_START"), "BM_ACTION_FINISH");
            HashMap map = sgaVar.c;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str3 = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (!TextUtils.isEmpty(str3) && value != null) {
                        strA = a(value, strA, str3);
                    }
                }
            }
        }
        return strA;
    }

    public static ArrayList c(rf9 rf9Var, TrackEventType trackEventType) {
        List list = (List) t.c().l.get(trackEventType);
        ArrayList arrayList = list != null ? new ArrayList(list) : null;
        List trackingUrls = rf9Var.getTrackingUrls(trackEventType);
        if (trackingUrls != null) {
            if (arrayList == null) {
                return new ArrayList(trackingUrls);
            }
            arrayList.addAll(trackingUrls);
        }
        return arrayList;
    }

    public static void d(String str, yz6 yz6Var) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        new ApiRequest.Builder().url(str).setMethod(NetworkRequest$Method.Get).setDataBinder(new ApiRequest.ApiTrackerDataBinder()).setCallback(yz6Var).request();
    }

    public static void e(List list, sga sgaVar, int i2, eb0 eb0Var) {
        if (list != null && eb0Var.c) {
            az5.a(new ce(eb0Var, 3));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                d(b((String) it.next(), sgaVar, i2, eb0Var.a, null), null);
            }
        }
    }
}
