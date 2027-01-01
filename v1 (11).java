package com.explorestack.protobuf;

import defpackage.ga3;
import defpackage.ha3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class v1 extends d3 implements ha3 {
    public int a;
    public Object b;
    public int c;
    public List d;
    public t4 e;

    public v1() {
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
        EnumValue enumValueBuildPartial = buildPartial();
        if (enumValueBuildPartial.isInitialized()) {
            return enumValueBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) enumValueBuildPartial);
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final EnumValue buildPartial() {
        EnumValue enumValue = new EnumValue(this, (ga3) null);
        enumValue.name_ = this.b;
        enumValue.number_ = this.c;
        t4 t4Var = this.e;
        if (t4Var == null) {
            if ((this.a & 1) != 0) {
                this.d = Collections.unmodifiableList(this.d);
                this.a &= -2;
            }
            enumValue.options_ = this.d;
        } else {
            enumValue.options_ = t4Var.f();
        }
        onBuilt();
        return enumValue;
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
        return (v1) mo379clone();
    }

    public final void e() {
        clear();
        this.b = "";
        this.c = 0;
        t4 t4Var = this.e;
        if (t4Var != null) {
            t4Var.g();
        } else {
            this.d = Collections.EMPTY_LIST;
            this.a &= -2;
        }
    }

    public final t4 f() {
        if (this.e == null) {
            this.e = new t4(this.d, (this.a & 1) != 0, getParentForChildren(), isClean());
            this.d = null;
        }
        return this.e;
    }

    public final void g(EnumValue enumValue) {
        if (enumValue == EnumValue.getDefaultInstance()) {
            return;
        }
        if (!enumValue.getName().isEmpty()) {
            this.b = enumValue.name_;
            onChanged();
        }
        if (enumValue.getNumber() != 0) {
            this.c = enumValue.getNumber();
            onChanged();
        }
        if (this.e == null) {
            if (!enumValue.options_.isEmpty()) {
                if (this.d.isEmpty()) {
                    this.d = enumValue.options_;
                    this.a &= -2;
                } else {
                    if ((this.a & 1) == 0) {
                        this.d = new ArrayList(this.d);
                        this.a |= 1;
                    }
                    this.d.addAll(enumValue.options_);
                }
                onChanged();
            }
        } else if (!enumValue.options_.isEmpty()) {
            boolean zIsEmpty = this.e.b.isEmpty();
            t4 t4Var = this.e;
            if (zIsEmpty) {
                t4Var.a = null;
                this.e = null;
                this.d = enumValue.options_;
                this.a &= -2;
                this.e = GeneratedMessageV3.alwaysUseFieldBuilders ? f() : null;
            } else {
                t4Var.a(enumValue.options_);
            }
        }
        onChanged();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final Message mo387getDefaultInstanceForType() {
        return EnumValue.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return f5.g;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0023  */
    public final void h(j jVar, a2 a2Var) throws Throwable {
        EnumValue enumValue = null;
        try {
            try {
                EnumValue enumValue2 = (EnumValue) EnumValue.PARSER.parsePartialFrom(jVar, a2Var);
                if (enumValue2 != null) {
                    g(enumValue2);
                }
            } catch (InvalidProtocolBufferException e) {
                EnumValue enumValue3 = (EnumValue) e.getUnfinishedMessage();
                try {
                    throw e.unwrapIOException();
                } catch (Throwable th) {
                    th = th;
                    enumValue = enumValue3;
                    if (enumValue != null) {
                        g(enumValue);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (enumValue != null) {
                g(enumValue);
            }
            throw th;
        }
    }

    @Override // com.explorestack.protobuf.d3
    public final t3 internalGetFieldAccessorTable() {
        t3 t3Var = f5.f845h;
        t3Var.c(EnumValue.class, v1.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeFrom(Message message) {
        if (message instanceof EnumValue) {
            g((EnumValue) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeUnknownFields(k5 k5Var) {
        return (v1) mergeUnknownFields(k5Var);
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
        return EnumValue.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final a mo379clone() {
        return (v1) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeUnknownFields(k5 k5Var) {
        return (v1) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final Message.Builder mo379clone() {
        return (v1) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final MessageLite.Builder mo379clone() {
        return (v1) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    /* JADX INFO: renamed from: clone */
    public final Object mo379clone() {
        return (v1) mo379clone();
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
        EnumValue enumValueBuildPartial = buildPartial();
        if (enumValueBuildPartial.isInitialized()) {
            return enumValueBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) enumValueBuildPartial);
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
        if (message instanceof EnumValue) {
            g((EnumValue) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }
}
