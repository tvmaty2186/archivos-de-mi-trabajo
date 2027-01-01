package com.explorestack.protobuf;

import defpackage.yz0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class r3 extends q3 {
    public final java.lang.reflect.Method f;
    public final java.lang.reflect.Method g;

    public r3(Descriptors.FieldDescriptor fieldDescriptor, String str, Class cls, Class cls2, String str2) {
        super(fieldDescriptor, str, cls, cls2, str2);
        this.f = GeneratedMessageV3.getMethodOrDie(this.a, "newBuilder", new Class[0]);
        this.g = GeneratedMessageV3.getMethodOrDie(cls2, yz0.h("get", str, "Builder"), new Class[0]);
    }

    @Override // com.explorestack.protobuf.q3, com.explorestack.protobuf.h3
    public final Message.Builder a(d3 d3Var) {
        return (Message.Builder) GeneratedMessageV3.invokeOrDie(this.g, d3Var, new Object[0]);
    }

    @Override // com.explorestack.protobuf.q3, com.explorestack.protobuf.h3
    public final void j(d3 d3Var, Object obj) {
        if (!this.a.isInstance(obj)) {
            obj = ((Message.Builder) GeneratedMessageV3.invokeOrDie(this.f, null, new Object[0])).mergeFrom((Message) obj).buildPartial();
        }
        super.j(d3Var, obj);
    }

    @Override // com.explorestack.protobuf.q3, com.explorestack.protobuf.h3
    public final Message.Builder n() {
        return (Message.Builder) GeneratedMessageV3.invokeOrDie(this.f, null, new Object[0]);
    }
}
