package com.google.common.hash;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class HashCode$LongHashCode extends a implements Serializable {
    private static final long serialVersionUID = 0;
    final long hash;

    public HashCode$LongHashCode(long j) {
        this.hash = j;
    }

    @Override // com.google.common.hash.a
    public byte[] asBytes() {
        long j = this.hash;
        return new byte[]{(byte) j, (byte) (j >> 8), (byte) (j >> 16), (byte) (j >> 24), (byte) (j >> 32), (byte) (j >> 40), (byte) (j >> 48), (byte) (j >> 56)};
    }

    @Override // com.google.common.hash.a
    public int asInt() {
        return (int) this.hash;
    }

    @Override // com.google.common.hash.a
    public long asLong() {
        return this.hash;
    }

    @Override // com.google.common.hash.a
    public int bits() {
        return 64;
    }

    @Override // com.google.common.hash.a
    public boolean equalsSameBits(a aVar) {
        return this.hash == aVar.asLong();
    }

    public long padToLong() {
        return this.hash;
    }

    @Override // com.google.common.hash.a
    public void writeBytesToImpl(byte[] bArr, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            bArr[i2 + i4] = (byte) (this.hash >> (i4 * 8));
        }
    }
}
