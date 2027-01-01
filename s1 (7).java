package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class s1 implements Internal.EnumVerifier {
    public static final s1 a = new s1();

    @Override // com.google.protobuf.Internal.EnumVerifier
    public final boolean isInRange(int i2) {
        return NullValue.forNumber(i2) != null;
    }
}
