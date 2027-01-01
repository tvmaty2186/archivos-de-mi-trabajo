package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class jp7 extends a2 {
    public final fp7 a;

    public jp7(fp7 fp7Var) {
        this.a = fp7Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.a2
    public final int b() {
        return this.a.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.a.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        qka[] qkaVarArr = new qka[8];
        for (int i2 = 0; i2 < 8; i2++) {
            qkaVarArr[i2] = new rka(2);
        }
        return new ip7(this.a, qkaVarArr);
    }
}
