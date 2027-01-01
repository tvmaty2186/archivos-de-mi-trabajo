package defpackage;

import androidx.compose.runtime.d;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class js1 implements py0 {
    public static /* synthetic */ boolean A(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, w2 w2Var, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(w2Var, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(w2Var) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ void B(AtomicReference atomicReference, yo yoVar) {
        while (!atomicReference.compareAndSet(yoVar, null) && atomicReference.get() == yoVar) {
        }
    }

    public static int a(float f, int i2, int i3) {
        return (Float.hashCode(f) + i2) * i3;
    }

    public static int b(int i2, int i3, int i4, int i5) {
        return i2 + i3 + i4 + i5;
    }

    public static int c(int i2, int i3, int i4, int i5, int i6) {
        return i2 + i3 + i4 + i5 + i6;
    }

    public static int d(int i2, int i3, String str) {
        return str.length() + i2 + i3;
    }

    public static sm9 e(d dVar, j7b j7bVar, Function2 function2, d dVar2) {
        d94.O(dVar, j7bVar, function2);
        dVar.o();
        return new sm9(dVar2);
    }

    public static Integer f(pd8 pd8Var, int i2, int i3) {
        pd8Var.getClass();
        return Integer.valueOf(i2 + i3);
    }

    public static Object g(int i2, HashMap map) {
        Object obj = map.get(Integer.valueOf(i2));
        obj.getClass();
        return obj;
    }

    public static String h(int i2, int i3, String str, String str2, StringBuilder sb) {
        sb.append(i2);
        sb.append(str);
        sb.append(i3);
        sb.append(str2);
        return sb.toString();
    }

    public static String i(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String j(StringBuilder sb, long j, char c) {
        sb.append(j);
        sb.append(c);
        return sb.toString();
    }

    public static String k(StringBuilder sb, String str, int i2) {
        sb.append(i2);
        sb.append(str);
        return sb.toString();
    }

    public static String l(StringBuilder sb, boolean z, String str) {
        sb.append(z);
        sb.append(str);
        return sb.toString();
    }

    public static StringBuilder m(int i2, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i2);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder n(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return sb;
    }

    public static StringBuilder o(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static void p(int i2, int i3, int i4, int i5, int i6) {
        jya.J(i2);
        jya.J(i3);
        jya.J(i4);
        jya.J(i5);
        jya.J(i6);
    }

    public static void q(int i2, String str, String str2) {
        rv.S(str2, str + i2);
    }

    public static /* synthetic */ void r(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        j2b.c();
    }

    public static void s(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static void t(StringBuilder sb, String str, String str2, List list, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(list);
        sb.append(str3);
    }

    public static void u(Throwable th) {
        Result.m806constructorimpl(new Result.Failure(th));
    }

    public static /* synthetic */ void v(AtomicReference atomicReference, yo yoVar) {
        while (!atomicReference.compareAndSet(yoVar, null) && atomicReference.get() == yoVar) {
        }
    }

    public static boolean w(File file, String str, boolean z) {
        String name = file.getName();
        name.getClass();
        return kotlin.text.d.o(name, str, z);
    }

    public static /* synthetic */ boolean x(AtomicReference atomicReference, yo yoVar) {
        while (!atomicReference.compareAndSet(yoVar, null)) {
            if (atomicReference.get() != yoVar) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean y(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, w2 w2Var, r2 r2Var, r2 r2Var2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(w2Var, r2Var, r2Var2)) {
            if (atomicReferenceFieldUpdater.get(w2Var) != r2Var) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean z(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, w2 w2Var, v2 v2Var, v2 v2Var2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(w2Var, v2Var, v2Var2)) {
            if (atomicReferenceFieldUpdater.get(w2Var) != v2Var) {
                return false;
            }
        }
        return true;
    }
}
