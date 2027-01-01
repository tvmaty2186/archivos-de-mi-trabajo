package com.google.android.play.integrity.internal;

import defpackage.l55;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class at extends ar {
    static final ar a = new at(new Object[0], 0);
    final transient Object[] b;

    public at(Object[] objArr, int i2) {
        this.b = objArr;
    }

    @Override // com.google.android.play.integrity.internal.ar, com.google.android.play.integrity.internal.ao
    public final int a(Object[] objArr, int i2) {
        System.arraycopy(this.b, 0, objArr, 0, 0);
        return 0;
    }

    @Override // com.google.android.play.integrity.internal.ao
    public final int b() {
        return 0;
    }

    @Override // com.google.android.play.integrity.internal.ao
    public final int c() {
        return 0;
    }

    @Override // com.google.android.play.integrity.internal.ao
    public final Object[] e() {
        return this.b;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        l55.k(i2, 0);
        Object obj = this.b[i2];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return 0;
    }
}
