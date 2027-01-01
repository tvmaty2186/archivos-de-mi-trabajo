package com.explorestack.protobuf;

import defpackage.jl5;
import defpackage.yz0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class p3 {
    public final java.lang.reflect.Method a;
    public final java.lang.reflect.Method b;
    public final java.lang.reflect.Method c;
    public final java.lang.reflect.Method d;
    public final java.lang.reflect.Method e;
    public final java.lang.reflect.Method f;
    public final java.lang.reflect.Method g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.reflect.Method f873h;

    public p3(String str, Class cls, Class cls2, String str2, boolean z, boolean z2) {
        java.lang.reflect.Method methodOrDie = GeneratedMessageV3.getMethodOrDie(cls, jl5.h("get", str), new Class[0]);
        this.a = methodOrDie;
        this.b = GeneratedMessageV3.getMethodOrDie(cls2, jl5.h("get", str), new Class[0]);
        this.c = GeneratedMessageV3.getMethodOrDie(cls2, jl5.h("set", str), methodOrDie.getReturnType());
        this.d = z2 ? GeneratedMessageV3.getMethodOrDie(cls, jl5.h("has", str), new Class[0]) : null;
        this.e = z2 ? GeneratedMessageV3.getMethodOrDie(cls2, jl5.h("has", str), new Class[0]) : null;
        this.f = GeneratedMessageV3.getMethodOrDie(cls2, jl5.h("clear", str), new Class[0]);
        this.g = z ? GeneratedMessageV3.getMethodOrDie(cls, yz0.h("get", str2, "Case"), new Class[0]) : null;
        this.f873h = z ? GeneratedMessageV3.getMethodOrDie(cls2, yz0.h("get", str2, "Case"), new Class[0]) : null;
    }
}
