package defpackage;

import java8.util.concurrent.a;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract /* synthetic */ class gj1 {
    public static /* synthetic */ boolean a(Unsafe unsafe, a aVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(aVar, j, obj, obj2)) {
            if (unsafe.getObject(aVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
