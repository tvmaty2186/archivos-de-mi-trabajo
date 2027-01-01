package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class Converter$ConverterComposition<A, B, C> extends b implements Serializable {
    private static final long serialVersionUID = 0;
    final b first;
    final b second;

    public Converter$ConverterComposition(b bVar, b bVar2) {
        this.first = bVar;
        this.second = bVar2;
    }

    @Override // com.google.common.base.b
    public A correctedDoBackward(C c) {
        return (A) this.first.correctedDoBackward(this.second.correctedDoBackward(c));
    }

    @Override // com.google.common.base.b
    public C correctedDoForward(A a) {
        return (C) this.second.correctedDoForward(this.first.correctedDoForward(a));
    }

    @Override // com.google.common.base.b
    public A doBackward(C c) {
        throw new AssertionError();
    }

    @Override // com.google.common.base.b
    public C doForward(A a) {
        throw new AssertionError();
    }

    @Override // com.google.common.base.b, defpackage.q44
    public boolean equals(Object obj) {
        if (obj instanceof Converter$ConverterComposition) {
            Converter$ConverterComposition converter$ConverterComposition = (Converter$ConverterComposition) obj;
            if (this.first.equals(converter$ConverterComposition.first) && this.second.equals(converter$ConverterComposition.second)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.second.hashCode() + (this.first.hashCode() * 31);
    }

    public String toString() {
        return this.first + ".andThen(" + this.second + ")";
    }
}
