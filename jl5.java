package defpackage;

import android.widget.RelativeLayout;
import android.widget.TextView;
import com.applovin.impl.sdk.p;
import com.applovin.mediation.MaxAdListener;
import com.mbridge.msdk.foundation.same.report.l;
import com.newleaf.app.android.victor.profile.language.LanguageActivity;
import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.ServiceConfigurationError;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.internal.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class jl5 {
    public static /* synthetic */ boolean A(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, a aVar, a aVar2, a aVar3) {
        while (!atomicReferenceFieldUpdater.compareAndSet(aVar, aVar2, aVar3)) {
            if (atomicReferenceFieldUpdater.get(aVar) != aVar2) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean B(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, a aVar, a aVar2, a aVar3) {
        while (!atomicReferenceFieldUpdater.compareAndSet(aVar, aVar2, aVar3)) {
            if (atomicReferenceFieldUpdater.get(aVar) != aVar2) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean C(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, a aVar, a aVar2, a aVar3) {
        while (!atomicReferenceFieldUpdater.compareAndSet(aVar, aVar2, aVar3)) {
            if (atomicReferenceFieldUpdater.get(aVar) != aVar2) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean D(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, a aVar, a aVar2, a aVar3) {
        while (!atomicReferenceFieldUpdater.compareAndSet(aVar, aVar2, aVar3)) {
            if (atomicReferenceFieldUpdater.get(aVar) != aVar2) {
                return false;
            }
        }
        return true;
    }

    public static int a(int i2, int i3, int i4, int i5) {
        return ((i2 / i3) * i4) + i5;
    }

    public static l b(String str) {
        return new l.b(str).a();
    }

    public static Object c(Constructor constructor, boolean z, Object[] objArr, int i2) {
        constructor.setAccessible(z);
        return constructor.newInstance(Arrays.copyOf(objArr, i2));
    }

    public static String d(int i2, int i3, String str) {
        return str.substring(i3, str.length() - i2);
    }

    public static String e(int i2, int i3, String str, String str2) {
        return str + i2 + str2 + i3;
    }

    public static String f(int i2, String str, String str2, String str3) {
        return str + i2 + str2 + str3;
    }

    public static String g(long j, String str, StringBuilder sb) {
        sb.append(j);
        sb.append(str);
        return sb.toString();
    }

    public static String h(String str, String str2) {
        return str + str2;
    }

    public static String i(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static String j(StringBuilder sb, String str, int i2) {
        sb.append(str);
        sb.append(i2);
        return sb.toString();
    }

    public static String k(StringBuilder sb, List list, char c) {
        sb.append(list);
        sb.append(c);
        return sb.toString();
    }

    public static String l(StringBuilder sb, Map map, char c) {
        sb.append(map);
        sb.append(c);
        return sb.toString();
    }

    public static StringBuilder m(int i2, int i3, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i2);
        sb.append(str2);
        sb.append(i3);
        sb.append(str3);
        return sb;
    }

    public static Iterator n() {
        try {
            return Arrays.asList(new ml()).iterator();
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    public static LinkedHashMap o(String str, String str2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(str, str2);
        return linkedHashMap;
    }

    public static void p(int i2, int i3, int i4, int i5, int i6) {
        f6c.c(i2);
        f6c.c(i3);
        f6c.c(i4);
        f6c.c(i5);
        f6c.c(i6);
    }

    public static void q(TextView textView, String str, String str2, TextView textView2, int i2) {
        textView.getClass();
        w34.L(textView2, LanguageActivity.H(str, str2), i2);
    }

    public static /* synthetic */ void r(Object obj) {
        throw new ClassCastException();
    }

    public static void s(String str, int i2, RelativeLayout.LayoutParams layoutParams, int i3) {
        layoutParams.addRule(i3, str.substring(i2).hashCode());
    }

    public static void t(String str, String str2, String str3) {
        rv.C(str3, str + str2);
    }

    public static void u(StringBuilder sb, MaxAdListener maxAdListener, p pVar, String str) {
        sb.append(maxAdListener);
        pVar.a(str, sb.toString());
    }

    public static /* synthetic */ void v(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, dy5 dy5Var, fy5 fy5Var, fy5 fy5Var2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(dy5Var, fy5Var, fy5Var2) && atomicReferenceFieldUpdater.get(dy5Var) == fy5Var) {
        }
    }

    public static /* synthetic */ void w(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, fy5 fy5Var, fy5 fy5Var2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(fy5Var, null, fy5Var2) && atomicReferenceFieldUpdater.get(fy5Var) == null) {
        }
    }

    public static /* synthetic */ void x(a aVar) {
        if (aVar != null) {
            return;
        }
        j2b.c();
    }

    public static /* synthetic */ boolean y(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, fi5 fi5Var, fi5 fi5Var2, z57 z57Var) {
        while (!atomicReferenceFieldUpdater.compareAndSet(fi5Var, fi5Var2, z57Var)) {
            if (atomicReferenceFieldUpdater.get(fi5Var) != fi5Var2) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean z(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, fi5 fi5Var, Object obj, fs8 fs8Var) {
        while (!atomicReferenceFieldUpdater.compareAndSet(fi5Var, obj, fs8Var)) {
            if (atomicReferenceFieldUpdater.get(fi5Var) != obj) {
                return false;
            }
        }
        return true;
    }
}
