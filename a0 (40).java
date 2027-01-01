package com.explorestack.protobuf;

import defpackage.rf2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class a0 extends f3 implements rf2 {
    public int b;
    public boolean c;
    public boolean d;
    public List e;
    public t4 f;

    public a0() {
        super(null);
        this.e = Collections.EMPTY_LIST;
        if (GeneratedMessageV3.alwaysUseFieldBuilders) {
            p();
        }
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        c(fieldDescriptor, obj);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final Message build() {
        DescriptorProtos$EnumOptions descriptorProtos$EnumOptionsBuildPartial = buildPartial();
        if (descriptorProtos$EnumOptionsBuildPartial.isInitialized()) {
            return descriptorProtos$EnumOptionsBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) descriptorProtos$EnumOptionsBuildPartial);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ AbstractMessage.Builder clear() {
        o();
        return this;
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
        f(fieldDescriptor);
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
        return (a0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final Message mo387getDefaultInstanceForType() {
        return DescriptorProtos$EnumOptions.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return m1.I;
    }

    @Override // com.explorestack.protobuf.d3
    public final t3 internalGetFieldAccessorTable() {
        t3 t3Var = m1.J;
        t3Var.c(DescriptorProtos$EnumOptions.class, a0.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        int i2 = 0;
        while (true) {
            t4 t4Var = this.f;
            if (i2 >= (t4Var == null ? this.e.size() : t4Var.b.size())) {
                return i();
            }
            t4 t4Var2 = this.f;
            if (!(t4Var2 == null ? (DescriptorProtos$UninterpretedOption) this.e.get(i2) : (DescriptorProtos$UninterpretedOption) t4Var2.l(i2, false)).isInitialized()) {
                return false;
            }
            i2++;
        }
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeFrom(Message message) {
        if (message instanceof DescriptorProtos$EnumOptions) {
            q((DescriptorProtos$EnumOptions) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeUnknownFields(k5 k5Var) {
        return (a0) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final DescriptorProtos$EnumOptions buildPartial() {
        int i2;
        DescriptorProtos$EnumOptions descriptorProtos$EnumOptions = new DescriptorProtos$EnumOptions(this);
        int i3 = this.b;
        if ((i3 & 1) != 0) {
            descriptorProtos$EnumOptions.allowAlias_ = this.c;
            i2 = 1;
        } else {
            i2 = 0;
        }
        if ((i3 & 2) != 0) {
            descriptorProtos$EnumOptions.deprecated_ = this.d;
            i2 |= 2;
        }
        t4 t4Var = this.f;
        if (t4Var == null) {
            if ((this.b & 4) != 0) {
                this.e = Collections.unmodifiableList(this.e);
                this.b &= -5;
            }
            descriptorProtos$EnumOptions.uninterpretedOption_ = this.e;
        } else {
            descriptorProtos$EnumOptions.uninterpretedOption_ = t4Var.f();
        }
        descriptorProtos$EnumOptions.bitField0_ = i2;
        onBuilt();
        return descriptorProtos$EnumOptions;
    }

    public final void o() {
        e();
        this.c = false;
        int i2 = this.b;
        this.d = false;
        this.b = i2 & (-4);
        t4 t4Var = this.f;
        if (t4Var != null) {
            t4Var.g();
        } else {
            this.e = Collections.EMPTY_LIST;
            this.b = i2 & (-8);
        }
    }

    public final t4 p() {
        if (this.f == null) {
            this.f = new t4(this.e, (this.b & 4) != 0, getParentForChildren(), isClean());
            this.e = null;
        }
        return this.f;
    }

    public final void q(DescriptorProtos$EnumOptions descriptorProtos$EnumOptions) {
        if (descriptorProtos$EnumOptions == DescriptorProtos$EnumOptions.getDefaultInstance()) {
            return;
        }
        if (descriptorProtos$EnumOptions.hasAllowAlias()) {
            boolean allowAlias = descriptorProtos$EnumOptions.getAllowAlias();
            this.b |= 1;
            this.c = allowAlias;
            onChanged();
        }
        if (descriptorProtos$EnumOptions.hasDeprecated()) {
            boolean deprecated = descriptorProtos$EnumOptions.getDeprecated();
            this.b |= 2;
            this.d = deprecated;
            onChanged();
        }
        if (this.f == null) {
            if (!descriptorProtos$EnumOptions.uninterpretedOption_.isEmpty()) {
                if (this.e.isEmpty()) {
                    this.e = descriptorProtos$EnumOptions.uninterpretedOption_;
                    this.b &= -5;
                } else {
                    if ((this.b & 4) == 0) {
                        this.e = new ArrayList(this.e);
                        this.b |= 4;
                    }
                    this.e.addAll(descriptorProtos$EnumOptions.uninterpretedOption_);
                }
                onChanged();
            }
        } else if (!descriptorProtos$EnumOptions.uninterpretedOption_.isEmpty()) {
            boolean zIsEmpty = this.f.b.isEmpty();
            t4 t4Var = this.f;
            if (zIsEmpty) {
                t4Var.a = null;
                this.f = null;
                this.e = descriptorProtos$EnumOptions.uninterpretedOption_;
                this.b &= -5;
                this.f = GeneratedMessageV3.alwaysUseFieldBuilders ? p() : null;
            } else {
                t4Var.a(descriptorProtos$EnumOptions.uninterpretedOption_);
            }
        }
        j(descriptorProtos$EnumOptions);
        onChanged();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    public final void r(j jVar, a2 a2Var) throws Throwable {
        DescriptorProtos$EnumOptions descriptorProtos$EnumOptions = null;
        try {
            try {
                DescriptorProtos$EnumOptions descriptorProtos$EnumOptions2 = (DescriptorProtos$EnumOptions) DescriptorProtos$EnumOptions.PARSER.parsePartialFrom(jVar, a2Var);
                if (descriptorProtos$EnumOptions2 != null) {
                    q(descriptorProtos$EnumOptions2);
                }
            } catch (InvalidProtocolBufferException e) {
                DescriptorProtos$EnumOptions descriptorProtos$EnumOptions3 = (DescriptorProtos$EnumOptions) e.getUnfinishedMessage();
                try {
                    throw e.unwrapIOException();
                } catch (Throwable th) {
                    th = th;
                    descriptorProtos$EnumOptions = descriptorProtos$EnumOptions3;
                    if (descriptorProtos$EnumOptions != null) {
                        q(descriptorProtos$EnumOptions);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (descriptorProtos$EnumOptions != null) {
                q(descriptorProtos$EnumOptions);
            }
            throw th;
        }
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        k(fieldDescriptor, obj);
        return this;
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
        l(fieldDescriptor, i2, obj);
        return this;
    }

    @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.Message.Builder
    public final d3 setUnknownFields(k5 k5Var) {
        super.setUnknownFields(k5Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ Message.Builder clear() {
        o();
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
        o();
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final MessageLite mo387getDefaultInstanceForType() {
        return DescriptorProtos$EnumOptions.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final a mo379clone() {
        return (a0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeUnknownFields(k5 k5Var) {
        return (a0) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final Message.Builder mo379clone() {
        return (a0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final MessageLite.Builder mo379clone() {
        return (a0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    /* JADX INFO: renamed from: clone */
    public final Object mo379clone() {
        return (a0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ a mergeFrom(j jVar, a2 a2Var) throws Throwable {
        r(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ Message.Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
        r(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final MessageLite build() {
        DescriptorProtos$EnumOptions descriptorProtos$EnumOptionsBuildPartial = buildPartial();
        if (descriptorProtos$EnumOptionsBuildPartial.isInitialized()) {
            return descriptorProtos$EnumOptionsBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) descriptorProtos$EnumOptionsBuildPartial);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ MessageLite.Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
        r(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ AbstractMessage.Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
        r(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeFrom(Message message) {
        if (message instanceof DescriptorProtos$EnumOptions) {
            q((DescriptorProtos$EnumOptions) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }
}
