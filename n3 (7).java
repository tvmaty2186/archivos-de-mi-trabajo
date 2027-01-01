package com.explorestack.protobuf;

import defpackage.yz0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class n3 extends m3 {
    public final java.lang.reflect.Method c;
    public final java.lang.reflect.Method d;

    public n3(Class cls, String str, Class cls2) {
        super(cls, str, cls2);
        this.c = GeneratedMessageV3.getMethodOrDie(this.a, "newBuilder", new Class[0]);
        this.d = GeneratedMessageV3.getMethodOrDie(cls2, yz0.h("get", str, "Builder"), Integer.TYPE);
    }

    @Override // com.explorestack.protobuf.m3, com.explorestack.protobuf.h3
    public final void c(d3 d3Var, Object obj) {
        if (!this.a.isInstance(obj)) {
            obj = ((Message.Builder) GeneratedMessageV3.invokeOrDie(this.c, null, new Object[0])).mergeFrom((Message) obj).build();
        }
        super.c(d3Var, obj);
    }

    @Override // com.explorestack.protobuf.m3, com.explorestack.protobuf.h3
    public final Message.Builder i(d3 d3Var, int i2) {
        return (Message.Builder) GeneratedMessageV3.invokeOrDie(this.d, d3Var, Integer.valueOf(i2));
    }

    @Override // com.explorestack.protobuf.m3, com.explorestack.protobuf.h3
    public final void m(d3 d3Var, int i2, Object obj) {
        if (!this.a.isInstance(obj)) {
            obj = ((Message.Builder) GeneratedMessageV3.invokeOrDie(this.c, null, new Object[0])).mergeFrom((Message) obj).build();
        }
        super.m(d3Var, i2, obj);
    }

    @Override // com.explorestack.protobuf.m3, com.explorestack.protobuf.h3
    public final Message.Builder n() {
        return (Message.Builder) GeneratedMessageV3.invokeOrDie(this.c, null, new Object[0]);
    }
}
