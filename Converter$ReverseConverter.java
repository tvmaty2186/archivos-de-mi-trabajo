package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class Converter$ReverseConverter<A, B> extends b implements Serializable {
    private static final long serialVersionUID = 0;
    final b original;

    public Converter$ReverseConverter(b bVar) {
        this.original = bVar;
    }

    @Override // com.google.common.base.b
    public B correctedDoBackward(A a) {
        return (B) this.original.correctedDoForward(a);
    }

    @Override // com.google.common.base.b
    public A correctedDoForward(B b) {
        return (A) this.original.correctedDoBackward(b);
    }

    @Override // com.google.common.base.b
    public B doBackward(A a) {
        throw new AssertionError();
    }

    @Override // com.google.common.base.b
    public A doForward(B b) {
        throw new AssertionError();
    }

    @Override // com.google.common.base.b, defpackage.q44
    public boolean equals(Object obj) {
        if (obj instanceof Converter$ReverseConverter) {
            return this.original.equals(((Converter$ReverseConverter) obj).original);
        }
        return false;
    }

    public int hashCode() {
        return ~this.original.hashCode();
    }

    @Override // com.google.common.base.b
    public b reverse() {
        return this.original;
    }

    public String toString() {
        return this.original + ".reverse()";
    }
}
