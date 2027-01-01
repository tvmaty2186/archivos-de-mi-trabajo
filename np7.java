package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class np7 implements Iterator, bl5 {
    public final /* synthetic */ int a = 0;
    public int b;
    public Object c;
    public final Object d;

    public np7(l0a l0aVar) {
        this.d = l0aVar;
        this.c = l0aVar.a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.a;
        Object obj = this.d;
        switch (i2) {
            case 0:
                return this.b < ((Map) obj).size();
            default:
                l0a l0aVar = (l0a) obj;
                Iterator it = (Iterator) this.c;
                while (this.b < l0aVar.b && it.hasNext()) {
                    it.next();
                    this.b++;
                }
                return this.b < l0aVar.c && it.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.a;
        Object obj = null;
        Object obj2 = this.d;
        switch (i2) {
            case 0:
                if (hasNext()) {
                    obj = this.c;
                    this.b++;
                    Object obj3 = ((Map) obj2).get(obj);
                    if (obj3 == null) {
                        throw new ConcurrentModificationException("Hash code of an element (" + obj + ") has changed after it was added to the persistent set.");
                    }
                    this.c = ((wt5) obj3).b;
                } else {
                    gha.e();
                }
                return obj;
            default:
                l0a l0aVar = (l0a) obj2;
                Iterator it = (Iterator) this.c;
                while (this.b < l0aVar.b && it.hasNext()) {
                    it.next();
                    this.b++;
                }
                int i3 = this.b;
                if (i3 < l0aVar.c) {
                    this.b = i3 + 1;
                    return it.next();
                }
                gha.e();
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public np7(Object obj, Map map) {
        this.c = obj;
        this.d = map;
    }
}
