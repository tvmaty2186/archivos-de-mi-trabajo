package defpackage;

import java8.util.concurrent.a;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract /* synthetic */ class hj1 {
    public static /* synthetic */ boolean a(Unsafe unsafe, Object obj, long j) {
        ij1 ij1Var = a.c;
        while (true) {
            Unsafe unsafe2 = unsafe;
            Object obj2 = obj;
            long j2 = j;
            if (unsafe2.compareAndSwapObject(obj2, j2, (Object) null, ij1Var)) {
                return true;
            }
            if (unsafe2.getObject(obj2, j2) != null) {
                return false;
            }
            unsafe = unsafe2;
            obj = obj2;
            j = j2;
        }
    }
}
