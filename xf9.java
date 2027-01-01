package defpackage;

import com.google.common.collect.a1;
import com.google.common.collect.f2;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class xf9 extends ag9 {
    public final /* synthetic */ int b;
    public final /* synthetic */ Set c;
    public final /* synthetic */ Set d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xf9(Set set, Set set2, int i2) {
        super(1);
        this.b = i2;
        this.c = set;
        this.d = set2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int i2 = this.b;
        Set set = this.d;
        Set set2 = this.c;
        switch (i2) {
            case 0:
                return set2.contains(obj) || set.contains(obj);
            default:
                return set2.contains(obj) && set.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.b) {
            case 1:
                return this.c.containsAll(collection) && this.d.containsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        int i2 = this.b;
        Set set = this.c;
        Set set2 = this.d;
        switch (i2) {
            case 0:
                return set.isEmpty() && set2.isEmpty();
            default:
                return Collections.disjoint(set2, set);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.b) {
            case 0:
                return new f2(this);
            default:
                return new a1(this);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int i2 = this.b;
        Set set = this.d;
        Set set2 = this.c;
        switch (i2) {
            case 0:
                int size = set2.size();
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (!set2.contains(it.next())) {
                        size++;
                    }
                }
                return size;
            default:
                Iterator it2 = set2.iterator();
                int i3 = 0;
                while (it2.hasNext()) {
                    if (set.contains(it2.next())) {
                        i3++;
                    }
                }
                return i3;
        }
    }
}
