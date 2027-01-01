package com.google.common.collect;

import defpackage.rv;
import java.io.Serializable;
import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class DiscreteDomain$BigIntegerDomain extends f0 implements Serializable {
    public static final DiscreteDomain$BigIntegerDomain a = new DiscreteDomain$BigIntegerDomain();
    public static final BigInteger b = BigInteger.valueOf(Long.MIN_VALUE);
    public static final BigInteger c = BigInteger.valueOf(Long.MAX_VALUE);
    private static final long serialVersionUID = 0;

    public DiscreteDomain$BigIntegerDomain() {
        super(true);
    }

    private Object readResolve() {
        return a;
    }

    @Override // com.google.common.collect.f0
    public long distance(BigInteger bigInteger, BigInteger bigInteger2) {
        return bigInteger2.subtract(bigInteger).max(b).min(c).longValue();
    }

    @Override // com.google.common.collect.f0
    public BigInteger offset(BigInteger bigInteger, long j) {
        rv.l(j);
        return bigInteger.add(BigInteger.valueOf(j));
    }

    public String toString() {
        return "DiscreteDomain.bigIntegers()";
    }

    @Override // com.google.common.collect.f0
    public BigInteger next(BigInteger bigInteger) {
        return bigInteger.add(BigInteger.ONE);
    }

    @Override // com.google.common.collect.f0
    public BigInteger previous(BigInteger bigInteger) {
        return bigInteger.subtract(BigInteger.ONE);
    }
}
