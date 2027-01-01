package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class qz1 extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        rv.k(3, "initialArraySize");
        return new ArrayList(3);
    }
}
