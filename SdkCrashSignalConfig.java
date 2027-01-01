package io.bidmachine.protobuf;

import com.explorestack.protobuf.AbstractMessage;
import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.GeneratedMessageV3;
import com.explorestack.protobuf.InvalidProtocolBufferException;
import com.explorestack.protobuf.Message;
import com.explorestack.protobuf.a2;
import com.explorestack.protobuf.d3;
import com.explorestack.protobuf.e3;
import com.explorestack.protobuf.i5;
import com.explorestack.protobuf.j;
import com.explorestack.protobuf.k5;
import com.explorestack.protobuf.n;
import com.explorestack.protobuf.t3;
import com.explorestack.protobuf.w3;
import defpackage.g2;
import defpackage.il7;
import defpackage.v64;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class SdkCrashSignalConfig extends GeneratedMessageV3 implements SdkCrashSignalConfigOrBuilder {
    public static final int ANR_TRACKING_ENABLED_FIELD_NUMBER = 2;
    public static final int CRASH_TRACKING_ENABLED_FIELD_NUMBER = 1;
    private static final SdkCrashSignalConfig DEFAULT_INSTANCE = new SdkCrashSignalConfig();
    private static final il7 PARSER = new g2() { // from class: io.bidmachine.protobuf.SdkCrashSignalConfig.1
        @Override // defpackage.il7
        public SdkCrashSignalConfig parsePartialFrom(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
            return new SdkCrashSignalConfig(jVar, a2Var);
        }
    };
    private static final long serialVersionUID = 0;
    private boolean anrTrackingEnabled_;
    private boolean crashTrackingEnabled_;
    private byte memoizedIsInitialized;

    private SdkCrashSignalConfig(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
        this();
        a2Var.getClass();
        i5 i5VarB = k5.b();
        boolean z = false;
        while (!z) {
            try {
                try {
                    int iF = jVar.F();
                    if (iF != 0) {
                        if (iF == 8) {
                            this.crashTrackingEnabled_ = jVar.l();
                        } else if (iF == 16) {
                            this.anrTrackingEnabled_ = jVar.l();
                        } else if (!parseUnknownField(jVar, i5VarB, a2Var, iF)) {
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

    public static SdkCrashSignalConfig getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return InitProto.internal_static_bidmachine_protobuf_SdkCrashSignalConfig_descriptor;
    }

    public static Builder newBuilder(SdkCrashSignalConfig sdkCrashSignalConfig) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(sdkCrashSignalConfig);
    }

    public static SdkCrashSignalConfig parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SdkCrashSignalConfig) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SdkCrashSignalConfig parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (SdkCrashSignalConfig) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SdkCrashSignalConfig)) {
            return super.equals(obj);
        }
        SdkCrashSignalConfig sdkCrashSignalConfig = (SdkCrashSignalConfig) obj;
        return getCrashTrackingEnabled() == sdkCrashSignalConfig.getCrashTrackingEnabled() && getAnrTrackingEnabled() == sdkCrashSignalConfig.getAnrTrackingEnabled() && this.unknownFields.equals(sdkCrashSignalConfig.unknownFields);
    }

    @Override // io.bidmachine.protobuf.SdkCrashSignalConfigOrBuilder
    public boolean getAnrTrackingEnabled() {
        return this.anrTrackingEnabled_;
    }

    @Override // io.bidmachine.protobuf.SdkCrashSignalConfigOrBuilder
    public boolean getCrashTrackingEnabled() {
        return this.crashTrackingEnabled_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public il7 getParserForType() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public int getSerializedSize() {
        int i2 = this.memoizedSize;
        if (i2 != -1) {
            return i2;
        }
        int iC = this.crashTrackingEnabled_ ? n.c(1) : 0;
        if (this.anrTrackingEnabled_) {
            iC += n.c(2);
        }
        int serializedSize = this.unknownFields.getSerializedSize() + iC;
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
        int iHashCode = this.unknownFields.a.hashCode() + ((w3.c(getAnrTrackingEnabled()) + ((((w3.c(getCrashTrackingEnabled()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public t3 internalGetFieldAccessorTable() {
        t3 t3Var = InitProto.internal_static_bidmachine_protobuf_SdkCrashSignalConfig_fieldAccessorTable;
        t3Var.c(SdkCrashSignalConfig.class, Builder.class);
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
        return new SdkCrashSignalConfig();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        boolean z = this.crashTrackingEnabled_;
        if (z) {
            nVar.B(1, z);
        }
        boolean z2 = this.anrTrackingEnabled_;
        if (z2) {
            nVar.B(2, z2);
        }
        this.unknownFields.writeTo(nVar);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder extends d3 implements SdkCrashSignalConfigOrBuilder {
        private boolean anrTrackingEnabled_;
        private boolean crashTrackingEnabled_;

        private Builder() {
            super(null);
            maybeForceBuilderInitialization();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return InitProto.internal_static_bidmachine_protobuf_SdkCrashSignalConfig_descriptor;
        }

        private void maybeForceBuilderInitialization() {
            boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public SdkCrashSignalConfig build() {
            SdkCrashSignalConfig sdkCrashSignalConfigBuildPartial = buildPartial();
            if (sdkCrashSignalConfigBuildPartial.isInitialized()) {
                return sdkCrashSignalConfigBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) sdkCrashSignalConfigBuildPartial);
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public SdkCrashSignalConfig buildPartial() {
            SdkCrashSignalConfig sdkCrashSignalConfig = new SdkCrashSignalConfig(this);
            sdkCrashSignalConfig.crashTrackingEnabled_ = this.crashTrackingEnabled_;
            sdkCrashSignalConfig.anrTrackingEnabled_ = this.anrTrackingEnabled_;
            onBuilt();
            return sdkCrashSignalConfig;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Builder clear() {
            super.clear();
            this.crashTrackingEnabled_ = false;
            this.anrTrackingEnabled_ = false;
            return this;
        }

        public Builder clearAnrTrackingEnabled() {
            this.anrTrackingEnabled_ = false;
            onChanged();
            return this;
        }

        public Builder clearCrashTrackingEnabled() {
            this.crashTrackingEnabled_ = false;
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder
        /* JADX INFO: renamed from: clone */
        public Builder mo379clone() {
            return (Builder) super.mo379clone();
        }

        @Override // io.bidmachine.protobuf.SdkCrashSignalConfigOrBuilder
        public boolean getAnrTrackingEnabled() {
            return this.anrTrackingEnabled_;
        }

        @Override // io.bidmachine.protobuf.SdkCrashSignalConfigOrBuilder
        public boolean getCrashTrackingEnabled() {
            return this.crashTrackingEnabled_;
        }

        @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return InitProto.internal_static_bidmachine_protobuf_SdkCrashSignalConfig_descriptor;
        }

        @Override // com.explorestack.protobuf.d3
        public t3 internalGetFieldAccessorTable() {
            t3 t3Var = InitProto.internal_static_bidmachine_protobuf_SdkCrashSignalConfig_fieldAccessorTable;
            t3Var.c(SdkCrashSignalConfig.class, Builder.class);
            return t3Var;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeFrom(SdkCrashSignalConfig sdkCrashSignalConfig) {
            if (sdkCrashSignalConfig == SdkCrashSignalConfig.getDefaultInstance()) {
                return this;
            }
            if (sdkCrashSignalConfig.getCrashTrackingEnabled()) {
                setCrashTrackingEnabled(sdkCrashSignalConfig.getCrashTrackingEnabled());
            }
            if (sdkCrashSignalConfig.getAnrTrackingEnabled()) {
                setAnrTrackingEnabled(sdkCrashSignalConfig.getAnrTrackingEnabled());
            }
            mergeUnknownFields(((GeneratedMessageV3) sdkCrashSignalConfig).unknownFields);
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public final Builder mergeUnknownFields(k5 k5Var) {
            return (Builder) super.mergeUnknownFields(k5Var);
        }

        public Builder setAnrTrackingEnabled(boolean z) {
            this.anrTrackingEnabled_ = z;
            onChanged();
            return this;
        }

        public Builder setCrashTrackingEnabled(boolean z) {
            this.crashTrackingEnabled_ = z;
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
        public SdkCrashSignalConfig mo387getDefaultInstanceForType() {
            return SdkCrashSignalConfig.getDefaultInstance();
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
            maybeForceBuilderInitialization();
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof SdkCrashSignalConfig) {
                return mergeFrom((SdkCrashSignalConfig) message);
            }
            super.mergeFrom(message);
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0023  */
        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
            SdkCrashSignalConfig sdkCrashSignalConfig = null;
            try {
                try {
                    SdkCrashSignalConfig sdkCrashSignalConfig2 = (SdkCrashSignalConfig) SdkCrashSignalConfig.PARSER.parsePartialFrom(jVar, a2Var);
                    if (sdkCrashSignalConfig2 != null) {
                        mergeFrom(sdkCrashSignalConfig2);
                    }
                    return this;
                } catch (InvalidProtocolBufferException e) {
                    SdkCrashSignalConfig sdkCrashSignalConfig3 = (SdkCrashSignalConfig) e.getUnfinishedMessage();
                    try {
                        throw e.unwrapIOException();
                    } catch (Throwable th) {
                        th = th;
                        sdkCrashSignalConfig = sdkCrashSignalConfig3;
                        if (sdkCrashSignalConfig != null) {
                            mergeFrom(sdkCrashSignalConfig);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (sdkCrashSignalConfig != null) {
                    mergeFrom(sdkCrashSignalConfig);
                }
                throw th;
            }
        }
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public SdkCrashSignalConfig mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    public static SdkCrashSignalConfig parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (SdkCrashSignalConfig) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static SdkCrashSignalConfig parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (SdkCrashSignalConfig) PARSER.parseFrom(byteBuffer, a2Var);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static SdkCrashSignalConfig parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (SdkCrashSignalConfig) PARSER.parseFrom(byteString);
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static SdkCrashSignalConfig parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (SdkCrashSignalConfig) PARSER.parseFrom(byteString, a2Var);
    }

    public static SdkCrashSignalConfig parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (SdkCrashSignalConfig) PARSER.parseFrom(bArr);
    }

    public static SdkCrashSignalConfig parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (SdkCrashSignalConfig) PARSER.parseFrom(bArr, a2Var);
    }

    public static SdkCrashSignalConfig parseFrom(InputStream inputStream) throws IOException {
        return (SdkCrashSignalConfig) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static SdkCrashSignalConfig parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (SdkCrashSignalConfig) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static SdkCrashSignalConfig parseFrom(j jVar) throws IOException {
        return (SdkCrashSignalConfig) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    public static SdkCrashSignalConfig parseFrom(j jVar, a2 a2Var) throws IOException {
        return (SdkCrashSignalConfig) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    private SdkCrashSignalConfig(d3 d3Var) {
        super(d3Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    private SdkCrashSignalConfig() {
        this.memoizedIsInitialized = (byte) -1;
    }
}
