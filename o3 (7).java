package com.explorestack.protobuf;

import defpackage.yz0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class o3 extends q3 {
    public final Descriptors.EnumDescriptor f;
    public final java.lang.reflect.Method g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.reflect.Method f871h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f872i;
    public final java.lang.reflect.Method j;
    public final java.lang.reflect.Method k;
    public final java.lang.reflect.Method l;

    public o3(Descriptors.FieldDescriptor fieldDescriptor, String str, Class cls, Class cls2, String str2) {
        super(fieldDescriptor, str, cls, cls2, str2);
        this.f = fieldDescriptor.m385getEnumType();
        this.g = GeneratedMessageV3.getMethodOrDie(this.a, "valueOf", Descriptors.EnumValueDescriptor.class);
        this.f871h = GeneratedMessageV3.getMethodOrDie(this.a, "getValueDescriptor", new Class[0]);
        boolean zSupportsUnknownEnumValue = fieldDescriptor.getFile().supportsUnknownEnumValue();
        this.f872i = zSupportsUnknownEnumValue;
        if (zSupportsUnknownEnumValue) {
            this.j = GeneratedMessageV3.getMethodOrDie(cls, yz0.h("get", str, "Value"), new Class[0]);
            this.k = GeneratedMessageV3.getMethodOrDie(cls2, yz0.h("get", str, "Value"), new Class[0]);
            this.l = GeneratedMessageV3.getMethodOrDie(cls2, yz0.h("set", str, "Value"), Integer.TYPE);
        }
    }

    @Override // com.explorestack.protobuf.q3, com.explorestack.protobuf.h3
    public final void j(d3 d3Var, Object obj) {
        if (this.f872i) {
            GeneratedMessageV3.invokeOrDie(this.l, d3Var, Integer.valueOf(((Descriptors.EnumValueDescriptor) obj).getNumber()));
        } else {
            super.j(d3Var, GeneratedMessageV3.invokeOrDie(this.g, null, obj));
        }
    }

    @Override // com.explorestack.protobuf.q3, com.explorestack.protobuf.h3
    public final Object k(GeneratedMessageV3 generatedMessageV3) {
        if (this.f872i) {
            return this.f.findValueByNumberCreatingIfUnknown(((Integer) GeneratedMessageV3.invokeOrDie(this.j, generatedMessageV3, new Object[0])).intValue());
        }
        return GeneratedMessageV3.invokeOrDie(this.f871h, super.k(generatedMessageV3), new Object[0]);
    }

    @Override // com.explorestack.protobuf.q3, com.explorestack.protobuf.h3
    public final Object p(d3 d3Var) {
        if (this.f872i) {
            return this.f.findValueByNumberCreatingIfUnknown(((Integer) GeneratedMessageV3.invokeOrDie(this.k, d3Var, new Object[0])).intValue());
        }
        return GeneratedMessageV3.invokeOrDie(this.f871h, super.p(d3Var), new Object[0]);
    }
}
