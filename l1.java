package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class l1 implements Iterator, bl5 {
    public final /* synthetic */ int a;
    public final Iterator b;

    public l1(fp7 fp7Var) {
        this.a = 3;
        qka[] qkaVarArr = new qka[8];
        for (int i2 = 0; i2 < 8; i2++) {
            qkaVarArr[i2] = new ska(this);
        }
        this.b = new gp7(fp7Var, qkaVarArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.a) {
            case 0:
                return this.b.hasNext();
            case 1:
                return this.b.hasNext();
            case 2:
                return this.b.hasNext();
            default:
                return ((gp7) this.b).c;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.a) {
            case 0:
                return ((Map.Entry) this.b.next()).getKey();
            case 1:
                return ((Map.Entry) this.b.next()).getValue();
            case 2:
                return (b1b) this.b.next();
            default:
                return (Map.Entry) ((gp7) this.b).next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                ((gp7) this.b).remove();
                return;
        }
    }

    public /* synthetic */ l1(Iterator it, int i2) {
        this.a = i2;
        this.b = it;
    }

    public l1(z0b z0bVar) {
        this.a = 2;
        this.b = z0bVar.j.iterator();
    }
}
