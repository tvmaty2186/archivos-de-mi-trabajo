package com.google.common.hash;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class HashCode$IntHashCode extends a implements Serializable {
    private static final long serialVersionUID = 0;
    final int hash;

    public HashCode$IntHashCode(int i2) {
        this.hash = i2;
    }

    @Override // com.google.common.hash.a
    public byte[] asBytes() {
        int i2 = this.hash;
        return new byte[]{(byte) i2, (byte) (i2 >> 8), (byte) (i2 >> 16), (byte) (i2 >> 24)};
    }

    @Override // com.google.common.hash.a
    public int asInt() {
        return this.hash;
    }

    @Override // com.google.common.hash.a
    public long asLong() {
        throw new IllegalStateException("this HashCode only has 32 bits; cannot create a long");
    }

    @Override // com.google.common.hash.a
    public int bits() {
        return 32;
    }

    @Override // com.google.common.hash.a
    public boolean equalsSameBits(a aVar) {
        return this.hash == aVar.asInt();
    }

    public long padToLong() {
        return ((long) this.hash) & 4294967295L;
    }

    @Override // com.google.common.hash.a
    public void writeBytesToImpl(byte[] bArr, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            bArr[i2 + i4] = (byte) (this.hash >> (i4 * 8));
        }
    }
}
