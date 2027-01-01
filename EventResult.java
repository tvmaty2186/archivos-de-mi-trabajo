package com.crazymaple.eventtracking.apm;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import defpackage.ad3;
import defpackage.cp;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class EventResult extends GeneratedMessageLite<EventResult, Builder> implements EventResultOrBuilder {
    public static final int ACCEPTED_FIELD_NUMBER = 2;
    private static final EventResult DEFAULT_INSTANCE;
    public static final int ERROR_CODE_FIELD_NUMBER = 3;
    public static final int ERROR_MESSAGE_FIELD_NUMBER = 5;
    public static final int EVENT_ID_FIELD_NUMBER = 1;
    private static volatile Parser<EventResult> PARSER = null;
    public static final int STATUS_FIELD_NUMBER = 4;
    private boolean accepted_;
    private int status_;
    private String eventId_ = "";
    private String errorCode_ = "";
    private String errorMessage_ = "";

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder extends GeneratedMessageLite.Builder<EventResult, Builder> implements EventResultOrBuilder {
        public Builder clearAccepted() {
            copyOnWrite();
            EventResult.k((EventResult) this.instance);
            return this;
        }

        public Builder clearErrorCode() {
            copyOnWrite();
            EventResult.m((EventResult) this.instance);
            return this;
        }

        public Builder clearErrorMessage() {
            copyOnWrite();
            EventResult.f((EventResult) this.instance);
            return this;
        }

        public Builder clearEventId() {
            copyOnWrite();
            EventResult.h((EventResult) this.instance);
            return this;
        }

        public Builder clearStatus() {
            copyOnWrite();
            EventResult.d((EventResult) this.instance);
            return this;
        }

        @Override // com.crazymaple.eventtracking.apm.EventResultOrBuilder
        public boolean getAccepted() {
            return ((EventResult) this.instance).getAccepted();
        }

        @Override // com.crazymaple.eventtracking.apm.EventResultOrBuilder
        public String getErrorCode() {
            return ((EventResult) this.instance).getErrorCode();
        }

        @Override // com.crazymaple.eventtracking.apm.EventResultOrBuilder
        public ByteString getErrorCodeBytes() {
            return ((EventResult) this.instance).getErrorCodeBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.EventResultOrBuilder
        public String getErrorMessage() {
            return ((EventResult) this.instance).getErrorMessage();
        }

        @Override // com.crazymaple.eventtracking.apm.EventResultOrBuilder
        public ByteString getErrorMessageBytes() {
            return ((EventResult) this.instance).getErrorMessageBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.EventResultOrBuilder
        public String getEventId() {
            return ((EventResult) this.instance).getEventId();
        }

        @Override // com.crazymaple.eventtracking.apm.EventResultOrBuilder
        public ByteString getEventIdBytes() {
            return ((EventResult) this.instance).getEventIdBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.EventResultOrBuilder
        public IngestStatus getStatus() {
            return ((EventResult) this.instance).getStatus();
        }

        @Override // com.crazymaple.eventtracking.apm.EventResultOrBuilder
        public int getStatusValue() {
            return ((EventResult) this.instance).getStatusValue();
        }

        public Builder setAccepted(boolean z) {
            copyOnWrite();
            EventResult.j((EventResult) this.instance, z);
            return this;
        }

        public Builder setErrorCode(String str) {
            copyOnWrite();
            EventResult.l((EventResult) this.instance, str);
            return this;
        }

        public Builder setErrorCodeBytes(ByteString byteString) {
            copyOnWrite();
            EventResult.n((EventResult) this.instance, byteString);
            return this;
        }

        public Builder setErrorMessage(String str) {
            copyOnWrite();
            EventResult.e((EventResult) this.instance, str);
            return this;
        }

        public Builder setErrorMessageBytes(ByteString byteString) {
            copyOnWrite();
            EventResult.g((EventResult) this.instance, byteString);
            return this;
        }

        public Builder setEventId(String str) {
            copyOnWrite();
            EventResult.b((EventResult) this.instance, str);
            return this;
        }

        public Builder setEventIdBytes(ByteString byteString) {
            copyOnWrite();
            EventResult.i((EventResult) this.instance, byteString);
            return this;
        }

        public Builder setStatus(IngestStatus ingestStatus) {
            copyOnWrite();
            EventResult.c((EventResult) this.instance, ingestStatus);
            return this;
        }

        public Builder setStatusValue(int i2) {
            copyOnWrite();
            EventResult.o(i2, (EventResult) this.instance);
            return this;
        }
    }

    static {
        EventResult eventResult = new EventResult();
        DEFAULT_INSTANCE = eventResult;
        GeneratedMessageLite.registerDefaultInstance(EventResult.class, eventResult);
    }

    public static void b(EventResult eventResult, String str) {
        eventResult.getClass();
        str.getClass();
        eventResult.eventId_ = str;
    }

    public static void c(EventResult eventResult, IngestStatus ingestStatus) {
        eventResult.getClass();
        eventResult.status_ = ingestStatus.getNumber();
    }

    public static void d(EventResult eventResult) {
        eventResult.status_ = 0;
    }

    public static void e(EventResult eventResult, String str) {
        eventResult.getClass();
        str.getClass();
        eventResult.errorMessage_ = str;
    }

    public static void f(EventResult eventResult) {
        eventResult.getClass();
        eventResult.errorMessage_ = getDefaultInstance().getErrorMessage();
    }

    public static void g(EventResult eventResult, ByteString byteString) {
        eventResult.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        eventResult.errorMessage_ = byteString.toStringUtf8();
    }

    public static EventResult getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static void h(EventResult eventResult) {
        eventResult.getClass();
        eventResult.eventId_ = getDefaultInstance().getEventId();
    }

    public static void i(EventResult eventResult, ByteString byteString) {
        eventResult.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        eventResult.eventId_ = byteString.toStringUtf8();
    }

    public static void j(EventResult eventResult, boolean z) {
        eventResult.accepted_ = z;
    }

    public static void k(EventResult eventResult) {
        eventResult.accepted_ = false;
    }

    public static void l(EventResult eventResult, String str) {
        eventResult.getClass();
        str.getClass();
        eventResult.errorCode_ = str;
    }

    public static void m(EventResult eventResult) {
        eventResult.getClass();
        eventResult.errorCode_ = getDefaultInstance().getErrorCode();
    }

    public static void n(EventResult eventResult, ByteString byteString) {
        eventResult.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        eventResult.errorCode_ = byteString.toStringUtf8();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static void o(int i2, EventResult eventResult) {
        eventResult.status_ = i2;
    }

    public static EventResult parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (EventResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static EventResult parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (EventResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<EventResult> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (ad3.a[methodToInvoke.ordinal()]) {
            case 1:
                return new EventResult();
            case 2:
                return new Builder(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002\u0007\u0003Ȉ\u0004\f\u0005Ȉ", new Object[]{"eventId_", "accepted_", "errorCode_", "status_", "errorMessage_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<EventResult> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (EventResult.class) {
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

    @Override // com.crazymaple.eventtracking.apm.EventResultOrBuilder
    public boolean getAccepted() {
        return this.accepted_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventResultOrBuilder
    public String getErrorCode() {
        return this.errorCode_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventResultOrBuilder
    public ByteString getErrorCodeBytes() {
        return ByteString.copyFromUtf8(this.errorCode_);
    }

    @Override // com.crazymaple.eventtracking.apm.EventResultOrBuilder
    public String getErrorMessage() {
        return this.errorMessage_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventResultOrBuilder
    public ByteString getErrorMessageBytes() {
        return ByteString.copyFromUtf8(this.errorMessage_);
    }

    @Override // com.crazymaple.eventtracking.apm.EventResultOrBuilder
    public String getEventId() {
        return this.eventId_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventResultOrBuilder
    public ByteString getEventIdBytes() {
        return ByteString.copyFromUtf8(this.eventId_);
    }

    @Override // com.crazymaple.eventtracking.apm.EventResultOrBuilder
    public IngestStatus getStatus() {
        IngestStatus ingestStatusForNumber = IngestStatus.forNumber(this.status_);
        return ingestStatusForNumber == null ? IngestStatus.UNRECOGNIZED : ingestStatusForNumber;
    }

    @Override // com.crazymaple.eventtracking.apm.EventResultOrBuilder
    public int getStatusValue() {
        return this.status_;
    }

    public static Builder newBuilder(EventResult eventResult) {
        return DEFAULT_INSTANCE.createBuilder(eventResult);
    }

    public static EventResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (EventResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static EventResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (EventResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static EventResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (EventResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static EventResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (EventResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static EventResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (EventResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static EventResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (EventResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static EventResult parseFrom(InputStream inputStream) throws IOException {
        return (EventResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static EventResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (EventResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static EventResult parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (EventResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static EventResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (EventResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
