package com.explorestack.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class i1 extends d3 implements l1 {
    public int a;
    public List b;
    public t4 c;
    public Object d;
    public long e;
    public long f;
    public double g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ByteString f855h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f856i;

    public i1() {
        super(null);
        this.b = Collections.EMPTY_LIST;
        this.d = "";
        this.f855h = ByteString.EMPTY;
        this.f856i = "";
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
        DescriptorProtos$UninterpretedOption descriptorProtos$UninterpretedOptionBuildPartial = buildPartial();
        if (descriptorProtos$UninterpretedOptionBuildPartial.isInitialized()) {
            return descriptorProtos$UninterpretedOptionBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) descriptorProtos$UninterpretedOptionBuildPartial);
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final DescriptorProtos$UninterpretedOption buildPartial() {
        DescriptorProtos$UninterpretedOption descriptorProtos$UninterpretedOption = new DescriptorProtos$UninterpretedOption(this);
        int i2 = this.a;
        t4 t4Var = this.c;
        if (t4Var == null) {
            if ((i2 & 1) != 0) {
                this.b = Collections.unmodifiableList(this.b);
                this.a &= -2;
            }
            descriptorProtos$UninterpretedOption.name_ = this.b;
        } else {
            descriptorProtos$UninterpretedOption.name_ = t4Var.f();
        }
        int i3 = (i2 & 2) != 0 ? 1 : 0;
        descriptorProtos$UninterpretedOption.identifierValue_ = this.d;
        if ((i2 & 4) != 0) {
            descriptorProtos$UninterpretedOption.positiveIntValue_ = this.e;
            i3 |= 2;
        }
        if ((i2 & 8) != 0) {
            descriptorProtos$UninterpretedOption.negativeIntValue_ = this.f;
            i3 |= 4;
        }
        if ((i2 & 16) != 0) {
            descriptorProtos$UninterpretedOption.doubleValue_ = this.g;
            i3 |= 8;
        }
        if ((i2 & 32) != 0) {
            i3 |= 16;
        }
        descriptorProtos$UninterpretedOption.stringValue_ = this.f855h;
        if ((i2 & 64) != 0) {
            i3 |= 32;
        }
        descriptorProtos$UninterpretedOption.aggregateValue_ = this.f856i;
        descriptorProtos$UninterpretedOption.bitField0_ = i3;
        onBuilt();
        return descriptorProtos$UninterpretedOption;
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
        return (i1) mo379clone();
    }

    public final void e() {
        clear();
        t4 t4Var = this.c;
        if (t4Var == null) {
            this.b = Collections.EMPTY_LIST;
            this.a &= -2;
        } else {
            t4Var.g();
        }
        this.d = "";
        int i2 = this.a;
        this.e = 0L;
        this.f = 0L;
        this.g = 0.0d;
        this.a = i2 & (-31);
        this.f855h = ByteString.EMPTY;
        this.f856i = "";
        this.a = i2 & (-127);
    }

    public final t4 f() {
        if (this.c == null) {
            this.c = new t4(this.b, (this.a & 1) != 0, getParentForChildren(), isClean());
            this.b = null;
        }
        return this.c;
    }

    public final void g(DescriptorProtos$UninterpretedOption descriptorProtos$UninterpretedOption) {
        if (descriptorProtos$UninterpretedOption == DescriptorProtos$UninterpretedOption.getDefaultInstance()) {
            return;
        }
        if (this.c == null) {
            if (!descriptorProtos$UninterpretedOption.name_.isEmpty()) {
                if (this.b.isEmpty()) {
                    this.b = descriptorProtos$UninterpretedOption.name_;
                    this.a &= -2;
                } else {
                    if ((this.a & 1) == 0) {
                        this.b = new ArrayList(this.b);
                        this.a |= 1;
                    }
                    this.b.addAll(descriptorProtos$UninterpretedOption.name_);
                }
                onChanged();
            }
        } else if (!descriptorProtos$UninterpretedOption.name_.isEmpty()) {
            boolean zIsEmpty = this.c.b.isEmpty();
            t4 t4Var = this.c;
            if (zIsEmpty) {
                t4Var.a = null;
                this.c = null;
                this.b = descriptorProtos$UninterpretedOption.name_;
                this.a &= -2;
                this.c = GeneratedMessageV3.alwaysUseFieldBuilders ? f() : null;
            } else {
                t4Var.a(descriptorProtos$UninterpretedOption.name_);
            }
        }
        if (descriptorProtos$UninterpretedOption.hasIdentifierValue()) {
            this.a |= 2;
            this.d = descriptorProtos$UninterpretedOption.identifierValue_;
            onChanged();
        }
        if (descriptorProtos$UninterpretedOption.hasPositiveIntValue()) {
            long positiveIntValue = descriptorProtos$UninterpretedOption.getPositiveIntValue();
            this.a |= 4;
            this.e = positiveIntValue;
            onChanged();
        }
        if (descriptorProtos$UninterpretedOption.hasNegativeIntValue()) {
            long negativeIntValue = descriptorProtos$UninterpretedOption.getNegativeIntValue();
            this.a |= 8;
            this.f = negativeIntValue;
            onChanged();
        }
        if (descriptorProtos$UninterpretedOption.hasDoubleValue()) {
            double doubleValue = descriptorProtos$UninterpretedOption.getDoubleValue();
            this.a |= 16;
            this.g = doubleValue;
            onChanged();
        }
        if (descriptorProtos$UninterpretedOption.hasStringValue()) {
            ByteString stringValue = descriptorProtos$UninterpretedOption.getStringValue();
            stringValue.getClass();
            this.a |= 32;
            this.f855h = stringValue;
            onChanged();
        }
        if (descriptorProtos$UninterpretedOption.hasAggregateValue()) {
            this.a |= 64;
            this.f856i = descriptorProtos$UninterpretedOption.aggregateValue_;
            onChanged();
        }
        onChanged();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final Message mo387getDefaultInstanceForType() {
        return DescriptorProtos$UninterpretedOption.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return m1.Q;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    public final void h(j jVar, a2 a2Var) throws Throwable {
        DescriptorProtos$UninterpretedOption descriptorProtos$UninterpretedOption = null;
        try {
            try {
                DescriptorProtos$UninterpretedOption descriptorProtos$UninterpretedOption2 = (DescriptorProtos$UninterpretedOption) DescriptorProtos$UninterpretedOption.PARSER.parsePartialFrom(jVar, a2Var);
                if (descriptorProtos$UninterpretedOption2 != null) {
                    g(descriptorProtos$UninterpretedOption2);
                }
            } catch (InvalidProtocolBufferException e) {
                DescriptorProtos$UninterpretedOption descriptorProtos$UninterpretedOption3 = (DescriptorProtos$UninterpretedOption) e.getUnfinishedMessage();
                try {
                    throw e.unwrapIOException();
                } catch (Throwable th) {
                    th = th;
                    descriptorProtos$UninterpretedOption = descriptorProtos$UninterpretedOption3;
                    if (descriptorProtos$UninterpretedOption != null) {
                        g(descriptorProtos$UninterpretedOption);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (descriptorProtos$UninterpretedOption != null) {
                g(descriptorProtos$UninterpretedOption);
            }
            throw th;
        }
    }

    @Override // com.explorestack.protobuf.d3
    public final t3 internalGetFieldAccessorTable() {
        t3 t3Var = m1.R;
        t3Var.c(DescriptorProtos$UninterpretedOption.class, i1.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        int i2 = 0;
        while (true) {
            t4 t4Var = this.c;
            if (i2 >= (t4Var == null ? this.b.size() : t4Var.b.size())) {
                return true;
            }
            t4 t4Var2 = this.c;
            if (!(t4Var2 == null ? (DescriptorProtos$UninterpretedOption.NamePart) this.b.get(i2) : (DescriptorProtos$UninterpretedOption.NamePart) t4Var2.l(i2, false)).isInitialized()) {
                return false;
            }
            i2++;
        }
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeFrom(Message message) {
        if (message instanceof DescriptorProtos$UninterpretedOption) {
            g((DescriptorProtos$UninterpretedOption) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeUnknownFields(k5 k5Var) {
        return (i1) mergeUnknownFields(k5Var);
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
        return DescriptorProtos$UninterpretedOption.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final a mo379clone() {
        return (i1) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeUnknownFields(k5 k5Var) {
        return (i1) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final Message.Builder mo379clone() {
        return (i1) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final MessageLite.Builder mo379clone() {
        return (i1) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    /* JADX INFO: renamed from: clone */
    public final Object mo379clone() {
        return (i1) mo379clone();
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
        DescriptorProtos$UninterpretedOption descriptorProtos$UninterpretedOptionBuildPartial = buildPartial();
        if (descriptorProtos$UninterpretedOptionBuildPartial.isInitialized()) {
            return descriptorProtos$UninterpretedOptionBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) descriptorProtos$UninterpretedOptionBuildPartial);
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
        if (message instanceof DescriptorProtos$UninterpretedOption) {
            g((DescriptorProtos$UninterpretedOption) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }
}
