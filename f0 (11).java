package com.moloco.sdk;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f0 implements Internal.EnumVerifier {
    public static final f0 a = new f0();

    @Override // com.google.protobuf.Internal.EnumVerifier
    public final boolean isInRange(int i2) {
        return BidRequest$SdkBidRequest$Imp$Native$NativeRequest$Asset$Image$ImageAssetType.forNumber(i2) != null;
    }
}
