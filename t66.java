package defpackage;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class t66 extends m66 {
    public volatile Object b;

    public t66(ReferenceQueue referenceQueue, Object obj, int i2) {
        super(referenceQueue, obj, i2);
        this.b = null;
    }

    @Override // defpackage.o66
    public final Object getValue() {
        return this.b;
    }
}
