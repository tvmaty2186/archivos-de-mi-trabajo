package defpackage;

import com.google.common.collect.LinkedListMultimap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class pt5 extends ag9 {
    public final /* synthetic */ int b = 0;
    public final Object c;

    public pt5(Map map) {
        super(0);
        map.getClass();
        this.c = map;
    }

    public Map b() {
        return (Map) this.c;
    }

    @Override // defpackage.ag9, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        switch (this.b) {
            case 1:
                b().clear();
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.b) {
            case 0:
                return ((LinkedListMultimap) this.c).containsKey(obj);
            default:
                return b().containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        switch (this.b) {
            case 1:
                return b().isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        switch (this.b) {
            case 0:
                return new rt5((LinkedListMultimap) this.c);
            default:
                return new j76(b().entrySet().iterator());
        }
    }

    @Override // defpackage.ag9, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        switch (this.b) {
            case 0:
                return !((LinkedListMultimap) this.c).removeAll(obj).isEmpty();
            default:
                if (!contains(obj)) {
                    return false;
                }
                b().remove(obj);
                return true;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.b) {
            case 0:
                return ((LinkedListMultimap) this.c).keyToKeyList.size();
            default:
                return b().size();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pt5(LinkedListMultimap linkedListMultimap) {
        super(0);
        this.c = linkedListMultimap;
    }
}
