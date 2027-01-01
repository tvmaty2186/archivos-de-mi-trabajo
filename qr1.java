package defpackage;

import com.explorestack.protobuf.d4;
import com.google.common.collect.n2;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class qr1 implements Iterator {
    public final /* synthetic */ int a;
    public final Iterator b;
    public final Object c;

    public qr1(rr1 rr1Var) {
        this.a = 0;
        this.c = rr1Var;
        this.b = rr1Var.a.iterator();
    }

    public boolean equals(Object obj) {
        switch (this.a) {
            case 1:
                return this.b.equals(obj);
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.b.hasNext();
    }

    public int hashCode() {
        switch (this.a) {
            case 1:
                return this.b.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.a;
        Iterator it = this.b;
        switch (i2) {
            case 0:
                return ((rr1) this.c).b.convert(it.next());
            case 1:
                return it.next();
            default:
                return new br6((Map.Entry) it.next(), 1);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i2 = this.a;
        Object obj = this.c;
        Iterator it = this.b;
        switch (i2) {
            case 0:
                it.remove();
                break;
            case 1:
                ((d4) obj).f();
                it.remove();
                break;
            default:
                it.remove();
                ((n2) obj).c();
                break;
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return this.b.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ qr1(Object obj, Iterator it, int i2) {
        this.a = i2;
        this.c = obj;
        this.b = it;
    }
}
