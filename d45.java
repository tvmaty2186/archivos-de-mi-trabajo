package defpackage;

import java.util.AbstractList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class d45 extends AbstractList {
    public final List a;
    public final c45 b;

    public d45(List list, c45 c45Var) {
        this.a = list;
        this.b = c45Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        return this.b.convert(this.a.get(i2));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }
}
