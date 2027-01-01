package com.explorestack.protobuf;

import defpackage.jl5;
import defpackage.yz0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class j3 {
    public final Descriptors.Descriptor a;
    public final java.lang.reflect.Method b;
    public final java.lang.reflect.Method c;
    public final java.lang.reflect.Method d;
    public final Descriptors.FieldDescriptor e;

    public j3(Descriptors.Descriptor descriptor, int i2, String str, Class cls, Class cls2) {
        this.a = descriptor;
        Descriptors.OneofDescriptor oneofDescriptor = descriptor.getOneofs().get(i2);
        if (oneofDescriptor.isSynthetic()) {
            this.b = null;
            this.c = null;
            this.e = oneofDescriptor.getFields().get(0);
        } else {
            this.b = GeneratedMessageV3.getMethodOrDie(cls, yz0.h("get", str, "Case"), new Class[0]);
            this.c = GeneratedMessageV3.getMethodOrDie(cls2, yz0.h("get", str, "Case"), new Class[0]);
            this.e = null;
        }
        this.d = GeneratedMessageV3.getMethodOrDie(cls2, jl5.h("clear", str), new Class[0]);
    }
}
