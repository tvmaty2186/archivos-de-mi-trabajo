package com.explorestack.protobuf;

import defpackage.j2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class f4 implements h4 {
    public final Message.Builder a;

    public f4(Message.Builder builder) {
        this.a = builder;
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
        this.a.addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.explorestack.protobuf.h4
    public final h4 b(Descriptors.FieldDescriptor fieldDescriptor, r1 r1Var) {
        Message message;
        Message.Builder builder = this.a;
        Message.Builder builderNewBuilderForType = r1Var != null ? r1Var.newBuilderForType() : builder.newBuilderForField(fieldDescriptor);
        if (!fieldDescriptor.isRepeated() && (message = (Message) builder.getField(fieldDescriptor)) != null) {
            builderNewBuilderForType.mergeFrom(message);
        }
        return new f4(builderNewBuilderForType);
    }

    @Override // com.explorestack.protobuf.h4
    public final Message c(j jVar, a2 a2Var, Descriptors.FieldDescriptor fieldDescriptor) {
        Message message;
        Message.Builder builder = this.a;
        Message.Builder builderNewBuilderForField = builder.newBuilderForField(fieldDescriptor);
        if (!fieldDescriptor.isRepeated() && (message = (Message) builder.getField(fieldDescriptor)) != null) {
            builderNewBuilderForField.mergeFrom(message);
        }
        jVar.s(fieldDescriptor.getNumber(), builderNewBuilderForField, a2Var);
        return builderNewBuilderForField.buildPartial();
    }

    @Override // com.explorestack.protobuf.h4
    public final MessageReflection$MergeTarget$ContainerType d() {
        return MessageReflection$MergeTarget$ContainerType.MESSAGE;
    }

    @Override // com.explorestack.protobuf.h4
    public final Message e(j jVar, a2 a2Var, Descriptors.FieldDescriptor fieldDescriptor) {
        Message message;
        Message.Builder builder = this.a;
        Message.Builder builderNewBuilderForField = builder.newBuilderForField(fieldDescriptor);
        if (!fieldDescriptor.isRepeated() && (message = (Message) builder.getField(fieldDescriptor)) != null) {
            builderNewBuilderForField.mergeFrom(message);
        }
        jVar.w(builderNewBuilderForField, a2Var);
        return builderNewBuilderForField.buildPartial();
    }

    @Override // com.explorestack.protobuf.h4
    public final Object f() {
        return this.a.buildPartial();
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
        return this.a.getDescriptorForType();
    }

    @Override // com.explorestack.protobuf.h4
    public final Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor) {
        return this.a.getOneofFieldDescriptor(oneofDescriptor);
    }

    @Override // com.explorestack.protobuf.h4
    public final WireFormat$Utf8Validation h(Descriptors.FieldDescriptor fieldDescriptor) {
        if (fieldDescriptor.needsUtf8Check()) {
            return WireFormat$Utf8Validation.STRICT;
        }
        fieldDescriptor.isRepeated();
        return WireFormat$Utf8Validation.LOOSE;
    }

    @Override // com.explorestack.protobuf.h4
    public final boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
        return this.a.hasField(fieldDescriptor);
    }

    @Override // com.explorestack.protobuf.h4
    public final boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        return this.a.hasOneof(oneofDescriptor);
    }

    @Override // com.explorestack.protobuf.h4
    public final h4 setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        this.a.setField(fieldDescriptor, obj);
        return this;
    }
}
