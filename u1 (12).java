package com.explorestack.protobuf;

import defpackage.ba3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class u1 extends d3 implements MessageOrBuilder {
    public int a;
    public Object b;
    public List c;
    public t4 d;
    public List e;
    public t4 f;
    public SourceContext g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f879h;

    public u1() {
        super(null);
        this.b = "";
        List list = Collections.EMPTY_LIST;
        this.c = list;
        this.e = list;
        this.f879h = 0;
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
        Enum enumBuildPartial = buildPartial();
        if (enumBuildPartial.isInitialized()) {
            return enumBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) enumBuildPartial);
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Enum buildPartial() {
        Enum r0 = new Enum(this, (ba3) null);
        r0.name_ = this.b;
        t4 t4Var = this.d;
        if (t4Var == null) {
            if ((this.a & 1) != 0) {
                this.c = Collections.unmodifiableList(this.c);
                this.a &= -2;
            }
            r0.enumvalue_ = this.c;
        } else {
            r0.enumvalue_ = t4Var.f();
        }
        t4 t4Var2 = this.f;
        if (t4Var2 == null) {
            if ((this.a & 2) != 0) {
                this.e = Collections.unmodifiableList(this.e);
                this.a &= -3;
            }
            r0.options_ = this.e;
        } else {
            r0.options_ = t4Var2.f();
        }
        r0.sourceContext_ = this.g;
        r0.syntax_ = this.f879h;
        onBuilt();
        return r0;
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
        return (u1) mo379clone();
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
        t4 t4Var2 = this.f;
        if (t4Var2 == null) {
            this.e = Collections.EMPTY_LIST;
            this.a &= -3;
        } else {
            t4Var2.g();
        }
        this.g = null;
        this.f879h = 0;
    }

    public final t4 f() {
        if (this.d == null) {
            this.d = new t4(this.c, (this.a & 1) != 0, getParentForChildren(), isClean());
            this.c = null;
        }
        return this.d;
    }

    public final t4 g() {
        if (this.f == null) {
            this.f = new t4(this.e, (this.a & 2) != 0, getParentForChildren(), isClean());
            this.e = null;
        }
        return this.f;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final Message mo387getDefaultInstanceForType() {
        return Enum.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return f5.e;
    }

    public final void h(Enum r4) {
        if (r4 == Enum.getDefaultInstance()) {
            return;
        }
        if (!r4.getName().isEmpty()) {
            this.b = r4.name_;
            onChanged();
        }
        if (this.d == null) {
            if (!r4.enumvalue_.isEmpty()) {
                if (this.c.isEmpty()) {
                    this.c = r4.enumvalue_;
                    this.a &= -2;
                } else {
                    if ((this.a & 1) == 0) {
                        this.c = new ArrayList(this.c);
                        this.a |= 1;
                    }
                    this.c.addAll(r4.enumvalue_);
                }
                onChanged();
            }
        } else if (!r4.enumvalue_.isEmpty()) {
            boolean zIsEmpty = this.d.b.isEmpty();
            t4 t4Var = this.d;
            if (zIsEmpty) {
                t4Var.a = null;
                this.d = null;
                this.c = r4.enumvalue_;
                this.a &= -2;
                this.d = GeneratedMessageV3.alwaysUseFieldBuilders ? f() : null;
            } else {
                t4Var.a(r4.enumvalue_);
            }
        }
        if (this.f == null) {
            if (!r4.options_.isEmpty()) {
                if (this.e.isEmpty()) {
                    this.e = r4.options_;
                    this.a &= -3;
                } else {
                    if ((this.a & 2) == 0) {
                        this.e = new ArrayList(this.e);
                        this.a |= 2;
                    }
                    this.e.addAll(r4.options_);
                }
                onChanged();
            }
        } else if (!r4.options_.isEmpty()) {
            boolean zIsEmpty2 = this.f.b.isEmpty();
            t4 t4Var2 = this.f;
            if (zIsEmpty2) {
                t4Var2.a = null;
                this.f = null;
                this.e = r4.options_;
                this.a &= -3;
                this.f = GeneratedMessageV3.alwaysUseFieldBuilders ? g() : null;
            } else {
                t4Var2.a(r4.options_);
            }
        }
        if (r4.hasSourceContext()) {
            SourceContext sourceContext = r4.getSourceContext();
            SourceContext sourceContext2 = this.g;
            if (sourceContext2 != null) {
                z4 z4VarNewBuilder = SourceContext.newBuilder(sourceContext2);
                z4VarNewBuilder.d(sourceContext);
                this.g = z4VarNewBuilder.buildPartial();
            } else {
                this.g = sourceContext;
            }
            onChanged();
        }
        if (r4.syntax_ != 0) {
            this.f879h = r4.getSyntaxValue();
            onChanged();
        }
        onChanged();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0023  */
    public final void i(j jVar, a2 a2Var) throws Throwable {
        Enum r0 = null;
        try {
            try {
                Enum r3 = (Enum) Enum.PARSER.parsePartialFrom(jVar, a2Var);
                if (r3 != null) {
                    h(r3);
                }
            } catch (InvalidProtocolBufferException e) {
                Enum r4 = (Enum) e.getUnfinishedMessage();
                try {
                    throw e.unwrapIOException();
                } catch (Throwable th) {
                    th = th;
                    r0 = r4;
                    if (r0 != null) {
                        h(r0);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (r0 != null) {
                h(r0);
            }
            throw th;
        }
    }

    @Override // com.explorestack.protobuf.d3
    public final t3 internalGetFieldAccessorTable() {
        t3 t3Var = f5.f;
        t3Var.c(Enum.class, u1.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeFrom(Message message) {
        if (message instanceof Enum) {
            h((Enum) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeUnknownFields(k5 k5Var) {
        return (u1) mergeUnknownFields(k5Var);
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
        return Enum.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final a mo379clone() {
        return (u1) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeUnknownFields(k5 k5Var) {
        return (u1) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final Message.Builder mo379clone() {
        return (u1) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final MessageLite.Builder mo379clone() {
        return (u1) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    /* JADX INFO: renamed from: clone */
    public final Object mo379clone() {
        return (u1) mo379clone();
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
        Enum enumBuildPartial = buildPartial();
        if (enumBuildPartial.isInitialized()) {
            return enumBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) enumBuildPartial);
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
        if (message instanceof Enum) {
            h((Enum) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }
}
