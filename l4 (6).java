package com.explorestack.protobuf;

import defpackage.ik6;
import defpackage.jk6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class l4 extends d3 implements jk6 {
    public int a;
    public Object b;
    public Object c;
    public boolean d;
    public Object e;
    public boolean f;
    public List g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public t4 f863h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f864i;

    public l4() {
        super(null);
        this.b = "";
        this.c = "";
        this.e = "";
        this.g = Collections.EMPTY_LIST;
        this.f864i = 0;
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
        Method methodBuildPartial = buildPartial();
        if (methodBuildPartial.isInitialized()) {
            return methodBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) methodBuildPartial);
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Method buildPartial() {
        Method method = new Method(this, (ik6) null);
        method.name_ = this.b;
        method.requestTypeUrl_ = this.c;
        method.requestStreaming_ = this.d;
        method.responseTypeUrl_ = this.e;
        method.responseStreaming_ = this.f;
        t4 t4Var = this.f863h;
        if (t4Var == null) {
            if ((this.a & 1) != 0) {
                this.g = Collections.unmodifiableList(this.g);
                this.a &= -2;
            }
            method.options_ = this.g;
        } else {
            method.options_ = t4Var.f();
        }
        method.syntax_ = this.f864i;
        onBuilt();
        return method;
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
        return (l4) mo379clone();
    }

    public final void e() {
        clear();
        this.b = "";
        this.c = "";
        this.d = false;
        this.e = "";
        this.f = false;
        t4 t4Var = this.f863h;
        if (t4Var == null) {
            this.g = Collections.EMPTY_LIST;
            this.a &= -2;
        } else {
            t4Var.g();
        }
        this.f864i = 0;
    }

    public final t4 f() {
        if (this.f863h == null) {
            this.f863h = new t4(this.g, (this.a & 1) != 0, getParentForChildren(), isClean());
            this.g = null;
        }
        return this.f863h;
    }

    public final void g(Method method) {
        if (method == Method.getDefaultInstance()) {
            return;
        }
        if (!method.getName().isEmpty()) {
            this.b = method.name_;
            onChanged();
        }
        if (!method.getRequestTypeUrl().isEmpty()) {
            this.c = method.requestTypeUrl_;
            onChanged();
        }
        if (method.getRequestStreaming()) {
            this.d = method.getRequestStreaming();
            onChanged();
        }
        if (!method.getResponseTypeUrl().isEmpty()) {
            this.e = method.responseTypeUrl_;
            onChanged();
        }
        if (method.getResponseStreaming()) {
            this.f = method.getResponseStreaming();
            onChanged();
        }
        if (this.f863h == null) {
            if (!method.options_.isEmpty()) {
                if (this.g.isEmpty()) {
                    this.g = method.options_;
                    this.a &= -2;
                } else {
                    if ((this.a & 1) == 0) {
                        this.g = new ArrayList(this.g);
                        this.a |= 1;
                    }
                    this.g.addAll(method.options_);
                }
                onChanged();
            }
        } else if (!method.options_.isEmpty()) {
            boolean zIsEmpty = this.f863h.b.isEmpty();
            t4 t4Var = this.f863h;
            if (zIsEmpty) {
                t4Var.a = null;
                this.f863h = null;
                this.g = method.options_;
                this.a &= -2;
                this.f863h = GeneratedMessageV3.alwaysUseFieldBuilders ? f() : null;
            } else {
                t4Var.a(method.options_);
            }
        }
        if (method.syntax_ != 0) {
            this.f864i = method.getSyntaxValue();
            onChanged();
        }
        onChanged();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final Message mo387getDefaultInstanceForType() {
        return Method.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return e.c;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0023  */
    public final void h(j jVar, a2 a2Var) throws Throwable {
        Method method = null;
        try {
            try {
                Method method2 = (Method) Method.PARSER.parsePartialFrom(jVar, a2Var);
                if (method2 != null) {
                    g(method2);
                }
            } catch (InvalidProtocolBufferException e) {
                Method method3 = (Method) e.getUnfinishedMessage();
                try {
                    throw e.unwrapIOException();
                } catch (Throwable th) {
                    th = th;
                    method = method3;
                    if (method != null) {
                        g(method);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (method != null) {
                g(method);
            }
            throw th;
        }
    }

    @Override // com.explorestack.protobuf.d3
    public final t3 internalGetFieldAccessorTable() {
        t3 t3Var = e.d;
        t3Var.c(Method.class, l4.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeFrom(Message message) {
        if (message instanceof Method) {
            g((Method) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeUnknownFields(k5 k5Var) {
        return (l4) mergeUnknownFields(k5Var);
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
        return Method.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final a mo379clone() {
        return (l4) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeUnknownFields(k5 k5Var) {
        return (l4) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final Message.Builder mo379clone() {
        return (l4) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final MessageLite.Builder mo379clone() {
        return (l4) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    /* JADX INFO: renamed from: clone */
    public final Object mo379clone() {
        return (l4) mo379clone();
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
        Method methodBuildPartial = buildPartial();
        if (methodBuildPartial.isInitialized()) {
            return methodBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) methodBuildPartial);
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
        if (message instanceof Method) {
            g((Method) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }
}
