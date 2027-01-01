package com.google.common.base;

import defpackage.k2a;
import defpackage.k48;
import defpackage.m2a;
import defpackage.q44;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e {
    public static k48 a() {
        return Predicates$ObjectPredicate.ALWAYS_TRUE.withNarrowedType();
    }

    public static k48 b(k48 k48Var, k48 k48Var2) {
        k48Var.getClass();
        return new Predicates$AndPredicate(Arrays.asList(k48Var, k48Var2), null);
    }

    public static k48 c(k48 k48Var, q44 q44Var) {
        return new Predicates$CompositionPredicate(k48Var, q44Var, null);
    }

    public static k48 d(Object obj) {
        return new Predicates$IsEqualToPredicate(obj, null).withNarrowedType();
    }

    public static k48 e(Collection collection) {
        return new Predicates$InPredicate(collection, null);
    }

    public static k2a f(k2a k2aVar) {
        if ((k2aVar instanceof m2a) || (k2aVar instanceof Suppliers$MemoizingSupplier)) {
            return k2aVar;
        }
        return k2aVar instanceof Serializable ? new Suppliers$MemoizingSupplier(k2aVar) : new m2a(k2aVar);
    }

    public static k48 g(k48 k48Var) {
        return new Predicates$NotPredicate(k48Var);
    }

    public static k2a h(Object obj) {
        return new Suppliers$SupplierOfInstance(obj);
    }
}
