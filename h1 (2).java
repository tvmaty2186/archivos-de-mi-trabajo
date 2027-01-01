package gatewayprotocol.v1;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class h1 implements Internal.EnumVerifier {
    public static final h1 a = new h1();

    @Override // com.google.protobuf.Internal.EnumVerifier
    public final boolean isInRange(int i2) {
        return RewardedOffersRequestOuterClass.RewardedOffersEntryPoint.forNumber(i2) != null;
    }
}
