package defpackage;

import android.animation.ValueAnimator;
import com.android.billingclient.api.BillingResult;
import com.explorestack.protobuf.n;
import com.google.android.gms.ads.AdFormat;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.tools.v0;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.sync.a;
import kotlinx.coroutines.sync.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class ij6 {
    public static /* synthetic */ boolean A(AtomicReferenceArray atomicReferenceArray, int i2, Object obj) {
        while (!atomicReferenceArray.compareAndSet(i2, null, obj)) {
            if (atomicReferenceArray.get(i2) != null) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean B(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, Object obj, opa opaVar, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(obj, opaVar, obj2)) {
            if (atomicReferenceFieldUpdater.get(obj) != opaVar) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean C(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, a aVar, Object obj) {
        ra2 ra2Var = rv.c;
        while (!atomicReferenceFieldUpdater.compareAndSet(aVar, obj, ra2Var)) {
            if (atomicReferenceFieldUpdater.get(aVar) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean D(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, b bVar, ca9 ca9Var, ca9 ca9Var2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(bVar, ca9Var, ca9Var2)) {
            if (atomicReferenceFieldUpdater.get(bVar) != ca9Var) {
                return false;
            }
        }
        return true;
    }

    public static double a(double d, double d2, double d3, double d4) {
        return (d * d2 * d3) + d4;
    }

    public static float b(float f, float f2, float f3, float f4) {
        return (f3 - (f * f2)) * f4;
    }

    public static int c(float f) {
        return v0.a(c.n().d(), f);
    }

    public static int d(int i2, int i3, int i4) {
        return (Integer.hashCode(i2) + i3) * i4;
    }

    public static int e(int i2, Integer num) {
        return n.m(num.intValue()) + i2;
    }

    public static BillingResult f(int i2, String str) {
        BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
        builderNewBuilder.setResponseCode(i2);
        builderNewBuilder.setDebugMessage(str);
        return builderNewBuilder.build();
    }

    public static Object g(ValueAnimator valueAnimator) {
        valueAnimator.getClass();
        Object animatedValue = valueAnimator.getAnimatedValue();
        animatedValue.getClass();
        return animatedValue;
    }

    public static String h(char c, String str, String str2) {
        return str + str2 + c;
    }

    public static String i(char c, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(c);
        return sb.toString();
    }

    public static String j(int i2, int i3, String str, String str2, String str3) {
        return str + i2 + str2 + i3 + str3;
    }

    public static String k(int i2, String str, String str2) {
        return str + i2 + str2;
    }

    public static String l(long j, String str, String str2) {
        return str + j + str2;
    }

    public static String m(Class cls, String str) {
        return str + cls;
    }

    public static String n(String str, char c) {
        return str + c;
    }

    public static String o(String str, int i2, char c) {
        return str + i2 + c;
    }

    public static String p(StringBuilder sb, float f, char c) {
        sb.append(f);
        sb.append(c);
        return sb.toString();
    }

    public static String q(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    public static StringBuilder r(long j, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder s(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        return sb;
    }

    public static void t(int i2, String str) {
        te6.J0(str + i2);
    }

    public static /* synthetic */ void u(og8 og8Var) {
        throw new ClassCastException();
    }

    public static void v(String str, String str2, AdFormat adFormat) {
        str.getClass();
        str2.getClass();
        adFormat.getClass();
    }

    public static void w(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
    }

    public static void x(String str, String str2, String str3, String str4, String str5) {
        rv.S(str5, str + str2 + str3 + str4);
    }

    public static void y(StringBuilder sb, long j, String str, String str2) {
        sb.append(str);
        sb.append(j);
        sb.append(str2);
    }

    public static /* synthetic */ void z(AtomicReference atomicReference, List list) {
        while (!atomicReference.compareAndSet(null, list) && atomicReference.get() == null) {
        }
    }
}
