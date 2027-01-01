package com.google.common.hash;

import defpackage.jna;
import defpackage.jo0;
import defpackage.lh4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
enum BloomFilterStrategies implements BloomFilter.Strategy {
    MURMUR128_MITZ_32 { // from class: com.google.common.hash.BloomFilterStrategies.1
        @Override // com.google.common.hash.BloomFilterStrategies, com.google.common.hash.BloomFilter.Strategy
        public <T> boolean mightContain(T t, Funnel<? super T> funnel, int i2, jo0 jo0Var) {
            long jA = jo0Var.a();
            int i3 = lh4.a;
            long jAsLong = Murmur3_128HashFunction.MURMUR3_128.hashObject(t, funnel).asLong();
            int i4 = (int) jAsLong;
            int i5 = (int) (jAsLong >>> 32);
            for (int i6 = 1; i6 <= i2; i6++) {
                int i7 = (i6 * i5) + i4;
                if (i7 < 0) {
                    i7 = ~i7;
                }
                if (!jo0Var.b(((long) i7) % jA)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.hash.BloomFilterStrategies, com.google.common.hash.BloomFilter.Strategy
        public <T> boolean put(T t, Funnel<? super T> funnel, int i2, jo0 jo0Var) {
            long jA = jo0Var.a();
            int i3 = lh4.a;
            long jAsLong = Murmur3_128HashFunction.MURMUR3_128.hashObject(t, funnel).asLong();
            int i4 = (int) jAsLong;
            int i5 = (int) (jAsLong >>> 32);
            boolean zD = false;
            for (int i6 = 1; i6 <= i2; i6++) {
                int i7 = (i6 * i5) + i4;
                if (i7 < 0) {
                    i7 = ~i7;
                }
                zD |= jo0Var.d(((long) i7) % jA);
            }
            return zD;
        }
    },
    MURMUR128_MITZ_64 { // from class: com.google.common.hash.BloomFilterStrategies.2
        public static long a(byte[] bArr) {
            return jna.v(bArr[7], bArr[6], bArr[5], bArr[4], bArr[3], bArr[2], bArr[1], bArr[0]);
        }

        public static long b(byte[] bArr) {
            return jna.v(bArr[15], bArr[14], bArr[13], bArr[12], bArr[11], bArr[10], bArr[9], bArr[8]);
        }

        @Override // com.google.common.hash.BloomFilterStrategies, com.google.common.hash.BloomFilter.Strategy
        public <T> boolean mightContain(T t, Funnel<? super T> funnel, int i2, jo0 jo0Var) {
            long jA = jo0Var.a();
            int i3 = lh4.a;
            byte[] bytesInternal = Murmur3_128HashFunction.MURMUR3_128.hashObject(t, funnel).getBytesInternal();
            long jA2 = a(bytesInternal);
            long jB = b(bytesInternal);
            for (int i4 = 0; i4 < i2; i4++) {
                if (!jo0Var.b((Long.MAX_VALUE & jA2) % jA)) {
                    return false;
                }
                jA2 += jB;
            }
            return true;
        }

        @Override // com.google.common.hash.BloomFilterStrategies, com.google.common.hash.BloomFilter.Strategy
        public <T> boolean put(T t, Funnel<? super T> funnel, int i2, jo0 jo0Var) {
            long jA = jo0Var.a();
            int i3 = lh4.a;
            byte[] bytesInternal = Murmur3_128HashFunction.MURMUR3_128.hashObject(t, funnel).getBytesInternal();
            long jA2 = a(bytesInternal);
            long jB = b(bytesInternal);
            long j = jA2;
            boolean zD = false;
            for (int i4 = 0; i4 < i2; i4++) {
                zD |= jo0Var.d((Long.MAX_VALUE & j) % jA);
                j += jB;
            }
            return zD;
        }
    };

    BloomFilterStrategies(AnonymousClass1 anonymousClass1) {
    }

    @Override // com.google.common.hash.BloomFilter.Strategy
    public abstract /* synthetic */ boolean mightContain(Object obj, Funnel funnel, int i2, jo0 jo0Var);

    @Override // com.google.common.hash.BloomFilter.Strategy
    public abstract /* synthetic */ boolean put(Object obj, Funnel funnel, int i2, jo0 jo0Var);
}
