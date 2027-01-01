package com.explorestack.protobuf;

import defpackage.b45;
import defpackage.fg2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class s0 extends d3 implements fg2 {
    public int a;
    public b45 b;
    public Object c;
    public int d;
    public int e;

    public s0() {
        super(null);
        this.b = GeneratedMessageV3.emptyIntList();
        this.c = "";
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final Message build() {
        DescriptorProtos$GeneratedCodeInfo.Annotation annotationBuildPartial = buildPartial();
        if (annotationBuildPartial.isInitialized()) {
            return annotationBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) annotationBuildPartial);
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final DescriptorProtos$GeneratedCodeInfo.Annotation buildPartial() {
        DescriptorProtos$GeneratedCodeInfo.Annotation annotation = new DescriptorProtos$GeneratedCodeInfo.Annotation(this);
        int i2 = this.a;
        if ((i2 & 1) != 0) {
            ((defpackage.n2) this.b).a = false;
            this.a = i2 & (-2);
        }
        annotation.path_ = this.b;
        int i3 = (i2 & 2) != 0 ? 1 : 0;
        annotation.sourceFile_ = this.c;
        if ((i2 & 4) != 0) {
            annotation.begin_ = this.d;
            i3 |= 2;
        }
        if ((i2 & 8) != 0) {
            annotation.end_ = this.e;
            i3 |= 4;
        }
        annotation.bitField0_ = i3;
        onBuilt();
        return annotation;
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
        return (s0) mo379clone();
    }

    public final void e() {
        clear();
        this.b = GeneratedMessageV3.emptyIntList();
        int i2 = this.a;
        this.c = "";
        this.d = 0;
        this.e = 0;
        this.a = i2 & (-16);
    }

    public final void f(DescriptorProtos$GeneratedCodeInfo.Annotation annotation) {
        if (annotation == DescriptorProtos$GeneratedCodeInfo.Annotation.getDefaultInstance()) {
            return;
        }
        if (!annotation.path_.isEmpty()) {
            if (this.b.isEmpty()) {
                this.b = annotation.path_;
                this.a &= -2;
            } else {
                if ((this.a & 1) == 0) {
                    this.b = GeneratedMessageV3.mutableCopy(this.b);
                    this.a |= 1;
                }
                this.b.addAll(annotation.path_);
            }
            onChanged();
        }
        if (annotation.hasSourceFile()) {
            this.a |= 2;
            this.c = annotation.sourceFile_;
            onChanged();
        }
        if (annotation.hasBegin()) {
            int begin = annotation.getBegin();
            this.a |= 4;
            this.d = begin;
            onChanged();
        }
        if (annotation.hasEnd()) {
            int end = annotation.getEnd();
            this.a |= 8;
            this.e = end;
            onChanged();
        }
        onChanged();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    public final void g(j jVar, a2 a2Var) throws Throwable {
        DescriptorProtos$GeneratedCodeInfo.Annotation annotation = null;
        try {
            try {
                DescriptorProtos$GeneratedCodeInfo.Annotation annotation2 = (DescriptorProtos$GeneratedCodeInfo.Annotation) DescriptorProtos$GeneratedCodeInfo.Annotation.PARSER.parsePartialFrom(jVar, a2Var);
                if (annotation2 != null) {
                    f(annotation2);
                }
            } catch (InvalidProtocolBufferException e) {
                DescriptorProtos$GeneratedCodeInfo.Annotation annotation3 = (DescriptorProtos$GeneratedCodeInfo.Annotation) e.getUnfinishedMessage();
                try {
                    throw e.unwrapIOException();
                } catch (Throwable th) {
                    th = th;
                    annotation = annotation3;
                    if (annotation != null) {
                        f(annotation);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (annotation != null) {
                f(annotation);
            }
            throw th;
        }
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final Message mo387getDefaultInstanceForType() {
        return DescriptorProtos$GeneratedCodeInfo.Annotation.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return m1.a0;
    }

    @Override // com.explorestack.protobuf.d3
    public final t3 internalGetFieldAccessorTable() {
        t3 t3Var = m1.b0;
        t3Var.c(DescriptorProtos$GeneratedCodeInfo.Annotation.class, s0.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeFrom(Message message) {
        if (message instanceof DescriptorProtos$GeneratedCodeInfo.Annotation) {
            f((DescriptorProtos$GeneratedCodeInfo.Annotation) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeUnknownFields(k5 k5Var) {
        return (s0) mergeUnknownFields(k5Var);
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
        return DescriptorProtos$GeneratedCodeInfo.Annotation.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final a mo379clone() {
        return (s0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeUnknownFields(k5 k5Var) {
        return (s0) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final Message.Builder mo379clone() {
        return (s0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final MessageLite.Builder mo379clone() {
        return (s0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    /* JADX INFO: renamed from: clone */
    public final Object mo379clone() {
        return (s0) mo379clone();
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
        DescriptorProtos$GeneratedCodeInfo.Annotation annotationBuildPartial = buildPartial();
        if (annotationBuildPartial.isInitialized()) {
            return annotationBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) annotationBuildPartial);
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
        if (message instanceof DescriptorProtos$GeneratedCodeInfo.Annotation) {
            f((DescriptorProtos$GeneratedCodeInfo.Annotation) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }
}
