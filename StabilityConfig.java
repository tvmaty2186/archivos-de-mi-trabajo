package com.crazymaple.eventtracking.apm;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import defpackage.cp;
import defpackage.ot9;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class StabilityConfig extends GeneratedMessageLite<StabilityConfig, Builder> implements StabilityConfigOrBuilder {
    public static final int ANR_ENABLED_FIELD_NUMBER = 10;
    public static final int CRASH_ENABLED_FIELD_NUMBER = 9;
    public static final int CRASH_REPORT_ENABLED_FIELD_NUMBER = 2;
    public static final int DAILY_REPORT_LIMIT_FIELD_NUMBER = 8;
    private static final StabilityConfig DEFAULT_INSTANCE;
    public static final int DUP_STACK_LIMIT_24H_FIELD_NUMBER = 7;
    public static final int FREEZE_MS_FIELD_NUMBER = 5;
    public static final int LAG_MONITOR_ENABLED_FIELD_NUMBER = 1;
    public static final int LAG_NOTIFY_MS_FIELD_NUMBER = 3;
    public static final int LAG_REPORT_MS_FIELD_NUMBER = 4;
    private static volatile Parser<StabilityConfig> PARSER = null;
    public static final int SAMPLE_INTERVAL_MS_FIELD_NUMBER = 6;
    private boolean anrEnabled_;
    private int bitField0_;
    private boolean crashEnabled_;
    private boolean crashReportEnabled_;
    private int dailyReportLimit_;
    private int dupStackLimit24H_;
    private int freezeMs_;
    private boolean lagMonitorEnabled_;
    private int lagNotifyMs_;
    private int lagReportMs_;
    private int sampleIntervalMs_;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class Builder extends GeneratedMessageLite.Builder<StabilityConfig, Builder> implements StabilityConfigOrBuilder {
        public Builder(int i2) {
            super(StabilityConfig.DEFAULT_INSTANCE);
        }

        public Builder clearAnrEnabled() {
            copyOnWrite();
            StabilityConfig.n((StabilityConfig) this.instance);
            return this;
        }

        public Builder clearCrashEnabled() {
            copyOnWrite();
            StabilityConfig.k((StabilityConfig) this.instance);
            return this;
        }

        public Builder clearCrashReportEnabled() {
            copyOnWrite();
            StabilityConfig.p((StabilityConfig) this.instance);
            return this;
        }

        public Builder clearDailyReportLimit() {
            copyOnWrite();
            StabilityConfig.i((StabilityConfig) this.instance);
            return this;
        }

        public Builder clearDupStackLimit24H() {
            copyOnWrite();
            StabilityConfig.g((StabilityConfig) this.instance);
            return this;
        }

        public Builder clearFreezeMs() {
            copyOnWrite();
            StabilityConfig.c((StabilityConfig) this.instance);
            return this;
        }

        public Builder clearLagMonitorEnabled() {
            copyOnWrite();
            StabilityConfig.m((StabilityConfig) this.instance);
            return this;
        }

        public Builder clearLagNotifyMs() {
            copyOnWrite();
            StabilityConfig.r((StabilityConfig) this.instance);
            return this;
        }

        public Builder clearLagReportMs() {
            copyOnWrite();
            StabilityConfig.t((StabilityConfig) this.instance);
            return this;
        }

        public Builder clearSampleIntervalMs() {
            copyOnWrite();
            StabilityConfig.e((StabilityConfig) this.instance);
            return this;
        }

        @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
        public boolean getAnrEnabled() {
            return ((StabilityConfig) this.instance).getAnrEnabled();
        }

        @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
        public boolean getCrashEnabled() {
            return ((StabilityConfig) this.instance).getCrashEnabled();
        }

        @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
        public boolean getCrashReportEnabled() {
            return ((StabilityConfig) this.instance).getCrashReportEnabled();
        }

        @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
        public int getDailyReportLimit() {
            return ((StabilityConfig) this.instance).getDailyReportLimit();
        }

        @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
        public int getDupStackLimit24H() {
            return ((StabilityConfig) this.instance).getDupStackLimit24H();
        }

        @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
        public int getFreezeMs() {
            return ((StabilityConfig) this.instance).getFreezeMs();
        }

        @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
        public boolean getLagMonitorEnabled() {
            return ((StabilityConfig) this.instance).getLagMonitorEnabled();
        }

        @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
        public int getLagNotifyMs() {
            return ((StabilityConfig) this.instance).getLagNotifyMs();
        }

        @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
        public int getLagReportMs() {
            return ((StabilityConfig) this.instance).getLagReportMs();
        }

        @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
        public int getSampleIntervalMs() {
            return ((StabilityConfig) this.instance).getSampleIntervalMs();
        }

        @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
        public boolean hasAnrEnabled() {
            return ((StabilityConfig) this.instance).hasAnrEnabled();
        }

        @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
        public boolean hasCrashEnabled() {
            return ((StabilityConfig) this.instance).hasCrashEnabled();
        }

        @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
        public boolean hasCrashReportEnabled() {
            return ((StabilityConfig) this.instance).hasCrashReportEnabled();
        }

        @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
        public boolean hasDailyReportLimit() {
            return ((StabilityConfig) this.instance).hasDailyReportLimit();
        }

        @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
        public boolean hasDupStackLimit24H() {
            return ((StabilityConfig) this.instance).hasDupStackLimit24H();
        }

        @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
        public boolean hasFreezeMs() {
            return ((StabilityConfig) this.instance).hasFreezeMs();
        }

        @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
        public boolean hasLagMonitorEnabled() {
            return ((StabilityConfig) this.instance).hasLagMonitorEnabled();
        }

        @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
        public boolean hasLagNotifyMs() {
            return ((StabilityConfig) this.instance).hasLagNotifyMs();
        }

        @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
        public boolean hasLagReportMs() {
            return ((StabilityConfig) this.instance).hasLagReportMs();
        }

        @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
        public boolean hasSampleIntervalMs() {
            return ((StabilityConfig) this.instance).hasSampleIntervalMs();
        }

        public Builder setAnrEnabled(boolean z) {
            copyOnWrite();
            StabilityConfig.l((StabilityConfig) this.instance, z);
            return this;
        }

        public Builder setCrashEnabled(boolean z) {
            copyOnWrite();
            StabilityConfig.j((StabilityConfig) this.instance, z);
            return this;
        }

        public Builder setCrashReportEnabled(boolean z) {
            copyOnWrite();
            StabilityConfig.o((StabilityConfig) this.instance, z);
            return this;
        }

        public Builder setDailyReportLimit(int i2) {
            copyOnWrite();
            StabilityConfig.h((StabilityConfig) this.instance, i2);
            return this;
        }

        public Builder setDupStackLimit24H(int i2) {
            copyOnWrite();
            StabilityConfig.f((StabilityConfig) this.instance, i2);
            return this;
        }

        public Builder setFreezeMs(int i2) {
            copyOnWrite();
            StabilityConfig.u((StabilityConfig) this.instance, i2);
            return this;
        }

        public Builder setLagMonitorEnabled(boolean z) {
            copyOnWrite();
            StabilityConfig.b((StabilityConfig) this.instance, z);
            return this;
        }

        public Builder setLagNotifyMs(int i2) {
            copyOnWrite();
            StabilityConfig.q((StabilityConfig) this.instance, i2);
            return this;
        }

        public Builder setLagReportMs(int i2) {
            copyOnWrite();
            StabilityConfig.s((StabilityConfig) this.instance, i2);
            return this;
        }

        public Builder setSampleIntervalMs(int i2) {
            copyOnWrite();
            StabilityConfig.d((StabilityConfig) this.instance, i2);
            return this;
        }
    }

    static {
        StabilityConfig stabilityConfig = new StabilityConfig();
        DEFAULT_INSTANCE = stabilityConfig;
        GeneratedMessageLite.registerDefaultInstance(StabilityConfig.class, stabilityConfig);
    }

    public static void b(StabilityConfig stabilityConfig, boolean z) {
        stabilityConfig.bitField0_ |= 1;
        stabilityConfig.lagMonitorEnabled_ = z;
    }

    public static void c(StabilityConfig stabilityConfig) {
        stabilityConfig.bitField0_ &= -17;
        stabilityConfig.freezeMs_ = 0;
    }

    public static void d(StabilityConfig stabilityConfig, int i2) {
        stabilityConfig.bitField0_ |= 32;
        stabilityConfig.sampleIntervalMs_ = i2;
    }

    public static void e(StabilityConfig stabilityConfig) {
        stabilityConfig.bitField0_ &= -33;
        stabilityConfig.sampleIntervalMs_ = 0;
    }

    public static void f(StabilityConfig stabilityConfig, int i2) {
        stabilityConfig.bitField0_ |= 64;
        stabilityConfig.dupStackLimit24H_ = i2;
    }

    public static void g(StabilityConfig stabilityConfig) {
        stabilityConfig.bitField0_ &= -65;
        stabilityConfig.dupStackLimit24H_ = 0;
    }

    public static StabilityConfig getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static void h(StabilityConfig stabilityConfig, int i2) {
        stabilityConfig.bitField0_ |= 128;
        stabilityConfig.dailyReportLimit_ = i2;
    }

    public static void i(StabilityConfig stabilityConfig) {
        stabilityConfig.bitField0_ &= -129;
        stabilityConfig.dailyReportLimit_ = 0;
    }

    public static void j(StabilityConfig stabilityConfig, boolean z) {
        stabilityConfig.bitField0_ |= 256;
        stabilityConfig.crashEnabled_ = z;
    }

    public static void k(StabilityConfig stabilityConfig) {
        stabilityConfig.bitField0_ &= -257;
        stabilityConfig.crashEnabled_ = false;
    }

    public static void l(StabilityConfig stabilityConfig, boolean z) {
        stabilityConfig.bitField0_ |= 512;
        stabilityConfig.anrEnabled_ = z;
    }

    public static void m(StabilityConfig stabilityConfig) {
        stabilityConfig.bitField0_ &= -2;
        stabilityConfig.lagMonitorEnabled_ = false;
    }

    public static void n(StabilityConfig stabilityConfig) {
        stabilityConfig.bitField0_ &= -513;
        stabilityConfig.anrEnabled_ = false;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static void o(StabilityConfig stabilityConfig, boolean z) {
        stabilityConfig.bitField0_ |= 2;
        stabilityConfig.crashReportEnabled_ = z;
    }

    public static void p(StabilityConfig stabilityConfig) {
        stabilityConfig.bitField0_ &= -3;
        stabilityConfig.crashReportEnabled_ = false;
    }

    public static StabilityConfig parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (StabilityConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static StabilityConfig parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (StabilityConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<StabilityConfig> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    public static void q(StabilityConfig stabilityConfig, int i2) {
        stabilityConfig.bitField0_ |= 4;
        stabilityConfig.lagNotifyMs_ = i2;
    }

    public static void r(StabilityConfig stabilityConfig) {
        stabilityConfig.bitField0_ &= -5;
        stabilityConfig.lagNotifyMs_ = 0;
    }

    public static void s(StabilityConfig stabilityConfig, int i2) {
        stabilityConfig.bitField0_ |= 8;
        stabilityConfig.lagReportMs_ = i2;
    }

    public static void t(StabilityConfig stabilityConfig) {
        stabilityConfig.bitField0_ &= -9;
        stabilityConfig.lagReportMs_ = 0;
    }

    public static void u(StabilityConfig stabilityConfig, int i2) {
        stabilityConfig.bitField0_ |= 16;
        stabilityConfig.freezeMs_ = i2;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (ot9.a[methodToInvoke.ordinal()]) {
            case 1:
                return new StabilityConfig();
            case 2:
                return new Builder(0);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဋ\u0002\u0004ဋ\u0003\u0005ဋ\u0004\u0006ဋ\u0005\u0007ဋ\u0006\bဋ\u0007\tဇ\b\nဇ\t", new Object[]{"bitField0_", "lagMonitorEnabled_", "crashReportEnabled_", "lagNotifyMs_", "lagReportMs_", "freezeMs_", "sampleIntervalMs_", "dupStackLimit24H_", "dailyReportLimit_", "crashEnabled_", "anrEnabled_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<StabilityConfig> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (StabilityConfig.class) {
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

    @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
    public boolean getAnrEnabled() {
        return this.anrEnabled_;
    }

    @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
    public boolean getCrashEnabled() {
        return this.crashEnabled_;
    }

    @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
    public boolean getCrashReportEnabled() {
        return this.crashReportEnabled_;
    }

    @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
    public int getDailyReportLimit() {
        return this.dailyReportLimit_;
    }

    @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
    public int getDupStackLimit24H() {
        return this.dupStackLimit24H_;
    }

    @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
    public int getFreezeMs() {
        return this.freezeMs_;
    }

    @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
    public boolean getLagMonitorEnabled() {
        return this.lagMonitorEnabled_;
    }

    @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
    public int getLagNotifyMs() {
        return this.lagNotifyMs_;
    }

    @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
    public int getLagReportMs() {
        return this.lagReportMs_;
    }

    @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
    public int getSampleIntervalMs() {
        return this.sampleIntervalMs_;
    }

    @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
    public boolean hasAnrEnabled() {
        return (this.bitField0_ & 512) != 0;
    }

    @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
    public boolean hasCrashEnabled() {
        return (this.bitField0_ & 256) != 0;
    }

    @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
    public boolean hasCrashReportEnabled() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
    public boolean hasDailyReportLimit() {
        return (this.bitField0_ & 128) != 0;
    }

    @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
    public boolean hasDupStackLimit24H() {
        return (this.bitField0_ & 64) != 0;
    }

    @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
    public boolean hasFreezeMs() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
    public boolean hasLagMonitorEnabled() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
    public boolean hasLagNotifyMs() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
    public boolean hasLagReportMs() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.crazymaple.eventtracking.apm.StabilityConfigOrBuilder
    public boolean hasSampleIntervalMs() {
        return (this.bitField0_ & 32) != 0;
    }

    public static Builder newBuilder(StabilityConfig stabilityConfig) {
        return DEFAULT_INSTANCE.createBuilder(stabilityConfig);
    }

    public static StabilityConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (StabilityConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static StabilityConfig parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (StabilityConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static StabilityConfig parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (StabilityConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static StabilityConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (StabilityConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static StabilityConfig parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (StabilityConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static StabilityConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (StabilityConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static StabilityConfig parseFrom(InputStream inputStream) throws IOException {
        return (StabilityConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static StabilityConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (StabilityConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static StabilityConfig parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (StabilityConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static StabilityConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (StabilityConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
