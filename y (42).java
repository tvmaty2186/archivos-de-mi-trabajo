package com.explorestack.protobuf;

import defpackage.pf2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class y extends d3 implements pf2 {
    public int a;
    public int b;
    public int c;

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final Message build() {
        DescriptorProtos$EnumDescriptorProto.EnumReservedRange enumReservedRangeBuildPartial = buildPartial();
        if (enumReservedRangeBuildPartial.isInitialized()) {
            return enumReservedRangeBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) enumReservedRangeBuildPartial);
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final DescriptorProtos$EnumDescriptorProto.EnumReservedRange buildPartial() {
        int i2;
        DescriptorProtos$EnumDescriptorProto.EnumReservedRange enumReservedRange = new DescriptorProtos$EnumDescriptorProto.EnumReservedRange(this);
        int i3 = this.a;
        if ((i3 & 1) != 0) {
            enumReservedRange.start_ = this.b;
            i2 = 1;
        } else {
            i2 = 0;
        }
        if ((i3 & 2) != 0) {
            enumReservedRange.end_ = this.c;
            i2 |= 2;
        }
        enumReservedRange.bitField0_ = i2;
        onBuilt();
        return enumReservedRange;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ AbstractMessage.Builder clear() {
        e();
        return this;
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
        clearField(fieldDescriptor);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        clearOneof(oneofDescriptor);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final AbstractMessage.Builder mo379clone() {
        return (y) mo379clone();
    }

    public final void e() {
        clear();
        this.b = 0;
        int i2 = this.a;
        this.c = 0;
        this.a = i2 & (-4);
    }

    public final void f(DescriptorProtos$EnumDescriptorProto.EnumReservedRange enumReservedRange) {
        if (enumReservedRange == DescriptorProtos$EnumDescriptorProto.EnumReservedRange.getDefaultInstance()) {
            return;
        }
        if (enumReservedRange.hasStart()) {
            int start = enumReservedRange.getStart();
            this.a |= 1;
            this.b = start;
            onChanged();
        }
        if (enumReservedRange.hasEnd()) {
            int end = enumReservedRange.getEnd();
            this.a |= 2;
            this.c = end;
            onChanged();
        }
        onChanged();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    public final void g(j jVar, a2 a2Var) throws Throwable {
        DescriptorProtos$EnumDescriptorProto.EnumReservedRange enumReservedRange = null;
        try {
            try {
                DescriptorProtos$EnumDescriptorProto.EnumReservedRange enumReservedRange2 = (DescriptorProtos$EnumDescriptorProto.EnumReservedRange) DescriptorProtos$EnumDescriptorProto.EnumReservedRange.PARSER.parsePartialFrom(jVar, a2Var);
                if (enumReservedRange2 != null) {
                    f(enumReservedRange2);
                }
            } catch (InvalidProtocolBufferException e) {
                DescriptorProtos$EnumDescriptorProto.EnumReservedRange enumReservedRange3 = (DescriptorProtos$EnumDescriptorProto.EnumReservedRange) e.getUnfinishedMessage();
                try {
                    throw e.unwrapIOException();
                } catch (Throwable th) {
                    th = th;
                    enumReservedRange = enumReservedRange3;
                    if (enumReservedRange != null) {
                        f(enumReservedRange);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (enumReservedRange != null) {
                f(enumReservedRange);
            }
            throw th;
        }
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final Message mo387getDefaultInstanceForType() {
        return DescriptorProtos$EnumDescriptorProto.EnumReservedRange.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return m1.s;
    }

    @Override // com.explorestack.protobuf.d3
    public final t3 internalGetFieldAccessorTable() {
        t3 t3Var = m1.t;
        t3Var.c(DescriptorProtos$EnumDescriptorProto.EnumReservedRange.class, y.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeFrom(Message message) {
        if (message instanceof DescriptorProtos$EnumDescriptorProto.EnumReservedRange) {
            f((DescriptorProtos$EnumDescriptorProto.EnumReservedRange) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeUnknownFields(k5 k5Var) {
        return (y) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        setField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
        setRepeatedField(fieldDescriptor, i2, obj);
        return this;
    }

    @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.Message.Builder
    public final d3 setUnknownFields(k5 k5Var) {
        super.setUnknownFields(k5Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ Message.Builder clear() {
        e();
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        clearOneof(oneofDescriptor);
        return this;
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder setUnknownFields(k5 k5Var) {
        super.setUnknownFields(k5Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ MessageLite.Builder clear() {
        e();
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final MessageLite mo387getDefaultInstanceForType() {
        return DescriptorProtos$EnumDescriptorProto.EnumReservedRange.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final a mo379clone() {
        return (y) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeUnknownFields(k5 k5Var) {
        return (y) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final Message.Builder mo379clone() {
        return (y) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final MessageLite.Builder mo379clone() {
        return (y) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    /* JADX INFO: renamed from: clone */
    public final Object mo379clone() {
        return (y) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ a mergeFrom(j jVar, a2 a2Var) throws Throwable {
        g(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ Message.Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
        g(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final MessageLite build() {
        DescriptorProtos$EnumDescriptorProto.EnumReservedRange enumReservedRangeBuildPartial = buildPartial();
        if (enumReservedRangeBuildPartial.isInitialized()) {
            return enumReservedRangeBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) enumReservedRangeBuildPartial);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ MessageLite.Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
        g(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ AbstractMessage.Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
        g(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeFrom(Message message) {
        if (message instanceof DescriptorProtos$EnumDescriptorProto.EnumReservedRange) {
            f((DescriptorProtos$EnumDescriptorProto.EnumReservedRange) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }
}
