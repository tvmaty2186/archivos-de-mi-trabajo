package com.crazymaple.eventtracking.apm;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import defpackage.cp;
import defpackage.s91;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ClientAPMConfig extends GeneratedMessageLite<ClientAPMConfig, Builder> implements ClientAPMConfigOrBuilder {
    public static final int CONFIG_VERSION_FIELD_NUMBER = 2;
    private static final ClientAPMConfig DEFAULT_INSTANCE;
    public static final int ENABLED_FIELD_NUMBER = 1;
    public static final int FILE_UPLOAD_FIELD_NUMBER = 8;
    public static final int MAX_BATCH_BYTES_FIELD_NUMBER = 6;
    public static final int MAX_BATCH_EVENTS_FIELD_NUMBER = 5;
    private static volatile Parser<ClientAPMConfig> PARSER = null;
    public static final int REFRESH_INTERVAL_SECONDS_FIELD_NUMBER = 3;
    public static final int REPORT_INTERVAL_SECONDS_FIELD_NUMBER = 4;
    public static final int SAMPLING_RULES_FIELD_NUMBER = 9;
    public static final int SAMPLING_SALT_FIELD_NUMBER = 7;
    public static final int STABILITY_CONFIG_FIELD_NUMBER = 10;
    private int bitField0_;
    private boolean enabled_;
    private FileUploadConfig fileUpload_;
    private long maxBatchBytes_;
    private int maxBatchEvents_;
    private int refreshIntervalSeconds_;
    private int reportIntervalSeconds_;
    private StabilityConfig stabilityConfig_;
    private String configVersion_ = "";
    private String samplingSalt_ = "";
    private Internal.ProtobufList<SamplingRule> samplingRules_ = GeneratedMessageLite.emptyProtobufList();

    static {
        ClientAPMConfig clientAPMConfig = new ClientAPMConfig();
        DEFAULT_INSTANCE = clientAPMConfig;
        GeneratedMessageLite.registerDefaultInstance(ClientAPMConfig.class, clientAPMConfig);
    }

    public static void A(ClientAPMConfig clientAPMConfig) {
        clientAPMConfig.refreshIntervalSeconds_ = 0;
    }

    public static void B(ClientAPMConfig clientAPMConfig, int i2) {
        clientAPMConfig.reportIntervalSeconds_ = i2;
    }

    public static void C(ClientAPMConfig clientAPMConfig) {
        clientAPMConfig.reportIntervalSeconds_ = 0;
    }

    public static void b(ClientAPMConfig clientAPMConfig, boolean z) {
        clientAPMConfig.enabled_ = z;
    }

    public static void c(ClientAPMConfig clientAPMConfig, int i2) {
        clientAPMConfig.maxBatchEvents_ = i2;
    }

    public static void d(ClientAPMConfig clientAPMConfig) {
        clientAPMConfig.maxBatchEvents_ = 0;
    }

    public static void e(ClientAPMConfig clientAPMConfig, long j) {
        clientAPMConfig.maxBatchBytes_ = j;
    }

    public static void f(ClientAPMConfig clientAPMConfig) {
        clientAPMConfig.maxBatchBytes_ = 0L;
    }

    public static void g(ClientAPMConfig clientAPMConfig, String str) {
        clientAPMConfig.getClass();
        str.getClass();
        clientAPMConfig.samplingSalt_ = str;
    }

    public static ClientAPMConfig getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static void h(ClientAPMConfig clientAPMConfig) {
        clientAPMConfig.getClass();
        clientAPMConfig.samplingSalt_ = getDefaultInstance().getSamplingSalt();
    }

    public static void i(ClientAPMConfig clientAPMConfig, ByteString byteString) {
        clientAPMConfig.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        clientAPMConfig.samplingSalt_ = byteString.toStringUtf8();
    }

    public static void j(ClientAPMConfig clientAPMConfig, FileUploadConfig fileUploadConfig) {
        clientAPMConfig.getClass();
        fileUploadConfig.getClass();
        clientAPMConfig.fileUpload_ = fileUploadConfig;
        clientAPMConfig.bitField0_ |= 1;
    }

    public static void k(ClientAPMConfig clientAPMConfig, FileUploadConfig fileUploadConfig) {
        clientAPMConfig.getClass();
        fileUploadConfig.getClass();
        FileUploadConfig fileUploadConfig2 = clientAPMConfig.fileUpload_;
        if (fileUploadConfig2 == null || fileUploadConfig2 == FileUploadConfig.getDefaultInstance()) {
            clientAPMConfig.fileUpload_ = fileUploadConfig;
        } else {
            clientAPMConfig.fileUpload_ = FileUploadConfig.newBuilder(clientAPMConfig.fileUpload_).mergeFrom(fileUploadConfig).buildPartial();
        }
        clientAPMConfig.bitField0_ |= 1;
    }

    public static void l(ClientAPMConfig clientAPMConfig) {
        clientAPMConfig.fileUpload_ = null;
        clientAPMConfig.bitField0_ &= -2;
    }

    public static void m(ClientAPMConfig clientAPMConfig) {
        clientAPMConfig.enabled_ = false;
    }

    public static void n(ClientAPMConfig clientAPMConfig, int i2, SamplingRule samplingRule) {
        clientAPMConfig.getClass();
        samplingRule.getClass();
        clientAPMConfig.D();
        clientAPMConfig.samplingRules_.set(i2, samplingRule);
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static void o(ClientAPMConfig clientAPMConfig, SamplingRule samplingRule) {
        clientAPMConfig.getClass();
        samplingRule.getClass();
        clientAPMConfig.D();
        clientAPMConfig.samplingRules_.add(samplingRule);
    }

    public static void p(ClientAPMConfig clientAPMConfig, int i2, SamplingRule samplingRule) {
        clientAPMConfig.getClass();
        samplingRule.getClass();
        clientAPMConfig.D();
        clientAPMConfig.samplingRules_.add(i2, samplingRule);
    }

    public static ClientAPMConfig parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ClientAPMConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ClientAPMConfig parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (ClientAPMConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<ClientAPMConfig> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    public static void q(ClientAPMConfig clientAPMConfig, Iterable iterable) {
        clientAPMConfig.D();
        AbstractMessageLite.addAll(iterable, (List) clientAPMConfig.samplingRules_);
    }

    public static void r(ClientAPMConfig clientAPMConfig) {
        clientAPMConfig.getClass();
        clientAPMConfig.samplingRules_ = GeneratedMessageLite.emptyProtobufList();
    }

    public static void s(ClientAPMConfig clientAPMConfig, int i2) {
        clientAPMConfig.D();
        clientAPMConfig.samplingRules_.remove(i2);
    }

    public static void t(ClientAPMConfig clientAPMConfig, StabilityConfig stabilityConfig) {
        clientAPMConfig.getClass();
        stabilityConfig.getClass();
        clientAPMConfig.stabilityConfig_ = stabilityConfig;
        clientAPMConfig.bitField0_ |= 2;
    }

    public static void u(ClientAPMConfig clientAPMConfig, StabilityConfig stabilityConfig) {
        clientAPMConfig.getClass();
        stabilityConfig.getClass();
        StabilityConfig stabilityConfig2 = clientAPMConfig.stabilityConfig_;
        if (stabilityConfig2 == null || stabilityConfig2 == StabilityConfig.getDefaultInstance()) {
            clientAPMConfig.stabilityConfig_ = stabilityConfig;
        } else {
            clientAPMConfig.stabilityConfig_ = StabilityConfig.newBuilder(clientAPMConfig.stabilityConfig_).mergeFrom(stabilityConfig).buildPartial();
        }
        clientAPMConfig.bitField0_ |= 2;
    }

    public static void v(ClientAPMConfig clientAPMConfig) {
        clientAPMConfig.stabilityConfig_ = null;
        clientAPMConfig.bitField0_ &= -3;
    }

    public static void w(ClientAPMConfig clientAPMConfig, String str) {
        clientAPMConfig.getClass();
        str.getClass();
        clientAPMConfig.configVersion_ = str;
    }

    public static void x(ClientAPMConfig clientAPMConfig) {
        clientAPMConfig.getClass();
        clientAPMConfig.configVersion_ = getDefaultInstance().getConfigVersion();
    }

    public static void y(ClientAPMConfig clientAPMConfig, ByteString byteString) {
        clientAPMConfig.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        clientAPMConfig.configVersion_ = byteString.toStringUtf8();
    }

    public static void z(ClientAPMConfig clientAPMConfig, int i2) {
        clientAPMConfig.refreshIntervalSeconds_ = i2;
    }

    public final void D() {
        Internal.ProtobufList<SamplingRule> protobufList = this.samplingRules_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.samplingRules_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (s91.a[methodToInvoke.ordinal()]) {
            case 1:
                return new ClientAPMConfig();
            case 2:
                return new Builder(0);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\n\u0000\u0001\u0001\n\n\u0000\u0001\u0000\u0001\u0007\u0002Ȉ\u0003\u000b\u0004\u000b\u0005\u000b\u0006\u0003\u0007Ȉ\bဉ\u0000\t\u001b\nဉ\u0001", new Object[]{"bitField0_", "enabled_", "configVersion_", "refreshIntervalSeconds_", "reportIntervalSeconds_", "maxBatchEvents_", "maxBatchBytes_", "samplingSalt_", "fileUpload_", "samplingRules_", SamplingRule.class, "stabilityConfig_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ClientAPMConfig> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (ClientAPMConfig.class) {
                    try {
                        defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                            PARSER = defaultInstanceBasedParser;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return defaultInstanceBasedParser;
            case 6:
                return (byte) 1;
            default:
                cp.g();
            case 7:
                return null;
        }
    }

    @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
    public String getConfigVersion() {
        return this.configVersion_;
    }

    @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
    public ByteString getConfigVersionBytes() {
        return ByteString.copyFromUtf8(this.configVersion_);
    }

    @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
    public boolean getEnabled() {
        return this.enabled_;
    }

    @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
    public FileUploadConfig getFileUpload() {
        FileUploadConfig fileUploadConfig = this.fileUpload_;
        return fileUploadConfig == null ? FileUploadConfig.getDefaultInstance() : fileUploadConfig;
    }

    @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
    public long getMaxBatchBytes() {
        return this.maxBatchBytes_;
    }

    @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
    public int getMaxBatchEvents() {
        return this.maxBatchEvents_;
    }

    @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
    public int getRefreshIntervalSeconds() {
        return this.refreshIntervalSeconds_;
    }

    @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
    public int getReportIntervalSeconds() {
        return this.reportIntervalSeconds_;
    }

    @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
    public SamplingRule getSamplingRules(int i2) {
        return this.samplingRules_.get(i2);
    }

    @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
    public int getSamplingRulesCount() {
        return this.samplingRules_.size();
    }

    @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
    public List<SamplingRule> getSamplingRulesList() {
        return this.samplingRules_;
    }

    public SamplingRuleOrBuilder getSamplingRulesOrBuilder(int i2) {
        return this.samplingRules_.get(i2);
    }

    public List<? extends SamplingRuleOrBuilder> getSamplingRulesOrBuilderList() {
        return this.samplingRules_;
    }

    @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
    public String getSamplingSalt() {
        return this.samplingSalt_;
    }

    @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
    public ByteString getSamplingSaltBytes() {
        return ByteString.copyFromUtf8(this.samplingSalt_);
    }

    @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
    public StabilityConfig getStabilityConfig() {
        StabilityConfig stabilityConfig = this.stabilityConfig_;
        return stabilityConfig == null ? StabilityConfig.getDefaultInstance() : stabilityConfig;
    }

    @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
    public boolean hasFileUpload() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
    public boolean hasStabilityConfig() {
        return (this.bitField0_ & 2) != 0;
    }

    public static Builder newBuilder(ClientAPMConfig clientAPMConfig) {
        return DEFAULT_INSTANCE.createBuilder(clientAPMConfig);
    }

    public static ClientAPMConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ClientAPMConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ClientAPMConfig parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ClientAPMConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ClientAPMConfig parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ClientAPMConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ClientAPMConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ClientAPMConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ClientAPMConfig parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ClientAPMConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ClientAPMConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ClientAPMConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ClientAPMConfig parseFrom(InputStream inputStream) throws IOException {
        return (ClientAPMConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ClientAPMConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ClientAPMConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class Builder extends GeneratedMessageLite.Builder<ClientAPMConfig, Builder> implements ClientAPMConfigOrBuilder {
        public Builder(int i2) {
            super(ClientAPMConfig.DEFAULT_INSTANCE);
        }

        public Builder addAllSamplingRules(Iterable<? extends SamplingRule> iterable) {
            copyOnWrite();
            ClientAPMConfig.q((ClientAPMConfig) this.instance, iterable);
            return this;
        }

        public Builder addSamplingRules(SamplingRule.Builder builder) {
            copyOnWrite();
            ClientAPMConfig.o((ClientAPMConfig) this.instance, builder.build());
            return this;
        }

        public Builder clearConfigVersion() {
            copyOnWrite();
            ClientAPMConfig.x((ClientAPMConfig) this.instance);
            return this;
        }

        public Builder clearEnabled() {
            copyOnWrite();
            ClientAPMConfig.m((ClientAPMConfig) this.instance);
            return this;
        }

        public Builder clearFileUpload() {
            copyOnWrite();
            ClientAPMConfig.l((ClientAPMConfig) this.instance);
            return this;
        }

        public Builder clearMaxBatchBytes() {
            copyOnWrite();
            ClientAPMConfig.f((ClientAPMConfig) this.instance);
            return this;
        }

        public Builder clearMaxBatchEvents() {
            copyOnWrite();
            ClientAPMConfig.d((ClientAPMConfig) this.instance);
            return this;
        }

        public Builder clearRefreshIntervalSeconds() {
            copyOnWrite();
            ClientAPMConfig.A((ClientAPMConfig) this.instance);
            return this;
        }

        public Builder clearReportIntervalSeconds() {
            copyOnWrite();
            ClientAPMConfig.C((ClientAPMConfig) this.instance);
            return this;
        }

        public Builder clearSamplingRules() {
            copyOnWrite();
            ClientAPMConfig.r((ClientAPMConfig) this.instance);
            return this;
        }

        public Builder clearSamplingSalt() {
            copyOnWrite();
            ClientAPMConfig.h((ClientAPMConfig) this.instance);
            return this;
        }

        public Builder clearStabilityConfig() {
            copyOnWrite();
            ClientAPMConfig.v((ClientAPMConfig) this.instance);
            return this;
        }

        @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
        public String getConfigVersion() {
            return ((ClientAPMConfig) this.instance).getConfigVersion();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
        public ByteString getConfigVersionBytes() {
            return ((ClientAPMConfig) this.instance).getConfigVersionBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
        public boolean getEnabled() {
            return ((ClientAPMConfig) this.instance).getEnabled();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
        public FileUploadConfig getFileUpload() {
            return ((ClientAPMConfig) this.instance).getFileUpload();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
        public long getMaxBatchBytes() {
            return ((ClientAPMConfig) this.instance).getMaxBatchBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
        public int getMaxBatchEvents() {
            return ((ClientAPMConfig) this.instance).getMaxBatchEvents();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
        public int getRefreshIntervalSeconds() {
            return ((ClientAPMConfig) this.instance).getRefreshIntervalSeconds();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
        public int getReportIntervalSeconds() {
            return ((ClientAPMConfig) this.instance).getReportIntervalSeconds();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
        public SamplingRule getSamplingRules(int i2) {
            return ((ClientAPMConfig) this.instance).getSamplingRules(i2);
        }

        @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
        public int getSamplingRulesCount() {
            return ((ClientAPMConfig) this.instance).getSamplingRulesCount();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
        public List<SamplingRule> getSamplingRulesList() {
            return Collections.unmodifiableList(((ClientAPMConfig) this.instance).getSamplingRulesList());
        }

        @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
        public String getSamplingSalt() {
            return ((ClientAPMConfig) this.instance).getSamplingSalt();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
        public ByteString getSamplingSaltBytes() {
            return ((ClientAPMConfig) this.instance).getSamplingSaltBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
        public StabilityConfig getStabilityConfig() {
            return ((ClientAPMConfig) this.instance).getStabilityConfig();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
        public boolean hasFileUpload() {
            return ((ClientAPMConfig) this.instance).hasFileUpload();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientAPMConfigOrBuilder
        public boolean hasStabilityConfig() {
            return ((ClientAPMConfig) this.instance).hasStabilityConfig();
        }

        public Builder mergeFileUpload(FileUploadConfig fileUploadConfig) {
            copyOnWrite();
            ClientAPMConfig.k((ClientAPMConfig) this.instance, fileUploadConfig);
            return this;
        }

        public Builder mergeStabilityConfig(StabilityConfig stabilityConfig) {
            copyOnWrite();
            ClientAPMConfig.u((ClientAPMConfig) this.instance, stabilityConfig);
            return this;
        }

        public Builder removeSamplingRules(int i2) {
            copyOnWrite();
            ClientAPMConfig.s((ClientAPMConfig) this.instance, i2);
            return this;
        }

        public Builder setConfigVersion(String str) {
            copyOnWrite();
            ClientAPMConfig.w((ClientAPMConfig) this.instance, str);
            return this;
        }

        public Builder setConfigVersionBytes(ByteString byteString) {
            copyOnWrite();
            ClientAPMConfig.y((ClientAPMConfig) this.instance, byteString);
            return this;
        }

        public Builder setEnabled(boolean z) {
            copyOnWrite();
            ClientAPMConfig.b((ClientAPMConfig) this.instance, z);
            return this;
        }

        public Builder setFileUpload(FileUploadConfig.Builder builder) {
            copyOnWrite();
            ClientAPMConfig.j((ClientAPMConfig) this.instance, builder.build());
            return this;
        }

        public Builder setMaxBatchBytes(long j) {
            copyOnWrite();
            ClientAPMConfig.e((ClientAPMConfig) this.instance, j);
            return this;
        }

        public Builder setMaxBatchEvents(int i2) {
            copyOnWrite();
            ClientAPMConfig.c((ClientAPMConfig) this.instance, i2);
            return this;
        }

        public Builder setRefreshIntervalSeconds(int i2) {
            copyOnWrite();
            ClientAPMConfig.z((ClientAPMConfig) this.instance, i2);
            return this;
        }

        public Builder setReportIntervalSeconds(int i2) {
            copyOnWrite();
            ClientAPMConfig.B((ClientAPMConfig) this.instance, i2);
            return this;
        }

        public Builder setSamplingRules(int i2, SamplingRule.Builder builder) {
            copyOnWrite();
            ClientAPMConfig.n((ClientAPMConfig) this.instance, i2, builder.build());
            return this;
        }

        public Builder setSamplingSalt(String str) {
            copyOnWrite();
            ClientAPMConfig.g((ClientAPMConfig) this.instance, str);
            return this;
        }

        public Builder setSamplingSaltBytes(ByteString byteString) {
            copyOnWrite();
            ClientAPMConfig.i((ClientAPMConfig) this.instance, byteString);
            return this;
        }

        public Builder setStabilityConfig(StabilityConfig.Builder builder) {
            copyOnWrite();
            ClientAPMConfig.t((ClientAPMConfig) this.instance, builder.build());
            return this;
        }

        public Builder addSamplingRules(int i2, SamplingRule samplingRule) {
            copyOnWrite();
            ClientAPMConfig.p((ClientAPMConfig) this.instance, i2, samplingRule);
            return this;
        }

        public Builder setFileUpload(FileUploadConfig fileUploadConfig) {
            copyOnWrite();
            ClientAPMConfig.j((ClientAPMConfig) this.instance, fileUploadConfig);
            return this;
        }

        public Builder setSamplingRules(int i2, SamplingRule samplingRule) {
            copyOnWrite();
            ClientAPMConfig.n((ClientAPMConfig) this.instance, i2, samplingRule);
            return this;
        }

        public Builder setStabilityConfig(StabilityConfig stabilityConfig) {
            copyOnWrite();
            ClientAPMConfig.t((ClientAPMConfig) this.instance, stabilityConfig);
            return this;
        }

        public Builder addSamplingRules(SamplingRule samplingRule) {
            copyOnWrite();
            ClientAPMConfig.o((ClientAPMConfig) this.instance, samplingRule);
            return this;
        }

        public Builder addSamplingRules(int i2, SamplingRule.Builder builder) {
            copyOnWrite();
            ClientAPMConfig.p((ClientAPMConfig) this.instance, i2, builder.build());
            return this;
        }
    }

    public static ClientAPMConfig parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ClientAPMConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ClientAPMConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ClientAPMConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
