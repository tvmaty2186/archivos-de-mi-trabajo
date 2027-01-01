package com.explorestack.protobuf;

import defpackage.b45;
import defpackage.hq5;
import defpackage.iq5;
import defpackage.ug2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class g1 extends d3 implements ug2 {
    public int a;
    public b45 b;
    public b45 c;
    public Object d;
    public Object e;
    public iq5 f;

    public g1() {
        super(null);
        this.b = GeneratedMessageV3.emptyIntList();
        this.c = GeneratedMessageV3.emptyIntList();
        this.d = "";
        this.e = "";
        this.f = hq5.c;
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final Message build() {
        DescriptorProtos$SourceCodeInfo.Location locationBuildPartial = buildPartial();
        if (locationBuildPartial.isInitialized()) {
            return locationBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) locationBuildPartial);
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final DescriptorProtos$SourceCodeInfo.Location buildPartial() {
        DescriptorProtos$SourceCodeInfo.Location location = new DescriptorProtos$SourceCodeInfo.Location(this);
        int i2 = this.a;
        if ((i2 & 1) != 0) {
            ((defpackage.n2) this.b).a = false;
            this.a = i2 & (-2);
        }
        location.path_ = this.b;
        int i3 = this.a;
        if ((i3 & 2) != 0) {
            ((defpackage.n2) this.c).a = false;
            this.a = i3 & (-3);
        }
        location.span_ = this.c;
        int i4 = (i2 & 4) != 0 ? 1 : 0;
        location.leadingComments_ = this.d;
        if ((i2 & 8) != 0) {
            i4 |= 2;
        }
        location.trailingComments_ = this.e;
        if ((this.a & 16) != 0) {
            this.f = this.f.getUnmodifiableView();
            this.a &= -17;
        }
        location.leadingDetachedComments_ = this.f;
        location.bitField0_ = i4;
        onBuilt();
        return location;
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
        return (g1) mo379clone();
    }

    public final void e() {
        clear();
        this.b = GeneratedMessageV3.emptyIntList();
        this.a &= -2;
        this.c = GeneratedMessageV3.emptyIntList();
        int i2 = this.a;
        this.d = "";
        this.e = "";
        this.a = i2 & (-15);
        this.f = hq5.c;
        this.a = i2 & (-31);
    }

    public final void f(DescriptorProtos$SourceCodeInfo.Location location) {
        if (location == DescriptorProtos$SourceCodeInfo.Location.getDefaultInstance()) {
            return;
        }
        if (!location.path_.isEmpty()) {
            if (this.b.isEmpty()) {
                this.b = location.path_;
                this.a &= -2;
            } else {
                if ((this.a & 1) == 0) {
                    this.b = GeneratedMessageV3.mutableCopy(this.b);
                    this.a |= 1;
                }
                this.b.addAll(location.path_);
            }
            onChanged();
        }
        if (!location.span_.isEmpty()) {
            if (this.c.isEmpty()) {
                this.c = location.span_;
                this.a &= -3;
            } else {
                if ((this.a & 2) == 0) {
                    this.c = GeneratedMessageV3.mutableCopy(this.c);
                    this.a |= 2;
                }
                this.c.addAll(location.span_);
            }
            onChanged();
        }
        if (location.hasLeadingComments()) {
            this.a |= 4;
            this.d = location.leadingComments_;
            onChanged();
        }
        if (location.hasTrailingComments()) {
            this.a |= 8;
            this.e = location.trailingComments_;
            onChanged();
        }
        if (!location.leadingDetachedComments_.isEmpty()) {
            if (this.f.isEmpty()) {
                this.f = location.leadingDetachedComments_;
                this.a &= -17;
            } else {
                if ((this.a & 16) == 0) {
                    this.f = new hq5(this.f);
                    this.a |= 16;
                }
                this.f.addAll(location.leadingDetachedComments_);
            }
            onChanged();
        }
        onChanged();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    public final void g(j jVar, a2 a2Var) throws Throwable {
        DescriptorProtos$SourceCodeInfo.Location location = null;
        try {
            try {
                DescriptorProtos$SourceCodeInfo.Location location2 = (DescriptorProtos$SourceCodeInfo.Location) DescriptorProtos$SourceCodeInfo.Location.PARSER.parsePartialFrom(jVar, a2Var);
                if (location2 != null) {
                    f(location2);
                }
            } catch (InvalidProtocolBufferException e) {
                DescriptorProtos$SourceCodeInfo.Location location3 = (DescriptorProtos$SourceCodeInfo.Location) e.getUnfinishedMessage();
                try {
                    throw e.unwrapIOException();
                } catch (Throwable th) {
                    th = th;
                    location = location3;
                    if (location != null) {
                        f(location);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (location != null) {
                f(location);
            }
            throw th;
        }
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final Message mo387getDefaultInstanceForType() {
        return DescriptorProtos$SourceCodeInfo.Location.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return m1.W;
    }

    @Override // com.explorestack.protobuf.d3
    public final t3 internalGetFieldAccessorTable() {
        t3 t3Var = m1.X;
        t3Var.c(DescriptorProtos$SourceCodeInfo.Location.class, g1.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeFrom(Message message) {
        if (message instanceof DescriptorProtos$SourceCodeInfo.Location) {
            f((DescriptorProtos$SourceCodeInfo.Location) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeUnknownFields(k5 k5Var) {
        return (g1) mergeUnknownFields(k5Var);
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
        return DescriptorProtos$SourceCodeInfo.Location.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final a mo379clone() {
        return (g1) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeUnknownFields(k5 k5Var) {
        return (g1) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final Message.Builder mo379clone() {
        return (g1) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final MessageLite.Builder mo379clone() {
        return (g1) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    /* JADX INFO: renamed from: clone */
    public final Object mo379clone() {
        return (g1) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ a mergeFrom(j jVar, a2 a2Var) throws Throwable {
        g(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ Message.Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
        g(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final MessageLite build() {
        DescriptorProtos$SourceCodeInfo.Location locationBuildPartial = buildPartial();
        if (locationBuildPartial.isInitialized()) {
            return locationBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) locationBuildPartial);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ MessageLite.Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
        g(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ AbstractMessage.Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
        g(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeFrom(Message message) {
        if (message instanceof DescriptorProtos$SourceCodeInfo.Location) {
            f((DescriptorProtos$SourceCodeInfo.Location) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }
}
