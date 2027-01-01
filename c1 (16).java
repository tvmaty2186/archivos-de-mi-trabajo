package com.explorestack.protobuf;

import defpackage.qg2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class c1 extends d3 implements qg2 {
    public int a;
    public Object b;
    public List c;
    public t4 d;
    public DescriptorProtos$ServiceOptions e;
    public y4 f;

    public c1() {
        super(null);
        this.b = "";
        this.c = Collections.EMPTY_LIST;
        g();
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final Message build() {
        DescriptorProtos$ServiceDescriptorProto descriptorProtos$ServiceDescriptorProtoBuildPartial = buildPartial();
        if (descriptorProtos$ServiceDescriptorProtoBuildPartial.isInitialized()) {
            return descriptorProtos$ServiceDescriptorProtoBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) descriptorProtos$ServiceDescriptorProtoBuildPartial);
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final DescriptorProtos$ServiceDescriptorProto buildPartial() {
        DescriptorProtos$ServiceDescriptorProto descriptorProtos$ServiceDescriptorProto = new DescriptorProtos$ServiceDescriptorProto(this);
        int i2 = this.a;
        int i3 = (i2 & 1) != 0 ? 1 : 0;
        descriptorProtos$ServiceDescriptorProto.name_ = this.b;
        t4 t4Var = this.d;
        if (t4Var == null) {
            if ((this.a & 2) != 0) {
                this.c = Collections.unmodifiableList(this.c);
                this.a &= -3;
            }
            descriptorProtos$ServiceDescriptorProto.method_ = this.c;
        } else {
            descriptorProtos$ServiceDescriptorProto.method_ = t4Var.f();
        }
        if ((i2 & 4) != 0) {
            y4 y4Var = this.f;
            if (y4Var == null) {
                descriptorProtos$ServiceDescriptorProto.options_ = this.e;
            } else {
                descriptorProtos$ServiceDescriptorProto.options_ = (DescriptorProtos$ServiceOptions) y4Var.a();
            }
            i3 |= 2;
        }
        descriptorProtos$ServiceDescriptorProto.bitField0_ = i3;
        onBuilt();
        return descriptorProtos$ServiceDescriptorProto;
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
        return (c1) mo379clone();
    }

    public final void e() {
        clear();
        this.b = "";
        int i2 = this.a;
        this.a = i2 & (-2);
        t4 t4Var = this.d;
        if (t4Var == null) {
            this.c = Collections.EMPTY_LIST;
            this.a = i2 & (-4);
        } else {
            t4Var.g();
        }
        y4 y4Var = this.f;
        if (y4Var == null) {
            this.e = null;
        } else {
            y4Var.b();
        }
        this.a &= -5;
    }

    public final t4 f() {
        if (this.d == null) {
            this.d = new t4(this.c, (this.a & 2) != 0, getParentForChildren(), isClean());
            this.c = null;
        }
        return this.d;
    }

    public final void g() {
        DescriptorProtos$ServiceOptions defaultInstance;
        if (GeneratedMessageV3.alwaysUseFieldBuilders) {
            f();
            y4 y4Var = this.f;
            if (y4Var == null) {
                if (y4Var == null) {
                    defaultInstance = this.e;
                    if (defaultInstance == null) {
                        defaultInstance = DescriptorProtos$ServiceOptions.getDefaultInstance();
                    }
                } else {
                    defaultInstance = (DescriptorProtos$ServiceOptions) y4Var.d();
                }
                this.f = new y4(defaultInstance, getParentForChildren(), isClean());
                this.e = null;
            }
        }
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final Message mo387getDefaultInstanceForType() {
        return DescriptorProtos$ServiceDescriptorProto.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return m1.w;
    }

    public final void h(DescriptorProtos$ServiceDescriptorProto descriptorProtos$ServiceDescriptorProto) {
        DescriptorProtos$ServiceOptions descriptorProtos$ServiceOptions;
        if (descriptorProtos$ServiceDescriptorProto == DescriptorProtos$ServiceDescriptorProto.getDefaultInstance()) {
            return;
        }
        if (descriptorProtos$ServiceDescriptorProto.hasName()) {
            this.a |= 1;
            this.b = descriptorProtos$ServiceDescriptorProto.name_;
            onChanged();
        }
        if (this.d == null) {
            if (!descriptorProtos$ServiceDescriptorProto.method_.isEmpty()) {
                if (this.c.isEmpty()) {
                    this.c = descriptorProtos$ServiceDescriptorProto.method_;
                    this.a &= -3;
                } else {
                    if ((this.a & 2) == 0) {
                        this.c = new ArrayList(this.c);
                        this.a |= 2;
                    }
                    this.c.addAll(descriptorProtos$ServiceDescriptorProto.method_);
                }
                onChanged();
            }
        } else if (!descriptorProtos$ServiceDescriptorProto.method_.isEmpty()) {
            boolean zIsEmpty = this.d.b.isEmpty();
            t4 t4Var = this.d;
            if (zIsEmpty) {
                t4Var.a = null;
                this.d = null;
                this.c = descriptorProtos$ServiceDescriptorProto.method_;
                this.a &= -3;
                this.d = GeneratedMessageV3.alwaysUseFieldBuilders ? f() : null;
            } else {
                t4Var.a(descriptorProtos$ServiceDescriptorProto.method_);
            }
        }
        if (descriptorProtos$ServiceDescriptorProto.hasOptions()) {
            DescriptorProtos$ServiceOptions options = descriptorProtos$ServiceDescriptorProto.getOptions();
            y4 y4Var = this.f;
            if (y4Var == null) {
                if ((this.a & 4) == 0 || (descriptorProtos$ServiceOptions = this.e) == null || descriptorProtos$ServiceOptions == DescriptorProtos$ServiceOptions.getDefaultInstance()) {
                    this.e = options;
                } else {
                    d1 d1VarNewBuilder = DescriptorProtos$ServiceOptions.newBuilder(this.e);
                    d1VarNewBuilder.q(options);
                    this.e = d1VarNewBuilder.buildPartial();
                }
                onChanged();
            } else {
                y4Var.f(options);
            }
            this.a |= 4;
        }
        onChanged();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    public final void i(j jVar, a2 a2Var) throws Throwable {
        DescriptorProtos$ServiceDescriptorProto descriptorProtos$ServiceDescriptorProto = null;
        try {
            try {
                DescriptorProtos$ServiceDescriptorProto descriptorProtos$ServiceDescriptorProto2 = (DescriptorProtos$ServiceDescriptorProto) DescriptorProtos$ServiceDescriptorProto.PARSER.parsePartialFrom(jVar, a2Var);
                if (descriptorProtos$ServiceDescriptorProto2 != null) {
                    h(descriptorProtos$ServiceDescriptorProto2);
                }
            } catch (InvalidProtocolBufferException e) {
                DescriptorProtos$ServiceDescriptorProto descriptorProtos$ServiceDescriptorProto3 = (DescriptorProtos$ServiceDescriptorProto) e.getUnfinishedMessage();
                try {
                    throw e.unwrapIOException();
                } catch (Throwable th) {
                    th = th;
                    descriptorProtos$ServiceDescriptorProto = descriptorProtos$ServiceDescriptorProto3;
                    if (descriptorProtos$ServiceDescriptorProto != null) {
                        h(descriptorProtos$ServiceDescriptorProto);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (descriptorProtos$ServiceDescriptorProto != null) {
                h(descriptorProtos$ServiceDescriptorProto);
            }
            throw th;
        }
    }

    @Override // com.explorestack.protobuf.d3
    public final t3 internalGetFieldAccessorTable() {
        t3 t3Var = m1.x;
        t3Var.c(DescriptorProtos$ServiceDescriptorProto.class, c1.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        DescriptorProtos$ServiceOptions defaultInstance;
        int i2 = 0;
        while (true) {
            t4 t4Var = this.d;
            if (i2 >= (t4Var == null ? this.c.size() : t4Var.b.size())) {
                if ((this.a & 4) == 0) {
                    return true;
                }
                y4 y4Var = this.f;
                if (y4Var == null) {
                    defaultInstance = this.e;
                    if (defaultInstance == null) {
                        defaultInstance = DescriptorProtos$ServiceOptions.getDefaultInstance();
                    }
                } else {
                    defaultInstance = (DescriptorProtos$ServiceOptions) y4Var.d();
                }
                if (!defaultInstance.isInitialized()) {
                    break;
                }
                return true;
            }
            t4 t4Var2 = this.d;
            if (!(t4Var2 == null ? (DescriptorProtos$MethodDescriptorProto) this.c.get(i2) : (DescriptorProtos$MethodDescriptorProto) t4Var2.l(i2, false)).isInitialized()) {
                break;
            }
            i2++;
        }
        return false;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeFrom(Message message) {
        if (message instanceof DescriptorProtos$ServiceDescriptorProto) {
            h((DescriptorProtos$ServiceDescriptorProto) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeUnknownFields(k5 k5Var) {
        return (c1) mergeUnknownFields(k5Var);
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
        return DescriptorProtos$ServiceDescriptorProto.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final a mo379clone() {
        return (c1) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeUnknownFields(k5 k5Var) {
        return (c1) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final Message.Builder mo379clone() {
        return (c1) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final MessageLite.Builder mo379clone() {
        return (c1) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    /* JADX INFO: renamed from: clone */
    public final Object mo379clone() {
        return (c1) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ a mergeFrom(j jVar, a2 a2Var) throws Throwable {
        i(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ Message.Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
        i(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final MessageLite build() {
        DescriptorProtos$ServiceDescriptorProto descriptorProtos$ServiceDescriptorProtoBuildPartial = buildPartial();
        if (descriptorProtos$ServiceDescriptorProtoBuildPartial.isInitialized()) {
            return descriptorProtos$ServiceDescriptorProtoBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) descriptorProtos$ServiceDescriptorProtoBuildPartial);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ MessageLite.Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
        i(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ AbstractMessage.Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
        i(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeFrom(Message message) {
        if (message instanceof DescriptorProtos$ServiceDescriptorProto) {
            h((DescriptorProtos$ServiceDescriptorProto) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }
}
