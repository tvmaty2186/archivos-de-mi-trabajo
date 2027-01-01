package com.explorestack.protobuf;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class e0 extends d3 implements h0 {
    public int a;
    public Object b;
    public int c;
    public int d;
    public int e;
    public Object f;
    public Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f839h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f840i;
    public Object j;
    public DescriptorProtos$FieldOptions k;
    public y4 l;
    public boolean m;

    public e0() {
        super(null);
        this.b = "";
        this.d = 1;
        this.e = 1;
        this.f = "";
        this.g = "";
        this.f839h = "";
        this.j = "";
        f();
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final Message build() {
        DescriptorProtos$FieldDescriptorProto descriptorProtos$FieldDescriptorProtoBuildPartial = buildPartial();
        if (descriptorProtos$FieldDescriptorProtoBuildPartial.isInitialized()) {
            return descriptorProtos$FieldDescriptorProtoBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) descriptorProtos$FieldDescriptorProtoBuildPartial);
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final DescriptorProtos$FieldDescriptorProto buildPartial() {
        DescriptorProtos$FieldDescriptorProto descriptorProtos$FieldDescriptorProto = new DescriptorProtos$FieldDescriptorProto(this);
        int i2 = this.a;
        int i3 = (i2 & 1) != 0 ? 1 : 0;
        descriptorProtos$FieldDescriptorProto.name_ = this.b;
        if ((i2 & 2) != 0) {
            descriptorProtos$FieldDescriptorProto.number_ = this.c;
            i3 |= 2;
        }
        if ((i2 & 4) != 0) {
            i3 |= 4;
        }
        descriptorProtos$FieldDescriptorProto.label_ = this.d;
        if ((i2 & 8) != 0) {
            i3 |= 8;
        }
        descriptorProtos$FieldDescriptorProto.type_ = this.e;
        if ((i2 & 16) != 0) {
            i3 |= 16;
        }
        descriptorProtos$FieldDescriptorProto.typeName_ = this.f;
        if ((i2 & 32) != 0) {
            i3 |= 32;
        }
        descriptorProtos$FieldDescriptorProto.extendee_ = this.g;
        if ((i2 & 64) != 0) {
            i3 |= 64;
        }
        descriptorProtos$FieldDescriptorProto.defaultValue_ = this.f839h;
        if ((i2 & 128) != 0) {
            descriptorProtos$FieldDescriptorProto.oneofIndex_ = this.f840i;
            i3 |= 128;
        }
        if ((i2 & 256) != 0) {
            i3 |= 256;
        }
        descriptorProtos$FieldDescriptorProto.jsonName_ = this.j;
        if ((i2 & 512) != 0) {
            y4 y4Var = this.l;
            if (y4Var == null) {
                descriptorProtos$FieldDescriptorProto.options_ = this.k;
            } else {
                descriptorProtos$FieldDescriptorProto.options_ = (DescriptorProtos$FieldOptions) y4Var.a();
            }
            i3 |= 512;
        }
        if ((i2 & 1024) != 0) {
            descriptorProtos$FieldDescriptorProto.proto3Optional_ = this.m;
            i3 |= 1024;
        }
        descriptorProtos$FieldDescriptorProto.bitField0_ = i3;
        onBuilt();
        return descriptorProtos$FieldDescriptorProto;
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
        return (e0) mo379clone();
    }

    public final void e() {
        clear();
        this.b = "";
        int i2 = this.a;
        this.c = 0;
        this.d = 1;
        this.e = 1;
        this.f = "";
        this.g = "";
        this.f839h = "";
        this.f840i = 0;
        this.j = "";
        this.a = i2 & (-512);
        y4 y4Var = this.l;
        if (y4Var == null) {
            this.k = null;
        } else {
            y4Var.b();
        }
        int i3 = this.a;
        this.m = false;
        this.a = i3 & (-1537);
    }

    public final void f() {
        y4 y4Var;
        DescriptorProtos$FieldOptions defaultInstance;
        if (GeneratedMessageV3.alwaysUseFieldBuilders && (y4Var = this.l) == null) {
            if (y4Var == null) {
                defaultInstance = this.k;
                if (defaultInstance == null) {
                    defaultInstance = DescriptorProtos$FieldOptions.getDefaultInstance();
                }
            } else {
                defaultInstance = (DescriptorProtos$FieldOptions) y4Var.d();
            }
            this.l = new y4(defaultInstance, getParentForChildren(), isClean());
            this.k = null;
        }
    }

    public final void g(DescriptorProtos$FieldDescriptorProto descriptorProtos$FieldDescriptorProto) {
        DescriptorProtos$FieldOptions descriptorProtos$FieldOptions;
        if (descriptorProtos$FieldDescriptorProto == DescriptorProtos$FieldDescriptorProto.getDefaultInstance()) {
            return;
        }
        if (descriptorProtos$FieldDescriptorProto.hasName()) {
            this.a |= 1;
            this.b = descriptorProtos$FieldDescriptorProto.name_;
            onChanged();
        }
        if (descriptorProtos$FieldDescriptorProto.hasNumber()) {
            int number = descriptorProtos$FieldDescriptorProto.getNumber();
            this.a |= 2;
            this.c = number;
            onChanged();
        }
        if (descriptorProtos$FieldDescriptorProto.hasLabel()) {
            DescriptorProtos$FieldDescriptorProto.Label label = descriptorProtos$FieldDescriptorProto.getLabel();
            label.getClass();
            this.a |= 4;
            this.d = label.getNumber();
            onChanged();
        }
        if (descriptorProtos$FieldDescriptorProto.hasType()) {
            DescriptorProtos$FieldDescriptorProto.Type type = descriptorProtos$FieldDescriptorProto.getType();
            type.getClass();
            this.a |= 8;
            this.e = type.getNumber();
            onChanged();
        }
        if (descriptorProtos$FieldDescriptorProto.hasTypeName()) {
            this.a |= 16;
            this.f = descriptorProtos$FieldDescriptorProto.typeName_;
            onChanged();
        }
        if (descriptorProtos$FieldDescriptorProto.hasExtendee()) {
            this.a |= 32;
            this.g = descriptorProtos$FieldDescriptorProto.extendee_;
            onChanged();
        }
        if (descriptorProtos$FieldDescriptorProto.hasDefaultValue()) {
            this.a |= 64;
            this.f839h = descriptorProtos$FieldDescriptorProto.defaultValue_;
            onChanged();
        }
        if (descriptorProtos$FieldDescriptorProto.hasOneofIndex()) {
            int oneofIndex = descriptorProtos$FieldDescriptorProto.getOneofIndex();
            this.a |= 128;
            this.f840i = oneofIndex;
            onChanged();
        }
        if (descriptorProtos$FieldDescriptorProto.hasJsonName()) {
            this.a |= 256;
            this.j = descriptorProtos$FieldDescriptorProto.jsonName_;
            onChanged();
        }
        if (descriptorProtos$FieldDescriptorProto.hasOptions()) {
            DescriptorProtos$FieldOptions options = descriptorProtos$FieldDescriptorProto.getOptions();
            y4 y4Var = this.l;
            if (y4Var == null) {
                if ((this.a & 512) == 0 || (descriptorProtos$FieldOptions = this.k) == null || descriptorProtos$FieldOptions == DescriptorProtos$FieldOptions.getDefaultInstance()) {
                    this.k = options;
                } else {
                    i0 i0VarNewBuilder = DescriptorProtos$FieldOptions.newBuilder(this.k);
                    i0VarNewBuilder.q(options);
                    this.k = i0VarNewBuilder.buildPartial();
                }
                onChanged();
            } else {
                y4Var.f(options);
            }
            this.a |= 512;
        }
        if (descriptorProtos$FieldDescriptorProto.hasProto3Optional()) {
            boolean proto3Optional = descriptorProtos$FieldDescriptorProto.getProto3Optional();
            this.a |= 1024;
            this.m = proto3Optional;
            onChanged();
        }
        onChanged();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final Message mo387getDefaultInstanceForType() {
        return DescriptorProtos$FieldDescriptorProto.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return m1.m;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    public final void h(j jVar, a2 a2Var) throws Throwable {
        DescriptorProtos$FieldDescriptorProto descriptorProtos$FieldDescriptorProto = null;
        try {
            try {
                DescriptorProtos$FieldDescriptorProto descriptorProtos$FieldDescriptorProto2 = (DescriptorProtos$FieldDescriptorProto) DescriptorProtos$FieldDescriptorProto.PARSER.parsePartialFrom(jVar, a2Var);
                if (descriptorProtos$FieldDescriptorProto2 != null) {
                    g(descriptorProtos$FieldDescriptorProto2);
                }
            } catch (InvalidProtocolBufferException e) {
                DescriptorProtos$FieldDescriptorProto descriptorProtos$FieldDescriptorProto3 = (DescriptorProtos$FieldDescriptorProto) e.getUnfinishedMessage();
                try {
                    throw e.unwrapIOException();
                } catch (Throwable th) {
                    th = th;
                    descriptorProtos$FieldDescriptorProto = descriptorProtos$FieldDescriptorProto3;
                    if (descriptorProtos$FieldDescriptorProto != null) {
                        g(descriptorProtos$FieldDescriptorProto);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (descriptorProtos$FieldDescriptorProto != null) {
                g(descriptorProtos$FieldDescriptorProto);
            }
            throw th;
        }
    }

    @Override // com.explorestack.protobuf.d3
    public final t3 internalGetFieldAccessorTable() {
        t3 t3Var = m1.n;
        t3Var.c(DescriptorProtos$FieldDescriptorProto.class, e0.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        DescriptorProtos$FieldOptions defaultInstance;
        if ((this.a & 512) == 0) {
            return true;
        }
        y4 y4Var = this.l;
        if (y4Var == null) {
            defaultInstance = this.k;
            if (defaultInstance == null) {
                defaultInstance = DescriptorProtos$FieldOptions.getDefaultInstance();
            }
        } else {
            defaultInstance = (DescriptorProtos$FieldOptions) y4Var.d();
        }
        return defaultInstance.isInitialized();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeFrom(Message message) {
        if (message instanceof DescriptorProtos$FieldDescriptorProto) {
            g((DescriptorProtos$FieldDescriptorProto) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeUnknownFields(k5 k5Var) {
        return (e0) mergeUnknownFields(k5Var);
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
        return DescriptorProtos$FieldDescriptorProto.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final a mo379clone() {
        return (e0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeUnknownFields(k5 k5Var) {
        return (e0) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final Message.Builder mo379clone() {
        return (e0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final MessageLite.Builder mo379clone() {
        return (e0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    /* JADX INFO: renamed from: clone */
    public final Object mo379clone() {
        return (e0) mo379clone();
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
        DescriptorProtos$FieldDescriptorProto descriptorProtos$FieldDescriptorProtoBuildPartial = buildPartial();
        if (descriptorProtos$FieldDescriptorProtoBuildPartial.isInitialized()) {
            return descriptorProtos$FieldDescriptorProtoBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) descriptorProtos$FieldDescriptorProtoBuildPartial);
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
        if (message instanceof DescriptorProtos$FieldDescriptorProto) {
            g((DescriptorProtos$FieldDescriptorProto) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }
}
