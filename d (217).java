package com.explorestack.protobuf.compiler;

import com.explorestack.protobuf.AbstractMessage;
import com.explorestack.protobuf.DescriptorProtos$GeneratedCodeInfo;
import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.GeneratedMessageV3;
import com.explorestack.protobuf.InvalidProtocolBufferException;
import com.explorestack.protobuf.Message;
import com.explorestack.protobuf.MessageLite;
import com.explorestack.protobuf.a2;
import com.explorestack.protobuf.d3;
import com.explorestack.protobuf.j;
import com.explorestack.protobuf.k5;
import com.explorestack.protobuf.t0;
import com.explorestack.protobuf.t3;
import com.explorestack.protobuf.y4;
import defpackage.o18;
import defpackage.s18;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends d3 implements o18 {
    public int a;
    public Object b;
    public Object c;
    public Object d;
    public DescriptorProtos$GeneratedCodeInfo e;
    public y4 f;

    public d() {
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
        PluginProtos$CodeGeneratorResponse.File fileBuildPartial = buildPartial();
        if (fileBuildPartial.isInitialized()) {
            return fileBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) fileBuildPartial);
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final PluginProtos$CodeGeneratorResponse.File buildPartial() {
        PluginProtos$CodeGeneratorResponse.File file = new PluginProtos$CodeGeneratorResponse.File(this);
        int i2 = this.a;
        int i3 = (i2 & 1) != 0 ? 1 : 0;
        file.name_ = this.b;
        if ((i2 & 2) != 0) {
            i3 |= 2;
        }
        file.insertionPoint_ = this.c;
        if ((i2 & 4) != 0) {
            i3 |= 4;
        }
        file.content_ = this.d;
        if ((i2 & 8) != 0) {
            y4 y4Var = this.f;
            if (y4Var == null) {
                file.generatedCodeInfo_ = this.e;
            } else {
                file.generatedCodeInfo_ = (DescriptorProtos$GeneratedCodeInfo) y4Var.a();
            }
            i3 |= 8;
        }
        file.bitField0_ = i3;
        onBuilt();
        return file;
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
        return (d) mo379clone();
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
        this.a &= -9;
    }

    public final void f() {
        y4 y4Var;
        DescriptorProtos$GeneratedCodeInfo defaultInstance;
        if (GeneratedMessageV3.alwaysUseFieldBuilders && (y4Var = this.f) == null) {
            if (y4Var == null) {
                defaultInstance = this.e;
                if (defaultInstance == null) {
                    defaultInstance = DescriptorProtos$GeneratedCodeInfo.getDefaultInstance();
                }
            } else {
                defaultInstance = (DescriptorProtos$GeneratedCodeInfo) y4Var.d();
            }
            this.f = new y4(defaultInstance, getParentForChildren(), isClean());
            this.e = null;
        }
    }

    public final void g(PluginProtos$CodeGeneratorResponse.File file) {
        DescriptorProtos$GeneratedCodeInfo descriptorProtos$GeneratedCodeInfo;
        if (file == PluginProtos$CodeGeneratorResponse.File.getDefaultInstance()) {
            return;
        }
        if (file.hasName()) {
            this.a |= 1;
            this.b = file.name_;
            onChanged();
        }
        if (file.hasInsertionPoint()) {
            this.a |= 2;
            this.c = file.insertionPoint_;
            onChanged();
        }
        if (file.hasContent()) {
            this.a |= 4;
            this.d = file.content_;
            onChanged();
        }
        if (file.hasGeneratedCodeInfo()) {
            DescriptorProtos$GeneratedCodeInfo generatedCodeInfo = file.getGeneratedCodeInfo();
            y4 y4Var = this.f;
            if (y4Var == null) {
                if ((this.a & 8) == 0 || (descriptorProtos$GeneratedCodeInfo = this.e) == null || descriptorProtos$GeneratedCodeInfo == DescriptorProtos$GeneratedCodeInfo.getDefaultInstance()) {
                    this.e = generatedCodeInfo;
                } else {
                    t0 t0VarNewBuilder = DescriptorProtos$GeneratedCodeInfo.newBuilder(this.e);
                    t0VarNewBuilder.g(generatedCodeInfo);
                    this.e = t0VarNewBuilder.buildPartial();
                }
                onChanged();
            } else {
                y4Var.f(generatedCodeInfo);
            }
            this.a |= 8;
        }
        onChanged();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final Message mo387getDefaultInstanceForType() {
        return PluginProtos$CodeGeneratorResponse.File.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return s18.g;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    public final void h(j jVar, a2 a2Var) throws Throwable {
        PluginProtos$CodeGeneratorResponse.File file = null;
        try {
            try {
                PluginProtos$CodeGeneratorResponse.File file2 = (PluginProtos$CodeGeneratorResponse.File) PluginProtos$CodeGeneratorResponse.File.PARSER.parsePartialFrom(jVar, a2Var);
                if (file2 != null) {
                    g(file2);
                }
            } catch (InvalidProtocolBufferException e) {
                PluginProtos$CodeGeneratorResponse.File file3 = (PluginProtos$CodeGeneratorResponse.File) e.getUnfinishedMessage();
                try {
                    throw e.unwrapIOException();
                } catch (Throwable th) {
                    th = th;
                    file = file3;
                    if (file != null) {
                        g(file);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (file != null) {
                g(file);
            }
            throw th;
        }
    }

    @Override // com.explorestack.protobuf.d3
    public final t3 internalGetFieldAccessorTable() {
        t3 t3Var = s18.f4087h;
        t3Var.c(PluginProtos$CodeGeneratorResponse.File.class, d.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeFrom(Message message) {
        if (message instanceof PluginProtos$CodeGeneratorResponse.File) {
            g((PluginProtos$CodeGeneratorResponse.File) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeUnknownFields(k5 k5Var) {
        return (d) mergeUnknownFields(k5Var);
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
        return PluginProtos$CodeGeneratorResponse.File.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final com.explorestack.protobuf.a mo379clone() {
        return (d) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeUnknownFields(k5 k5Var) {
        return (d) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final Message.Builder mo379clone() {
        return (d) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final MessageLite.Builder mo379clone() {
        return (d) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    /* JADX INFO: renamed from: clone */
    public final Object mo379clone() {
        return (d) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ com.explorestack.protobuf.a mergeFrom(j jVar, a2 a2Var) throws Throwable {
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
        PluginProtos$CodeGeneratorResponse.File fileBuildPartial = buildPartial();
        if (fileBuildPartial.isInitialized()) {
            return fileBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) fileBuildPartial);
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
        if (message instanceof PluginProtos$CodeGeneratorResponse.File) {
            g((PluginProtos$CodeGeneratorResponse.File) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }
}
