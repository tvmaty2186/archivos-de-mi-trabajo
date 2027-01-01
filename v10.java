package defpackage;

import androidx.compose.runtime.d;
import com.applovin.mediation.adapters.ByteDanceMediationAdapter;
import com.mbridge.msdk.foundation.tools.q0;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class v10 {
    public static /* synthetic */ boolean A(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, a aVar, Object obj, ra2 ra2Var) {
        while (!atomicReferenceFieldUpdater.compareAndSet(aVar, obj, ra2Var)) {
            if (atomicReferenceFieldUpdater.get(aVar) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean B(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, a aVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(aVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(aVar) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean C(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, a aVar, Object obj, Throwable th) {
        while (!atomicReferenceFieldUpdater.compareAndSet(aVar, obj, th)) {
            if (atomicReferenceFieldUpdater.get(aVar) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean D(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, a aVar, Function1 function1) {
        while (!atomicReferenceFieldUpdater.compareAndSet(aVar, null, function1)) {
            if (atomicReferenceFieldUpdater.get(aVar) != null) {
                return false;
            }
        }
        return true;
    }

    public static int a(int i2, int i3) {
        return String.valueOf(i2).length() + i3;
    }

    public static int b(int i2, int i3, int i4, int i5) {
        return ((i2 * i3) / i4) + i5;
    }

    public static Object c(int i2, List list) {
        return list.get(list.size() - i2);
    }

    public static String d(int i2, int i3, String str, StringBuilder sb) {
        sb.append(i2);
        sb.append(str);
        sb.append(i3);
        return sb.toString();
    }

    public static String e(File file, StringBuilder sb, String str) {
        sb.append(file.getPath());
        sb.append(str);
        return sb.toString();
    }

    public static String f(Object obj, String str, StringBuilder sb) {
        sb.append(obj);
        sb.append(str);
        return sb.toString();
    }

    public static String g(StringBuilder sb, int i2, char c) {
        sb.append(i2);
        sb.append(c);
        return sb.toString();
    }

    public static String h(StringBuilder sb, String str) {
        return str + ((Object) sb);
    }

    public static String i(StringBuilder sb, String str, int i2, String str2) {
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
        return sb.toString();
    }

    public static String j(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb.toString();
    }

    public static String k(StringBuilder sb, boolean z, char c) {
        sb.append(z);
        sb.append(c);
        return sb.toString();
    }

    public static StringBuilder l(int i2, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(i2);
        sb.append(str4);
        return sb;
    }

    public static HashMap m(Class cls, l10 l10Var) {
        HashMap map = new HashMap();
        map.put(cls, l10Var);
        return map;
    }

    public static LinkedHashMap n(String str, String str2, String str3, String str4) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(str, str2);
        linkedHashMap.put(str3, str4);
        return linkedHashMap;
    }

    public static Map o(HashMap map) {
        return Collections.unmodifiableMap(new HashMap(map));
    }

    public static void p(int i2, int i3, String str, String str2, StringBuilder sb) {
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
        sb.append(i3);
    }

    public static void q(int i2, androidx.compose.runtime.internal.a aVar, sm9 sm9Var, d dVar, int i3) {
        aVar.invoke(sm9Var, dVar, Integer.valueOf(i2));
        dVar.O(i3);
    }

    public static void r(int i2, String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
        sb.append(str3);
    }

    public static void s(String str, String str2, Throwable th) {
        q0.b(str2, str + th);
    }

    public static void t(StringBuilder sb, String str, ByteDanceMediationAdapter byteDanceMediationAdapter) {
        sb.append(str);
        byteDanceMediationAdapter.log(sb.toString());
    }

    public static /* synthetic */ void u(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, zz0 zz0Var, dx2 dx2Var) {
        while (!atomicReferenceFieldUpdater.compareAndSet(zz0Var, null, dx2Var) && atomicReferenceFieldUpdater.get(zz0Var) == null) {
        }
    }

    public static /* synthetic */ void v(a aVar) {
        if (aVar != null) {
            return;
        }
        j2b.c();
    }

    public static /* synthetic */ boolean w(AtomicReference atomicReference, sr5 sr5Var) {
        while (!atomicReference.compareAndSet(null, sr5Var)) {
            if (atomicReference.get() != null) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean x(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, zz0 zz0Var, rj1 rj1Var, rj1 rj1Var2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(zz0Var, rj1Var, rj1Var2)) {
            if (atomicReferenceFieldUpdater.get(zz0Var) != rj1Var) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean y(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, a aVar, ca9 ca9Var, u41 u41Var) {
        while (!atomicReferenceFieldUpdater.compareAndSet(aVar, ca9Var, u41Var)) {
            if (atomicReferenceFieldUpdater.get(aVar) != ca9Var) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean z(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, a aVar, ca9 ca9Var, ca9 ca9Var2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(aVar, ca9Var, ca9Var2)) {
            if (atomicReferenceFieldUpdater.get(aVar) != ca9Var) {
                return false;
            }
        }
        return true;
    }
}
