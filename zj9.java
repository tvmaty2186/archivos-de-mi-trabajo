package defpackage;

import java.util.IdentityHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class zj9 {
    public static final IdentityHashMap d = new IdentityHashMap();
    public Object a;
    public int b;
    public final tw8 c;

    public zj9(Object obj, tw8 tw8Var, boolean z) {
        obj.getClass();
        this.a = obj;
        this.c = tw8Var;
        this.b = 1;
        if (z) {
            IdentityHashMap identityHashMap = d;
            synchronized (identityHashMap) {
                try {
                    Integer num = (Integer) identityHashMap.get(obj);
                    if (num == null) {
                        identityHashMap.put(obj, 1);
                    } else {
                        identityHashMap.put(obj, Integer.valueOf(num.intValue() + 1));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final synchronized Object a() {
        return this.a;
    }
}
