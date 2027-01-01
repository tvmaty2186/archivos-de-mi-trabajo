package defpackage;

import java.util.Iterator;
import kotlin.collections.IndexedValue;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class k23 implements Iterator, bl5 {
    public final /* synthetic */ int a = 1;
    public final Iterator b;
    public int c;

    public k23(l23 l23Var, byte b) {
        this.c = l23Var.c;
        this.b = l23Var.b.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.a;
        Iterator it = this.b;
        switch (i2) {
            case 0:
                break;
            case 1:
                return it.hasNext();
            default:
                return this.c > 0 && it.hasNext();
        }
        while (this.c > 0 && it.hasNext()) {
            it.next();
            this.c--;
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.a;
        Iterator it = this.b;
        switch (i2) {
            case 0:
                break;
            case 1:
                int i3 = this.c;
                this.c = i3 + 1;
                if (i3 >= 0) {
                    return new IndexedValue(i3, it.next());
                }
                cd1.n();
                throw null;
            default:
                int i4 = this.c;
                if (i4 != 0) {
                    this.c = i4 - 1;
                    return it.next();
                }
                gha.e();
                return null;
        }
        while (this.c > 0 && it.hasNext()) {
            it.next();
            this.c--;
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public k23(Iterator it) {
        it.getClass();
        this.b = it;
    }

    public k23(l23 l23Var) {
        this.b = l23Var.b.iterator();
        this.c = l23Var.c;
    }
}
