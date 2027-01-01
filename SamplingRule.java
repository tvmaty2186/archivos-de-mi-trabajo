package com.crazymaple.eventtracking.apm;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import defpackage.cp;
import defpackage.z49;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class SamplingRule extends GeneratedMessageLite<SamplingRule, Builder> implements SamplingRuleOrBuilder {
    private static final SamplingRule DEFAULT_INSTANCE;
    public static final int EVENT_NAME_FIELD_NUMBER = 2;
    public static final int EVENT_TYPE_FIELD_NUMBER = 1;
    private static volatile Parser<SamplingRule> PARSER = null;
    public static final int SAMPLE_RATE_PPM_FIELD_NUMBER = 4;
    public static final int SUB_EVENT_NAME_FIELD_NUMBER = 3;
    private int eventType_;
    private int sampleRatePpm_;
    private String eventName_ = "";
    private String subEventName_ = "";

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class Builder extends GeneratedMessageLite.Builder<SamplingRule, Builder> implements SamplingRuleOrBuilder {
        public Builder(int i2) {
            super(SamplingRule.DEFAULT_INSTANCE);
        }

        public Builder clearEventName() {
            copyOnWrite();
            SamplingRule.h((SamplingRule) this.instance);
            return this;
        }

        public Builder clearEventType() {
            copyOnWrite();
            SamplingRule.f((SamplingRule) this.instance);
            return this;
        }

        public Builder clearSampleRatePpm() {
            copyOnWrite();
            SamplingRule.d((SamplingRule) this.instance);
            return this;
        }

        public Builder clearSubEventName() {
            copyOnWrite();
            SamplingRule.k((SamplingRule) this.instance);
            return this;
        }

        @Override // com.crazymaple.eventtracking.apm.SamplingRuleOrBuilder
        public String getEventName() {
            return ((SamplingRule) this.instance).getEventName();
        }

        @Override // com.crazymaple.eventtracking.apm.SamplingRuleOrBuilder
        public ByteString getEventNameBytes() {
            return ((SamplingRule) this.instance).getEventNameBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.SamplingRuleOrBuilder
        public EventType getEventType() {
            return ((SamplingRule) this.instance).getEventType();
        }

        @Override // com.crazymaple.eventtracking.apm.SamplingRuleOrBuilder
        public int getEventTypeValue() {
            return ((SamplingRule) this.instance).getEventTypeValue();
        }

        @Override // com.crazymaple.eventtracking.apm.SamplingRuleOrBuilder
        public int getSampleRatePpm() {
            return ((SamplingRule) this.instance).getSampleRatePpm();
        }

        @Override // com.crazymaple.eventtracking.apm.SamplingRuleOrBuilder
        public String getSubEventName() {
            return ((SamplingRule) this.instance).getSubEventName();
        }

        @Override // com.crazymaple.eventtracking.apm.SamplingRuleOrBuilder
        public ByteString getSubEventNameBytes() {
            return ((SamplingRule) this.instance).getSubEventNameBytes();
        }

        public Builder setEventName(String str) {
            copyOnWrite();
            SamplingRule.g((SamplingRule) this.instance, str);
            return this;
        }

        public Builder setEventNameBytes(ByteString byteString) {
            copyOnWrite();
            SamplingRule.i((SamplingRule) this.instance, byteString);
            return this;
        }

        public Builder setEventType(EventType eventType) {
            copyOnWrite();
            SamplingRule.e((SamplingRule) this.instance, eventType);
            return this;
        }

        public Builder setEventTypeValue(int i2) {
            copyOnWrite();
            SamplingRule.b(i2, (SamplingRule) this.instance);
            return this;
        }

        public Builder setSampleRatePpm(int i2) {
            copyOnWrite();
            SamplingRule.c(i2, (SamplingRule) this.instance);
            return this;
        }

        public Builder setSubEventName(String str) {
            copyOnWrite();
            SamplingRule.j((SamplingRule) this.instance, str);
            return this;
        }

        public Builder setSubEventNameBytes(ByteString byteString) {
            copyOnWrite();
            SamplingRule.l((SamplingRule) this.instance, byteString);
            return this;
        }
    }

    static {
        SamplingRule samplingRule = new SamplingRule();
        DEFAULT_INSTANCE = samplingRule;
        GeneratedMessageLite.registerDefaultInstance(SamplingRule.class, samplingRule);
    }

    public static void b(int i2, SamplingRule samplingRule) {
        samplingRule.eventType_ = i2;
    }

    public static void c(int i2, SamplingRule samplingRule) {
        samplingRule.sampleRatePpm_ = i2;
    }

    public static void d(SamplingRule samplingRule) {
        samplingRule.sampleRatePpm_ = 0;
    }

    public static void e(SamplingRule samplingRule, EventType eventType) {
        samplingRule.getClass();
        samplingRule.eventType_ = eventType.getNumber();
    }

    public static void f(SamplingRule samplingRule) {
        samplingRule.eventType_ = 0;
    }

    public static void g(SamplingRule samplingRule, String str) {
        samplingRule.getClass();
        str.getClass();
        samplingRule.eventName_ = str;
    }

    public static SamplingRule getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static void h(SamplingRule samplingRule) {
        samplingRule.getClass();
        samplingRule.eventName_ = getDefaultInstance().getEventName();
    }

    public static void i(SamplingRule samplingRule, ByteString byteString) {
        samplingRule.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        samplingRule.eventName_ = byteString.toStringUtf8();
    }

    public static void j(SamplingRule samplingRule, String str) {
        samplingRule.getClass();
        str.getClass();
        samplingRule.subEventName_ = str;
    }

    public static void k(SamplingRule samplingRule) {
        samplingRule.getClass();
        samplingRule.subEventName_ = getDefaultInstance().getSubEventName();
    }

    public static void l(SamplingRule samplingRule, ByteString byteString) {
        samplingRule.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        samplingRule.subEventName_ = byteString.toStringUtf8();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static SamplingRule parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SamplingRule) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SamplingRule parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (SamplingRule) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<SamplingRule> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (z49.a[methodToInvoke.ordinal()]) {
            case 1:
                return new SamplingRule();
            case 2:
                return new Builder(0);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\f\u0002Ȉ\u0003Ȉ\u0004\u000b", new Object[]{"eventType_", "eventName_", "subEventName_", "sampleRatePpm_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<SamplingRule> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (SamplingRule.class) {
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

    @Override // com.crazymaple.eventtracking.apm.SamplingRuleOrBuilder
    public String getEventName() {
        return this.eventName_;
    }

    @Override // com.crazymaple.eventtracking.apm.SamplingRuleOrBuilder
    public ByteString getEventNameBytes() {
        return ByteString.copyFromUtf8(this.eventName_);
    }

    @Override // com.crazymaple.eventtracking.apm.SamplingRuleOrBuilder
    public EventType getEventType() {
        EventType eventTypeForNumber = EventType.forNumber(this.eventType_);
        return eventTypeForNumber == null ? EventType.UNRECOGNIZED : eventTypeForNumber;
    }

    @Override // com.crazymaple.eventtracking.apm.SamplingRuleOrBuilder
    public int getEventTypeValue() {
        return this.eventType_;
    }

    @Override // com.crazymaple.eventtracking.apm.SamplingRuleOrBuilder
    public int getSampleRatePpm() {
        return this.sampleRatePpm_;
    }

    @Override // com.crazymaple.eventtracking.apm.SamplingRuleOrBuilder
    public String getSubEventName() {
        return this.subEventName_;
    }

    @Override // com.crazymaple.eventtracking.apm.SamplingRuleOrBuilder
    public ByteString getSubEventNameBytes() {
        return ByteString.copyFromUtf8(this.subEventName_);
    }

    public static Builder newBuilder(SamplingRule samplingRule) {
        return DEFAULT_INSTANCE.createBuilder(samplingRule);
    }

    public static SamplingRule parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SamplingRule) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SamplingRule parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SamplingRule) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static SamplingRule parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (SamplingRule) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static SamplingRule parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SamplingRule) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static SamplingRule parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (SamplingRule) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static SamplingRule parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SamplingRule) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static SamplingRule parseFrom(InputStream inputStream) throws IOException {
        return (SamplingRule) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SamplingRule parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SamplingRule) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SamplingRule parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (SamplingRule) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static SamplingRule parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SamplingRule) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
