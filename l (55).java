package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class l {
    public final CodedOutputStream a;
    public final byte[] b;

    public l(int i2) {
        byte[] bArr = new byte[i2];
        this.b = bArr;
        this.a = CodedOutputStream.newInstance(bArr);
    }

    public final ByteString a() {
        this.a.checkNoSpaceLeft();
        return new ByteString.LiteralByteString(this.b);
    }

    public final CodedOutputStream b() {
        return this.a;
    }
}
