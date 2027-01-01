package androidx.collection;

import defpackage.bl5;
import defpackage.mb9;
import defpackage.rb9;
import defpackage.vr6;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements Iterator, bl5 {
    public int a = -1;
    public final mb9 b;
    public final /* synthetic */ vr6 c;

    public a(vr6 vr6Var) {
        this.c = vr6Var;
        this.b = rb9.a(new MutableSetWrapper$iterator$1$iterator$1(vr6Var, this, null));
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.b.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i2 = this.a;
        if (i2 != -1) {
            this.c.b.k(i2);
            this.a = -1;
        }
    }
}
