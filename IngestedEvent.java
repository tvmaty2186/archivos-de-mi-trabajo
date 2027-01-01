package com.crazymaple.eventtracking.apm;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import defpackage.cp;
import defpackage.px4;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class IngestedEvent extends GeneratedMessageLite<IngestedEvent, Builder> implements IngestedEventOrBuilder {
    public static final int CLIENT_FIELD_NUMBER = 3;
    private static final IngestedEvent DEFAULT_INSTANCE;
    public static final int EVENT_FIELD_NUMBER = 2;
    private static volatile Parser<IngestedEvent> PARSER = null;
    public static final int PROCESS_TIME_FIELD_NUMBER = 4;
    public static final int SCHEMA_VERSION_FIELD_NUMBER = 1;
    private int bitField0_;
    private ClientMetadata client_;
    private EventEnvelope event_;
    private long processTime_;
    private int schemaVersion_;

    static {
        IngestedEvent ingestedEvent = new IngestedEvent();
        DEFAULT_INSTANCE = ingestedEvent;
        GeneratedMessageLite.registerDefaultInstance(IngestedEvent.class, ingestedEvent);
    }

    public static void b(IngestedEvent ingestedEvent, int i2) {
        ingestedEvent.schemaVersion_ = i2;
    }

    public static void c(IngestedEvent ingestedEvent) {
        ingestedEvent.processTime_ = 0L;
    }

    public static void d(IngestedEvent ingestedEvent) {
        ingestedEvent.schemaVersion_ = 0;
    }

    public static void e(IngestedEvent ingestedEvent, EventEnvelope eventEnvelope) {
        ingestedEvent.getClass();
        eventEnvelope.getClass();
        ingestedEvent.event_ = eventEnvelope;
        ingestedEvent.bitField0_ |= 1;
    }

    public static void f(IngestedEvent ingestedEvent, EventEnvelope eventEnvelope) {
        ingestedEvent.getClass();
        eventEnvelope.getClass();
        EventEnvelope eventEnvelope2 = ingestedEvent.event_;
        if (eventEnvelope2 == null || eventEnvelope2 == EventEnvelope.getDefaultInstance()) {
            ingestedEvent.event_ = eventEnvelope;
        } else {
            ingestedEvent.event_ = EventEnvelope.newBuilder(ingestedEvent.event_).mergeFrom(eventEnvelope).buildPartial();
        }
        ingestedEvent.bitField0_ |= 1;
    }

    public static void g(IngestedEvent ingestedEvent) {
        ingestedEvent.event_ = null;
        ingestedEvent.bitField0_ &= -2;
    }

    public static IngestedEvent getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static void h(IngestedEvent ingestedEvent, ClientMetadata clientMetadata) {
        ingestedEvent.getClass();
        clientMetadata.getClass();
        ingestedEvent.client_ = clientMetadata;
        ingestedEvent.bitField0_ |= 2;
    }

    public static void i(IngestedEvent ingestedEvent, ClientMetadata clientMetadata) {
        ingestedEvent.getClass();
        clientMetadata.getClass();
        ClientMetadata clientMetadata2 = ingestedEvent.client_;
        if (clientMetadata2 == null || clientMetadata2 == ClientMetadata.getDefaultInstance()) {
            ingestedEvent.client_ = clientMetadata;
        } else {
            ingestedEvent.client_ = ClientMetadata.newBuilder(ingestedEvent.client_).mergeFrom(clientMetadata).buildPartial();
        }
        ingestedEvent.bitField0_ |= 2;
    }

    public static void j(IngestedEvent ingestedEvent) {
        ingestedEvent.client_ = null;
        ingestedEvent.bitField0_ &= -3;
    }

    public static void k(IngestedEvent ingestedEvent, long j) {
        ingestedEvent.processTime_ = j;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static IngestedEvent parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (IngestedEvent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static IngestedEvent parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (IngestedEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<IngestedEvent> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (px4.a[methodToInvoke.ordinal()]) {
            case 1:
                return new IngestedEvent();
            case 2:
                return new Builder(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003ဉ\u0001\u0004\u0002", new Object[]{"bitField0_", "schemaVersion_", "event_", "client_", "processTime_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<IngestedEvent> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (IngestedEvent.class) {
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

    @Override // com.crazymaple.eventtracking.apm.IngestedEventOrBuilder
    public ClientMetadata getClient() {
        ClientMetadata clientMetadata = this.client_;
        return clientMetadata == null ? ClientMetadata.getDefaultInstance() : clientMetadata;
    }

    @Override // com.crazymaple.eventtracking.apm.IngestedEventOrBuilder
    public EventEnvelope getEvent() {
        EventEnvelope eventEnvelope = this.event_;
        return eventEnvelope == null ? EventEnvelope.getDefaultInstance() : eventEnvelope;
    }

    @Override // com.crazymaple.eventtracking.apm.IngestedEventOrBuilder
    public long getProcessTime() {
        return this.processTime_;
    }

    @Override // com.crazymaple.eventtracking.apm.IngestedEventOrBuilder
    public int getSchemaVersion() {
        return this.schemaVersion_;
    }

    @Override // com.crazymaple.eventtracking.apm.IngestedEventOrBuilder
    public boolean hasClient() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.crazymaple.eventtracking.apm.IngestedEventOrBuilder
    public boolean hasEvent() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(IngestedEvent ingestedEvent) {
        return DEFAULT_INSTANCE.createBuilder(ingestedEvent);
    }

    public static IngestedEvent parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (IngestedEvent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static IngestedEvent parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (IngestedEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static IngestedEvent parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (IngestedEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static IngestedEvent parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (IngestedEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static IngestedEvent parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (IngestedEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static IngestedEvent parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (IngestedEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static IngestedEvent parseFrom(InputStream inputStream) throws IOException {
        return (IngestedEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static IngestedEvent parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (IngestedEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder extends GeneratedMessageLite.Builder<IngestedEvent, Builder> implements IngestedEventOrBuilder {
        public Builder clearClient() {
            copyOnWrite();
            IngestedEvent.j((IngestedEvent) this.instance);
            return this;
        }

        public Builder clearEvent() {
            copyOnWrite();
            IngestedEvent.g((IngestedEvent) this.instance);
            return this;
        }

        public Builder clearProcessTime() {
            copyOnWrite();
            IngestedEvent.c((IngestedEvent) this.instance);
            return this;
        }

        public Builder clearSchemaVersion() {
            copyOnWrite();
            IngestedEvent.d((IngestedEvent) this.instance);
            return this;
        }

        @Override // com.crazymaple.eventtracking.apm.IngestedEventOrBuilder
        public ClientMetadata getClient() {
            return ((IngestedEvent) this.instance).getClient();
        }

        @Override // com.crazymaple.eventtracking.apm.IngestedEventOrBuilder
        public EventEnvelope getEvent() {
            return ((IngestedEvent) this.instance).getEvent();
        }

        @Override // com.crazymaple.eventtracking.apm.IngestedEventOrBuilder
        public long getProcessTime() {
            return ((IngestedEvent) this.instance).getProcessTime();
        }

        @Override // com.crazymaple.eventtracking.apm.IngestedEventOrBuilder
        public int getSchemaVersion() {
            return ((IngestedEvent) this.instance).getSchemaVersion();
        }

        @Override // com.crazymaple.eventtracking.apm.IngestedEventOrBuilder
        public boolean hasClient() {
            return ((IngestedEvent) this.instance).hasClient();
        }

        @Override // com.crazymaple.eventtracking.apm.IngestedEventOrBuilder
        public boolean hasEvent() {
            return ((IngestedEvent) this.instance).hasEvent();
        }

        public Builder mergeClient(ClientMetadata clientMetadata) {
            copyOnWrite();
            IngestedEvent.i((IngestedEvent) this.instance, clientMetadata);
            return this;
        }

        public Builder mergeEvent(EventEnvelope eventEnvelope) {
            copyOnWrite();
            IngestedEvent.f((IngestedEvent) this.instance, eventEnvelope);
            return this;
        }

        public Builder setClient(ClientMetadata.Builder builder) {
            copyOnWrite();
            IngestedEvent.h((IngestedEvent) this.instance, builder.build());
            return this;
        }

        public Builder setEvent(EventEnvelope.Builder builder) {
            copyOnWrite();
            IngestedEvent.e((IngestedEvent) this.instance, builder.build());
            return this;
        }

        public Builder setProcessTime(long j) {
            copyOnWrite();
            IngestedEvent.k((IngestedEvent) this.instance, j);
            return this;
        }

        public Builder setSchemaVersion(int i2) {
            copyOnWrite();
            IngestedEvent.b((IngestedEvent) this.instance, i2);
            return this;
        }

        public Builder setClient(ClientMetadata clientMetadata) {
            copyOnWrite();
            IngestedEvent.h((IngestedEvent) this.instance, clientMetadata);
            return this;
        }

        public Builder setEvent(EventEnvelope eventEnvelope) {
            copyOnWrite();
            IngestedEvent.e((IngestedEvent) this.instance, eventEnvelope);
            return this;
        }
    }

    public static IngestedEvent parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (IngestedEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static IngestedEvent parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (IngestedEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
