package com.facebook.appevents.iap;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import com.facebook.appevents.OperationalDataEnum;
import com.facebook.appevents.p;
import com.facebook.internal.FeatureManager$Feature;
import com.facebook.internal.a0;
import com.facebook.internal.c0;
import com.facebook.internal.w;
import com.facebook.j0;
import defpackage.dw4;
import defpackage.st1;
import defpackage.xv4;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class i {
    public static String d;
    public static final i a = new i();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final ConcurrentHashMap c = new ConcurrentHashMap();
    public static final AtomicBoolean e = new AtomicBoolean(false);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.os.BaseBundle] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.os.BaseBundle] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    public static final synchronized Bundle c(List list, long j, boolean z, List list2) {
        Bundle bundle;
        Bundle bundle2;
        ?? r11;
        boolean z2;
        Bundle bundle3;
        ?? r7;
        ?? r0;
        Object obj;
        long jLongValue;
        Bundle bundle4 = null;
        bundle4 = null;
        if (st1.a.contains(i.class)) {
            return null;
        }
        try {
            list.getClass();
            list2.getClass();
            if (list2.isEmpty()) {
                return null;
            }
            if (list.size() != list2.size()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = list.size();
            ?? bundle5 = 0;
            int i2 = 0;
            while (i2 < size) {
                xv4 xv4Var = (xv4) list.get(i2);
                Pair pair = (Pair) list2.get(i2);
                Bundle bundle6 = (Bundle) pair.component1();
                p pVar = (p) pair.component2();
                int i3 = i2;
                xv4 xv4Var2 = new xv4(xv4Var.a, new BigDecimal(String.valueOf(xv4Var.b)).setScale(2, RoundingMode.HALF_UP).doubleValue(), xv4Var.c);
                List<Pair> list3 = z ? (List) b.get(xv4Var2) : (List) c.get(xv4Var2);
                List list4 = list3;
                if (list4 == null || list4.isEmpty()) {
                    Bundle bundle7 = bundle4;
                    Bundle bundle8 = bundle7;
                    Bundle bundle9 = bundle8;
                    r11 = bundle9;
                    z2 = false;
                    r0 = bundle8;
                    r7 = bundle9;
                    bundle3 = bundle7;
                } else {
                    Bundle bundle10 = bundle4;
                    Bundle bundle11 = bundle10;
                    ?? ValueOf = bundle11;
                    z2 = false;
                    Object objB = bundle10;
                    Bundle bundle12 = bundle4;
                    Object obj2 = bundle11;
                    for (Pair pair2 : list3) {
                        long jLongValue2 = ((Number) pair2.getFirst()).longValue();
                        Pair pair3 = (Pair) pair2.getSecond();
                        Bundle bundle13 = (Bundle) pair3.component1();
                        p pVar2 = (p) pair3.component2();
                        long jAbs = Math.abs(j - jLongValue2);
                        List list5 = dw4.a;
                        a0 a0VarB = c0.b(j0.b());
                        if (a0VarB != null) {
                            bundle2 = bundle12;
                            try {
                                obj = a0VarB.A;
                                bundle2 = bundle2;
                            } catch (Throwable th) {
                                th = th;
                                bundle = bundle2;
                            }
                        } else {
                            bundle2 = bundle12;
                        }
                        if (obj != null) {
                            obj = bundle12;
                            Long l = a0VarB.A;
                            if (l != null && l.longValue() == 0) {
                                obj = bundle12;
                                jLongValue = dw4.c;
                            } else {
                                jLongValue = a0VarB.A.longValue();
                            }
                        } else {
                            obj = bundle12;
                            jLongValue = dw4.c;
                        }
                        if (jAbs <= jLongValue && (ValueOf == 0 || jLongValue2 < ValueOf.longValue())) {
                            i iVar = a;
                            boolean z3 = !z;
                            if (st1.a.contains(i.class)) {
                                objB = bundle2;
                            } else {
                                try {
                                    objB = iVar.b(bundle6, pVar, bundle13, pVar2, z3, false);
                                } catch (Throwable th2) {
                                    st1.a(i.class, th2);
                                    objB = bundle2;
                                }
                            }
                            String strB = a.b(bundle6, pVar, bundle13, pVar2, z3, true);
                            obj2 = obj2;
                            if (strB != null) {
                                obj2 = strB;
                            }
                            if (objB != null) {
                                ValueOf = Long.valueOf(jLongValue2);
                                arrayList.add(new Pair(xv4Var2, Long.valueOf(jLongValue2)));
                                z2 = true;
                            }
                        }
                        bundle12 = bundle2;
                        objB = objB;
                        obj2 = obj2;
                        ValueOf = ValueOf;
                    }
                    bundle3 = bundle12;
                    r0 = objB;
                    r7 = obj2;
                    r11 = ValueOf;
                }
                if (r7 != 0) {
                    if (bundle5 == 0) {
                        bundle5 = new Bundle();
                    }
                    bundle5.putString("fb_iap_test_dedup_result", "1");
                    bundle5.putString("fb_iap_test_dedup_key_used", r7);
                }
                if (z2) {
                    if (bundle5 == 0) {
                        bundle5 = new Bundle();
                    }
                    bundle5.putString("fb_iap_non_deduped_event_time", String.valueOf(r11 != 0 ? r11.longValue() / 1000 : 0L));
                    bundle5.putString("fb_iap_actual_dedup_result", "1");
                    bundle5.putString("fb_iap_actual_dedup_key_used", r0);
                }
                if (z && !z2) {
                    ConcurrentHashMap concurrentHashMap = c;
                    if (concurrentHashMap.get(xv4Var2) == null) {
                        concurrentHashMap.put(xv4Var2, new ArrayList());
                    }
                    List list6 = (List) concurrentHashMap.get(xv4Var2);
                    if (list6 != null) {
                        list6.add(new Pair(Long.valueOf(j), new Pair(bundle6, pVar)));
                    }
                } else if (!z && !z2) {
                    ConcurrentHashMap concurrentHashMap2 = b;
                    if (concurrentHashMap2.get(xv4Var2) == null) {
                        concurrentHashMap2.put(xv4Var2, new ArrayList());
                    }
                    List list7 = (List) concurrentHashMap2.get(xv4Var2);
                    if (list7 != null) {
                        list7.add(new Pair(Long.valueOf(j), new Pair(bundle6, pVar)));
                    }
                }
                i2 = i3 + 1;
                bundle4 = bundle3;
                bundle5 = bundle5;
            }
            bundle2 = bundle4;
            int size2 = arrayList.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj3 = arrayList.get(i4);
                i4++;
                Pair pair4 = (Pair) obj3;
                List list8 = z ? (List) b.get(pair4.getFirst()) : (List) c.get(pair4.getFirst());
                if (list8 != null) {
                    Iterator it = list8.iterator();
                    int i5 = 0;
                    while (it.hasNext()) {
                        int i6 = i5 + 1;
                        if (((Number) ((Pair) it.next()).getFirst()).longValue() == ((Number) pair4.getSecond()).longValue()) {
                            list8.remove(i5);
                            break;
                        }
                        i5 = i6;
                    }
                    if (z) {
                        if (list8.isEmpty()) {
                            b.remove(pair4.getFirst());
                        } else {
                            b.put(pair4.getFirst(), list8);
                        }
                    } else if (list8.isEmpty()) {
                        c.remove(pair4.getFirst());
                    } else {
                        c.put(pair4.getFirst(), list8);
                    }
                }
            }
            return bundle5;
        } catch (Throwable th3) {
            th = th3;
            bundle = bundle4;
        }
        st1.a(i.class, th);
        return bundle;
    }

    public static final void d() {
        if (st1.a.contains(i.class)) {
            return;
        }
        try {
            if (e.get()) {
                InAppPurchaseUtils.BillingClientVersion billingClientVersionA = a.a();
                int i2 = h.$EnumSwitchMapping$0[billingClientVersionA.ordinal()];
                if (i2 == 2) {
                    a.b(InAppPurchaseUtils.BillingClientVersion.V1);
                    return;
                }
                if (i2 != 3) {
                    if (i2 == 4 && w.b(FeatureManager$Feature.IapLoggingLib5To7)) {
                        b.b(j0.a(), billingClientVersionA);
                        return;
                    }
                    return;
                }
                if (w.b(FeatureManager$Feature.IapLoggingLib2)) {
                    b.b(j0.a(), billingClientVersionA);
                } else {
                    a.b(InAppPurchaseUtils.BillingClientVersion.V2_V4);
                }
            }
        } catch (Throwable th) {
            st1.a(i.class, th);
        }
    }

    public final InAppPurchaseUtils.BillingClientVersion a() {
        Set set = st1.a;
        try {
            if (set.contains(this)) {
                return null;
            }
            try {
                Context contextA = j0.a();
                ApplicationInfo applicationInfo = contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128);
                applicationInfo.getClass();
                String string = applicationInfo.metaData.getString("com.google.android.play.billingclient.version");
                if (string == null) {
                    return InAppPurchaseUtils.BillingClientVersion.NONE;
                }
                List listSplit$default = StringsKt__StringsKt.split$default(string, new String[]{"."}, false, 3, 2, null);
                if (string.length() == 0) {
                    return InAppPurchaseUtils.BillingClientVersion.V5_V7;
                }
                String strConcat = "GPBL.".concat(string);
                if (!set.contains(i.class)) {
                    try {
                        d = strConcat;
                    } catch (Throwable th) {
                        st1.a(i.class, th);
                    }
                }
                Integer intOrNull = StringsKt.toIntOrNull((String) listSplit$default.get(0));
                if (intOrNull == null) {
                    return InAppPurchaseUtils.BillingClientVersion.V5_V7;
                }
                int iIntValue = intOrNull.intValue();
                if (iIntValue == 1) {
                    return InAppPurchaseUtils.BillingClientVersion.V1;
                }
                return iIntValue < 5 ? InAppPurchaseUtils.BillingClientVersion.V2_V4 : InAppPurchaseUtils.BillingClientVersion.V5_V7;
            } catch (Exception unused) {
                return InAppPurchaseUtils.BillingClientVersion.V5_V7;
            }
        } catch (Throwable th2) {
            st1.a(this, th2);
            return null;
        }
    }

    public final String b(Bundle bundle, p pVar, Bundle bundle2, p pVar2, boolean z, boolean z2) {
        if (!st1.a.contains(this)) {
            try {
                List<Pair> listD = z2 ? dw4.d(z) : dw4.c(z);
                if (listD != null) {
                    for (Pair pair : listD) {
                        Map map = p.b;
                        Object objR = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0.r(OperationalDataEnum.IAPParameters, (String) pair.getFirst(), bundle, pVar);
                        String str = objR instanceof String ? (String) objR : null;
                        if (str != null && str.length() != 0) {
                            for (String str2 : (List) pair.getSecond()) {
                                Map map2 = p.b;
                                Object objR2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0.r(OperationalDataEnum.IAPParameters, str2, bundle2, pVar2);
                                String str3 = objR2 instanceof String ? (String) objR2 : null;
                                if (str3 != null && str3.length() != 0 && str3.equals(str)) {
                                    return z ? (String) pair.getFirst() : str2;
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                st1.a(this, th);
                return null;
            }
        }
        return null;
    }
}
