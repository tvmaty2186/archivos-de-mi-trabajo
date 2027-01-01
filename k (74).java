package com.facebook.appevents;

import android.content.Context;
import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.LoggingBehavior;
import com.facebook.internal.FeatureManager$Feature;
import com.facebook.internal.g1;
import com.facebook.internal.t0;
import com.facebook.internal.w;
import com.facebook.internal.y;
import com.facebook.j0;
import defpackage.dw4;
import defpackage.fa0;
import defpackage.fc0;
import defpackage.h36;
import defpackage.hb9;
import defpackage.ho0;
import defpackage.j8;
import defpackage.nw9;
import defpackage.st1;
import defpackage.xv4;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.UUID;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.Pair;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class k {
    public static ScheduledThreadPoolExecutor c;
    public static final AppEventsLogger$FlushBehavior d = AppEventsLogger$FlushBehavior.AUTO;
    public static final Object e = new Object();
    public static String f;
    public static boolean g;
    public final String a;
    public final AccessTokenAppIdPair b;

    public k(String str, String str2) {
        g.r();
        this.a = str;
        AccessToken.Companion.getClass();
        AccessToken accessTokenD = com.facebook.e.d();
        if (accessTokenD == null || accessTokenD.isExpired() || !(str2 == null || str2.equals(accessTokenD.getApplicationId()))) {
            if (str2 == null) {
                g.n(j0.a(), "context");
                str2 = j0.b();
            }
            this.b = new AccessTokenAppIdPair(null, str2);
        } else {
            this.b = new AccessTokenAppIdPair(accessTokenD);
        }
        com.facebook.g.l();
    }

    public static final String a() {
        if (st1.a.contains(k.class)) {
            return null;
        }
        try {
            return f;
        } catch (Throwable th) {
            st1.a(k.class, th);
            return null;
        }
    }

    public static final ScheduledThreadPoolExecutor b() {
        if (st1.a.contains(k.class)) {
            return null;
        }
        try {
            return c;
        } catch (Throwable th) {
            st1.a(k.class, th);
            return null;
        }
    }

    public static final Object c() {
        if (st1.a.contains(k.class)) {
            return null;
        }
        try {
            return e;
        } catch (Throwable th) {
            st1.a(k.class, th);
            return null;
        }
    }

    public static void f(k kVar, String str, Double d2, Bundle bundle, boolean z, UUID uuid) {
        if (st1.a.contains(k.class)) {
            return;
        }
        try {
            kVar.e(str, d2, bundle, z, uuid, null);
        } catch (Throwable th) {
            st1.a(k.class, th);
        }
    }

    public final void d(Bundle bundle, String str) {
        k kVar;
        if (st1.a.contains(this)) {
            return;
        }
        try {
            kVar = this;
            try {
                f(kVar, str, null, bundle, false, j8.b());
            } catch (Throwable th) {
                th = th;
                st1.a(kVar, th);
            }
        } catch (Throwable th2) {
            th = th2;
            kVar = this;
        }
    }

    public final void e(String str, Double d2, Bundle bundle, boolean z, UUID uuid, p pVar) {
        p pVar2 = pVar;
        if (st1.a.contains(this) || str == null) {
            return;
        }
        try {
            if (str.length() == 0) {
                return;
            }
            if (!z && fa0.g() && (str.equals("fb_mobile_purchase") || str.equals("Subscribe") || str.equals("StartTrial"))) {
                if ((w.b(FeatureManager$Feature.AndroidManualImplicitPurchaseDedupe) && str.equals("fb_mobile_purchase")) || (w.b(FeatureManager$Feature.AndroidManualImplicitSubsDedupe) && (str.equals("Subscribe") || str.equals("StartTrial")))) {
                    Double dE = dw4.e(d2, bundle);
                    Currency currencyB = dw4.b(bundle);
                    if (dE != null && currencyB != null) {
                        Pair pairA = dw4.a(com.facebook.appevents.iap.i.c(kotlin.collections.a.b(new xv4(str, dE.doubleValue(), currencyB)), System.currentTimeMillis(), false, kotlin.collections.a.b(new Pair(bundle, pVar2))), bundle, pVar2);
                        Bundle bundle2 = (Bundle) pairA.component1();
                        pVar2 = (p) pairA.component2();
                        bundle = bundle2;
                    }
                }
            }
            if (y.b("app_events_killswitch", j0.b(), false)) {
                com.facebook.g gVar = t0.d;
                com.facebook.g.p(LoggingBehavior.APP_EVENTS, "AppEvents", "KillSwitch is enabled and fail to log app event: %s", str);
                return;
            }
            if (ho0.a(str)) {
                return;
            }
            Pair pairC = com.facebook.g.c(bundle, pVar2, z);
            Bundle bundle3 = (Bundle) pairC.component1();
            p pVar3 = (p) pairC.component2();
            try {
                if (!com.facebook.appevents.integrity.a.a.c(bundle3)) {
                    hb9.b(bundle3, str);
                }
                fc0.a(bundle3);
                h36.q(bundle3, str);
                nw9.d(bundle3);
                com.facebook.appevents.integrity.a.b(bundle3);
                com.facebook.g.a(new AppEvent(this.a, str, d2, bundle3, z, j8.k == 0, uuid, pVar3), this.b);
            } catch (FacebookException e2) {
                com.facebook.g gVar2 = t0.d;
                com.facebook.g.p(LoggingBehavior.APP_EVENTS, "AppEvents", "Invalid app event: %s", e2.toString());
            } catch (JSONException e3) {
                com.facebook.g gVar3 = t0.d;
                com.facebook.g.p(LoggingBehavior.APP_EVENTS, "AppEvents", "JSON encoding for app event failed: '%s'", e3.toString());
            }
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    public final void g(Bundle bundle, String str) {
        k kVar;
        if (st1.a.contains(this)) {
            return;
        }
        try {
            kVar = this;
            try {
                f(kVar, str, null, bundle, true, j8.b());
            } catch (Throwable th) {
                th = th;
                st1.a(kVar, th);
            }
        } catch (Throwable th2) {
            th = th2;
            kVar = this;
        }
    }

    public final void h(BigDecimal bigDecimal, Currency currency, Bundle bundle, boolean z, p pVar) {
        Throwable th;
        k kVar;
        if (st1.a.contains(this)) {
            return;
        }
        try {
            if (bigDecimal == null) {
                com.facebook.g gVar = t0.d;
                com.facebook.g.o(LoggingBehavior.DEVELOPER_ERRORS, "AppEvents", "purchaseAmount cannot be null");
                return;
            }
            if (currency == null) {
                com.facebook.g gVar2 = t0.d;
                com.facebook.g.o(LoggingBehavior.DEVELOPER_ERRORS, "AppEvents", "currency cannot be null");
                return;
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = bundle;
            try {
                bundle2.putString("fb_currency", currency.getCurrencyCode());
                kVar = this;
                try {
                    kVar.e("fb_mobile_purchase", Double.valueOf(bigDecimal.doubleValue()), bundle2, z, j8.b(), pVar);
                    try {
                        if (com.facebook.g.i() != AppEventsLogger$FlushBehavior.EXPLICIT_ONLY) {
                            h.c(FlushReason.EAGER_FLUSHING_EVENT);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        st1.a(kVar, th);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    st1.a(kVar, th);
                }
            } catch (Throwable th4) {
                th = th4;
                kVar = this;
            }
        } catch (Throwable th5) {
            th = th5;
            kVar = this;
        }
    }

    public k(Context context, String str) {
        this(g1.l(context), str);
    }
}
