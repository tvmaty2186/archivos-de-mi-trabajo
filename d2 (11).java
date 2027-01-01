package com.explorestack.protobuf;

import defpackage.uk3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class d2 extends d3 implements i2 {
    public int a;
    public int b;
    public int c;
    public int d;
    public Object e;
    public Object f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f837h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f838i;
    public t4 j;
    public Object k;
    public Object l;

    public d2() {
        super(null);
        this.b = 0;
        this.c = 0;
        this.e = "";
        this.f = "";
        this.f838i = Collections.EMPTY_LIST;
        this.k = "";
        this.l = "";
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
        Field fieldBuildPartial = buildPartial();
        if (fieldBuildPartial.isInitialized()) {
            return fieldBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) fieldBuildPartial);
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Field buildPartial() {
        Field field = new Field(this, (uk3) null);
        field.kind_ = this.b;
        field.cardinality_ = this.c;
        field.number_ = this.d;
        field.name_ = this.e;
        field.typeUrl_ = this.f;
        field.oneofIndex_ = this.g;
        field.packed_ = this.f837h;
        t4 t4Var = this.j;
        if (t4Var == null) {
            if ((this.a & 1) != 0) {
                this.f838i = Collections.unmodifiableList(this.f838i);
                this.a &= -2;
            }
            field.options_ = this.f838i;
        } else {
            field.options_ = t4Var.f();
        }
        field.jsonName_ = this.k;
        field.defaultValue_ = this.l;
        onBuilt();
        return field;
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
        return (d2) mo379clone();
    }

    public final void e() {
        clear();
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = "";
        this.f = "";
        this.g = 0;
        this.f837h = false;
        t4 t4Var = this.j;
        if (t4Var == null) {
            this.f838i = Collections.EMPTY_LIST;
            this.a &= -2;
        } else {
            t4Var.g();
        }
        this.k = "";
        this.l = "";
    }

    public final t4 f() {
        if (this.j == null) {
            this.j = new t4(this.f838i, (this.a & 1) != 0, getParentForChildren(), isClean());
            this.f838i = null;
        }
        return this.j;
    }

    public final void g(Field field) {
        if (field == Field.getDefaultInstance()) {
            return;
        }
        if (field.kind_ != 0) {
            this.b = field.getKindValue();
            onChanged();
        }
        if (field.cardinality_ != 0) {
            this.c = field.getCardinalityValue();
            onChanged();
        }
        if (field.getNumber() != 0) {
            this.d = field.getNumber();
            onChanged();
        }
        if (!field.getName().isEmpty()) {
            this.e = field.name_;
            onChanged();
        }
        if (!field.getTypeUrl().isEmpty()) {
            this.f = field.typeUrl_;
            onChanged();
        }
        if (field.getOneofIndex() != 0) {
            this.g = field.getOneofIndex();
            onChanged();
        }
        if (field.getPacked()) {
            this.f837h = field.getPacked();
            onChanged();
        }
        if (this.j == null) {
            if (!field.options_.isEmpty()) {
                if (this.f838i.isEmpty()) {
                    this.f838i = field.options_;
                    this.a &= -2;
                } else {
                    if ((this.a & 1) == 0) {
                        this.f838i = new ArrayList(this.f838i);
                        this.a |= 1;
                    }
                    this.f838i.addAll(field.options_);
                }
                onChanged();
            }
        } else if (!field.options_.isEmpty()) {
            boolean zIsEmpty = this.j.b.isEmpty();
            t4 t4Var = this.j;
            if (zIsEmpty) {
                t4Var.a = null;
                this.j = null;
                this.f838i = field.options_;
                this.a &= -2;
                this.j = GeneratedMessageV3.alwaysUseFieldBuilders ? f() : null;
            } else {
                t4Var.a(field.options_);
            }
        }
        if (!field.getJsonName().isEmpty()) {
            this.k = field.jsonName_;
            onChanged();
        }
        if (!field.getDefaultValue().isEmpty()) {
            this.l = field.defaultValue_;
            onChanged();
        }
        onChanged();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final Message mo387getDefaultInstanceForType() {
        return Field.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return f5.c;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0023  */
    public final void h(j jVar, a2 a2Var) throws Throwable {
        Field field = null;
        try {
            try {
                Field field2 = (Field) Field.PARSER.parsePartialFrom(jVar, a2Var);
                if (field2 != null) {
                    g(field2);
                }
            } catch (InvalidProtocolBufferException e) {
                Field field3 = (Field) e.getUnfinishedMessage();
                try {
                    throw e.unwrapIOException();
                } catch (Throwable th) {
                    th = th;
                    field = field3;
                    if (field != null) {
                        g(field);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (field != null) {
                g(field);
            }
            throw th;
        }
    }

    @Override // com.explorestack.protobuf.d3
    public final t3 internalGetFieldAccessorTable() {
        t3 t3Var = f5.d;
        t3Var.c(Field.class, d2.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeFrom(Message message) {
        if (message instanceof Field) {
            g((Field) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeUnknownFields(k5 k5Var) {
        return (d2) mergeUnknownFields(k5Var);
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
        return Field.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final a mo379clone() {
        return (d2) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeUnknownFields(k5 k5Var) {
        return (d2) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final Message.Builder mo379clone() {
        return (d2) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final MessageLite.Builder mo379clone() {
        return (d2) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    /* JADX INFO: renamed from: clone */
    public final Object mo379clone() {
        return (d2) mo379clone();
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
        Field fieldBuildPartial = buildPartial();
        if (fieldBuildPartial.isInitialized()) {
            return fieldBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) fieldBuildPartial);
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
        if (message instanceof Field) {
            g((Field) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }
}
