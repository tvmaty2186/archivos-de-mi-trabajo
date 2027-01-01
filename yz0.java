package defpackage;

import android.os.Bundle;
import androidx.compose.runtime.d;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class yz0 {
    public static /* synthetic */ boolean A(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, nm1 nm1Var) {
        ra2 ra2Var = l8c.b;
        while (!atomicReferenceFieldUpdater.compareAndSet(nm1Var, null, ra2Var)) {
            if (atomicReferenceFieldUpdater.get(nm1Var) != null) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean B(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, nm1 nm1Var, Object obj, nm1 nm1Var2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(nm1Var, obj, nm1Var2)) {
            if (atomicReferenceFieldUpdater.get(nm1Var) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean C(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, ca9 ca9Var, ca9 ca9Var2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(ca9Var, null, ca9Var2)) {
            if (atomicReferenceFieldUpdater.get(ca9Var) != null) {
                return false;
            }
        }
        return true;
    }

    public static void D(String str, Exception exc) {
        zy5.a.e("reelshort", str + exc);
    }

    public static int a(int i2, int i3, int i4) {
        return i4 - (Integer.numberOfLeadingZeros(i2) * i3);
    }

    public static int b(int i2, int i3, long j) {
        return i3 - (Long.numberOfLeadingZeros(j) * i2);
    }

    public static Bundle c(String str, String str2, String str3, String str4) {
        Bundle bundle = new Bundle();
        bundle.putString(str, str2);
        bundle.putString(str3, str4);
        return bundle;
    }

    public static ClassCastException d(Object obj) {
        obj.getClass();
        return new ClassCastException();
    }

    public static Object e(int i2, ArrayList arrayList) {
        return arrayList.get(arrayList.size() - i2);
    }

    public static String f(char c, String str, String str2) {
        return str + c + str2;
    }

    public static String g(RecyclerView recyclerView, StringBuilder sb) {
        sb.append(recyclerView.exceptionLabel());
        return sb.toString();
    }

    public static String h(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String i(Throwable th, StringBuilder sb) {
        sb.append(th.getMessage());
        return sb.toString();
    }

    public static String j(Locale locale, String str, Locale locale2) {
        locale.getClass();
        String lowerCase = str.toLowerCase(locale2);
        lowerCase.getClass();
        return lowerCase;
    }

    public static StringBuilder k(char c, String str, StringBuilder sb) {
        sb.append(Thread.currentThread().getName());
        sb.append(c);
        return new StringBuilder(str);
    }

    public static void l(int i2, String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
    }

    public static void m(d dVar, boolean z, boolean z2, boolean z3, boolean z4) {
        dVar.p(z);
        dVar.p(z2);
        dVar.p(z3);
        dVar.p(z4);
    }

    public static void n(Exception exc, String str, String str2) {
        rv.C(str2, str + exc);
    }

    public static /* synthetic */ void o(Object obj) {
        if (obj == null) {
            return;
        }
        j2b.c();
    }

    public static void p(String str, Exception exc) {
        rv.B(str + exc);
    }

    public static void q(String str, String str2, String str3, String str4, String str5) {
        rv.C(str5, str + str2 + str3 + str4);
    }

    public static void r(StringBuilder sb, long j, String str, int i2) {
        sb.append(j);
        sb.append(str);
        sb.append(i2);
    }

    public static void s(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        n39.K(sb.toString());
        throw null;
    }

    public static void t(LinkedHashMap linkedHashMap, String str, String str2, int i2, String str3) {
        linkedHashMap.put(str, str2);
        linkedHashMap.put(str3, Integer.valueOf(i2));
    }

    public static /* synthetic */ boolean u(AtomicReference atomicReference, Boolean bool) {
        while (!atomicReference.compareAndSet(null, bool)) {
            if (atomicReference.get() != null) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean v(AtomicReferenceArray atomicReferenceArray, int i2, Object obj, Object obj2) {
        while (!atomicReferenceArray.compareAndSet(i2, obj, obj2)) {
            if (atomicReferenceArray.get(i2) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean w(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, zz0 zz0Var, z5 z5Var, Object obj) {
        while (!atomicReferenceFieldUpdater.compareAndSet(zz0Var, z5Var, obj)) {
            if (atomicReferenceFieldUpdater.get(zz0Var) != z5Var) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean x(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, zz0 zz0Var, g67 g67Var, c01 c01Var) {
        while (!atomicReferenceFieldUpdater.compareAndSet(zz0Var, g67Var, c01Var)) {
            if (atomicReferenceFieldUpdater.get(zz0Var) != g67Var) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean y(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, zz0 zz0Var, g67 g67Var, Object obj) {
        while (!atomicReferenceFieldUpdater.compareAndSet(zz0Var, g67Var, obj)) {
            if (atomicReferenceFieldUpdater.get(zz0Var) != g67Var) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean z(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, zz0 zz0Var, Object obj, rj1 rj1Var) {
        while (!atomicReferenceFieldUpdater.compareAndSet(zz0Var, obj, rj1Var)) {
            if (atomicReferenceFieldUpdater.get(zz0Var) != obj) {
                return false;
            }
        }
        return true;
    }
}
