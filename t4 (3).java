package com.moloco.sdk;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class t4 implements Internal.ListAdapter.Converter {
    @Override // com.google.protobuf.Internal.ListAdapter.Converter
    public final Object convert(Object obj) {
        Init$SDKInitResponse$SupportedNetworks init$SDKInitResponse$SupportedNetworksForNumber = Init$SDKInitResponse$SupportedNetworks.forNumber(((Integer) obj).intValue());
        return init$SDKInitResponse$SupportedNetworksForNumber == null ? Init$SDKInitResponse$SupportedNetworks.UNRECOGNIZED : init$SDKInitResponse$SupportedNetworksForNumber;
    }
}
