package defpackage;

import android.os.Bundle;
import com.facebook.appevents.OperationalDataEnum;
import com.facebook.appevents.p;
import com.facebook.internal.a0;
import com.facebook.j0;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0;
import java.util.ArrayList;
import java.util.Currency;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class dw4 {
    public static final List a = a.b("fb_currency");
    public static final List b = a.b("_valueToSum");
    public static final long c = ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
    public static final List d = cd1.i(new Pair("fb_iap_product_id", a.b("fb_iap_product_id")), new Pair("fb_iap_product_description", a.b("fb_iap_product_description")), new Pair("fb_iap_product_title", a.b("fb_iap_product_title")), new Pair("fb_iap_purchase_token", a.b("fb_iap_purchase_token")));

    public static Pair a(Bundle bundle, Bundle bundle2, p pVar) {
        if (bundle == null) {
            return new Pair(bundle2, pVar);
        }
        try {
            for (String str : bundle.keySet()) {
                String string = bundle.getString(str);
                if (string != null) {
                    Map map = p.b;
                    OperationalDataEnum operationalDataEnum = OperationalDataEnum.IAPParameters;
                    str.getClass();
                    Pair pairQ = c0.q(operationalDataEnum, str, string, bundle2, pVar);
                    Bundle bundle3 = (Bundle) pairQ.component1();
                    pVar = (p) pairQ.component2();
                    bundle2 = bundle3;
                }
            }
        } catch (Exception unused) {
        }
        return new Pair(bundle2, pVar);
    }

    public static Currency b(Bundle bundle) {
        String string;
        a0 a0VarB = com.facebook.internal.c0.b(j0.b());
        for (String str : ((a0VarB != null ? a0VarB.w : null) == null || a0VarB.w.isEmpty()) ? a : a0VarB.w) {
            if (bundle != null) {
                try {
                    string = bundle.getString(str);
                } catch (Exception unused) {
                    continue;
                }
            } else {
                string = null;
            }
            if (string != null && string.length() != 0) {
                return Currency.getInstance(string);
            }
        }
        return null;
    }

    public static List c(boolean z) {
        a0 a0VarB = com.facebook.internal.c0.b(j0.b());
        if ((a0VarB != null ? a0VarB.y : null) != null) {
            List<Pair> list = a0VarB.y;
            if (!list.isEmpty()) {
                if (!z) {
                    return list;
                }
                ArrayList arrayList = new ArrayList();
                for (Pair pair : list) {
                    Iterator it = ((List) pair.getSecond()).iterator();
                    while (it.hasNext()) {
                        arrayList.add(new Pair((String) it.next(), a.b(pair.getFirst())));
                    }
                }
                return arrayList;
            }
        }
        return d;
    }

    public static List d(boolean z) {
        a0 a0VarB = com.facebook.internal.c0.b(j0.b());
        if (a0VarB == null) {
            return null;
        }
        List<Pair> list = a0VarB.z;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        if (!z) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Pair pair : list) {
            Iterator it = ((List) pair.getSecond()).iterator();
            while (it.hasNext()) {
                arrayList.add(new Pair((String) it.next(), a.b(pair.getFirst())));
            }
        }
        return arrayList;
    }

    public static Double e(Double d2, Bundle bundle) {
        if (d2 != null) {
            return d2;
        }
        a0 a0VarB = com.facebook.internal.c0.b(j0.b());
        Iterator it = (((a0VarB != null ? a0VarB.x : null) == null || a0VarB.x.isEmpty()) ? b : a0VarB.x).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (bundle != null) {
                try {
                    return Double.valueOf(bundle.getDouble(str));
                } catch (Exception unused) {
                    continue;
                }
            }
        }
        return null;
    }
}
