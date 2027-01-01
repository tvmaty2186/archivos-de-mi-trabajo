package com.explorestack.protobuf;

import defpackage.jl5;
import defpackage.yz0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class l3 {
    public final java.lang.reflect.Method a;
    public final java.lang.reflect.Method b;
    public final java.lang.reflect.Method c;
    public final java.lang.reflect.Method d;
    public final java.lang.reflect.Method e;
    public final java.lang.reflect.Method f;
    public final java.lang.reflect.Method g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.reflect.Method f861h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.lang.reflect.Method f862i;

    public l3(Class cls, String str, Class cls2) {
        this.a = GeneratedMessageV3.getMethodOrDie(cls, yz0.h("get", str, "List"), new Class[0]);
        this.b = GeneratedMessageV3.getMethodOrDie(cls2, yz0.h("get", str, "List"), new Class[0]);
        String strH = jl5.h("get", str);
        Class cls3 = Integer.TYPE;
        java.lang.reflect.Method methodOrDie = GeneratedMessageV3.getMethodOrDie(cls, strH, cls3);
        this.c = methodOrDie;
        this.d = GeneratedMessageV3.getMethodOrDie(cls2, jl5.h("get", str), cls3);
        Class<?> returnType = methodOrDie.getReturnType();
        this.e = GeneratedMessageV3.getMethodOrDie(cls2, jl5.h("set", str), cls3, returnType);
        this.f = GeneratedMessageV3.getMethodOrDie(cls2, jl5.h("add", str), returnType);
        this.g = GeneratedMessageV3.getMethodOrDie(cls, yz0.h("get", str, "Count"), new Class[0]);
        this.f861h = GeneratedMessageV3.getMethodOrDie(cls2, yz0.h("get", str, "Count"), new Class[0]);
        this.f862i = GeneratedMessageV3.getMethodOrDie(cls2, jl5.h("clear", str), new Class[0]);
    }
}
