package com.google.common.hash;

import defpackage.cy2;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.jo0;
import defpackage.k48;
import defpackage.l2c;
import defpackage.mq5;
import defpackage.r34;
import defpackage.xz8;
import defpackage.yk7;
import defpackage.zg0;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class BloomFilter<T> implements k48, Serializable {
    private static final long serialVersionUID = 912559;
    private final jo0 bits;
    private final Funnel<? super T> funnel;
    private final int numHashFunctions;
    private final Strategy strategy;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class SerialForm<T> implements Serializable {
        private static final long serialVersionUID = 1;
        final long[] data;
        final Funnel<? super T> funnel;
        final int numHashFunctions;
        final Strategy strategy;

        public SerialForm(BloomFilter<T> bloomFilter) {
            this.data = jo0.e(((BloomFilter) bloomFilter).bits.a);
            this.numHashFunctions = ((BloomFilter) bloomFilter).numHashFunctions;
            this.funnel = ((BloomFilter) bloomFilter).funnel;
            this.strategy = ((BloomFilter) bloomFilter).strategy;
        }

        public Object readResolve() {
            return new BloomFilter(new jo0(this.data), this.numHashFunctions, this.funnel, this.strategy);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface Strategy extends Serializable {
        <T> boolean mightContain(T t, Funnel<? super T> funnel, int i2, jo0 jo0Var);

        int ordinal();

        <T> boolean put(T t, Funnel<? super T> funnel, int i2, jo0 jo0Var);
    }

    private BloomFilter(jo0 jo0Var, int i2, Funnel<? super T> funnel, Strategy strategy) {
        xz8.g(i2, "numHashFunctions (%s) must be > 0", i2 > 0);
        xz8.g(i2, "numHashFunctions (%s) must be <= 255", i2 <= 255);
        jo0Var.getClass();
        this.bits = jo0Var;
        this.numHashFunctions = i2;
        funnel.getClass();
        this.funnel = funnel;
        strategy.getClass();
        this.strategy = strategy;
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel, long j, double d, Strategy strategy) {
        funnel.getClass();
        xz8.h(j, "Expected insertions (%s) must be >= 0", j >= 0);
        xz8.k(d > 0.0d, "False positive probability (%s) must be > 0.0", Double.valueOf(d));
        xz8.k(d < 1.0d, "False positive probability (%s) must be < 1.0", Double.valueOf(d));
        strategy.getClass();
        if (j == 0) {
            j = 1;
        }
        long jOptimalNumOfBits = optimalNumOfBits(j, d);
        try {
            return new BloomFilter<>(new jo0(jOptimalNumOfBits), optimalNumOfHashFunctions(j, jOptimalNumOfBits), funnel, strategy);
        } catch (IllegalArgumentException e) {
            l2c.l(ij6.l(jOptimalNumOfBits, "Could not create BloomFilter of ", " bits"), e);
            return null;
        }
    }

    public static long optimalNumOfBits(long j, double d) {
        if (d == 0.0d) {
            d = Double.MIN_VALUE;
        }
        return (long) ((Math.log(d) * (-j)) / (Math.log(2.0d) * Math.log(2.0d)));
    }

    public static int optimalNumOfHashFunctions(long j, long j2) {
        return Math.max(1, (int) Math.round(Math.log(2.0d) * (j2 / j)));
    }

    public static <T> BloomFilter<T> readFrom(InputStream inputStream, Funnel<? super T> funnel) throws IOException {
        int i2;
        int i3;
        xz8.o(inputStream, "InputStream");
        xz8.o(funnel, "Funnel");
        int i4 = -1;
        try {
            try {
                DataInputStream dataInputStream = new DataInputStream(inputStream);
                byte b = dataInputStream.readByte();
                try {
                    i3 = dataInputStream.readByte() & 255;
                    try {
                        i4 = dataInputStream.readInt();
                        BloomFilterStrategies bloomFilterStrategies = BloomFilterStrategies.values()[b];
                        jo0 jo0Var = new jo0(mq5.n(i4));
                        for (int i5 = 0; i5 < i4; i5++) {
                            jo0Var.c(i5, dataInputStream.readLong());
                        }
                        return new BloomFilter<>(jo0Var, i3, funnel, bloomFilterStrategies);
                    } catch (Exception e) {
                        e = e;
                        int i6 = i4;
                        i4 = b;
                        i2 = i6;
                        StringBuilder sbM = jl5.m(i4, i3, "Unable to deserialize BloomFilter from InputStream. strategyOrdinal: ", " numHashFunctions: ", " dataLength: ");
                        sbM.append(i2);
                        throw new IOException(sbM.toString(), e);
                    }
                } catch (Exception e2) {
                    e = e2;
                    i3 = -1;
                    i4 = b;
                    i2 = -1;
                }
            } catch (IOException e3) {
                throw e3;
            }
        } catch (Exception e4) {
            e = e4;
            i2 = -1;
            i3 = -1;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    private Object writeReplace() {
        return new SerialForm(this);
    }

    @Override // defpackage.k48
    @Deprecated
    public boolean apply(T t) {
        return mightContain(t);
    }

    public long approximateElementCount() {
        double dA = this.bits.a();
        return cy2.d(((-Math.log1p(-(this.bits.b.sum() / dA))) * dA) / ((double) this.numHashFunctions), RoundingMode.HALF_UP);
    }

    public long bitSize() {
        return this.bits.a();
    }

    public BloomFilter<T> copy() {
        return new BloomFilter<>(new jo0(jo0.e(this.bits.a)), this.numHashFunctions, this.funnel, this.strategy);
    }

    @Override // defpackage.k48
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BloomFilter) {
            BloomFilter bloomFilter = (BloomFilter) obj;
            if (this.numHashFunctions == bloomFilter.numHashFunctions && this.funnel.equals(bloomFilter.funnel) && this.bits.equals(bloomFilter.bits) && this.strategy.equals(bloomFilter.strategy)) {
                return true;
            }
        }
        return false;
    }

    public double expectedFpp() {
        return Math.pow(this.bits.b.sum() / bitSize(), this.numHashFunctions);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.numHashFunctions), this.funnel, this.strategy, this.bits});
    }

    public boolean isCompatible(BloomFilter<T> bloomFilter) {
        bloomFilter.getClass();
        return this != bloomFilter && this.numHashFunctions == bloomFilter.numHashFunctions && bitSize() == bloomFilter.bitSize() && this.strategy.equals(bloomFilter.strategy) && this.funnel.equals(bloomFilter.funnel);
    }

    public boolean mightContain(T t) {
        return this.strategy.mightContain(t, this.funnel, this.numHashFunctions, this.bits);
    }

    public boolean put(T t) {
        return this.strategy.put(t, this.funnel, this.numHashFunctions, this.bits);
    }

    public void putAll(BloomFilter<T> bloomFilter) {
        bloomFilter.getClass();
        xz8.j(this != bloomFilter, "Cannot combine a BloomFilter with itself.");
        int i2 = this.numHashFunctions;
        int i3 = bloomFilter.numHashFunctions;
        xz8.f(i2, i3, "BloomFilters must have the same number of hash functions (%s != %s)", i2 == i3);
        boolean z = bitSize() == bloomFilter.bitSize();
        long jBitSize = bitSize();
        long jBitSize2 = bloomFilter.bitSize();
        if (!z) {
            zg0.p(yk7.B("BloomFilters must have the same size underlying bit arrays (%s != %s)", Long.valueOf(jBitSize), Long.valueOf(jBitSize2)));
            return;
        }
        xz8.l(this.strategy.equals(bloomFilter.strategy), "BloomFilters must have equal strategies (%s != %s)", this.strategy, bloomFilter.strategy);
        xz8.l(this.funnel.equals(bloomFilter.funnel), "BloomFilters must have equal funnels (%s != %s)", this.funnel, bloomFilter.funnel);
        jo0 jo0Var = this.bits;
        jo0 jo0Var2 = bloomFilter.bits;
        AtomicLongArray atomicLongArray = jo0Var.a;
        int length = atomicLongArray.length();
        AtomicLongArray atomicLongArray2 = jo0Var2.a;
        xz8.f(atomicLongArray.length(), atomicLongArray2.length(), "BitArrays must be of equal length (%s != %s)", length == atomicLongArray2.length());
        for (int i4 = 0; i4 < atomicLongArray.length(); i4++) {
            jo0Var.c(i4, atomicLongArray2.get(i4));
        }
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        long jOrdinal = this.strategy.ordinal();
        byte b = (byte) jOrdinal;
        xz8.h(jOrdinal, "Out of range: %s", ((long) b) == jOrdinal);
        dataOutputStream.writeByte(b);
        dataOutputStream.writeByte(r34.l(this.numHashFunctions));
        dataOutputStream.writeInt(this.bits.a.length());
        for (int i2 = 0; i2 < this.bits.a.length(); i2++) {
            dataOutputStream.writeLong(this.bits.a.get(i2));
        }
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel, long j, double d) {
        return create(funnel, j, d, BloomFilterStrategies.MURMUR128_MITZ_64);
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel, int i2) {
        return create(funnel, i2);
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel, long j) {
        return create(funnel, j, 0.03d);
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel, int i2, double d) {
        return create(funnel, i2, d);
    }
}
