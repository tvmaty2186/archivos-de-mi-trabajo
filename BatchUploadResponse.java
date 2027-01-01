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
import defpackage.li0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class BatchUploadResponse extends GeneratedMessageLite<BatchUploadResponse, Builder> implements BatchUploadResponseOrBuilder {
    public static final int ACCEPTED_COUNT_FIELD_NUMBER = 1;
    private static final BatchUploadResponse DEFAULT_INSTANCE;
    private static volatile Parser<BatchUploadResponse> PARSER = null;
    public static final int REJECTED_COUNT_FIELD_NUMBER = 2;
    public static final int RESULTS_FIELD_NUMBER = 3;
    public static final int VALIDATED_COUNT_FIELD_NUMBER = 4;
    private int acceptedCount_;
    private int rejectedCount_;
    private Internal.ProtobufList<EventResult> results_ = GeneratedMessageLite.emptyProtobufList();
    private int validatedCount_;

    static {
        BatchUploadResponse batchUploadResponse = new BatchUploadResponse();
        DEFAULT_INSTANCE = batchUploadResponse;
        GeneratedMessageLite.registerDefaultInstance(BatchUploadResponse.class, batchUploadResponse);
    }

    public static void b(BatchUploadResponse batchUploadResponse, int i2) {
        batchUploadResponse.acceptedCount_ = i2;
    }

    public static void c(BatchUploadResponse batchUploadResponse, int i2) {
        batchUploadResponse.n();
        batchUploadResponse.results_.remove(i2);
    }

    public static void d(BatchUploadResponse batchUploadResponse, int i2) {
        batchUploadResponse.validatedCount_ = i2;
    }

    public static void e(BatchUploadResponse batchUploadResponse) {
        batchUploadResponse.validatedCount_ = 0;
    }

    public static void f(BatchUploadResponse batchUploadResponse) {
        batchUploadResponse.acceptedCount_ = 0;
    }

    public static void g(BatchUploadResponse batchUploadResponse, int i2) {
        batchUploadResponse.rejectedCount_ = i2;
    }

    public static BatchUploadResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static void h(BatchUploadResponse batchUploadResponse) {
        batchUploadResponse.rejectedCount_ = 0;
    }

    public static void i(BatchUploadResponse batchUploadResponse, int i2, EventResult eventResult) {
        batchUploadResponse.getClass();
        eventResult.getClass();
        batchUploadResponse.n();
        batchUploadResponse.results_.set(i2, eventResult);
    }

    public static void j(BatchUploadResponse batchUploadResponse, EventResult eventResult) {
        batchUploadResponse.getClass();
        eventResult.getClass();
        batchUploadResponse.n();
        batchUploadResponse.results_.add(eventResult);
    }

    public static void k(BatchUploadResponse batchUploadResponse, int i2, EventResult eventResult) {
        batchUploadResponse.getClass();
        eventResult.getClass();
        batchUploadResponse.n();
        batchUploadResponse.results_.add(i2, eventResult);
    }

    public static void l(BatchUploadResponse batchUploadResponse, Iterable iterable) {
        batchUploadResponse.n();
        AbstractMessageLite.addAll(iterable, (List) batchUploadResponse.results_);
    }

    public static void m(BatchUploadResponse batchUploadResponse) {
        batchUploadResponse.getClass();
        batchUploadResponse.results_ = GeneratedMessageLite.emptyProtobufList();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static BatchUploadResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (BatchUploadResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BatchUploadResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (BatchUploadResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<BatchUploadResponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (li0.a[methodToInvoke.ordinal()]) {
            case 1:
                return new BatchUploadResponse();
            case 2:
                return new Builder(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u000b\u0002\u000b\u0003\u001b\u0004\u000b", new Object[]{"acceptedCount_", "rejectedCount_", "results_", EventResult.class, "validatedCount_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<BatchUploadResponse> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (BatchUploadResponse.class) {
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

    @Override // com.crazymaple.eventtracking.apm.BatchUploadResponseOrBuilder
    public int getAcceptedCount() {
        return this.acceptedCount_;
    }

    @Override // com.crazymaple.eventtracking.apm.BatchUploadResponseOrBuilder
    public int getRejectedCount() {
        return this.rejectedCount_;
    }

    @Override // com.crazymaple.eventtracking.apm.BatchUploadResponseOrBuilder
    public EventResult getResults(int i2) {
        return this.results_.get(i2);
    }

    @Override // com.crazymaple.eventtracking.apm.BatchUploadResponseOrBuilder
    public int getResultsCount() {
        return this.results_.size();
    }

    @Override // com.crazymaple.eventtracking.apm.BatchUploadResponseOrBuilder
    public List<EventResult> getResultsList() {
        return this.results_;
    }

    public EventResultOrBuilder getResultsOrBuilder(int i2) {
        return this.results_.get(i2);
    }

    public List<? extends EventResultOrBuilder> getResultsOrBuilderList() {
        return this.results_;
    }

    @Override // com.crazymaple.eventtracking.apm.BatchUploadResponseOrBuilder
    public int getValidatedCount() {
        return this.validatedCount_;
    }

    public final void n() {
        Internal.ProtobufList<EventResult> protobufList = this.results_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.results_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static Builder newBuilder(BatchUploadResponse batchUploadResponse) {
        return DEFAULT_INSTANCE.createBuilder(batchUploadResponse);
    }

    public static BatchUploadResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BatchUploadResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BatchUploadResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BatchUploadResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static BatchUploadResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (BatchUploadResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static BatchUploadResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BatchUploadResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static BatchUploadResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (BatchUploadResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static BatchUploadResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BatchUploadResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static BatchUploadResponse parseFrom(InputStream inputStream) throws IOException {
        return (BatchUploadResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BatchUploadResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BatchUploadResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder extends GeneratedMessageLite.Builder<BatchUploadResponse, Builder> implements BatchUploadResponseOrBuilder {
        public Builder addAllResults(Iterable<? extends EventResult> iterable) {
            copyOnWrite();
            BatchUploadResponse.l((BatchUploadResponse) this.instance, iterable);
            return this;
        }

        public Builder addResults(EventResult.Builder builder) {
            copyOnWrite();
            BatchUploadResponse.j((BatchUploadResponse) this.instance, builder.build());
            return this;
        }

        public Builder clearAcceptedCount() {
            copyOnWrite();
            BatchUploadResponse.f((BatchUploadResponse) this.instance);
            return this;
        }

        public Builder clearRejectedCount() {
            copyOnWrite();
            BatchUploadResponse.h((BatchUploadResponse) this.instance);
            return this;
        }

        public Builder clearResults() {
            copyOnWrite();
            BatchUploadResponse.m((BatchUploadResponse) this.instance);
            return this;
        }

        public Builder clearValidatedCount() {
            copyOnWrite();
            BatchUploadResponse.e((BatchUploadResponse) this.instance);
            return this;
        }

        @Override // com.crazymaple.eventtracking.apm.BatchUploadResponseOrBuilder
        public int getAcceptedCount() {
            return ((BatchUploadResponse) this.instance).getAcceptedCount();
        }

        @Override // com.crazymaple.eventtracking.apm.BatchUploadResponseOrBuilder
        public int getRejectedCount() {
            return ((BatchUploadResponse) this.instance).getRejectedCount();
        }

        @Override // com.crazymaple.eventtracking.apm.BatchUploadResponseOrBuilder
        public EventResult getResults(int i2) {
            return ((BatchUploadResponse) this.instance).getResults(i2);
        }

        @Override // com.crazymaple.eventtracking.apm.BatchUploadResponseOrBuilder
        public int getResultsCount() {
            return ((BatchUploadResponse) this.instance).getResultsCount();
        }

        @Override // com.crazymaple.eventtracking.apm.BatchUploadResponseOrBuilder
        public List<EventResult> getResultsList() {
            return Collections.unmodifiableList(((BatchUploadResponse) this.instance).getResultsList());
        }

        @Override // com.crazymaple.eventtracking.apm.BatchUploadResponseOrBuilder
        public int getValidatedCount() {
            return ((BatchUploadResponse) this.instance).getValidatedCount();
        }

        public Builder removeResults(int i2) {
            copyOnWrite();
            BatchUploadResponse.c((BatchUploadResponse) this.instance, i2);
            return this;
        }

        public Builder setAcceptedCount(int i2) {
            copyOnWrite();
            BatchUploadResponse.b((BatchUploadResponse) this.instance, i2);
            return this;
        }

        public Builder setRejectedCount(int i2) {
            copyOnWrite();
            BatchUploadResponse.g((BatchUploadResponse) this.instance, i2);
            return this;
        }

        public Builder setResults(int i2, EventResult.Builder builder) {
            copyOnWrite();
            BatchUploadResponse.i((BatchUploadResponse) this.instance, i2, builder.build());
            return this;
        }

        public Builder setValidatedCount(int i2) {
            copyOnWrite();
            BatchUploadResponse.d((BatchUploadResponse) this.instance, i2);
            return this;
        }

        public Builder addResults(int i2, EventResult eventResult) {
            copyOnWrite();
            BatchUploadResponse.k((BatchUploadResponse) this.instance, i2, eventResult);
            return this;
        }

        public Builder setResults(int i2, EventResult eventResult) {
            copyOnWrite();
            BatchUploadResponse.i((BatchUploadResponse) this.instance, i2, eventResult);
            return this;
        }

        public Builder addResults(EventResult eventResult) {
            copyOnWrite();
            BatchUploadResponse.j((BatchUploadResponse) this.instance, eventResult);
            return this;
        }

        public Builder addResults(int i2, EventResult.Builder builder) {
            copyOnWrite();
            BatchUploadResponse.k((BatchUploadResponse) this.instance, i2, builder.build());
            return this;
        }
    }

    public static BatchUploadResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (BatchUploadResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static BatchUploadResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BatchUploadResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
