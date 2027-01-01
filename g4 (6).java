package com.explorestack.protobuf;

import defpackage.j2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class g4 implements h4 {
    public final l2 a;

    public g4(l2 l2Var) {
        this.a = l2Var;
    }

    @Override // com.explorestack.protobuf.h4
    public final void a(z1 z1Var, Descriptors.Descriptor descriptor, int i2) {
        if (z1Var.f.get(new x1(descriptor, i2)) == null) {
            return;
        }
        j2b.c();
    }

    @Override // com.explorestack.protobuf.h4
    public final h4 addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        this.a.a(fieldDescriptor, obj);
        return this;
    }

    @Override // com.explorestack.protobuf.h4
    public final h4 b(Descriptors.FieldDescriptor fieldDescriptor, r1 r1Var) {
        throw new UnsupportedOperationException("newMergeTargetForField() called on FieldSet object");
    }

    @Override // com.explorestack.protobuf.h4
    public final Message c(j jVar, a2 a2Var, Descriptors.FieldDescriptor fieldDescriptor) {
        throw null;
    }

    @Override // com.explorestack.protobuf.h4
    public final MessageReflection$MergeTarget$ContainerType d() {
        return MessageReflection$MergeTarget$ContainerType.EXTENSION_SET;
    }

    @Override // com.explorestack.protobuf.h4
    public final Message e(j jVar, a2 a2Var, Descriptors.FieldDescriptor fieldDescriptor) {
        throw null;
    }

    @Override // com.explorestack.protobuf.h4
    public final Object f() {
        throw new UnsupportedOperationException("finish() called on FieldSet object");
    }

    @Override // com.explorestack.protobuf.h4
    public final void g(z1 z1Var, String str) {
        if (z1Var.d.get(str) == null) {
            return;
        }
        j2b.c();
    }

    @Override // com.explorestack.protobuf.h4
    public final Descriptors.Descriptor getDescriptorForType() {
        throw new UnsupportedOperationException("getDescriptorForType() called on FieldSet object");
    }

    @Override // com.explorestack.protobuf.h4
    public final Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor) {
        return null;
    }

    @Override // com.explorestack.protobuf.h4
    public final WireFormat$Utf8Validation h(Descriptors.FieldDescriptor fieldDescriptor) {
        return fieldDescriptor.needsUtf8Check() ? WireFormat$Utf8Validation.STRICT : WireFormat$Utf8Validation.LOOSE;
    }

    @Override // com.explorestack.protobuf.h4
    public final boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
        return this.a.q(fieldDescriptor);
    }

    @Override // com.explorestack.protobuf.h4
    public final boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        return false;
    }

    @Override // com.explorestack.protobuf.h4
    public final h4 setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        this.a.y(fieldDescriptor, obj);
        return this;
    }
}
