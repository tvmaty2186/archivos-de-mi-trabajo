package com.explorestack.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class i0 extends f3 implements l0 {
    public int b;
    public int c;
    public boolean d;
    public int e;
    public boolean f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f853h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f854i;
    public t4 j;

    public i0() {
        super(null);
        this.c = 0;
        this.e = 0;
        this.f854i = Collections.EMPTY_LIST;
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
        DescriptorProtos$FieldOptions descriptorProtos$FieldOptionsBuildPartial = buildPartial();
        if (descriptorProtos$FieldOptionsBuildPartial.isInitialized()) {
            return descriptorProtos$FieldOptionsBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) descriptorProtos$FieldOptionsBuildPartial);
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
        return (i0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final Message mo387getDefaultInstanceForType() {
        return DescriptorProtos$FieldOptions.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return m1.E;
    }

    @Override // com.explorestack.protobuf.d3
    public final t3 internalGetFieldAccessorTable() {
        t3 t3Var = m1.F;
        t3Var.c(DescriptorProtos$FieldOptions.class, i0.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        int i2 = 0;
        while (true) {
            t4 t4Var = this.j;
            if (i2 >= (t4Var == null ? this.f854i.size() : t4Var.b.size())) {
                return i();
            }
            t4 t4Var2 = this.j;
            if (!(t4Var2 == null ? (DescriptorProtos$UninterpretedOption) this.f854i.get(i2) : (DescriptorProtos$UninterpretedOption) t4Var2.l(i2, false)).isInitialized()) {
                return false;
            }
            i2++;
        }
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeFrom(Message message) {
        if (message instanceof DescriptorProtos$FieldOptions) {
            q((DescriptorProtos$FieldOptions) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeUnknownFields(k5 k5Var) {
        return (i0) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final DescriptorProtos$FieldOptions buildPartial() {
        DescriptorProtos$FieldOptions descriptorProtos$FieldOptions = new DescriptorProtos$FieldOptions(this);
        int i2 = this.b;
        int i3 = (i2 & 1) != 0 ? 1 : 0;
        descriptorProtos$FieldOptions.ctype_ = this.c;
        if ((i2 & 2) != 0) {
            descriptorProtos$FieldOptions.packed_ = this.d;
            i3 |= 2;
        }
        if ((i2 & 4) != 0) {
            i3 |= 4;
        }
        descriptorProtos$FieldOptions.jstype_ = this.e;
        if ((i2 & 8) != 0) {
            descriptorProtos$FieldOptions.lazy_ = this.f;
            i3 |= 8;
        }
        if ((i2 & 16) != 0) {
            descriptorProtos$FieldOptions.deprecated_ = this.g;
            i3 |= 16;
        }
        if ((i2 & 32) != 0) {
            descriptorProtos$FieldOptions.weak_ = this.f853h;
            i3 |= 32;
        }
        t4 t4Var = this.j;
        if (t4Var == null) {
            if ((this.b & 64) != 0) {
                this.f854i = Collections.unmodifiableList(this.f854i);
                this.b &= -65;
            }
            descriptorProtos$FieldOptions.uninterpretedOption_ = this.f854i;
        } else {
            descriptorProtos$FieldOptions.uninterpretedOption_ = t4Var.f();
        }
        descriptorProtos$FieldOptions.bitField0_ = i3;
        onBuilt();
        return descriptorProtos$FieldOptions;
    }

    public final void o() {
        e();
        this.c = 0;
        int i2 = this.b;
        this.d = false;
        this.e = 0;
        this.f = false;
        this.g = false;
        this.f853h = false;
        this.b = i2 & (-64);
        t4 t4Var = this.j;
        if (t4Var != null) {
            t4Var.g();
        } else {
            this.f854i = Collections.EMPTY_LIST;
            this.b = i2 & (-128);
        }
    }

    public final t4 p() {
        if (this.j == null) {
            this.j = new t4(this.f854i, (this.b & 64) != 0, getParentForChildren(), isClean());
            this.f854i = null;
        }
        return this.j;
    }

    public final void q(DescriptorProtos$FieldOptions descriptorProtos$FieldOptions) {
        if (descriptorProtos$FieldOptions == DescriptorProtos$FieldOptions.getDefaultInstance()) {
            return;
        }
        if (descriptorProtos$FieldOptions.hasCtype()) {
            DescriptorProtos$FieldOptions.CType ctype = descriptorProtos$FieldOptions.getCtype();
            ctype.getClass();
            this.b |= 1;
            this.c = ctype.getNumber();
            onChanged();
        }
        if (descriptorProtos$FieldOptions.hasPacked()) {
            boolean packed = descriptorProtos$FieldOptions.getPacked();
            this.b |= 2;
            this.d = packed;
            onChanged();
        }
        if (descriptorProtos$FieldOptions.hasJstype()) {
            DescriptorProtos$FieldOptions.JSType jstype = descriptorProtos$FieldOptions.getJstype();
            jstype.getClass();
            this.b |= 4;
            this.e = jstype.getNumber();
            onChanged();
        }
        if (descriptorProtos$FieldOptions.hasLazy()) {
            boolean lazy = descriptorProtos$FieldOptions.getLazy();
            this.b |= 8;
            this.f = lazy;
            onChanged();
        }
        if (descriptorProtos$FieldOptions.hasDeprecated()) {
            boolean deprecated = descriptorProtos$FieldOptions.getDeprecated();
            this.b |= 16;
            this.g = deprecated;
            onChanged();
        }
        if (descriptorProtos$FieldOptions.hasWeak()) {
            boolean weak = descriptorProtos$FieldOptions.getWeak();
            this.b |= 32;
            this.f853h = weak;
            onChanged();
        }
        if (this.j == null) {
            if (!descriptorProtos$FieldOptions.uninterpretedOption_.isEmpty()) {
                if (this.f854i.isEmpty()) {
                    this.f854i = descriptorProtos$FieldOptions.uninterpretedOption_;
                    this.b &= -65;
                } else {
                    if ((this.b & 64) == 0) {
                        this.f854i = new ArrayList(this.f854i);
                        this.b |= 64;
                    }
                    this.f854i.addAll(descriptorProtos$FieldOptions.uninterpretedOption_);
                }
                onChanged();
            }
        } else if (!descriptorProtos$FieldOptions.uninterpretedOption_.isEmpty()) {
            boolean zIsEmpty = this.j.b.isEmpty();
            t4 t4Var = this.j;
            if (zIsEmpty) {
                t4Var.a = null;
                this.j = null;
                this.f854i = descriptorProtos$FieldOptions.uninterpretedOption_;
                this.b &= -65;
                this.j = GeneratedMessageV3.alwaysUseFieldBuilders ? p() : null;
            } else {
                t4Var.a(descriptorProtos$FieldOptions.uninterpretedOption_);
            }
        }
        j(descriptorProtos$FieldOptions);
        onChanged();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    public final void r(j jVar, a2 a2Var) throws Throwable {
        DescriptorProtos$FieldOptions descriptorProtos$FieldOptions = null;
        try {
            try {
                DescriptorProtos$FieldOptions descriptorProtos$FieldOptions2 = (DescriptorProtos$FieldOptions) DescriptorProtos$FieldOptions.PARSER.parsePartialFrom(jVar, a2Var);
                if (descriptorProtos$FieldOptions2 != null) {
                    q(descriptorProtos$FieldOptions2);
                }
            } catch (InvalidProtocolBufferException e) {
                DescriptorProtos$FieldOptions descriptorProtos$FieldOptions3 = (DescriptorProtos$FieldOptions) e.getUnfinishedMessage();
                try {
                    throw e.unwrapIOException();
                } catch (Throwable th) {
                    th = th;
                    descriptorProtos$FieldOptions = descriptorProtos$FieldOptions3;
                    if (descriptorProtos$FieldOptions != null) {
                        q(descriptorProtos$FieldOptions);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (descriptorProtos$FieldOptions != null) {
                q(descriptorProtos$FieldOptions);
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
        return DescriptorProtos$FieldOptions.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final a mo379clone() {
        return (i0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeUnknownFields(k5 k5Var) {
        return (i0) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final Message.Builder mo379clone() {
        return (i0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final MessageLite.Builder mo379clone() {
        return (i0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    /* JADX INFO: renamed from: clone */
    public final Object mo379clone() {
        return (i0) mo379clone();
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
        DescriptorProtos$FieldOptions descriptorProtos$FieldOptionsBuildPartial = buildPartial();
        if (descriptorProtos$FieldOptionsBuildPartial.isInitialized()) {
            return descriptorProtos$FieldOptionsBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) descriptorProtos$FieldOptionsBuildPartial);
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
        if (message instanceof DescriptorProtos$FieldOptions) {
            q((DescriptorProtos$FieldOptions) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }
}
