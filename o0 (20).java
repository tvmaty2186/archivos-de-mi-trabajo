package com.explorestack.protobuf;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class o0 extends f3 implements q0 {
    public int b;
    public Object c;
    public Object d;
    public boolean e;
    public boolean f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f869h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f870i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public Object p;
    public Object q;
    public Object r;
    public Object s;
    public Object t;
    public Object u;
    public Object v;
    public List w;
    public t4 x;

    public o0() {
        super(null);
        this.c = "";
        this.d = "";
        this.f869h = 1;
        this.f870i = "";
        this.o = true;
        this.p = "";
        this.q = "";
        this.r = "";
        this.s = "";
        this.t = "";
        this.u = "";
        this.v = "";
        this.w = Collections.EMPTY_LIST;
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
        DescriptorProtos$FileOptions descriptorProtos$FileOptionsBuildPartial = buildPartial();
        if (descriptorProtos$FileOptionsBuildPartial.isInitialized()) {
            return descriptorProtos$FileOptionsBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) descriptorProtos$FileOptionsBuildPartial);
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
        return (o0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final Message mo387getDefaultInstanceForType() {
        return DescriptorProtos$FileOptions.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return m1.A;
    }

    @Override // com.explorestack.protobuf.d3
    public final t3 internalGetFieldAccessorTable() {
        t3 t3Var = m1.B;
        t3Var.c(DescriptorProtos$FileOptions.class, o0.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        int i2 = 0;
        while (true) {
            t4 t4Var = this.x;
            if (i2 >= (t4Var == null ? this.w.size() : t4Var.b.size())) {
                return i();
            }
            t4 t4Var2 = this.x;
            if (!(t4Var2 == null ? (DescriptorProtos$UninterpretedOption) this.w.get(i2) : (DescriptorProtos$UninterpretedOption) t4Var2.l(i2, false)).isInitialized()) {
                return false;
            }
            i2++;
        }
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeFrom(Message message) {
        if (message instanceof DescriptorProtos$FileOptions) {
            q((DescriptorProtos$FileOptions) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeUnknownFields(k5 k5Var) {
        return (o0) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final DescriptorProtos$FileOptions buildPartial() {
        DescriptorProtos$FileOptions descriptorProtos$FileOptions = new DescriptorProtos$FileOptions(this);
        int i2 = this.b;
        int i3 = (i2 & 1) != 0 ? 1 : 0;
        descriptorProtos$FileOptions.javaPackage_ = this.c;
        if ((i2 & 2) != 0) {
            i3 |= 2;
        }
        descriptorProtos$FileOptions.javaOuterClassname_ = this.d;
        if ((i2 & 4) != 0) {
            descriptorProtos$FileOptions.javaMultipleFiles_ = this.e;
            i3 |= 4;
        }
        if ((i2 & 8) != 0) {
            descriptorProtos$FileOptions.javaGenerateEqualsAndHash_ = this.f;
            i3 |= 8;
        }
        if ((i2 & 16) != 0) {
            descriptorProtos$FileOptions.javaStringCheckUtf8_ = this.g;
            i3 |= 16;
        }
        if ((i2 & 32) != 0) {
            i3 |= 32;
        }
        descriptorProtos$FileOptions.optimizeFor_ = this.f869h;
        if ((i2 & 64) != 0) {
            i3 |= 64;
        }
        descriptorProtos$FileOptions.goPackage_ = this.f870i;
        if ((i2 & 128) != 0) {
            descriptorProtos$FileOptions.ccGenericServices_ = this.j;
            i3 |= 128;
        }
        if ((i2 & 256) != 0) {
            descriptorProtos$FileOptions.javaGenericServices_ = this.k;
            i3 |= 256;
        }
        if ((i2 & 512) != 0) {
            descriptorProtos$FileOptions.pyGenericServices_ = this.l;
            i3 |= 512;
        }
        if ((i2 & 1024) != 0) {
            descriptorProtos$FileOptions.phpGenericServices_ = this.m;
            i3 |= 1024;
        }
        if ((i2 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0) {
            descriptorProtos$FileOptions.deprecated_ = this.n;
            i3 |= VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
        }
        if ((i2 & 4096) != 0) {
            i3 |= 4096;
        }
        descriptorProtos$FileOptions.ccEnableArenas_ = this.o;
        if ((i2 & 8192) != 0) {
            i3 |= 8192;
        }
        descriptorProtos$FileOptions.objcClassPrefix_ = this.p;
        if ((i2 & 16384) != 0) {
            i3 |= 16384;
        }
        descriptorProtos$FileOptions.csharpNamespace_ = this.q;
        if ((i2 & 32768) != 0) {
            i3 |= 32768;
        }
        descriptorProtos$FileOptions.swiftPrefix_ = this.r;
        if ((i2 & 65536) != 0) {
            i3 |= 65536;
        }
        descriptorProtos$FileOptions.phpClassPrefix_ = this.s;
        if ((i2 & 131072) != 0) {
            i3 |= 131072;
        }
        descriptorProtos$FileOptions.phpNamespace_ = this.t;
        if ((i2 & 262144) != 0) {
            i3 |= 262144;
        }
        descriptorProtos$FileOptions.phpMetadataNamespace_ = this.u;
        if ((i2 & 524288) != 0) {
            i3 |= 524288;
        }
        descriptorProtos$FileOptions.rubyPackage_ = this.v;
        t4 t4Var = this.x;
        if (t4Var == null) {
            if ((this.b & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0) {
                this.w = Collections.unmodifiableList(this.w);
                this.b &= -1048577;
            }
            descriptorProtos$FileOptions.uninterpretedOption_ = this.w;
        } else {
            descriptorProtos$FileOptions.uninterpretedOption_ = t4Var.f();
        }
        descriptorProtos$FileOptions.bitField0_ = i3;
        onBuilt();
        return descriptorProtos$FileOptions;
    }

    public final void o() {
        e();
        this.c = "";
        int i2 = this.b;
        this.d = "";
        this.e = false;
        this.f = false;
        this.g = false;
        this.f869h = 1;
        this.f870i = "";
        this.j = false;
        this.k = false;
        this.l = false;
        this.m = false;
        this.n = false;
        this.o = true;
        this.p = "";
        this.q = "";
        this.r = "";
        this.s = "";
        this.t = "";
        this.u = "";
        this.v = "";
        this.b = (-1048576) & i2;
        t4 t4Var = this.x;
        if (t4Var != null) {
            t4Var.g();
        } else {
            this.w = Collections.EMPTY_LIST;
            this.b = (-2097152) & i2;
        }
    }

    public final t4 p() {
        if (this.x == null) {
            this.x = new t4(this.w, (this.b & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0, getParentForChildren(), isClean());
            this.w = null;
        }
        return this.x;
    }

    public final void q(DescriptorProtos$FileOptions descriptorProtos$FileOptions) {
        if (descriptorProtos$FileOptions == DescriptorProtos$FileOptions.getDefaultInstance()) {
            return;
        }
        if (descriptorProtos$FileOptions.hasJavaPackage()) {
            this.b |= 1;
            this.c = descriptorProtos$FileOptions.javaPackage_;
            onChanged();
        }
        if (descriptorProtos$FileOptions.hasJavaOuterClassname()) {
            this.b |= 2;
            this.d = descriptorProtos$FileOptions.javaOuterClassname_;
            onChanged();
        }
        if (descriptorProtos$FileOptions.hasJavaMultipleFiles()) {
            boolean javaMultipleFiles = descriptorProtos$FileOptions.getJavaMultipleFiles();
            this.b |= 4;
            this.e = javaMultipleFiles;
            onChanged();
        }
        if (descriptorProtos$FileOptions.hasJavaGenerateEqualsAndHash()) {
            boolean javaGenerateEqualsAndHash = descriptorProtos$FileOptions.getJavaGenerateEqualsAndHash();
            this.b |= 8;
            this.f = javaGenerateEqualsAndHash;
            onChanged();
        }
        if (descriptorProtos$FileOptions.hasJavaStringCheckUtf8()) {
            boolean javaStringCheckUtf8 = descriptorProtos$FileOptions.getJavaStringCheckUtf8();
            this.b |= 16;
            this.g = javaStringCheckUtf8;
            onChanged();
        }
        if (descriptorProtos$FileOptions.hasOptimizeFor()) {
            DescriptorProtos$FileOptions.OptimizeMode optimizeFor = descriptorProtos$FileOptions.getOptimizeFor();
            optimizeFor.getClass();
            this.b |= 32;
            this.f869h = optimizeFor.getNumber();
            onChanged();
        }
        if (descriptorProtos$FileOptions.hasGoPackage()) {
            this.b |= 64;
            this.f870i = descriptorProtos$FileOptions.goPackage_;
            onChanged();
        }
        if (descriptorProtos$FileOptions.hasCcGenericServices()) {
            boolean ccGenericServices = descriptorProtos$FileOptions.getCcGenericServices();
            this.b |= 128;
            this.j = ccGenericServices;
            onChanged();
        }
        if (descriptorProtos$FileOptions.hasJavaGenericServices()) {
            boolean javaGenericServices = descriptorProtos$FileOptions.getJavaGenericServices();
            this.b |= 256;
            this.k = javaGenericServices;
            onChanged();
        }
        if (descriptorProtos$FileOptions.hasPyGenericServices()) {
            boolean pyGenericServices = descriptorProtos$FileOptions.getPyGenericServices();
            this.b |= 512;
            this.l = pyGenericServices;
            onChanged();
        }
        if (descriptorProtos$FileOptions.hasPhpGenericServices()) {
            boolean phpGenericServices = descriptorProtos$FileOptions.getPhpGenericServices();
            this.b |= 1024;
            this.m = phpGenericServices;
            onChanged();
        }
        if (descriptorProtos$FileOptions.hasDeprecated()) {
            boolean deprecated = descriptorProtos$FileOptions.getDeprecated();
            this.b |= VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
            this.n = deprecated;
            onChanged();
        }
        if (descriptorProtos$FileOptions.hasCcEnableArenas()) {
            boolean ccEnableArenas = descriptorProtos$FileOptions.getCcEnableArenas();
            this.b |= 4096;
            this.o = ccEnableArenas;
            onChanged();
        }
        if (descriptorProtos$FileOptions.hasObjcClassPrefix()) {
            this.b |= 8192;
            this.p = descriptorProtos$FileOptions.objcClassPrefix_;
            onChanged();
        }
        if (descriptorProtos$FileOptions.hasCsharpNamespace()) {
            this.b |= 16384;
            this.q = descriptorProtos$FileOptions.csharpNamespace_;
            onChanged();
        }
        if (descriptorProtos$FileOptions.hasSwiftPrefix()) {
            this.b |= 32768;
            this.r = descriptorProtos$FileOptions.swiftPrefix_;
            onChanged();
        }
        if (descriptorProtos$FileOptions.hasPhpClassPrefix()) {
            this.b |= 65536;
            this.s = descriptorProtos$FileOptions.phpClassPrefix_;
            onChanged();
        }
        if (descriptorProtos$FileOptions.hasPhpNamespace()) {
            this.b |= 131072;
            this.t = descriptorProtos$FileOptions.phpNamespace_;
            onChanged();
        }
        if (descriptorProtos$FileOptions.hasPhpMetadataNamespace()) {
            this.b |= 262144;
            this.u = descriptorProtos$FileOptions.phpMetadataNamespace_;
            onChanged();
        }
        if (descriptorProtos$FileOptions.hasRubyPackage()) {
            this.b |= 524288;
            this.v = descriptorProtos$FileOptions.rubyPackage_;
            onChanged();
        }
        if (this.x == null) {
            if (!descriptorProtos$FileOptions.uninterpretedOption_.isEmpty()) {
                if (this.w.isEmpty()) {
                    this.w = descriptorProtos$FileOptions.uninterpretedOption_;
                    this.b &= -1048577;
                } else {
                    if ((this.b & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) == 0) {
                        this.w = new ArrayList(this.w);
                        this.b |= ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    }
                    this.w.addAll(descriptorProtos$FileOptions.uninterpretedOption_);
                }
                onChanged();
            }
        } else if (!descriptorProtos$FileOptions.uninterpretedOption_.isEmpty()) {
            boolean zIsEmpty = this.x.b.isEmpty();
            t4 t4Var = this.x;
            if (zIsEmpty) {
                t4Var.a = null;
                this.x = null;
                this.w = descriptorProtos$FileOptions.uninterpretedOption_;
                this.b = (-1048577) & this.b;
                this.x = GeneratedMessageV3.alwaysUseFieldBuilders ? p() : null;
            } else {
                t4Var.a(descriptorProtos$FileOptions.uninterpretedOption_);
            }
        }
        j(descriptorProtos$FileOptions);
        onChanged();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    public final void r(j jVar, a2 a2Var) throws Throwable {
        DescriptorProtos$FileOptions descriptorProtos$FileOptions = null;
        try {
            try {
                DescriptorProtos$FileOptions descriptorProtos$FileOptions2 = (DescriptorProtos$FileOptions) DescriptorProtos$FileOptions.PARSER.parsePartialFrom(jVar, a2Var);
                if (descriptorProtos$FileOptions2 != null) {
                    q(descriptorProtos$FileOptions2);
                }
            } catch (InvalidProtocolBufferException e) {
                DescriptorProtos$FileOptions descriptorProtos$FileOptions3 = (DescriptorProtos$FileOptions) e.getUnfinishedMessage();
                try {
                    throw e.unwrapIOException();
                } catch (Throwable th) {
                    th = th;
                    descriptorProtos$FileOptions = descriptorProtos$FileOptions3;
                    if (descriptorProtos$FileOptions != null) {
                        q(descriptorProtos$FileOptions);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (descriptorProtos$FileOptions != null) {
                q(descriptorProtos$FileOptions);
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
        return DescriptorProtos$FileOptions.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final a mo379clone() {
        return (o0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeUnknownFields(k5 k5Var) {
        return (o0) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final Message.Builder mo379clone() {
        return (o0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final MessageLite.Builder mo379clone() {
        return (o0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    /* JADX INFO: renamed from: clone */
    public final Object mo379clone() {
        return (o0) mo379clone();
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
        DescriptorProtos$FileOptions descriptorProtos$FileOptionsBuildPartial = buildPartial();
        if (descriptorProtos$FileOptionsBuildPartial.isInitialized()) {
            return descriptorProtos$FileOptionsBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) descriptorProtos$FileOptionsBuildPartial);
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
        if (message instanceof DescriptorProtos$FileOptions) {
            q((DescriptorProtos$FileOptions) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }
}
