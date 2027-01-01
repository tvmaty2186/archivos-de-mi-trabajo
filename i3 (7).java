package com.explorestack.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class i3 implements h3 {
    public final Descriptors.FieldDescriptor a;
    public final b4 b;

    public i3(Descriptors.FieldDescriptor fieldDescriptor, Class cls) {
        this.a = fieldDescriptor;
        this.b = (b4) ((GeneratedMessageV3) GeneratedMessageV3.invokeOrDie(GeneratedMessageV3.getMethodOrDie(cls, "getDefaultInstance", new Class[0]), null, new Object[0])).internalGetMapField(fieldDescriptor.getNumber()).e.b;
    }

    @Override // com.explorestack.protobuf.h3
    public final Message.Builder a(d3 d3Var) {
        throw new UnsupportedOperationException("Nested builder not supported for map fields.");
    }

    @Override // com.explorestack.protobuf.h3
    public final Object b(d3 d3Var, int i2) {
        return d3Var.internalGetMapField(this.a.getNumber()).g().get(i2);
    }

    @Override // com.explorestack.protobuf.h3
    public final void c(d3 d3Var, Object obj) {
        List listI = d3Var.internalGetMutableMapField(this.a.getNumber()).i();
        Message messageBuild = (Message) obj;
        if (messageBuild == null) {
            messageBuild = null;
        } else {
            b4 b4Var = this.b;
            if (!b4Var.getClass().isInstance(messageBuild)) {
                messageBuild = new y3(b4Var.c, b4Var.a, b4Var.b, true, true).mergeFrom(messageBuild).build();
            }
        }
        ((ArrayList) listI).add(messageBuild);
    }

    @Override // com.explorestack.protobuf.h3
    public final Object d(int i2, GeneratedMessageV3 generatedMessageV3) {
        return generatedMessageV3.internalGetMapField(this.a.getNumber()).g().get(i2);
    }

    @Override // com.explorestack.protobuf.h3
    public final boolean e(GeneratedMessageV3 generatedMessageV3) {
        throw new UnsupportedOperationException("hasField() is not supported for repeated fields.");
    }

    @Override // com.explorestack.protobuf.h3
    public final boolean f(d3 d3Var) {
        throw new UnsupportedOperationException("hasField() is not supported for repeated fields.");
    }

    @Override // com.explorestack.protobuf.h3
    public final int g(GeneratedMessageV3 generatedMessageV3) {
        return generatedMessageV3.internalGetMapField(this.a.getNumber()).g().size();
    }

    @Override // com.explorestack.protobuf.h3
    public final void h(d3 d3Var) {
        ((ArrayList) d3Var.internalGetMutableMapField(this.a.getNumber()).i()).clear();
    }

    @Override // com.explorestack.protobuf.h3
    public final Message.Builder i(d3 d3Var, int i2) {
        throw new UnsupportedOperationException("Nested builder not supported for map fields.");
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
    public final Object k(GeneratedMessageV3 generatedMessageV3) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < g(generatedMessageV3); i2++) {
            arrayList.add(d(i2, generatedMessageV3));
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override // com.explorestack.protobuf.h3
    public final Object l(GeneratedMessageV3 generatedMessageV3) {
        return k(generatedMessageV3);
    }

    @Override // com.explorestack.protobuf.h3
    public final void m(d3 d3Var, int i2, Object obj) {
        List listI = d3Var.internalGetMutableMapField(this.a.getNumber()).i();
        Message messageBuild = (Message) obj;
        if (messageBuild == null) {
            messageBuild = null;
        } else {
            b4 b4Var = this.b;
            if (!b4Var.getClass().isInstance(messageBuild)) {
                messageBuild = new y3(b4Var.c, b4Var.a, b4Var.b, true, true).mergeFrom(messageBuild).build();
            }
        }
        ((ArrayList) listI).set(i2, messageBuild);
    }

    @Override // com.explorestack.protobuf.h3
    public final Message.Builder n() {
        return this.b.newBuilderForType();
    }

    @Override // com.explorestack.protobuf.h3
    public final int o(d3 d3Var) {
        return d3Var.internalGetMapField(this.a.getNumber()).g().size();
    }

    @Override // com.explorestack.protobuf.h3
    public final Object p(d3 d3Var) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < o(d3Var); i2++) {
            arrayList.add(b(d3Var, i2));
        }
        return Collections.unmodifiableList(arrayList);
    }
}
