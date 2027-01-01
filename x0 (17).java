package com.explorestack.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class x0 extends f3 implements z0 {
    public int b;
    public boolean c;
    public int d;
    public List e;
    public t4 f;

    public x0() {
        super(null);
        this.d = 0;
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
        DescriptorProtos$MethodOptions descriptorProtos$MethodOptionsBuildPartial = buildPartial();
        if (descriptorProtos$MethodOptionsBuildPartial.isInitialized()) {
            return descriptorProtos$MethodOptionsBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) descriptorProtos$MethodOptionsBuildPartial);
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
        return (x0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final Message mo387getDefaultInstanceForType() {
        return DescriptorProtos$MethodOptions.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return m1.O;
    }

    @Override // com.explorestack.protobuf.d3
    public final t3 internalGetFieldAccessorTable() {
        t3 t3Var = m1.P;
        t3Var.c(DescriptorProtos$MethodOptions.class, x0.class);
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
        if (message instanceof DescriptorProtos$MethodOptions) {
            q((DescriptorProtos$MethodOptions) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeUnknownFields(k5 k5Var) {
        return (x0) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final DescriptorProtos$MethodOptions buildPartial() {
        int i2;
        DescriptorProtos$MethodOptions descriptorProtos$MethodOptions = new DescriptorProtos$MethodOptions(this);
        int i3 = this.b;
        if ((i3 & 1) != 0) {
            descriptorProtos$MethodOptions.deprecated_ = this.c;
            i2 = 1;
        } else {
            i2 = 0;
        }
        if ((i3 & 2) != 0) {
            i2 |= 2;
        }
        descriptorProtos$MethodOptions.idempotencyLevel_ = this.d;
        t4 t4Var = this.f;
        if (t4Var == null) {
            if ((this.b & 4) != 0) {
                this.e = Collections.unmodifiableList(this.e);
                this.b &= -5;
            }
            descriptorProtos$MethodOptions.uninterpretedOption_ = this.e;
        } else {
            descriptorProtos$MethodOptions.uninterpretedOption_ = t4Var.f();
        }
        descriptorProtos$MethodOptions.bitField0_ = i2;
        onBuilt();
        return descriptorProtos$MethodOptions;
    }

    public final void o() {
        e();
        this.c = false;
        int i2 = this.b;
        this.d = 0;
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

    public final void q(DescriptorProtos$MethodOptions descriptorProtos$MethodOptions) {
        if (descriptorProtos$MethodOptions == DescriptorProtos$MethodOptions.getDefaultInstance()) {
            return;
        }
        if (descriptorProtos$MethodOptions.hasDeprecated()) {
            boolean deprecated = descriptorProtos$MethodOptions.getDeprecated();
            this.b |= 1;
            this.c = deprecated;
            onChanged();
        }
        if (descriptorProtos$MethodOptions.hasIdempotencyLevel()) {
            DescriptorProtos$MethodOptions.IdempotencyLevel idempotencyLevel = descriptorProtos$MethodOptions.getIdempotencyLevel();
            idempotencyLevel.getClass();
            this.b |= 2;
            this.d = idempotencyLevel.getNumber();
            onChanged();
        }
        if (this.f == null) {
            if (!descriptorProtos$MethodOptions.uninterpretedOption_.isEmpty()) {
                if (this.e.isEmpty()) {
                    this.e = descriptorProtos$MethodOptions.uninterpretedOption_;
                    this.b &= -5;
                } else {
                    if ((this.b & 4) == 0) {
                        this.e = new ArrayList(this.e);
                        this.b |= 4;
                    }
                    this.e.addAll(descriptorProtos$MethodOptions.uninterpretedOption_);
                }
                onChanged();
            }
        } else if (!descriptorProtos$MethodOptions.uninterpretedOption_.isEmpty()) {
            boolean zIsEmpty = this.f.b.isEmpty();
            t4 t4Var = this.f;
            if (zIsEmpty) {
                t4Var.a = null;
                this.f = null;
                this.e = descriptorProtos$MethodOptions.uninterpretedOption_;
                this.b &= -5;
                this.f = GeneratedMessageV3.alwaysUseFieldBuilders ? p() : null;
            } else {
                t4Var.a(descriptorProtos$MethodOptions.uninterpretedOption_);
            }
        }
        j(descriptorProtos$MethodOptions);
        onChanged();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    public final void r(j jVar, a2 a2Var) throws Throwable {
        DescriptorProtos$MethodOptions descriptorProtos$MethodOptions = null;
        try {
            try {
                DescriptorProtos$MethodOptions descriptorProtos$MethodOptions2 = (DescriptorProtos$MethodOptions) DescriptorProtos$MethodOptions.PARSER.parsePartialFrom(jVar, a2Var);
                if (descriptorProtos$MethodOptions2 != null) {
                    q(descriptorProtos$MethodOptions2);
                }
            } catch (InvalidProtocolBufferException e) {
                DescriptorProtos$MethodOptions descriptorProtos$MethodOptions3 = (DescriptorProtos$MethodOptions) e.getUnfinishedMessage();
                try {
                    throw e.unwrapIOException();
                } catch (Throwable th) {
                    th = th;
                    descriptorProtos$MethodOptions = descriptorProtos$MethodOptions3;
                    if (descriptorProtos$MethodOptions != null) {
                        q(descriptorProtos$MethodOptions);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (descriptorProtos$MethodOptions != null) {
                q(descriptorProtos$MethodOptions);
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
        return DescriptorProtos$MethodOptions.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final a mo379clone() {
        return (x0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeUnknownFields(k5 k5Var) {
        return (x0) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final Message.Builder mo379clone() {
        return (x0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final MessageLite.Builder mo379clone() {
        return (x0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    /* JADX INFO: renamed from: clone */
    public final Object mo379clone() {
        return (x0) mo379clone();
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
        DescriptorProtos$MethodOptions descriptorProtos$MethodOptionsBuildPartial = buildPartial();
        if (descriptorProtos$MethodOptionsBuildPartial.isInitialized()) {
            return descriptorProtos$MethodOptionsBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) descriptorProtos$MethodOptionsBuildPartial);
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
        if (message instanceof DescriptorProtos$MethodOptions) {
            q((DescriptorProtos$MethodOptions) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }
}
