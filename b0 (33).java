package com.explorestack.protobuf;

import defpackage.tf2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 extends d3 implements tf2 {
    public int a;
    public Object b;
    public int c;
    public DescriptorProtos$EnumValueOptions d;
    public y4 e;

    public b0() {
        super(null);
        this.b = "";
        f();
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final Message build() {
        DescriptorProtos$EnumValueDescriptorProto descriptorProtos$EnumValueDescriptorProtoBuildPartial = buildPartial();
        if (descriptorProtos$EnumValueDescriptorProtoBuildPartial.isInitialized()) {
            return descriptorProtos$EnumValueDescriptorProtoBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) descriptorProtos$EnumValueDescriptorProtoBuildPartial);
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final DescriptorProtos$EnumValueDescriptorProto buildPartial() {
        DescriptorProtos$EnumValueDescriptorProto descriptorProtos$EnumValueDescriptorProto = new DescriptorProtos$EnumValueDescriptorProto(this);
        int i2 = this.a;
        int i3 = (i2 & 1) != 0 ? 1 : 0;
        descriptorProtos$EnumValueDescriptorProto.name_ = this.b;
        if ((i2 & 2) != 0) {
            descriptorProtos$EnumValueDescriptorProto.number_ = this.c;
            i3 |= 2;
        }
        if ((i2 & 4) != 0) {
            y4 y4Var = this.e;
            if (y4Var == null) {
                descriptorProtos$EnumValueDescriptorProto.options_ = this.d;
            } else {
                descriptorProtos$EnumValueDescriptorProto.options_ = (DescriptorProtos$EnumValueOptions) y4Var.a();
            }
            i3 |= 4;
        }
        descriptorProtos$EnumValueDescriptorProto.bitField0_ = i3;
        onBuilt();
        return descriptorProtos$EnumValueDescriptorProto;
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
        return (b0) mo379clone();
    }

    public final void e() {
        clear();
        this.b = "";
        int i2 = this.a;
        this.c = 0;
        this.a = i2 & (-4);
        y4 y4Var = this.e;
        if (y4Var == null) {
            this.d = null;
        } else {
            y4Var.b();
        }
        this.a &= -5;
    }

    public final void f() {
        y4 y4Var;
        DescriptorProtos$EnumValueOptions defaultInstance;
        if (GeneratedMessageV3.alwaysUseFieldBuilders && (y4Var = this.e) == null) {
            if (y4Var == null) {
                defaultInstance = this.d;
                if (defaultInstance == null) {
                    defaultInstance = DescriptorProtos$EnumValueOptions.getDefaultInstance();
                }
            } else {
                defaultInstance = (DescriptorProtos$EnumValueOptions) y4Var.d();
            }
            this.e = new y4(defaultInstance, getParentForChildren(), isClean());
            this.d = null;
        }
    }

    public final void g(DescriptorProtos$EnumValueDescriptorProto descriptorProtos$EnumValueDescriptorProto) {
        DescriptorProtos$EnumValueOptions descriptorProtos$EnumValueOptions;
        if (descriptorProtos$EnumValueDescriptorProto == DescriptorProtos$EnumValueDescriptorProto.getDefaultInstance()) {
            return;
        }
        if (descriptorProtos$EnumValueDescriptorProto.hasName()) {
            this.a |= 1;
            this.b = descriptorProtos$EnumValueDescriptorProto.name_;
            onChanged();
        }
        if (descriptorProtos$EnumValueDescriptorProto.hasNumber()) {
            int number = descriptorProtos$EnumValueDescriptorProto.getNumber();
            this.a |= 2;
            this.c = number;
            onChanged();
        }
        if (descriptorProtos$EnumValueDescriptorProto.hasOptions()) {
            DescriptorProtos$EnumValueOptions options = descriptorProtos$EnumValueDescriptorProto.getOptions();
            y4 y4Var = this.e;
            if (y4Var == null) {
                if ((this.a & 4) == 0 || (descriptorProtos$EnumValueOptions = this.d) == null || descriptorProtos$EnumValueOptions == DescriptorProtos$EnumValueOptions.getDefaultInstance()) {
                    this.d = options;
                } else {
                    c0 c0VarNewBuilder = DescriptorProtos$EnumValueOptions.newBuilder(this.d);
                    c0VarNewBuilder.q(options);
                    this.d = c0VarNewBuilder.buildPartial();
                }
                onChanged();
            } else {
                y4Var.f(options);
            }
            this.a |= 4;
        }
        onChanged();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final Message mo387getDefaultInstanceForType() {
        return DescriptorProtos$EnumValueDescriptorProto.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return m1.u;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    public final void h(j jVar, a2 a2Var) throws Throwable {
        DescriptorProtos$EnumValueDescriptorProto descriptorProtos$EnumValueDescriptorProto = null;
        try {
            try {
                DescriptorProtos$EnumValueDescriptorProto descriptorProtos$EnumValueDescriptorProto2 = (DescriptorProtos$EnumValueDescriptorProto) DescriptorProtos$EnumValueDescriptorProto.PARSER.parsePartialFrom(jVar, a2Var);
                if (descriptorProtos$EnumValueDescriptorProto2 != null) {
                    g(descriptorProtos$EnumValueDescriptorProto2);
                }
            } catch (InvalidProtocolBufferException e) {
                DescriptorProtos$EnumValueDescriptorProto descriptorProtos$EnumValueDescriptorProto3 = (DescriptorProtos$EnumValueDescriptorProto) e.getUnfinishedMessage();
                try {
                    throw e.unwrapIOException();
                } catch (Throwable th) {
                    th = th;
                    descriptorProtos$EnumValueDescriptorProto = descriptorProtos$EnumValueDescriptorProto3;
                    if (descriptorProtos$EnumValueDescriptorProto != null) {
                        g(descriptorProtos$EnumValueDescriptorProto);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (descriptorProtos$EnumValueDescriptorProto != null) {
                g(descriptorProtos$EnumValueDescriptorProto);
            }
            throw th;
        }
    }

    @Override // com.explorestack.protobuf.d3
    public final t3 internalGetFieldAccessorTable() {
        t3 t3Var = m1.v;
        t3Var.c(DescriptorProtos$EnumValueDescriptorProto.class, b0.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        DescriptorProtos$EnumValueOptions defaultInstance;
        if ((this.a & 4) == 0) {
            return true;
        }
        y4 y4Var = this.e;
        if (y4Var == null) {
            defaultInstance = this.d;
            if (defaultInstance == null) {
                defaultInstance = DescriptorProtos$EnumValueOptions.getDefaultInstance();
            }
        } else {
            defaultInstance = (DescriptorProtos$EnumValueOptions) y4Var.d();
        }
        return defaultInstance.isInitialized();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeFrom(Message message) {
        if (message instanceof DescriptorProtos$EnumValueDescriptorProto) {
            g((DescriptorProtos$EnumValueDescriptorProto) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeUnknownFields(k5 k5Var) {
        return (b0) mergeUnknownFields(k5Var);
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
        return DescriptorProtos$EnumValueDescriptorProto.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final a mo379clone() {
        return (b0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeUnknownFields(k5 k5Var) {
        return (b0) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final Message.Builder mo379clone() {
        return (b0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final MessageLite.Builder mo379clone() {
        return (b0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    /* JADX INFO: renamed from: clone */
    public final Object mo379clone() {
        return (b0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ a mergeFrom(j jVar, a2 a2Var) throws Throwable {
        h(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ Message.Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
        h(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final MessageLite build() {
        DescriptorProtos$EnumValueDescriptorProto descriptorProtos$EnumValueDescriptorProtoBuildPartial = buildPartial();
        if (descriptorProtos$EnumValueDescriptorProtoBuildPartial.isInitialized()) {
            return descriptorProtos$EnumValueDescriptorProtoBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) descriptorProtos$EnumValueDescriptorProtoBuildPartial);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ MessageLite.Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
        h(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ AbstractMessage.Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
        h(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeFrom(Message message) {
        if (message instanceof DescriptorProtos$EnumValueDescriptorProto) {
            g((DescriptorProtos$EnumValueDescriptorProto) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }
}
