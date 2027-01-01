package defpackage;

import kotlin.random.Random;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k2 extends Random {
    public abstract java.util.Random d();

    @Override // kotlin.random.Random
    public final int nextBits(int i2) {
        return c94.D(d().nextInt(), i2);
    }

    @Override // kotlin.random.Random
    public final boolean nextBoolean() {
        return d().nextBoolean();
    }

    @Override // kotlin.random.Random
    public final byte[] nextBytes(byte[] bArr) {
        bArr.getClass();
        d().nextBytes(bArr);
        return bArr;
    }

    @Override // kotlin.random.Random
    public final double nextDouble() {
        return d().nextDouble();
    }

    @Override // kotlin.random.Random
    public final float nextFloat() {
        return d().nextFloat();
    }

    @Override // kotlin.random.Random
    public final int nextInt() {
        return d().nextInt();
    }

    @Override // kotlin.random.Random
    public final long nextLong() {
        return d().nextLong();
    }

    @Override // kotlin.random.Random
    public final int nextInt(int i2) {
        return d().nextInt(i2);
    }
}
