package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class wn9 extends oy {
    public final /* synthetic */ tn9 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wn9(tn9 tn9Var) {
        super(tn9Var, 4);
        this.c = tn9Var;
    }

    @Override // defpackage.oy, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new vn9(this.c);
    }
}
