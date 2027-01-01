package com.explorestack.protobuf;

import defpackage.hq5;
import defpackage.iq5;
import defpackage.vla;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class e5 extends d3 implements MessageOrBuilder {
    public int a;
    public Object b;
    public List c;
    public t4 d;
    public iq5 e;
    public List f;
    public t4 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SourceContext f841h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f842i;

    public e5() {
        super(null);
        this.b = "";
        List list = Collections.EMPTY_LIST;
        this.c = list;
        this.e = hq5.c;
        this.f = list;
        this.f842i = 0;
        if (GeneratedMessageV3.alwaysUseFieldBuilders) {
            f();
            g();
        }
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final Message build() {
        Type typeBuildPartial = buildPartial();
        if (typeBuildPartial.isInitialized()) {
            return typeBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) typeBuildPartial);
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Type buildPartial() {
        Type type = new Type(this, (vla) null);
        type.name_ = this.b;
        t4 t4Var = this.d;
        if (t4Var == null) {
            if ((this.a & 1) != 0) {
                this.c = Collections.unmodifiableList(this.c);
                this.a &= -2;
            }
            type.fields_ = this.c;
        } else {
            type.fields_ = t4Var.f();
        }
        if ((this.a & 2) != 0) {
            this.e = this.e.getUnmodifiableView();
            this.a &= -3;
        }
        type.oneofs_ = this.e;
        t4 t4Var2 = this.g;
        if (t4Var2 == null) {
            if ((this.a & 4) != 0) {
                this.f = Collections.unmodifiableList(this.f);
                this.a &= -5;
            }
            type.options_ = this.f;
        } else {
            type.options_ = t4Var2.f();
        }
        type.sourceContext_ = this.f841h;
        type.syntax_ = this.f842i;
        onBuilt();
        return type;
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
        return (e5) mo379clone();
    }

    public final void e() {
        clear();
        this.b = "";
        t4 t4Var = this.d;
        if (t4Var == null) {
            this.c = Collections.EMPTY_LIST;
            this.a &= -2;
        } else {
            t4Var.g();
        }
        this.e = hq5.c;
        int i2 = this.a;
        this.a = i2 & (-3);
        t4 t4Var2 = this.g;
        if (t4Var2 == null) {
            this.f = Collections.EMPTY_LIST;
            this.a = i2 & (-7);
        } else {
            t4Var2.g();
        }
        this.f841h = null;
        this.f842i = 0;
    }

    public final t4 f() {
        if (this.d == null) {
            this.d = new t4(this.c, (this.a & 1) != 0, getParentForChildren(), isClean());
            this.c = null;
        }
        return this.d;
    }

    public final t4 g() {
        if (this.g == null) {
            this.g = new t4(this.f, (this.a & 4) != 0, getParentForChildren(), isClean());
            this.f = null;
        }
        return this.g;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final Message mo387getDefaultInstanceForType() {
        return Type.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return f5.a;
    }

    public final void h(Type type) {
        if (type == Type.getDefaultInstance()) {
            return;
        }
        if (!type.getName().isEmpty()) {
            this.b = type.name_;
            onChanged();
        }
        if (this.d == null) {
            if (!type.fields_.isEmpty()) {
                if (this.c.isEmpty()) {
                    this.c = type.fields_;
                    this.a &= -2;
                } else {
                    if ((this.a & 1) == 0) {
                        this.c = new ArrayList(this.c);
                        this.a |= 1;
                    }
                    this.c.addAll(type.fields_);
                }
                onChanged();
            }
        } else if (!type.fields_.isEmpty()) {
            boolean zIsEmpty = this.d.b.isEmpty();
            t4 t4Var = this.d;
            if (zIsEmpty) {
                t4Var.a = null;
                this.d = null;
                this.c = type.fields_;
                this.a &= -2;
                this.d = GeneratedMessageV3.alwaysUseFieldBuilders ? f() : null;
            } else {
                t4Var.a(type.fields_);
            }
        }
        if (!type.oneofs_.isEmpty()) {
            if (this.e.isEmpty()) {
                this.e = type.oneofs_;
                this.a &= -3;
            } else {
                if ((this.a & 2) == 0) {
                    this.e = new hq5(this.e);
                    this.a |= 2;
                }
                this.e.addAll(type.oneofs_);
            }
            onChanged();
        }
        if (this.g == null) {
            if (!type.options_.isEmpty()) {
                if (this.f.isEmpty()) {
                    this.f = type.options_;
                    this.a &= -5;
                } else {
                    if ((this.a & 4) == 0) {
                        this.f = new ArrayList(this.f);
                        this.a |= 4;
                    }
                    this.f.addAll(type.options_);
                }
                onChanged();
            }
        } else if (!type.options_.isEmpty()) {
            boolean zIsEmpty2 = this.g.b.isEmpty();
            t4 t4Var2 = this.g;
            if (zIsEmpty2) {
                t4Var2.a = null;
                this.g = null;
                this.f = type.options_;
                this.a &= -5;
                this.g = GeneratedMessageV3.alwaysUseFieldBuilders ? g() : null;
            } else {
                t4Var2.a(type.options_);
            }
        }
        if (type.hasSourceContext()) {
            SourceContext sourceContext = type.getSourceContext();
            SourceContext sourceContext2 = this.f841h;
            if (sourceContext2 != null) {
                z4 z4VarNewBuilder = SourceContext.newBuilder(sourceContext2);
                z4VarNewBuilder.d(sourceContext);
                this.f841h = z4VarNewBuilder.buildPartial();
            } else {
                this.f841h = sourceContext;
            }
            onChanged();
        }
        if (type.syntax_ != 0) {
            this.f842i = type.getSyntaxValue();
            onChanged();
        }
        onChanged();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0023  */
    public final void i(j jVar, a2 a2Var) throws Throwable {
        Type type = null;
        try {
            try {
                Type type2 = (Type) Type.PARSER.parsePartialFrom(jVar, a2Var);
                if (type2 != null) {
                    h(type2);
                }
            } catch (InvalidProtocolBufferException e) {
                Type type3 = (Type) e.getUnfinishedMessage();
                try {
                    throw e.unwrapIOException();
                } catch (Throwable th) {
                    th = th;
                    type = type3;
                    if (type != null) {
                        h(type);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (type != null) {
                h(type);
            }
            throw th;
        }
    }

    @Override // com.explorestack.protobuf.d3
    public final t3 internalGetFieldAccessorTable() {
        t3 t3Var = f5.b;
        t3Var.c(Type.class, e5.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeFrom(Message message) {
        if (message instanceof Type) {
            h((Type) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeUnknownFields(k5 k5Var) {
        return (e5) mergeUnknownFields(k5Var);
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
        return Type.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final a mo379clone() {
        return (e5) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeUnknownFields(k5 k5Var) {
        return (e5) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final Message.Builder mo379clone() {
        return (e5) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final MessageLite.Builder mo379clone() {
        return (e5) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    /* JADX INFO: renamed from: clone */
    public final Object mo379clone() {
        return (e5) mo379clone();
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
        Type typeBuildPartial = buildPartial();
        if (typeBuildPartial.isInitialized()) {
            return typeBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) typeBuildPartial);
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
        if (message instanceof Type) {
            h((Type) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }
}
