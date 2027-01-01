package com.google.common.primitives;

import defpackage.k5c;
import defpackage.xz8;
import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class UnsignedInteger extends Number implements Comparable<UnsignedInteger> {
    private final int value;
    public static final UnsignedInteger ZERO = fromIntBits(0);
    public static final UnsignedInteger ONE = fromIntBits(1);
    public static final UnsignedInteger MAX_VALUE = fromIntBits(-1);

    private UnsignedInteger(int i2) {
        this.value = i2;
    }

    public static UnsignedInteger fromIntBits(int i2) {
        return new UnsignedInteger(i2);
    }

    public static UnsignedInteger valueOf(String str, int i2) {
        str.getClass();
        long j = Long.parseLong(str, i2);
        if ((4294967295L & j) == j) {
            return fromIntBits((int) j);
        }
        throw new NumberFormatException(k5c.h(i2, "Input ", str, " in base ", " is not in the range of an unsigned integer"));
    }

    public BigInteger bigIntegerValue() {
        return BigInteger.valueOf(longValue());
    }

    @Override // java.lang.Comparable
    public int compareTo(UnsignedInteger unsignedInteger) {
        unsignedInteger.getClass();
        return Integer.compare(this.value ^ Integer.MIN_VALUE, unsignedInteger.value ^ Integer.MIN_VALUE);
    }

    public UnsignedInteger dividedBy(UnsignedInteger unsignedInteger) {
        int i2 = this.value;
        unsignedInteger.getClass();
        return fromIntBits((int) ((((long) i2) & 4294967295L) / (((long) unsignedInteger.value) & 4294967295L)));
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return longValue();
    }

    public boolean equals(Object obj) {
        return (obj instanceof UnsignedInteger) && this.value == ((UnsignedInteger) obj).value;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return longValue();
    }

    public int hashCode() {
        return this.value;
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.value;
    }

    @Override // java.lang.Number
    public long longValue() {
        return ((long) this.value) & 4294967295L;
    }

    public UnsignedInteger minus(UnsignedInteger unsignedInteger) {
        int i2 = this.value;
        unsignedInteger.getClass();
        return fromIntBits(i2 - unsignedInteger.value);
    }

    public UnsignedInteger mod(UnsignedInteger unsignedInteger) {
        int i2 = this.value;
        unsignedInteger.getClass();
        return fromIntBits((int) ((((long) i2) & 4294967295L) % (((long) unsignedInteger.value) & 4294967295L)));
    }

    public UnsignedInteger plus(UnsignedInteger unsignedInteger) {
        int i2 = this.value;
        unsignedInteger.getClass();
        return fromIntBits(i2 + unsignedInteger.value);
    }

    public UnsignedInteger times(UnsignedInteger unsignedInteger) {
        int i2 = this.value;
        unsignedInteger.getClass();
        return fromIntBits(i2 * unsignedInteger.value);
    }

    public String toString(int i2) {
        return Long.toString(((long) this.value) & 4294967295L, i2);
    }

    public String toString() {
        return toString(10);
    }

    public static UnsignedInteger valueOf(String str) {
        return valueOf(str, 10);
    }

    public static UnsignedInteger valueOf(long j) {
        xz8.h(j, "value (%s) is outside the range for an unsigned integer value", (4294967295L & j) == j);
        return fromIntBits((int) j);
    }

    public static UnsignedInteger valueOf(BigInteger bigInteger) {
        bigInteger.getClass();
        xz8.k(bigInteger.signum() >= 0 && bigInteger.bitLength() <= 32, "value (%s) is outside the range for an unsigned integer value", bigInteger);
        return fromIntBits(bigInteger.intValue());
    }
}
