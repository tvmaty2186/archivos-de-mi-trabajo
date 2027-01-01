package com.google.common.hash;

import defpackage.xz8;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class HashCode$BytesHashCode extends a implements Serializable {
    private static final long serialVersionUID = 0;
    final byte[] bytes;

    public HashCode$BytesHashCode(byte[] bArr) {
        bArr.getClass();
        this.bytes = bArr;
    }

    @Override // com.google.common.hash.a
    public byte[] asBytes() {
        return (byte[]) this.bytes.clone();
    }

    @Override // com.google.common.hash.a
    public int asInt() {
        byte[] bArr = this.bytes;
        xz8.r(bArr.length, "HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", bArr.length >= 4);
        byte[] bArr2 = this.bytes;
        return ((bArr2[3] & 255) << 24) | (bArr2[0] & 255) | ((bArr2[1] & 255) << 8) | ((bArr2[2] & 255) << 16);
    }

    @Override // com.google.common.hash.a
    public long asLong() {
        byte[] bArr = this.bytes;
        xz8.r(bArr.length, "HashCode#asLong() requires >= 8 bytes (it only has %s bytes).", bArr.length >= 8);
        return padToLong();
    }

    @Override // com.google.common.hash.a
    public int bits() {
        return this.bytes.length * 8;
    }

    @Override // com.google.common.hash.a
    public boolean equalsSameBits(a aVar) {
        if (this.bytes.length != aVar.getBytesInternal().length) {
            return false;
        }
        boolean z = true;
        int i2 = 0;
        while (true) {
            byte[] bArr = this.bytes;
            if (i2 >= bArr.length) {
                return z;
            }
            z &= bArr[i2] == aVar.getBytesInternal()[i2];
            i2++;
        }
    }

    @Override // com.google.common.hash.a
    public byte[] getBytesInternal() {
        return this.bytes;
    }

    public long padToLong() {
        long j = this.bytes[0] & 255;
        for (int i2 = 1; i2 < Math.min(this.bytes.length, 8); i2++) {
            j |= (((long) this.bytes[i2]) & 255) << (i2 * 8);
        }
        return j;
    }

    @Override // com.google.common.hash.a
    public void writeBytesToImpl(byte[] bArr, int i2, int i3) {
        System.arraycopy(this.bytes, 0, bArr, i2, i3);
    }
}
