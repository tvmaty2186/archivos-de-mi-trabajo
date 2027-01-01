package com.newleaf.app.android.victor.marketing;

import android.os.SystemClock;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.marketing.bean.PopupBundle;
import com.newleaf.app.android.victor.util.c;
import defpackage.xh5;
import defpackage.xxa;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final a a = new a();
    public static volatile PopupBundle b;
    public static volatile String c;
    public static volatile Integer d;
    public static volatile long e;
    public static volatile boolean f;
    public static long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static long f2151h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile xh5 f2152i;
    public static volatile long j;
    public static volatile boolean k;
    public static volatile String l;
    public static volatile boolean m;

    public static final void a() {
        String str;
        a aVar = a;
        synchronized (aVar) {
            str = l;
            l = null;
        }
        if (str == null) {
            return;
        }
        aVar.f(str, false);
    }

    public static int b() {
        Integer num = d;
        if (num != null && Intrinsics.b(c, xxa.a.A())) {
            return num.intValue();
        }
        UserInfo userInfoB = xxa.a.B();
        if (userInfoB != null) {
            return userInfoB.getPopupBundleSwitch();
        }
        return 0;
    }

    public static boolean c() {
        return b() == 1;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001c  */
    /* JADX WARN: Code duplicated, block: B:12:0x0024  */
    /* JADX WARN: Code duplicated, block: B:14:0x0030  */
    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    public static long e() {
        UserInfo userInfoB;
        long jLongValue;
        long popupBundleInterval;
        Long lValueOf;
        PopupBundle popupBundle = b;
        Long l2 = null;
        if (popupBundle != null) {
            long popup_bundle_interval = popupBundle.getPopup_bundle_interval();
            Long lValueOf2 = Long.valueOf(popup_bundle_interval);
            if (popup_bundle_interval <= 0) {
                lValueOf2 = null;
            }
            if (lValueOf2 != null) {
                jLongValue = lValueOf2.longValue();
            } else {
                userInfoB = xxa.a.B();
                if (userInfoB != null) {
                    popupBundleInterval = userInfoB.getPopupBundleInterval();
                    lValueOf = Long.valueOf(popupBundleInterval);
                    if (popupBundleInterval > 0) {
                        l2 = lValueOf;
                    }
                }
                if (l2 != null) {
                    jLongValue = l2.longValue();
                } else {
                    jLongValue = 3600;
                }
            }
        } else {
            userInfoB = xxa.a.B();
            if (userInfoB != null) {
                popupBundleInterval = userInfoB.getPopupBundleInterval();
                lValueOf = Long.valueOf(popupBundleInterval);
                if (popupBundleInterval > 0) {
                    l2 = lValueOf;
                }
            }
            if (l2 != null) {
                jLongValue = l2.longValue();
            } else {
                jLongValue = 3600;
            }
        }
        return jLongValue * 1000;
    }

    public static PopupBundle h() {
        PopupBundle popupBundle = b;
        if (popupBundle != null && c() && Intrinsics.b(c, xxa.a.A())) {
            return popupBundle;
        }
        return null;
    }

    public final void d(Integer num, String str) {
        if (num == null || xxa.a.B() == null) {
            return;
        }
        if (num.intValue() == b()) {
            return;
        }
        f("switch_".concat(str), false);
    }

    public final void f(String str, boolean z) {
        synchronized (this) {
            if (f) {
                if (z) {
                    l = str;
                }
                return;
            }
            f = true;
            boolean z2 = m;
            long j2 = e;
            String strA = xxa.a.A();
            Lazy lazy = c.a;
            c.c(null, "api/video/store/popupBundle", new MarketingPopupBundleManager$request$2(j2, str, null), new MarketingPopupBundleManager$request$3(j2, strA, z2, str, null));
        }
    }

    public final void g(long j2) {
        synchronized (this) {
            try {
                long j3 = e;
                j = SystemClock.elapsedRealtime() + j2;
                xh5 xh5Var = f2152i;
                xh5 xh5VarB = null;
                if (xh5Var != null) {
                    xh5Var.h(null);
                }
                if (!k) {
                    Lazy lazy = c.a;
                    xh5VarB = c.b(null, null, new MarketingPopupBundleManager$scheduleRefreshTimer$1$1(j2, j3, null), 7);
                }
                f2152i = xh5VarB;
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i() {
        synchronized (this) {
            try {
                xh5 xh5Var = f2152i;
                if (xh5Var != null) {
                    xh5Var.h(null);
                }
                f2152i = null;
                j = 0L;
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
