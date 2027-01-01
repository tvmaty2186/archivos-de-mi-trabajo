package io.bidmachine.protobuf.sdk;

import com.explorestack.protobuf.AbstractMessage;
import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.GeneratedMessageV3;
import com.explorestack.protobuf.InvalidProtocolBufferException;
import com.explorestack.protobuf.Message;
import com.explorestack.protobuf.a;
import com.explorestack.protobuf.a2;
import com.explorestack.protobuf.d3;
import com.explorestack.protobuf.e3;
import com.explorestack.protobuf.i5;
import com.explorestack.protobuf.j;
import com.explorestack.protobuf.k5;
import com.explorestack.protobuf.n;
import com.explorestack.protobuf.t3;
import com.explorestack.protobuf.t4;
import defpackage.g2;
import defpackage.il7;
import defpackage.k5c;
import defpackage.v64;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ViewabilityConfiguration extends GeneratedMessageV3 implements ViewabilityConfigurationOrBuilder {
    private static final ViewabilityConfiguration DEFAULT_INSTANCE = new ViewabilityConfiguration();
    private static final il7 PARSER = new g2() { // from class: io.bidmachine.protobuf.sdk.ViewabilityConfiguration.1
        @Override // defpackage.il7
        public ViewabilityConfiguration parsePartialFrom(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
            return new ViewabilityConfiguration(jVar, a2Var);
        }
    };
    public static final int RULES_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private byte memoizedIsInitialized;
    private List<ViewabilityRule> rules_;

    private ViewabilityConfiguration(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
        this();
        a2Var.getClass();
        i5 i5VarB = k5.b();
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                try {
                    try {
                        int iF = jVar.F();
                        if (iF != 0) {
                            if (iF == 10) {
                                if (!z2) {
                                    this.rules_ = new ArrayList();
                                    z2 = true;
                                }
                                this.rules_.add((ViewabilityRule) jVar.v(ViewabilityRule.parser(), a2Var));
                            } else if (!parseUnknownField(jVar, i5VarB, a2Var, iF)) {
                            }
                        }
                        z = true;
                    } catch (InvalidProtocolBufferException e) {
                        throw e.setUnfinishedMessage(this);
                    }
                } catch (IOException e2) {
                    throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                }
            } catch (Throwable th) {
                if (z2) {
                    this.rules_ = Collections.unmodifiableList(this.rules_);
                }
                this.unknownFields = i5VarB.build();
                makeExtensionsImmutable();
                throw th;
            }
        }
        if (z2) {
            this.rules_ = Collections.unmodifiableList(this.rules_);
        }
        this.unknownFields = i5VarB.build();
        makeExtensionsImmutable();
    }

    public static ViewabilityConfiguration getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SDKViewabilityProto.internal_static_bidmachine_protobuf_sdk_viewability_ViewabilityConfiguration_descriptor;
    }

    public static Builder newBuilder(ViewabilityConfiguration viewabilityConfiguration) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(viewabilityConfiguration);
    }

    public static ViewabilityConfiguration parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ViewabilityConfiguration) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ViewabilityConfiguration parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (ViewabilityConfiguration) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ViewabilityConfiguration)) {
            return super.equals(obj);
        }
        ViewabilityConfiguration viewabilityConfiguration = (ViewabilityConfiguration) obj;
        return getRulesList().equals(viewabilityConfiguration.getRulesList()) && this.unknownFields.equals(viewabilityConfiguration.unknownFields);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public il7 getParserForType() {
        return PARSER;
    }

    @Override // io.bidmachine.protobuf.sdk.ViewabilityConfigurationOrBuilder
    public ViewabilityRule getRules(int i2) {
        return this.rules_.get(i2);
    }

    @Override // io.bidmachine.protobuf.sdk.ViewabilityConfigurationOrBuilder
    public int getRulesCount() {
        return this.rules_.size();
    }

    @Override // io.bidmachine.protobuf.sdk.ViewabilityConfigurationOrBuilder
    public List<ViewabilityRule> getRulesList() {
        return this.rules_;
    }

    @Override // io.bidmachine.protobuf.sdk.ViewabilityConfigurationOrBuilder
    public ViewabilityRuleOrBuilder getRulesOrBuilder(int i2) {
        return this.rules_.get(i2);
    }

    @Override // io.bidmachine.protobuf.sdk.ViewabilityConfigurationOrBuilder
    public List<? extends ViewabilityRuleOrBuilder> getRulesOrBuilderList() {
        return this.rules_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public int getSerializedSize() {
        int i2 = this.memoizedSize;
        if (i2 != -1) {
            return i2;
        }
        int iO = 0;
        for (int i3 = 0; i3 < this.rules_.size(); i3++) {
            iO += n.o(1, this.rules_.get(i3));
        }
        int serializedSize = this.unknownFields.getSerializedSize() + iO;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
    public final k5 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public int hashCode() {
        int i2 = this.memoizedHashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (getRulesCount() > 0) {
            iHashCode = k5c.b(iHashCode, 37, 1, 53) + getRulesList().hashCode();
        }
        int iHashCode2 = this.unknownFields.a.hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public t3 internalGetFieldAccessorTable() {
        t3 t3Var = SDKViewabilityProto.internal_static_bidmachine_protobuf_sdk_viewability_ViewabilityConfiguration_fieldAccessorTable;
        t3Var.c(ViewabilityConfiguration.class, Builder.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        byte b = this.memoizedIsInitialized;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        this.memoizedIsInitialized = (byte) 1;
        return true;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(e3 e3Var) {
        return new Builder(e3Var);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public Object newInstance(v64 v64Var) {
        return new ViewabilityConfiguration();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        for (int i2 = 0; i2 < this.rules_.size(); i2++) {
            nVar.N(1, this.rules_.get(i2));
        }
        this.unknownFields.writeTo(nVar);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder extends d3 implements ViewabilityConfigurationOrBuilder {
        private int bitField0_;
        private t4 rulesBuilder_;
        private List<ViewabilityRule> rules_;

        private Builder() {
            super(null);
            this.rules_ = Collections.EMPTY_LIST;
            maybeForceBuilderInitialization();
        }

        private void ensureRulesIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.rules_ = new ArrayList(this.rules_);
                this.bitField0_ |= 1;
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return SDKViewabilityProto.internal_static_bidmachine_protobuf_sdk_viewability_ViewabilityConfiguration_descriptor;
        }

        private t4 getRulesFieldBuilder() {
            if (this.rulesBuilder_ == null) {
                this.rulesBuilder_ = new t4(this.rules_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                this.rules_ = null;
            }
            return this.rulesBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                getRulesFieldBuilder();
            }
        }

        public Builder addAllRules(Iterable<? extends ViewabilityRule> iterable) {
            t4 t4Var = this.rulesBuilder_;
            if (t4Var != null) {
                t4Var.a(iterable);
                return this;
            }
            ensureRulesIsMutable();
            a.addAll((Iterable) iterable, (List) this.rules_);
            onChanged();
            return this;
        }

        public Builder addRules(ViewabilityRule.Builder builder) {
            t4 t4Var = this.rulesBuilder_;
            if (t4Var != null) {
                t4Var.e(builder.build());
                return this;
            }
            ensureRulesIsMutable();
            this.rules_.add(builder.build());
            onChanged();
            return this;
        }

        public ViewabilityRule.Builder addRulesBuilder() {
            return (ViewabilityRule.Builder) getRulesFieldBuilder().c(ViewabilityRule.getDefaultInstance());
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public ViewabilityConfiguration build() {
            ViewabilityConfiguration viewabilityConfigurationBuildPartial = buildPartial();
            if (viewabilityConfigurationBuildPartial.isInitialized()) {
                return viewabilityConfigurationBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) viewabilityConfigurationBuildPartial);
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public ViewabilityConfiguration buildPartial() {
            ViewabilityConfiguration viewabilityConfiguration = new ViewabilityConfiguration(this);
            int i2 = this.bitField0_;
            t4 t4Var = this.rulesBuilder_;
            if (t4Var == null) {
                if ((i2 & 1) != 0) {
                    this.rules_ = Collections.unmodifiableList(this.rules_);
                    this.bitField0_ &= -2;
                }
                viewabilityConfiguration.rules_ = this.rules_;
            } else {
                viewabilityConfiguration.rules_ = t4Var.f();
            }
            onBuilt();
            return viewabilityConfiguration;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Builder clear() {
            super.clear();
            t4 t4Var = this.rulesBuilder_;
            if (t4Var != null) {
                t4Var.g();
                return this;
            }
            this.rules_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -2;
            return this;
        }

        public Builder clearRules() {
            t4 t4Var = this.rulesBuilder_;
            if (t4Var != null) {
                t4Var.g();
                return this;
            }
            this.rules_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder
        /* JADX INFO: renamed from: clone */
        public Builder mo379clone() {
            return (Builder) super.mo379clone();
        }

        @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return SDKViewabilityProto.internal_static_bidmachine_protobuf_sdk_viewability_ViewabilityConfiguration_descriptor;
        }

        @Override // io.bidmachine.protobuf.sdk.ViewabilityConfigurationOrBuilder
        public ViewabilityRule getRules(int i2) {
            t4 t4Var = this.rulesBuilder_;
            return t4Var == null ? this.rules_.get(i2) : (ViewabilityRule) t4Var.l(i2, false);
        }

        public ViewabilityRule.Builder getRulesBuilder(int i2) {
            return (ViewabilityRule.Builder) getRulesFieldBuilder().j(i2);
        }

        public List<ViewabilityRule.Builder> getRulesBuilderList() {
            return getRulesFieldBuilder().k();
        }

        @Override // io.bidmachine.protobuf.sdk.ViewabilityConfigurationOrBuilder
        public int getRulesCount() {
            t4 t4Var = this.rulesBuilder_;
            return t4Var == null ? this.rules_.size() : t4Var.b.size();
        }

        @Override // io.bidmachine.protobuf.sdk.ViewabilityConfigurationOrBuilder
        public List<ViewabilityRule> getRulesList() {
            t4 t4Var = this.rulesBuilder_;
            return t4Var == null ? Collections.unmodifiableList(this.rules_) : t4Var.m();
        }

        @Override // io.bidmachine.protobuf.sdk.ViewabilityConfigurationOrBuilder
        public ViewabilityRuleOrBuilder getRulesOrBuilder(int i2) {
            t4 t4Var = this.rulesBuilder_;
            return t4Var == null ? this.rules_.get(i2) : (ViewabilityRuleOrBuilder) t4Var.n(i2);
        }

        @Override // io.bidmachine.protobuf.sdk.ViewabilityConfigurationOrBuilder
        public List<? extends ViewabilityRuleOrBuilder> getRulesOrBuilderList() {
            t4 t4Var = this.rulesBuilder_;
            return t4Var != null ? t4Var.o() : Collections.unmodifiableList(this.rules_);
        }

        @Override // com.explorestack.protobuf.d3
        public t3 internalGetFieldAccessorTable() {
            t3 t3Var = SDKViewabilityProto.internal_static_bidmachine_protobuf_sdk_viewability_ViewabilityConfiguration_fieldAccessorTable;
            t3Var.c(ViewabilityConfiguration.class, Builder.class);
            return t3Var;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeFrom(ViewabilityConfiguration viewabilityConfiguration) {
            if (viewabilityConfiguration == ViewabilityConfiguration.getDefaultInstance()) {
                return this;
            }
            if (this.rulesBuilder_ == null) {
                if (!viewabilityConfiguration.rules_.isEmpty()) {
                    if (this.rules_.isEmpty()) {
                        this.rules_ = viewabilityConfiguration.rules_;
                        this.bitField0_ &= -2;
                    } else {
                        ensureRulesIsMutable();
                        this.rules_.addAll(viewabilityConfiguration.rules_);
                    }
                    onChanged();
                }
            } else if (!viewabilityConfiguration.rules_.isEmpty()) {
                boolean zIsEmpty = this.rulesBuilder_.b.isEmpty();
                t4 t4Var = this.rulesBuilder_;
                if (zIsEmpty) {
                    t4Var.a = null;
                    this.rulesBuilder_ = null;
                    this.rules_ = viewabilityConfiguration.rules_;
                    this.bitField0_ &= -2;
                    this.rulesBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getRulesFieldBuilder() : null;
                } else {
                    t4Var.a(viewabilityConfiguration.rules_);
                }
            }
            mergeUnknownFields(((GeneratedMessageV3) viewabilityConfiguration).unknownFields);
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public final Builder mergeUnknownFields(k5 k5Var) {
            return (Builder) super.mergeUnknownFields(k5Var);
        }

        public Builder removeRules(int i2) {
            t4 t4Var = this.rulesBuilder_;
            if (t4Var != null) {
                t4Var.r(i2);
                return this;
            }
            ensureRulesIsMutable();
            this.rules_.remove(i2);
            onChanged();
            return this;
        }

        public Builder setRules(int i2, ViewabilityRule.Builder builder) {
            t4 t4Var = this.rulesBuilder_;
            if (t4Var != null) {
                t4Var.s(i2, builder.build());
                return this;
            }
            ensureRulesIsMutable();
            this.rules_.set(i2, builder.build());
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.Message.Builder
        public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            super.addRepeatedField(fieldDescriptor, obj);
            return this;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.Message.Builder
        public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            super.clearField(fieldDescriptor);
            return this;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        public ViewabilityConfiguration mo387getDefaultInstanceForType() {
            return ViewabilityConfiguration.getDefaultInstance();
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.Message.Builder
        public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            super.setField(fieldDescriptor, obj);
            return this;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.Message.Builder
        public Builder setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
            super.setRepeatedField(fieldDescriptor, i2, obj);
            return this;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.Message.Builder
        public final Builder setUnknownFields(k5 k5Var) {
            super.setUnknownFields(k5Var);
            return this;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            super.clearOneof(oneofDescriptor);
            return this;
        }

        private Builder(e3 e3Var) {
            super(e3Var);
            this.rules_ = Collections.EMPTY_LIST;
            maybeForceBuilderInitialization();
        }

        public ViewabilityRule.Builder addRulesBuilder(int i2) {
            return (ViewabilityRule.Builder) getRulesFieldBuilder().b(i2, ViewabilityRule.getDefaultInstance());
        }

        public Builder addRules(int i2, ViewabilityRule viewabilityRule) {
            t4 t4Var = this.rulesBuilder_;
            if (t4Var == null) {
                viewabilityRule.getClass();
                ensureRulesIsMutable();
                this.rules_.add(i2, viewabilityRule);
                onChanged();
                return this;
            }
            t4Var.d(i2, viewabilityRule);
            return this;
        }

        public Builder setRules(int i2, ViewabilityRule viewabilityRule) {
            t4 t4Var = this.rulesBuilder_;
            if (t4Var == null) {
                viewabilityRule.getClass();
                ensureRulesIsMutable();
                this.rules_.set(i2, viewabilityRule);
                onChanged();
                return this;
            }
            t4Var.s(i2, viewabilityRule);
            return this;
        }

        public Builder addRules(ViewabilityRule viewabilityRule) {
            t4 t4Var = this.rulesBuilder_;
            if (t4Var == null) {
                viewabilityRule.getClass();
                ensureRulesIsMutable();
                this.rules_.add(viewabilityRule);
                onChanged();
                return this;
            }
            t4Var.e(viewabilityRule);
            return this;
        }

        public Builder addRules(int i2, ViewabilityRule.Builder builder) {
            t4 t4Var = this.rulesBuilder_;
            if (t4Var == null) {
                ensureRulesIsMutable();
                this.rules_.add(i2, builder.build());
                onChanged();
                return this;
            }
            t4Var.d(i2, builder.build());
            return this;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof ViewabilityConfiguration) {
                return mergeFrom((ViewabilityConfiguration) message);
            }
            super.mergeFrom(message);
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0023  */
        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
            ViewabilityConfiguration viewabilityConfiguration = null;
            try {
                try {
                    ViewabilityConfiguration viewabilityConfiguration2 = (ViewabilityConfiguration) ViewabilityConfiguration.PARSER.parsePartialFrom(jVar, a2Var);
                    if (viewabilityConfiguration2 != null) {
                        mergeFrom(viewabilityConfiguration2);
                    }
                    return this;
                } catch (InvalidProtocolBufferException e) {
                    ViewabilityConfiguration viewabilityConfiguration3 = (ViewabilityConfiguration) e.getUnfinishedMessage();
                    try {
                        throw e.unwrapIOException();
                    } catch (Throwable th) {
                        th = th;
                        viewabilityConfiguration = viewabilityConfiguration3;
                        if (viewabilityConfiguration != null) {
                            mergeFrom(viewabilityConfiguration);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (viewabilityConfiguration != null) {
                    mergeFrom(viewabilityConfiguration);
                }
                throw th;
            }
        }
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public ViewabilityConfiguration mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    public static ViewabilityConfiguration parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (ViewabilityConfiguration) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static ViewabilityConfiguration parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (ViewabilityConfiguration) PARSER.parseFrom(byteBuffer, a2Var);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static ViewabilityConfiguration parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ViewabilityConfiguration) PARSER.parseFrom(byteString);
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static ViewabilityConfiguration parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (ViewabilityConfiguration) PARSER.parseFrom(byteString, a2Var);
    }

    public static ViewabilityConfiguration parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ViewabilityConfiguration) PARSER.parseFrom(bArr);
    }

    public static ViewabilityConfiguration parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (ViewabilityConfiguration) PARSER.parseFrom(bArr, a2Var);
    }

    public static ViewabilityConfiguration parseFrom(InputStream inputStream) throws IOException {
        return (ViewabilityConfiguration) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static ViewabilityConfiguration parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (ViewabilityConfiguration) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static ViewabilityConfiguration parseFrom(j jVar) throws IOException {
        return (ViewabilityConfiguration) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    public static ViewabilityConfiguration parseFrom(j jVar, a2 a2Var) throws IOException {
        return (ViewabilityConfiguration) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    private ViewabilityConfiguration(d3 d3Var) {
        super(d3Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    private ViewabilityConfiguration() {
        this.memoizedIsInitialized = (byte) -1;
        this.rules_ = Collections.EMPTY_LIST;
    }
}
