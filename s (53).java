package com.explorestack.protobuf;

import defpackage.lf2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class s extends d3 implements lf2 {
    public int a;
    public int b;
    public int c;
    public DescriptorProtos$ExtensionRangeOptions d;
    public y4 e;

    public s() {
        super(null);
        f();
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final Message build() {
        DescriptorProtos$DescriptorProto.ExtensionRange extensionRangeBuildPartial = buildPartial();
        if (extensionRangeBuildPartial.isInitialized()) {
            return extensionRangeBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) extensionRangeBuildPartial);
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final DescriptorProtos$DescriptorProto.ExtensionRange buildPartial() {
        int i2;
        DescriptorProtos$DescriptorProto.ExtensionRange extensionRange = new DescriptorProtos$DescriptorProto.ExtensionRange(this);
        int i3 = this.a;
        if ((i3 & 1) != 0) {
            extensionRange.start_ = this.b;
            i2 = 1;
        } else {
            i2 = 0;
        }
        if ((i3 & 2) != 0) {
            extensionRange.end_ = this.c;
            i2 |= 2;
        }
        if ((i3 & 4) != 0) {
            y4 y4Var = this.e;
            if (y4Var == null) {
                extensionRange.options_ = this.d;
            } else {
                extensionRange.options_ = (DescriptorProtos$ExtensionRangeOptions) y4Var.a();
            }
            i2 |= 4;
        }
        extensionRange.bitField0_ = i2;
        onBuilt();
        return extensionRange;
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
        return (s) mo379clone();
    }

    public final void e() {
        clear();
        this.b = 0;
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
        DescriptorProtos$ExtensionRangeOptions defaultInstance;
        if (GeneratedMessageV3.alwaysUseFieldBuilders && (y4Var = this.e) == null) {
            if (y4Var == null) {
                defaultInstance = this.d;
                if (defaultInstance == null) {
                    defaultInstance = DescriptorProtos$ExtensionRangeOptions.getDefaultInstance();
                }
            } else {
                defaultInstance = (DescriptorProtos$ExtensionRangeOptions) y4Var.d();
            }
            this.e = new y4(defaultInstance, getParentForChildren(), isClean());
            this.d = null;
        }
    }

    public final void g(DescriptorProtos$DescriptorProto.ExtensionRange extensionRange) {
        DescriptorProtos$ExtensionRangeOptions descriptorProtos$ExtensionRangeOptions;
        if (extensionRange == DescriptorProtos$DescriptorProto.ExtensionRange.getDefaultInstance()) {
            return;
        }
        if (extensionRange.hasStart()) {
            int start = extensionRange.getStart();
            this.a |= 1;
            this.b = start;
            onChanged();
        }
        if (extensionRange.hasEnd()) {
            int end = extensionRange.getEnd();
            this.a |= 2;
            this.c = end;
            onChanged();
        }
        if (extensionRange.hasOptions()) {
            DescriptorProtos$ExtensionRangeOptions options = extensionRange.getOptions();
            y4 y4Var = this.e;
            if (y4Var == null) {
                if ((this.a & 4) == 0 || (descriptorProtos$ExtensionRangeOptions = this.d) == null || descriptorProtos$ExtensionRangeOptions == DescriptorProtos$ExtensionRangeOptions.getDefaultInstance()) {
                    this.d = options;
                } else {
                    d0 d0VarNewBuilder = DescriptorProtos$ExtensionRangeOptions.newBuilder(this.d);
                    d0VarNewBuilder.q(options);
                    this.d = d0VarNewBuilder.buildPartial();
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
        return DescriptorProtos$DescriptorProto.ExtensionRange.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return m1.g;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    public final void h(j jVar, a2 a2Var) throws Throwable {
        DescriptorProtos$DescriptorProto.ExtensionRange extensionRange = null;
        try {
            try {
                DescriptorProtos$DescriptorProto.ExtensionRange extensionRange2 = (DescriptorProtos$DescriptorProto.ExtensionRange) DescriptorProtos$DescriptorProto.ExtensionRange.PARSER.parsePartialFrom(jVar, a2Var);
                if (extensionRange2 != null) {
                    g(extensionRange2);
                }
            } catch (InvalidProtocolBufferException e) {
                DescriptorProtos$DescriptorProto.ExtensionRange extensionRange3 = (DescriptorProtos$DescriptorProto.ExtensionRange) e.getUnfinishedMessage();
                try {
                    throw e.unwrapIOException();
                } catch (Throwable th) {
                    th = th;
                    extensionRange = extensionRange3;
                    if (extensionRange != null) {
                        g(extensionRange);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (extensionRange != null) {
                g(extensionRange);
            }
            throw th;
        }
    }

    @Override // com.explorestack.protobuf.d3
    public final t3 internalGetFieldAccessorTable() {
        t3 t3Var = m1.f867h;
        t3Var.c(DescriptorProtos$DescriptorProto.ExtensionRange.class, s.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        DescriptorProtos$ExtensionRangeOptions defaultInstance;
        if ((this.a & 4) == 0) {
            return true;
        }
        y4 y4Var = this.e;
        if (y4Var == null) {
            defaultInstance = this.d;
            if (defaultInstance == null) {
                defaultInstance = DescriptorProtos$ExtensionRangeOptions.getDefaultInstance();
            }
        } else {
            defaultInstance = (DescriptorProtos$ExtensionRangeOptions) y4Var.d();
        }
        return defaultInstance.isInitialized();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeFrom(Message message) {
        if (message instanceof DescriptorProtos$DescriptorProto.ExtensionRange) {
            g((DescriptorProtos$DescriptorProto.ExtensionRange) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeUnknownFields(k5 k5Var) {
        return (s) mergeUnknownFields(k5Var);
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
        return DescriptorProtos$DescriptorProto.ExtensionRange.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final a mo379clone() {
        return (s) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeUnknownFields(k5 k5Var) {
        return (s) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final Message.Builder mo379clone() {
        return (s) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final MessageLite.Builder mo379clone() {
        return (s) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    /* JADX INFO: renamed from: clone */
    public final Object mo379clone() {
        return (s) mo379clone();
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
        DescriptorProtos$DescriptorProto.ExtensionRange extensionRangeBuildPartial = buildPartial();
        if (extensionRangeBuildPartial.isInitialized()) {
            return extensionRangeBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) extensionRangeBuildPartial);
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
        if (message instanceof DescriptorProtos$DescriptorProto.ExtensionRange) {
            g((DescriptorProtos$DescriptorProto.ExtensionRange) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }
}
