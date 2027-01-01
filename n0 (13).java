package com.google.protobuf;

import defpackage.dv9;
import defpackage.wk3;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class n0 implements Comparable {
    public final java.lang.reflect.Field a;
    public final FieldType b;
    public final int c;
    public final java.lang.reflect.Field d;
    public final int e;
    public final boolean f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.reflect.Field f1104h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f1105i;
    public final Internal.EnumVerifier j;

    public n0(java.lang.reflect.Field field, int i2, FieldType fieldType, java.lang.reflect.Field field2, int i3, boolean z, boolean z2, Object obj, Internal.EnumVerifier enumVerifier, java.lang.reflect.Field field3) {
        this.a = field;
        this.b = fieldType;
        this.c = i2;
        this.d = field2;
        this.e = i3;
        this.f = z;
        this.g = z2;
        this.f1105i = obj;
        this.j = enumVerifier;
        this.f1104h = field3;
    }

    public static void a(int i2) {
        if (i2 > 0) {
            return;
        }
        zg0.p(dv9.h("fieldNumber must be positive: ", i2));
    }

    public final java.lang.reflect.Field b() {
        return this.f1104h;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.c - ((n0) obj).c;
    }

    public final Internal.EnumVerifier d() {
        return this.j;
    }

    public final java.lang.reflect.Field e() {
        return this.a;
    }

    public final int f() {
        return this.c;
    }

    public final Object g() {
        return this.f1105i;
    }

    public final Class h() {
        java.lang.reflect.Field field;
        int i2 = wk3.a[this.b.ordinal()];
        if ((i2 == 1 || i2 == 2) && (field = this.a) != null) {
            return field.getType();
        }
        return null;
    }

    public final java.lang.reflect.Field i() {
        return this.d;
    }

    public final int j() {
        return this.e;
    }

    public final FieldType k() {
        return this.b;
    }

    public final boolean l() {
        return this.g;
    }

    public final boolean m() {
        return this.f;
    }
}
