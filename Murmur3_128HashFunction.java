package com.google.common.hash;

import defpackage.ar6;
import defpackage.gh4;
import defpackage.jh4;
import defpackage.js1;
import defpackage.lh4;
import defpackage.v0;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class Murmur3_128HashFunction extends v0 implements Serializable {
    private static final long serialVersionUID = 0;
    private final int seed;
    static final gh4 MURMUR3_128 = new Murmur3_128HashFunction(0);
    static final gh4 GOOD_FAST_HASH_128 = new Murmur3_128HashFunction(lh4.a);

    public Murmur3_128HashFunction(int i2) {
        this.seed = i2;
    }

    public int bits() {
        return 128;
    }

    public boolean equals(Object obj) {
        return (obj instanceof Murmur3_128HashFunction) && this.seed == ((Murmur3_128HashFunction) obj).seed;
    }

    public int hashCode() {
        return this.seed ^ Murmur3_128HashFunction.class.hashCode();
    }

    @Override // defpackage.gh4
    public jh4 newHasher() {
        return new ar6(this.seed);
    }

    public String toString() {
        return js1.k(new StringBuilder("Hashing.murmur3_128("), ")", this.seed);
    }
}
