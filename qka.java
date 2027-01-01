package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class qka implements Iterator, bl5 {
    public Object[] a = pka.e.d;
    public int b;
    public int c;

    public final void a(Object[] objArr, int i2, int i3) {
        this.a = objArr;
        this.b = i2;
        this.c = i3;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c < this.b;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
