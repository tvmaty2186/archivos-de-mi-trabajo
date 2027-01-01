package com.explorestack.protobuf;

import defpackage.mg2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class a1 extends d3 implements mg2 {
    public int a;
    public Object b;
    public DescriptorProtos$OneofOptions c;
    public y4 d;

    public a1() {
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
        DescriptorProtos$OneofDescriptorProto descriptorProtos$OneofDescriptorProtoBuildPartial = buildPartial();
        if (descriptorProtos$OneofDescriptorProtoBuildPartial.isInitialized()) {
            return descriptorProtos$OneofDescriptorProtoBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) descriptorProtos$OneofDescriptorProtoBuildPartial);
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final DescriptorProtos$OneofDescriptorProto buildPartial() {
        DescriptorProtos$OneofDescriptorProto descriptorProtos$OneofDescriptorProto = new DescriptorProtos$OneofDescriptorProto(this);
        int i2 = this.a;
        int i3 = (i2 & 1) != 0 ? 1 : 0;
        descriptorProtos$OneofDescriptorProto.name_ = this.b;
        if ((i2 & 2) != 0) {
            y4 y4Var = this.d;
            if (y4Var == null) {
                descriptorProtos$OneofDescriptorProto.options_ = this.c;
            } else {
                descriptorProtos$OneofDescriptorProto.options_ = (DescriptorProtos$OneofOptions) y4Var.a();
            }
            i3 |= 2;
        }
        descriptorProtos$OneofDescriptorProto.bitField0_ = i3;
        onBuilt();
        return descriptorProtos$OneofDescriptorProto;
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
        return (a1) mo379clone();
    }

    public final void e() {
        clear();
        this.b = "";
        this.a &= -2;
        y4 y4Var = this.d;
        if (y4Var == null) {
            this.c = null;
        } else {
            y4Var.b();
        }
        this.a &= -3;
    }

    public final void f() {
        y4 y4Var;
        DescriptorProtos$OneofOptions defaultInstance;
        if (GeneratedMessageV3.alwaysUseFieldBuilders && (y4Var = this.d) == null) {
            if (y4Var == null) {
                defaultInstance = this.c;
                if (defaultInstance == null) {
                    defaultInstance = DescriptorProtos$OneofOptions.getDefaultInstance();
                }
            } else {
                defaultInstance = (DescriptorProtos$OneofOptions) y4Var.d();
            }
            this.d = new y4(defaultInstance, getParentForChildren(), isClean());
            this.c = null;
        }
    }

    public final void g(DescriptorProtos$OneofDescriptorProto descriptorProtos$OneofDescriptorProto) {
        DescriptorProtos$OneofOptions descriptorProtos$OneofOptions;
        if (descriptorProtos$OneofDescriptorProto == DescriptorProtos$OneofDescriptorProto.getDefaultInstance()) {
            return;
        }
        if (descriptorProtos$OneofDescriptorProto.hasName()) {
            this.a |= 1;
            this.b = descriptorProtos$OneofDescriptorProto.name_;
            onChanged();
        }
        if (descriptorProtos$OneofDescriptorProto.hasOptions()) {
            DescriptorProtos$OneofOptions options = descriptorProtos$OneofDescriptorProto.getOptions();
            y4 y4Var = this.d;
            if (y4Var == null) {
                if ((this.a & 2) == 0 || (descriptorProtos$OneofOptions = this.c) == null || descriptorProtos$OneofOptions == DescriptorProtos$OneofOptions.getDefaultInstance()) {
                    this.c = options;
                } else {
                    b1 b1VarNewBuilder = DescriptorProtos$OneofOptions.newBuilder(this.c);
                    b1VarNewBuilder.q(options);
                    this.c = b1VarNewBuilder.buildPartial();
                }
                onChanged();
            } else {
                y4Var.f(options);
            }
            this.a |= 2;
        }
        onChanged();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final Message mo387getDefaultInstanceForType() {
        return DescriptorProtos$OneofDescriptorProto.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return m1.o;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    public final void h(j jVar, a2 a2Var) throws Throwable {
        DescriptorProtos$OneofDescriptorProto descriptorProtos$OneofDescriptorProto = null;
        try {
            try {
                DescriptorProtos$OneofDescriptorProto descriptorProtos$OneofDescriptorProto2 = (DescriptorProtos$OneofDescriptorProto) DescriptorProtos$OneofDescriptorProto.PARSER.parsePartialFrom(jVar, a2Var);
                if (descriptorProtos$OneofDescriptorProto2 != null) {
                    g(descriptorProtos$OneofDescriptorProto2);
                }
            } catch (InvalidProtocolBufferException e) {
                DescriptorProtos$OneofDescriptorProto descriptorProtos$OneofDescriptorProto3 = (DescriptorProtos$OneofDescriptorProto) e.getUnfinishedMessage();
                try {
                    throw e.unwrapIOException();
                } catch (Throwable th) {
                    th = th;
                    descriptorProtos$OneofDescriptorProto = descriptorProtos$OneofDescriptorProto3;
                    if (descriptorProtos$OneofDescriptorProto != null) {
                        g(descriptorProtos$OneofDescriptorProto);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (descriptorProtos$OneofDescriptorProto != null) {
                g(descriptorProtos$OneofDescriptorProto);
            }
            throw th;
        }
    }

    @Override // com.explorestack.protobuf.d3
    public final t3 internalGetFieldAccessorTable() {
        t3 t3Var = m1.p;
        t3Var.c(DescriptorProtos$OneofDescriptorProto.class, a1.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        DescriptorProtos$OneofOptions defaultInstance;
        if ((this.a & 2) == 0) {
            return true;
        }
        y4 y4Var = this.d;
        if (y4Var == null) {
            defaultInstance = this.c;
            if (defaultInstance == null) {
                defaultInstance = DescriptorProtos$OneofOptions.getDefaultInstance();
            }
        } else {
            defaultInstance = (DescriptorProtos$OneofOptions) y4Var.d();
        }
        return defaultInstance.isInitialized();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeFrom(Message message) {
        if (message instanceof DescriptorProtos$OneofDescriptorProto) {
            g((DescriptorProtos$OneofDescriptorProto) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeUnknownFields(k5 k5Var) {
        return (a1) mergeUnknownFields(k5Var);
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
        return DescriptorProtos$OneofDescriptorProto.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final a mo379clone() {
        return (a1) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeUnknownFields(k5 k5Var) {
        return (a1) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final Message.Builder mo379clone() {
        return (a1) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final MessageLite.Builder mo379clone() {
        return (a1) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    /* JADX INFO: renamed from: clone */
    public final Object mo379clone() {
        return (a1) mo379clone();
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
        DescriptorProtos$OneofDescriptorProto descriptorProtos$OneofDescriptorProtoBuildPartial = buildPartial();
        if (descriptorProtos$OneofDescriptorProtoBuildPartial.isInitialized()) {
            return descriptorProtos$OneofDescriptorProtoBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) descriptorProtos$OneofDescriptorProtoBuildPartial);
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
        if (message instanceof DescriptorProtos$OneofDescriptorProto) {
            g((DescriptorProtos$OneofDescriptorProto) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }
}
