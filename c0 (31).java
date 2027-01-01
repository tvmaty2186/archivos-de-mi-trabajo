package com.explorestack.protobuf;

import defpackage.vf2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class c0 extends f3 implements vf2 {
    public int b;
    public boolean c;
    public List d;
    public t4 e;

    public c0() {
        super(null);
        this.d = Collections.EMPTY_LIST;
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
        DescriptorProtos$EnumValueOptions descriptorProtos$EnumValueOptionsBuildPartial = buildPartial();
        if (descriptorProtos$EnumValueOptionsBuildPartial.isInitialized()) {
            return descriptorProtos$EnumValueOptionsBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) descriptorProtos$EnumValueOptionsBuildPartial);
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
        return (c0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final Message mo387getDefaultInstanceForType() {
        return DescriptorProtos$EnumValueOptions.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return m1.K;
    }

    @Override // com.explorestack.protobuf.d3
    public final t3 internalGetFieldAccessorTable() {
        t3 t3Var = m1.L;
        t3Var.c(DescriptorProtos$EnumValueOptions.class, c0.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        int i2 = 0;
        while (true) {
            t4 t4Var = this.e;
            if (i2 >= (t4Var == null ? this.d.size() : t4Var.b.size())) {
                return i();
            }
            t4 t4Var2 = this.e;
            if (!(t4Var2 == null ? (DescriptorProtos$UninterpretedOption) this.d.get(i2) : (DescriptorProtos$UninterpretedOption) t4Var2.l(i2, false)).isInitialized()) {
                return false;
            }
            i2++;
        }
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeFrom(Message message) {
        if (message instanceof DescriptorProtos$EnumValueOptions) {
            q((DescriptorProtos$EnumValueOptions) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeUnknownFields(k5 k5Var) {
        return (c0) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final DescriptorProtos$EnumValueOptions buildPartial() {
        DescriptorProtos$EnumValueOptions descriptorProtos$EnumValueOptions = new DescriptorProtos$EnumValueOptions(this);
        int i2 = 1;
        if ((this.b & 1) != 0) {
            descriptorProtos$EnumValueOptions.deprecated_ = this.c;
        } else {
            i2 = 0;
        }
        t4 t4Var = this.e;
        if (t4Var == null) {
            if ((this.b & 2) != 0) {
                this.d = Collections.unmodifiableList(this.d);
                this.b &= -3;
            }
            descriptorProtos$EnumValueOptions.uninterpretedOption_ = this.d;
        } else {
            descriptorProtos$EnumValueOptions.uninterpretedOption_ = t4Var.f();
        }
        descriptorProtos$EnumValueOptions.bitField0_ = i2;
        onBuilt();
        return descriptorProtos$EnumValueOptions;
    }

    public final void o() {
        e();
        this.c = false;
        int i2 = this.b;
        this.b = i2 & (-2);
        t4 t4Var = this.e;
        if (t4Var != null) {
            t4Var.g();
        } else {
            this.d = Collections.EMPTY_LIST;
            this.b = i2 & (-4);
        }
    }

    public final t4 p() {
        if (this.e == null) {
            this.e = new t4(this.d, (this.b & 2) != 0, getParentForChildren(), isClean());
            this.d = null;
        }
        return this.e;
    }

    public final void q(DescriptorProtos$EnumValueOptions descriptorProtos$EnumValueOptions) {
        if (descriptorProtos$EnumValueOptions == DescriptorProtos$EnumValueOptions.getDefaultInstance()) {
            return;
        }
        if (descriptorProtos$EnumValueOptions.hasDeprecated()) {
            boolean deprecated = descriptorProtos$EnumValueOptions.getDeprecated();
            this.b |= 1;
            this.c = deprecated;
            onChanged();
        }
        if (this.e == null) {
            if (!descriptorProtos$EnumValueOptions.uninterpretedOption_.isEmpty()) {
                if (this.d.isEmpty()) {
                    this.d = descriptorProtos$EnumValueOptions.uninterpretedOption_;
                    this.b &= -3;
                } else {
                    if ((this.b & 2) == 0) {
                        this.d = new ArrayList(this.d);
                        this.b |= 2;
                    }
                    this.d.addAll(descriptorProtos$EnumValueOptions.uninterpretedOption_);
                }
                onChanged();
            }
        } else if (!descriptorProtos$EnumValueOptions.uninterpretedOption_.isEmpty()) {
            boolean zIsEmpty = this.e.b.isEmpty();
            t4 t4Var = this.e;
            if (zIsEmpty) {
                t4Var.a = null;
                this.e = null;
                this.d = descriptorProtos$EnumValueOptions.uninterpretedOption_;
                this.b &= -3;
                this.e = GeneratedMessageV3.alwaysUseFieldBuilders ? p() : null;
            } else {
                t4Var.a(descriptorProtos$EnumValueOptions.uninterpretedOption_);
            }
        }
        j(descriptorProtos$EnumValueOptions);
        onChanged();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    public final void r(j jVar, a2 a2Var) throws Throwable {
        DescriptorProtos$EnumValueOptions descriptorProtos$EnumValueOptions = null;
        try {
            try {
                DescriptorProtos$EnumValueOptions descriptorProtos$EnumValueOptions2 = (DescriptorProtos$EnumValueOptions) DescriptorProtos$EnumValueOptions.PARSER.parsePartialFrom(jVar, a2Var);
                if (descriptorProtos$EnumValueOptions2 != null) {
                    q(descriptorProtos$EnumValueOptions2);
                }
            } catch (InvalidProtocolBufferException e) {
                DescriptorProtos$EnumValueOptions descriptorProtos$EnumValueOptions3 = (DescriptorProtos$EnumValueOptions) e.getUnfinishedMessage();
                try {
                    throw e.unwrapIOException();
                } catch (Throwable th) {
                    th = th;
                    descriptorProtos$EnumValueOptions = descriptorProtos$EnumValueOptions3;
                    if (descriptorProtos$EnumValueOptions != null) {
                        q(descriptorProtos$EnumValueOptions);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (descriptorProtos$EnumValueOptions != null) {
                q(descriptorProtos$EnumValueOptions);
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
        return DescriptorProtos$EnumValueOptions.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final a mo379clone() {
        return (c0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeUnknownFields(k5 k5Var) {
        return (c0) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final Message.Builder mo379clone() {
        return (c0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final MessageLite.Builder mo379clone() {
        return (c0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    /* JADX INFO: renamed from: clone */
    public final Object mo379clone() {
        return (c0) mo379clone();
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
        DescriptorProtos$EnumValueOptions descriptorProtos$EnumValueOptionsBuildPartial = buildPartial();
        if (descriptorProtos$EnumValueOptionsBuildPartial.isInitialized()) {
            return descriptorProtos$EnumValueOptionsBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) descriptorProtos$EnumValueOptionsBuildPartial);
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
        if (message instanceof DescriptorProtos$EnumValueOptions) {
            q((DescriptorProtos$EnumValueOptions) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }
}
