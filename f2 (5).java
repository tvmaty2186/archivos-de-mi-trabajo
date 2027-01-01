package com.google.common.collect;

import defpackage.bh5;
import defpackage.xf9;
import defpackage.zg5;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class f2 extends e {
    public final /* synthetic */ int c;
    public Object d;
    public Object e;
    public final Object f;

    public f2(StandardTable standardTable) {
        this.c = 1;
        this.f = (Map) standardTable.factory.get();
        this.d = standardTable.backingMap.values().iterator();
        this.e = bh5.d;
    }

    @Override // com.google.common.collect.e
    public final Object a() {
        Object next;
        int i2 = this.c;
        Object obj = this.f;
        switch (i2) {
            case 0:
                Iterator it = (Iterator) this.e;
                Iterator it2 = (Iterator) this.d;
                if (it2.hasNext()) {
                    return it2.next();
                }
                while (true) {
                    if (!it.hasNext()) {
                        this.a = AbstractIterator$State.DONE;
                        return null;
                    }
                    Object next2 = it.next();
                    if (!((xf9) obj).c.contains(next2)) {
                        return next2;
                    }
                }
                break;
            case 1:
                Iterator it3 = (Iterator) this.d;
                Map map = (Map) obj;
                while (true) {
                    if (((Iterator) this.e).hasNext()) {
                        Map.Entry entry = (Map.Entry) ((Iterator) this.e).next();
                        if (!map.containsKey(entry.getKey())) {
                            map.put(entry.getKey(), entry.getValue());
                            return entry.getKey();
                        }
                    } else {
                        if (!it3.hasNext()) {
                            this.a = AbstractIterator$State.DONE;
                            return null;
                        }
                        this.e = ((Map) it3.next()).entrySet().iterator();
                    }
                }
                break;
            case 2:
                zg5 zg5Var = (zg5) this.e;
                while (true) {
                    if (!zg5Var.hasNext()) {
                        this.d = null;
                        this.a = AbstractIterator$State.DONE;
                        return null;
                    }
                    next = zg5Var.next();
                    Object obj2 = this.d;
                    if (obj2 == null || ((Comparator) obj).compare(next, obj2) != 0) {
                        break;
                    }
                }
                this.d = next;
                return next;
            default:
                Iterator it4 = (Iterator) this.d;
                if (!it4.hasNext()) {
                    this.a = AbstractIterator$State.DONE;
                    return null;
                }
                Range range = (Range) it4.next();
                if (((Cut) this.e).isLessThan(range.lowerBound)) {
                    this.a = AbstractIterator$State.DONE;
                    return null;
                }
                Range rangeIntersection = range.intersection(((v2) obj).b);
                return new ImmutableEntry(rangeIntersection.lowerBound, rangeIntersection);
        }
    }

    public f2(zg5 zg5Var, Comparator comparator) {
        this.c = 2;
        this.e = zg5Var;
        this.f = comparator;
    }

    public f2(xf9 xf9Var) {
        this.c = 0;
        this.f = xf9Var;
        this.d = xf9Var.c.iterator();
        this.e = xf9Var.d.iterator();
    }

    public f2(v2 v2Var, Iterator it, Cut cut) {
        this.c = 3;
        this.d = it;
        this.e = cut;
        this.f = v2Var;
    }
}
