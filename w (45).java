package com.explorestack.protobuf;

import defpackage.hq5;
import defpackage.iq5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class w extends d3 implements z {
    public int a;
    public Object b;
    public List c;
    public t4 d;
    public DescriptorProtos$EnumOptions e;
    public y4 f;
    public List g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public t4 f881h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public iq5 f882i;

    public w() {
        super(null);
        this.b = "";
        List list = Collections.EMPTY_LIST;
        this.c = list;
        this.g = list;
        this.f882i = hq5.c;
        i();
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final Message build() {
        DescriptorProtos$EnumDescriptorProto descriptorProtos$EnumDescriptorProtoBuildPartial = buildPartial();
        if (descriptorProtos$EnumDescriptorProtoBuildPartial.isInitialized()) {
            return descriptorProtos$EnumDescriptorProtoBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) descriptorProtos$EnumDescriptorProtoBuildPartial);
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final DescriptorProtos$EnumDescriptorProto buildPartial() {
        DescriptorProtos$EnumDescriptorProto descriptorProtos$EnumDescriptorProto = new DescriptorProtos$EnumDescriptorProto(this);
        int i2 = this.a;
        int i3 = (i2 & 1) != 0 ? 1 : 0;
        descriptorProtos$EnumDescriptorProto.name_ = this.b;
        t4 t4Var = this.d;
        if (t4Var == null) {
            if ((this.a & 2) != 0) {
                this.c = Collections.unmodifiableList(this.c);
                this.a &= -3;
            }
            descriptorProtos$EnumDescriptorProto.value_ = this.c;
        } else {
            descriptorProtos$EnumDescriptorProto.value_ = t4Var.f();
        }
        if ((i2 & 4) != 0) {
            y4 y4Var = this.f;
            if (y4Var == null) {
                descriptorProtos$EnumDescriptorProto.options_ = this.e;
            } else {
                descriptorProtos$EnumDescriptorProto.options_ = (DescriptorProtos$EnumOptions) y4Var.a();
            }
            i3 |= 2;
        }
        t4 t4Var2 = this.f881h;
        if (t4Var2 == null) {
            if ((this.a & 8) != 0) {
                this.g = Collections.unmodifiableList(this.g);
                this.a &= -9;
            }
            descriptorProtos$EnumDescriptorProto.reservedRange_ = this.g;
        } else {
            descriptorProtos$EnumDescriptorProto.reservedRange_ = t4Var2.f();
        }
        if ((this.a & 16) != 0) {
            this.f882i = this.f882i.getUnmodifiableView();
            this.a &= -17;
        }
        descriptorProtos$EnumDescriptorProto.reservedName_ = this.f882i;
        descriptorProtos$EnumDescriptorProto.bitField0_ = i3;
        onBuilt();
        return descriptorProtos$EnumDescriptorProto;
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
        return (w) mo379clone();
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
        int i3 = this.a;
        this.a = i3 & (-5);
        t4 t4Var2 = this.f881h;
        if (t4Var2 == null) {
            this.g = Collections.EMPTY_LIST;
            this.a = i3 & (-13);
        } else {
            t4Var2.g();
        }
        this.f882i = hq5.c;
        this.a &= -17;
    }

    public final t4 f() {
        if (this.f881h == null) {
            this.f881h = new t4(this.g, (this.a & 8) != 0, getParentForChildren(), isClean());
            this.g = null;
        }
        return this.f881h;
    }

    public final t4 g() {
        if (this.d == null) {
            this.d = new t4(this.c, (this.a & 2) != 0, getParentForChildren(), isClean());
            this.c = null;
        }
        return this.d;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final Message mo387getDefaultInstanceForType() {
        return DescriptorProtos$EnumDescriptorProto.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return m1.q;
    }

    public final void i() {
        DescriptorProtos$EnumOptions defaultInstance;
        if (GeneratedMessageV3.alwaysUseFieldBuilders) {
            g();
            y4 y4Var = this.f;
            if (y4Var == null) {
                if (y4Var == null) {
                    defaultInstance = this.e;
                    if (defaultInstance == null) {
                        defaultInstance = DescriptorProtos$EnumOptions.getDefaultInstance();
                    }
                } else {
                    defaultInstance = (DescriptorProtos$EnumOptions) y4Var.d();
                }
                this.f = new y4(defaultInstance, getParentForChildren(), isClean());
                this.e = null;
            }
            f();
        }
    }

    @Override // com.explorestack.protobuf.d3
    public final t3 internalGetFieldAccessorTable() {
        t3 t3Var = m1.r;
        t3Var.c(DescriptorProtos$EnumDescriptorProto.class, w.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        DescriptorProtos$EnumOptions defaultInstance;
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
                        defaultInstance = DescriptorProtos$EnumOptions.getDefaultInstance();
                    }
                } else {
                    defaultInstance = (DescriptorProtos$EnumOptions) y4Var.d();
                }
                if (!defaultInstance.isInitialized()) {
                    break;
                }
                return true;
            }
            t4 t4Var2 = this.d;
            if (!(t4Var2 == null ? (DescriptorProtos$EnumValueDescriptorProto) this.c.get(i2) : (DescriptorProtos$EnumValueDescriptorProto) t4Var2.l(i2, false)).isInitialized()) {
                break;
            }
            i2++;
        }
        return false;
    }

    public final void j(DescriptorProtos$EnumDescriptorProto descriptorProtos$EnumDescriptorProto) {
        DescriptorProtos$EnumOptions descriptorProtos$EnumOptions;
        if (descriptorProtos$EnumDescriptorProto == DescriptorProtos$EnumDescriptorProto.getDefaultInstance()) {
            return;
        }
        if (descriptorProtos$EnumDescriptorProto.hasName()) {
            this.a |= 1;
            this.b = descriptorProtos$EnumDescriptorProto.name_;
            onChanged();
        }
        if (this.d == null) {
            if (!descriptorProtos$EnumDescriptorProto.value_.isEmpty()) {
                if (this.c.isEmpty()) {
                    this.c = descriptorProtos$EnumDescriptorProto.value_;
                    this.a &= -3;
                } else {
                    if ((this.a & 2) == 0) {
                        this.c = new ArrayList(this.c);
                        this.a |= 2;
                    }
                    this.c.addAll(descriptorProtos$EnumDescriptorProto.value_);
                }
                onChanged();
            }
        } else if (!descriptorProtos$EnumDescriptorProto.value_.isEmpty()) {
            boolean zIsEmpty = this.d.b.isEmpty();
            t4 t4Var = this.d;
            if (zIsEmpty) {
                t4Var.a = null;
                this.d = null;
                this.c = descriptorProtos$EnumDescriptorProto.value_;
                this.a &= -3;
                this.d = GeneratedMessageV3.alwaysUseFieldBuilders ? g() : null;
            } else {
                t4Var.a(descriptorProtos$EnumDescriptorProto.value_);
            }
        }
        if (descriptorProtos$EnumDescriptorProto.hasOptions()) {
            DescriptorProtos$EnumOptions options = descriptorProtos$EnumDescriptorProto.getOptions();
            y4 y4Var = this.f;
            if (y4Var == null) {
                if ((this.a & 4) == 0 || (descriptorProtos$EnumOptions = this.e) == null || descriptorProtos$EnumOptions == DescriptorProtos$EnumOptions.getDefaultInstance()) {
                    this.e = options;
                } else {
                    a0 a0VarNewBuilder = DescriptorProtos$EnumOptions.newBuilder(this.e);
                    a0VarNewBuilder.q(options);
                    this.e = a0VarNewBuilder.buildPartial();
                }
                onChanged();
            } else {
                y4Var.f(options);
            }
            this.a |= 4;
        }
        if (this.f881h == null) {
            if (!descriptorProtos$EnumDescriptorProto.reservedRange_.isEmpty()) {
                if (this.g.isEmpty()) {
                    this.g = descriptorProtos$EnumDescriptorProto.reservedRange_;
                    this.a &= -9;
                } else {
                    if ((this.a & 8) == 0) {
                        this.g = new ArrayList(this.g);
                        this.a |= 8;
                    }
                    this.g.addAll(descriptorProtos$EnumDescriptorProto.reservedRange_);
                }
                onChanged();
            }
        } else if (!descriptorProtos$EnumDescriptorProto.reservedRange_.isEmpty()) {
            boolean zIsEmpty2 = this.f881h.b.isEmpty();
            t4 t4Var2 = this.f881h;
            if (zIsEmpty2) {
                t4Var2.a = null;
                this.f881h = null;
                this.g = descriptorProtos$EnumDescriptorProto.reservedRange_;
                this.a &= -9;
                this.f881h = GeneratedMessageV3.alwaysUseFieldBuilders ? f() : null;
            } else {
                t4Var2.a(descriptorProtos$EnumDescriptorProto.reservedRange_);
            }
        }
        if (!descriptorProtos$EnumDescriptorProto.reservedName_.isEmpty()) {
            if (this.f882i.isEmpty()) {
                this.f882i = descriptorProtos$EnumDescriptorProto.reservedName_;
                this.a &= -17;
            } else {
                if ((this.a & 16) == 0) {
                    this.f882i = new hq5(this.f882i);
                    this.a |= 16;
                }
                this.f882i.addAll(descriptorProtos$EnumDescriptorProto.reservedName_);
            }
            onChanged();
        }
        onChanged();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    public final void k(j jVar, a2 a2Var) throws Throwable {
        DescriptorProtos$EnumDescriptorProto descriptorProtos$EnumDescriptorProto = null;
        try {
            try {
                DescriptorProtos$EnumDescriptorProto descriptorProtos$EnumDescriptorProto2 = (DescriptorProtos$EnumDescriptorProto) DescriptorProtos$EnumDescriptorProto.PARSER.parsePartialFrom(jVar, a2Var);
                if (descriptorProtos$EnumDescriptorProto2 != null) {
                    j(descriptorProtos$EnumDescriptorProto2);
                }
            } catch (InvalidProtocolBufferException e) {
                DescriptorProtos$EnumDescriptorProto descriptorProtos$EnumDescriptorProto3 = (DescriptorProtos$EnumDescriptorProto) e.getUnfinishedMessage();
                try {
                    throw e.unwrapIOException();
                } catch (Throwable th) {
                    th = th;
                    descriptorProtos$EnumDescriptorProto = descriptorProtos$EnumDescriptorProto3;
                    if (descriptorProtos$EnumDescriptorProto != null) {
                        j(descriptorProtos$EnumDescriptorProto);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (descriptorProtos$EnumDescriptorProto != null) {
                j(descriptorProtos$EnumDescriptorProto);
            }
            throw th;
        }
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeFrom(Message message) {
        if (message instanceof DescriptorProtos$EnumDescriptorProto) {
            j((DescriptorProtos$EnumDescriptorProto) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeUnknownFields(k5 k5Var) {
        return (w) mergeUnknownFields(k5Var);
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
        return DescriptorProtos$EnumDescriptorProto.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final a mo379clone() {
        return (w) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeUnknownFields(k5 k5Var) {
        return (w) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final Message.Builder mo379clone() {
        return (w) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final MessageLite.Builder mo379clone() {
        return (w) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    /* JADX INFO: renamed from: clone */
    public final Object mo379clone() {
        return (w) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ a mergeFrom(j jVar, a2 a2Var) throws Throwable {
        k(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ Message.Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
        k(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final MessageLite build() {
        DescriptorProtos$EnumDescriptorProto descriptorProtos$EnumDescriptorProtoBuildPartial = buildPartial();
        if (descriptorProtos$EnumDescriptorProtoBuildPartial.isInitialized()) {
            return descriptorProtos$EnumDescriptorProtoBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) descriptorProtos$EnumDescriptorProtoBuildPartial);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ MessageLite.Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
        k(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ AbstractMessage.Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
        k(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeFrom(Message message) {
        if (message instanceof DescriptorProtos$EnumDescriptorProto) {
            j((DescriptorProtos$EnumDescriptorProto) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }
}
