package com.google.common.base;

import defpackage.q44;
import defpackage.rr1;
import defpackage.xz8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b implements q44 {
    public transient b a;
    private final boolean handleNullAutomatically = true;

    public static <A, B> b from(q44 q44Var, q44 q44Var2) {
        return new Converter$FunctionBasedConverter(q44Var, q44Var2, null);
    }

    public static <T> b identity() {
        return (Converter$IdentityConverter) Converter$IdentityConverter.INSTANCE;
    }

    public final <C> b andThen(b bVar) {
        return doAndThen(bVar);
    }

    @Override // defpackage.q44
    @Deprecated
    public final Object apply(Object obj) {
        return convert(obj);
    }

    public final Object convert(Object obj) {
        return correctedDoForward(obj);
    }

    public Iterable<Object> convertAll(Iterable<Object> iterable) {
        xz8.o(iterable, "fromIterable");
        return new rr1(this, iterable);
    }

    public Object correctedDoBackward(Object obj) {
        if (!this.handleNullAutomatically) {
            return doBackward(obj);
        }
        if (obj == null) {
            return null;
        }
        Object objDoBackward = doBackward(obj);
        objDoBackward.getClass();
        return objDoBackward;
    }

    public Object correctedDoForward(Object obj) {
        if (!this.handleNullAutomatically) {
            return doForward(obj);
        }
        if (obj == null) {
            return null;
        }
        Object objDoForward = doForward(obj);
        objDoForward.getClass();
        return objDoForward;
    }

    public <C> b doAndThen(b bVar) {
        bVar.getClass();
        return new Converter$ConverterComposition(this, bVar);
    }

    public abstract Object doBackward(Object obj);

    public abstract Object doForward(Object obj);

    @Override // defpackage.q44
    public boolean equals(Object obj) {
        return this == obj;
    }

    public b reverse() {
        b bVar = this.a;
        if (bVar != null) {
            return bVar;
        }
        Converter$ReverseConverter converter$ReverseConverter = new Converter$ReverseConverter(this);
        this.a = converter$ReverseConverter;
        return converter$ReverseConverter;
    }
}
