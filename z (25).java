package com.google.common.collect;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class z extends w {
    public final /* synthetic */ int f;
    public final /* synthetic */ CompactHashMap g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z(CompactHashMap compactHashMap, int i2) {
        super(compactHashMap);
        this.f = i2;
        this.g = compactHashMap;
    }

    @Override // com.google.common.collect.w
    public final Object a(int i2) {
        int i3 = this.f;
        CompactHashMap compactHashMap = this.g;
        switch (i3) {
            case 0:
                return CompactHashMap.access$100(compactHashMap, i2);
            case 1:
                return new g0(compactHashMap, i2);
            default:
                return CompactHashMap.access$600(compactHashMap, i2);
        }
    }
}
