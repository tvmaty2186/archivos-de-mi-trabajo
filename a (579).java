package com.explorestack.protobuf.compiler;

import com.explorestack.protobuf.AbstractMessage;
import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.GeneratedMessageV3;
import com.explorestack.protobuf.InvalidProtocolBufferException;
import com.explorestack.protobuf.Message;
import com.explorestack.protobuf.MessageLite;
import com.explorestack.protobuf.MessageOrBuilder;
import com.explorestack.protobuf.a2;
import com.explorestack.protobuf.d3;
import com.explorestack.protobuf.j;
import com.explorestack.protobuf.k5;
import com.explorestack.protobuf.t3;
import com.explorestack.protobuf.t4;
import defpackage.s18;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends d3 implements MessageOrBuilder {
    public int a;
    public Object b;
    public long c;
    public List d;
    public t4 e;

    public a() {
        super(null);
        this.b = "";
        this.d = Collections.EMPTY_LIST;
        if (GeneratedMessageV3.alwaysUseFieldBuilders) {
            f();
        }
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final Message build() {
        PluginProtos$CodeGeneratorResponse pluginProtos$CodeGeneratorResponseBuildPartial = buildPartial();
        if (pluginProtos$CodeGeneratorResponseBuildPartial.isInitialized()) {
            return pluginProtos$CodeGeneratorResponseBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) pluginProtos$CodeGeneratorResponseBuildPartial);
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final PluginProtos$CodeGeneratorResponse buildPartial() {
        PluginProtos$CodeGeneratorResponse pluginProtos$CodeGeneratorResponse = new PluginProtos$CodeGeneratorResponse(this);
        int i2 = this.a;
        int i3 = (i2 & 1) != 0 ? 1 : 0;
        pluginProtos$CodeGeneratorResponse.error_ = this.b;
        if ((i2 & 2) != 0) {
            pluginProtos$CodeGeneratorResponse.supportedFeatures_ = this.c;
            i3 |= 2;
        }
        t4 t4Var = this.e;
        if (t4Var == null) {
            if ((this.a & 4) != 0) {
                this.d = Collections.unmodifiableList(this.d);
                this.a &= -5;
            }
            pluginProtos$CodeGeneratorResponse.file_ = this.d;
        } else {
            pluginProtos$CodeGeneratorResponse.file_ = t4Var.f();
        }
        pluginProtos$CodeGeneratorResponse.bitField0_ = i3;
        onBuilt();
        return pluginProtos$CodeGeneratorResponse;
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
        return (a) mo379clone();
    }

    public final void e() {
        clear();
        this.b = "";
        int i2 = this.a;
        this.c = 0L;
        this.a = i2 & (-4);
        t4 t4Var = this.e;
        if (t4Var != null) {
            t4Var.g();
        } else {
            this.d = Collections.EMPTY_LIST;
            this.a = i2 & (-8);
        }
    }

    public final t4 f() {
        if (this.e == null) {
            this.e = new t4(this.d, (this.a & 4) != 0, getParentForChildren(), isClean());
            this.d = null;
        }
        return this.e;
    }

    public final void g(PluginProtos$CodeGeneratorResponse pluginProtos$CodeGeneratorResponse) {
        if (pluginProtos$CodeGeneratorResponse == PluginProtos$CodeGeneratorResponse.getDefaultInstance()) {
            return;
        }
        if (pluginProtos$CodeGeneratorResponse.hasError()) {
            this.a |= 1;
            this.b = pluginProtos$CodeGeneratorResponse.error_;
            onChanged();
        }
        if (pluginProtos$CodeGeneratorResponse.hasSupportedFeatures()) {
            long supportedFeatures = pluginProtos$CodeGeneratorResponse.getSupportedFeatures();
            this.a |= 2;
            this.c = supportedFeatures;
            onChanged();
        }
        if (this.e == null) {
            if (!pluginProtos$CodeGeneratorResponse.file_.isEmpty()) {
                if (this.d.isEmpty()) {
                    this.d = pluginProtos$CodeGeneratorResponse.file_;
                    this.a &= -5;
                } else {
                    if ((this.a & 4) == 0) {
                        this.d = new ArrayList(this.d);
                        this.a |= 4;
                    }
                    this.d.addAll(pluginProtos$CodeGeneratorResponse.file_);
                }
                onChanged();
            }
        } else if (!pluginProtos$CodeGeneratorResponse.file_.isEmpty()) {
            boolean zIsEmpty = this.e.b.isEmpty();
            t4 t4Var = this.e;
            if (zIsEmpty) {
                t4Var.a = null;
                this.e = null;
                this.d = pluginProtos$CodeGeneratorResponse.file_;
                this.a &= -5;
                this.e = GeneratedMessageV3.alwaysUseFieldBuilders ? f() : null;
            } else {
                t4Var.a(pluginProtos$CodeGeneratorResponse.file_);
            }
        }
        onChanged();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final Message mo387getDefaultInstanceForType() {
        return PluginProtos$CodeGeneratorResponse.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return s18.e;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    public final void h(j jVar, a2 a2Var) throws Throwable {
        PluginProtos$CodeGeneratorResponse pluginProtos$CodeGeneratorResponse = null;
        try {
            try {
                PluginProtos$CodeGeneratorResponse pluginProtos$CodeGeneratorResponse2 = (PluginProtos$CodeGeneratorResponse) PluginProtos$CodeGeneratorResponse.PARSER.parsePartialFrom(jVar, a2Var);
                if (pluginProtos$CodeGeneratorResponse2 != null) {
                    g(pluginProtos$CodeGeneratorResponse2);
                }
            } catch (InvalidProtocolBufferException e) {
                PluginProtos$CodeGeneratorResponse pluginProtos$CodeGeneratorResponse3 = (PluginProtos$CodeGeneratorResponse) e.getUnfinishedMessage();
                try {
                    throw e.unwrapIOException();
                } catch (Throwable th) {
                    th = th;
                    pluginProtos$CodeGeneratorResponse = pluginProtos$CodeGeneratorResponse3;
                    if (pluginProtos$CodeGeneratorResponse != null) {
                        g(pluginProtos$CodeGeneratorResponse);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (pluginProtos$CodeGeneratorResponse != null) {
                g(pluginProtos$CodeGeneratorResponse);
            }
            throw th;
        }
    }

    @Override // com.explorestack.protobuf.d3
    public final t3 internalGetFieldAccessorTable() {
        t3 t3Var = s18.f;
        t3Var.c(PluginProtos$CodeGeneratorResponse.class, a.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeFrom(Message message) {
        if (message instanceof PluginProtos$CodeGeneratorResponse) {
            g((PluginProtos$CodeGeneratorResponse) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeUnknownFields(k5 k5Var) {
        return (a) mergeUnknownFields(k5Var);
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
        return PluginProtos$CodeGeneratorResponse.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final com.explorestack.protobuf.a mo379clone() {
        return (a) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeUnknownFields(k5 k5Var) {
        return (a) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final Message.Builder mo379clone() {
        return (a) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final MessageLite.Builder mo379clone() {
        return (a) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    /* JADX INFO: renamed from: clone */
    public final Object mo379clone() {
        return (a) mo379clone();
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
        PluginProtos$CodeGeneratorResponse pluginProtos$CodeGeneratorResponseBuildPartial = buildPartial();
        if (pluginProtos$CodeGeneratorResponseBuildPartial.isInitialized()) {
            return pluginProtos$CodeGeneratorResponseBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) pluginProtos$CodeGeneratorResponseBuildPartial);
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
        if (message instanceof PluginProtos$CodeGeneratorResponse) {
            g((PluginProtos$CodeGeneratorResponse) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }
}
