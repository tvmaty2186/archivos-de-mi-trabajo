package io.bidmachine.protobuf.sdk;

import com.explorestack.protobuf.AbstractMessage;
import com.explorestack.protobuf.BoolValue;
import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.GeneratedMessageV3;
import com.explorestack.protobuf.InvalidProtocolBufferException;
import com.explorestack.protobuf.Message;
import com.explorestack.protobuf.MessageLite;
import com.explorestack.protobuf.MessageOrBuilder;
import com.explorestack.protobuf.StringValue;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Timestamp;
import com.explorestack.protobuf.UInt32Value;
import com.explorestack.protobuf.a;
import com.explorestack.protobuf.a2;
import com.explorestack.protobuf.b;
import com.explorestack.protobuf.d3;
import com.explorestack.protobuf.e3;
import com.explorestack.protobuf.i5;
import com.explorestack.protobuf.j;
import com.explorestack.protobuf.k5;
import com.explorestack.protobuf.n;
import com.explorestack.protobuf.p4;
import com.explorestack.protobuf.t3;
import com.explorestack.protobuf.t4;
import com.explorestack.protobuf.w3;
import com.explorestack.protobuf.y4;
import defpackage.bpa;
import defpackage.bq0;
import defpackage.do3;
import defpackage.dv9;
import defpackage.g2;
import defpackage.hq5;
import defpackage.il7;
import defpackage.iq5;
import defpackage.j2b;
import defpackage.k5c;
import defpackage.mz9;
import defpackage.ob8;
import defpackage.u35;
import defpackage.uda;
import defpackage.v64;
import defpackage.w35;
import defpackage.xy9;
import defpackage.y02;
import defpackage.zg0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class Monitor extends GeneratedMessageV3 implements MonitorOrBuilder {
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int RECORDS_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private byte memoizedIsInitialized;
    private volatile Object name_;
    private List<Record> records_;
    private static final Monitor DEFAULT_INSTANCE = new Monitor();
    private static final il7 PARSER = new g2() { // from class: io.bidmachine.protobuf.sdk.Monitor.1
        @Override // defpackage.il7
        public Monitor parsePartialFrom(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
            return new Monitor(jVar, a2Var);
        }
    };

    /* JADX INFO: renamed from: io.bidmachine.protobuf.sdk.Monitor$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$io$bidmachine$protobuf$sdk$Monitor$Configuration$ConfigExtensionCase;
        static final /* synthetic */ int[] $SwitchMap$io$bidmachine$protobuf$sdk$Monitor$FilterExpression$NodeCase;
        static final /* synthetic */ int[] $SwitchMap$io$bidmachine$protobuf$sdk$Monitor$Value$KindCase;

        static {
            int[] iArr = new int[Value.KindCase.values().length];
            $SwitchMap$io$bidmachine$protobuf$sdk$Monitor$Value$KindCase = iArr;
            try {
                iArr[Value.KindCase.STRING_VALUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$bidmachine$protobuf$sdk$Monitor$Value$KindCase[Value.KindCase.INT_VALUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$bidmachine$protobuf$sdk$Monitor$Value$KindCase[Value.KindCase.BOOL_VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$bidmachine$protobuf$sdk$Monitor$Value$KindCase[Value.KindCase.DOUBLE_VALUE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$bidmachine$protobuf$sdk$Monitor$Value$KindCase[Value.KindCase.KIND_NOT_SET.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[FilterExpression.NodeCase.values().length];
            $SwitchMap$io$bidmachine$protobuf$sdk$Monitor$FilterExpression$NodeCase = iArr2;
            try {
                iArr2[FilterExpression.NodeCase.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$io$bidmachine$protobuf$sdk$Monitor$FilterExpression$NodeCase[FilterExpression.NodeCase.ANY.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$io$bidmachine$protobuf$sdk$Monitor$FilterExpression$NodeCase[FilterExpression.NodeCase.RULE.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$io$bidmachine$protobuf$sdk$Monitor$FilterExpression$NodeCase[FilterExpression.NodeCase.NODE_NOT_SET.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            int[] iArr3 = new int[Configuration.ConfigExtensionCase.values().length];
            $SwitchMap$io$bidmachine$protobuf$sdk$Monitor$Configuration$ConfigExtensionCase = iArr3;
            try {
                iArr3[Configuration.ConfigExtensionCase.IMP_EXTENSION.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$io$bidmachine$protobuf$sdk$Monitor$Configuration$ConfigExtensionCase[Configuration.ConfigExtensionCase.GEN_EXTENSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$io$bidmachine$protobuf$sdk$Monitor$Configuration$ConfigExtensionCase[Configuration.ConfigExtensionCase.CONFIGEXTENSION_NOT_SET.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface AllOrBuilder extends MessageOrBuilder {
        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo387getDefaultInstanceForType();

        FilterExpression getItems(int i2);

        int getItemsCount();

        List<FilterExpression> getItemsList();

        FilterExpressionOrBuilder getItemsOrBuilder(int i2);

        List<? extends FilterExpressionOrBuilder> getItemsOrBuilderList();

        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface AnyOrBuilder extends MessageOrBuilder {
        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo387getDefaultInstanceForType();

        FilterExpression getItems(int i2);

        int getItemsCount();

        List<FilterExpression> getItemsList();

        FilterExpressionOrBuilder getItemsOrBuilder(int i2);

        List<? extends FilterExpressionOrBuilder> getItemsOrBuilderList();

        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ConfigurationOrBuilder extends MessageOrBuilder {
        UInt32Value getBatchSize();

        bpa getBatchSizeOrBuilder();

        Configuration.ConfigExtensionCase getConfigExtensionCase();

        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo387getDefaultInstanceForType();

        EventFilter getFilter();

        EventFilterOrBuilder getFilterOrBuilder();

        Configuration.GenericExtension getGenExtension();

        Configuration.GenericExtensionOrBuilder getGenExtensionOrBuilder();

        Configuration.ImpExtension getImpExtension();

        Configuration.ImpExtensionOrBuilder getImpExtensionOrBuilder();

        UInt32Value getInterval();

        bpa getIntervalOrBuilder();

        StringValue getName();

        xy9 getNameOrBuilder();

        BoolValue getShouldReport();

        bq0 getShouldReportOrBuilder();

        StringValue getUrl();

        xy9 getUrlOrBuilder();

        boolean hasBatchSize();

        boolean hasFilter();

        boolean hasGenExtension();

        boolean hasImpExtension();

        boolean hasInterval();

        boolean hasName();

        boolean hasShouldReport();

        boolean hasUrl();

        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface EventFilterOrBuilder extends MessageOrBuilder {
        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo387getDefaultInstanceForType();

        FilterExpression getExpr();

        FilterExpressionOrBuilder getExprOrBuilder();

        boolean hasExpr();

        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface FilterExpressionOrBuilder extends MessageOrBuilder {
        All getAll();

        AllOrBuilder getAllOrBuilder();

        Any getAny();

        AnyOrBuilder getAnyOrBuilder();

        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo387getDefaultInstanceForType();

        FilterExpression.NodeCase getNodeCase();

        Rule getRule();

        RuleOrBuilder getRuleOrBuilder();

        boolean hasAll();

        boolean hasAny();

        boolean hasRule();

        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface RecordOrBuilder extends MessageOrBuilder {
        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo387getDefaultInstanceForType();

        Error getError();

        ErrorOrBuilder getErrorOrBuilder();

        Struct getFields();

        mz9 getFieldsOrBuilder();

        Timestamp getTimestamp();

        uda getTimestampOrBuilder();

        boolean hasError();

        boolean hasFields();

        boolean hasTimestamp();

        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface RuleOrBuilder extends MessageOrBuilder {
        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo387getDefaultInstanceForType();

        MissingBehavior getMissing();

        int getMissingValue();

        Operator getOp();

        int getOpValue();

        String getPath(int i2);

        ByteString getPathBytes(int i2);

        int getPathCount();

        List<String> getPathList();

        Value getValues(int i2);

        int getValuesCount();

        List<Value> getValuesList();

        ValueOrBuilder getValuesOrBuilder(int i2);

        List<? extends ValueOrBuilder> getValuesOrBuilderList();

        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ValueOrBuilder extends MessageOrBuilder {
        boolean getBoolValue();

        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo387getDefaultInstanceForType();

        double getDoubleValue();

        long getIntValue();

        Value.KindCase getKindCase();

        String getStringValue();

        ByteString getStringValueBytes();

        boolean hasBoolValue();

        boolean hasDoubleValue();

        boolean hasIntValue();

        boolean hasStringValue();

        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    private Monitor(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
        this();
        a2Var.getClass();
        i5 i5VarB = k5.b();
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                try {
                    int iF = jVar.F();
                    if (iF != 0) {
                        if (iF == 10) {
                            this.name_ = jVar.E();
                        } else if (iF == 18) {
                            if (!z2) {
                                this.records_ = new ArrayList();
                                z2 = true;
                            }
                            this.records_.add((Record) jVar.v(Record.parser(), a2Var));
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
                if (z2) {
                    this.records_ = Collections.unmodifiableList(this.records_);
                }
                this.unknownFields = i5VarB.build();
                makeExtensionsImmutable();
                throw th;
            }
        }
        if (z2) {
            this.records_ = Collections.unmodifiableList(this.records_);
        }
        this.unknownFields = i5VarB.build();
        makeExtensionsImmutable();
    }

    public static Monitor getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_descriptor;
    }

    public static Builder newBuilder(Monitor monitor) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(monitor);
    }

    public static Monitor parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Monitor) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Monitor parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Monitor) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Monitor)) {
            return super.equals(obj);
        }
        Monitor monitor = (Monitor) obj;
        return getName().equals(monitor.getName()) && getRecordsList().equals(monitor.getRecordsList()) && this.unknownFields.equals(monitor.unknownFields);
    }

    @Override // io.bidmachine.protobuf.sdk.MonitorOrBuilder
    public String getName() {
        Object obj = this.name_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.name_ = stringUtf8;
        return stringUtf8;
    }

    @Override // io.bidmachine.protobuf.sdk.MonitorOrBuilder
    public ByteString getNameBytes() {
        Object obj = this.name_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.name_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public il7 getParserForType() {
        return PARSER;
    }

    @Override // io.bidmachine.protobuf.sdk.MonitorOrBuilder
    public Record getRecords(int i2) {
        return this.records_.get(i2);
    }

    @Override // io.bidmachine.protobuf.sdk.MonitorOrBuilder
    public int getRecordsCount() {
        return this.records_.size();
    }

    @Override // io.bidmachine.protobuf.sdk.MonitorOrBuilder
    public List<Record> getRecordsList() {
        return this.records_;
    }

    @Override // io.bidmachine.protobuf.sdk.MonitorOrBuilder
    public RecordOrBuilder getRecordsOrBuilder(int i2) {
        return this.records_.get(i2);
    }

    @Override // io.bidmachine.protobuf.sdk.MonitorOrBuilder
    public List<? extends RecordOrBuilder> getRecordsOrBuilderList() {
        return this.records_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public int getSerializedSize() {
        int i2 = this.memoizedSize;
        if (i2 != -1) {
            return i2;
        }
        int iComputeStringSize = !getNameBytes().isEmpty() ? GeneratedMessageV3.computeStringSize(1, this.name_) : 0;
        for (int i3 = 0; i3 < this.records_.size(); i3++) {
            iComputeStringSize += n.o(2, this.records_.get(i3));
        }
        int serializedSize = this.unknownFields.getSerializedSize() + iComputeStringSize;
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
        int iHashCode = getName().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53);
        if (getRecordsCount() > 0) {
            iHashCode = getRecordsList().hashCode() + k5c.b(iHashCode, 37, 2, 53);
        }
        int iHashCode2 = this.unknownFields.a.hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public t3 internalGetFieldAccessorTable() {
        t3 t3Var = SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_fieldAccessorTable;
        t3Var.c(Monitor.class, Builder.class);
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
        return new Monitor();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        if (!getNameBytes().isEmpty()) {
            GeneratedMessageV3.writeString(nVar, 1, this.name_);
        }
        for (int i2 = 0; i2 < this.records_.size(); i2++) {
            nVar.N(2, this.records_.get(i2));
        }
        this.unknownFields.writeTo(nVar);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Configuration extends GeneratedMessageV3 implements ConfigurationOrBuilder {
        public static final int BATCH_SIZE_FIELD_NUMBER = 3;
        public static final int FILTER_FIELD_NUMBER = 7;
        public static final int GEN_EXTENSION_FIELD_NUMBER = 8;
        public static final int IMP_EXTENSION_FIELD_NUMBER = 6;
        public static final int INTERVAL_FIELD_NUMBER = 4;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int SHOULD_REPORT_FIELD_NUMBER = 5;
        public static final int URL_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private UInt32Value batchSize_;
        private int configExtensionCase_;
        private Object configExtension_;
        private EventFilter filter_;
        private UInt32Value interval_;
        private byte memoizedIsInitialized;
        private StringValue name_;
        private BoolValue shouldReport_;
        private StringValue url_;
        private static final Configuration DEFAULT_INSTANCE = new Configuration();
        private static final il7 PARSER = new g2() { // from class: io.bidmachine.protobuf.sdk.Monitor.Configuration.1
            @Override // defpackage.il7
            public Configuration parsePartialFrom(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
                return new Configuration(jVar, a2Var);
            }
        };

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public interface GenericExtensionOrBuilder extends MessageOrBuilder {
            StringValue getConfig();

            xy9 getConfigOrBuilder();

            @Override // com.explorestack.protobuf.MessageOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ MessageLite mo387getDefaultInstanceForType();

            boolean hasConfig();

            @Override // com.explorestack.protobuf.MessageOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public interface ImpExtensionOrBuilder extends MessageOrBuilder {
            @Override // com.explorestack.protobuf.MessageOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ MessageLite mo387getDefaultInstanceForType();

            StringValue getIaaQuery();

            xy9 getIaaQueryOrBuilder();

            UInt32Value getTtlSeconds();

            bpa getTtlSecondsOrBuilder();

            boolean hasIaaQuery();

            boolean hasTtlSeconds();

            @Override // com.explorestack.protobuf.MessageOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        private Configuration(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
            this();
            a2Var.getClass();
            i5 i5VarB = k5.b();
            boolean z = false;
            while (!z) {
                try {
                    try {
                        int iF = jVar.F();
                        if (iF != 0) {
                            if (iF == 10) {
                                StringValue stringValue = this.name_;
                                StringValue.Builder builder = stringValue != null ? stringValue.toBuilder() : null;
                                StringValue stringValue2 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                                this.name_ = stringValue2;
                                if (builder != null) {
                                    builder.mergeFrom(stringValue2);
                                    this.name_ = builder.buildPartial();
                                }
                            } else if (iF == 18) {
                                StringValue stringValue3 = this.url_;
                                StringValue.Builder builder2 = stringValue3 != null ? stringValue3.toBuilder() : null;
                                StringValue stringValue4 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                                this.url_ = stringValue4;
                                if (builder2 != null) {
                                    builder2.mergeFrom(stringValue4);
                                    this.url_ = builder2.buildPartial();
                                }
                            } else if (iF == 26) {
                                UInt32Value uInt32Value = this.batchSize_;
                                UInt32Value.Builder builder3 = uInt32Value != null ? uInt32Value.toBuilder() : null;
                                UInt32Value uInt32Value2 = (UInt32Value) jVar.v(UInt32Value.parser(), a2Var);
                                this.batchSize_ = uInt32Value2;
                                if (builder3 != null) {
                                    builder3.mergeFrom(uInt32Value2);
                                    this.batchSize_ = builder3.buildPartial();
                                }
                            } else if (iF == 34) {
                                UInt32Value uInt32Value3 = this.interval_;
                                UInt32Value.Builder builder4 = uInt32Value3 != null ? uInt32Value3.toBuilder() : null;
                                UInt32Value uInt32Value4 = (UInt32Value) jVar.v(UInt32Value.parser(), a2Var);
                                this.interval_ = uInt32Value4;
                                if (builder4 != null) {
                                    builder4.mergeFrom(uInt32Value4);
                                    this.interval_ = builder4.buildPartial();
                                }
                            } else if (iF == 42) {
                                BoolValue boolValue = this.shouldReport_;
                                BoolValue.Builder builder5 = boolValue != null ? boolValue.toBuilder() : null;
                                BoolValue boolValue2 = (BoolValue) jVar.v(BoolValue.parser(), a2Var);
                                this.shouldReport_ = boolValue2;
                                if (builder5 != null) {
                                    builder5.mergeFrom(boolValue2);
                                    this.shouldReport_ = builder5.buildPartial();
                                }
                            } else if (iF == 50) {
                                ImpExtension.Builder builder6 = this.configExtensionCase_ == 6 ? ((ImpExtension) this.configExtension_).toBuilder() : null;
                                MessageLite messageLiteV = jVar.v(ImpExtension.parser(), a2Var);
                                this.configExtension_ = messageLiteV;
                                if (builder6 != null) {
                                    builder6.mergeFrom((ImpExtension) messageLiteV);
                                    this.configExtension_ = builder6.buildPartial();
                                }
                                this.configExtensionCase_ = 6;
                            } else if (iF == 58) {
                                EventFilter eventFilter = this.filter_;
                                EventFilter.Builder builder7 = eventFilter != null ? eventFilter.toBuilder() : null;
                                EventFilter eventFilter2 = (EventFilter) jVar.v(EventFilter.parser(), a2Var);
                                this.filter_ = eventFilter2;
                                if (builder7 != null) {
                                    builder7.mergeFrom(eventFilter2);
                                    this.filter_ = builder7.buildPartial();
                                }
                            } else if (iF == 66) {
                                GenericExtension.Builder builder8 = this.configExtensionCase_ == 8 ? ((GenericExtension) this.configExtension_).toBuilder() : null;
                                MessageLite messageLiteV2 = jVar.v(GenericExtension.parser(), a2Var);
                                this.configExtension_ = messageLiteV2;
                                if (builder8 != null) {
                                    builder8.mergeFrom((GenericExtension) messageLiteV2);
                                    this.configExtension_ = builder8.buildPartial();
                                }
                                this.configExtensionCase_ = 8;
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

        public static Configuration getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Configuration_descriptor;
        }

        public static Builder newBuilder(Configuration configuration) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(configuration);
        }

        public static Configuration parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Configuration) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Configuration parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Configuration) PARSER.parseFrom(byteBuffer);
        }

        public static il7 parser() {
            return PARSER;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Configuration)) {
                return super.equals(obj);
            }
            Configuration configuration = (Configuration) obj;
            if (hasName() != configuration.hasName()) {
                return false;
            }
            if ((hasName() && !getName().equals(configuration.getName())) || hasUrl() != configuration.hasUrl()) {
                return false;
            }
            if ((hasUrl() && !getUrl().equals(configuration.getUrl())) || hasBatchSize() != configuration.hasBatchSize()) {
                return false;
            }
            if ((hasBatchSize() && !getBatchSize().equals(configuration.getBatchSize())) || hasInterval() != configuration.hasInterval()) {
                return false;
            }
            if ((hasInterval() && !getInterval().equals(configuration.getInterval())) || hasShouldReport() != configuration.hasShouldReport()) {
                return false;
            }
            if ((hasShouldReport() && !getShouldReport().equals(configuration.getShouldReport())) || hasFilter() != configuration.hasFilter()) {
                return false;
            }
            if ((hasFilter() && !getFilter().equals(configuration.getFilter())) || !getConfigExtensionCase().equals(configuration.getConfigExtensionCase())) {
                return false;
            }
            int i2 = this.configExtensionCase_;
            if (i2 != 6) {
                if (i2 == 8 && !getGenExtension().equals(configuration.getGenExtension())) {
                    return false;
                }
            } else if (!getImpExtension().equals(configuration.getImpExtension())) {
                return false;
            }
            return this.unknownFields.equals(configuration.unknownFields);
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
        public UInt32Value getBatchSize() {
            UInt32Value uInt32Value = this.batchSize_;
            return uInt32Value == null ? UInt32Value.getDefaultInstance() : uInt32Value;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
        public bpa getBatchSizeOrBuilder() {
            return getBatchSize();
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
        public ConfigExtensionCase getConfigExtensionCase() {
            return ConfigExtensionCase.forNumber(this.configExtensionCase_);
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
        public EventFilter getFilter() {
            EventFilter eventFilter = this.filter_;
            return eventFilter == null ? EventFilter.getDefaultInstance() : eventFilter;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
        public EventFilterOrBuilder getFilterOrBuilder() {
            return getFilter();
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
        public GenericExtension getGenExtension() {
            return this.configExtensionCase_ == 8 ? (GenericExtension) this.configExtension_ : GenericExtension.getDefaultInstance();
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
        public GenericExtensionOrBuilder getGenExtensionOrBuilder() {
            return this.configExtensionCase_ == 8 ? (GenericExtension) this.configExtension_ : GenericExtension.getDefaultInstance();
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
        public ImpExtension getImpExtension() {
            return this.configExtensionCase_ == 6 ? (ImpExtension) this.configExtension_ : ImpExtension.getDefaultInstance();
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
        public ImpExtensionOrBuilder getImpExtensionOrBuilder() {
            return this.configExtensionCase_ == 6 ? (ImpExtension) this.configExtension_ : ImpExtension.getDefaultInstance();
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
        public UInt32Value getInterval() {
            UInt32Value uInt32Value = this.interval_;
            return uInt32Value == null ? UInt32Value.getDefaultInstance() : uInt32Value;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
        public bpa getIntervalOrBuilder() {
            return getInterval();
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
        public StringValue getName() {
            StringValue stringValue = this.name_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
        public xy9 getNameOrBuilder() {
            return getName();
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
            int iO = this.name_ != null ? n.o(1, getName()) : 0;
            if (this.url_ != null) {
                iO += n.o(2, getUrl());
            }
            if (this.batchSize_ != null) {
                iO += n.o(3, getBatchSize());
            }
            if (this.interval_ != null) {
                iO += n.o(4, getInterval());
            }
            if (this.shouldReport_ != null) {
                iO += n.o(5, getShouldReport());
            }
            if (this.configExtensionCase_ == 6) {
                iO += n.o(6, (ImpExtension) this.configExtension_);
            }
            if (this.filter_ != null) {
                iO += n.o(7, getFilter());
            }
            if (this.configExtensionCase_ == 8) {
                iO += n.o(8, (GenericExtension) this.configExtension_);
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iO;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
        public BoolValue getShouldReport() {
            BoolValue boolValue = this.shouldReport_;
            return boolValue == null ? BoolValue.getDefaultInstance() : boolValue;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
        public bq0 getShouldReportOrBuilder() {
            return getShouldReport();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
        public final k5 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
        public StringValue getUrl() {
            StringValue stringValue = this.url_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
        public xy9 getUrlOrBuilder() {
            return getUrl();
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
        public boolean hasBatchSize() {
            return this.batchSize_ != null;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
        public boolean hasFilter() {
            return this.filter_ != null;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
        public boolean hasGenExtension() {
            return this.configExtensionCase_ == 8;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
        public boolean hasImpExtension() {
            return this.configExtensionCase_ == 6;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
        public boolean hasInterval() {
            return this.interval_ != null;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
        public boolean hasName() {
            return this.name_ != null;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
        public boolean hasShouldReport() {
            return this.shouldReport_ != null;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
        public boolean hasUrl() {
            return this.url_ != null;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public int hashCode() {
            int iB;
            int iHashCode;
            int i2 = this.memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode2 = getDescriptor().hashCode() + 779;
            if (hasName()) {
                iHashCode2 = k5c.b(iHashCode2, 37, 1, 53) + getName().hashCode();
            }
            if (hasUrl()) {
                iHashCode2 = k5c.b(iHashCode2, 37, 2, 53) + getUrl().hashCode();
            }
            if (hasBatchSize()) {
                iHashCode2 = k5c.b(iHashCode2, 37, 3, 53) + getBatchSize().hashCode();
            }
            if (hasInterval()) {
                iHashCode2 = k5c.b(iHashCode2, 37, 4, 53) + getInterval().hashCode();
            }
            if (hasShouldReport()) {
                iHashCode2 = k5c.b(iHashCode2, 37, 5, 53) + getShouldReport().hashCode();
            }
            if (hasFilter()) {
                iHashCode2 = k5c.b(iHashCode2, 37, 7, 53) + getFilter().hashCode();
            }
            int i3 = this.configExtensionCase_;
            if (i3 != 6) {
                if (i3 == 8) {
                    iB = k5c.b(iHashCode2, 37, 8, 53);
                    iHashCode = getGenExtension().hashCode();
                }
                int iHashCode3 = this.unknownFields.a.hashCode() + (iHashCode2 * 29);
                this.memoizedHashCode = iHashCode3;
                return iHashCode3;
            }
            iB = k5c.b(iHashCode2, 37, 6, 53);
            iHashCode = getImpExtension().hashCode();
            iHashCode2 = iB + iHashCode;
            int iHashCode4 = this.unknownFields.a.hashCode() + (iHashCode2 * 29);
            this.memoizedHashCode = iHashCode4;
            return iHashCode4;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public t3 internalGetFieldAccessorTable() {
            t3 t3Var = SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Configuration_fieldAccessorTable;
            t3Var.c(Configuration.class, Builder.class);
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
            return new Configuration();
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public void writeTo(n nVar) throws IOException {
            if (this.name_ != null) {
                nVar.N(1, getName());
            }
            if (this.url_ != null) {
                nVar.N(2, getUrl());
            }
            if (this.batchSize_ != null) {
                nVar.N(3, getBatchSize());
            }
            if (this.interval_ != null) {
                nVar.N(4, getInterval());
            }
            if (this.shouldReport_ != null) {
                nVar.N(5, getShouldReport());
            }
            if (this.configExtensionCase_ == 6) {
                nVar.N(6, (ImpExtension) this.configExtension_);
            }
            if (this.filter_ != null) {
                nVar.N(7, getFilter());
            }
            if (this.configExtensionCase_ == 8) {
                nVar.N(8, (GenericExtension) this.configExtension_);
            }
            this.unknownFields.writeTo(nVar);
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class GenericExtension extends GeneratedMessageV3 implements GenericExtensionOrBuilder {
            public static final int CONFIG_FIELD_NUMBER = 1;
            private static final GenericExtension DEFAULT_INSTANCE = new GenericExtension();
            private static final il7 PARSER = new g2() { // from class: io.bidmachine.protobuf.sdk.Monitor.Configuration.GenericExtension.1
                @Override // defpackage.il7
                public GenericExtension parsePartialFrom(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
                    return new GenericExtension(jVar, a2Var);
                }
            };
            private static final long serialVersionUID = 0;
            private StringValue config_;
            private byte memoizedIsInitialized;

            private GenericExtension(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
                this();
                a2Var.getClass();
                i5 i5VarB = k5.b();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            try {
                                int iF = jVar.F();
                                if (iF != 0) {
                                    if (iF == 10) {
                                        StringValue stringValue = this.config_;
                                        StringValue.Builder builder = stringValue != null ? stringValue.toBuilder() : null;
                                        StringValue stringValue2 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                                        this.config_ = stringValue2;
                                        if (builder != null) {
                                            builder.mergeFrom(stringValue2);
                                            this.config_ = builder.buildPartial();
                                        }
                                    } else if (!parseUnknownField(jVar, i5VarB, a2Var, iF)) {
                                    }
                                }
                                z = true;
                            } catch (IOException e) {
                                throw new InvalidProtocolBufferException(e).setUnfinishedMessage(this);
                            }
                        } catch (InvalidProtocolBufferException e2) {
                            throw e2.setUnfinishedMessage(this);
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

            public static GenericExtension getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Configuration_GenericExtension_descriptor;
            }

            public static Builder newBuilder(GenericExtension genericExtension) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(genericExtension);
            }

            public static GenericExtension parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (GenericExtension) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static GenericExtension parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (GenericExtension) PARSER.parseFrom(byteBuffer);
            }

            public static il7 parser() {
                return PARSER;
            }

            @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof GenericExtension)) {
                    return super.equals(obj);
                }
                GenericExtension genericExtension = (GenericExtension) obj;
                if (hasConfig() != genericExtension.hasConfig()) {
                    return false;
                }
                return (!hasConfig() || getConfig().equals(genericExtension.getConfig())) && this.unknownFields.equals(genericExtension.unknownFields);
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.Configuration.GenericExtensionOrBuilder
            public StringValue getConfig() {
                StringValue stringValue = this.config_;
                return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.Configuration.GenericExtensionOrBuilder
            public xy9 getConfigOrBuilder() {
                return getConfig();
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
                int serializedSize = this.unknownFields.getSerializedSize() + (this.config_ != null ? n.o(1, getConfig()) : 0);
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
            public final k5 getUnknownFields() {
                return this.unknownFields;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.Configuration.GenericExtensionOrBuilder
            public boolean hasConfig() {
                return this.config_ != null;
            }

            @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
            public int hashCode() {
                int i2 = this.memoizedHashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = getDescriptor().hashCode() + 779;
                if (hasConfig()) {
                    iHashCode = k5c.b(iHashCode, 37, 1, 53) + getConfig().hashCode();
                }
                int iHashCode2 = this.unknownFields.a.hashCode() + (iHashCode * 29);
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3
            public t3 internalGetFieldAccessorTable() {
                t3 t3Var = SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Configuration_GenericExtension_fieldAccessorTable;
                t3Var.c(GenericExtension.class, Builder.class);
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
                return new GenericExtension();
            }

            @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
            public Builder toBuilder() {
                return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
            public void writeTo(n nVar) throws IOException {
                if (this.config_ != null) {
                    nVar.N(1, getConfig());
                }
                this.unknownFields.writeTo(nVar);
            }

            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            public static final class Builder extends d3 implements GenericExtensionOrBuilder {
                private y4 configBuilder_;
                private StringValue config_;

                private Builder() {
                    super(null);
                    maybeForceBuilderInitialization();
                }

                private y4 getConfigFieldBuilder() {
                    if (this.configBuilder_ == null) {
                        this.configBuilder_ = new y4(getConfig(), getParentForChildren(), isClean());
                        this.config_ = null;
                    }
                    return this.configBuilder_;
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Configuration_GenericExtension_descriptor;
                }

                private void maybeForceBuilderInitialization() {
                    boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
                }

                @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
                public GenericExtension build() {
                    GenericExtension genericExtensionBuildPartial = buildPartial();
                    if (genericExtensionBuildPartial.isInitialized()) {
                        return genericExtensionBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) genericExtensionBuildPartial);
                }

                @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
                public GenericExtension buildPartial() {
                    GenericExtension genericExtension = new GenericExtension(this);
                    y4 y4Var = this.configBuilder_;
                    if (y4Var == null) {
                        genericExtension.config_ = this.config_;
                    } else {
                        genericExtension.config_ = (StringValue) y4Var.a();
                    }
                    onBuilt();
                    return genericExtension;
                }

                @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
                public Builder clear() {
                    super.clear();
                    if (this.configBuilder_ == null) {
                        this.config_ = null;
                        return this;
                    }
                    this.config_ = null;
                    this.configBuilder_ = null;
                    return this;
                }

                public Builder clearConfig() {
                    if (this.configBuilder_ == null) {
                        this.config_ = null;
                        onChanged();
                        return this;
                    }
                    this.config_ = null;
                    this.configBuilder_ = null;
                    return this;
                }

                @Override // com.explorestack.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clone */
                public Builder mo379clone() {
                    return (Builder) super.mo379clone();
                }

                @Override // io.bidmachine.protobuf.sdk.Monitor.Configuration.GenericExtensionOrBuilder
                public StringValue getConfig() {
                    y4 y4Var = this.configBuilder_;
                    if (y4Var != null) {
                        return (StringValue) y4Var.d();
                    }
                    StringValue stringValue = this.config_;
                    return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
                }

                public StringValue.Builder getConfigBuilder() {
                    onChanged();
                    return (StringValue.Builder) getConfigFieldBuilder().c();
                }

                @Override // io.bidmachine.protobuf.sdk.Monitor.Configuration.GenericExtensionOrBuilder
                public xy9 getConfigOrBuilder() {
                    y4 y4Var = this.configBuilder_;
                    if (y4Var != null) {
                        return (xy9) y4Var.e();
                    }
                    StringValue stringValue = this.config_;
                    return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
                }

                @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Configuration_GenericExtension_descriptor;
                }

                @Override // io.bidmachine.protobuf.sdk.Monitor.Configuration.GenericExtensionOrBuilder
                public boolean hasConfig() {
                    return (this.configBuilder_ == null && this.config_ == null) ? false : true;
                }

                @Override // com.explorestack.protobuf.d3
                public t3 internalGetFieldAccessorTable() {
                    t3 t3Var = SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Configuration_GenericExtension_fieldAccessorTable;
                    t3Var.c(GenericExtension.class, Builder.class);
                    return t3Var;
                }

                @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public Builder mergeConfig(StringValue stringValue) {
                    y4 y4Var = this.configBuilder_;
                    if (y4Var != null) {
                        y4Var.f(stringValue);
                        return this;
                    }
                    StringValue stringValue2 = this.config_;
                    if (stringValue2 != null) {
                        this.config_ = do3.c(stringValue2, stringValue);
                    } else {
                        this.config_ = stringValue;
                    }
                    onChanged();
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:16:0x0023  */
                @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
                public Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
                    GenericExtension genericExtension = null;
                    try {
                        try {
                            GenericExtension genericExtension2 = (GenericExtension) GenericExtension.PARSER.parsePartialFrom(jVar, a2Var);
                            if (genericExtension2 != null) {
                                mergeFrom(genericExtension2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e) {
                            GenericExtension genericExtension3 = (GenericExtension) e.getUnfinishedMessage();
                            try {
                                throw e.unwrapIOException();
                            } catch (Throwable th) {
                                th = th;
                                genericExtension = genericExtension3;
                                if (genericExtension != null) {
                                    mergeFrom(genericExtension);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (genericExtension != null) {
                            mergeFrom(genericExtension);
                        }
                        throw th;
                    }
                }

                @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
                public final Builder mergeUnknownFields(k5 k5Var) {
                    return (Builder) super.mergeUnknownFields(k5Var);
                }

                public Builder setConfig(StringValue.Builder builder) {
                    y4 y4Var = this.configBuilder_;
                    if (y4Var != null) {
                        y4Var.h(builder.build());
                        return this;
                    }
                    this.config_ = builder.build();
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
                public GenericExtension mo387getDefaultInstanceForType() {
                    return GenericExtension.getDefaultInstance();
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

                public Builder setConfig(StringValue stringValue) {
                    y4 y4Var = this.configBuilder_;
                    if (y4Var == null) {
                        stringValue.getClass();
                        this.config_ = stringValue;
                        onChanged();
                        return this;
                    }
                    y4Var.h(stringValue);
                    return this;
                }

                @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
                public Builder mergeFrom(Message message) {
                    if (message instanceof GenericExtension) {
                        return mergeFrom((GenericExtension) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                public Builder mergeFrom(GenericExtension genericExtension) {
                    if (genericExtension == GenericExtension.getDefaultInstance()) {
                        return this;
                    }
                    if (genericExtension.hasConfig()) {
                        mergeConfig(genericExtension.getConfig());
                    }
                    mergeUnknownFields(((GeneratedMessageV3) genericExtension).unknownFields);
                    onChanged();
                    return this;
                }
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType */
            public GenericExtension mo387getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            public static GenericExtension parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
                return (GenericExtension) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
            }

            public static GenericExtension parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
                return (GenericExtension) PARSER.parseFrom(byteBuffer, a2Var);
            }

            @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            public static GenericExtension parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (GenericExtension) PARSER.parseFrom(byteString);
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static GenericExtension parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
                return (GenericExtension) PARSER.parseFrom(byteString, a2Var);
            }

            public static GenericExtension parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (GenericExtension) PARSER.parseFrom(bArr);
            }

            public static GenericExtension parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
                return (GenericExtension) PARSER.parseFrom(bArr, a2Var);
            }

            public static GenericExtension parseFrom(InputStream inputStream) throws IOException {
                return (GenericExtension) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static GenericExtension parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
                return (GenericExtension) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
            }

            public static GenericExtension parseFrom(j jVar) throws IOException {
                return (GenericExtension) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
            }

            public static GenericExtension parseFrom(j jVar, a2 a2Var) throws IOException {
                return (GenericExtension) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
            }

            private GenericExtension(d3 d3Var) {
                super(d3Var);
                this.memoizedIsInitialized = (byte) -1;
            }

            private GenericExtension() {
                this.memoizedIsInitialized = (byte) -1;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class ImpExtension extends GeneratedMessageV3 implements ImpExtensionOrBuilder {
            public static final int IAA_QUERY_FIELD_NUMBER = 1;
            public static final int TTL_SECONDS_FIELD_NUMBER = 2;
            private static final long serialVersionUID = 0;
            private StringValue iaaQuery_;
            private byte memoizedIsInitialized;
            private UInt32Value ttlSeconds_;
            private static final ImpExtension DEFAULT_INSTANCE = new ImpExtension();
            private static final il7 PARSER = new g2() { // from class: io.bidmachine.protobuf.sdk.Monitor.Configuration.ImpExtension.1
                @Override // defpackage.il7
                public ImpExtension parsePartialFrom(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
                    return new ImpExtension(jVar, a2Var);
                }
            };

            private ImpExtension(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
                this();
                a2Var.getClass();
                i5 i5VarB = k5.b();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iF = jVar.F();
                            if (iF != 0) {
                                if (iF == 10) {
                                    StringValue stringValue = this.iaaQuery_;
                                    StringValue.Builder builder = stringValue != null ? stringValue.toBuilder() : null;
                                    StringValue stringValue2 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                                    this.iaaQuery_ = stringValue2;
                                    if (builder != null) {
                                        builder.mergeFrom(stringValue2);
                                        this.iaaQuery_ = builder.buildPartial();
                                    }
                                } else if (iF == 18) {
                                    UInt32Value uInt32Value = this.ttlSeconds_;
                                    UInt32Value.Builder builder2 = uInt32Value != null ? uInt32Value.toBuilder() : null;
                                    UInt32Value uInt32Value2 = (UInt32Value) jVar.v(UInt32Value.parser(), a2Var);
                                    this.ttlSeconds_ = uInt32Value2;
                                    if (builder2 != null) {
                                        builder2.mergeFrom(uInt32Value2);
                                        this.ttlSeconds_ = builder2.buildPartial();
                                    }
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

            public static ImpExtension getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Configuration_ImpExtension_descriptor;
            }

            public static Builder newBuilder(ImpExtension impExtension) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(impExtension);
            }

            public static ImpExtension parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (ImpExtension) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static ImpExtension parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (ImpExtension) PARSER.parseFrom(byteBuffer);
            }

            public static il7 parser() {
                return PARSER;
            }

            @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof ImpExtension)) {
                    return super.equals(obj);
                }
                ImpExtension impExtension = (ImpExtension) obj;
                if (hasIaaQuery() != impExtension.hasIaaQuery()) {
                    return false;
                }
                if ((!hasIaaQuery() || getIaaQuery().equals(impExtension.getIaaQuery())) && hasTtlSeconds() == impExtension.hasTtlSeconds()) {
                    return (!hasTtlSeconds() || getTtlSeconds().equals(impExtension.getTtlSeconds())) && this.unknownFields.equals(impExtension.unknownFields);
                }
                return false;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.Configuration.ImpExtensionOrBuilder
            public StringValue getIaaQuery() {
                StringValue stringValue = this.iaaQuery_;
                return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.Configuration.ImpExtensionOrBuilder
            public xy9 getIaaQueryOrBuilder() {
                return getIaaQuery();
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
                int iO = this.iaaQuery_ != null ? n.o(1, getIaaQuery()) : 0;
                if (this.ttlSeconds_ != null) {
                    iO += n.o(2, getTtlSeconds());
                }
                int serializedSize = this.unknownFields.getSerializedSize() + iO;
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.Configuration.ImpExtensionOrBuilder
            public UInt32Value getTtlSeconds() {
                UInt32Value uInt32Value = this.ttlSeconds_;
                return uInt32Value == null ? UInt32Value.getDefaultInstance() : uInt32Value;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.Configuration.ImpExtensionOrBuilder
            public bpa getTtlSecondsOrBuilder() {
                return getTtlSeconds();
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
            public final k5 getUnknownFields() {
                return this.unknownFields;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.Configuration.ImpExtensionOrBuilder
            public boolean hasIaaQuery() {
                return this.iaaQuery_ != null;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.Configuration.ImpExtensionOrBuilder
            public boolean hasTtlSeconds() {
                return this.ttlSeconds_ != null;
            }

            @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
            public int hashCode() {
                int i2 = this.memoizedHashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = getDescriptor().hashCode() + 779;
                if (hasIaaQuery()) {
                    iHashCode = k5c.b(iHashCode, 37, 1, 53) + getIaaQuery().hashCode();
                }
                if (hasTtlSeconds()) {
                    iHashCode = k5c.b(iHashCode, 37, 2, 53) + getTtlSeconds().hashCode();
                }
                int iHashCode2 = this.unknownFields.a.hashCode() + (iHashCode * 29);
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3
            public t3 internalGetFieldAccessorTable() {
                t3 t3Var = SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Configuration_ImpExtension_fieldAccessorTable;
                t3Var.c(ImpExtension.class, Builder.class);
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
                return new ImpExtension();
            }

            @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
            public Builder toBuilder() {
                return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
            public void writeTo(n nVar) throws IOException {
                if (this.iaaQuery_ != null) {
                    nVar.N(1, getIaaQuery());
                }
                if (this.ttlSeconds_ != null) {
                    nVar.N(2, getTtlSeconds());
                }
                this.unknownFields.writeTo(nVar);
            }

            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            public static final class Builder extends d3 implements ImpExtensionOrBuilder {
                private y4 iaaQueryBuilder_;
                private StringValue iaaQuery_;
                private y4 ttlSecondsBuilder_;
                private UInt32Value ttlSeconds_;

                private Builder() {
                    super(null);
                    maybeForceBuilderInitialization();
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Configuration_ImpExtension_descriptor;
                }

                private y4 getIaaQueryFieldBuilder() {
                    if (this.iaaQueryBuilder_ == null) {
                        this.iaaQueryBuilder_ = new y4(getIaaQuery(), getParentForChildren(), isClean());
                        this.iaaQuery_ = null;
                    }
                    return this.iaaQueryBuilder_;
                }

                private y4 getTtlSecondsFieldBuilder() {
                    if (this.ttlSecondsBuilder_ == null) {
                        this.ttlSecondsBuilder_ = new y4(getTtlSeconds(), getParentForChildren(), isClean());
                        this.ttlSeconds_ = null;
                    }
                    return this.ttlSecondsBuilder_;
                }

                private void maybeForceBuilderInitialization() {
                    boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
                }

                @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
                public ImpExtension build() {
                    ImpExtension impExtensionBuildPartial = buildPartial();
                    if (impExtensionBuildPartial.isInitialized()) {
                        return impExtensionBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) impExtensionBuildPartial);
                }

                @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
                public ImpExtension buildPartial() {
                    ImpExtension impExtension = new ImpExtension(this);
                    y4 y4Var = this.iaaQueryBuilder_;
                    if (y4Var == null) {
                        impExtension.iaaQuery_ = this.iaaQuery_;
                    } else {
                        impExtension.iaaQuery_ = (StringValue) y4Var.a();
                    }
                    y4 y4Var2 = this.ttlSecondsBuilder_;
                    if (y4Var2 == null) {
                        impExtension.ttlSeconds_ = this.ttlSeconds_;
                    } else {
                        impExtension.ttlSeconds_ = (UInt32Value) y4Var2.a();
                    }
                    onBuilt();
                    return impExtension;
                }

                @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
                public Builder clear() {
                    super.clear();
                    if (this.iaaQueryBuilder_ == null) {
                        this.iaaQuery_ = null;
                    } else {
                        this.iaaQuery_ = null;
                        this.iaaQueryBuilder_ = null;
                    }
                    if (this.ttlSecondsBuilder_ == null) {
                        this.ttlSeconds_ = null;
                        return this;
                    }
                    this.ttlSeconds_ = null;
                    this.ttlSecondsBuilder_ = null;
                    return this;
                }

                public Builder clearIaaQuery() {
                    if (this.iaaQueryBuilder_ == null) {
                        this.iaaQuery_ = null;
                        onChanged();
                        return this;
                    }
                    this.iaaQuery_ = null;
                    this.iaaQueryBuilder_ = null;
                    return this;
                }

                public Builder clearTtlSeconds() {
                    if (this.ttlSecondsBuilder_ == null) {
                        this.ttlSeconds_ = null;
                        onChanged();
                        return this;
                    }
                    this.ttlSeconds_ = null;
                    this.ttlSecondsBuilder_ = null;
                    return this;
                }

                @Override // com.explorestack.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clone */
                public Builder mo379clone() {
                    return (Builder) super.mo379clone();
                }

                @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Configuration_ImpExtension_descriptor;
                }

                @Override // io.bidmachine.protobuf.sdk.Monitor.Configuration.ImpExtensionOrBuilder
                public StringValue getIaaQuery() {
                    y4 y4Var = this.iaaQueryBuilder_;
                    if (y4Var != null) {
                        return (StringValue) y4Var.d();
                    }
                    StringValue stringValue = this.iaaQuery_;
                    return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
                }

                public StringValue.Builder getIaaQueryBuilder() {
                    onChanged();
                    return (StringValue.Builder) getIaaQueryFieldBuilder().c();
                }

                @Override // io.bidmachine.protobuf.sdk.Monitor.Configuration.ImpExtensionOrBuilder
                public xy9 getIaaQueryOrBuilder() {
                    y4 y4Var = this.iaaQueryBuilder_;
                    if (y4Var != null) {
                        return (xy9) y4Var.e();
                    }
                    StringValue stringValue = this.iaaQuery_;
                    return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
                }

                @Override // io.bidmachine.protobuf.sdk.Monitor.Configuration.ImpExtensionOrBuilder
                public UInt32Value getTtlSeconds() {
                    y4 y4Var = this.ttlSecondsBuilder_;
                    if (y4Var != null) {
                        return (UInt32Value) y4Var.d();
                    }
                    UInt32Value uInt32Value = this.ttlSeconds_;
                    return uInt32Value == null ? UInt32Value.getDefaultInstance() : uInt32Value;
                }

                public UInt32Value.Builder getTtlSecondsBuilder() {
                    onChanged();
                    return (UInt32Value.Builder) getTtlSecondsFieldBuilder().c();
                }

                @Override // io.bidmachine.protobuf.sdk.Monitor.Configuration.ImpExtensionOrBuilder
                public bpa getTtlSecondsOrBuilder() {
                    y4 y4Var = this.ttlSecondsBuilder_;
                    if (y4Var != null) {
                        return (bpa) y4Var.e();
                    }
                    UInt32Value uInt32Value = this.ttlSeconds_;
                    return uInt32Value == null ? UInt32Value.getDefaultInstance() : uInt32Value;
                }

                @Override // io.bidmachine.protobuf.sdk.Monitor.Configuration.ImpExtensionOrBuilder
                public boolean hasIaaQuery() {
                    return (this.iaaQueryBuilder_ == null && this.iaaQuery_ == null) ? false : true;
                }

                @Override // io.bidmachine.protobuf.sdk.Monitor.Configuration.ImpExtensionOrBuilder
                public boolean hasTtlSeconds() {
                    return (this.ttlSecondsBuilder_ == null && this.ttlSeconds_ == null) ? false : true;
                }

                @Override // com.explorestack.protobuf.d3
                public t3 internalGetFieldAccessorTable() {
                    t3 t3Var = SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Configuration_ImpExtension_fieldAccessorTable;
                    t3Var.c(ImpExtension.class, Builder.class);
                    return t3Var;
                }

                @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public Builder mergeFrom(ImpExtension impExtension) {
                    if (impExtension == ImpExtension.getDefaultInstance()) {
                        return this;
                    }
                    if (impExtension.hasIaaQuery()) {
                        mergeIaaQuery(impExtension.getIaaQuery());
                    }
                    if (impExtension.hasTtlSeconds()) {
                        mergeTtlSeconds(impExtension.getTtlSeconds());
                    }
                    mergeUnknownFields(((GeneratedMessageV3) impExtension).unknownFields);
                    onChanged();
                    return this;
                }

                public Builder mergeIaaQuery(StringValue stringValue) {
                    y4 y4Var = this.iaaQueryBuilder_;
                    if (y4Var != null) {
                        y4Var.f(stringValue);
                        return this;
                    }
                    StringValue stringValue2 = this.iaaQuery_;
                    if (stringValue2 != null) {
                        this.iaaQuery_ = do3.c(stringValue2, stringValue);
                    } else {
                        this.iaaQuery_ = stringValue;
                    }
                    onChanged();
                    return this;
                }

                public Builder mergeTtlSeconds(UInt32Value uInt32Value) {
                    y4 y4Var = this.ttlSecondsBuilder_;
                    if (y4Var != null) {
                        y4Var.f(uInt32Value);
                        return this;
                    }
                    UInt32Value uInt32Value2 = this.ttlSeconds_;
                    if (uInt32Value2 != null) {
                        this.ttlSeconds_ = UInt32Value.newBuilder(uInt32Value2).mergeFrom(uInt32Value).buildPartial();
                    } else {
                        this.ttlSeconds_ = uInt32Value;
                    }
                    onChanged();
                    return this;
                }

                @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
                public final Builder mergeUnknownFields(k5 k5Var) {
                    return (Builder) super.mergeUnknownFields(k5Var);
                }

                public Builder setIaaQuery(StringValue.Builder builder) {
                    y4 y4Var = this.iaaQueryBuilder_;
                    if (y4Var != null) {
                        y4Var.h(builder.build());
                        return this;
                    }
                    this.iaaQuery_ = builder.build();
                    onChanged();
                    return this;
                }

                public Builder setTtlSeconds(UInt32Value.Builder builder) {
                    y4 y4Var = this.ttlSecondsBuilder_;
                    if (y4Var != null) {
                        y4Var.h(builder.build());
                        return this;
                    }
                    this.ttlSeconds_ = builder.build();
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
                public ImpExtension mo387getDefaultInstanceForType() {
                    return ImpExtension.getDefaultInstance();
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

                public Builder setIaaQuery(StringValue stringValue) {
                    y4 y4Var = this.iaaQueryBuilder_;
                    if (y4Var == null) {
                        stringValue.getClass();
                        this.iaaQuery_ = stringValue;
                        onChanged();
                        return this;
                    }
                    y4Var.h(stringValue);
                    return this;
                }

                public Builder setTtlSeconds(UInt32Value uInt32Value) {
                    y4 y4Var = this.ttlSecondsBuilder_;
                    if (y4Var == null) {
                        uInt32Value.getClass();
                        this.ttlSeconds_ = uInt32Value;
                        onChanged();
                        return this;
                    }
                    y4Var.h(uInt32Value);
                    return this;
                }

                @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
                public Builder mergeFrom(Message message) {
                    if (message instanceof ImpExtension) {
                        return mergeFrom((ImpExtension) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:16:0x0023  */
                @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
                public Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
                    ImpExtension impExtension = null;
                    try {
                        try {
                            ImpExtension impExtension2 = (ImpExtension) ImpExtension.PARSER.parsePartialFrom(jVar, a2Var);
                            if (impExtension2 != null) {
                                mergeFrom(impExtension2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e) {
                            ImpExtension impExtension3 = (ImpExtension) e.getUnfinishedMessage();
                            try {
                                throw e.unwrapIOException();
                            } catch (Throwable th) {
                                th = th;
                                impExtension = impExtension3;
                                if (impExtension != null) {
                                    mergeFrom(impExtension);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (impExtension != null) {
                            mergeFrom(impExtension);
                        }
                        throw th;
                    }
                }
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType */
            public ImpExtension mo387getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            public static ImpExtension parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
                return (ImpExtension) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
            }

            public static ImpExtension parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
                return (ImpExtension) PARSER.parseFrom(byteBuffer, a2Var);
            }

            @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            public static ImpExtension parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (ImpExtension) PARSER.parseFrom(byteString);
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static ImpExtension parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
                return (ImpExtension) PARSER.parseFrom(byteString, a2Var);
            }

            public static ImpExtension parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (ImpExtension) PARSER.parseFrom(bArr);
            }

            public static ImpExtension parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
                return (ImpExtension) PARSER.parseFrom(bArr, a2Var);
            }

            public static ImpExtension parseFrom(InputStream inputStream) throws IOException {
                return (ImpExtension) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static ImpExtension parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
                return (ImpExtension) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
            }

            public static ImpExtension parseFrom(j jVar) throws IOException {
                return (ImpExtension) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
            }

            public static ImpExtension parseFrom(j jVar, a2 a2Var) throws IOException {
                return (ImpExtension) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
            }

            private ImpExtension(d3 d3Var) {
                super(d3Var);
                this.memoizedIsInitialized = (byte) -1;
            }

            private ImpExtension() {
                this.memoizedIsInitialized = (byte) -1;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class Builder extends d3 implements ConfigurationOrBuilder {
            private y4 batchSizeBuilder_;
            private UInt32Value batchSize_;
            private int configExtensionCase_;
            private Object configExtension_;
            private y4 filterBuilder_;
            private EventFilter filter_;
            private y4 genExtensionBuilder_;
            private y4 impExtensionBuilder_;
            private y4 intervalBuilder_;
            private UInt32Value interval_;
            private y4 nameBuilder_;
            private StringValue name_;
            private y4 shouldReportBuilder_;
            private BoolValue shouldReport_;
            private y4 urlBuilder_;
            private StringValue url_;

            private Builder() {
                super(null);
                this.configExtensionCase_ = 0;
                maybeForceBuilderInitialization();
            }

            private y4 getBatchSizeFieldBuilder() {
                if (this.batchSizeBuilder_ == null) {
                    this.batchSizeBuilder_ = new y4(getBatchSize(), getParentForChildren(), isClean());
                    this.batchSize_ = null;
                }
                return this.batchSizeBuilder_;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Configuration_descriptor;
            }

            private y4 getFilterFieldBuilder() {
                if (this.filterBuilder_ == null) {
                    this.filterBuilder_ = new y4(getFilter(), getParentForChildren(), isClean());
                    this.filter_ = null;
                }
                return this.filterBuilder_;
            }

            private y4 getGenExtensionFieldBuilder() {
                if (this.genExtensionBuilder_ == null) {
                    if (this.configExtensionCase_ != 8) {
                        this.configExtension_ = GenericExtension.getDefaultInstance();
                    }
                    this.genExtensionBuilder_ = new y4((GenericExtension) this.configExtension_, getParentForChildren(), isClean());
                    this.configExtension_ = null;
                }
                this.configExtensionCase_ = 8;
                onChanged();
                return this.genExtensionBuilder_;
            }

            private y4 getImpExtensionFieldBuilder() {
                if (this.impExtensionBuilder_ == null) {
                    if (this.configExtensionCase_ != 6) {
                        this.configExtension_ = ImpExtension.getDefaultInstance();
                    }
                    this.impExtensionBuilder_ = new y4((ImpExtension) this.configExtension_, getParentForChildren(), isClean());
                    this.configExtension_ = null;
                }
                this.configExtensionCase_ = 6;
                onChanged();
                return this.impExtensionBuilder_;
            }

            private y4 getIntervalFieldBuilder() {
                if (this.intervalBuilder_ == null) {
                    this.intervalBuilder_ = new y4(getInterval(), getParentForChildren(), isClean());
                    this.interval_ = null;
                }
                return this.intervalBuilder_;
            }

            private y4 getNameFieldBuilder() {
                if (this.nameBuilder_ == null) {
                    this.nameBuilder_ = new y4(getName(), getParentForChildren(), isClean());
                    this.name_ = null;
                }
                return this.nameBuilder_;
            }

            private y4 getShouldReportFieldBuilder() {
                if (this.shouldReportBuilder_ == null) {
                    this.shouldReportBuilder_ = new y4(getShouldReport(), getParentForChildren(), isClean());
                    this.shouldReport_ = null;
                }
                return this.shouldReportBuilder_;
            }

            private y4 getUrlFieldBuilder() {
                if (this.urlBuilder_ == null) {
                    this.urlBuilder_ = new y4(getUrl(), getParentForChildren(), isClean());
                    this.url_ = null;
                }
                return this.urlBuilder_;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Configuration build() {
                Configuration configurationBuildPartial = buildPartial();
                if (configurationBuildPartial.isInitialized()) {
                    return configurationBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) configurationBuildPartial);
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Configuration buildPartial() {
                Configuration configuration = new Configuration(this);
                y4 y4Var = this.nameBuilder_;
                if (y4Var == null) {
                    configuration.name_ = this.name_;
                } else {
                    configuration.name_ = (StringValue) y4Var.a();
                }
                y4 y4Var2 = this.urlBuilder_;
                if (y4Var2 == null) {
                    configuration.url_ = this.url_;
                } else {
                    configuration.url_ = (StringValue) y4Var2.a();
                }
                y4 y4Var3 = this.batchSizeBuilder_;
                if (y4Var3 == null) {
                    configuration.batchSize_ = this.batchSize_;
                } else {
                    configuration.batchSize_ = (UInt32Value) y4Var3.a();
                }
                y4 y4Var4 = this.intervalBuilder_;
                if (y4Var4 == null) {
                    configuration.interval_ = this.interval_;
                } else {
                    configuration.interval_ = (UInt32Value) y4Var4.a();
                }
                y4 y4Var5 = this.shouldReportBuilder_;
                if (y4Var5 == null) {
                    configuration.shouldReport_ = this.shouldReport_;
                } else {
                    configuration.shouldReport_ = (BoolValue) y4Var5.a();
                }
                if (this.configExtensionCase_ == 6) {
                    y4 y4Var6 = this.impExtensionBuilder_;
                    if (y4Var6 == null) {
                        configuration.configExtension_ = this.configExtension_;
                    } else {
                        configuration.configExtension_ = y4Var6.a();
                    }
                }
                if (this.configExtensionCase_ == 8) {
                    y4 y4Var7 = this.genExtensionBuilder_;
                    if (y4Var7 == null) {
                        configuration.configExtension_ = this.configExtension_;
                    } else {
                        configuration.configExtension_ = y4Var7.a();
                    }
                }
                y4 y4Var8 = this.filterBuilder_;
                if (y4Var8 == null) {
                    configuration.filter_ = this.filter_;
                } else {
                    configuration.filter_ = (EventFilter) y4Var8.a();
                }
                configuration.configExtensionCase_ = this.configExtensionCase_;
                onBuilt();
                return configuration;
            }

            @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Builder clear() {
                super.clear();
                if (this.nameBuilder_ == null) {
                    this.name_ = null;
                } else {
                    this.name_ = null;
                    this.nameBuilder_ = null;
                }
                if (this.urlBuilder_ == null) {
                    this.url_ = null;
                } else {
                    this.url_ = null;
                    this.urlBuilder_ = null;
                }
                if (this.batchSizeBuilder_ == null) {
                    this.batchSize_ = null;
                } else {
                    this.batchSize_ = null;
                    this.batchSizeBuilder_ = null;
                }
                if (this.intervalBuilder_ == null) {
                    this.interval_ = null;
                } else {
                    this.interval_ = null;
                    this.intervalBuilder_ = null;
                }
                if (this.shouldReportBuilder_ == null) {
                    this.shouldReport_ = null;
                } else {
                    this.shouldReport_ = null;
                    this.shouldReportBuilder_ = null;
                }
                if (this.filterBuilder_ == null) {
                    this.filter_ = null;
                } else {
                    this.filter_ = null;
                    this.filterBuilder_ = null;
                }
                this.configExtensionCase_ = 0;
                this.configExtension_ = null;
                return this;
            }

            public Builder clearBatchSize() {
                if (this.batchSizeBuilder_ == null) {
                    this.batchSize_ = null;
                    onChanged();
                    return this;
                }
                this.batchSize_ = null;
                this.batchSizeBuilder_ = null;
                return this;
            }

            public Builder clearConfigExtension() {
                this.configExtensionCase_ = 0;
                this.configExtension_ = null;
                onChanged();
                return this;
            }

            public Builder clearFilter() {
                if (this.filterBuilder_ == null) {
                    this.filter_ = null;
                    onChanged();
                    return this;
                }
                this.filter_ = null;
                this.filterBuilder_ = null;
                return this;
            }

            public Builder clearGenExtension() {
                y4 y4Var = this.genExtensionBuilder_;
                int i2 = this.configExtensionCase_;
                if (y4Var == null) {
                    if (i2 == 8) {
                        this.configExtensionCase_ = 0;
                        this.configExtension_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (i2 == 8) {
                    this.configExtensionCase_ = 0;
                    this.configExtension_ = null;
                }
                y4Var.b();
                return this;
            }

            public Builder clearImpExtension() {
                y4 y4Var = this.impExtensionBuilder_;
                int i2 = this.configExtensionCase_;
                if (y4Var == null) {
                    if (i2 == 6) {
                        this.configExtensionCase_ = 0;
                        this.configExtension_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (i2 == 6) {
                    this.configExtensionCase_ = 0;
                    this.configExtension_ = null;
                }
                y4Var.b();
                return this;
            }

            public Builder clearInterval() {
                if (this.intervalBuilder_ == null) {
                    this.interval_ = null;
                    onChanged();
                    return this;
                }
                this.interval_ = null;
                this.intervalBuilder_ = null;
                return this;
            }

            public Builder clearName() {
                if (this.nameBuilder_ == null) {
                    this.name_ = null;
                    onChanged();
                    return this;
                }
                this.name_ = null;
                this.nameBuilder_ = null;
                return this;
            }

            public Builder clearShouldReport() {
                if (this.shouldReportBuilder_ == null) {
                    this.shouldReport_ = null;
                    onChanged();
                    return this;
                }
                this.shouldReport_ = null;
                this.shouldReportBuilder_ = null;
                return this;
            }

            public Builder clearUrl() {
                if (this.urlBuilder_ == null) {
                    this.url_ = null;
                    onChanged();
                    return this;
                }
                this.url_ = null;
                this.urlBuilder_ = null;
                return this;
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clone */
            public Builder mo379clone() {
                return (Builder) super.mo379clone();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
            public UInt32Value getBatchSize() {
                y4 y4Var = this.batchSizeBuilder_;
                if (y4Var != null) {
                    return (UInt32Value) y4Var.d();
                }
                UInt32Value uInt32Value = this.batchSize_;
                return uInt32Value == null ? UInt32Value.getDefaultInstance() : uInt32Value;
            }

            public UInt32Value.Builder getBatchSizeBuilder() {
                onChanged();
                return (UInt32Value.Builder) getBatchSizeFieldBuilder().c();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
            public bpa getBatchSizeOrBuilder() {
                y4 y4Var = this.batchSizeBuilder_;
                if (y4Var != null) {
                    return (bpa) y4Var.e();
                }
                UInt32Value uInt32Value = this.batchSize_;
                return uInt32Value == null ? UInt32Value.getDefaultInstance() : uInt32Value;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
            public ConfigExtensionCase getConfigExtensionCase() {
                return ConfigExtensionCase.forNumber(this.configExtensionCase_);
            }

            @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Configuration_descriptor;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
            public EventFilter getFilter() {
                y4 y4Var = this.filterBuilder_;
                if (y4Var != null) {
                    return (EventFilter) y4Var.d();
                }
                EventFilter eventFilter = this.filter_;
                return eventFilter == null ? EventFilter.getDefaultInstance() : eventFilter;
            }

            public EventFilter.Builder getFilterBuilder() {
                onChanged();
                return (EventFilter.Builder) getFilterFieldBuilder().c();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
            public EventFilterOrBuilder getFilterOrBuilder() {
                y4 y4Var = this.filterBuilder_;
                if (y4Var != null) {
                    return (EventFilterOrBuilder) y4Var.e();
                }
                EventFilter eventFilter = this.filter_;
                return eventFilter == null ? EventFilter.getDefaultInstance() : eventFilter;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
            public GenericExtension getGenExtension() {
                y4 y4Var = this.genExtensionBuilder_;
                int i2 = this.configExtensionCase_;
                if (y4Var == null) {
                    return i2 == 8 ? (GenericExtension) this.configExtension_ : GenericExtension.getDefaultInstance();
                }
                return i2 == 8 ? (GenericExtension) y4Var.d() : GenericExtension.getDefaultInstance();
            }

            public GenericExtension.Builder getGenExtensionBuilder() {
                return (GenericExtension.Builder) getGenExtensionFieldBuilder().c();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
            public GenericExtensionOrBuilder getGenExtensionOrBuilder() {
                y4 y4Var;
                int i2 = this.configExtensionCase_;
                if (i2 != 8 || (y4Var = this.genExtensionBuilder_) == null) {
                    return i2 == 8 ? (GenericExtension) this.configExtension_ : GenericExtension.getDefaultInstance();
                }
                return (GenericExtensionOrBuilder) y4Var.e();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
            public ImpExtension getImpExtension() {
                y4 y4Var = this.impExtensionBuilder_;
                int i2 = this.configExtensionCase_;
                if (y4Var == null) {
                    return i2 == 6 ? (ImpExtension) this.configExtension_ : ImpExtension.getDefaultInstance();
                }
                return i2 == 6 ? (ImpExtension) y4Var.d() : ImpExtension.getDefaultInstance();
            }

            public ImpExtension.Builder getImpExtensionBuilder() {
                return (ImpExtension.Builder) getImpExtensionFieldBuilder().c();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
            public ImpExtensionOrBuilder getImpExtensionOrBuilder() {
                y4 y4Var;
                int i2 = this.configExtensionCase_;
                if (i2 != 6 || (y4Var = this.impExtensionBuilder_) == null) {
                    return i2 == 6 ? (ImpExtension) this.configExtension_ : ImpExtension.getDefaultInstance();
                }
                return (ImpExtensionOrBuilder) y4Var.e();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
            public UInt32Value getInterval() {
                y4 y4Var = this.intervalBuilder_;
                if (y4Var != null) {
                    return (UInt32Value) y4Var.d();
                }
                UInt32Value uInt32Value = this.interval_;
                return uInt32Value == null ? UInt32Value.getDefaultInstance() : uInt32Value;
            }

            public UInt32Value.Builder getIntervalBuilder() {
                onChanged();
                return (UInt32Value.Builder) getIntervalFieldBuilder().c();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
            public bpa getIntervalOrBuilder() {
                y4 y4Var = this.intervalBuilder_;
                if (y4Var != null) {
                    return (bpa) y4Var.e();
                }
                UInt32Value uInt32Value = this.interval_;
                return uInt32Value == null ? UInt32Value.getDefaultInstance() : uInt32Value;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
            public StringValue getName() {
                y4 y4Var = this.nameBuilder_;
                if (y4Var != null) {
                    return (StringValue) y4Var.d();
                }
                StringValue stringValue = this.name_;
                return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
            }

            public StringValue.Builder getNameBuilder() {
                onChanged();
                return (StringValue.Builder) getNameFieldBuilder().c();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
            public xy9 getNameOrBuilder() {
                y4 y4Var = this.nameBuilder_;
                if (y4Var != null) {
                    return (xy9) y4Var.e();
                }
                StringValue stringValue = this.name_;
                return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
            public BoolValue getShouldReport() {
                y4 y4Var = this.shouldReportBuilder_;
                if (y4Var != null) {
                    return (BoolValue) y4Var.d();
                }
                BoolValue boolValue = this.shouldReport_;
                return boolValue == null ? BoolValue.getDefaultInstance() : boolValue;
            }

            public BoolValue.Builder getShouldReportBuilder() {
                onChanged();
                return (BoolValue.Builder) getShouldReportFieldBuilder().c();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
            public bq0 getShouldReportOrBuilder() {
                y4 y4Var = this.shouldReportBuilder_;
                if (y4Var != null) {
                    return (bq0) y4Var.e();
                }
                BoolValue boolValue = this.shouldReport_;
                return boolValue == null ? BoolValue.getDefaultInstance() : boolValue;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
            public StringValue getUrl() {
                y4 y4Var = this.urlBuilder_;
                if (y4Var != null) {
                    return (StringValue) y4Var.d();
                }
                StringValue stringValue = this.url_;
                return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
            }

            public StringValue.Builder getUrlBuilder() {
                onChanged();
                return (StringValue.Builder) getUrlFieldBuilder().c();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
            public xy9 getUrlOrBuilder() {
                y4 y4Var = this.urlBuilder_;
                if (y4Var != null) {
                    return (xy9) y4Var.e();
                }
                StringValue stringValue = this.url_;
                return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
            public boolean hasBatchSize() {
                return (this.batchSizeBuilder_ == null && this.batchSize_ == null) ? false : true;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
            public boolean hasFilter() {
                return (this.filterBuilder_ == null && this.filter_ == null) ? false : true;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
            public boolean hasGenExtension() {
                return this.configExtensionCase_ == 8;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
            public boolean hasImpExtension() {
                return this.configExtensionCase_ == 6;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
            public boolean hasInterval() {
                return (this.intervalBuilder_ == null && this.interval_ == null) ? false : true;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
            public boolean hasName() {
                return (this.nameBuilder_ == null && this.name_ == null) ? false : true;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
            public boolean hasShouldReport() {
                return (this.shouldReportBuilder_ == null && this.shouldReport_ == null) ? false : true;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ConfigurationOrBuilder
            public boolean hasUrl() {
                return (this.urlBuilder_ == null && this.url_ == null) ? false : true;
            }

            @Override // com.explorestack.protobuf.d3
            public t3 internalGetFieldAccessorTable() {
                t3 t3Var = SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Configuration_fieldAccessorTable;
                t3Var.c(Configuration.class, Builder.class);
                return t3Var;
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeBatchSize(UInt32Value uInt32Value) {
                y4 y4Var = this.batchSizeBuilder_;
                if (y4Var != null) {
                    y4Var.f(uInt32Value);
                    return this;
                }
                UInt32Value uInt32Value2 = this.batchSize_;
                if (uInt32Value2 != null) {
                    this.batchSize_ = UInt32Value.newBuilder(uInt32Value2).mergeFrom(uInt32Value).buildPartial();
                } else {
                    this.batchSize_ = uInt32Value;
                }
                onChanged();
                return this;
            }

            public Builder mergeFilter(EventFilter eventFilter) {
                y4 y4Var = this.filterBuilder_;
                if (y4Var != null) {
                    y4Var.f(eventFilter);
                    return this;
                }
                EventFilter eventFilter2 = this.filter_;
                if (eventFilter2 != null) {
                    this.filter_ = EventFilter.newBuilder(eventFilter2).mergeFrom(eventFilter).buildPartial();
                } else {
                    this.filter_ = eventFilter;
                }
                onChanged();
                return this;
            }

            public Builder mergeFrom(Configuration configuration) {
                if (configuration == Configuration.getDefaultInstance()) {
                    return this;
                }
                if (configuration.hasName()) {
                    mergeName(configuration.getName());
                }
                if (configuration.hasUrl()) {
                    mergeUrl(configuration.getUrl());
                }
                if (configuration.hasBatchSize()) {
                    mergeBatchSize(configuration.getBatchSize());
                }
                if (configuration.hasInterval()) {
                    mergeInterval(configuration.getInterval());
                }
                if (configuration.hasShouldReport()) {
                    mergeShouldReport(configuration.getShouldReport());
                }
                if (configuration.hasFilter()) {
                    mergeFilter(configuration.getFilter());
                }
                int i2 = AnonymousClass2.$SwitchMap$io$bidmachine$protobuf$sdk$Monitor$Configuration$ConfigExtensionCase[configuration.getConfigExtensionCase().ordinal()];
                if (i2 == 1) {
                    mergeImpExtension(configuration.getImpExtension());
                } else if (i2 == 2) {
                    mergeGenExtension(configuration.getGenExtension());
                }
                mergeUnknownFields(((GeneratedMessageV3) configuration).unknownFields);
                onChanged();
                return this;
            }

            public Builder mergeGenExtension(GenericExtension genericExtension) {
                y4 y4Var = this.genExtensionBuilder_;
                int i2 = this.configExtensionCase_;
                if (y4Var == null) {
                    if (i2 != 8 || this.configExtension_ == GenericExtension.getDefaultInstance()) {
                        this.configExtension_ = genericExtension;
                    } else {
                        this.configExtension_ = GenericExtension.newBuilder((GenericExtension) this.configExtension_).mergeFrom(genericExtension).buildPartial();
                    }
                    onChanged();
                } else {
                    if (i2 == 8) {
                        y4Var.f(genericExtension);
                    }
                    this.genExtensionBuilder_.h(genericExtension);
                }
                this.configExtensionCase_ = 8;
                return this;
            }

            public Builder mergeImpExtension(ImpExtension impExtension) {
                y4 y4Var = this.impExtensionBuilder_;
                int i2 = this.configExtensionCase_;
                if (y4Var == null) {
                    if (i2 != 6 || this.configExtension_ == ImpExtension.getDefaultInstance()) {
                        this.configExtension_ = impExtension;
                    } else {
                        this.configExtension_ = ImpExtension.newBuilder((ImpExtension) this.configExtension_).mergeFrom(impExtension).buildPartial();
                    }
                    onChanged();
                } else {
                    if (i2 == 6) {
                        y4Var.f(impExtension);
                    }
                    this.impExtensionBuilder_.h(impExtension);
                }
                this.configExtensionCase_ = 6;
                return this;
            }

            public Builder mergeInterval(UInt32Value uInt32Value) {
                y4 y4Var = this.intervalBuilder_;
                if (y4Var != null) {
                    y4Var.f(uInt32Value);
                    return this;
                }
                UInt32Value uInt32Value2 = this.interval_;
                if (uInt32Value2 != null) {
                    this.interval_ = UInt32Value.newBuilder(uInt32Value2).mergeFrom(uInt32Value).buildPartial();
                } else {
                    this.interval_ = uInt32Value;
                }
                onChanged();
                return this;
            }

            public Builder mergeName(StringValue stringValue) {
                y4 y4Var = this.nameBuilder_;
                if (y4Var != null) {
                    y4Var.f(stringValue);
                    return this;
                }
                StringValue stringValue2 = this.name_;
                if (stringValue2 != null) {
                    this.name_ = do3.c(stringValue2, stringValue);
                } else {
                    this.name_ = stringValue;
                }
                onChanged();
                return this;
            }

            public Builder mergeShouldReport(BoolValue boolValue) {
                y4 y4Var = this.shouldReportBuilder_;
                if (y4Var != null) {
                    y4Var.f(boolValue);
                    return this;
                }
                BoolValue boolValue2 = this.shouldReport_;
                if (boolValue2 != null) {
                    this.shouldReport_ = BoolValue.newBuilder(boolValue2).mergeFrom(boolValue).buildPartial();
                } else {
                    this.shouldReport_ = boolValue;
                }
                onChanged();
                return this;
            }

            @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
            public final Builder mergeUnknownFields(k5 k5Var) {
                return (Builder) super.mergeUnknownFields(k5Var);
            }

            public Builder mergeUrl(StringValue stringValue) {
                y4 y4Var = this.urlBuilder_;
                if (y4Var != null) {
                    y4Var.f(stringValue);
                    return this;
                }
                StringValue stringValue2 = this.url_;
                if (stringValue2 != null) {
                    this.url_ = do3.c(stringValue2, stringValue);
                } else {
                    this.url_ = stringValue;
                }
                onChanged();
                return this;
            }

            public Builder setBatchSize(UInt32Value.Builder builder) {
                y4 y4Var = this.batchSizeBuilder_;
                if (y4Var != null) {
                    y4Var.h(builder.build());
                    return this;
                }
                this.batchSize_ = builder.build();
                onChanged();
                return this;
            }

            public Builder setFilter(EventFilter.Builder builder) {
                y4 y4Var = this.filterBuilder_;
                if (y4Var != null) {
                    y4Var.h(builder.build());
                    return this;
                }
                this.filter_ = builder.build();
                onChanged();
                return this;
            }

            public Builder setGenExtension(GenericExtension.Builder builder) {
                y4 y4Var = this.genExtensionBuilder_;
                if (y4Var == null) {
                    this.configExtension_ = builder.build();
                    onChanged();
                } else {
                    y4Var.h(builder.build());
                }
                this.configExtensionCase_ = 8;
                return this;
            }

            public Builder setImpExtension(ImpExtension.Builder builder) {
                y4 y4Var = this.impExtensionBuilder_;
                if (y4Var == null) {
                    this.configExtension_ = builder.build();
                    onChanged();
                } else {
                    y4Var.h(builder.build());
                }
                this.configExtensionCase_ = 6;
                return this;
            }

            public Builder setInterval(UInt32Value.Builder builder) {
                y4 y4Var = this.intervalBuilder_;
                if (y4Var != null) {
                    y4Var.h(builder.build());
                    return this;
                }
                this.interval_ = builder.build();
                onChanged();
                return this;
            }

            public Builder setName(StringValue.Builder builder) {
                y4 y4Var = this.nameBuilder_;
                if (y4Var != null) {
                    y4Var.h(builder.build());
                    return this;
                }
                this.name_ = builder.build();
                onChanged();
                return this;
            }

            public Builder setShouldReport(BoolValue.Builder builder) {
                y4 y4Var = this.shouldReportBuilder_;
                if (y4Var != null) {
                    y4Var.h(builder.build());
                    return this;
                }
                this.shouldReport_ = builder.build();
                onChanged();
                return this;
            }

            public Builder setUrl(StringValue.Builder builder) {
                y4 y4Var = this.urlBuilder_;
                if (y4Var != null) {
                    y4Var.h(builder.build());
                    return this;
                }
                this.url_ = builder.build();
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
            public Configuration mo387getDefaultInstanceForType() {
                return Configuration.getDefaultInstance();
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
                this.configExtensionCase_ = 0;
                maybeForceBuilderInitialization();
            }

            public Builder setBatchSize(UInt32Value uInt32Value) {
                y4 y4Var = this.batchSizeBuilder_;
                if (y4Var == null) {
                    uInt32Value.getClass();
                    this.batchSize_ = uInt32Value;
                    onChanged();
                    return this;
                }
                y4Var.h(uInt32Value);
                return this;
            }

            public Builder setFilter(EventFilter eventFilter) {
                y4 y4Var = this.filterBuilder_;
                if (y4Var == null) {
                    eventFilter.getClass();
                    this.filter_ = eventFilter;
                    onChanged();
                    return this;
                }
                y4Var.h(eventFilter);
                return this;
            }

            public Builder setInterval(UInt32Value uInt32Value) {
                y4 y4Var = this.intervalBuilder_;
                if (y4Var == null) {
                    uInt32Value.getClass();
                    this.interval_ = uInt32Value;
                    onChanged();
                    return this;
                }
                y4Var.h(uInt32Value);
                return this;
            }

            public Builder setName(StringValue stringValue) {
                y4 y4Var = this.nameBuilder_;
                if (y4Var == null) {
                    stringValue.getClass();
                    this.name_ = stringValue;
                    onChanged();
                    return this;
                }
                y4Var.h(stringValue);
                return this;
            }

            public Builder setShouldReport(BoolValue boolValue) {
                y4 y4Var = this.shouldReportBuilder_;
                if (y4Var == null) {
                    boolValue.getClass();
                    this.shouldReport_ = boolValue;
                    onChanged();
                    return this;
                }
                y4Var.h(boolValue);
                return this;
            }

            public Builder setUrl(StringValue stringValue) {
                y4 y4Var = this.urlBuilder_;
                if (y4Var == null) {
                    stringValue.getClass();
                    this.url_ = stringValue;
                    onChanged();
                    return this;
                }
                y4Var.h(stringValue);
                return this;
            }

            public Builder setImpExtension(ImpExtension impExtension) {
                y4 y4Var = this.impExtensionBuilder_;
                if (y4Var == null) {
                    impExtension.getClass();
                    this.configExtension_ = impExtension;
                    onChanged();
                } else {
                    y4Var.h(impExtension);
                }
                this.configExtensionCase_ = 6;
                return this;
            }

            public Builder setGenExtension(GenericExtension genericExtension) {
                y4 y4Var = this.genExtensionBuilder_;
                if (y4Var == null) {
                    genericExtension.getClass();
                    this.configExtension_ = genericExtension;
                    onChanged();
                } else {
                    y4Var.h(genericExtension);
                }
                this.configExtensionCase_ = 8;
                return this;
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof Configuration) {
                    return mergeFrom((Configuration) message);
                }
                super.mergeFrom(message);
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0023  */
            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
                Configuration configuration = null;
                try {
                    try {
                        Configuration configuration2 = (Configuration) Configuration.PARSER.parsePartialFrom(jVar, a2Var);
                        if (configuration2 != null) {
                            mergeFrom(configuration2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        Configuration configuration3 = (Configuration) e.getUnfinishedMessage();
                        try {
                            throw e.unwrapIOException();
                        } catch (Throwable th) {
                            th = th;
                            configuration = configuration3;
                            if (configuration != null) {
                                mergeFrom(configuration);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (configuration != null) {
                        mergeFrom(configuration);
                    }
                    throw th;
                }
            }
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        public Configuration mo387getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public enum ConfigExtensionCase implements u35 {
            IMP_EXTENSION(6),
            GEN_EXTENSION(8),
            CONFIGEXTENSION_NOT_SET(0);

            private final int value;

            ConfigExtensionCase(int i2) {
                this.value = i2;
            }

            public static ConfigExtensionCase forNumber(int i2) {
                if (i2 == 0) {
                    return CONFIGEXTENSION_NOT_SET;
                }
                if (i2 == 6) {
                    return IMP_EXTENSION;
                }
                if (i2 != 8) {
                    return null;
                }
                return GEN_EXTENSION;
            }

            @Override // defpackage.u35
            public int getNumber() {
                return this.value;
            }

            @Deprecated
            public static ConfigExtensionCase valueOf(int i2) {
                return forNumber(i2);
            }
        }

        public static Configuration parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (Configuration) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
        }

        public static Configuration parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
            return (Configuration) PARSER.parseFrom(byteBuffer, a2Var);
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Configuration parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Configuration) PARSER.parseFrom(byteString);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Configuration parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
            return (Configuration) PARSER.parseFrom(byteString, a2Var);
        }

        public static Configuration parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Configuration) PARSER.parseFrom(bArr);
        }

        public static Configuration parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
            return (Configuration) PARSER.parseFrom(bArr, a2Var);
        }

        public static Configuration parseFrom(InputStream inputStream) throws IOException {
            return (Configuration) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Configuration parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (Configuration) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
        }

        public static Configuration parseFrom(j jVar) throws IOException {
            return (Configuration) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
        }

        public static Configuration parseFrom(j jVar, a2 a2Var) throws IOException {
            return (Configuration) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
        }

        private Configuration(d3 d3Var) {
            super(d3Var);
            this.configExtensionCase_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        private Configuration() {
            this.configExtensionCase_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class All extends GeneratedMessageV3 implements AllOrBuilder {
        public static final int ITEMS_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private List<FilterExpression> items_;
        private byte memoizedIsInitialized;
        private static final All DEFAULT_INSTANCE = new All();
        private static final il7 PARSER = new g2() { // from class: io.bidmachine.protobuf.sdk.Monitor.All.1
            @Override // defpackage.il7
            public All parsePartialFrom(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
                return new All(jVar, a2Var);
            }
        };

        private All(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
            this();
            a2Var.getClass();
            i5 i5VarB = k5.b();
            boolean z = false;
            boolean z2 = false;
            while (!z) {
                try {
                    try {
                        try {
                            int iF = jVar.F();
                            if (iF != 0) {
                                if (iF == 10) {
                                    if (!z2) {
                                        this.items_ = new ArrayList();
                                        z2 = true;
                                    }
                                    this.items_.add((FilterExpression) jVar.v(FilterExpression.parser(), a2Var));
                                } else if (!parseUnknownField(jVar, i5VarB, a2Var, iF)) {
                                }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw e.setUnfinishedMessage(this);
                        }
                    } catch (IOException e2) {
                        throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                    }
                } catch (Throwable th) {
                    if (z2) {
                        this.items_ = Collections.unmodifiableList(this.items_);
                    }
                    this.unknownFields = i5VarB.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if (z2) {
                this.items_ = Collections.unmodifiableList(this.items_);
            }
            this.unknownFields = i5VarB.build();
            makeExtensionsImmutable();
        }

        public static All getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_All_descriptor;
        }

        public static Builder newBuilder(All all) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(all);
        }

        public static All parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (All) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static All parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (All) PARSER.parseFrom(byteBuffer);
        }

        public static il7 parser() {
            return PARSER;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof All)) {
                return super.equals(obj);
            }
            All all = (All) obj;
            return getItemsList().equals(all.getItemsList()) && this.unknownFields.equals(all.unknownFields);
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.AllOrBuilder
        public FilterExpression getItems(int i2) {
            return this.items_.get(i2);
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.AllOrBuilder
        public int getItemsCount() {
            return this.items_.size();
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.AllOrBuilder
        public List<FilterExpression> getItemsList() {
            return this.items_;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.AllOrBuilder
        public FilterExpressionOrBuilder getItemsOrBuilder(int i2) {
            return this.items_.get(i2);
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.AllOrBuilder
        public List<? extends FilterExpressionOrBuilder> getItemsOrBuilderList() {
            return this.items_;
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
            int iO = 0;
            for (int i3 = 0; i3 < this.items_.size(); i3++) {
                iO += n.o(1, this.items_.get(i3));
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iO;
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
            int iHashCode = getDescriptor().hashCode() + 779;
            if (getItemsCount() > 0) {
                iHashCode = k5c.b(iHashCode, 37, 1, 53) + getItemsList().hashCode();
            }
            int iHashCode2 = this.unknownFields.a.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public t3 internalGetFieldAccessorTable() {
            t3 t3Var = SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_All_fieldAccessorTable;
            t3Var.c(All.class, Builder.class);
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
            return new All();
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public void writeTo(n nVar) throws IOException {
            for (int i2 = 0; i2 < this.items_.size(); i2++) {
                nVar.N(1, this.items_.get(i2));
            }
            this.unknownFields.writeTo(nVar);
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class Builder extends d3 implements AllOrBuilder {
            private int bitField0_;
            private t4 itemsBuilder_;
            private List<FilterExpression> items_;

            private Builder() {
                super(null);
                this.items_ = Collections.EMPTY_LIST;
                maybeForceBuilderInitialization();
            }

            private void ensureItemsIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.items_ = new ArrayList(this.items_);
                    this.bitField0_ |= 1;
                }
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_All_descriptor;
            }

            private t4 getItemsFieldBuilder() {
                if (this.itemsBuilder_ == null) {
                    this.itemsBuilder_ = new t4(this.items_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    this.items_ = null;
                }
                return this.itemsBuilder_;
            }

            private void maybeForceBuilderInitialization() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    getItemsFieldBuilder();
                }
            }

            public Builder addAllItems(Iterable<? extends FilterExpression> iterable) {
                t4 t4Var = this.itemsBuilder_;
                if (t4Var != null) {
                    t4Var.a(iterable);
                    return this;
                }
                ensureItemsIsMutable();
                a.addAll((Iterable) iterable, (List) this.items_);
                onChanged();
                return this;
            }

            public Builder addItems(FilterExpression.Builder builder) {
                t4 t4Var = this.itemsBuilder_;
                if (t4Var != null) {
                    t4Var.e(builder.build());
                    return this;
                }
                ensureItemsIsMutable();
                this.items_.add(builder.build());
                onChanged();
                return this;
            }

            public FilterExpression.Builder addItemsBuilder() {
                return (FilterExpression.Builder) getItemsFieldBuilder().c(FilterExpression.getDefaultInstance());
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public All build() {
                All allBuildPartial = buildPartial();
                if (allBuildPartial.isInitialized()) {
                    return allBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) allBuildPartial);
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public All buildPartial() {
                All all = new All(this);
                int i2 = this.bitField0_;
                t4 t4Var = this.itemsBuilder_;
                if (t4Var == null) {
                    if ((i2 & 1) != 0) {
                        this.items_ = Collections.unmodifiableList(this.items_);
                        this.bitField0_ &= -2;
                    }
                    all.items_ = this.items_;
                } else {
                    all.items_ = t4Var.f();
                }
                onBuilt();
                return all;
            }

            @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Builder clear() {
                super.clear();
                t4 t4Var = this.itemsBuilder_;
                if (t4Var != null) {
                    t4Var.g();
                    return this;
                }
                this.items_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
                return this;
            }

            public Builder clearItems() {
                t4 t4Var = this.itemsBuilder_;
                if (t4Var != null) {
                    t4Var.g();
                    return this;
                }
                this.items_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clone */
            public Builder mo379clone() {
                return (Builder) super.mo379clone();
            }

            @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_All_descriptor;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.AllOrBuilder
            public FilterExpression getItems(int i2) {
                t4 t4Var = this.itemsBuilder_;
                return t4Var == null ? this.items_.get(i2) : (FilterExpression) t4Var.l(i2, false);
            }

            public FilterExpression.Builder getItemsBuilder(int i2) {
                return (FilterExpression.Builder) getItemsFieldBuilder().j(i2);
            }

            public List<FilterExpression.Builder> getItemsBuilderList() {
                return getItemsFieldBuilder().k();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.AllOrBuilder
            public int getItemsCount() {
                t4 t4Var = this.itemsBuilder_;
                return t4Var == null ? this.items_.size() : t4Var.b.size();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.AllOrBuilder
            public List<FilterExpression> getItemsList() {
                t4 t4Var = this.itemsBuilder_;
                return t4Var == null ? Collections.unmodifiableList(this.items_) : t4Var.m();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.AllOrBuilder
            public FilterExpressionOrBuilder getItemsOrBuilder(int i2) {
                t4 t4Var = this.itemsBuilder_;
                return t4Var == null ? this.items_.get(i2) : (FilterExpressionOrBuilder) t4Var.n(i2);
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.AllOrBuilder
            public List<? extends FilterExpressionOrBuilder> getItemsOrBuilderList() {
                t4 t4Var = this.itemsBuilder_;
                return t4Var != null ? t4Var.o() : Collections.unmodifiableList(this.items_);
            }

            @Override // com.explorestack.protobuf.d3
            public t3 internalGetFieldAccessorTable() {
                t3 t3Var = SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_All_fieldAccessorTable;
                t3Var.c(All.class, Builder.class);
                return t3Var;
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeFrom(All all) {
                if (all == All.getDefaultInstance()) {
                    return this;
                }
                if (this.itemsBuilder_ == null) {
                    if (!all.items_.isEmpty()) {
                        if (this.items_.isEmpty()) {
                            this.items_ = all.items_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureItemsIsMutable();
                            this.items_.addAll(all.items_);
                        }
                        onChanged();
                    }
                } else if (!all.items_.isEmpty()) {
                    boolean zIsEmpty = this.itemsBuilder_.b.isEmpty();
                    t4 t4Var = this.itemsBuilder_;
                    if (zIsEmpty) {
                        t4Var.a = null;
                        this.itemsBuilder_ = null;
                        this.items_ = all.items_;
                        this.bitField0_ &= -2;
                        this.itemsBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getItemsFieldBuilder() : null;
                    } else {
                        t4Var.a(all.items_);
                    }
                }
                mergeUnknownFields(((GeneratedMessageV3) all).unknownFields);
                onChanged();
                return this;
            }

            @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
            public final Builder mergeUnknownFields(k5 k5Var) {
                return (Builder) super.mergeUnknownFields(k5Var);
            }

            public Builder removeItems(int i2) {
                t4 t4Var = this.itemsBuilder_;
                if (t4Var != null) {
                    t4Var.r(i2);
                    return this;
                }
                ensureItemsIsMutable();
                this.items_.remove(i2);
                onChanged();
                return this;
            }

            public Builder setItems(int i2, FilterExpression.Builder builder) {
                t4 t4Var = this.itemsBuilder_;
                if (t4Var != null) {
                    t4Var.s(i2, builder.build());
                    return this;
                }
                ensureItemsIsMutable();
                this.items_.set(i2, builder.build());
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
            public All mo387getDefaultInstanceForType() {
                return All.getDefaultInstance();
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
                this.items_ = Collections.EMPTY_LIST;
                maybeForceBuilderInitialization();
            }

            public FilterExpression.Builder addItemsBuilder(int i2) {
                return (FilterExpression.Builder) getItemsFieldBuilder().b(i2, FilterExpression.getDefaultInstance());
            }

            public Builder addItems(int i2, FilterExpression filterExpression) {
                t4 t4Var = this.itemsBuilder_;
                if (t4Var == null) {
                    filterExpression.getClass();
                    ensureItemsIsMutable();
                    this.items_.add(i2, filterExpression);
                    onChanged();
                    return this;
                }
                t4Var.d(i2, filterExpression);
                return this;
            }

            public Builder setItems(int i2, FilterExpression filterExpression) {
                t4 t4Var = this.itemsBuilder_;
                if (t4Var == null) {
                    filterExpression.getClass();
                    ensureItemsIsMutable();
                    this.items_.set(i2, filterExpression);
                    onChanged();
                    return this;
                }
                t4Var.s(i2, filterExpression);
                return this;
            }

            public Builder addItems(FilterExpression filterExpression) {
                t4 t4Var = this.itemsBuilder_;
                if (t4Var == null) {
                    filterExpression.getClass();
                    ensureItemsIsMutable();
                    this.items_.add(filterExpression);
                    onChanged();
                    return this;
                }
                t4Var.e(filterExpression);
                return this;
            }

            public Builder addItems(int i2, FilterExpression.Builder builder) {
                t4 t4Var = this.itemsBuilder_;
                if (t4Var == null) {
                    ensureItemsIsMutable();
                    this.items_.add(i2, builder.build());
                    onChanged();
                    return this;
                }
                t4Var.d(i2, builder.build());
                return this;
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof All) {
                    return mergeFrom((All) message);
                }
                super.mergeFrom(message);
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0023  */
            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
                All all = null;
                try {
                    try {
                        All all2 = (All) All.PARSER.parsePartialFrom(jVar, a2Var);
                        if (all2 != null) {
                            mergeFrom(all2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        All all3 = (All) e.getUnfinishedMessage();
                        try {
                            throw e.unwrapIOException();
                        } catch (Throwable th) {
                            th = th;
                            all = all3;
                            if (all != null) {
                                mergeFrom(all);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (all != null) {
                        mergeFrom(all);
                    }
                    throw th;
                }
            }
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        public All mo387getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        public static All parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (All) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
        }

        public static All parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
            return (All) PARSER.parseFrom(byteBuffer, a2Var);
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static All parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (All) PARSER.parseFrom(byteString);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static All parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
            return (All) PARSER.parseFrom(byteString, a2Var);
        }

        public static All parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (All) PARSER.parseFrom(bArr);
        }

        public static All parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
            return (All) PARSER.parseFrom(bArr, a2Var);
        }

        public static All parseFrom(InputStream inputStream) throws IOException {
            return (All) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static All parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (All) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
        }

        public static All parseFrom(j jVar) throws IOException {
            return (All) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
        }

        public static All parseFrom(j jVar, a2 a2Var) throws IOException {
            return (All) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
        }

        private All(d3 d3Var) {
            super(d3Var);
            this.memoizedIsInitialized = (byte) -1;
        }

        private All() {
            this.memoizedIsInitialized = (byte) -1;
            this.items_ = Collections.EMPTY_LIST;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Any extends GeneratedMessageV3 implements AnyOrBuilder {
        public static final int ITEMS_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private List<FilterExpression> items_;
        private byte memoizedIsInitialized;
        private static final Any DEFAULT_INSTANCE = new Any();
        private static final il7 PARSER = new g2() { // from class: io.bidmachine.protobuf.sdk.Monitor.Any.1
            @Override // defpackage.il7
            public Any parsePartialFrom(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
                return new Any(jVar, a2Var);
            }
        };

        private Any(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
            this();
            a2Var.getClass();
            i5 i5VarB = k5.b();
            boolean z = false;
            boolean z2 = false;
            while (!z) {
                try {
                    try {
                        try {
                            int iF = jVar.F();
                            if (iF != 0) {
                                if (iF == 10) {
                                    if (!z2) {
                                        this.items_ = new ArrayList();
                                        z2 = true;
                                    }
                                    this.items_.add((FilterExpression) jVar.v(FilterExpression.parser(), a2Var));
                                } else if (!parseUnknownField(jVar, i5VarB, a2Var, iF)) {
                                }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw e.setUnfinishedMessage(this);
                        }
                    } catch (IOException e2) {
                        throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                    }
                } catch (Throwable th) {
                    if (z2) {
                        this.items_ = Collections.unmodifiableList(this.items_);
                    }
                    this.unknownFields = i5VarB.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if (z2) {
                this.items_ = Collections.unmodifiableList(this.items_);
            }
            this.unknownFields = i5VarB.build();
            makeExtensionsImmutable();
        }

        public static Any getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Any_descriptor;
        }

        public static Builder newBuilder(Any any) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(any);
        }

        public static Any parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Any) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Any parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Any) PARSER.parseFrom(byteBuffer);
        }

        public static il7 parser() {
            return PARSER;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Any)) {
                return super.equals(obj);
            }
            Any any = (Any) obj;
            return getItemsList().equals(any.getItemsList()) && this.unknownFields.equals(any.unknownFields);
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.AnyOrBuilder
        public FilterExpression getItems(int i2) {
            return this.items_.get(i2);
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.AnyOrBuilder
        public int getItemsCount() {
            return this.items_.size();
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.AnyOrBuilder
        public List<FilterExpression> getItemsList() {
            return this.items_;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.AnyOrBuilder
        public FilterExpressionOrBuilder getItemsOrBuilder(int i2) {
            return this.items_.get(i2);
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.AnyOrBuilder
        public List<? extends FilterExpressionOrBuilder> getItemsOrBuilderList() {
            return this.items_;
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
            int iO = 0;
            for (int i3 = 0; i3 < this.items_.size(); i3++) {
                iO += n.o(1, this.items_.get(i3));
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iO;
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
            int iHashCode = getDescriptor().hashCode() + 779;
            if (getItemsCount() > 0) {
                iHashCode = k5c.b(iHashCode, 37, 1, 53) + getItemsList().hashCode();
            }
            int iHashCode2 = this.unknownFields.a.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public t3 internalGetFieldAccessorTable() {
            t3 t3Var = SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Any_fieldAccessorTable;
            t3Var.c(Any.class, Builder.class);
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
            return new Any();
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public void writeTo(n nVar) throws IOException {
            for (int i2 = 0; i2 < this.items_.size(); i2++) {
                nVar.N(1, this.items_.get(i2));
            }
            this.unknownFields.writeTo(nVar);
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class Builder extends d3 implements AnyOrBuilder {
            private int bitField0_;
            private t4 itemsBuilder_;
            private List<FilterExpression> items_;

            private Builder() {
                super(null);
                this.items_ = Collections.EMPTY_LIST;
                maybeForceBuilderInitialization();
            }

            private void ensureItemsIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.items_ = new ArrayList(this.items_);
                    this.bitField0_ |= 1;
                }
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Any_descriptor;
            }

            private t4 getItemsFieldBuilder() {
                if (this.itemsBuilder_ == null) {
                    this.itemsBuilder_ = new t4(this.items_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    this.items_ = null;
                }
                return this.itemsBuilder_;
            }

            private void maybeForceBuilderInitialization() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    getItemsFieldBuilder();
                }
            }

            public Builder addAllItems(Iterable<? extends FilterExpression> iterable) {
                t4 t4Var = this.itemsBuilder_;
                if (t4Var != null) {
                    t4Var.a(iterable);
                    return this;
                }
                ensureItemsIsMutable();
                a.addAll((Iterable) iterable, (List) this.items_);
                onChanged();
                return this;
            }

            public Builder addItems(FilterExpression.Builder builder) {
                t4 t4Var = this.itemsBuilder_;
                if (t4Var != null) {
                    t4Var.e(builder.build());
                    return this;
                }
                ensureItemsIsMutable();
                this.items_.add(builder.build());
                onChanged();
                return this;
            }

            public FilterExpression.Builder addItemsBuilder() {
                return (FilterExpression.Builder) getItemsFieldBuilder().c(FilterExpression.getDefaultInstance());
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Any build() {
                Any anyBuildPartial = buildPartial();
                if (anyBuildPartial.isInitialized()) {
                    return anyBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) anyBuildPartial);
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Any buildPartial() {
                Any any = new Any(this);
                int i2 = this.bitField0_;
                t4 t4Var = this.itemsBuilder_;
                if (t4Var == null) {
                    if ((i2 & 1) != 0) {
                        this.items_ = Collections.unmodifiableList(this.items_);
                        this.bitField0_ &= -2;
                    }
                    any.items_ = this.items_;
                } else {
                    any.items_ = t4Var.f();
                }
                onBuilt();
                return any;
            }

            @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Builder clear() {
                super.clear();
                t4 t4Var = this.itemsBuilder_;
                if (t4Var != null) {
                    t4Var.g();
                    return this;
                }
                this.items_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
                return this;
            }

            public Builder clearItems() {
                t4 t4Var = this.itemsBuilder_;
                if (t4Var != null) {
                    t4Var.g();
                    return this;
                }
                this.items_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clone */
            public Builder mo379clone() {
                return (Builder) super.mo379clone();
            }

            @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Any_descriptor;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.AnyOrBuilder
            public FilterExpression getItems(int i2) {
                t4 t4Var = this.itemsBuilder_;
                return t4Var == null ? this.items_.get(i2) : (FilterExpression) t4Var.l(i2, false);
            }

            public FilterExpression.Builder getItemsBuilder(int i2) {
                return (FilterExpression.Builder) getItemsFieldBuilder().j(i2);
            }

            public List<FilterExpression.Builder> getItemsBuilderList() {
                return getItemsFieldBuilder().k();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.AnyOrBuilder
            public int getItemsCount() {
                t4 t4Var = this.itemsBuilder_;
                return t4Var == null ? this.items_.size() : t4Var.b.size();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.AnyOrBuilder
            public List<FilterExpression> getItemsList() {
                t4 t4Var = this.itemsBuilder_;
                return t4Var == null ? Collections.unmodifiableList(this.items_) : t4Var.m();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.AnyOrBuilder
            public FilterExpressionOrBuilder getItemsOrBuilder(int i2) {
                t4 t4Var = this.itemsBuilder_;
                return t4Var == null ? this.items_.get(i2) : (FilterExpressionOrBuilder) t4Var.n(i2);
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.AnyOrBuilder
            public List<? extends FilterExpressionOrBuilder> getItemsOrBuilderList() {
                t4 t4Var = this.itemsBuilder_;
                return t4Var != null ? t4Var.o() : Collections.unmodifiableList(this.items_);
            }

            @Override // com.explorestack.protobuf.d3
            public t3 internalGetFieldAccessorTable() {
                t3 t3Var = SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Any_fieldAccessorTable;
                t3Var.c(Any.class, Builder.class);
                return t3Var;
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeFrom(Any any) {
                if (any == Any.getDefaultInstance()) {
                    return this;
                }
                if (this.itemsBuilder_ == null) {
                    if (!any.items_.isEmpty()) {
                        if (this.items_.isEmpty()) {
                            this.items_ = any.items_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureItemsIsMutable();
                            this.items_.addAll(any.items_);
                        }
                        onChanged();
                    }
                } else if (!any.items_.isEmpty()) {
                    boolean zIsEmpty = this.itemsBuilder_.b.isEmpty();
                    t4 t4Var = this.itemsBuilder_;
                    if (zIsEmpty) {
                        t4Var.a = null;
                        this.itemsBuilder_ = null;
                        this.items_ = any.items_;
                        this.bitField0_ &= -2;
                        this.itemsBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getItemsFieldBuilder() : null;
                    } else {
                        t4Var.a(any.items_);
                    }
                }
                mergeUnknownFields(((GeneratedMessageV3) any).unknownFields);
                onChanged();
                return this;
            }

            @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
            public final Builder mergeUnknownFields(k5 k5Var) {
                return (Builder) super.mergeUnknownFields(k5Var);
            }

            public Builder removeItems(int i2) {
                t4 t4Var = this.itemsBuilder_;
                if (t4Var != null) {
                    t4Var.r(i2);
                    return this;
                }
                ensureItemsIsMutable();
                this.items_.remove(i2);
                onChanged();
                return this;
            }

            public Builder setItems(int i2, FilterExpression.Builder builder) {
                t4 t4Var = this.itemsBuilder_;
                if (t4Var != null) {
                    t4Var.s(i2, builder.build());
                    return this;
                }
                ensureItemsIsMutable();
                this.items_.set(i2, builder.build());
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
            public Any mo387getDefaultInstanceForType() {
                return Any.getDefaultInstance();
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
                this.items_ = Collections.EMPTY_LIST;
                maybeForceBuilderInitialization();
            }

            public FilterExpression.Builder addItemsBuilder(int i2) {
                return (FilterExpression.Builder) getItemsFieldBuilder().b(i2, FilterExpression.getDefaultInstance());
            }

            public Builder addItems(int i2, FilterExpression filterExpression) {
                t4 t4Var = this.itemsBuilder_;
                if (t4Var == null) {
                    filterExpression.getClass();
                    ensureItemsIsMutable();
                    this.items_.add(i2, filterExpression);
                    onChanged();
                    return this;
                }
                t4Var.d(i2, filterExpression);
                return this;
            }

            public Builder setItems(int i2, FilterExpression filterExpression) {
                t4 t4Var = this.itemsBuilder_;
                if (t4Var == null) {
                    filterExpression.getClass();
                    ensureItemsIsMutable();
                    this.items_.set(i2, filterExpression);
                    onChanged();
                    return this;
                }
                t4Var.s(i2, filterExpression);
                return this;
            }

            public Builder addItems(FilterExpression filterExpression) {
                t4 t4Var = this.itemsBuilder_;
                if (t4Var == null) {
                    filterExpression.getClass();
                    ensureItemsIsMutable();
                    this.items_.add(filterExpression);
                    onChanged();
                    return this;
                }
                t4Var.e(filterExpression);
                return this;
            }

            public Builder addItems(int i2, FilterExpression.Builder builder) {
                t4 t4Var = this.itemsBuilder_;
                if (t4Var == null) {
                    ensureItemsIsMutable();
                    this.items_.add(i2, builder.build());
                    onChanged();
                    return this;
                }
                t4Var.d(i2, builder.build());
                return this;
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof Any) {
                    return mergeFrom((Any) message);
                }
                super.mergeFrom(message);
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0023  */
            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
                Any any = null;
                try {
                    try {
                        Any any2 = (Any) Any.PARSER.parsePartialFrom(jVar, a2Var);
                        if (any2 != null) {
                            mergeFrom(any2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        Any any3 = (Any) e.getUnfinishedMessage();
                        try {
                            throw e.unwrapIOException();
                        } catch (Throwable th) {
                            th = th;
                            any = any3;
                            if (any != null) {
                                mergeFrom(any);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (any != null) {
                        mergeFrom(any);
                    }
                    throw th;
                }
            }
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        public Any mo387getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        public static Any parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (Any) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
        }

        public static Any parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
            return (Any) PARSER.parseFrom(byteBuffer, a2Var);
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Any parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Any) PARSER.parseFrom(byteString);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Any parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
            return (Any) PARSER.parseFrom(byteString, a2Var);
        }

        public static Any parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Any) PARSER.parseFrom(bArr);
        }

        public static Any parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
            return (Any) PARSER.parseFrom(bArr, a2Var);
        }

        public static Any parseFrom(InputStream inputStream) throws IOException {
            return (Any) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Any parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (Any) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
        }

        public static Any parseFrom(j jVar) throws IOException {
            return (Any) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
        }

        public static Any parseFrom(j jVar, a2 a2Var) throws IOException {
            return (Any) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
        }

        private Any(d3 d3Var) {
            super(d3Var);
            this.memoizedIsInitialized = (byte) -1;
        }

        private Any() {
            this.memoizedIsInitialized = (byte) -1;
            this.items_ = Collections.EMPTY_LIST;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class EventFilter extends GeneratedMessageV3 implements EventFilterOrBuilder {
        public static final int EXPR_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private FilterExpression expr_;
        private byte memoizedIsInitialized;
        private static final EventFilter DEFAULT_INSTANCE = new EventFilter();
        private static final il7 PARSER = new g2() { // from class: io.bidmachine.protobuf.sdk.Monitor.EventFilter.1
            @Override // defpackage.il7
            public EventFilter parsePartialFrom(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
                return new EventFilter(jVar, a2Var);
            }
        };

        private EventFilter(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
            this();
            a2Var.getClass();
            i5 i5VarB = k5.b();
            boolean z = false;
            while (!z) {
                try {
                    try {
                        try {
                            int iF = jVar.F();
                            if (iF != 0) {
                                if (iF == 10) {
                                    FilterExpression filterExpression = this.expr_;
                                    FilterExpression.Builder builder = filterExpression != null ? filterExpression.toBuilder() : null;
                                    FilterExpression filterExpression2 = (FilterExpression) jVar.v(FilterExpression.parser(), a2Var);
                                    this.expr_ = filterExpression2;
                                    if (builder != null) {
                                        builder.mergeFrom(filterExpression2);
                                        this.expr_ = builder.buildPartial();
                                    }
                                } else if (!parseUnknownField(jVar, i5VarB, a2Var, iF)) {
                                }
                            }
                            z = true;
                        } catch (IOException e) {
                            throw new InvalidProtocolBufferException(e).setUnfinishedMessage(this);
                        }
                    } catch (InvalidProtocolBufferException e2) {
                        throw e2.setUnfinishedMessage(this);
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

        public static EventFilter getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_EventFilter_descriptor;
        }

        public static Builder newBuilder(EventFilter eventFilter) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(eventFilter);
        }

        public static EventFilter parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (EventFilter) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static EventFilter parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (EventFilter) PARSER.parseFrom(byteBuffer);
        }

        public static il7 parser() {
            return PARSER;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof EventFilter)) {
                return super.equals(obj);
            }
            EventFilter eventFilter = (EventFilter) obj;
            if (hasExpr() != eventFilter.hasExpr()) {
                return false;
            }
            return (!hasExpr() || getExpr().equals(eventFilter.getExpr())) && this.unknownFields.equals(eventFilter.unknownFields);
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.EventFilterOrBuilder
        public FilterExpression getExpr() {
            FilterExpression filterExpression = this.expr_;
            return filterExpression == null ? FilterExpression.getDefaultInstance() : filterExpression;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.EventFilterOrBuilder
        public FilterExpressionOrBuilder getExprOrBuilder() {
            return getExpr();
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
            int serializedSize = this.unknownFields.getSerializedSize() + (this.expr_ != null ? n.o(1, getExpr()) : 0);
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
        public final k5 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.EventFilterOrBuilder
        public boolean hasExpr() {
            return this.expr_ != null;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public int hashCode() {
            int i2 = this.memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (hasExpr()) {
                iHashCode = k5c.b(iHashCode, 37, 1, 53) + getExpr().hashCode();
            }
            int iHashCode2 = this.unknownFields.a.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public t3 internalGetFieldAccessorTable() {
            t3 t3Var = SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_EventFilter_fieldAccessorTable;
            t3Var.c(EventFilter.class, Builder.class);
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
            return new EventFilter();
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public void writeTo(n nVar) throws IOException {
            if (this.expr_ != null) {
                nVar.N(1, getExpr());
            }
            this.unknownFields.writeTo(nVar);
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class Builder extends d3 implements EventFilterOrBuilder {
            private y4 exprBuilder_;
            private FilterExpression expr_;

            private Builder() {
                super(null);
                maybeForceBuilderInitialization();
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_EventFilter_descriptor;
            }

            private y4 getExprFieldBuilder() {
                if (this.exprBuilder_ == null) {
                    this.exprBuilder_ = new y4(getExpr(), getParentForChildren(), isClean());
                    this.expr_ = null;
                }
                return this.exprBuilder_;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public EventFilter build() {
                EventFilter eventFilterBuildPartial = buildPartial();
                if (eventFilterBuildPartial.isInitialized()) {
                    return eventFilterBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) eventFilterBuildPartial);
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public EventFilter buildPartial() {
                EventFilter eventFilter = new EventFilter(this);
                y4 y4Var = this.exprBuilder_;
                if (y4Var == null) {
                    eventFilter.expr_ = this.expr_;
                } else {
                    eventFilter.expr_ = (FilterExpression) y4Var.a();
                }
                onBuilt();
                return eventFilter;
            }

            @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Builder clear() {
                super.clear();
                if (this.exprBuilder_ == null) {
                    this.expr_ = null;
                    return this;
                }
                this.expr_ = null;
                this.exprBuilder_ = null;
                return this;
            }

            public Builder clearExpr() {
                if (this.exprBuilder_ == null) {
                    this.expr_ = null;
                    onChanged();
                    return this;
                }
                this.expr_ = null;
                this.exprBuilder_ = null;
                return this;
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clone */
            public Builder mo379clone() {
                return (Builder) super.mo379clone();
            }

            @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_EventFilter_descriptor;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.EventFilterOrBuilder
            public FilterExpression getExpr() {
                y4 y4Var = this.exprBuilder_;
                if (y4Var != null) {
                    return (FilterExpression) y4Var.d();
                }
                FilterExpression filterExpression = this.expr_;
                return filterExpression == null ? FilterExpression.getDefaultInstance() : filterExpression;
            }

            public FilterExpression.Builder getExprBuilder() {
                onChanged();
                return (FilterExpression.Builder) getExprFieldBuilder().c();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.EventFilterOrBuilder
            public FilterExpressionOrBuilder getExprOrBuilder() {
                y4 y4Var = this.exprBuilder_;
                if (y4Var != null) {
                    return (FilterExpressionOrBuilder) y4Var.e();
                }
                FilterExpression filterExpression = this.expr_;
                return filterExpression == null ? FilterExpression.getDefaultInstance() : filterExpression;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.EventFilterOrBuilder
            public boolean hasExpr() {
                return (this.exprBuilder_ == null && this.expr_ == null) ? false : true;
            }

            @Override // com.explorestack.protobuf.d3
            public t3 internalGetFieldAccessorTable() {
                t3 t3Var = SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_EventFilter_fieldAccessorTable;
                t3Var.c(EventFilter.class, Builder.class);
                return t3Var;
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeExpr(FilterExpression filterExpression) {
                y4 y4Var = this.exprBuilder_;
                if (y4Var != null) {
                    y4Var.f(filterExpression);
                    return this;
                }
                FilterExpression filterExpression2 = this.expr_;
                if (filterExpression2 != null) {
                    this.expr_ = FilterExpression.newBuilder(filterExpression2).mergeFrom(filterExpression).buildPartial();
                } else {
                    this.expr_ = filterExpression;
                }
                onChanged();
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0023  */
            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
                EventFilter eventFilter = null;
                try {
                    try {
                        EventFilter eventFilter2 = (EventFilter) EventFilter.PARSER.parsePartialFrom(jVar, a2Var);
                        if (eventFilter2 != null) {
                            mergeFrom(eventFilter2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        EventFilter eventFilter3 = (EventFilter) e.getUnfinishedMessage();
                        try {
                            throw e.unwrapIOException();
                        } catch (Throwable th) {
                            th = th;
                            eventFilter = eventFilter3;
                            if (eventFilter != null) {
                                mergeFrom(eventFilter);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (eventFilter != null) {
                        mergeFrom(eventFilter);
                    }
                    throw th;
                }
            }

            @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
            public final Builder mergeUnknownFields(k5 k5Var) {
                return (Builder) super.mergeUnknownFields(k5Var);
            }

            public Builder setExpr(FilterExpression.Builder builder) {
                y4 y4Var = this.exprBuilder_;
                if (y4Var != null) {
                    y4Var.h(builder.build());
                    return this;
                }
                this.expr_ = builder.build();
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
            public EventFilter mo387getDefaultInstanceForType() {
                return EventFilter.getDefaultInstance();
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

            public Builder setExpr(FilterExpression filterExpression) {
                y4 y4Var = this.exprBuilder_;
                if (y4Var == null) {
                    filterExpression.getClass();
                    this.expr_ = filterExpression;
                    onChanged();
                    return this;
                }
                y4Var.h(filterExpression);
                return this;
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof EventFilter) {
                    return mergeFrom((EventFilter) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(EventFilter eventFilter) {
                if (eventFilter == EventFilter.getDefaultInstance()) {
                    return this;
                }
                if (eventFilter.hasExpr()) {
                    mergeExpr(eventFilter.getExpr());
                }
                mergeUnknownFields(((GeneratedMessageV3) eventFilter).unknownFields);
                onChanged();
                return this;
            }
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        public EventFilter mo387getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        public static EventFilter parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (EventFilter) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
        }

        public static EventFilter parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
            return (EventFilter) PARSER.parseFrom(byteBuffer, a2Var);
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static EventFilter parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (EventFilter) PARSER.parseFrom(byteString);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static EventFilter parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
            return (EventFilter) PARSER.parseFrom(byteString, a2Var);
        }

        public static EventFilter parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (EventFilter) PARSER.parseFrom(bArr);
        }

        public static EventFilter parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
            return (EventFilter) PARSER.parseFrom(bArr, a2Var);
        }

        public static EventFilter parseFrom(InputStream inputStream) throws IOException {
            return (EventFilter) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static EventFilter parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (EventFilter) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
        }

        public static EventFilter parseFrom(j jVar) throws IOException {
            return (EventFilter) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
        }

        public static EventFilter parseFrom(j jVar, a2 a2Var) throws IOException {
            return (EventFilter) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
        }

        private EventFilter(d3 d3Var) {
            super(d3Var);
            this.memoizedIsInitialized = (byte) -1;
        }

        private EventFilter() {
            this.memoizedIsInitialized = (byte) -1;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class FilterExpression extends GeneratedMessageV3 implements FilterExpressionOrBuilder {
        public static final int ALL_FIELD_NUMBER = 1;
        public static final int ANY_FIELD_NUMBER = 2;
        private static final FilterExpression DEFAULT_INSTANCE = new FilterExpression();
        private static final il7 PARSER = new g2() { // from class: io.bidmachine.protobuf.sdk.Monitor.FilterExpression.1
            @Override // defpackage.il7
            public FilterExpression parsePartialFrom(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
                return new FilterExpression(jVar, a2Var);
            }
        };
        public static final int RULE_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private int nodeCase_;
        private Object node_;

        private FilterExpression(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
            this();
            a2Var.getClass();
            i5 i5VarB = k5.b();
            boolean z = false;
            while (!z) {
                try {
                    try {
                        int iF = jVar.F();
                        if (iF != 0) {
                            if (iF == 10) {
                                All.Builder builder = this.nodeCase_ == 1 ? ((All) this.node_).toBuilder() : null;
                                MessageLite messageLiteV = jVar.v(All.parser(), a2Var);
                                this.node_ = messageLiteV;
                                if (builder != null) {
                                    builder.mergeFrom((All) messageLiteV);
                                    this.node_ = builder.buildPartial();
                                }
                                this.nodeCase_ = 1;
                            } else if (iF == 18) {
                                Any.Builder builder2 = this.nodeCase_ == 2 ? ((Any) this.node_).toBuilder() : null;
                                MessageLite messageLiteV2 = jVar.v(Any.parser(), a2Var);
                                this.node_ = messageLiteV2;
                                if (builder2 != null) {
                                    builder2.mergeFrom((Any) messageLiteV2);
                                    this.node_ = builder2.buildPartial();
                                }
                                this.nodeCase_ = 2;
                            } else if (iF == 26) {
                                Rule.Builder builder3 = this.nodeCase_ == 3 ? ((Rule) this.node_).toBuilder() : null;
                                MessageLite messageLiteV3 = jVar.v(Rule.parser(), a2Var);
                                this.node_ = messageLiteV3;
                                if (builder3 != null) {
                                    builder3.mergeFrom((Rule) messageLiteV3);
                                    this.node_ = builder3.buildPartial();
                                }
                                this.nodeCase_ = 3;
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

        public static FilterExpression getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_FilterExpression_descriptor;
        }

        public static Builder newBuilder(FilterExpression filterExpression) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(filterExpression);
        }

        public static FilterExpression parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (FilterExpression) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static FilterExpression parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (FilterExpression) PARSER.parseFrom(byteBuffer);
        }

        public static il7 parser() {
            return PARSER;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof FilterExpression)) {
                return super.equals(obj);
            }
            FilterExpression filterExpression = (FilterExpression) obj;
            if (!getNodeCase().equals(filterExpression.getNodeCase())) {
                return false;
            }
            int i2 = this.nodeCase_;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3 && !getRule().equals(filterExpression.getRule())) {
                        return false;
                    }
                } else if (!getAny().equals(filterExpression.getAny())) {
                    return false;
                }
            } else if (!getAll().equals(filterExpression.getAll())) {
                return false;
            }
            return this.unknownFields.equals(filterExpression.unknownFields);
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.FilterExpressionOrBuilder
        public All getAll() {
            return this.nodeCase_ == 1 ? (All) this.node_ : All.getDefaultInstance();
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.FilterExpressionOrBuilder
        public AllOrBuilder getAllOrBuilder() {
            return this.nodeCase_ == 1 ? (All) this.node_ : All.getDefaultInstance();
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.FilterExpressionOrBuilder
        public Any getAny() {
            return this.nodeCase_ == 2 ? (Any) this.node_ : Any.getDefaultInstance();
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.FilterExpressionOrBuilder
        public AnyOrBuilder getAnyOrBuilder() {
            return this.nodeCase_ == 2 ? (Any) this.node_ : Any.getDefaultInstance();
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.FilterExpressionOrBuilder
        public NodeCase getNodeCase() {
            return NodeCase.forNumber(this.nodeCase_);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public il7 getParserForType() {
            return PARSER;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.FilterExpressionOrBuilder
        public Rule getRule() {
            return this.nodeCase_ == 3 ? (Rule) this.node_ : Rule.getDefaultInstance();
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.FilterExpressionOrBuilder
        public RuleOrBuilder getRuleOrBuilder() {
            return this.nodeCase_ == 3 ? (Rule) this.node_ : Rule.getDefaultInstance();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSize;
            if (i2 != -1) {
                return i2;
            }
            int iO = this.nodeCase_ == 1 ? n.o(1, (All) this.node_) : 0;
            if (this.nodeCase_ == 2) {
                iO += n.o(2, (Any) this.node_);
            }
            if (this.nodeCase_ == 3) {
                iO += n.o(3, (Rule) this.node_);
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iO;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
        public final k5 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.FilterExpressionOrBuilder
        public boolean hasAll() {
            return this.nodeCase_ == 1;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.FilterExpressionOrBuilder
        public boolean hasAny() {
            return this.nodeCase_ == 2;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.FilterExpressionOrBuilder
        public boolean hasRule() {
            return this.nodeCase_ == 3;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public int hashCode() {
            int iB;
            int iHashCode;
            int i2 = this.memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode2 = getDescriptor().hashCode() + 779;
            int i3 = this.nodeCase_;
            if (i3 == 1) {
                iB = k5c.b(iHashCode2, 37, 1, 53);
                iHashCode = getAll().hashCode();
            } else {
                if (i3 != 2) {
                    if (i3 == 3) {
                        iB = k5c.b(iHashCode2, 37, 3, 53);
                        iHashCode = getRule().hashCode();
                    }
                    int iHashCode3 = this.unknownFields.a.hashCode() + (iHashCode2 * 29);
                    this.memoizedHashCode = iHashCode3;
                    return iHashCode3;
                }
                iB = k5c.b(iHashCode2, 37, 2, 53);
                iHashCode = getAny().hashCode();
            }
            iHashCode2 = iB + iHashCode;
            int iHashCode4 = this.unknownFields.a.hashCode() + (iHashCode2 * 29);
            this.memoizedHashCode = iHashCode4;
            return iHashCode4;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public t3 internalGetFieldAccessorTable() {
            t3 t3Var = SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_FilterExpression_fieldAccessorTable;
            t3Var.c(FilterExpression.class, Builder.class);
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
            return new FilterExpression();
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public void writeTo(n nVar) throws IOException {
            if (this.nodeCase_ == 1) {
                nVar.N(1, (All) this.node_);
            }
            if (this.nodeCase_ == 2) {
                nVar.N(2, (Any) this.node_);
            }
            if (this.nodeCase_ == 3) {
                nVar.N(3, (Rule) this.node_);
            }
            this.unknownFields.writeTo(nVar);
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class Builder extends d3 implements FilterExpressionOrBuilder {
            private y4 allBuilder_;
            private y4 anyBuilder_;
            private int nodeCase_;
            private Object node_;
            private y4 ruleBuilder_;

            private Builder() {
                super(null);
                this.nodeCase_ = 0;
                maybeForceBuilderInitialization();
            }

            private y4 getAllFieldBuilder() {
                if (this.allBuilder_ == null) {
                    if (this.nodeCase_ != 1) {
                        this.node_ = All.getDefaultInstance();
                    }
                    this.allBuilder_ = new y4((All) this.node_, getParentForChildren(), isClean());
                    this.node_ = null;
                }
                this.nodeCase_ = 1;
                onChanged();
                return this.allBuilder_;
            }

            private y4 getAnyFieldBuilder() {
                if (this.anyBuilder_ == null) {
                    if (this.nodeCase_ != 2) {
                        this.node_ = Any.getDefaultInstance();
                    }
                    this.anyBuilder_ = new y4((Any) this.node_, getParentForChildren(), isClean());
                    this.node_ = null;
                }
                this.nodeCase_ = 2;
                onChanged();
                return this.anyBuilder_;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_FilterExpression_descriptor;
            }

            private y4 getRuleFieldBuilder() {
                if (this.ruleBuilder_ == null) {
                    if (this.nodeCase_ != 3) {
                        this.node_ = Rule.getDefaultInstance();
                    }
                    this.ruleBuilder_ = new y4((Rule) this.node_, getParentForChildren(), isClean());
                    this.node_ = null;
                }
                this.nodeCase_ = 3;
                onChanged();
                return this.ruleBuilder_;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public FilterExpression build() {
                FilterExpression filterExpressionBuildPartial = buildPartial();
                if (filterExpressionBuildPartial.isInitialized()) {
                    return filterExpressionBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) filterExpressionBuildPartial);
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public FilterExpression buildPartial() {
                FilterExpression filterExpression = new FilterExpression(this);
                if (this.nodeCase_ == 1) {
                    y4 y4Var = this.allBuilder_;
                    if (y4Var == null) {
                        filterExpression.node_ = this.node_;
                    } else {
                        filterExpression.node_ = y4Var.a();
                    }
                }
                if (this.nodeCase_ == 2) {
                    y4 y4Var2 = this.anyBuilder_;
                    if (y4Var2 == null) {
                        filterExpression.node_ = this.node_;
                    } else {
                        filterExpression.node_ = y4Var2.a();
                    }
                }
                if (this.nodeCase_ == 3) {
                    y4 y4Var3 = this.ruleBuilder_;
                    if (y4Var3 == null) {
                        filterExpression.node_ = this.node_;
                    } else {
                        filterExpression.node_ = y4Var3.a();
                    }
                }
                filterExpression.nodeCase_ = this.nodeCase_;
                onBuilt();
                return filterExpression;
            }

            @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Builder clear() {
                super.clear();
                this.nodeCase_ = 0;
                this.node_ = null;
                return this;
            }

            public Builder clearAll() {
                y4 y4Var = this.allBuilder_;
                int i2 = this.nodeCase_;
                if (y4Var == null) {
                    if (i2 == 1) {
                        this.nodeCase_ = 0;
                        this.node_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (i2 == 1) {
                    this.nodeCase_ = 0;
                    this.node_ = null;
                }
                y4Var.b();
                return this;
            }

            public Builder clearAny() {
                y4 y4Var = this.anyBuilder_;
                int i2 = this.nodeCase_;
                if (y4Var == null) {
                    if (i2 == 2) {
                        this.nodeCase_ = 0;
                        this.node_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (i2 == 2) {
                    this.nodeCase_ = 0;
                    this.node_ = null;
                }
                y4Var.b();
                return this;
            }

            public Builder clearNode() {
                this.nodeCase_ = 0;
                this.node_ = null;
                onChanged();
                return this;
            }

            public Builder clearRule() {
                y4 y4Var = this.ruleBuilder_;
                int i2 = this.nodeCase_;
                if (y4Var == null) {
                    if (i2 == 3) {
                        this.nodeCase_ = 0;
                        this.node_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (i2 == 3) {
                    this.nodeCase_ = 0;
                    this.node_ = null;
                }
                y4Var.b();
                return this;
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clone */
            public Builder mo379clone() {
                return (Builder) super.mo379clone();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.FilterExpressionOrBuilder
            public All getAll() {
                y4 y4Var = this.allBuilder_;
                int i2 = this.nodeCase_;
                if (y4Var == null) {
                    return i2 == 1 ? (All) this.node_ : All.getDefaultInstance();
                }
                return i2 == 1 ? (All) y4Var.d() : All.getDefaultInstance();
            }

            public All.Builder getAllBuilder() {
                return (All.Builder) getAllFieldBuilder().c();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.FilterExpressionOrBuilder
            public AllOrBuilder getAllOrBuilder() {
                y4 y4Var;
                int i2 = this.nodeCase_;
                if (i2 != 1 || (y4Var = this.allBuilder_) == null) {
                    return i2 == 1 ? (All) this.node_ : All.getDefaultInstance();
                }
                return (AllOrBuilder) y4Var.e();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.FilterExpressionOrBuilder
            public Any getAny() {
                y4 y4Var = this.anyBuilder_;
                int i2 = this.nodeCase_;
                if (y4Var == null) {
                    return i2 == 2 ? (Any) this.node_ : Any.getDefaultInstance();
                }
                return i2 == 2 ? (Any) y4Var.d() : Any.getDefaultInstance();
            }

            public Any.Builder getAnyBuilder() {
                return (Any.Builder) getAnyFieldBuilder().c();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.FilterExpressionOrBuilder
            public AnyOrBuilder getAnyOrBuilder() {
                y4 y4Var;
                int i2 = this.nodeCase_;
                if (i2 != 2 || (y4Var = this.anyBuilder_) == null) {
                    return i2 == 2 ? (Any) this.node_ : Any.getDefaultInstance();
                }
                return (AnyOrBuilder) y4Var.e();
            }

            @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_FilterExpression_descriptor;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.FilterExpressionOrBuilder
            public NodeCase getNodeCase() {
                return NodeCase.forNumber(this.nodeCase_);
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.FilterExpressionOrBuilder
            public Rule getRule() {
                y4 y4Var = this.ruleBuilder_;
                int i2 = this.nodeCase_;
                if (y4Var == null) {
                    return i2 == 3 ? (Rule) this.node_ : Rule.getDefaultInstance();
                }
                return i2 == 3 ? (Rule) y4Var.d() : Rule.getDefaultInstance();
            }

            public Rule.Builder getRuleBuilder() {
                return (Rule.Builder) getRuleFieldBuilder().c();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.FilterExpressionOrBuilder
            public RuleOrBuilder getRuleOrBuilder() {
                y4 y4Var;
                int i2 = this.nodeCase_;
                if (i2 != 3 || (y4Var = this.ruleBuilder_) == null) {
                    return i2 == 3 ? (Rule) this.node_ : Rule.getDefaultInstance();
                }
                return (RuleOrBuilder) y4Var.e();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.FilterExpressionOrBuilder
            public boolean hasAll() {
                return this.nodeCase_ == 1;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.FilterExpressionOrBuilder
            public boolean hasAny() {
                return this.nodeCase_ == 2;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.FilterExpressionOrBuilder
            public boolean hasRule() {
                return this.nodeCase_ == 3;
            }

            @Override // com.explorestack.protobuf.d3
            public t3 internalGetFieldAccessorTable() {
                t3 t3Var = SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_FilterExpression_fieldAccessorTable;
                t3Var.c(FilterExpression.class, Builder.class);
                return t3Var;
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeAll(All all) {
                y4 y4Var = this.allBuilder_;
                int i2 = this.nodeCase_;
                if (y4Var == null) {
                    if (i2 != 1 || this.node_ == All.getDefaultInstance()) {
                        this.node_ = all;
                    } else {
                        this.node_ = All.newBuilder((All) this.node_).mergeFrom(all).buildPartial();
                    }
                    onChanged();
                } else {
                    if (i2 == 1) {
                        y4Var.f(all);
                    }
                    this.allBuilder_.h(all);
                }
                this.nodeCase_ = 1;
                return this;
            }

            public Builder mergeAny(Any any) {
                y4 y4Var = this.anyBuilder_;
                int i2 = this.nodeCase_;
                if (y4Var == null) {
                    if (i2 != 2 || this.node_ == Any.getDefaultInstance()) {
                        this.node_ = any;
                    } else {
                        this.node_ = Any.newBuilder((Any) this.node_).mergeFrom(any).buildPartial();
                    }
                    onChanged();
                } else {
                    if (i2 == 2) {
                        y4Var.f(any);
                    }
                    this.anyBuilder_.h(any);
                }
                this.nodeCase_ = 2;
                return this;
            }

            public Builder mergeFrom(FilterExpression filterExpression) {
                if (filterExpression == FilterExpression.getDefaultInstance()) {
                    return this;
                }
                int i2 = AnonymousClass2.$SwitchMap$io$bidmachine$protobuf$sdk$Monitor$FilterExpression$NodeCase[filterExpression.getNodeCase().ordinal()];
                if (i2 == 1) {
                    mergeAll(filterExpression.getAll());
                } else if (i2 == 2) {
                    mergeAny(filterExpression.getAny());
                } else if (i2 == 3) {
                    mergeRule(filterExpression.getRule());
                }
                mergeUnknownFields(((GeneratedMessageV3) filterExpression).unknownFields);
                onChanged();
                return this;
            }

            public Builder mergeRule(Rule rule) {
                y4 y4Var = this.ruleBuilder_;
                int i2 = this.nodeCase_;
                if (y4Var == null) {
                    if (i2 != 3 || this.node_ == Rule.getDefaultInstance()) {
                        this.node_ = rule;
                    } else {
                        this.node_ = Rule.newBuilder((Rule) this.node_).mergeFrom(rule).buildPartial();
                    }
                    onChanged();
                } else {
                    if (i2 == 3) {
                        y4Var.f(rule);
                    }
                    this.ruleBuilder_.h(rule);
                }
                this.nodeCase_ = 3;
                return this;
            }

            @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
            public final Builder mergeUnknownFields(k5 k5Var) {
                return (Builder) super.mergeUnknownFields(k5Var);
            }

            public Builder setAll(All.Builder builder) {
                y4 y4Var = this.allBuilder_;
                if (y4Var == null) {
                    this.node_ = builder.build();
                    onChanged();
                } else {
                    y4Var.h(builder.build());
                }
                this.nodeCase_ = 1;
                return this;
            }

            public Builder setAny(Any.Builder builder) {
                y4 y4Var = this.anyBuilder_;
                if (y4Var == null) {
                    this.node_ = builder.build();
                    onChanged();
                } else {
                    y4Var.h(builder.build());
                }
                this.nodeCase_ = 2;
                return this;
            }

            public Builder setRule(Rule.Builder builder) {
                y4 y4Var = this.ruleBuilder_;
                if (y4Var == null) {
                    this.node_ = builder.build();
                    onChanged();
                } else {
                    y4Var.h(builder.build());
                }
                this.nodeCase_ = 3;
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
            public FilterExpression mo387getDefaultInstanceForType() {
                return FilterExpression.getDefaultInstance();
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
                this.nodeCase_ = 0;
                maybeForceBuilderInitialization();
            }

            public Builder setAll(All all) {
                y4 y4Var = this.allBuilder_;
                if (y4Var == null) {
                    all.getClass();
                    this.node_ = all;
                    onChanged();
                } else {
                    y4Var.h(all);
                }
                this.nodeCase_ = 1;
                return this;
            }

            public Builder setAny(Any any) {
                y4 y4Var = this.anyBuilder_;
                if (y4Var == null) {
                    any.getClass();
                    this.node_ = any;
                    onChanged();
                } else {
                    y4Var.h(any);
                }
                this.nodeCase_ = 2;
                return this;
            }

            public Builder setRule(Rule rule) {
                y4 y4Var = this.ruleBuilder_;
                if (y4Var == null) {
                    rule.getClass();
                    this.node_ = rule;
                    onChanged();
                } else {
                    y4Var.h(rule);
                }
                this.nodeCase_ = 3;
                return this;
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof FilterExpression) {
                    return mergeFrom((FilterExpression) message);
                }
                super.mergeFrom(message);
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0023  */
            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
                FilterExpression filterExpression = null;
                try {
                    try {
                        FilterExpression filterExpression2 = (FilterExpression) FilterExpression.PARSER.parsePartialFrom(jVar, a2Var);
                        if (filterExpression2 != null) {
                            mergeFrom(filterExpression2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        FilterExpression filterExpression3 = (FilterExpression) e.getUnfinishedMessage();
                        try {
                            throw e.unwrapIOException();
                        } catch (Throwable th) {
                            th = th;
                            filterExpression = filterExpression3;
                            if (filterExpression != null) {
                                mergeFrom(filterExpression);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (filterExpression != null) {
                        mergeFrom(filterExpression);
                    }
                    throw th;
                }
            }
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        public FilterExpression mo387getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public enum NodeCase implements u35 {
            ALL(1),
            ANY(2),
            RULE(3),
            NODE_NOT_SET(0);

            private final int value;

            NodeCase(int i2) {
                this.value = i2;
            }

            public static NodeCase forNumber(int i2) {
                if (i2 == 0) {
                    return NODE_NOT_SET;
                }
                if (i2 == 1) {
                    return ALL;
                }
                if (i2 == 2) {
                    return ANY;
                }
                if (i2 != 3) {
                    return null;
                }
                return RULE;
            }

            @Override // defpackage.u35
            public int getNumber() {
                return this.value;
            }

            @Deprecated
            public static NodeCase valueOf(int i2) {
                return forNumber(i2);
            }
        }

        public static FilterExpression parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (FilterExpression) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
        }

        public static FilterExpression parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
            return (FilterExpression) PARSER.parseFrom(byteBuffer, a2Var);
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static FilterExpression parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (FilterExpression) PARSER.parseFrom(byteString);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static FilterExpression parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
            return (FilterExpression) PARSER.parseFrom(byteString, a2Var);
        }

        public static FilterExpression parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (FilterExpression) PARSER.parseFrom(bArr);
        }

        public static FilterExpression parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
            return (FilterExpression) PARSER.parseFrom(bArr, a2Var);
        }

        public static FilterExpression parseFrom(InputStream inputStream) throws IOException {
            return (FilterExpression) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static FilterExpression parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (FilterExpression) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
        }

        public static FilterExpression parseFrom(j jVar) throws IOException {
            return (FilterExpression) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
        }

        public static FilterExpression parseFrom(j jVar, a2 a2Var) throws IOException {
            return (FilterExpression) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
        }

        private FilterExpression(d3 d3Var) {
            super(d3Var);
            this.nodeCase_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        private FilterExpression() {
            this.nodeCase_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Record extends GeneratedMessageV3 implements RecordOrBuilder {
        public static final int ERROR_FIELD_NUMBER = 3;
        public static final int FIELDS_FIELD_NUMBER = 2;
        public static final int TIMESTAMP_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private Error error_;
        private Struct fields_;
        private byte memoizedIsInitialized;
        private Timestamp timestamp_;
        private static final Record DEFAULT_INSTANCE = new Record();
        private static final il7 PARSER = new g2() { // from class: io.bidmachine.protobuf.sdk.Monitor.Record.1
            @Override // defpackage.il7
            public Record parsePartialFrom(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
                return new Record(jVar, a2Var);
            }
        };

        private Record(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
            this();
            a2Var.getClass();
            i5 i5VarB = k5.b();
            boolean z = false;
            while (!z) {
                try {
                    try {
                        try {
                            int iF = jVar.F();
                            if (iF != 0) {
                                if (iF == 10) {
                                    Timestamp timestamp = this.timestamp_;
                                    Timestamp.Builder builder = timestamp != null ? timestamp.toBuilder() : null;
                                    Timestamp timestamp2 = (Timestamp) jVar.v(Timestamp.parser(), a2Var);
                                    this.timestamp_ = timestamp2;
                                    if (builder != null) {
                                        builder.mergeFrom(timestamp2);
                                        this.timestamp_ = builder.buildPartial();
                                    }
                                } else if (iF == 18) {
                                    Struct struct = this.fields_;
                                    Struct.Builder builder2 = struct != null ? struct.toBuilder() : null;
                                    Struct struct2 = (Struct) jVar.v(Struct.parser(), a2Var);
                                    this.fields_ = struct2;
                                    if (builder2 != null) {
                                        builder2.mergeFrom(struct2);
                                        this.fields_ = builder2.buildPartial();
                                    }
                                } else if (iF == 26) {
                                    Error error = this.error_;
                                    Error.Builder builder3 = error != null ? error.toBuilder() : null;
                                    Error error2 = (Error) jVar.v(Error.parser(), a2Var);
                                    this.error_ = error2;
                                    if (builder3 != null) {
                                        builder3.mergeFrom(error2);
                                        this.error_ = builder3.buildPartial();
                                    }
                                } else if (!parseUnknownField(jVar, i5VarB, a2Var, iF)) {
                                }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw e.setUnfinishedMessage(this);
                        }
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

        public static Record getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Record_descriptor;
        }

        public static Builder newBuilder(Record record) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(record);
        }

        public static Record parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Record) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Record parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Record) PARSER.parseFrom(byteBuffer);
        }

        public static il7 parser() {
            return PARSER;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Record)) {
                return super.equals(obj);
            }
            Record record = (Record) obj;
            if (hasTimestamp() != record.hasTimestamp()) {
                return false;
            }
            if ((hasTimestamp() && !getTimestamp().equals(record.getTimestamp())) || hasFields() != record.hasFields()) {
                return false;
            }
            if ((!hasFields() || getFields().equals(record.getFields())) && hasError() == record.hasError()) {
                return (!hasError() || getError().equals(record.getError())) && this.unknownFields.equals(record.unknownFields);
            }
            return false;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.RecordOrBuilder
        public Error getError() {
            Error error = this.error_;
            return error == null ? Error.getDefaultInstance() : error;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.RecordOrBuilder
        public ErrorOrBuilder getErrorOrBuilder() {
            return getError();
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.RecordOrBuilder
        public Struct getFields() {
            Struct struct = this.fields_;
            return struct == null ? Struct.getDefaultInstance() : struct;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.RecordOrBuilder
        public mz9 getFieldsOrBuilder() {
            return getFields();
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
            int iO = this.timestamp_ != null ? n.o(1, getTimestamp()) : 0;
            if (this.fields_ != null) {
                iO += n.o(2, getFields());
            }
            if (this.error_ != null) {
                iO += n.o(3, getError());
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iO;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.RecordOrBuilder
        public Timestamp getTimestamp() {
            Timestamp timestamp = this.timestamp_;
            return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.RecordOrBuilder
        public uda getTimestampOrBuilder() {
            return getTimestamp();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
        public final k5 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.RecordOrBuilder
        public boolean hasError() {
            return this.error_ != null;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.RecordOrBuilder
        public boolean hasFields() {
            return this.fields_ != null;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.RecordOrBuilder
        public boolean hasTimestamp() {
            return this.timestamp_ != null;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public int hashCode() {
            int i2 = this.memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (hasTimestamp()) {
                iHashCode = k5c.b(iHashCode, 37, 1, 53) + getTimestamp().hashCode();
            }
            if (hasFields()) {
                iHashCode = k5c.b(iHashCode, 37, 2, 53) + getFields().hashCode();
            }
            if (hasError()) {
                iHashCode = k5c.b(iHashCode, 37, 3, 53) + getError().hashCode();
            }
            int iHashCode2 = this.unknownFields.a.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public t3 internalGetFieldAccessorTable() {
            t3 t3Var = SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Record_fieldAccessorTable;
            t3Var.c(Record.class, Builder.class);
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
            return new Record();
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public void writeTo(n nVar) throws IOException {
            if (this.timestamp_ != null) {
                nVar.N(1, getTimestamp());
            }
            if (this.fields_ != null) {
                nVar.N(2, getFields());
            }
            if (this.error_ != null) {
                nVar.N(3, getError());
            }
            this.unknownFields.writeTo(nVar);
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class Builder extends d3 implements RecordOrBuilder {
            private y4 errorBuilder_;
            private Error error_;
            private y4 fieldsBuilder_;
            private Struct fields_;
            private y4 timestampBuilder_;
            private Timestamp timestamp_;

            private Builder() {
                super(null);
                maybeForceBuilderInitialization();
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Record_descriptor;
            }

            private y4 getErrorFieldBuilder() {
                if (this.errorBuilder_ == null) {
                    this.errorBuilder_ = new y4(getError(), getParentForChildren(), isClean());
                    this.error_ = null;
                }
                return this.errorBuilder_;
            }

            private y4 getFieldsFieldBuilder() {
                if (this.fieldsBuilder_ == null) {
                    this.fieldsBuilder_ = new y4(getFields(), getParentForChildren(), isClean());
                    this.fields_ = null;
                }
                return this.fieldsBuilder_;
            }

            private y4 getTimestampFieldBuilder() {
                if (this.timestampBuilder_ == null) {
                    this.timestampBuilder_ = new y4(getTimestamp(), getParentForChildren(), isClean());
                    this.timestamp_ = null;
                }
                return this.timestampBuilder_;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Record build() {
                Record recordBuildPartial = buildPartial();
                if (recordBuildPartial.isInitialized()) {
                    return recordBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) recordBuildPartial);
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Record buildPartial() {
                Record record = new Record(this);
                y4 y4Var = this.timestampBuilder_;
                if (y4Var == null) {
                    record.timestamp_ = this.timestamp_;
                } else {
                    record.timestamp_ = (Timestamp) y4Var.a();
                }
                y4 y4Var2 = this.fieldsBuilder_;
                if (y4Var2 == null) {
                    record.fields_ = this.fields_;
                } else {
                    record.fields_ = (Struct) y4Var2.a();
                }
                y4 y4Var3 = this.errorBuilder_;
                if (y4Var3 == null) {
                    record.error_ = this.error_;
                } else {
                    record.error_ = (Error) y4Var3.a();
                }
                onBuilt();
                return record;
            }

            @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Builder clear() {
                super.clear();
                if (this.timestampBuilder_ == null) {
                    this.timestamp_ = null;
                } else {
                    this.timestamp_ = null;
                    this.timestampBuilder_ = null;
                }
                if (this.fieldsBuilder_ == null) {
                    this.fields_ = null;
                } else {
                    this.fields_ = null;
                    this.fieldsBuilder_ = null;
                }
                if (this.errorBuilder_ == null) {
                    this.error_ = null;
                    return this;
                }
                this.error_ = null;
                this.errorBuilder_ = null;
                return this;
            }

            public Builder clearError() {
                if (this.errorBuilder_ == null) {
                    this.error_ = null;
                    onChanged();
                    return this;
                }
                this.error_ = null;
                this.errorBuilder_ = null;
                return this;
            }

            public Builder clearFields() {
                if (this.fieldsBuilder_ == null) {
                    this.fields_ = null;
                    onChanged();
                    return this;
                }
                this.fields_ = null;
                this.fieldsBuilder_ = null;
                return this;
            }

            public Builder clearTimestamp() {
                if (this.timestampBuilder_ == null) {
                    this.timestamp_ = null;
                    onChanged();
                    return this;
                }
                this.timestamp_ = null;
                this.timestampBuilder_ = null;
                return this;
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clone */
            public Builder mo379clone() {
                return (Builder) super.mo379clone();
            }

            @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Record_descriptor;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.RecordOrBuilder
            public Error getError() {
                y4 y4Var = this.errorBuilder_;
                if (y4Var != null) {
                    return (Error) y4Var.d();
                }
                Error error = this.error_;
                return error == null ? Error.getDefaultInstance() : error;
            }

            public Error.Builder getErrorBuilder() {
                onChanged();
                return (Error.Builder) getErrorFieldBuilder().c();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.RecordOrBuilder
            public ErrorOrBuilder getErrorOrBuilder() {
                y4 y4Var = this.errorBuilder_;
                if (y4Var != null) {
                    return (ErrorOrBuilder) y4Var.e();
                }
                Error error = this.error_;
                return error == null ? Error.getDefaultInstance() : error;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.RecordOrBuilder
            public Struct getFields() {
                y4 y4Var = this.fieldsBuilder_;
                if (y4Var != null) {
                    return (Struct) y4Var.d();
                }
                Struct struct = this.fields_;
                return struct == null ? Struct.getDefaultInstance() : struct;
            }

            public Struct.Builder getFieldsBuilder() {
                onChanged();
                return (Struct.Builder) getFieldsFieldBuilder().c();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.RecordOrBuilder
            public mz9 getFieldsOrBuilder() {
                y4 y4Var = this.fieldsBuilder_;
                if (y4Var != null) {
                    return (mz9) y4Var.e();
                }
                Struct struct = this.fields_;
                return struct == null ? Struct.getDefaultInstance() : struct;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.RecordOrBuilder
            public Timestamp getTimestamp() {
                y4 y4Var = this.timestampBuilder_;
                if (y4Var != null) {
                    return (Timestamp) y4Var.d();
                }
                Timestamp timestamp = this.timestamp_;
                return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
            }

            public Timestamp.Builder getTimestampBuilder() {
                onChanged();
                return (Timestamp.Builder) getTimestampFieldBuilder().c();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.RecordOrBuilder
            public uda getTimestampOrBuilder() {
                y4 y4Var = this.timestampBuilder_;
                if (y4Var != null) {
                    return (uda) y4Var.e();
                }
                Timestamp timestamp = this.timestamp_;
                return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.RecordOrBuilder
            public boolean hasError() {
                return (this.errorBuilder_ == null && this.error_ == null) ? false : true;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.RecordOrBuilder
            public boolean hasFields() {
                return (this.fieldsBuilder_ == null && this.fields_ == null) ? false : true;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.RecordOrBuilder
            public boolean hasTimestamp() {
                return (this.timestampBuilder_ == null && this.timestamp_ == null) ? false : true;
            }

            @Override // com.explorestack.protobuf.d3
            public t3 internalGetFieldAccessorTable() {
                t3 t3Var = SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Record_fieldAccessorTable;
                t3Var.c(Record.class, Builder.class);
                return t3Var;
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeError(Error error) {
                y4 y4Var = this.errorBuilder_;
                if (y4Var != null) {
                    y4Var.f(error);
                    return this;
                }
                Error error2 = this.error_;
                if (error2 != null) {
                    this.error_ = Error.newBuilder(error2).mergeFrom(error).buildPartial();
                } else {
                    this.error_ = error;
                }
                onChanged();
                return this;
            }

            public Builder mergeFields(Struct struct) {
                y4 y4Var = this.fieldsBuilder_;
                if (y4Var != null) {
                    y4Var.f(struct);
                    return this;
                }
                Struct struct2 = this.fields_;
                if (struct2 != null) {
                    this.fields_ = dv9.c(struct2, struct);
                } else {
                    this.fields_ = struct;
                }
                onChanged();
                return this;
            }

            public Builder mergeFrom(Record record) {
                if (record == Record.getDefaultInstance()) {
                    return this;
                }
                if (record.hasTimestamp()) {
                    mergeTimestamp(record.getTimestamp());
                }
                if (record.hasFields()) {
                    mergeFields(record.getFields());
                }
                if (record.hasError()) {
                    mergeError(record.getError());
                }
                mergeUnknownFields(((GeneratedMessageV3) record).unknownFields);
                onChanged();
                return this;
            }

            public Builder mergeTimestamp(Timestamp timestamp) {
                y4 y4Var = this.timestampBuilder_;
                if (y4Var != null) {
                    y4Var.f(timestamp);
                    return this;
                }
                Timestamp timestamp2 = this.timestamp_;
                if (timestamp2 != null) {
                    this.timestamp_ = Timestamp.newBuilder(timestamp2).mergeFrom(timestamp).buildPartial();
                } else {
                    this.timestamp_ = timestamp;
                }
                onChanged();
                return this;
            }

            @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
            public final Builder mergeUnknownFields(k5 k5Var) {
                return (Builder) super.mergeUnknownFields(k5Var);
            }

            public Builder setError(Error.Builder builder) {
                y4 y4Var = this.errorBuilder_;
                if (y4Var != null) {
                    y4Var.h(builder.build());
                    return this;
                }
                this.error_ = builder.build();
                onChanged();
                return this;
            }

            public Builder setFields(Struct.Builder builder) {
                y4 y4Var = this.fieldsBuilder_;
                if (y4Var != null) {
                    y4Var.h(builder.build());
                    return this;
                }
                this.fields_ = builder.build();
                onChanged();
                return this;
            }

            public Builder setTimestamp(Timestamp.Builder builder) {
                y4 y4Var = this.timestampBuilder_;
                if (y4Var != null) {
                    y4Var.h(builder.build());
                    return this;
                }
                this.timestamp_ = builder.build();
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
            public Record mo387getDefaultInstanceForType() {
                return Record.getDefaultInstance();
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

            public Builder setError(Error error) {
                y4 y4Var = this.errorBuilder_;
                if (y4Var == null) {
                    error.getClass();
                    this.error_ = error;
                    onChanged();
                    return this;
                }
                y4Var.h(error);
                return this;
            }

            public Builder setFields(Struct struct) {
                y4 y4Var = this.fieldsBuilder_;
                if (y4Var == null) {
                    struct.getClass();
                    this.fields_ = struct;
                    onChanged();
                    return this;
                }
                y4Var.h(struct);
                return this;
            }

            public Builder setTimestamp(Timestamp timestamp) {
                y4 y4Var = this.timestampBuilder_;
                if (y4Var == null) {
                    timestamp.getClass();
                    this.timestamp_ = timestamp;
                    onChanged();
                    return this;
                }
                y4Var.h(timestamp);
                return this;
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof Record) {
                    return mergeFrom((Record) message);
                }
                super.mergeFrom(message);
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0023  */
            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
                Record record = null;
                try {
                    try {
                        Record record2 = (Record) Record.PARSER.parsePartialFrom(jVar, a2Var);
                        if (record2 != null) {
                            mergeFrom(record2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        Record record3 = (Record) e.getUnfinishedMessage();
                        try {
                            throw e.unwrapIOException();
                        } catch (Throwable th) {
                            th = th;
                            record = record3;
                            if (record != null) {
                                mergeFrom(record);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (record != null) {
                        mergeFrom(record);
                    }
                    throw th;
                }
            }
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        public Record mo387getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        public static Record parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (Record) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
        }

        public static Record parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
            return (Record) PARSER.parseFrom(byteBuffer, a2Var);
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Record parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Record) PARSER.parseFrom(byteString);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Record parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
            return (Record) PARSER.parseFrom(byteString, a2Var);
        }

        public static Record parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Record) PARSER.parseFrom(bArr);
        }

        public static Record parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
            return (Record) PARSER.parseFrom(bArr, a2Var);
        }

        public static Record parseFrom(InputStream inputStream) throws IOException {
            return (Record) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Record parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (Record) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
        }

        public static Record parseFrom(j jVar) throws IOException {
            return (Record) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
        }

        public static Record parseFrom(j jVar, a2 a2Var) throws IOException {
            return (Record) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
        }

        private Record(d3 d3Var) {
            super(d3Var);
            this.memoizedIsInitialized = (byte) -1;
        }

        private Record() {
            this.memoizedIsInitialized = (byte) -1;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Rule extends GeneratedMessageV3 implements RuleOrBuilder {
        public static final int MISSING_FIELD_NUMBER = 4;
        public static final int OP_FIELD_NUMBER = 2;
        public static final int PATH_FIELD_NUMBER = 1;
        public static final int VALUES_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private int missing_;
        private int op_;
        private iq5 path_;
        private List<Value> values_;
        private static final Rule DEFAULT_INSTANCE = new Rule();
        private static final il7 PARSER = new g2() { // from class: io.bidmachine.protobuf.sdk.Monitor.Rule.1
            @Override // defpackage.il7
            public Rule parsePartialFrom(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
                return new Rule(jVar, a2Var);
            }
        };

        private Rule(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
            this();
            a2Var.getClass();
            i5 i5VarB = k5.b();
            boolean z = false;
            int i2 = 0;
            while (!z) {
                try {
                    try {
                        int iF = jVar.F();
                        if (iF != 0) {
                            if (iF == 10) {
                                String strE = jVar.E();
                                if ((i2 & 1) == 0) {
                                    this.path_ = new hq5();
                                    i2 |= 1;
                                }
                                this.path_.add(strE);
                            } else if (iF == 16) {
                                this.op_ = jVar.o();
                            } else if (iF == 26) {
                                if ((i2 & 2) == 0) {
                                    this.values_ = new ArrayList();
                                    i2 |= 2;
                                }
                                this.values_.add((Value) jVar.v(Value.parser(), a2Var));
                            } else if (iF == 32) {
                                this.missing_ = jVar.o();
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
                    if ((i2 & 1) != 0) {
                        this.path_ = this.path_.getUnmodifiableView();
                    }
                    if ((i2 & 2) != 0) {
                        this.values_ = Collections.unmodifiableList(this.values_);
                    }
                    this.unknownFields = i5VarB.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if ((i2 & 1) != 0) {
                this.path_ = this.path_.getUnmodifiableView();
            }
            if ((i2 & 2) != 0) {
                this.values_ = Collections.unmodifiableList(this.values_);
            }
            this.unknownFields = i5VarB.build();
            makeExtensionsImmutable();
        }

        public static Rule getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Rule_descriptor;
        }

        public static Builder newBuilder(Rule rule) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(rule);
        }

        public static Rule parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Rule) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Rule parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Rule) PARSER.parseFrom(byteBuffer);
        }

        public static il7 parser() {
            return PARSER;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Rule)) {
                return super.equals(obj);
            }
            Rule rule = (Rule) obj;
            return getPathList().equals(rule.getPathList()) && this.op_ == rule.op_ && getValuesList().equals(rule.getValuesList()) && this.missing_ == rule.missing_ && this.unknownFields.equals(rule.unknownFields);
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.RuleOrBuilder
        public MissingBehavior getMissing() {
            MissingBehavior missingBehaviorValueOf = MissingBehavior.valueOf(this.missing_);
            return missingBehaviorValueOf == null ? MissingBehavior.UNRECOGNIZED : missingBehaviorValueOf;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.RuleOrBuilder
        public int getMissingValue() {
            return this.missing_;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.RuleOrBuilder
        public Operator getOp() {
            Operator operatorValueOf = Operator.valueOf(this.op_);
            return operatorValueOf == null ? Operator.UNRECOGNIZED : operatorValueOf;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.RuleOrBuilder
        public int getOpValue() {
            return this.op_;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public il7 getParserForType() {
            return PARSER;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.RuleOrBuilder
        public String getPath(int i2) {
            return (String) this.path_.get(i2);
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.RuleOrBuilder
        public ByteString getPathBytes(int i2) {
            return this.path_.getByteString(i2);
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.RuleOrBuilder
        public int getPathCount() {
            return this.path_.size();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSize;
            if (i2 != -1) {
                return i2;
            }
            int iE = 0;
            for (int i3 = 0; i3 < this.path_.size(); i3++) {
                iE = y02.e(this.path_, i3, iE);
            }
            int size = getPathList().size() + iE;
            if (this.op_ != Operator.OP_UNSPECIFIED.getNumber()) {
                size += n.g(2, this.op_);
            }
            for (int i4 = 0; i4 < this.values_.size(); i4++) {
                size += n.o(3, this.values_.get(i4));
            }
            if (this.missing_ != MissingBehavior.MISSING_UNSPECIFIED.getNumber()) {
                size += n.g(4, this.missing_);
            }
            int serializedSize = this.unknownFields.getSerializedSize() + size;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
        public final k5 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.RuleOrBuilder
        public Value getValues(int i2) {
            return this.values_.get(i2);
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.RuleOrBuilder
        public int getValuesCount() {
            return this.values_.size();
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.RuleOrBuilder
        public List<Value> getValuesList() {
            return this.values_;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.RuleOrBuilder
        public ValueOrBuilder getValuesOrBuilder(int i2) {
            return this.values_.get(i2);
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.RuleOrBuilder
        public List<? extends ValueOrBuilder> getValuesOrBuilderList() {
            return this.values_;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public int hashCode() {
            int i2 = this.memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (getPathCount() > 0) {
                iHashCode = k5c.b(iHashCode, 37, 1, 53) + getPathList().hashCode();
            }
            int iB = k5c.b(iHashCode, 37, 2, 53) + this.op_;
            if (getValuesCount() > 0) {
                iB = k5c.b(iB, 37, 3, 53) + getValuesList().hashCode();
            }
            int iHashCode2 = this.unknownFields.a.hashCode() + ((k5c.b(iB, 37, 4, 53) + this.missing_) * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public t3 internalGetFieldAccessorTable() {
            t3 t3Var = SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Rule_fieldAccessorTable;
            t3Var.c(Rule.class, Builder.class);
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
            return new Rule();
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public void writeTo(n nVar) throws IOException {
            int iF = 0;
            while (iF < this.path_.size()) {
                iF = y02.f(this.path_, iF, nVar, 1, iF, 1);
            }
            if (this.op_ != Operator.OP_UNSPECIFIED.getNumber()) {
                nVar.L(2, this.op_);
            }
            for (int i2 = 0; i2 < this.values_.size(); i2++) {
                nVar.N(3, this.values_.get(i2));
            }
            if (this.missing_ != MissingBehavior.MISSING_UNSPECIFIED.getNumber()) {
                nVar.L(4, this.missing_);
            }
            this.unknownFields.writeTo(nVar);
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class Builder extends d3 implements RuleOrBuilder {
            private int bitField0_;
            private int missing_;
            private int op_;
            private iq5 path_;
            private t4 valuesBuilder_;
            private List<Value> values_;

            private Builder() {
                super(null);
                this.path_ = hq5.c;
                this.op_ = 0;
                this.values_ = Collections.EMPTY_LIST;
                this.missing_ = 0;
                maybeForceBuilderInitialization();
            }

            private void ensurePathIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.path_ = new hq5(this.path_);
                    this.bitField0_ |= 1;
                }
            }

            private void ensureValuesIsMutable() {
                if ((this.bitField0_ & 2) == 0) {
                    this.values_ = new ArrayList(this.values_);
                    this.bitField0_ |= 2;
                }
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Rule_descriptor;
            }

            private t4 getValuesFieldBuilder() {
                if (this.valuesBuilder_ == null) {
                    this.valuesBuilder_ = new t4(this.values_, (this.bitField0_ & 2) != 0, getParentForChildren(), isClean());
                    this.values_ = null;
                }
                return this.valuesBuilder_;
            }

            private void maybeForceBuilderInitialization() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    getValuesFieldBuilder();
                }
            }

            public Builder addAllPath(Iterable<String> iterable) {
                ensurePathIsMutable();
                a.addAll((Iterable) iterable, (List) this.path_);
                onChanged();
                return this;
            }

            public Builder addAllValues(Iterable<? extends Value> iterable) {
                t4 t4Var = this.valuesBuilder_;
                if (t4Var != null) {
                    t4Var.a(iterable);
                    return this;
                }
                ensureValuesIsMutable();
                a.addAll((Iterable) iterable, (List) this.values_);
                onChanged();
                return this;
            }

            public Builder addPath(String str) {
                str.getClass();
                ensurePathIsMutable();
                this.path_.add(str);
                onChanged();
                return this;
            }

            public Builder addPathBytes(ByteString byteString) {
                byteString.getClass();
                b.checkByteStringIsUtf8(byteString);
                ensurePathIsMutable();
                this.path_.a(byteString);
                onChanged();
                return this;
            }

            public Builder addValues(Value.Builder builder) {
                t4 t4Var = this.valuesBuilder_;
                if (t4Var != null) {
                    t4Var.e(builder.build());
                    return this;
                }
                ensureValuesIsMutable();
                this.values_.add(builder.build());
                onChanged();
                return this;
            }

            public Value.Builder addValuesBuilder() {
                return (Value.Builder) getValuesFieldBuilder().c(Value.getDefaultInstance());
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Rule build() {
                Rule ruleBuildPartial = buildPartial();
                if (ruleBuildPartial.isInitialized()) {
                    return ruleBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) ruleBuildPartial);
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Rule buildPartial() {
                Rule rule = new Rule(this);
                if ((this.bitField0_ & 1) != 0) {
                    this.path_ = this.path_.getUnmodifiableView();
                    this.bitField0_ &= -2;
                }
                rule.path_ = this.path_;
                rule.op_ = this.op_;
                t4 t4Var = this.valuesBuilder_;
                if (t4Var == null) {
                    if ((this.bitField0_ & 2) != 0) {
                        this.values_ = Collections.unmodifiableList(this.values_);
                        this.bitField0_ &= -3;
                    }
                    rule.values_ = this.values_;
                } else {
                    rule.values_ = t4Var.f();
                }
                rule.missing_ = this.missing_;
                onBuilt();
                return rule;
            }

            @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Builder clear() {
                super.clear();
                this.path_ = hq5.c;
                int i2 = this.bitField0_;
                this.bitField0_ = i2 & (-2);
                this.op_ = 0;
                t4 t4Var = this.valuesBuilder_;
                if (t4Var == null) {
                    this.values_ = Collections.EMPTY_LIST;
                    this.bitField0_ = i2 & (-4);
                } else {
                    t4Var.g();
                }
                this.missing_ = 0;
                return this;
            }

            public Builder clearMissing() {
                this.missing_ = 0;
                onChanged();
                return this;
            }

            public Builder clearOp() {
                this.op_ = 0;
                onChanged();
                return this;
            }

            public Builder clearPath() {
                this.path_ = hq5.c;
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            public Builder clearValues() {
                t4 t4Var = this.valuesBuilder_;
                if (t4Var != null) {
                    t4Var.g();
                    return this;
                }
                this.values_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -3;
                onChanged();
                return this;
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clone */
            public Builder mo379clone() {
                return (Builder) super.mo379clone();
            }

            @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Rule_descriptor;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.RuleOrBuilder
            public MissingBehavior getMissing() {
                MissingBehavior missingBehaviorValueOf = MissingBehavior.valueOf(this.missing_);
                return missingBehaviorValueOf == null ? MissingBehavior.UNRECOGNIZED : missingBehaviorValueOf;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.RuleOrBuilder
            public int getMissingValue() {
                return this.missing_;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.RuleOrBuilder
            public Operator getOp() {
                Operator operatorValueOf = Operator.valueOf(this.op_);
                return operatorValueOf == null ? Operator.UNRECOGNIZED : operatorValueOf;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.RuleOrBuilder
            public int getOpValue() {
                return this.op_;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.RuleOrBuilder
            public String getPath(int i2) {
                return (String) this.path_.get(i2);
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.RuleOrBuilder
            public ByteString getPathBytes(int i2) {
                return this.path_.getByteString(i2);
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.RuleOrBuilder
            public int getPathCount() {
                return this.path_.size();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.RuleOrBuilder
            public ob8 getPathList() {
                return this.path_.getUnmodifiableView();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.RuleOrBuilder
            public Value getValues(int i2) {
                t4 t4Var = this.valuesBuilder_;
                return t4Var == null ? this.values_.get(i2) : (Value) t4Var.l(i2, false);
            }

            public Value.Builder getValuesBuilder(int i2) {
                return (Value.Builder) getValuesFieldBuilder().j(i2);
            }

            public List<Value.Builder> getValuesBuilderList() {
                return getValuesFieldBuilder().k();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.RuleOrBuilder
            public int getValuesCount() {
                t4 t4Var = this.valuesBuilder_;
                return t4Var == null ? this.values_.size() : t4Var.b.size();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.RuleOrBuilder
            public List<Value> getValuesList() {
                t4 t4Var = this.valuesBuilder_;
                return t4Var == null ? Collections.unmodifiableList(this.values_) : t4Var.m();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.RuleOrBuilder
            public ValueOrBuilder getValuesOrBuilder(int i2) {
                t4 t4Var = this.valuesBuilder_;
                return t4Var == null ? this.values_.get(i2) : (ValueOrBuilder) t4Var.n(i2);
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.RuleOrBuilder
            public List<? extends ValueOrBuilder> getValuesOrBuilderList() {
                t4 t4Var = this.valuesBuilder_;
                return t4Var != null ? t4Var.o() : Collections.unmodifiableList(this.values_);
            }

            @Override // com.explorestack.protobuf.d3
            public t3 internalGetFieldAccessorTable() {
                t3 t3Var = SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Rule_fieldAccessorTable;
                t3Var.c(Rule.class, Builder.class);
                return t3Var;
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeFrom(Rule rule) {
                if (rule == Rule.getDefaultInstance()) {
                    return this;
                }
                if (!rule.path_.isEmpty()) {
                    if (this.path_.isEmpty()) {
                        this.path_ = rule.path_;
                        this.bitField0_ &= -2;
                    } else {
                        ensurePathIsMutable();
                        this.path_.addAll(rule.path_);
                    }
                    onChanged();
                }
                if (rule.op_ != 0) {
                    setOpValue(rule.getOpValue());
                }
                if (this.valuesBuilder_ == null) {
                    if (!rule.values_.isEmpty()) {
                        if (this.values_.isEmpty()) {
                            this.values_ = rule.values_;
                            this.bitField0_ &= -3;
                        } else {
                            ensureValuesIsMutable();
                            this.values_.addAll(rule.values_);
                        }
                        onChanged();
                    }
                } else if (!rule.values_.isEmpty()) {
                    boolean zIsEmpty = this.valuesBuilder_.b.isEmpty();
                    t4 t4Var = this.valuesBuilder_;
                    if (zIsEmpty) {
                        t4Var.a = null;
                        this.valuesBuilder_ = null;
                        this.values_ = rule.values_;
                        this.bitField0_ &= -3;
                        this.valuesBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getValuesFieldBuilder() : null;
                    } else {
                        t4Var.a(rule.values_);
                    }
                }
                if (rule.missing_ != 0) {
                    setMissingValue(rule.getMissingValue());
                }
                mergeUnknownFields(((GeneratedMessageV3) rule).unknownFields);
                onChanged();
                return this;
            }

            @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
            public final Builder mergeUnknownFields(k5 k5Var) {
                return (Builder) super.mergeUnknownFields(k5Var);
            }

            public Builder removeValues(int i2) {
                t4 t4Var = this.valuesBuilder_;
                if (t4Var != null) {
                    t4Var.r(i2);
                    return this;
                }
                ensureValuesIsMutable();
                this.values_.remove(i2);
                onChanged();
                return this;
            }

            public Builder setMissing(MissingBehavior missingBehavior) {
                missingBehavior.getClass();
                this.missing_ = missingBehavior.getNumber();
                onChanged();
                return this;
            }

            public Builder setMissingValue(int i2) {
                this.missing_ = i2;
                onChanged();
                return this;
            }

            public Builder setOp(Operator operator) {
                operator.getClass();
                this.op_ = operator.getNumber();
                onChanged();
                return this;
            }

            public Builder setOpValue(int i2) {
                this.op_ = i2;
                onChanged();
                return this;
            }

            public Builder setPath(int i2, String str) {
                str.getClass();
                ensurePathIsMutable();
                this.path_.set(i2, str);
                onChanged();
                return this;
            }

            public Builder setValues(int i2, Value.Builder builder) {
                t4 t4Var = this.valuesBuilder_;
                if (t4Var != null) {
                    t4Var.s(i2, builder.build());
                    return this;
                }
                ensureValuesIsMutable();
                this.values_.set(i2, builder.build());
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
            public Rule mo387getDefaultInstanceForType() {
                return Rule.getDefaultInstance();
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

            public Value.Builder addValuesBuilder(int i2) {
                return (Value.Builder) getValuesFieldBuilder().b(i2, Value.getDefaultInstance());
            }

            private Builder(e3 e3Var) {
                super(e3Var);
                this.path_ = hq5.c;
                this.op_ = 0;
                this.values_ = Collections.EMPTY_LIST;
                this.missing_ = 0;
                maybeForceBuilderInitialization();
            }

            public Builder addValues(int i2, Value value) {
                t4 t4Var = this.valuesBuilder_;
                if (t4Var == null) {
                    value.getClass();
                    ensureValuesIsMutable();
                    this.values_.add(i2, value);
                    onChanged();
                    return this;
                }
                t4Var.d(i2, value);
                return this;
            }

            public Builder setValues(int i2, Value value) {
                t4 t4Var = this.valuesBuilder_;
                if (t4Var == null) {
                    value.getClass();
                    ensureValuesIsMutable();
                    this.values_.set(i2, value);
                    onChanged();
                    return this;
                }
                t4Var.s(i2, value);
                return this;
            }

            public Builder addValues(Value value) {
                t4 t4Var = this.valuesBuilder_;
                if (t4Var == null) {
                    value.getClass();
                    ensureValuesIsMutable();
                    this.values_.add(value);
                    onChanged();
                    return this;
                }
                t4Var.e(value);
                return this;
            }

            public Builder addValues(int i2, Value.Builder builder) {
                t4 t4Var = this.valuesBuilder_;
                if (t4Var == null) {
                    ensureValuesIsMutable();
                    this.values_.add(i2, builder.build());
                    onChanged();
                    return this;
                }
                t4Var.d(i2, builder.build());
                return this;
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof Rule) {
                    return mergeFrom((Rule) message);
                }
                super.mergeFrom(message);
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0023  */
            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
                Rule rule = null;
                try {
                    try {
                        Rule rule2 = (Rule) Rule.PARSER.parsePartialFrom(jVar, a2Var);
                        if (rule2 != null) {
                            mergeFrom(rule2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        Rule rule3 = (Rule) e.getUnfinishedMessage();
                        try {
                            throw e.unwrapIOException();
                        } catch (Throwable th) {
                            th = th;
                            rule = rule3;
                            if (rule != null) {
                                mergeFrom(rule);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (rule != null) {
                        mergeFrom(rule);
                    }
                    throw th;
                }
            }
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.RuleOrBuilder
        public ob8 getPathList() {
            return this.path_;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        public Rule mo387getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        public static Rule parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (Rule) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
        }

        public static Rule parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
            return (Rule) PARSER.parseFrom(byteBuffer, a2Var);
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Rule parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Rule) PARSER.parseFrom(byteString);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Rule parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
            return (Rule) PARSER.parseFrom(byteString, a2Var);
        }

        public static Rule parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Rule) PARSER.parseFrom(bArr);
        }

        public static Rule parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
            return (Rule) PARSER.parseFrom(bArr, a2Var);
        }

        public static Rule parseFrom(InputStream inputStream) throws IOException {
            return (Rule) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Rule parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (Rule) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
        }

        public static Rule parseFrom(j jVar) throws IOException {
            return (Rule) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
        }

        public static Rule parseFrom(j jVar, a2 a2Var) throws IOException {
            return (Rule) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
        }

        private Rule(d3 d3Var) {
            super(d3Var);
            this.memoizedIsInitialized = (byte) -1;
        }

        private Rule() {
            this.memoizedIsInitialized = (byte) -1;
            this.path_ = hq5.c;
            this.op_ = 0;
            this.values_ = Collections.EMPTY_LIST;
            this.missing_ = 0;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Value extends GeneratedMessageV3 implements ValueOrBuilder {
        public static final int BOOL_VALUE_FIELD_NUMBER = 3;
        public static final int DOUBLE_VALUE_FIELD_NUMBER = 4;
        public static final int INT_VALUE_FIELD_NUMBER = 2;
        public static final int STRING_VALUE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int kindCase_;
        private Object kind_;
        private byte memoizedIsInitialized;
        private static final Value DEFAULT_INSTANCE = new Value();
        private static final il7 PARSER = new g2() { // from class: io.bidmachine.protobuf.sdk.Monitor.Value.1
            @Override // defpackage.il7
            public Value parsePartialFrom(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
                return new Value(jVar, a2Var);
            }
        };

        private Value(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
            this();
            a2Var.getClass();
            i5 i5VarB = k5.b();
            boolean z = false;
            while (!z) {
                try {
                    try {
                        int iF = jVar.F();
                        if (iF != 0) {
                            if (iF == 10) {
                                String strE = jVar.E();
                                this.kindCase_ = 1;
                                this.kind_ = strE;
                            } else if (iF == 16) {
                                this.kindCase_ = 2;
                                this.kind_ = Long.valueOf(jVar.u());
                            } else if (iF == 24) {
                                this.kindCase_ = 3;
                                this.kind_ = Boolean.valueOf(jVar.l());
                            } else if (iF == 33) {
                                this.kindCase_ = 4;
                                this.kind_ = Double.valueOf(jVar.n());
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

        public static Value getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Value_descriptor;
        }

        public static Builder newBuilder(Value value) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(value);
        }

        public static Value parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Value) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Value parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Value) PARSER.parseFrom(byteBuffer);
        }

        public static il7 parser() {
            return PARSER;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Value)) {
                return super.equals(obj);
            }
            Value value = (Value) obj;
            if (!getKindCase().equals(value.getKindCase())) {
                return false;
            }
            int i2 = this.kindCase_;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4 && Double.doubleToLongBits(getDoubleValue()) != Double.doubleToLongBits(value.getDoubleValue())) {
                            return false;
                        }
                    } else if (getBoolValue() != value.getBoolValue()) {
                        return false;
                    }
                } else if (getIntValue() != value.getIntValue()) {
                    return false;
                }
            } else if (!getStringValue().equals(value.getStringValue())) {
                return false;
            }
            return this.unknownFields.equals(value.unknownFields);
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ValueOrBuilder
        public boolean getBoolValue() {
            if (this.kindCase_ == 3) {
                return ((Boolean) this.kind_).booleanValue();
            }
            return false;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ValueOrBuilder
        public double getDoubleValue() {
            if (this.kindCase_ == 4) {
                return ((Double) this.kind_).doubleValue();
            }
            return 0.0d;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ValueOrBuilder
        public long getIntValue() {
            if (this.kindCase_ == 2) {
                return ((Long) this.kind_).longValue();
            }
            return 0L;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ValueOrBuilder
        public KindCase getKindCase() {
            return KindCase.forNumber(this.kindCase_);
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
            int iComputeStringSize = this.kindCase_ == 1 ? GeneratedMessageV3.computeStringSize(1, this.kind_) : 0;
            if (this.kindCase_ == 2) {
                iComputeStringSize += n.n(2, ((Long) this.kind_).longValue());
            }
            if (this.kindCase_ == 3) {
                ((Boolean) this.kind_).getClass();
                iComputeStringSize += n.c(3);
            }
            if (this.kindCase_ == 4) {
                ((Double) this.kind_).getClass();
                iComputeStringSize += n.f(4);
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iComputeStringSize;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ValueOrBuilder
        public String getStringValue() {
            Object obj = this.kindCase_ == 1 ? this.kind_ : "";
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            if (this.kindCase_ == 1) {
                this.kind_ = stringUtf8;
            }
            return stringUtf8;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ValueOrBuilder
        public ByteString getStringValueBytes() {
            Object obj = this.kindCase_ == 1 ? this.kind_ : "";
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            if (this.kindCase_ == 1) {
                this.kind_ = byteStringCopyFromUtf8;
            }
            return byteStringCopyFromUtf8;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
        public final k5 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ValueOrBuilder
        public boolean hasBoolValue() {
            return this.kindCase_ == 3;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ValueOrBuilder
        public boolean hasDoubleValue() {
            return this.kindCase_ == 4;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ValueOrBuilder
        public boolean hasIntValue() {
            return this.kindCase_ == 2;
        }

        @Override // io.bidmachine.protobuf.sdk.Monitor.ValueOrBuilder
        public boolean hasStringValue() {
            return this.kindCase_ == 1;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public int hashCode() {
            int iB;
            int iHashCode;
            int i2 = this.memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode2 = getDescriptor().hashCode() + 779;
            int i3 = this.kindCase_;
            if (i3 == 1) {
                iB = k5c.b(iHashCode2, 37, 1, 53);
                iHashCode = getStringValue().hashCode();
            } else if (i3 == 2) {
                iB = k5c.b(iHashCode2, 37, 2, 53);
                iHashCode = w3.d(getIntValue());
            } else {
                if (i3 != 3) {
                    if (i3 == 4) {
                        iB = k5c.b(iHashCode2, 37, 4, 53);
                        iHashCode = w3.d(Double.doubleToLongBits(getDoubleValue()));
                    }
                    int iHashCode3 = this.unknownFields.a.hashCode() + (iHashCode2 * 29);
                    this.memoizedHashCode = iHashCode3;
                    return iHashCode3;
                }
                iB = k5c.b(iHashCode2, 37, 3, 53);
                iHashCode = w3.c(getBoolValue());
            }
            iHashCode2 = iB + iHashCode;
            int iHashCode4 = this.unknownFields.a.hashCode() + (iHashCode2 * 29);
            this.memoizedHashCode = iHashCode4;
            return iHashCode4;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public t3 internalGetFieldAccessorTable() {
            t3 t3Var = SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Value_fieldAccessorTable;
            t3Var.c(Value.class, Builder.class);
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
            return new Value();
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public void writeTo(n nVar) throws IOException {
            if (this.kindCase_ == 1) {
                GeneratedMessageV3.writeString(nVar, 1, this.kind_);
            }
            if (this.kindCase_ == 2) {
                nVar.W(2, ((Long) this.kind_).longValue());
            }
            if (this.kindCase_ == 3) {
                nVar.B(3, ((Boolean) this.kind_).booleanValue());
            }
            if (this.kindCase_ == 4) {
                nVar.F(4, ((Double) this.kind_).doubleValue());
            }
            this.unknownFields.writeTo(nVar);
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class Builder extends d3 implements ValueOrBuilder {
            private int kindCase_;
            private Object kind_;

            private Builder() {
                super(null);
                this.kindCase_ = 0;
                maybeForceBuilderInitialization();
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Value_descriptor;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Value build() {
                Value valueBuildPartial = buildPartial();
                if (valueBuildPartial.isInitialized()) {
                    return valueBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) valueBuildPartial);
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Value buildPartial() {
                Value value = new Value(this);
                if (this.kindCase_ == 1) {
                    value.kind_ = this.kind_;
                }
                if (this.kindCase_ == 2) {
                    value.kind_ = this.kind_;
                }
                if (this.kindCase_ == 3) {
                    value.kind_ = this.kind_;
                }
                if (this.kindCase_ == 4) {
                    value.kind_ = this.kind_;
                }
                value.kindCase_ = this.kindCase_;
                onBuilt();
                return value;
            }

            @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Builder clear() {
                super.clear();
                this.kindCase_ = 0;
                this.kind_ = null;
                return this;
            }

            public Builder clearBoolValue() {
                if (this.kindCase_ == 3) {
                    this.kindCase_ = 0;
                    this.kind_ = null;
                    onChanged();
                }
                return this;
            }

            public Builder clearDoubleValue() {
                if (this.kindCase_ == 4) {
                    this.kindCase_ = 0;
                    this.kind_ = null;
                    onChanged();
                }
                return this;
            }

            public Builder clearIntValue() {
                if (this.kindCase_ == 2) {
                    this.kindCase_ = 0;
                    this.kind_ = null;
                    onChanged();
                }
                return this;
            }

            public Builder clearKind() {
                this.kindCase_ = 0;
                this.kind_ = null;
                onChanged();
                return this;
            }

            public Builder clearStringValue() {
                if (this.kindCase_ == 1) {
                    this.kindCase_ = 0;
                    this.kind_ = null;
                    onChanged();
                }
                return this;
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clone */
            public Builder mo379clone() {
                return (Builder) super.mo379clone();
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ValueOrBuilder
            public boolean getBoolValue() {
                if (this.kindCase_ == 3) {
                    return ((Boolean) this.kind_).booleanValue();
                }
                return false;
            }

            @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Value_descriptor;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ValueOrBuilder
            public double getDoubleValue() {
                if (this.kindCase_ == 4) {
                    return ((Double) this.kind_).doubleValue();
                }
                return 0.0d;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ValueOrBuilder
            public long getIntValue() {
                if (this.kindCase_ == 2) {
                    return ((Long) this.kind_).longValue();
                }
                return 0L;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ValueOrBuilder
            public KindCase getKindCase() {
                return KindCase.forNumber(this.kindCase_);
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ValueOrBuilder
            public String getStringValue() {
                Object obj = this.kindCase_ == 1 ? this.kind_ : "";
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                if (this.kindCase_ == 1) {
                    this.kind_ = stringUtf8;
                }
                return stringUtf8;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ValueOrBuilder
            public ByteString getStringValueBytes() {
                Object obj = this.kindCase_ == 1 ? this.kind_ : "";
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                if (this.kindCase_ == 1) {
                    this.kind_ = byteStringCopyFromUtf8;
                }
                return byteStringCopyFromUtf8;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ValueOrBuilder
            public boolean hasBoolValue() {
                return this.kindCase_ == 3;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ValueOrBuilder
            public boolean hasDoubleValue() {
                return this.kindCase_ == 4;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ValueOrBuilder
            public boolean hasIntValue() {
                return this.kindCase_ == 2;
            }

            @Override // io.bidmachine.protobuf.sdk.Monitor.ValueOrBuilder
            public boolean hasStringValue() {
                return this.kindCase_ == 1;
            }

            @Override // com.explorestack.protobuf.d3
            public t3 internalGetFieldAccessorTable() {
                t3 t3Var = SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_Value_fieldAccessorTable;
                t3Var.c(Value.class, Builder.class);
                return t3Var;
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeFrom(Value value) {
                if (value == Value.getDefaultInstance()) {
                    return this;
                }
                int i2 = AnonymousClass2.$SwitchMap$io$bidmachine$protobuf$sdk$Monitor$Value$KindCase[value.getKindCase().ordinal()];
                if (i2 == 1) {
                    this.kindCase_ = 1;
                    this.kind_ = value.kind_;
                    onChanged();
                } else if (i2 == 2) {
                    setIntValue(value.getIntValue());
                } else if (i2 == 3) {
                    setBoolValue(value.getBoolValue());
                } else if (i2 == 4) {
                    setDoubleValue(value.getDoubleValue());
                }
                mergeUnknownFields(((GeneratedMessageV3) value).unknownFields);
                onChanged();
                return this;
            }

            @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
            public final Builder mergeUnknownFields(k5 k5Var) {
                return (Builder) super.mergeUnknownFields(k5Var);
            }

            public Builder setBoolValue(boolean z) {
                this.kindCase_ = 3;
                this.kind_ = Boolean.valueOf(z);
                onChanged();
                return this;
            }

            public Builder setDoubleValue(double d) {
                this.kindCase_ = 4;
                this.kind_ = Double.valueOf(d);
                onChanged();
                return this;
            }

            public Builder setIntValue(long j) {
                this.kindCase_ = 2;
                this.kind_ = Long.valueOf(j);
                onChanged();
                return this;
            }

            public Builder setStringValue(String str) {
                str.getClass();
                this.kindCase_ = 1;
                this.kind_ = str;
                onChanged();
                return this;
            }

            public Builder setStringValueBytes(ByteString byteString) {
                byteString.getClass();
                b.checkByteStringIsUtf8(byteString);
                this.kindCase_ = 1;
                this.kind_ = byteString;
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
            public Value mo387getDefaultInstanceForType() {
                return Value.getDefaultInstance();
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
                this.kindCase_ = 0;
                maybeForceBuilderInitialization();
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof Value) {
                    return mergeFrom((Value) message);
                }
                super.mergeFrom(message);
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0023  */
            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
                Value value = null;
                try {
                    try {
                        Value value2 = (Value) Value.PARSER.parsePartialFrom(jVar, a2Var);
                        if (value2 != null) {
                            mergeFrom(value2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        Value value3 = (Value) e.getUnfinishedMessage();
                        try {
                            throw e.unwrapIOException();
                        } catch (Throwable th) {
                            th = th;
                            value = value3;
                            if (value != null) {
                                mergeFrom(value);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (value != null) {
                        mergeFrom(value);
                    }
                    throw th;
                }
            }
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        public Value mo387getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public enum KindCase implements u35 {
            STRING_VALUE(1),
            INT_VALUE(2),
            BOOL_VALUE(3),
            DOUBLE_VALUE(4),
            KIND_NOT_SET(0);

            private final int value;

            KindCase(int i2) {
                this.value = i2;
            }

            public static KindCase forNumber(int i2) {
                if (i2 == 0) {
                    return KIND_NOT_SET;
                }
                if (i2 == 1) {
                    return STRING_VALUE;
                }
                if (i2 == 2) {
                    return INT_VALUE;
                }
                if (i2 == 3) {
                    return BOOL_VALUE;
                }
                if (i2 != 4) {
                    return null;
                }
                return DOUBLE_VALUE;
            }

            @Override // defpackage.u35
            public int getNumber() {
                return this.value;
            }

            @Deprecated
            public static KindCase valueOf(int i2) {
                return forNumber(i2);
            }
        }

        public static Value parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (Value) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
        }

        public static Value parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
            return (Value) PARSER.parseFrom(byteBuffer, a2Var);
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Value parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Value) PARSER.parseFrom(byteString);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Value parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
            return (Value) PARSER.parseFrom(byteString, a2Var);
        }

        public static Value parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Value) PARSER.parseFrom(bArr);
        }

        public static Value parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
            return (Value) PARSER.parseFrom(bArr, a2Var);
        }

        public static Value parseFrom(InputStream inputStream) throws IOException {
            return (Value) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Value parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (Value) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
        }

        public static Value parseFrom(j jVar) throws IOException {
            return (Value) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
        }

        public static Value parseFrom(j jVar, a2 a2Var) throws IOException {
            return (Value) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
        }

        private Value(d3 d3Var) {
            super(d3Var);
            this.kindCase_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        private Value() {
            this.kindCase_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder extends d3 implements MonitorOrBuilder {
        private int bitField0_;
        private Object name_;
        private t4 recordsBuilder_;
        private List<Record> records_;

        private Builder() {
            super(null);
            this.name_ = "";
            this.records_ = Collections.EMPTY_LIST;
            maybeForceBuilderInitialization();
        }

        private void ensureRecordsIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.records_ = new ArrayList(this.records_);
                this.bitField0_ |= 1;
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_descriptor;
        }

        private t4 getRecordsFieldBuilder() {
            if (this.recordsBuilder_ == null) {
                this.recordsBuilder_ = new t4(this.records_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                this.records_ = null;
            }
            return this.recordsBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                getRecordsFieldBuilder();
            }
        }

        public Builder addAllRecords(Iterable<? extends Record> iterable) {
            t4 t4Var = this.recordsBuilder_;
            if (t4Var != null) {
                t4Var.a(iterable);
                return this;
            }
            ensureRecordsIsMutable();
            a.addAll((Iterable) iterable, (List) this.records_);
            onChanged();
            return this;
        }

        public Builder addRecords(Record.Builder builder) {
            t4 t4Var = this.recordsBuilder_;
            if (t4Var != null) {
                t4Var.e(builder.build());
                return this;
            }
            ensureRecordsIsMutable();
            this.records_.add(builder.build());
            onChanged();
            return this;
        }

        public Record.Builder addRecordsBuilder() {
            return (Record.Builder) getRecordsFieldBuilder().c(Record.getDefaultInstance());
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Monitor build() {
            Monitor monitorBuildPartial = buildPartial();
            if (monitorBuildPartial.isInitialized()) {
                return monitorBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) monitorBuildPartial);
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Monitor buildPartial() {
            Monitor monitor = new Monitor(this);
            monitor.name_ = this.name_;
            t4 t4Var = this.recordsBuilder_;
            if (t4Var == null) {
                if ((this.bitField0_ & 1) != 0) {
                    this.records_ = Collections.unmodifiableList(this.records_);
                    this.bitField0_ &= -2;
                }
                monitor.records_ = this.records_;
            } else {
                monitor.records_ = t4Var.f();
            }
            onBuilt();
            return monitor;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Builder clear() {
            super.clear();
            this.name_ = "";
            t4 t4Var = this.recordsBuilder_;
            if (t4Var != null) {
                t4Var.g();
                return this;
            }
            this.records_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -2;
            return this;
        }

        public Builder clearName() {
            this.name_ = Monitor.getDefaultInstance().getName();
            onChanged();
            return this;
        }

        public Builder clearRecords() {
            t4 t4Var = this.recordsBuilder_;
            if (t4Var != null) {
                t4Var.g();
                return this;
            }
            this.records_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder
        /* JADX INFO: renamed from: clone */
        public Builder mo379clone() {
            return (Builder) super.mo379clone();
        }

        @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_descriptor;
        }

        @Override // io.bidmachine.protobuf.sdk.MonitorOrBuilder
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.name_ = stringUtf8;
            return stringUtf8;
        }

        @Override // io.bidmachine.protobuf.sdk.MonitorOrBuilder
        public ByteString getNameBytes() {
            Object obj = this.name_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.name_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // io.bidmachine.protobuf.sdk.MonitorOrBuilder
        public Record getRecords(int i2) {
            t4 t4Var = this.recordsBuilder_;
            return t4Var == null ? this.records_.get(i2) : (Record) t4Var.l(i2, false);
        }

        public Record.Builder getRecordsBuilder(int i2) {
            return (Record.Builder) getRecordsFieldBuilder().j(i2);
        }

        public List<Record.Builder> getRecordsBuilderList() {
            return getRecordsFieldBuilder().k();
        }

        @Override // io.bidmachine.protobuf.sdk.MonitorOrBuilder
        public int getRecordsCount() {
            t4 t4Var = this.recordsBuilder_;
            return t4Var == null ? this.records_.size() : t4Var.b.size();
        }

        @Override // io.bidmachine.protobuf.sdk.MonitorOrBuilder
        public List<Record> getRecordsList() {
            t4 t4Var = this.recordsBuilder_;
            return t4Var == null ? Collections.unmodifiableList(this.records_) : t4Var.m();
        }

        @Override // io.bidmachine.protobuf.sdk.MonitorOrBuilder
        public RecordOrBuilder getRecordsOrBuilder(int i2) {
            t4 t4Var = this.recordsBuilder_;
            return t4Var == null ? this.records_.get(i2) : (RecordOrBuilder) t4Var.n(i2);
        }

        @Override // io.bidmachine.protobuf.sdk.MonitorOrBuilder
        public List<? extends RecordOrBuilder> getRecordsOrBuilderList() {
            t4 t4Var = this.recordsBuilder_;
            return t4Var != null ? t4Var.o() : Collections.unmodifiableList(this.records_);
        }

        @Override // com.explorestack.protobuf.d3
        public t3 internalGetFieldAccessorTable() {
            t3 t3Var = SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Monitor_fieldAccessorTable;
            t3Var.c(Monitor.class, Builder.class);
            return t3Var;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeFrom(Monitor monitor) {
            if (monitor == Monitor.getDefaultInstance()) {
                return this;
            }
            if (!monitor.getName().isEmpty()) {
                this.name_ = monitor.name_;
                onChanged();
            }
            if (this.recordsBuilder_ == null) {
                if (!monitor.records_.isEmpty()) {
                    if (this.records_.isEmpty()) {
                        this.records_ = monitor.records_;
                        this.bitField0_ &= -2;
                    } else {
                        ensureRecordsIsMutable();
                        this.records_.addAll(monitor.records_);
                    }
                    onChanged();
                }
            } else if (!monitor.records_.isEmpty()) {
                boolean zIsEmpty = this.recordsBuilder_.b.isEmpty();
                t4 t4Var = this.recordsBuilder_;
                if (zIsEmpty) {
                    t4Var.a = null;
                    this.recordsBuilder_ = null;
                    this.records_ = monitor.records_;
                    this.bitField0_ &= -2;
                    this.recordsBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getRecordsFieldBuilder() : null;
                } else {
                    t4Var.a(monitor.records_);
                }
            }
            mergeUnknownFields(((GeneratedMessageV3) monitor).unknownFields);
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public final Builder mergeUnknownFields(k5 k5Var) {
            return (Builder) super.mergeUnknownFields(k5Var);
        }

        public Builder removeRecords(int i2) {
            t4 t4Var = this.recordsBuilder_;
            if (t4Var != null) {
                t4Var.r(i2);
                return this;
            }
            ensureRecordsIsMutable();
            this.records_.remove(i2);
            onChanged();
            return this;
        }

        public Builder setName(String str) {
            str.getClass();
            this.name_ = str;
            onChanged();
            return this;
        }

        public Builder setNameBytes(ByteString byteString) {
            byteString.getClass();
            b.checkByteStringIsUtf8(byteString);
            this.name_ = byteString;
            onChanged();
            return this;
        }

        public Builder setRecords(int i2, Record.Builder builder) {
            t4 t4Var = this.recordsBuilder_;
            if (t4Var != null) {
                t4Var.s(i2, builder.build());
                return this;
            }
            ensureRecordsIsMutable();
            this.records_.set(i2, builder.build());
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
        public Monitor mo387getDefaultInstanceForType() {
            return Monitor.getDefaultInstance();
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

        public Record.Builder addRecordsBuilder(int i2) {
            return (Record.Builder) getRecordsFieldBuilder().b(i2, Record.getDefaultInstance());
        }

        private Builder(e3 e3Var) {
            super(e3Var);
            this.name_ = "";
            this.records_ = Collections.EMPTY_LIST;
            maybeForceBuilderInitialization();
        }

        public Builder addRecords(int i2, Record record) {
            t4 t4Var = this.recordsBuilder_;
            if (t4Var == null) {
                record.getClass();
                ensureRecordsIsMutable();
                this.records_.add(i2, record);
                onChanged();
                return this;
            }
            t4Var.d(i2, record);
            return this;
        }

        public Builder setRecords(int i2, Record record) {
            t4 t4Var = this.recordsBuilder_;
            if (t4Var == null) {
                record.getClass();
                ensureRecordsIsMutable();
                this.records_.set(i2, record);
                onChanged();
                return this;
            }
            t4Var.s(i2, record);
            return this;
        }

        public Builder addRecords(Record record) {
            t4 t4Var = this.recordsBuilder_;
            if (t4Var == null) {
                record.getClass();
                ensureRecordsIsMutable();
                this.records_.add(record);
                onChanged();
                return this;
            }
            t4Var.e(record);
            return this;
        }

        public Builder addRecords(int i2, Record.Builder builder) {
            t4 t4Var = this.recordsBuilder_;
            if (t4Var == null) {
                ensureRecordsIsMutable();
                this.records_.add(i2, builder.build());
                onChanged();
                return this;
            }
            t4Var.d(i2, builder.build());
            return this;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof Monitor) {
                return mergeFrom((Monitor) message);
            }
            super.mergeFrom(message);
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0023  */
        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
            Monitor monitor = null;
            try {
                try {
                    Monitor monitor2 = (Monitor) Monitor.PARSER.parsePartialFrom(jVar, a2Var);
                    if (monitor2 != null) {
                        mergeFrom(monitor2);
                    }
                    return this;
                } catch (InvalidProtocolBufferException e) {
                    Monitor monitor3 = (Monitor) e.getUnfinishedMessage();
                    try {
                        throw e.unwrapIOException();
                    } catch (Throwable th) {
                        th = th;
                        monitor = monitor3;
                        if (monitor != null) {
                            mergeFrom(monitor);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (monitor != null) {
                    mergeFrom(monitor);
                }
                throw th;
            }
        }
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public Monitor mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    public static Monitor parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (Monitor) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static Monitor parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (Monitor) PARSER.parseFrom(byteBuffer, a2Var);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static Monitor parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Monitor) PARSER.parseFrom(byteString);
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Monitor parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (Monitor) PARSER.parseFrom(byteString, a2Var);
    }

    public static Monitor parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Monitor) PARSER.parseFrom(bArr);
    }

    public static Monitor parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (Monitor) PARSER.parseFrom(bArr, a2Var);
    }

    public static Monitor parseFrom(InputStream inputStream) throws IOException {
        return (Monitor) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static Monitor parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (Monitor) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static Monitor parseFrom(j jVar) throws IOException {
        return (Monitor) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    public static Monitor parseFrom(j jVar, a2 a2Var) throws IOException {
        return (Monitor) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum MissingBehavior implements p4 {
        MISSING_UNSPECIFIED(0),
        FAIL(1),
        PASS(2),
        UNRECOGNIZED(-1);

        public static final int FAIL_VALUE = 1;
        public static final int MISSING_UNSPECIFIED_VALUE = 0;
        public static final int PASS_VALUE = 2;
        private final int value;
        private static final w35 internalValueMap = new w35() { // from class: io.bidmachine.protobuf.sdk.Monitor.MissingBehavior.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public MissingBehavior m792findValueByNumber(int i2) {
                return MissingBehavior.forNumber(i2);
            }
        };
        private static final MissingBehavior[] VALUES = values();

        MissingBehavior(int i2) {
            this.value = i2;
        }

        public static MissingBehavior forNumber(int i2) {
            if (i2 == 0) {
                return MISSING_UNSPECIFIED;
            }
            if (i2 == 1) {
                return FAIL;
            }
            if (i2 != 2) {
                return null;
            }
            return PASS;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return Monitor.getDescriptor().getEnumTypes().get(1);
        }

        public static w35 internalGetValueMap() {
            return internalValueMap;
        }

        public static MissingBehavior valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            zg0.p("EnumValueDescriptor is not for this type.");
            return null;
        }

        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return getDescriptor();
        }

        @Override // defpackage.u35
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            zg0.p("Can't get the number of an unknown enum value.");
            return 0;
        }

        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            if (this != UNRECOGNIZED) {
                return getDescriptor().getValues().get(ordinal());
            }
            j2b.h("Can't get the descriptor of an unrecognized enum value.");
            return null;
        }

        @Deprecated
        public static MissingBehavior valueOf(int i2) {
            return forNumber(i2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum Operator implements p4 {
        OP_UNSPECIFIED(0),
        IN(1),
        NOT_IN(2),
        EQ(3),
        NEQ(4),
        EXISTS(5),
        NOT_EXISTS(6),
        GREATER_THAN(7),
        GREATER_THAN_OR_EQUAL(8),
        LESS_THAN(9),
        LESS_THAN_OR_EQUAL(10),
        UNRECOGNIZED(-1);

        public static final int EQ_VALUE = 3;
        public static final int EXISTS_VALUE = 5;
        public static final int GREATER_THAN_OR_EQUAL_VALUE = 8;
        public static final int GREATER_THAN_VALUE = 7;
        public static final int IN_VALUE = 1;
        public static final int LESS_THAN_OR_EQUAL_VALUE = 10;
        public static final int LESS_THAN_VALUE = 9;
        public static final int NEQ_VALUE = 4;
        public static final int NOT_EXISTS_VALUE = 6;
        public static final int NOT_IN_VALUE = 2;
        public static final int OP_UNSPECIFIED_VALUE = 0;
        private final int value;
        private static final w35 internalValueMap = new w35() { // from class: io.bidmachine.protobuf.sdk.Monitor.Operator.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public Operator m793findValueByNumber(int i2) {
                return Operator.forNumber(i2);
            }
        };
        private static final Operator[] VALUES = values();

        Operator(int i2) {
            this.value = i2;
        }

        public static Operator forNumber(int i2) {
            switch (i2) {
                case 0:
                    return OP_UNSPECIFIED;
                case 1:
                    return IN;
                case 2:
                    return NOT_IN;
                case 3:
                    return EQ;
                case 4:
                    return NEQ;
                case 5:
                    return EXISTS;
                case 6:
                    return NOT_EXISTS;
                case 7:
                    return GREATER_THAN;
                case 8:
                    return GREATER_THAN_OR_EQUAL;
                case 9:
                    return LESS_THAN;
                case 10:
                    return LESS_THAN_OR_EQUAL;
                default:
                    return null;
            }
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return Monitor.getDescriptor().getEnumTypes().get(0);
        }

        public static w35 internalGetValueMap() {
            return internalValueMap;
        }

        public static Operator valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            zg0.p("EnumValueDescriptor is not for this type.");
            return null;
        }

        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return getDescriptor();
        }

        @Override // defpackage.u35
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            zg0.p("Can't get the number of an unknown enum value.");
            return 0;
        }

        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            if (this != UNRECOGNIZED) {
                return getDescriptor().getValues().get(ordinal());
            }
            j2b.h("Can't get the descriptor of an unrecognized enum value.");
            return null;
        }

        @Deprecated
        public static Operator valueOf(int i2) {
            return forNumber(i2);
        }
    }

    private Monitor(d3 d3Var) {
        super(d3Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    private Monitor() {
        this.memoizedIsInitialized = (byte) -1;
        this.name_ = "";
        this.records_ = Collections.EMPTY_LIST;
    }
}
