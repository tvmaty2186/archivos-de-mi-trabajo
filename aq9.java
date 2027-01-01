package defpackage;

import com.google.common.collect.BoundType;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public interface aq9 extends xq6, yp9 {
    @Override // defpackage.yp9
    Comparator comparator();

    aq9 descendingMultiset();

    @Override // defpackage.xq6
    NavigableSet elementSet();

    @Override // defpackage.xq6
    Set entrySet();

    wq6 firstEntry();

    aq9 headMultiset(Object obj, BoundType boundType);

    wq6 lastEntry();

    wq6 pollFirstEntry();

    wq6 pollLastEntry();

    aq9 subMultiset(Object obj, BoundType boundType, Object obj2, BoundType boundType2);

    aq9 tailMultiset(Object obj, BoundType boundType);
}
