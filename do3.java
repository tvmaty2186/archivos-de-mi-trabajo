package defpackage;

import androidx.fragment.app.Fragment;
import com.applovin.shadow.okio.Path;
import com.bytedance.sdk.openadsdk.pmi.zb.ycx;
import com.explorestack.protobuf.StringValue;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.d;
import kotlinx.coroutines.internal.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class do3 {
    public static /* synthetic */ boolean A(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, d dVar, fi5 fi5Var) {
        f83 f83Var = ki1.j;
        while (!atomicReferenceFieldUpdater.compareAndSet(dVar, fi5Var, f83Var)) {
            if (atomicReferenceFieldUpdater.get(dVar) != fi5Var) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean B(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, d dVar, Object obj) {
        f83 f83Var = ki1.j;
        while (!atomicReferenceFieldUpdater.compareAndSet(dVar, obj, f83Var)) {
            if (atomicReferenceFieldUpdater.get(dVar) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean C(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, d dVar, Object obj, z57 z57Var) {
        while (!atomicReferenceFieldUpdater.compareAndSet(dVar, obj, z57Var)) {
            if (atomicReferenceFieldUpdater.get(dVar) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean D(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, d dVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(dVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(dVar) != obj) {
                return false;
            }
        }
        return true;
    }

    public static int a(int i2, int i3, int i4, int i5) {
        return i5 - ((i2 + i3) * i4);
    }

    public static ycx b(String str) {
        ycx ycxVar = new ycx();
        ycxVar.zb(str);
        return ycxVar;
    }

    public static StringValue c(StringValue stringValue, StringValue stringValue2) {
        return StringValue.newBuilder(stringValue).mergeFrom(stringValue2).buildPartial();
    }

    public static String d() {
        String string = UUID.randomUUID().toString();
        string.getClass();
        return string;
    }

    public static String e(int i2, String str, String str2) {
        return str + str2 + i2;
    }

    public static String f(Path path, String str) {
        return str + path;
    }

    public static String g(Exception exc, StringBuilder sb) {
        sb.append(exc.getMessage());
        return sb.toString();
    }

    public static String h(String str, Fragment fragment, String str2) {
        return str + fragment + str2;
    }

    public static String i(String str, String str2) {
        return str + str2;
    }

    public static String j(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String k(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static String l(StringBuilder sb, long j, String str, String str2) {
        sb.append(str);
        sb.append(j);
        sb.append(str2);
        return sb.toString();
    }

    public static StringBuilder m(String str, char c) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(c);
        return sb;
    }

    public static LinkedHashMap n(String str, String str2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(str, str2);
        return linkedHashMap;
    }

    public static Map o() {
        return Collections.synchronizedMap(new HashMap());
    }

    public static void p(int i2, String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(i2);
    }

    public static /* synthetic */ void q(mi5 mi5Var, Object obj, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, d dVar) {
        while (!atomicReferenceFieldUpdater.compareAndSet(dVar, mi5Var, obj) && atomicReferenceFieldUpdater.get(dVar) == mi5Var) {
        }
    }

    public static void r(String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
    }

    public static void s(HashMap map, String str, Integer num, int i2, String str2) {
        map.put(str, num);
        map.put(str2, Integer.valueOf(i2));
    }

    public static /* synthetic */ void t(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, d dVar, f83 f83Var, yw4 yw4Var) {
        while (!atomicReferenceFieldUpdater.compareAndSet(dVar, f83Var, yw4Var) && atomicReferenceFieldUpdater.get(dVar) == f83Var) {
        }
    }

    public static /* synthetic */ void u(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, d dVar, fi5 fi5Var, a aVar) {
        while (!atomicReferenceFieldUpdater.compareAndSet(dVar, fi5Var, aVar) && atomicReferenceFieldUpdater.get(dVar) == fi5Var) {
        }
    }

    public static /* synthetic */ boolean v(mi5 mi5Var, Object obj, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, d dVar) {
        while (!atomicReferenceFieldUpdater.compareAndSet(dVar, obj, mi5Var)) {
            if (atomicReferenceFieldUpdater.get(dVar) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean w(AtomicReference atomicReference, eo3 eo3Var) {
        while (!atomicReference.compareAndSet(null, eo3Var)) {
            if (atomicReference.get() != null) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean x(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, d dVar, f83 f83Var, d61 d61Var) {
        while (!atomicReferenceFieldUpdater.compareAndSet(dVar, f83Var, d61Var)) {
            if (atomicReferenceFieldUpdater.get(dVar) != f83Var) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean y(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, d dVar, f83 f83Var, fi5 fi5Var) {
        while (!atomicReferenceFieldUpdater.compareAndSet(dVar, f83Var, fi5Var)) {
            if (atomicReferenceFieldUpdater.get(dVar) != f83Var) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean z(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, d dVar, yw4 yw4Var, mi5 mi5Var) {
        while (!atomicReferenceFieldUpdater.compareAndSet(dVar, yw4Var, mi5Var)) {
            if (atomicReferenceFieldUpdater.get(dVar) != yw4Var) {
                return false;
            }
        }
        return true;
    }
}
