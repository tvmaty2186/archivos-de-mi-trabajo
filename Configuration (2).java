package io.bidmachine.protobuf.sdk;

import com.explorestack.protobuf.AbstractMessage;
import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.GeneratedMessageV3;
import com.explorestack.protobuf.InvalidProtocolBufferException;
import com.explorestack.protobuf.Message;
import com.explorestack.protobuf.StringValue;
import com.explorestack.protobuf.a;
import com.explorestack.protobuf.a2;
import com.explorestack.protobuf.d3;
import com.explorestack.protobuf.e3;
import com.explorestack.protobuf.i5;
import com.explorestack.protobuf.j;
import com.explorestack.protobuf.k5;
import com.explorestack.protobuf.n;
import com.explorestack.protobuf.t3;
import com.explorestack.protobuf.t4;
import com.explorestack.protobuf.y4;
import defpackage.do3;
import defpackage.g2;
import defpackage.il7;
import defpackage.k5c;
import defpackage.v64;
import defpackage.xy9;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class Configuration extends GeneratedMessageV3 implements ConfigurationOrBuilder {
    public static final int BPK_FIELD_NUMBER = 3;
    public static final int MONITORS_FIELD_NUMBER = 1;
    public static final int READERS_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private StringValue bpk_;
    private byte memoizedIsInitialized;
    private List<Monitor.Configuration> monitors_;
    private List<Reader.Configuration> readers_;
    private static final Configuration DEFAULT_INSTANCE = new Configuration();
    private static final il7 PARSER = new g2() { // from class: io.bidmachine.protobuf.sdk.Configuration.1
        @Override // defpackage.il7
        public Configuration parsePartialFrom(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
            return new Configuration(jVar, a2Var);
        }
    };

    private Configuration(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
        this();
        a2Var.getClass();
        i5 i5VarB = k5.b();
        boolean z = false;
        int i2 = 0;
        while (!z) {
            try {
                try {
                    try {
                        int iF = jVar.F();
                        if (iF != 0) {
                            if (iF == 10) {
                                if ((i2 & 1) == 0) {
                                    this.monitors_ = new ArrayList();
                                    i2 |= 1;
                                }
                                this.monitors_.add((Monitor.Configuration) jVar.v(Monitor.Configuration.parser(), a2Var));
                            } else if (iF == 18) {
                                if ((i2 & 2) == 0) {
                                    this.readers_ = new ArrayList();
                                    i2 |= 2;
                                }
                                this.readers_.add((Reader.Configuration) jVar.v(Reader.Configuration.parser(), a2Var));
                            } else if (iF == 26) {
                                StringValue stringValue = this.bpk_;
                                StringValue.Builder builder = stringValue != null ? stringValue.toBuilder() : null;
                                StringValue stringValue2 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                                this.bpk_ = stringValue2;
                                if (builder != null) {
                                    builder.mergeFrom(stringValue2);
                                    this.bpk_ = builder.buildPartial();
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
                if ((i2 & 1) != 0) {
                    this.monitors_ = Collections.unmodifiableList(this.monitors_);
                }
                if ((i2 & 2) != 0) {
                    this.readers_ = Collections.unmodifiableList(this.readers_);
                }
                this.unknownFields = i5VarB.build();
                makeExtensionsImmutable();
                throw th;
            }
        }
        if ((i2 & 1) != 0) {
            this.monitors_ = Collections.unmodifiableList(this.monitors_);
        }
        if ((i2 & 2) != 0) {
            this.readers_ = Collections.unmodifiableList(this.readers_);
        }
        this.unknownFields = i5VarB.build();
        makeExtensionsImmutable();
    }

    public static Configuration getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Configuration_descriptor;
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
        if (getMonitorsList().equals(configuration.getMonitorsList()) && getReadersList().equals(configuration.getReadersList()) && hasBpk() == configuration.hasBpk()) {
            return (!hasBpk() || getBpk().equals(configuration.getBpk())) && this.unknownFields.equals(configuration.unknownFields);
        }
        return false;
    }

    @Override // io.bidmachine.protobuf.sdk.ConfigurationOrBuilder
    public StringValue getBpk() {
        StringValue stringValue = this.bpk_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.ConfigurationOrBuilder
    public xy9 getBpkOrBuilder() {
        return getBpk();
    }

    @Override // io.bidmachine.protobuf.sdk.ConfigurationOrBuilder
    public Monitor.Configuration getMonitors(int i2) {
        return this.monitors_.get(i2);
    }

    @Override // io.bidmachine.protobuf.sdk.ConfigurationOrBuilder
    public int getMonitorsCount() {
        return this.monitors_.size();
    }

    @Override // io.bidmachine.protobuf.sdk.ConfigurationOrBuilder
    public List<Monitor.Configuration> getMonitorsList() {
        return this.monitors_;
    }

    @Override // io.bidmachine.protobuf.sdk.ConfigurationOrBuilder
    public Monitor.ConfigurationOrBuilder getMonitorsOrBuilder(int i2) {
        return this.monitors_.get(i2);
    }

    @Override // io.bidmachine.protobuf.sdk.ConfigurationOrBuilder
    public List<? extends Monitor.ConfigurationOrBuilder> getMonitorsOrBuilderList() {
        return this.monitors_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public il7 getParserForType() {
        return PARSER;
    }

    @Override // io.bidmachine.protobuf.sdk.ConfigurationOrBuilder
    public Reader.Configuration getReaders(int i2) {
        return this.readers_.get(i2);
    }

    @Override // io.bidmachine.protobuf.sdk.ConfigurationOrBuilder
    public int getReadersCount() {
        return this.readers_.size();
    }

    @Override // io.bidmachine.protobuf.sdk.ConfigurationOrBuilder
    public List<Reader.Configuration> getReadersList() {
        return this.readers_;
    }

    @Override // io.bidmachine.protobuf.sdk.ConfigurationOrBuilder
    public Reader.ConfigurationOrBuilder getReadersOrBuilder(int i2) {
        return this.readers_.get(i2);
    }

    @Override // io.bidmachine.protobuf.sdk.ConfigurationOrBuilder
    public List<? extends Reader.ConfigurationOrBuilder> getReadersOrBuilderList() {
        return this.readers_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public int getSerializedSize() {
        int i2 = this.memoizedSize;
        if (i2 != -1) {
            return i2;
        }
        int iO = 0;
        for (int i3 = 0; i3 < this.monitors_.size(); i3++) {
            iO += n.o(1, this.monitors_.get(i3));
        }
        for (int i4 = 0; i4 < this.readers_.size(); i4++) {
            iO += n.o(2, this.readers_.get(i4));
        }
        if (this.bpk_ != null) {
            iO += n.o(3, getBpk());
        }
        int serializedSize = this.unknownFields.getSerializedSize() + iO;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
    public final k5 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // io.bidmachine.protobuf.sdk.ConfigurationOrBuilder
    public boolean hasBpk() {
        return this.bpk_ != null;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public int hashCode() {
        int i2 = this.memoizedHashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (getMonitorsCount() > 0) {
            iHashCode = k5c.b(iHashCode, 37, 1, 53) + getMonitorsList().hashCode();
        }
        if (getReadersCount() > 0) {
            iHashCode = k5c.b(iHashCode, 37, 2, 53) + getReadersList().hashCode();
        }
        if (hasBpk()) {
            iHashCode = k5c.b(iHashCode, 37, 3, 53) + getBpk().hashCode();
        }
        int iHashCode2 = this.unknownFields.a.hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public t3 internalGetFieldAccessorTable() {
        t3 t3Var = SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Configuration_fieldAccessorTable;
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
        for (int i2 = 0; i2 < this.monitors_.size(); i2++) {
            nVar.N(1, this.monitors_.get(i2));
        }
        for (int i3 = 0; i3 < this.readers_.size(); i3++) {
            nVar.N(2, this.readers_.get(i3));
        }
        if (this.bpk_ != null) {
            nVar.N(3, getBpk());
        }
        this.unknownFields.writeTo(nVar);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder extends d3 implements ConfigurationOrBuilder {
        private int bitField0_;
        private y4 bpkBuilder_;
        private StringValue bpk_;
        private t4 monitorsBuilder_;
        private List<Monitor.Configuration> monitors_;
        private t4 readersBuilder_;
        private List<Reader.Configuration> readers_;

        private Builder() {
            super(null);
            List list = Collections.EMPTY_LIST;
            this.monitors_ = list;
            this.readers_ = list;
            maybeForceBuilderInitialization();
        }

        private void ensureMonitorsIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.monitors_ = new ArrayList(this.monitors_);
                this.bitField0_ |= 1;
            }
        }

        private void ensureReadersIsMutable() {
            if ((this.bitField0_ & 2) == 0) {
                this.readers_ = new ArrayList(this.readers_);
                this.bitField0_ |= 2;
            }
        }

        private y4 getBpkFieldBuilder() {
            if (this.bpkBuilder_ == null) {
                this.bpkBuilder_ = new y4(getBpk(), getParentForChildren(), isClean());
                this.bpk_ = null;
            }
            return this.bpkBuilder_;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Configuration_descriptor;
        }

        private t4 getMonitorsFieldBuilder() {
            if (this.monitorsBuilder_ == null) {
                this.monitorsBuilder_ = new t4(this.monitors_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                this.monitors_ = null;
            }
            return this.monitorsBuilder_;
        }

        private t4 getReadersFieldBuilder() {
            if (this.readersBuilder_ == null) {
                this.readersBuilder_ = new t4(this.readers_, (this.bitField0_ & 2) != 0, getParentForChildren(), isClean());
                this.readers_ = null;
            }
            return this.readersBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                getMonitorsFieldBuilder();
                getReadersFieldBuilder();
            }
        }

        public Builder addAllMonitors(Iterable<? extends Monitor.Configuration> iterable) {
            t4 t4Var = this.monitorsBuilder_;
            if (t4Var != null) {
                t4Var.a(iterable);
                return this;
            }
            ensureMonitorsIsMutable();
            a.addAll((Iterable) iterable, (List) this.monitors_);
            onChanged();
            return this;
        }

        public Builder addAllReaders(Iterable<? extends Reader.Configuration> iterable) {
            t4 t4Var = this.readersBuilder_;
            if (t4Var != null) {
                t4Var.a(iterable);
                return this;
            }
            ensureReadersIsMutable();
            a.addAll((Iterable) iterable, (List) this.readers_);
            onChanged();
            return this;
        }

        public Builder addMonitors(Monitor.Configuration.Builder builder) {
            t4 t4Var = this.monitorsBuilder_;
            if (t4Var != null) {
                t4Var.e(builder.build());
                return this;
            }
            ensureMonitorsIsMutable();
            this.monitors_.add(builder.build());
            onChanged();
            return this;
        }

        public Monitor.Configuration.Builder addMonitorsBuilder() {
            return (Monitor.Configuration.Builder) getMonitorsFieldBuilder().c(Monitor.Configuration.getDefaultInstance());
        }

        public Builder addReaders(Reader.Configuration.Builder builder) {
            t4 t4Var = this.readersBuilder_;
            if (t4Var != null) {
                t4Var.e(builder.build());
                return this;
            }
            ensureReadersIsMutable();
            this.readers_.add(builder.build());
            onChanged();
            return this;
        }

        public Reader.Configuration.Builder addReadersBuilder() {
            return (Reader.Configuration.Builder) getReadersFieldBuilder().c(Reader.Configuration.getDefaultInstance());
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
            int i2 = this.bitField0_;
            t4 t4Var = this.monitorsBuilder_;
            if (t4Var == null) {
                if ((i2 & 1) != 0) {
                    this.monitors_ = Collections.unmodifiableList(this.monitors_);
                    this.bitField0_ &= -2;
                }
                configuration.monitors_ = this.monitors_;
            } else {
                configuration.monitors_ = t4Var.f();
            }
            t4 t4Var2 = this.readersBuilder_;
            if (t4Var2 == null) {
                if ((this.bitField0_ & 2) != 0) {
                    this.readers_ = Collections.unmodifiableList(this.readers_);
                    this.bitField0_ &= -3;
                }
                configuration.readers_ = this.readers_;
            } else {
                configuration.readers_ = t4Var2.f();
            }
            y4 y4Var = this.bpkBuilder_;
            if (y4Var == null) {
                configuration.bpk_ = this.bpk_;
            } else {
                configuration.bpk_ = (StringValue) y4Var.a();
            }
            onBuilt();
            return configuration;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Builder clear() {
            super.clear();
            t4 t4Var = this.monitorsBuilder_;
            if (t4Var == null) {
                this.monitors_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
            } else {
                t4Var.g();
            }
            t4 t4Var2 = this.readersBuilder_;
            if (t4Var2 == null) {
                this.readers_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -3;
            } else {
                t4Var2.g();
            }
            if (this.bpkBuilder_ == null) {
                this.bpk_ = null;
                return this;
            }
            this.bpk_ = null;
            this.bpkBuilder_ = null;
            return this;
        }

        public Builder clearBpk() {
            if (this.bpkBuilder_ == null) {
                this.bpk_ = null;
                onChanged();
                return this;
            }
            this.bpk_ = null;
            this.bpkBuilder_ = null;
            return this;
        }

        public Builder clearMonitors() {
            t4 t4Var = this.monitorsBuilder_;
            if (t4Var != null) {
                t4Var.g();
                return this;
            }
            this.monitors_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearReaders() {
            t4 t4Var = this.readersBuilder_;
            if (t4Var != null) {
                t4Var.g();
                return this;
            }
            this.readers_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder
        /* JADX INFO: renamed from: clone */
        public Builder mo379clone() {
            return (Builder) super.mo379clone();
        }

        @Override // io.bidmachine.protobuf.sdk.ConfigurationOrBuilder
        public StringValue getBpk() {
            y4 y4Var = this.bpkBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.bpk_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getBpkBuilder() {
            onChanged();
            return (StringValue.Builder) getBpkFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.ConfigurationOrBuilder
        public xy9 getBpkOrBuilder() {
            y4 y4Var = this.bpkBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.bpk_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Configuration_descriptor;
        }

        @Override // io.bidmachine.protobuf.sdk.ConfigurationOrBuilder
        public Monitor.Configuration getMonitors(int i2) {
            t4 t4Var = this.monitorsBuilder_;
            return t4Var == null ? this.monitors_.get(i2) : (Monitor.Configuration) t4Var.l(i2, false);
        }

        public Monitor.Configuration.Builder getMonitorsBuilder(int i2) {
            return (Monitor.Configuration.Builder) getMonitorsFieldBuilder().j(i2);
        }

        public List<Monitor.Configuration.Builder> getMonitorsBuilderList() {
            return getMonitorsFieldBuilder().k();
        }

        @Override // io.bidmachine.protobuf.sdk.ConfigurationOrBuilder
        public int getMonitorsCount() {
            t4 t4Var = this.monitorsBuilder_;
            return t4Var == null ? this.monitors_.size() : t4Var.b.size();
        }

        @Override // io.bidmachine.protobuf.sdk.ConfigurationOrBuilder
        public List<Monitor.Configuration> getMonitorsList() {
            t4 t4Var = this.monitorsBuilder_;
            return t4Var == null ? Collections.unmodifiableList(this.monitors_) : t4Var.m();
        }

        @Override // io.bidmachine.protobuf.sdk.ConfigurationOrBuilder
        public Monitor.ConfigurationOrBuilder getMonitorsOrBuilder(int i2) {
            t4 t4Var = this.monitorsBuilder_;
            return t4Var == null ? this.monitors_.get(i2) : (Monitor.ConfigurationOrBuilder) t4Var.n(i2);
        }

        @Override // io.bidmachine.protobuf.sdk.ConfigurationOrBuilder
        public List<? extends Monitor.ConfigurationOrBuilder> getMonitorsOrBuilderList() {
            t4 t4Var = this.monitorsBuilder_;
            return t4Var != null ? t4Var.o() : Collections.unmodifiableList(this.monitors_);
        }

        @Override // io.bidmachine.protobuf.sdk.ConfigurationOrBuilder
        public Reader.Configuration getReaders(int i2) {
            t4 t4Var = this.readersBuilder_;
            return t4Var == null ? this.readers_.get(i2) : (Reader.Configuration) t4Var.l(i2, false);
        }

        public Reader.Configuration.Builder getReadersBuilder(int i2) {
            return (Reader.Configuration.Builder) getReadersFieldBuilder().j(i2);
        }

        public List<Reader.Configuration.Builder> getReadersBuilderList() {
            return getReadersFieldBuilder().k();
        }

        @Override // io.bidmachine.protobuf.sdk.ConfigurationOrBuilder
        public int getReadersCount() {
            t4 t4Var = this.readersBuilder_;
            return t4Var == null ? this.readers_.size() : t4Var.b.size();
        }

        @Override // io.bidmachine.protobuf.sdk.ConfigurationOrBuilder
        public List<Reader.Configuration> getReadersList() {
            t4 t4Var = this.readersBuilder_;
            return t4Var == null ? Collections.unmodifiableList(this.readers_) : t4Var.m();
        }

        @Override // io.bidmachine.protobuf.sdk.ConfigurationOrBuilder
        public Reader.ConfigurationOrBuilder getReadersOrBuilder(int i2) {
            t4 t4Var = this.readersBuilder_;
            return t4Var == null ? this.readers_.get(i2) : (Reader.ConfigurationOrBuilder) t4Var.n(i2);
        }

        @Override // io.bidmachine.protobuf.sdk.ConfigurationOrBuilder
        public List<? extends Reader.ConfigurationOrBuilder> getReadersOrBuilderList() {
            t4 t4Var = this.readersBuilder_;
            return t4Var != null ? t4Var.o() : Collections.unmodifiableList(this.readers_);
        }

        @Override // io.bidmachine.protobuf.sdk.ConfigurationOrBuilder
        public boolean hasBpk() {
            return (this.bpkBuilder_ == null && this.bpk_ == null) ? false : true;
        }

        @Override // com.explorestack.protobuf.d3
        public t3 internalGetFieldAccessorTable() {
            t3 t3Var = SDKAnalyticV2Proto.internal_static_bidmachine_protobuf_sdk_analytics_v2_Configuration_fieldAccessorTable;
            t3Var.c(Configuration.class, Builder.class);
            return t3Var;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeBpk(StringValue stringValue) {
            y4 y4Var = this.bpkBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.bpk_;
            if (stringValue2 != null) {
                this.bpk_ = do3.c(stringValue2, stringValue);
            } else {
                this.bpk_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeFrom(Configuration configuration) {
            if (configuration == Configuration.getDefaultInstance()) {
                return this;
            }
            if (this.monitorsBuilder_ == null) {
                if (!configuration.monitors_.isEmpty()) {
                    if (this.monitors_.isEmpty()) {
                        this.monitors_ = configuration.monitors_;
                        this.bitField0_ &= -2;
                    } else {
                        ensureMonitorsIsMutable();
                        this.monitors_.addAll(configuration.monitors_);
                    }
                    onChanged();
                }
            } else if (!configuration.monitors_.isEmpty()) {
                boolean zIsEmpty = this.monitorsBuilder_.b.isEmpty();
                t4 t4Var = this.monitorsBuilder_;
                if (zIsEmpty) {
                    t4Var.a = null;
                    this.monitorsBuilder_ = null;
                    this.monitors_ = configuration.monitors_;
                    this.bitField0_ &= -2;
                    this.monitorsBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getMonitorsFieldBuilder() : null;
                } else {
                    t4Var.a(configuration.monitors_);
                }
            }
            if (this.readersBuilder_ == null) {
                if (!configuration.readers_.isEmpty()) {
                    if (this.readers_.isEmpty()) {
                        this.readers_ = configuration.readers_;
                        this.bitField0_ &= -3;
                    } else {
                        ensureReadersIsMutable();
                        this.readers_.addAll(configuration.readers_);
                    }
                    onChanged();
                }
            } else if (!configuration.readers_.isEmpty()) {
                boolean zIsEmpty2 = this.readersBuilder_.b.isEmpty();
                t4 t4Var2 = this.readersBuilder_;
                if (zIsEmpty2) {
                    t4Var2.a = null;
                    this.readersBuilder_ = null;
                    this.readers_ = configuration.readers_;
                    this.bitField0_ &= -3;
                    this.readersBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getReadersFieldBuilder() : null;
                } else {
                    t4Var2.a(configuration.readers_);
                }
            }
            if (configuration.hasBpk()) {
                mergeBpk(configuration.getBpk());
            }
            mergeUnknownFields(((GeneratedMessageV3) configuration).unknownFields);
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public final Builder mergeUnknownFields(k5 k5Var) {
            return (Builder) super.mergeUnknownFields(k5Var);
        }

        public Builder removeMonitors(int i2) {
            t4 t4Var = this.monitorsBuilder_;
            if (t4Var != null) {
                t4Var.r(i2);
                return this;
            }
            ensureMonitorsIsMutable();
            this.monitors_.remove(i2);
            onChanged();
            return this;
        }

        public Builder removeReaders(int i2) {
            t4 t4Var = this.readersBuilder_;
            if (t4Var != null) {
                t4Var.r(i2);
                return this;
            }
            ensureReadersIsMutable();
            this.readers_.remove(i2);
            onChanged();
            return this;
        }

        public Builder setBpk(StringValue.Builder builder) {
            y4 y4Var = this.bpkBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.bpk_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setMonitors(int i2, Monitor.Configuration.Builder builder) {
            t4 t4Var = this.monitorsBuilder_;
            if (t4Var != null) {
                t4Var.s(i2, builder.build());
                return this;
            }
            ensureMonitorsIsMutable();
            this.monitors_.set(i2, builder.build());
            onChanged();
            return this;
        }

        public Builder setReaders(int i2, Reader.Configuration.Builder builder) {
            t4 t4Var = this.readersBuilder_;
            if (t4Var != null) {
                t4Var.s(i2, builder.build());
                return this;
            }
            ensureReadersIsMutable();
            this.readers_.set(i2, builder.build());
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
            List list = Collections.EMPTY_LIST;
            this.monitors_ = list;
            this.readers_ = list;
            maybeForceBuilderInitialization();
        }

        public Monitor.Configuration.Builder addMonitorsBuilder(int i2) {
            return (Monitor.Configuration.Builder) getMonitorsFieldBuilder().b(i2, Monitor.Configuration.getDefaultInstance());
        }

        public Reader.Configuration.Builder addReadersBuilder(int i2) {
            return (Reader.Configuration.Builder) getReadersFieldBuilder().b(i2, Reader.Configuration.getDefaultInstance());
        }

        public Builder setBpk(StringValue stringValue) {
            y4 y4Var = this.bpkBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.bpk_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder addMonitors(int i2, Monitor.Configuration configuration) {
            t4 t4Var = this.monitorsBuilder_;
            if (t4Var == null) {
                configuration.getClass();
                ensureMonitorsIsMutable();
                this.monitors_.add(i2, configuration);
                onChanged();
                return this;
            }
            t4Var.d(i2, configuration);
            return this;
        }

        public Builder addReaders(int i2, Reader.Configuration configuration) {
            t4 t4Var = this.readersBuilder_;
            if (t4Var == null) {
                configuration.getClass();
                ensureReadersIsMutable();
                this.readers_.add(i2, configuration);
                onChanged();
                return this;
            }
            t4Var.d(i2, configuration);
            return this;
        }

        public Builder setMonitors(int i2, Monitor.Configuration configuration) {
            t4 t4Var = this.monitorsBuilder_;
            if (t4Var == null) {
                configuration.getClass();
                ensureMonitorsIsMutable();
                this.monitors_.set(i2, configuration);
                onChanged();
                return this;
            }
            t4Var.s(i2, configuration);
            return this;
        }

        public Builder setReaders(int i2, Reader.Configuration configuration) {
            t4 t4Var = this.readersBuilder_;
            if (t4Var == null) {
                configuration.getClass();
                ensureReadersIsMutable();
                this.readers_.set(i2, configuration);
                onChanged();
                return this;
            }
            t4Var.s(i2, configuration);
            return this;
        }

        public Builder addMonitors(Monitor.Configuration configuration) {
            t4 t4Var = this.monitorsBuilder_;
            if (t4Var == null) {
                configuration.getClass();
                ensureMonitorsIsMutable();
                this.monitors_.add(configuration);
                onChanged();
                return this;
            }
            t4Var.e(configuration);
            return this;
        }

        public Builder addReaders(Reader.Configuration configuration) {
            t4 t4Var = this.readersBuilder_;
            if (t4Var == null) {
                configuration.getClass();
                ensureReadersIsMutable();
                this.readers_.add(configuration);
                onChanged();
                return this;
            }
            t4Var.e(configuration);
            return this;
        }

        public Builder addMonitors(int i2, Monitor.Configuration.Builder builder) {
            t4 t4Var = this.monitorsBuilder_;
            if (t4Var == null) {
                ensureMonitorsIsMutable();
                this.monitors_.add(i2, builder.build());
                onChanged();
                return this;
            }
            t4Var.d(i2, builder.build());
            return this;
        }

        public Builder addReaders(int i2, Reader.Configuration.Builder builder) {
            t4 t4Var = this.readersBuilder_;
            if (t4Var == null) {
                ensureReadersIsMutable();
                this.readers_.add(i2, builder.build());
                onChanged();
                return this;
            }
            t4Var.d(i2, builder.build());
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
        this.memoizedIsInitialized = (byte) -1;
    }

    private Configuration() {
        this.memoizedIsInitialized = (byte) -1;
        List list = Collections.EMPTY_LIST;
        this.monitors_ = list;
        this.readers_ = list;
    }
}
