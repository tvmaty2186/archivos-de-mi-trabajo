package com.google.common.hash;

import defpackage.ij6;
import defpackage.xz8;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static int a(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return c - 'W';
        }
        zg0.p(ij6.n("Illegal hexadecimal character: ", c));
        return 0;
    }

    public static a fromBytes(byte[] bArr) {
        xz8.j(bArr.length >= 1, "A HashCode must contain at least 1 byte.");
        return fromBytesNoCopy((byte[]) bArr.clone());
    }

    public static a fromBytesNoCopy(byte[] bArr) {
        return new HashCode$BytesHashCode(bArr);
    }

    public static a fromInt(int i2) {
        return new HashCode$IntHashCode(i2);
    }

    public static a fromLong(long j) {
        return new HashCode$LongHashCode(j);
    }

    public static a fromString(String str) {
        xz8.k(str.length() >= 2, "input string (%s) must have at least 2 characters", str);
        xz8.k(str.length() % 2 == 0, "input string (%s) must have an even number of characters", str);
        byte[] bArr = new byte[str.length() / 2];
        for (int i2 = 0; i2 < str.length(); i2 += 2) {
            bArr[i2 / 2] = (byte) ((a(str.charAt(i2)) << 4) + a(str.charAt(i2 + 1)));
        }
        return fromBytesNoCopy(bArr);
    }

    public abstract byte[] asBytes();

    public abstract int asInt();

    public abstract long asLong();

    public abstract int bits();

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (bits() == aVar.bits() && equalsSameBits(aVar)) {
                return true;
            }
        }
        return false;
    }

    public abstract boolean equalsSameBits(a aVar);

    public byte[] getBytesInternal() {
        return asBytes();
    }

    public final int hashCode() {
        if (bits() >= 32) {
            return asInt();
        }
        byte[] bytesInternal = getBytesInternal();
        int i2 = bytesInternal[0] & 255;
        for (int i3 = 1; i3 < bytesInternal.length; i3++) {
            i2 |= (bytesInternal[i3] & 255) << (i3 * 8);
        }
        return i2;
    }

    public final String toString() {
        byte[] bytesInternal = getBytesInternal();
        StringBuilder sb = new StringBuilder(bytesInternal.length * 2);
        for (byte b : bytesInternal) {
            char[] cArr = a;
            sb.append(cArr[(b >> 4) & 15]);
            sb.append(cArr[b & 15]);
        }
        return sb.toString();
    }

    public int writeBytesTo(byte[] bArr, int i2, int i3) {
        int[] iArr = {i3, bits() / 8};
        int i4 = iArr[0];
        int i5 = iArr[1];
        if (i5 < i4) {
            i4 = i5;
        }
        xz8.q(i2, i2 + i4, bArr.length);
        writeBytesToImpl(bArr, i2, i4);
        return i4;
    }

    public abstract void writeBytesToImpl(byte[] bArr, int i2, int i3);
}
