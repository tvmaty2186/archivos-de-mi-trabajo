package defpackage;

import java.lang.reflect.Array;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class hna implements Iterator {
    public final int a;
    public int b = 0;
    public final /* synthetic */ l93 c;

    public hna(l93 l93Var) {
        this.c = l93Var;
        this.a = Array.getLength(l93Var.b);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b < this.a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            gha.e();
            return null;
        }
        Object obj = this.c.b;
        int i2 = this.b;
        this.b = i2 + 1;
        return Array.get(obj, i2);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
