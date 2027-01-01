package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class m1 extends z2 {
    public final /* synthetic */ o1 b;

    public m1(o1 o1Var) {
        this.b = o1Var;
    }

    @Override // defpackage.j0, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.b.containsKey(obj);
    }

    @Override // defpackage.j0
    public final int getSize() {
        return this.b.c();
    }

    @Override // defpackage.z2, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new l1(((kp7) this.b.a()).iterator(), 0);
    }
}
