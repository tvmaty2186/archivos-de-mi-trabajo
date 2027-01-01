package com.google.common.base;

import defpackage.q44;
import defpackage.rr1;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class Converter$FunctionBasedConverter<A, B> extends b implements Serializable {
    private final q44 backwardFunction;
    private final q44 forwardFunction;

    public Converter$FunctionBasedConverter(q44 q44Var, q44 q44Var2, rr1 rr1Var) {
        q44Var.getClass();
        this.forwardFunction = q44Var;
        q44Var2.getClass();
        this.backwardFunction = q44Var2;
    }

    @Override // com.google.common.base.b
    public A doBackward(B b) {
        return (A) this.backwardFunction.apply(b);
    }

    @Override // com.google.common.base.b
    public B doForward(A a) {
        return (B) this.forwardFunction.apply(a);
    }

    @Override // com.google.common.base.b, defpackage.q44
    public boolean equals(Object obj) {
        if (obj instanceof Converter$FunctionBasedConverter) {
            Converter$FunctionBasedConverter converter$FunctionBasedConverter = (Converter$FunctionBasedConverter) obj;
            if (this.forwardFunction.equals(converter$FunctionBasedConverter.forwardFunction) && this.backwardFunction.equals(converter$FunctionBasedConverter.backwardFunction)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.backwardFunction.hashCode() + (this.forwardFunction.hashCode() * 31);
    }

    public String toString() {
        return "Converter.from(" + this.forwardFunction + ", " + this.backwardFunction + ")";
    }
}
