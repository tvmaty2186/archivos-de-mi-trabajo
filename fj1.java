package defpackage;

import java8.util.concurrent.a;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract /* synthetic */ class fj1 {
    public static /* synthetic */ boolean a(Unsafe unsafe, a aVar, long j, ij1 ij1Var) {
        while (true) {
            Unsafe unsafe2 = unsafe;
            a aVar2 = aVar;
            long j2 = j;
            ij1 ij1Var2 = ij1Var;
            if (unsafe2.compareAndSwapObject(aVar2, j2, (Object) null, ij1Var2)) {
                return true;
            }
            if (unsafe2.getObject(aVar2, j2) != null) {
                return false;
            }
            unsafe = unsafe2;
            aVar = aVar2;
            j = j2;
            ij1Var = ij1Var2;
        }
    }
}
