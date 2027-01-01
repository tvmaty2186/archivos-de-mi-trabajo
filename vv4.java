package defpackage;

import com.google.common.collect.ImmutableSortedMap;
import java.util.Comparator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class vv4 implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ Comparator b;

    public /* synthetic */ vv4(Comparator comparator, int i2) {
        this.a = i2;
        this.b = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i2 = this.a;
        Comparator comparator = this.b;
        switch (i2) {
            case 0:
                return ImmutableSortedMap.lambda$fromEntries$0(comparator, (Map.Entry) obj, (Map.Entry) obj2);
            default:
                return comparator.compare(((dh5) obj).a(), ((dh5) obj2).a());
        }
    }
}
