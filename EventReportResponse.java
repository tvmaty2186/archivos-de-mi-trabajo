package com.crazymaple.eventtracking.apm;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import defpackage.cp;
import defpackage.zc3;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class EventReportResponse extends GeneratedMessageLite<EventReportResponse, Builder> implements EventReportResponseOrBuilder {
    public static final int CLIENT_TRACE_ID_FIELD_NUMBER = 5;
    public static final int CODE_FIELD_NUMBER = 1;
    public static final int DATA_FIELD_NUMBER = 6;
    private static final EventReportResponse DEFAULT_INSTANCE;
    public static final int MARK_FIELD_NUMBER = 2;
    public static final int MSG_FIELD_NUMBER = 3;
    private static volatile Parser<EventReportResponse> PARSER = null;
    public static final int SERVER_TIME_FIELD_NUMBER = 4;
    private int bitField0_;
    private int code_;
    private EventResult data_;
    private int serverTime_;
    private String mark_ = "";
    private String msg_ = "";
    private String clientTraceId_ = "";

    static {
        EventReportResponse eventReportResponse = new EventReportResponse();
        DEFAULT_INSTANCE = eventReportResponse;
        GeneratedMessageLite.registerDefaultInstance(EventReportResponse.class, eventReportResponse);
    }

    public static void b(EventReportResponse eventReportResponse, int i2) {
        eventReportResponse.code_ = i2;
    }

    public static void c(EventReportResponse eventReportResponse) {
        eventReportResponse.serverTime_ = 0;
    }

    public static void d(EventReportResponse eventReportResponse, String str) {
        eventReportResponse.getClass();
        str.getClass();
        eventReportResponse.clientTraceId_ = str;
    }

    public static void e(EventReportResponse eventReportResponse) {
        eventReportResponse.getClass();
        eventReportResponse.clientTraceId_ = getDefaultInstance().getClientTraceId();
    }

    public static void f(EventReportResponse eventReportResponse, ByteString byteString) {
        eventReportResponse.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        eventReportResponse.clientTraceId_ = byteString.toStringUtf8();
    }

    public static void g(EventReportResponse eventReportResponse, EventResult eventResult) {
        eventReportResponse.getClass();
        eventResult.getClass();
        eventReportResponse.data_ = eventResult;
        eventReportResponse.bitField0_ |= 1;
    }

    public static EventReportResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static void h(EventReportResponse eventReportResponse, EventResult eventResult) {
        eventReportResponse.getClass();
        eventResult.getClass();
        EventResult eventResult2 = eventReportResponse.data_;
        if (eventResult2 == null || eventResult2 == EventResult.getDefaultInstance()) {
            eventReportResponse.data_ = eventResult;
        } else {
            eventReportResponse.data_ = EventResult.newBuilder(eventReportResponse.data_).mergeFrom(eventResult).buildPartial();
        }
        eventReportResponse.bitField0_ |= 1;
    }

    public static void i(EventReportResponse eventReportResponse) {
        eventReportResponse.data_ = null;
        eventReportResponse.bitField0_ &= -2;
    }

    public static void j(EventReportResponse eventReportResponse) {
        eventReportResponse.code_ = 0;
    }

    public static void k(EventReportResponse eventReportResponse, String str) {
        eventReportResponse.getClass();
        str.getClass();
        eventReportResponse.mark_ = str;
    }

    public static void l(EventReportResponse eventReportResponse) {
        eventReportResponse.getClass();
        eventReportResponse.mark_ = getDefaultInstance().getMark();
    }

    public static void m(EventReportResponse eventReportResponse, ByteString byteString) {
        eventReportResponse.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        eventReportResponse.mark_ = byteString.toStringUtf8();
    }

    public static void n(EventReportResponse eventReportResponse, String str) {
        eventReportResponse.getClass();
        str.getClass();
        eventReportResponse.msg_ = str;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static void o(EventReportResponse eventReportResponse) {
        eventReportResponse.getClass();
        eventReportResponse.msg_ = getDefaultInstance().getMsg();
    }

    public static void p(EventReportResponse eventReportResponse, ByteString byteString) {
        eventReportResponse.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        eventReportResponse.msg_ = byteString.toStringUtf8();
    }

    public static EventReportResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (EventReportResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static EventReportResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (EventReportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<EventReportResponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    public static void q(EventReportResponse eventReportResponse, int i2) {
        eventReportResponse.serverTime_ = i2;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (zc3.a[methodToInvoke.ordinal()]) {
            case 1:
                return new EventReportResponse();
            case 2:
                return new Builder(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u000b\u0002Ȉ\u0003Ȉ\u0004\u000b\u0005Ȉ\u0006ဉ\u0000", new Object[]{"bitField0_", "code_", "mark_", "msg_", "serverTime_", "clientTraceId_", "data_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<EventReportResponse> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (EventReportResponse.class) {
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

    @Override // com.crazymaple.eventtracking.apm.EventReportResponseOrBuilder
    public String getClientTraceId() {
        return this.clientTraceId_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventReportResponseOrBuilder
    public ByteString getClientTraceIdBytes() {
        return ByteString.copyFromUtf8(this.clientTraceId_);
    }

    @Override // com.crazymaple.eventtracking.apm.EventReportResponseOrBuilder
    public int getCode() {
        return this.code_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventReportResponseOrBuilder
    public EventResult getData() {
        EventResult eventResult = this.data_;
        return eventResult == null ? EventResult.getDefaultInstance() : eventResult;
    }

    @Override // com.crazymaple.eventtracking.apm.EventReportResponseOrBuilder
    public String getMark() {
        return this.mark_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventReportResponseOrBuilder
    public ByteString getMarkBytes() {
        return ByteString.copyFromUtf8(this.mark_);
    }

    @Override // com.crazymaple.eventtracking.apm.EventReportResponseOrBuilder
    public String getMsg() {
        return this.msg_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventReportResponseOrBuilder
    public ByteString getMsgBytes() {
        return ByteString.copyFromUtf8(this.msg_);
    }

    @Override // com.crazymaple.eventtracking.apm.EventReportResponseOrBuilder
    public int getServerTime() {
        return this.serverTime_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventReportResponseOrBuilder
    public boolean hasData() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(EventReportResponse eventReportResponse) {
        return DEFAULT_INSTANCE.createBuilder(eventReportResponse);
    }

    public static EventReportResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (EventReportResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static EventReportResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (EventReportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static EventReportResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (EventReportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static EventReportResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (EventReportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static EventReportResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (EventReportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static EventReportResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (EventReportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static EventReportResponse parseFrom(InputStream inputStream) throws IOException {
        return (EventReportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static EventReportResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (EventReportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder extends GeneratedMessageLite.Builder<EventReportResponse, Builder> implements EventReportResponseOrBuilder {
        public Builder clearClientTraceId() {
            copyOnWrite();
            EventReportResponse.e((EventReportResponse) this.instance);
            return this;
        }

        public Builder clearCode() {
            copyOnWrite();
            EventReportResponse.j((EventReportResponse) this.instance);
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            EventReportResponse.i((EventReportResponse) this.instance);
            return this;
        }

        public Builder clearMark() {
            copyOnWrite();
            EventReportResponse.l((EventReportResponse) this.instance);
            return this;
        }

        public Builder clearMsg() {
            copyOnWrite();
            EventReportResponse.o((EventReportResponse) this.instance);
            return this;
        }

        public Builder clearServerTime() {
            copyOnWrite();
            EventReportResponse.c((EventReportResponse) this.instance);
            return this;
        }

        @Override // com.crazymaple.eventtracking.apm.EventReportResponseOrBuilder
        public String getClientTraceId() {
            return ((EventReportResponse) this.instance).getClientTraceId();
        }

        @Override // com.crazymaple.eventtracking.apm.EventReportResponseOrBuilder
        public ByteString getClientTraceIdBytes() {
            return ((EventReportResponse) this.instance).getClientTraceIdBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.EventReportResponseOrBuilder
        public int getCode() {
            return ((EventReportResponse) this.instance).getCode();
        }

        @Override // com.crazymaple.eventtracking.apm.EventReportResponseOrBuilder
        public EventResult getData() {
            return ((EventReportResponse) this.instance).getData();
        }

        @Override // com.crazymaple.eventtracking.apm.EventReportResponseOrBuilder
        public String getMark() {
            return ((EventReportResponse) this.instance).getMark();
        }

        @Override // com.crazymaple.eventtracking.apm.EventReportResponseOrBuilder
        public ByteString getMarkBytes() {
            return ((EventReportResponse) this.instance).getMarkBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.EventReportResponseOrBuilder
        public String getMsg() {
            return ((EventReportResponse) this.instance).getMsg();
        }

        @Override // com.crazymaple.eventtracking.apm.EventReportResponseOrBuilder
        public ByteString getMsgBytes() {
            return ((EventReportResponse) this.instance).getMsgBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.EventReportResponseOrBuilder
        public int getServerTime() {
            return ((EventReportResponse) this.instance).getServerTime();
        }

        @Override // com.crazymaple.eventtracking.apm.EventReportResponseOrBuilder
        public boolean hasData() {
            return ((EventReportResponse) this.instance).hasData();
        }

        public Builder mergeData(EventResult eventResult) {
            copyOnWrite();
            EventReportResponse.h((EventReportResponse) this.instance, eventResult);
            return this;
        }

        public Builder setClientTraceId(String str) {
            copyOnWrite();
            EventReportResponse.d((EventReportResponse) this.instance, str);
            return this;
        }

        public Builder setClientTraceIdBytes(ByteString byteString) {
            copyOnWrite();
            EventReportResponse.f((EventReportResponse) this.instance, byteString);
            return this;
        }

        public Builder setCode(int i2) {
            copyOnWrite();
            EventReportResponse.b((EventReportResponse) this.instance, i2);
            return this;
        }

        public Builder setData(EventResult.Builder builder) {
            copyOnWrite();
            EventReportResponse.g((EventReportResponse) this.instance, builder.build());
            return this;
        }

        public Builder setMark(String str) {
            copyOnWrite();
            EventReportResponse.k((EventReportResponse) this.instance, str);
            return this;
        }

        public Builder setMarkBytes(ByteString byteString) {
            copyOnWrite();
            EventReportResponse.m((EventReportResponse) this.instance, byteString);
            return this;
        }

        public Builder setMsg(String str) {
            copyOnWrite();
            EventReportResponse.n((EventReportResponse) this.instance, str);
            return this;
        }

        public Builder setMsgBytes(ByteString byteString) {
            copyOnWrite();
            EventReportResponse.p((EventReportResponse) this.instance, byteString);
            return this;
        }

        public Builder setServerTime(int i2) {
            copyOnWrite();
            EventReportResponse.q((EventReportResponse) this.instance, i2);
            return this;
        }

        public Builder setData(EventResult eventResult) {
            copyOnWrite();
            EventReportResponse.g((EventReportResponse) this.instance, eventResult);
            return this;
        }
    }

    public static EventReportResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (EventReportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static EventReportResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (EventReportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
