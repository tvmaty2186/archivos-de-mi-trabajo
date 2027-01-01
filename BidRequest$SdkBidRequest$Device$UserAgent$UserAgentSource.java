package com.moloco.sdk;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum BidRequest$SdkBidRequest$Device$UserAgent$UserAgentSource implements Internal.EnumLite {
    UNKNOWN_SOURCE(0),
    CLIENT_HINTS_LOW_ENTROPY(1),
    CLIENT_HINTS_HIGH_ENTROPY(2),
    USER_AGENT_STRING(3);

    public static final int CLIENT_HINTS_HIGH_ENTROPY_VALUE = 2;
    public static final int CLIENT_HINTS_LOW_ENTROPY_VALUE = 1;
    public static final int UNKNOWN_SOURCE_VALUE = 0;
    public static final int USER_AGENT_STRING_VALUE = 3;
    private static final Internal.EnumLiteMap<BidRequest$SdkBidRequest$Device$UserAgent$UserAgentSource> internalValueMap = new i();
    private final int value;

    BidRequest$SdkBidRequest$Device$UserAgent$UserAgentSource(int i2) {
        this.value = i2;
    }

    public static BidRequest$SdkBidRequest$Device$UserAgent$UserAgentSource forNumber(int i2) {
        if (i2 == 0) {
            return UNKNOWN_SOURCE;
        }
        if (i2 == 1) {
            return CLIENT_HINTS_LOW_ENTROPY;
        }
        if (i2 == 2) {
            return CLIENT_HINTS_HIGH_ENTROPY;
        }
        if (i2 != 3) {
            return null;
        }
        return USER_AGENT_STRING;
    }

    public static Internal.EnumLiteMap<BidRequest$SdkBidRequest$Device$UserAgent$UserAgentSource> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return j.a;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Device$UserAgent$UserAgentSource valueOf(int i2) {
        return forNumber(i2);
    }
}
