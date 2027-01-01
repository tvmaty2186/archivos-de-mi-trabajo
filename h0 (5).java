package gatewayprotocol.v1;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class h0 implements Internal.ListAdapter.Converter {
    @Override // com.google.protobuf.Internal.ListAdapter.Converter
    public final Object convert(Object obj) {
        InitializationRequestOuterClass.QuickCapabilities.Android.Capability capabilityForNumber = InitializationRequestOuterClass.QuickCapabilities.Android.Capability.forNumber(((Integer) obj).intValue());
        return capabilityForNumber == null ? InitializationRequestOuterClass.QuickCapabilities.Android.Capability.UNRECOGNIZED : capabilityForNumber;
    }
}
