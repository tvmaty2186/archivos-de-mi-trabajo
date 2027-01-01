package com.explorestack.protobuf;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class m3 implements h3 {
    public final Class a;
    public final l3 b;

    public m3(Class cls, String str, Class cls2) {
        l3 l3Var = new l3(cls, str, cls2);
        this.a = l3Var.c.getReturnType();
        this.b = l3Var;
    }

    @Override // com.explorestack.protobuf.h3
    public final Message.Builder a(d3 d3Var) {
        throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
    }

    @Override // com.explorestack.protobuf.h3
    public Object b(d3 d3Var, int i2) {
        return GeneratedMessageV3.invokeOrDie(this.b.d, d3Var, Integer.valueOf(i2));
    }

    @Override // com.explorestack.protobuf.h3
    public void c(d3 d3Var, Object obj) {
        GeneratedMessageV3.invokeOrDie(this.b.f, d3Var, obj);
    }

    @Override // com.explorestack.protobuf.h3
    public Object d(int i2, GeneratedMessageV3 generatedMessageV3) {
        return GeneratedMessageV3.invokeOrDie(this.b.c, generatedMessageV3, Integer.valueOf(i2));
    }

    @Override // com.explorestack.protobuf.h3
    public final boolean e(GeneratedMessageV3 generatedMessageV3) {
        throw new UnsupportedOperationException("hasField() called on a repeated field.");
    }

    @Override // com.explorestack.protobuf.h3
    public final boolean f(d3 d3Var) {
        throw new UnsupportedOperationException("hasField() called on a repeated field.");
    }

    @Override // com.explorestack.protobuf.h3
    public final int g(GeneratedMessageV3 generatedMessageV3) {
        return ((Integer) GeneratedMessageV3.invokeOrDie(this.b.g, generatedMessageV3, new Object[0])).intValue();
    }

    @Override // com.explorestack.protobuf.h3
    public final void h(d3 d3Var) {
        GeneratedMessageV3.invokeOrDie(this.b.f862i, d3Var, new Object[0]);
    }

    @Override // com.explorestack.protobuf.h3
    public Message.Builder i(d3 d3Var, int i2) {
        throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
    }

    @Override // com.explorestack.protobuf.h3
    public final void j(d3 d3Var, Object obj) {
        h(d3Var);
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            c(d3Var, it.next());
        }
    }

    @Override // com.explorestack.protobuf.h3
    public Object k(GeneratedMessageV3 generatedMessageV3) {
        return GeneratedMessageV3.invokeOrDie(this.b.a, generatedMessageV3, new Object[0]);
    }

    @Override // com.explorestack.protobuf.h3
    public final Object l(GeneratedMessageV3 generatedMessageV3) {
        return k(generatedMessageV3);
    }

    @Override // com.explorestack.protobuf.h3
    public void m(d3 d3Var, int i2, Object obj) {
        GeneratedMessageV3.invokeOrDie(this.b.e, d3Var, Integer.valueOf(i2), obj);
    }

    @Override // com.explorestack.protobuf.h3
    public Message.Builder n() {
        throw new UnsupportedOperationException("newBuilderForField() called on a non-Message type.");
    }

    @Override // com.explorestack.protobuf.h3
    public final int o(d3 d3Var) {
        return ((Integer) GeneratedMessageV3.invokeOrDie(this.b.f861h, d3Var, new Object[0])).intValue();
    }

    @Override // com.explorestack.protobuf.h3
    public Object p(d3 d3Var) {
        return GeneratedMessageV3.invokeOrDie(this.b.b, d3Var, new Object[0]);
    }
}
