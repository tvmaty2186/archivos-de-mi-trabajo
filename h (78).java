package com.google.common.collect;

import defpackage.cp;
import defpackage.xz8;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class h implements Iterator {
    public final /* synthetic */ int a;
    public final Iterator b;
    public Object c;
    public Object d;

    public h(StandardTable standardTable) {
        this.a = 3;
        this.b = standardTable.backingMap.entrySet().iterator();
        this.d = Iterators$EmptyModifiableIterator.INSTANCE;
    }

    public void a() {
        p pVar = (p) this.d;
        pVar.c();
        if (pVar.b == ((Collection) this.c)) {
            return;
        }
        cp.m();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.a) {
            case 0:
                return this.b.hasNext();
            case 1:
                return this.b.hasNext();
            case 2:
                a();
                return this.b.hasNext();
            default:
                return this.b.hasNext() || ((Iterator) this.d).hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.a;
        Iterator it = this.b;
        switch (i2) {
            case 0:
                Map.Entry entry = (Map.Entry) it.next();
                this.c = (Collection) entry.getValue();
                return ((i) this.d).d(entry);
            case 1:
                Map.Entry entry2 = (Map.Entry) it.next();
                this.c = entry2;
                return entry2.getKey();
            case 2:
                a();
                return it.next();
            default:
                if (!((Iterator) this.d).hasNext()) {
                    Map.Entry entry3 = (Map.Entry) it.next();
                    this.c = entry3;
                    this.d = ((Map) entry3.getValue()).entrySet().iterator();
                }
                Objects.requireNonNull((Map.Entry) this.c);
                Map.Entry entry4 = (Map.Entry) ((Iterator) this.d).next();
                return new Tables$ImmutableCell(((Map.Entry) this.c).getKey(), entry4.getKey(), entry4.getValue());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i2 = this.a;
        Iterator it = this.b;
        switch (i2) {
            case 0:
                xz8.s("no calls to next() since the last call to remove()", ((Collection) this.c) != null);
                it.remove();
                AbstractMapBasedMultimap.access$220(((i) this.d).e, ((Collection) this.c).size());
                ((Collection) this.c).clear();
                this.c = null;
                break;
            case 1:
                xz8.s("no calls to next() since the last call to remove()", ((Map.Entry) this.c) != null);
                Collection collection = (Collection) ((Map.Entry) this.c).getValue();
                it.remove();
                AbstractMapBasedMultimap.access$220((AbstractMapBasedMultimap) ((k) this.d).e, collection.size());
                collection.clear();
                this.c = null;
                break;
            case 2:
                it.remove();
                p pVar = (p) this.d;
                AbstractMapBasedMultimap.access$210(pVar.e);
                pVar.e();
                break;
            default:
                ((Iterator) this.d).remove();
                Map.Entry entry = (Map.Entry) this.c;
                Objects.requireNonNull(entry);
                if (((Map) entry.getValue()).isEmpty()) {
                    it.remove();
                    this.c = null;
                }
                break;
        }
    }

    public h(p pVar) {
        this.a = 2;
        this.d = pVar;
        Collection collection = pVar.b;
        this.c = collection;
        this.b = AbstractMapBasedMultimap.access$100(collection);
    }

    public h(p pVar, Iterator it) {
        this.a = 2;
        this.d = pVar;
        this.c = pVar.b;
        this.b = it;
    }

    public h(k kVar, Iterator it) {
        this.a = 1;
        this.b = it;
        this.d = kVar;
    }

    public h(i iVar) {
        this.a = 0;
        this.d = iVar;
        this.b = iVar.d.entrySet().iterator();
    }
}
