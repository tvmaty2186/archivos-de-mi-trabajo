package io.bidmachine.protobuf.sdk;

import com.explorestack.protobuf.AbstractMessage;
import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.GeneratedMessageV3;
import com.explorestack.protobuf.InvalidProtocolBufferException;
import com.explorestack.protobuf.Message;
import com.explorestack.protobuf.StringValue;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.a2;
import com.explorestack.protobuf.b;
import com.explorestack.protobuf.d3;
import com.explorestack.protobuf.e3;
import com.explorestack.protobuf.i5;
import com.explorestack.protobuf.j;
import com.explorestack.protobuf.k5;
import com.explorestack.protobuf.n;
import com.explorestack.protobuf.t3;
import com.explorestack.protobuf.y4;
import defpackage.do3;
import defpackage.dv9;
import defpackage.g2;
import defpackage.il7;
import defpackage.k5c;
import defpackage.mz9;
import defpackage.v64;
import defpackage.xy9;
import io.bidmachine.protobuf.headerbidding.HeaderBiddingPlacement;
import io.bidmachine.protobuf.headerbidding.HeaderBiddingPlacementOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class Placement extends GeneratedMessageV3 implements PlacementOrBuilder {
    public static final int AD_FORMAT_FIELD_NUMBER = 5;
    public static final int AD_TYPE_FIELD_NUMBER = 1;
    public static final int CUSTOM_DATA_FIELD_NUMBER = 3;
    public static final int HB_PLACEMENT_FIELD_NUMBER = 4;
    public static final int PLACEMENT_ID_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private AdFormat adFormat_;
    private volatile Object adType_;
    private Struct customData_;
    private HeaderBiddingPlacement hbPlacement_;
    private byte memoizedIsInitialized;
    private StringValue placementId_;
    private static final Placement DEFAULT_INSTANCE = new Placement();
    private static final il7 PARSER = new g2() { // from class: io.bidmachine.protobuf.sdk.Placement.1
        @Override // defpackage.il7
        public Placement parsePartialFrom(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
            return new Placement(jVar, a2Var);
        }
    };

    private Placement(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
        this();
        a2Var.getClass();
        i5 i5VarB = k5.b();
        boolean z = false;
        while (!z) {
            try {
                try {
                    int iF = jVar.F();
                    if (iF != 0) {
                        if (iF != 10) {
                            if (iF == 18) {
                                StringValue stringValue = this.placementId_;
                                StringValue.Builder builder = stringValue != null ? stringValue.toBuilder() : null;
                                StringValue stringValue2 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                                this.placementId_ = stringValue2;
                                if (builder != null) {
                                    builder.mergeFrom(stringValue2);
                                    this.placementId_ = builder.buildPartial();
                                }
                            } else if (iF == 26) {
                                Struct struct = this.customData_;
                                Struct.Builder builder2 = struct != null ? struct.toBuilder() : null;
                                Struct struct2 = (Struct) jVar.v(Struct.parser(), a2Var);
                                this.customData_ = struct2;
                                if (builder2 != null) {
                                    builder2.mergeFrom(struct2);
                                    this.customData_ = builder2.buildPartial();
                                }
                            } else if (iF == 34) {
                                HeaderBiddingPlacement headerBiddingPlacement = this.hbPlacement_;
                                HeaderBiddingPlacement.Builder builder3 = headerBiddingPlacement != null ? headerBiddingPlacement.toBuilder() : null;
                                HeaderBiddingPlacement headerBiddingPlacement2 = (HeaderBiddingPlacement) jVar.v(HeaderBiddingPlacement.parser(), a2Var);
                                this.hbPlacement_ = headerBiddingPlacement2;
                                if (builder3 != null) {
                                    builder3.mergeFrom(headerBiddingPlacement2);
                                    this.hbPlacement_ = builder3.buildPartial();
                                }
                            } else if (iF == 42) {
                                AdFormat adFormat = this.adFormat_;
                                AdFormat.Builder builder4 = adFormat != null ? adFormat.toBuilder() : null;
                                AdFormat adFormat2 = (AdFormat) jVar.v(AdFormat.parser(), a2Var);
                                this.adFormat_ = adFormat2;
                                if (builder4 != null) {
                                    builder4.mergeFrom(adFormat2);
                                    this.adFormat_ = builder4.buildPartial();
                                }
                            } else if (!parseUnknownField(jVar, i5VarB, a2Var, iF)) {
                            }
                        } else {
                            this.adType_ = jVar.E();
                        }
                    }
                    z = true;
                } catch (InvalidProtocolBufferException e) {
                    throw e.setUnfinishedMessage(this);
                } catch (IOException e2) {
                    throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                }
            } catch (Throwable th) {
                this.unknownFields = i5VarB.build();
                makeExtensionsImmutable();
                throw th;
            }
        }
        this.unknownFields = i5VarB.build();
        makeExtensionsImmutable();
    }

    public static Placement getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SDKProto.internal_static_bidmachine_protobuf_sdk_Placement_descriptor;
    }

    public static Builder newBuilder(Placement placement) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(placement);
    }

    public static Placement parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Placement) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Placement parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Placement) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Placement)) {
            return super.equals(obj);
        }
        Placement placement = (Placement) obj;
        if (!getAdType().equals(placement.getAdType()) || hasPlacementId() != placement.hasPlacementId()) {
            return false;
        }
        if ((hasPlacementId() && !getPlacementId().equals(placement.getPlacementId())) || hasCustomData() != placement.hasCustomData()) {
            return false;
        }
        if ((hasCustomData() && !getCustomData().equals(placement.getCustomData())) || hasHbPlacement() != placement.hasHbPlacement()) {
            return false;
        }
        if ((!hasHbPlacement() || getHbPlacement().equals(placement.getHbPlacement())) && hasAdFormat() == placement.hasAdFormat()) {
            return (!hasAdFormat() || getAdFormat().equals(placement.getAdFormat())) && this.unknownFields.equals(placement.unknownFields);
        }
        return false;
    }

    @Override // io.bidmachine.protobuf.sdk.PlacementOrBuilder
    public AdFormat getAdFormat() {
        AdFormat adFormat = this.adFormat_;
        return adFormat == null ? AdFormat.getDefaultInstance() : adFormat;
    }

    @Override // io.bidmachine.protobuf.sdk.PlacementOrBuilder
    public AdFormatOrBuilder getAdFormatOrBuilder() {
        return getAdFormat();
    }

    @Override // io.bidmachine.protobuf.sdk.PlacementOrBuilder
    @Deprecated
    public String getAdType() {
        Object obj = this.adType_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.adType_ = stringUtf8;
        return stringUtf8;
    }

    @Override // io.bidmachine.protobuf.sdk.PlacementOrBuilder
    @Deprecated
    public ByteString getAdTypeBytes() {
        Object obj = this.adType_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.adType_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // io.bidmachine.protobuf.sdk.PlacementOrBuilder
    public Struct getCustomData() {
        Struct struct = this.customData_;
        return struct == null ? Struct.getDefaultInstance() : struct;
    }

    @Override // io.bidmachine.protobuf.sdk.PlacementOrBuilder
    public mz9 getCustomDataOrBuilder() {
        return getCustomData();
    }

    @Override // io.bidmachine.protobuf.sdk.PlacementOrBuilder
    public HeaderBiddingPlacement getHbPlacement() {
        HeaderBiddingPlacement headerBiddingPlacement = this.hbPlacement_;
        return headerBiddingPlacement == null ? HeaderBiddingPlacement.getDefaultInstance() : headerBiddingPlacement;
    }

    @Override // io.bidmachine.protobuf.sdk.PlacementOrBuilder
    public HeaderBiddingPlacementOrBuilder getHbPlacementOrBuilder() {
        return getHbPlacement();
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public il7 getParserForType() {
        return PARSER;
    }

    @Override // io.bidmachine.protobuf.sdk.PlacementOrBuilder
    public StringValue getPlacementId() {
        StringValue stringValue = this.placementId_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.PlacementOrBuilder
    public xy9 getPlacementIdOrBuilder() {
        return getPlacementId();
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public int getSerializedSize() {
        int i2 = this.memoizedSize;
        if (i2 != -1) {
            return i2;
        }
        int iComputeStringSize = !getAdTypeBytes().isEmpty() ? GeneratedMessageV3.computeStringSize(1, this.adType_) : 0;
        if (this.placementId_ != null) {
            iComputeStringSize += n.o(2, getPlacementId());
        }
        if (this.customData_ != null) {
            iComputeStringSize += n.o(3, getCustomData());
        }
        if (this.hbPlacement_ != null) {
            iComputeStringSize += n.o(4, getHbPlacement());
        }
        if (this.adFormat_ != null) {
            iComputeStringSize += n.o(5, getAdFormat());
        }
        int serializedSize = this.unknownFields.getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
    public final k5 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // io.bidmachine.protobuf.sdk.PlacementOrBuilder
    public boolean hasAdFormat() {
        return this.adFormat_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.PlacementOrBuilder
    public boolean hasCustomData() {
        return this.customData_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.PlacementOrBuilder
    public boolean hasHbPlacement() {
        return this.hbPlacement_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.PlacementOrBuilder
    public boolean hasPlacementId() {
        return this.placementId_ != null;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public int hashCode() {
        int i2 = this.memoizedHashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = getAdType().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53);
        if (hasPlacementId()) {
            iHashCode = getPlacementId().hashCode() + k5c.b(iHashCode, 37, 2, 53);
        }
        if (hasCustomData()) {
            iHashCode = getCustomData().hashCode() + k5c.b(iHashCode, 37, 3, 53);
        }
        if (hasHbPlacement()) {
            iHashCode = getHbPlacement().hashCode() + k5c.b(iHashCode, 37, 4, 53);
        }
        if (hasAdFormat()) {
            iHashCode = getAdFormat().hashCode() + k5c.b(iHashCode, 37, 5, 53);
        }
        int iHashCode2 = this.unknownFields.a.hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public t3 internalGetFieldAccessorTable() {
        t3 t3Var = SDKProto.internal_static_bidmachine_protobuf_sdk_Placement_fieldAccessorTable;
        t3Var.c(Placement.class, Builder.class);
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
        return new Placement();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        if (!getAdTypeBytes().isEmpty()) {
            GeneratedMessageV3.writeString(nVar, 1, this.adType_);
        }
        if (this.placementId_ != null) {
            nVar.N(2, getPlacementId());
        }
        if (this.customData_ != null) {
            nVar.N(3, getCustomData());
        }
        if (this.hbPlacement_ != null) {
            nVar.N(4, getHbPlacement());
        }
        if (this.adFormat_ != null) {
            nVar.N(5, getAdFormat());
        }
        this.unknownFields.writeTo(nVar);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder extends d3 implements PlacementOrBuilder {
        private y4 adFormatBuilder_;
        private AdFormat adFormat_;
        private Object adType_;
        private y4 customDataBuilder_;
        private Struct customData_;
        private y4 hbPlacementBuilder_;
        private HeaderBiddingPlacement hbPlacement_;
        private y4 placementIdBuilder_;
        private StringValue placementId_;

        private Builder() {
            super(null);
            this.adType_ = "";
            maybeForceBuilderInitialization();
        }

        private y4 getAdFormatFieldBuilder() {
            if (this.adFormatBuilder_ == null) {
                this.adFormatBuilder_ = new y4(getAdFormat(), getParentForChildren(), isClean());
                this.adFormat_ = null;
            }
            return this.adFormatBuilder_;
        }

        private y4 getCustomDataFieldBuilder() {
            if (this.customDataBuilder_ == null) {
                this.customDataBuilder_ = new y4(getCustomData(), getParentForChildren(), isClean());
                this.customData_ = null;
            }
            return this.customDataBuilder_;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return SDKProto.internal_static_bidmachine_protobuf_sdk_Placement_descriptor;
        }

        private y4 getHbPlacementFieldBuilder() {
            if (this.hbPlacementBuilder_ == null) {
                this.hbPlacementBuilder_ = new y4(getHbPlacement(), getParentForChildren(), isClean());
                this.hbPlacement_ = null;
            }
            return this.hbPlacementBuilder_;
        }

        private y4 getPlacementIdFieldBuilder() {
            if (this.placementIdBuilder_ == null) {
                this.placementIdBuilder_ = new y4(getPlacementId(), getParentForChildren(), isClean());
                this.placementId_ = null;
            }
            return this.placementIdBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Placement build() {
            Placement placementBuildPartial = buildPartial();
            if (placementBuildPartial.isInitialized()) {
                return placementBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) placementBuildPartial);
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Placement buildPartial() {
            Placement placement = new Placement(this);
            placement.adType_ = this.adType_;
            y4 y4Var = this.placementIdBuilder_;
            if (y4Var == null) {
                placement.placementId_ = this.placementId_;
            } else {
                placement.placementId_ = (StringValue) y4Var.a();
            }
            y4 y4Var2 = this.customDataBuilder_;
            if (y4Var2 == null) {
                placement.customData_ = this.customData_;
            } else {
                placement.customData_ = (Struct) y4Var2.a();
            }
            y4 y4Var3 = this.hbPlacementBuilder_;
            if (y4Var3 == null) {
                placement.hbPlacement_ = this.hbPlacement_;
            } else {
                placement.hbPlacement_ = (HeaderBiddingPlacement) y4Var3.a();
            }
            y4 y4Var4 = this.adFormatBuilder_;
            if (y4Var4 == null) {
                placement.adFormat_ = this.adFormat_;
            } else {
                placement.adFormat_ = (AdFormat) y4Var4.a();
            }
            onBuilt();
            return placement;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Builder clear() {
            super.clear();
            this.adType_ = "";
            if (this.placementIdBuilder_ == null) {
                this.placementId_ = null;
            } else {
                this.placementId_ = null;
                this.placementIdBuilder_ = null;
            }
            if (this.customDataBuilder_ == null) {
                this.customData_ = null;
            } else {
                this.customData_ = null;
                this.customDataBuilder_ = null;
            }
            if (this.hbPlacementBuilder_ == null) {
                this.hbPlacement_ = null;
            } else {
                this.hbPlacement_ = null;
                this.hbPlacementBuilder_ = null;
            }
            if (this.adFormatBuilder_ == null) {
                this.adFormat_ = null;
                return this;
            }
            this.adFormat_ = null;
            this.adFormatBuilder_ = null;
            return this;
        }

        public Builder clearAdFormat() {
            if (this.adFormatBuilder_ == null) {
                this.adFormat_ = null;
                onChanged();
                return this;
            }
            this.adFormat_ = null;
            this.adFormatBuilder_ = null;
            return this;
        }

        @Deprecated
        public Builder clearAdType() {
            this.adType_ = Placement.getDefaultInstance().getAdType();
            onChanged();
            return this;
        }

        public Builder clearCustomData() {
            if (this.customDataBuilder_ == null) {
                this.customData_ = null;
                onChanged();
                return this;
            }
            this.customData_ = null;
            this.customDataBuilder_ = null;
            return this;
        }

        public Builder clearHbPlacement() {
            if (this.hbPlacementBuilder_ == null) {
                this.hbPlacement_ = null;
                onChanged();
                return this;
            }
            this.hbPlacement_ = null;
            this.hbPlacementBuilder_ = null;
            return this;
        }

        public Builder clearPlacementId() {
            if (this.placementIdBuilder_ == null) {
                this.placementId_ = null;
                onChanged();
                return this;
            }
            this.placementId_ = null;
            this.placementIdBuilder_ = null;
            return this;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder
        /* JADX INFO: renamed from: clone */
        public Builder mo379clone() {
            return (Builder) super.mo379clone();
        }

        @Override // io.bidmachine.protobuf.sdk.PlacementOrBuilder
        public AdFormat getAdFormat() {
            y4 y4Var = this.adFormatBuilder_;
            if (y4Var != null) {
                return (AdFormat) y4Var.d();
            }
            AdFormat adFormat = this.adFormat_;
            return adFormat == null ? AdFormat.getDefaultInstance() : adFormat;
        }

        public AdFormat.Builder getAdFormatBuilder() {
            onChanged();
            return (AdFormat.Builder) getAdFormatFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.PlacementOrBuilder
        public AdFormatOrBuilder getAdFormatOrBuilder() {
            y4 y4Var = this.adFormatBuilder_;
            if (y4Var != null) {
                return (AdFormatOrBuilder) y4Var.e();
            }
            AdFormat adFormat = this.adFormat_;
            return adFormat == null ? AdFormat.getDefaultInstance() : adFormat;
        }

        @Override // io.bidmachine.protobuf.sdk.PlacementOrBuilder
        @Deprecated
        public String getAdType() {
            Object obj = this.adType_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.adType_ = stringUtf8;
            return stringUtf8;
        }

        @Override // io.bidmachine.protobuf.sdk.PlacementOrBuilder
        @Deprecated
        public ByteString getAdTypeBytes() {
            Object obj = this.adType_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.adType_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // io.bidmachine.protobuf.sdk.PlacementOrBuilder
        public Struct getCustomData() {
            y4 y4Var = this.customDataBuilder_;
            if (y4Var != null) {
                return (Struct) y4Var.d();
            }
            Struct struct = this.customData_;
            return struct == null ? Struct.getDefaultInstance() : struct;
        }

        public Struct.Builder getCustomDataBuilder() {
            onChanged();
            return (Struct.Builder) getCustomDataFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.PlacementOrBuilder
        public mz9 getCustomDataOrBuilder() {
            y4 y4Var = this.customDataBuilder_;
            if (y4Var != null) {
                return (mz9) y4Var.e();
            }
            Struct struct = this.customData_;
            return struct == null ? Struct.getDefaultInstance() : struct;
        }

        @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return SDKProto.internal_static_bidmachine_protobuf_sdk_Placement_descriptor;
        }

        @Override // io.bidmachine.protobuf.sdk.PlacementOrBuilder
        public HeaderBiddingPlacement getHbPlacement() {
            y4 y4Var = this.hbPlacementBuilder_;
            if (y4Var != null) {
                return (HeaderBiddingPlacement) y4Var.d();
            }
            HeaderBiddingPlacement headerBiddingPlacement = this.hbPlacement_;
            return headerBiddingPlacement == null ? HeaderBiddingPlacement.getDefaultInstance() : headerBiddingPlacement;
        }

        public HeaderBiddingPlacement.Builder getHbPlacementBuilder() {
            onChanged();
            return (HeaderBiddingPlacement.Builder) getHbPlacementFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.PlacementOrBuilder
        public HeaderBiddingPlacementOrBuilder getHbPlacementOrBuilder() {
            y4 y4Var = this.hbPlacementBuilder_;
            if (y4Var != null) {
                return (HeaderBiddingPlacementOrBuilder) y4Var.e();
            }
            HeaderBiddingPlacement headerBiddingPlacement = this.hbPlacement_;
            return headerBiddingPlacement == null ? HeaderBiddingPlacement.getDefaultInstance() : headerBiddingPlacement;
        }

        @Override // io.bidmachine.protobuf.sdk.PlacementOrBuilder
        public StringValue getPlacementId() {
            y4 y4Var = this.placementIdBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.placementId_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getPlacementIdBuilder() {
            onChanged();
            return (StringValue.Builder) getPlacementIdFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.PlacementOrBuilder
        public xy9 getPlacementIdOrBuilder() {
            y4 y4Var = this.placementIdBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.placementId_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.PlacementOrBuilder
        public boolean hasAdFormat() {
            return (this.adFormatBuilder_ == null && this.adFormat_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.PlacementOrBuilder
        public boolean hasCustomData() {
            return (this.customDataBuilder_ == null && this.customData_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.PlacementOrBuilder
        public boolean hasHbPlacement() {
            return (this.hbPlacementBuilder_ == null && this.hbPlacement_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.PlacementOrBuilder
        public boolean hasPlacementId() {
            return (this.placementIdBuilder_ == null && this.placementId_ == null) ? false : true;
        }

        @Override // com.explorestack.protobuf.d3
        public t3 internalGetFieldAccessorTable() {
            t3 t3Var = SDKProto.internal_static_bidmachine_protobuf_sdk_Placement_fieldAccessorTable;
            t3Var.c(Placement.class, Builder.class);
            return t3Var;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeAdFormat(AdFormat adFormat) {
            y4 y4Var = this.adFormatBuilder_;
            if (y4Var != null) {
                y4Var.f(adFormat);
                return this;
            }
            AdFormat adFormat2 = this.adFormat_;
            if (adFormat2 != null) {
                this.adFormat_ = AdFormat.newBuilder(adFormat2).mergeFrom(adFormat).buildPartial();
            } else {
                this.adFormat_ = adFormat;
            }
            onChanged();
            return this;
        }

        public Builder mergeCustomData(Struct struct) {
            y4 y4Var = this.customDataBuilder_;
            if (y4Var != null) {
                y4Var.f(struct);
                return this;
            }
            Struct struct2 = this.customData_;
            if (struct2 != null) {
                this.customData_ = dv9.c(struct2, struct);
            } else {
                this.customData_ = struct;
            }
            onChanged();
            return this;
        }

        public Builder mergeFrom(Placement placement) {
            if (placement == Placement.getDefaultInstance()) {
                return this;
            }
            if (!placement.getAdType().isEmpty()) {
                this.adType_ = placement.adType_;
                onChanged();
            }
            if (placement.hasPlacementId()) {
                mergePlacementId(placement.getPlacementId());
            }
            if (placement.hasCustomData()) {
                mergeCustomData(placement.getCustomData());
            }
            if (placement.hasHbPlacement()) {
                mergeHbPlacement(placement.getHbPlacement());
            }
            if (placement.hasAdFormat()) {
                mergeAdFormat(placement.getAdFormat());
            }
            mergeUnknownFields(((GeneratedMessageV3) placement).unknownFields);
            onChanged();
            return this;
        }

        public Builder mergeHbPlacement(HeaderBiddingPlacement headerBiddingPlacement) {
            y4 y4Var = this.hbPlacementBuilder_;
            if (y4Var != null) {
                y4Var.f(headerBiddingPlacement);
                return this;
            }
            HeaderBiddingPlacement headerBiddingPlacement2 = this.hbPlacement_;
            if (headerBiddingPlacement2 != null) {
                this.hbPlacement_ = HeaderBiddingPlacement.newBuilder(headerBiddingPlacement2).mergeFrom(headerBiddingPlacement).buildPartial();
            } else {
                this.hbPlacement_ = headerBiddingPlacement;
            }
            onChanged();
            return this;
        }

        public Builder mergePlacementId(StringValue stringValue) {
            y4 y4Var = this.placementIdBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.placementId_;
            if (stringValue2 != null) {
                this.placementId_ = do3.c(stringValue2, stringValue);
            } else {
                this.placementId_ = stringValue;
            }
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public final Builder mergeUnknownFields(k5 k5Var) {
            return (Builder) super.mergeUnknownFields(k5Var);
        }

        public Builder setAdFormat(AdFormat.Builder builder) {
            y4 y4Var = this.adFormatBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.adFormat_ = builder.build();
            onChanged();
            return this;
        }

        @Deprecated
        public Builder setAdType(String str) {
            str.getClass();
            this.adType_ = str;
            onChanged();
            return this;
        }

        @Deprecated
        public Builder setAdTypeBytes(ByteString byteString) {
            byteString.getClass();
            b.checkByteStringIsUtf8(byteString);
            this.adType_ = byteString;
            onChanged();
            return this;
        }

        public Builder setCustomData(Struct.Builder builder) {
            y4 y4Var = this.customDataBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.customData_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setHbPlacement(HeaderBiddingPlacement.Builder builder) {
            y4 y4Var = this.hbPlacementBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.hbPlacement_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setPlacementId(StringValue.Builder builder) {
            y4 y4Var = this.placementIdBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.placementId_ = builder.build();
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
        public Placement mo387getDefaultInstanceForType() {
            return Placement.getDefaultInstance();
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
            this.adType_ = "";
            maybeForceBuilderInitialization();
        }

        public Builder setAdFormat(AdFormat adFormat) {
            y4 y4Var = this.adFormatBuilder_;
            if (y4Var == null) {
                adFormat.getClass();
                this.adFormat_ = adFormat;
                onChanged();
                return this;
            }
            y4Var.h(adFormat);
            return this;
        }

        public Builder setCustomData(Struct struct) {
            y4 y4Var = this.customDataBuilder_;
            if (y4Var == null) {
                struct.getClass();
                this.customData_ = struct;
                onChanged();
                return this;
            }
            y4Var.h(struct);
            return this;
        }

        public Builder setHbPlacement(HeaderBiddingPlacement headerBiddingPlacement) {
            y4 y4Var = this.hbPlacementBuilder_;
            if (y4Var == null) {
                headerBiddingPlacement.getClass();
                this.hbPlacement_ = headerBiddingPlacement;
                onChanged();
                return this;
            }
            y4Var.h(headerBiddingPlacement);
            return this;
        }

        public Builder setPlacementId(StringValue stringValue) {
            y4 y4Var = this.placementIdBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.placementId_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof Placement) {
                return mergeFrom((Placement) message);
            }
            super.mergeFrom(message);
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0023  */
        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
            Placement placement = null;
            try {
                try {
                    Placement placement2 = (Placement) Placement.PARSER.parsePartialFrom(jVar, a2Var);
                    if (placement2 != null) {
                        mergeFrom(placement2);
                    }
                    return this;
                } catch (InvalidProtocolBufferException e) {
                    Placement placement3 = (Placement) e.getUnfinishedMessage();
                    try {
                        throw e.unwrapIOException();
                    } catch (Throwable th) {
                        th = th;
                        placement = placement3;
                        if (placement != null) {
                            mergeFrom(placement);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (placement != null) {
                    mergeFrom(placement);
                }
                throw th;
            }
        }
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public Placement mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    public static Placement parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (Placement) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static Placement parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (Placement) PARSER.parseFrom(byteBuffer, a2Var);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static Placement parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Placement) PARSER.parseFrom(byteString);
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Placement parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (Placement) PARSER.parseFrom(byteString, a2Var);
    }

    public static Placement parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Placement) PARSER.parseFrom(bArr);
    }

    public static Placement parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (Placement) PARSER.parseFrom(bArr, a2Var);
    }

    public static Placement parseFrom(InputStream inputStream) throws IOException {
        return (Placement) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static Placement parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (Placement) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static Placement parseFrom(j jVar) throws IOException {
        return (Placement) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    public static Placement parseFrom(j jVar, a2 a2Var) throws IOException {
        return (Placement) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    private Placement(d3 d3Var) {
        super(d3Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    private Placement() {
        this.memoizedIsInitialized = (byte) -1;
        this.adType_ = "";
    }
}
