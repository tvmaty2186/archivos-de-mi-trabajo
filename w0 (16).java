package com.explorestack.protobuf;

import defpackage.jg2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class w0 extends d3 implements jg2 {
    public int a;
    public Object b;
    public Object c;
    public Object d;
    public DescriptorProtos$MethodOptions e;
    public y4 f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f883h;

    public w0() {
        super(null);
        this.b = "";
        this.c = "";
        this.d = "";
        f();
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final Message build() {
        DescriptorProtos$MethodDescriptorProto descriptorProtos$MethodDescriptorProtoBuildPartial = buildPartial();
        if (descriptorProtos$MethodDescriptorProtoBuildPartial.isInitialized()) {
            return descriptorProtos$MethodDescriptorProtoBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) descriptorProtos$MethodDescriptorProtoBuildPartial);
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final DescriptorProtos$MethodDescriptorProto buildPartial() {
        DescriptorProtos$MethodDescriptorProto descriptorProtos$MethodDescriptorProto = new DescriptorProtos$MethodDescriptorProto(this);
        int i2 = this.a;
        int i3 = (i2 & 1) != 0 ? 1 : 0;
        descriptorProtos$MethodDescriptorProto.name_ = this.b;
        if ((i2 & 2) != 0) {
            i3 |= 2;
        }
        descriptorProtos$MethodDescriptorProto.inputType_ = this.c;
        if ((i2 & 4) != 0) {
            i3 |= 4;
        }
        descriptorProtos$MethodDescriptorProto.outputType_ = this.d;
        if ((i2 & 8) != 0) {
            y4 y4Var = this.f;
            if (y4Var == null) {
                descriptorProtos$MethodDescriptorProto.options_ = this.e;
            } else {
                descriptorProtos$MethodDescriptorProto.options_ = (DescriptorProtos$MethodOptions) y4Var.a();
            }
            i3 |= 8;
        }
        if ((i2 & 16) != 0) {
            descriptorProtos$MethodDescriptorProto.clientStreaming_ = this.g;
            i3 |= 16;
        }
        if ((i2 & 32) != 0) {
            descriptorProtos$MethodDescriptorProto.serverStreaming_ = this.f883h;
            i3 |= 32;
        }
        descriptorProtos$MethodDescriptorProto.bitField0_ = i3;
        onBuilt();
        return descriptorProtos$MethodDescriptorProto;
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
        return (w0) mo379clone();
    }

    public final void e() {
        clear();
        this.b = "";
        int i2 = this.a;
        this.c = "";
        this.d = "";
        this.a = i2 & (-8);
        y4 y4Var = this.f;
        if (y4Var == null) {
            this.e = null;
        } else {
            y4Var.b();
        }
        int i3 = this.a;
        this.g = false;
        this.f883h = false;
        this.a = i3 & (-57);
    }

    public final void f() {
        y4 y4Var;
        DescriptorProtos$MethodOptions defaultInstance;
        if (GeneratedMessageV3.alwaysUseFieldBuilders && (y4Var = this.f) == null) {
            if (y4Var == null) {
                defaultInstance = this.e;
                if (defaultInstance == null) {
                    defaultInstance = DescriptorProtos$MethodOptions.getDefaultInstance();
                }
            } else {
                defaultInstance = (DescriptorProtos$MethodOptions) y4Var.d();
            }
            this.f = new y4(defaultInstance, getParentForChildren(), isClean());
            this.e = null;
        }
    }

    public final void g(DescriptorProtos$MethodDescriptorProto descriptorProtos$MethodDescriptorProto) {
        DescriptorProtos$MethodOptions descriptorProtos$MethodOptions;
        if (descriptorProtos$MethodDescriptorProto == DescriptorProtos$MethodDescriptorProto.getDefaultInstance()) {
            return;
        }
        if (descriptorProtos$MethodDescriptorProto.hasName()) {
            this.a |= 1;
            this.b = descriptorProtos$MethodDescriptorProto.name_;
            onChanged();
        }
        if (descriptorProtos$MethodDescriptorProto.hasInputType()) {
            this.a |= 2;
            this.c = descriptorProtos$MethodDescriptorProto.inputType_;
            onChanged();
        }
        if (descriptorProtos$MethodDescriptorProto.hasOutputType()) {
            this.a |= 4;
            this.d = descriptorProtos$MethodDescriptorProto.outputType_;
            onChanged();
        }
        if (descriptorProtos$MethodDescriptorProto.hasOptions()) {
            DescriptorProtos$MethodOptions options = descriptorProtos$MethodDescriptorProto.getOptions();
            y4 y4Var = this.f;
            if (y4Var == null) {
                if ((this.a & 8) == 0 || (descriptorProtos$MethodOptions = this.e) == null || descriptorProtos$MethodOptions == DescriptorProtos$MethodOptions.getDefaultInstance()) {
                    this.e = options;
                } else {
                    x0 x0VarNewBuilder = DescriptorProtos$MethodOptions.newBuilder(this.e);
                    x0VarNewBuilder.q(options);
                    this.e = x0VarNewBuilder.buildPartial();
                }
                onChanged();
            } else {
                y4Var.f(options);
            }
            this.a |= 8;
        }
        if (descriptorProtos$MethodDescriptorProto.hasClientStreaming()) {
            boolean clientStreaming = descriptorProtos$MethodDescriptorProto.getClientStreaming();
            this.a |= 16;
            this.g = clientStreaming;
            onChanged();
        }
        if (descriptorProtos$MethodDescriptorProto.hasServerStreaming()) {
            boolean serverStreaming = descriptorProtos$MethodDescriptorProto.getServerStreaming();
            this.a |= 32;
            this.f883h = serverStreaming;
            onChanged();
        }
        onChanged();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final Message mo387getDefaultInstanceForType() {
        return DescriptorProtos$MethodDescriptorProto.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return m1.y;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    public final void h(j jVar, a2 a2Var) throws Throwable {
        DescriptorProtos$MethodDescriptorProto descriptorProtos$MethodDescriptorProto = null;
        try {
            try {
                DescriptorProtos$MethodDescriptorProto descriptorProtos$MethodDescriptorProto2 = (DescriptorProtos$MethodDescriptorProto) DescriptorProtos$MethodDescriptorProto.PARSER.parsePartialFrom(jVar, a2Var);
                if (descriptorProtos$MethodDescriptorProto2 != null) {
                    g(descriptorProtos$MethodDescriptorProto2);
                }
            } catch (InvalidProtocolBufferException e) {
                DescriptorProtos$MethodDescriptorProto descriptorProtos$MethodDescriptorProto3 = (DescriptorProtos$MethodDescriptorProto) e.getUnfinishedMessage();
                try {
                    throw e.unwrapIOException();
                } catch (Throwable th) {
                    th = th;
                    descriptorProtos$MethodDescriptorProto = descriptorProtos$MethodDescriptorProto3;
                    if (descriptorProtos$MethodDescriptorProto != null) {
                        g(descriptorProtos$MethodDescriptorProto);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (descriptorProtos$MethodDescriptorProto != null) {
                g(descriptorProtos$MethodDescriptorProto);
            }
            throw th;
        }
    }

    @Override // com.explorestack.protobuf.d3
    public final t3 internalGetFieldAccessorTable() {
        t3 t3Var = m1.z;
        t3Var.c(DescriptorProtos$MethodDescriptorProto.class, w0.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        DescriptorProtos$MethodOptions defaultInstance;
        if ((this.a & 8) == 0) {
            return true;
        }
        y4 y4Var = this.f;
        if (y4Var == null) {
            defaultInstance = this.e;
            if (defaultInstance == null) {
                defaultInstance = DescriptorProtos$MethodOptions.getDefaultInstance();
            }
        } else {
            defaultInstance = (DescriptorProtos$MethodOptions) y4Var.d();
        }
        return defaultInstance.isInitialized();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeFrom(Message message) {
        if (message instanceof DescriptorProtos$MethodDescriptorProto) {
            g((DescriptorProtos$MethodDescriptorProto) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeUnknownFields(k5 k5Var) {
        return (w0) mergeUnknownFields(k5Var);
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
        return DescriptorProtos$MethodDescriptorProto.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final a mo379clone() {
        return (w0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeUnknownFields(k5 k5Var) {
        return (w0) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final Message.Builder mo379clone() {
        return (w0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final MessageLite.Builder mo379clone() {
        return (w0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    /* JADX INFO: renamed from: clone */
    public final Object mo379clone() {
        return (w0) mo379clone();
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
        DescriptorProtos$MethodDescriptorProto descriptorProtos$MethodDescriptorProtoBuildPartial = buildPartial();
        if (descriptorProtos$MethodDescriptorProtoBuildPartial.isInitialized()) {
            return descriptorProtos$MethodDescriptorProtoBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) descriptorProtos$MethodDescriptorProtoBuildPartial);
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
        if (message instanceof DescriptorProtos$MethodDescriptorProto) {
            g((DescriptorProtos$MethodDescriptorProto) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }
}
