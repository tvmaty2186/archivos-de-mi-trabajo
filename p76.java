package defpackage;

import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class p76 extends pt5 implements SortedSet {
    @Override // defpackage.pt5
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SortedMap b() {
        return (SortedMap) ((Map) this.c);
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return b().comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return b().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new p76(b().headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return b().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new p76(b().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new p76(b().tailMap(obj));
    }
}
