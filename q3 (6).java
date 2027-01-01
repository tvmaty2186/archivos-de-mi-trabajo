package com.explorestack.protobuf;

import defpackage.u35;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class q3 implements h3 {
    public final Class a;
    public final Descriptors.FieldDescriptor b;
    public final boolean c;
    public final boolean d;
    public final p3 e;

    public q3(Descriptors.FieldDescriptor fieldDescriptor, String str, Class cls, Class cls2, String str2) {
        boolean z = (fieldDescriptor.getContainingOneof() == null || fieldDescriptor.getContainingOneof().isSynthetic()) ? false : true;
        this.c = z;
        boolean z2 = fieldDescriptor.getFile().getSyntax() == Descriptors.FileDescriptor.Syntax.PROTO2 || fieldDescriptor.hasOptionalKeyword() || (!z && fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE);
        this.d = z2;
        p3 p3Var = new p3(str, cls, cls2, str2, z, z2);
        this.b = fieldDescriptor;
        this.a = p3Var.a.getReturnType();
        this.e = p3Var;
    }

    @Override // com.explorestack.protobuf.h3
    public Message.Builder a(d3 d3Var) {
        throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
    }

    @Override // com.explorestack.protobuf.h3
    public final Object b(d3 d3Var, int i2) {
        throw new UnsupportedOperationException("getRepeatedField() called on a singular field.");
    }

    @Override // com.explorestack.protobuf.h3
    public final void c(d3 d3Var, Object obj) {
        throw new UnsupportedOperationException("addRepeatedField() called on a singular field.");
    }

    @Override // com.explorestack.protobuf.h3
    public final Object d(int i2, GeneratedMessageV3 generatedMessageV3) {
        throw new UnsupportedOperationException("getRepeatedField() called on a singular field.");
    }

    @Override // com.explorestack.protobuf.h3
    public final boolean e(GeneratedMessageV3 generatedMessageV3) {
        boolean z = this.d;
        p3 p3Var = this.e;
        if (z) {
            return ((Boolean) GeneratedMessageV3.invokeOrDie(p3Var.d, generatedMessageV3, new Object[0])).booleanValue();
        }
        boolean z2 = this.c;
        Descriptors.FieldDescriptor fieldDescriptor = this.b;
        if (z2) {
            return ((u35) GeneratedMessageV3.invokeOrDie(p3Var.g, generatedMessageV3, new Object[0])).getNumber() == fieldDescriptor.getNumber();
        }
        return !k(generatedMessageV3).equals(fieldDescriptor.getDefaultValue());
    }

    @Override // com.explorestack.protobuf.h3
    public final boolean f(d3 d3Var) {
        boolean z = this.d;
        p3 p3Var = this.e;
        if (z) {
            return ((Boolean) GeneratedMessageV3.invokeOrDie(p3Var.e, d3Var, new Object[0])).booleanValue();
        }
        boolean z2 = this.c;
        Descriptors.FieldDescriptor fieldDescriptor = this.b;
        if (z2) {
            return ((u35) GeneratedMessageV3.invokeOrDie(p3Var.f873h, d3Var, new Object[0])).getNumber() == fieldDescriptor.getNumber();
        }
        return !p(d3Var).equals(fieldDescriptor.getDefaultValue());
    }

    @Override // com.explorestack.protobuf.h3
    public final int g(GeneratedMessageV3 generatedMessageV3) {
        throw new UnsupportedOperationException("getRepeatedFieldSize() called on a singular field.");
    }

    @Override // com.explorestack.protobuf.h3
    public final void h(d3 d3Var) {
        GeneratedMessageV3.invokeOrDie(this.e.f, d3Var, new Object[0]);
    }

    @Override // com.explorestack.protobuf.h3
    public final Message.Builder i(d3 d3Var, int i2) {
        throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
    }

    @Override // com.explorestack.protobuf.h3
    public void j(d3 d3Var, Object obj) {
        GeneratedMessageV3.invokeOrDie(this.e.c, d3Var, obj);
    }

    @Override // com.explorestack.protobuf.h3
    public Object k(GeneratedMessageV3 generatedMessageV3) {
        return GeneratedMessageV3.invokeOrDie(this.e.a, generatedMessageV3, new Object[0]);
    }

    @Override // com.explorestack.protobuf.h3
    public Object l(GeneratedMessageV3 generatedMessageV3) {
        return k(generatedMessageV3);
    }

    @Override // com.explorestack.protobuf.h3
    public final void m(d3 d3Var, int i2, Object obj) {
        throw new UnsupportedOperationException("setRepeatedField() called on a singular field.");
    }

    @Override // com.explorestack.protobuf.h3
    public Message.Builder n() {
        throw new UnsupportedOperationException("newBuilderForField() called on a non-Message type.");
    }

    @Override // com.explorestack.protobuf.h3
    public final int o(d3 d3Var) {
        throw new UnsupportedOperationException("getRepeatedFieldSize() called on a singular field.");
    }

    @Override // com.explorestack.protobuf.h3
    public Object p(d3 d3Var) {
        return GeneratedMessageV3.invokeOrDie(this.e.b, d3Var, new Object[0]);
    }
}
