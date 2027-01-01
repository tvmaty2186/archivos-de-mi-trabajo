package com.google.android.play.integrity.internal;

import defpackage.l55;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class aq extends ar {
    final transient int a;
    final transient int b;
    final /* synthetic */ ar c;

    public aq(ar arVar, int i2, int i3) {
        this.c = arVar;
        this.a = i2;
        this.b = i3;
    }

    @Override // com.google.android.play.integrity.internal.ao
    public final int b() {
        return this.c.c() + this.a + this.b;
    }

    @Override // com.google.android.play.integrity.internal.ao
    public final int c() {
        return this.c.c() + this.a;
    }

    @Override // com.google.android.play.integrity.internal.ao
    public final Object[] e() {
        return this.c.e();
    }

    @Override // com.google.android.play.integrity.internal.ar, java.util.List
    /* JADX INFO: renamed from: f */
    public final ar subList(int i2, int i3) {
        l55.q(i2, i3, this.b);
        int i4 = this.a;
        return this.c.subList(i2 + i4, i3 + i4);
    }

    @Override // java.util.List
    public final Object get(int i2) {
        l55.k(i2, this.b);
        return this.c.get(i2 + this.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b;
    }
}
