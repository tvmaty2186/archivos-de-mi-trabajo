package com.explorestack.protobuf;

import defpackage.hg2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class v0 extends f3 implements hg2 {
    public int b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public List g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public t4 f880h;

    public v0() {
        super(null);
        this.g = Collections.EMPTY_LIST;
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
        DescriptorProtos$MessageOptions descriptorProtos$MessageOptionsBuildPartial = buildPartial();
        if (descriptorProtos$MessageOptionsBuildPartial.isInitialized()) {
            return descriptorProtos$MessageOptionsBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) descriptorProtos$MessageOptionsBuildPartial);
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
        return (v0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final Message mo387getDefaultInstanceForType() {
        return DescriptorProtos$MessageOptions.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return m1.C;
    }

    @Override // com.explorestack.protobuf.d3
    public final t3 internalGetFieldAccessorTable() {
        t3 t3Var = m1.D;
        t3Var.c(DescriptorProtos$MessageOptions.class, v0.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        int i2 = 0;
        while (true) {
            t4 t4Var = this.f880h;
            if (i2 >= (t4Var == null ? this.g.size() : t4Var.b.size())) {
                return i();
            }
            t4 t4Var2 = this.f880h;
            if (!(t4Var2 == null ? (DescriptorProtos$UninterpretedOption) this.g.get(i2) : (DescriptorProtos$UninterpretedOption) t4Var2.l(i2, false)).isInitialized()) {
                return false;
            }
            i2++;
        }
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeFrom(Message message) {
        if (message instanceof DescriptorProtos$MessageOptions) {
            q((DescriptorProtos$MessageOptions) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeUnknownFields(k5 k5Var) {
        return (v0) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final DescriptorProtos$MessageOptions buildPartial() {
        int i2;
        DescriptorProtos$MessageOptions descriptorProtos$MessageOptions = new DescriptorProtos$MessageOptions(this);
        int i3 = this.b;
        if ((i3 & 1) != 0) {
            descriptorProtos$MessageOptions.messageSetWireFormat_ = this.c;
            i2 = 1;
        } else {
            i2 = 0;
        }
        if ((i3 & 2) != 0) {
            descriptorProtos$MessageOptions.noStandardDescriptorAccessor_ = this.d;
            i2 |= 2;
        }
        if ((i3 & 4) != 0) {
            descriptorProtos$MessageOptions.deprecated_ = this.e;
            i2 |= 4;
        }
        if ((i3 & 8) != 0) {
            descriptorProtos$MessageOptions.mapEntry_ = this.f;
            i2 |= 8;
        }
        t4 t4Var = this.f880h;
        if (t4Var == null) {
            if ((this.b & 16) != 0) {
                this.g = Collections.unmodifiableList(this.g);
                this.b &= -17;
            }
            descriptorProtos$MessageOptions.uninterpretedOption_ = this.g;
        } else {
            descriptorProtos$MessageOptions.uninterpretedOption_ = t4Var.f();
        }
        descriptorProtos$MessageOptions.bitField0_ = i2;
        onBuilt();
        return descriptorProtos$MessageOptions;
    }

    public final void o() {
        e();
        this.c = false;
        int i2 = this.b;
        this.d = false;
        this.e = false;
        this.f = false;
        this.b = i2 & (-16);
        t4 t4Var = this.f880h;
        if (t4Var != null) {
            t4Var.g();
        } else {
            this.g = Collections.EMPTY_LIST;
            this.b = i2 & (-32);
        }
    }

    public final t4 p() {
        if (this.f880h == null) {
            this.f880h = new t4(this.g, (this.b & 16) != 0, getParentForChildren(), isClean());
            this.g = null;
        }
        return this.f880h;
    }

    public final void q(DescriptorProtos$MessageOptions descriptorProtos$MessageOptions) {
        if (descriptorProtos$MessageOptions == DescriptorProtos$MessageOptions.getDefaultInstance()) {
            return;
        }
        if (descriptorProtos$MessageOptions.hasMessageSetWireFormat()) {
            boolean messageSetWireFormat = descriptorProtos$MessageOptions.getMessageSetWireFormat();
            this.b |= 1;
            this.c = messageSetWireFormat;
            onChanged();
        }
        if (descriptorProtos$MessageOptions.hasNoStandardDescriptorAccessor()) {
            boolean noStandardDescriptorAccessor = descriptorProtos$MessageOptions.getNoStandardDescriptorAccessor();
            this.b |= 2;
            this.d = noStandardDescriptorAccessor;
            onChanged();
        }
        if (descriptorProtos$MessageOptions.hasDeprecated()) {
            boolean deprecated = descriptorProtos$MessageOptions.getDeprecated();
            this.b |= 4;
            this.e = deprecated;
            onChanged();
        }
        if (descriptorProtos$MessageOptions.hasMapEntry()) {
            boolean mapEntry = descriptorProtos$MessageOptions.getMapEntry();
            this.b |= 8;
            this.f = mapEntry;
            onChanged();
        }
        if (this.f880h == null) {
            if (!descriptorProtos$MessageOptions.uninterpretedOption_.isEmpty()) {
                if (this.g.isEmpty()) {
                    this.g = descriptorProtos$MessageOptions.uninterpretedOption_;
                    this.b &= -17;
                } else {
                    if ((this.b & 16) == 0) {
                        this.g = new ArrayList(this.g);
                        this.b |= 16;
                    }
                    this.g.addAll(descriptorProtos$MessageOptions.uninterpretedOption_);
                }
                onChanged();
            }
        } else if (!descriptorProtos$MessageOptions.uninterpretedOption_.isEmpty()) {
            boolean zIsEmpty = this.f880h.b.isEmpty();
            t4 t4Var = this.f880h;
            if (zIsEmpty) {
                t4Var.a = null;
                this.f880h = null;
                this.g = descriptorProtos$MessageOptions.uninterpretedOption_;
                this.b &= -17;
                this.f880h = GeneratedMessageV3.alwaysUseFieldBuilders ? p() : null;
            } else {
                t4Var.a(descriptorProtos$MessageOptions.uninterpretedOption_);
            }
        }
        j(descriptorProtos$MessageOptions);
        onChanged();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    public final void r(j jVar, a2 a2Var) throws Throwable {
        DescriptorProtos$MessageOptions descriptorProtos$MessageOptions = null;
        try {
            try {
                DescriptorProtos$MessageOptions descriptorProtos$MessageOptions2 = (DescriptorProtos$MessageOptions) DescriptorProtos$MessageOptions.PARSER.parsePartialFrom(jVar, a2Var);
                if (descriptorProtos$MessageOptions2 != null) {
                    q(descriptorProtos$MessageOptions2);
                }
            } catch (InvalidProtocolBufferException e) {
                DescriptorProtos$MessageOptions descriptorProtos$MessageOptions3 = (DescriptorProtos$MessageOptions) e.getUnfinishedMessage();
                try {
                    throw e.unwrapIOException();
                } catch (Throwable th) {
                    th = th;
                    descriptorProtos$MessageOptions = descriptorProtos$MessageOptions3;
                    if (descriptorProtos$MessageOptions != null) {
                        q(descriptorProtos$MessageOptions);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (descriptorProtos$MessageOptions != null) {
                q(descriptorProtos$MessageOptions);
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
        return DescriptorProtos$MessageOptions.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final a mo379clone() {
        return (v0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeUnknownFields(k5 k5Var) {
        return (v0) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final Message.Builder mo379clone() {
        return (v0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final MessageLite.Builder mo379clone() {
        return (v0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    /* JADX INFO: renamed from: clone */
    public final Object mo379clone() {
        return (v0) mo379clone();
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
        DescriptorProtos$MessageOptions descriptorProtos$MessageOptionsBuildPartial = buildPartial();
        if (descriptorProtos$MessageOptionsBuildPartial.isInitialized()) {
            return descriptorProtos$MessageOptionsBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) descriptorProtos$MessageOptionsBuildPartial);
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
        if (message instanceof DescriptorProtos$MessageOptions) {
            q((DescriptorProtos$MessageOptions) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }
}
