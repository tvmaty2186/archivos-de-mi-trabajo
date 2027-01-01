package com.google.common.base;

import defpackage.xz8;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class Converter$IdentityConverter<T> extends b implements Serializable {
    static final b INSTANCE = new Converter$IdentityConverter();
    private static final long serialVersionUID = 0;

    private Converter$IdentityConverter() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // com.google.common.base.b
    public <S> b doAndThen(b bVar) {
        xz8.o(bVar, "otherConverter");
        return bVar;
    }

    public String toString() {
        return "Converter.identity()";
    }

    @Override // com.google.common.base.b
    public Converter$IdentityConverter<T> reverse() {
        return this;
    }

    @Override // com.google.common.base.b
    public T doBackward(T t) {
        return t;
    }

    @Override // com.google.common.base.b
    public T doForward(T t) {
        return t;
    }
}
