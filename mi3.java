package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract /* synthetic */ class mi3 {
    public static /* synthetic */ boolean a(Unsafe unsafe, Object obj, long j, Object obj2) {
        while (true) {
            Unsafe unsafe2 = unsafe;
            Object obj3 = obj;
            long j2 = j;
            Object obj4 = obj2;
            if (unsafe2.compareAndSwapObject(obj3, j2, obj4, (Object) null)) {
                return true;
            }
            if (unsafe2.getObject(obj3, j2) != obj4) {
                return false;
            }
            unsafe = unsafe2;
            obj = obj3;
            j = j2;
            obj2 = obj4;
        }
    }
}
