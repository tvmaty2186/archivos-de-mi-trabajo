package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class Equivalence$Identity extends c implements Serializable {
    static final Equivalence$Identity INSTANCE = new Equivalence$Identity();
    private static final long serialVersionUID = 1;

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // com.google.common.base.c
    public boolean doEquivalent(Object obj, Object obj2) {
        return false;
    }

    @Override // com.google.common.base.c
    public int doHash(Object obj) {
        return System.identityHashCode(obj);
    }
}
