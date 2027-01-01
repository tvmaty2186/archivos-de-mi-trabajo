package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class gka implements Iterator, bl5 {
    public final Function1 a;
    public final ArrayList b = new ArrayList();
    public Iterator c;

    public gka(h9b h9bVar, Function1 function1) {
        this.a = function1;
        this.c = h9bVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object next = this.c.next();
        Iterator it = (Iterator) this.a.invoke(next);
        ArrayList arrayList = this.b;
        if (it != null && it.hasNext()) {
            arrayList.add(this.c);
            this.c = it;
            return next;
        }
        while (!this.c.hasNext() && !arrayList.isEmpty()) {
            this.c = (Iterator) CollectionsKt.V(arrayList);
            hd1.x(arrayList);
        }
        return next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
