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
import defpackage.ki0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class BatchUploadRequest extends GeneratedMessageLite<BatchUploadRequest, Builder> implements BatchUploadRequestOrBuilder {
    private static final BatchUploadRequest DEFAULT_INSTANCE;
    public static final int EVENTS_FIELD_NUMBER = 1;
    private static volatile Parser<BatchUploadRequest> PARSER;
    private Internal.ProtobufList<EventEnvelope> events_ = GeneratedMessageLite.emptyProtobufList();

    static {
        BatchUploadRequest batchUploadRequest = new BatchUploadRequest();
        DEFAULT_INSTANCE = batchUploadRequest;
        GeneratedMessageLite.registerDefaultInstance(BatchUploadRequest.class, batchUploadRequest);
    }

    public static void b(BatchUploadRequest batchUploadRequest, int i2, EventEnvelope eventEnvelope) {
        batchUploadRequest.getClass();
        eventEnvelope.getClass();
        batchUploadRequest.h();
        batchUploadRequest.events_.set(i2, eventEnvelope);
    }

    public static void c(BatchUploadRequest batchUploadRequest, EventEnvelope eventEnvelope) {
        batchUploadRequest.getClass();
        eventEnvelope.getClass();
        batchUploadRequest.h();
        batchUploadRequest.events_.add(eventEnvelope);
    }

    public static void d(BatchUploadRequest batchUploadRequest, int i2, EventEnvelope eventEnvelope) {
        batchUploadRequest.getClass();
        eventEnvelope.getClass();
        batchUploadRequest.h();
        batchUploadRequest.events_.add(i2, eventEnvelope);
    }

    public static void e(BatchUploadRequest batchUploadRequest, Iterable iterable) {
        batchUploadRequest.h();
        AbstractMessageLite.addAll(iterable, (List) batchUploadRequest.events_);
    }

    public static void f(BatchUploadRequest batchUploadRequest) {
        batchUploadRequest.getClass();
        batchUploadRequest.events_ = GeneratedMessageLite.emptyProtobufList();
    }

    public static void g(BatchUploadRequest batchUploadRequest, int i2) {
        batchUploadRequest.h();
        batchUploadRequest.events_.remove(i2);
    }

    public static BatchUploadRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static BatchUploadRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (BatchUploadRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BatchUploadRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (BatchUploadRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<BatchUploadRequest> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (ki0.a[methodToInvoke.ordinal()]) {
            case 1:
                return new BatchUploadRequest();
            case 2:
                return new Builder(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"events_", EventEnvelope.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<BatchUploadRequest> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (BatchUploadRequest.class) {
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

    @Override // com.crazymaple.eventtracking.apm.BatchUploadRequestOrBuilder
    public EventEnvelope getEvents(int i2) {
        return this.events_.get(i2);
    }

    @Override // com.crazymaple.eventtracking.apm.BatchUploadRequestOrBuilder
    public int getEventsCount() {
        return this.events_.size();
    }

    @Override // com.crazymaple.eventtracking.apm.BatchUploadRequestOrBuilder
    public List<EventEnvelope> getEventsList() {
        return this.events_;
    }

    public EventEnvelopeOrBuilder getEventsOrBuilder(int i2) {
        return this.events_.get(i2);
    }

    public List<? extends EventEnvelopeOrBuilder> getEventsOrBuilderList() {
        return this.events_;
    }

    public final void h() {
        Internal.ProtobufList<EventEnvelope> protobufList = this.events_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.events_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static Builder newBuilder(BatchUploadRequest batchUploadRequest) {
        return DEFAULT_INSTANCE.createBuilder(batchUploadRequest);
    }

    public static BatchUploadRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BatchUploadRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BatchUploadRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BatchUploadRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static BatchUploadRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (BatchUploadRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static BatchUploadRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BatchUploadRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static BatchUploadRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (BatchUploadRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static BatchUploadRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BatchUploadRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static BatchUploadRequest parseFrom(InputStream inputStream) throws IOException {
        return (BatchUploadRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BatchUploadRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BatchUploadRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder extends GeneratedMessageLite.Builder<BatchUploadRequest, Builder> implements BatchUploadRequestOrBuilder {
        public Builder addAllEvents(Iterable<? extends EventEnvelope> iterable) {
            copyOnWrite();
            BatchUploadRequest.e((BatchUploadRequest) this.instance, iterable);
            return this;
        }

        public Builder addEvents(EventEnvelope.Builder builder) {
            copyOnWrite();
            BatchUploadRequest.c((BatchUploadRequest) this.instance, builder.build());
            return this;
        }

        public Builder clearEvents() {
            copyOnWrite();
            BatchUploadRequest.f((BatchUploadRequest) this.instance);
            return this;
        }

        @Override // com.crazymaple.eventtracking.apm.BatchUploadRequestOrBuilder
        public EventEnvelope getEvents(int i2) {
            return ((BatchUploadRequest) this.instance).getEvents(i2);
        }

        @Override // com.crazymaple.eventtracking.apm.BatchUploadRequestOrBuilder
        public int getEventsCount() {
            return ((BatchUploadRequest) this.instance).getEventsCount();
        }

        @Override // com.crazymaple.eventtracking.apm.BatchUploadRequestOrBuilder
        public List<EventEnvelope> getEventsList() {
            return Collections.unmodifiableList(((BatchUploadRequest) this.instance).getEventsList());
        }

        public Builder removeEvents(int i2) {
            copyOnWrite();
            BatchUploadRequest.g((BatchUploadRequest) this.instance, i2);
            return this;
        }

        public Builder setEvents(int i2, EventEnvelope.Builder builder) {
            copyOnWrite();
            BatchUploadRequest.b((BatchUploadRequest) this.instance, i2, builder.build());
            return this;
        }

        public Builder addEvents(int i2, EventEnvelope eventEnvelope) {
            copyOnWrite();
            BatchUploadRequest.d((BatchUploadRequest) this.instance, i2, eventEnvelope);
            return this;
        }

        public Builder setEvents(int i2, EventEnvelope eventEnvelope) {
            copyOnWrite();
            BatchUploadRequest.b((BatchUploadRequest) this.instance, i2, eventEnvelope);
            return this;
        }

        public Builder addEvents(EventEnvelope eventEnvelope) {
            copyOnWrite();
            BatchUploadRequest.c((BatchUploadRequest) this.instance, eventEnvelope);
            return this;
        }

        public Builder addEvents(int i2, EventEnvelope.Builder builder) {
            copyOnWrite();
            BatchUploadRequest.d((BatchUploadRequest) this.instance, i2, builder.build());
            return this;
        }
    }

    public static BatchUploadRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (BatchUploadRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static BatchUploadRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BatchUploadRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
