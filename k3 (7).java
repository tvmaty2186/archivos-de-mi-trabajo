package com.explorestack.protobuf;

import defpackage.yz0;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class k3 extends m3 {
    public final Descriptors.EnumDescriptor c;
    public final java.lang.reflect.Method d;
    public final java.lang.reflect.Method e;
    public final boolean f;
    public final java.lang.reflect.Method g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.reflect.Method f859h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.lang.reflect.Method f860i;
    public final java.lang.reflect.Method j;

    public k3(Descriptors.FieldDescriptor fieldDescriptor, String str, Class cls, Class cls2) {
        super(cls, str, cls2);
        this.c = fieldDescriptor.m385getEnumType();
        this.d = GeneratedMessageV3.getMethodOrDie(this.a, "valueOf", Descriptors.EnumValueDescriptor.class);
        this.e = GeneratedMessageV3.getMethodOrDie(this.a, "getValueDescriptor", new Class[0]);
        boolean zSupportsUnknownEnumValue = fieldDescriptor.getFile().supportsUnknownEnumValue();
        this.f = zSupportsUnknownEnumValue;
        if (zSupportsUnknownEnumValue) {
            String strH = yz0.h("get", str, "Value");
            Class cls3 = Integer.TYPE;
            this.g = GeneratedMessageV3.getMethodOrDie(cls, strH, cls3);
            this.f859h = GeneratedMessageV3.getMethodOrDie(cls2, yz0.h("get", str, "Value"), cls3);
            this.f860i = GeneratedMessageV3.getMethodOrDie(cls2, yz0.h("set", str, "Value"), cls3, cls3);
            this.j = GeneratedMessageV3.getMethodOrDie(cls2, yz0.h("add", str, "Value"), cls3);
        }
    }

    @Override // com.explorestack.protobuf.m3, com.explorestack.protobuf.h3
    public final Object b(d3 d3Var, int i2) {
        if (!this.f) {
            return GeneratedMessageV3.invokeOrDie(this.e, super.b(d3Var, i2), new Object[0]);
        }
        return this.c.findValueByNumberCreatingIfUnknown(((Integer) GeneratedMessageV3.invokeOrDie(this.f859h, d3Var, Integer.valueOf(i2))).intValue());
    }

    @Override // com.explorestack.protobuf.m3, com.explorestack.protobuf.h3
    public final void c(d3 d3Var, Object obj) {
        if (this.f) {
            GeneratedMessageV3.invokeOrDie(this.j, d3Var, Integer.valueOf(((Descriptors.EnumValueDescriptor) obj).getNumber()));
        } else {
            super.c(d3Var, GeneratedMessageV3.invokeOrDie(this.d, null, obj));
        }
    }

    @Override // com.explorestack.protobuf.m3, com.explorestack.protobuf.h3
    public final Object d(int i2, GeneratedMessageV3 generatedMessageV3) {
        if (!this.f) {
            return GeneratedMessageV3.invokeOrDie(this.e, super.d(i2, generatedMessageV3), new Object[0]);
        }
        return this.c.findValueByNumberCreatingIfUnknown(((Integer) GeneratedMessageV3.invokeOrDie(this.g, generatedMessageV3, Integer.valueOf(i2))).intValue());
    }

    @Override // com.explorestack.protobuf.m3, com.explorestack.protobuf.h3
    public final Object k(GeneratedMessageV3 generatedMessageV3) {
        ArrayList arrayList = new ArrayList();
        int iG = g(generatedMessageV3);
        for (int i2 = 0; i2 < iG; i2++) {
            arrayList.add(d(i2, generatedMessageV3));
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override // com.explorestack.protobuf.m3, com.explorestack.protobuf.h3
    public final void m(d3 d3Var, int i2, Object obj) {
        if (this.f) {
            GeneratedMessageV3.invokeOrDie(this.f860i, d3Var, Integer.valueOf(i2), Integer.valueOf(((Descriptors.EnumValueDescriptor) obj).getNumber()));
        } else {
            super.m(d3Var, i2, GeneratedMessageV3.invokeOrDie(this.d, null, obj));
        }
    }

    @Override // com.explorestack.protobuf.m3, com.explorestack.protobuf.h3
    public final Object p(d3 d3Var) {
        ArrayList arrayList = new ArrayList();
        int iO = o(d3Var);
        for (int i2 = 0; i2 < iO; i2++) {
            arrayList.add(b(d3Var, i2));
        }
        return Collections.unmodifiableList(arrayList);
    }
}
