package com.google.common.collect;

import defpackage.d12;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class y1 extends d12 {
    public final /* synthetic */ int q;

    public /* synthetic */ y1(int i2) {
        this.q = i2;
    }

    @Override // defpackage.d12
    public final Map p() {
        switch (this.q) {
            case 0:
                return CompactHashMap.createWithExpectedSize(8);
            default:
                return CompactLinkedHashMap.createWithExpectedSize(8);
        }
    }
}
