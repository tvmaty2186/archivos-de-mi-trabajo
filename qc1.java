package defpackage;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableRangeMap;
import com.google.common.collect.ImmutableRangeSet;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.ImmutableSetMultimap;
import com.google.common.collect.LinkedHashMultiset;
import com.google.common.collect.l0;
import com.google.common.collect.m0;
import com.google.common.collect.z0;
import java.util.LinkedHashMap;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class qc1 implements Supplier {
    public final /* synthetic */ int a;

    public /* synthetic */ qc1(int i2) {
        this.a = i2;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.a) {
            case 0:
                return ImmutableRangeMap.builder();
            case 1:
                return ImmutableList.builder();
            case 2:
                return ImmutableSet.builder();
            case 3:
                return ImmutableRangeSet.builder();
            case 4:
                return LinkedHashMultiset.create();
            case 5:
                return new m0(4);
            case 6:
                return ImmutableListMultimap.builder();
            case 7:
                return ImmutableSetMultimap.builder();
            case 8:
                return new LinkedHashMap();
            case 9:
                return new l0(4);
            case 10:
                return new u6a();
            default:
                return new z0();
        }
    }
}
