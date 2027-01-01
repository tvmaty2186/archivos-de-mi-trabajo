package com.explorestack.protobuf.openrtb;

import com.explorestack.protobuf.AbstractMessage;
import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.GeneratedMessageV3;
import com.explorestack.protobuf.InvalidProtocolBufferException;
import com.explorestack.protobuf.Message;
import com.explorestack.protobuf.MessageLite;
import com.explorestack.protobuf.MessageOrBuilder;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.a2;
import com.explorestack.protobuf.d3;
import com.explorestack.protobuf.e3;
import com.explorestack.protobuf.i5;
import com.explorestack.protobuf.j;
import com.explorestack.protobuf.k5;
import com.explorestack.protobuf.n;
import com.explorestack.protobuf.t3;
import com.explorestack.protobuf.t4;
import com.explorestack.protobuf.w3;
import com.explorestack.protobuf.y4;
import defpackage.dv9;
import defpackage.fp;
import defpackage.g2;
import defpackage.hq5;
import defpackage.il7;
import defpackage.iq5;
import defpackage.k5c;
import defpackage.mz9;
import defpackage.ob8;
import defpackage.v64;
import defpackage.y02;
import defpackage.yf7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.premiumads.sdk.PremiumAdConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class Request extends GeneratedMessageV3 implements b {
    public static final int AT_FIELD_NUMBER = 4;
    public static final int CDATA_FIELD_NUMBER = 8;
    public static final int CONTEXT_FIELD_NUMBER = 12;
    public static final int CUR_FIELD_NUMBER = 5;
    public static final int EXT_FIELD_NUMBER = 14;
    public static final int EXT_PROTO_FIELD_NUMBER = 13;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int ITEM_FIELD_NUMBER = 10;
    public static final int PACKAGE_FIELD_NUMBER = 11;
    public static final int SEAT_FIELD_NUMBER = 6;
    public static final int SOURCE_FIELD_NUMBER = 9;
    public static final int TEST_FIELD_NUMBER = 2;
    public static final int TMAX_FIELD_NUMBER = 3;
    public static final int WSEAT_FIELD_NUMBER = 7;
    private static final long serialVersionUID = 0;
    private int at_;
    private volatile Object cdata_;
    private Any context_;
    private iq5 cur_;
    private List<Any> extProto_;
    private Struct ext_;
    private volatile Object id_;
    private List<Item> item_;
    private byte memoizedIsInitialized;
    private int package_;
    private iq5 seat_;
    private Source source_;
    private boolean test_;
    private int tmax_;
    private boolean wseat_;
    private static final Request DEFAULT_INSTANCE = new Request();
    private static final il7 PARSER = new g2() { // from class: com.explorestack.protobuf.openrtb.Request.1
        @Override // defpackage.il7
        public Request parsePartialFrom(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
            return new Request(jVar, a2Var);
        }
    };

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ItemOrBuilder extends MessageOrBuilder {
        Item.Deal getDeal(int i2);

        int getDealCount();

        List<Item.Deal> getDealList();

        Item.DealOrBuilder getDealOrBuilder(int i2);

        List<? extends Item.DealOrBuilder> getDealOrBuilderList();

        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo387getDefaultInstanceForType();

        int getDlvy();

        String getDt();

        ByteString getDtBytes();

        int getExp();

        Struct getExt();

        mz9 getExtOrBuilder();

        Any getExtProto(int i2);

        int getExtProtoCount();

        List<Any> getExtProtoList();

        fp getExtProtoOrBuilder(int i2);

        List<? extends fp> getExtProtoOrBuilderList();

        double getFlr();

        String getFlrcur();

        ByteString getFlrcurBytes();

        String getId();

        ByteString getIdBytes();

        Item.Metric getMetric(int i2);

        int getMetricCount();

        List<Item.Metric> getMetricList();

        Item.MetricOrBuilder getMetricOrBuilder(int i2);

        List<? extends Item.MetricOrBuilder> getMetricOrBuilderList();

        boolean getPrivate();

        int getQty();

        int getSeq();

        Any getSpec();

        fp getSpecOrBuilder();

        boolean hasExt();

        boolean hasSpec();

        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface SourceOrBuilder extends MessageOrBuilder {
        String getCert();

        ByteString getCertBytes();

        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo387getDefaultInstanceForType();

        String getDigest();

        ByteString getDigestBytes();

        String getDs();

        ByteString getDsBytes();

        int getDsgver();

        Struct getExt();

        mz9 getExtOrBuilder();

        Any getExtProto(int i2);

        int getExtProtoCount();

        List<Any> getExtProtoList();

        fp getExtProtoOrBuilder(int i2);

        List<? extends fp> getExtProtoOrBuilderList();

        String getPchain();

        ByteString getPchainBytes();

        String getTid();

        ByteString getTidBytes();

        boolean hasExt();

        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    private Request(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
        this();
        a2Var.getClass();
        i5 i5VarB = k5.b();
        boolean z = false;
        int i2 = 0;
        while (!z) {
            try {
                try {
                    int iF = jVar.F();
                    switch (iF) {
                        case 0:
                            break;
                        case 10:
                            this.id_ = jVar.E();
                            continue;
                        case 16:
                            this.test_ = jVar.l();
                            continue;
                        case 24:
                            this.tmax_ = jVar.G();
                            continue;
                        case 32:
                            this.at_ = jVar.G();
                            continue;
                        case 42:
                            String strE = jVar.E();
                            int i3 = (i2 == true ? 1 : 0) & 1;
                            i2 = i2;
                            if (i3 == 0) {
                                this.cur_ = new hq5();
                                i2 = (i2 == true ? 1 : 0) | 1;
                            }
                            this.cur_.add(strE);
                            continue;
                        case 50:
                            String strE2 = jVar.E();
                            int i4 = (i2 == true ? 1 : 0) & 2;
                            i2 = i2;
                            if (i4 == 0) {
                                this.seat_ = new hq5();
                                i2 = (i2 == true ? 1 : 0) | 2;
                            }
                            this.seat_.add(strE2);
                            continue;
                        case 56:
                            this.wseat_ = jVar.l();
                            continue;
                        case 66:
                            this.cdata_ = jVar.E();
                            continue;
                        case 74:
                            Source source = this.source_;
                            Source.Builder builder = source != null ? source.toBuilder() : null;
                            Source source2 = (Source) jVar.v(Source.parser(), a2Var);
                            this.source_ = source2;
                            if (builder != null) {
                                builder.mergeFrom(source2);
                                this.source_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 82:
                            int i5 = (i2 == true ? 1 : 0) & 4;
                            i2 = i2;
                            if (i5 == 0) {
                                this.item_ = new ArrayList();
                                i2 = (i2 == true ? 1 : 0) | 4;
                            }
                            this.item_.add((Item) jVar.v(Item.parser(), a2Var));
                            continue;
                        case PremiumAdConstants.ERROR_PREMIUMADS_NOT_INITIALIZED /* 88 */:
                            this.package_ = jVar.G();
                            continue;
                        case 98:
                            Any any = this.context_;
                            Any.Builder builder2 = any != null ? any.toBuilder() : null;
                            Any any2 = (Any) jVar.v(Any.parser(), a2Var);
                            this.context_ = any2;
                            if (builder2 != null) {
                                builder2.mergeFrom(any2);
                                this.context_ = builder2.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 106:
                            int i6 = (i2 == true ? 1 : 0) & 8;
                            i2 = i2;
                            if (i6 == 0) {
                                this.extProto_ = new ArrayList();
                                i2 = (i2 == true ? 1 : 0) | 8;
                            }
                            this.extProto_.add((Any) jVar.v(Any.parser(), a2Var));
                            continue;
                        case 114:
                            Struct struct = this.ext_;
                            Struct.Builder builder3 = struct != null ? struct.toBuilder() : null;
                            Struct struct2 = (Struct) jVar.v(Struct.parser(), a2Var);
                            this.ext_ = struct2;
                            if (builder3 != null) {
                                builder3.mergeFrom(struct2);
                                this.ext_ = builder3.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        default:
                            if (!parseUnknownField(jVar, i5VarB, a2Var, iF)) {
                                break;
                            }
                            break;
                    }
                    z = true;
                } catch (InvalidProtocolBufferException e) {
                    throw e.setUnfinishedMessage(this);
                } catch (IOException e2) {
                    throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                }
            } catch (Throwable th) {
                if (((i2 == true ? 1 : 0) & 1) != 0) {
                    this.cur_ = this.cur_.getUnmodifiableView();
                }
                if (((i2 == true ? 1 : 0) & 2) != 0) {
                    this.seat_ = this.seat_.getUnmodifiableView();
                }
                if (((i2 == true ? 1 : 0) & 4) != 0) {
                    this.item_ = Collections.unmodifiableList(this.item_);
                }
                if (((i2 == true ? 1 : 0) & 8) != 0) {
                    this.extProto_ = Collections.unmodifiableList(this.extProto_);
                }
                this.unknownFields = i5VarB.build();
                makeExtensionsImmutable();
                throw th;
            }
        }
        if (((i2 == true ? 1 : 0) & 1) != 0) {
            this.cur_ = this.cur_.getUnmodifiableView();
        }
        if (((i2 == true ? 1 : 0) & 2) != 0) {
            this.seat_ = this.seat_.getUnmodifiableView();
        }
        if (((i2 == true ? 1 : 0) & 4) != 0) {
            this.item_ = Collections.unmodifiableList(this.item_);
        }
        if (((i2 == true ? 1 : 0) & 8) != 0) {
            this.extProto_ = Collections.unmodifiableList(this.extProto_);
        }
        this.unknownFields = i5VarB.build();
        makeExtensionsImmutable();
    }

    public static Request getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return yf7.c;
    }

    public static Builder newBuilder(Request request) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(request);
    }

    public static Request parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Request) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Request parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Request) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Request)) {
            return super.equals(obj);
        }
        Request request = (Request) obj;
        if (!getId().equals(request.getId()) || getTest() != request.getTest() || getTmax() != request.getTmax() || getAt() != request.getAt() || !getCurList().equals(request.getCurList()) || !getSeatList().equals(request.getSeatList()) || getWseat() != request.getWseat() || !getCdata().equals(request.getCdata()) || hasSource() != request.hasSource()) {
            return false;
        }
        if ((hasSource() && !getSource().equals(request.getSource())) || !getItemList().equals(request.getItemList()) || getPackage() != request.getPackage() || hasContext() != request.hasContext()) {
            return false;
        }
        if ((!hasContext() || getContext().equals(request.getContext())) && hasExt() == request.hasExt()) {
            return (!hasExt() || getExt().equals(request.getExt())) && getExtProtoList().equals(request.getExtProtoList()) && this.unknownFields.equals(request.unknownFields);
        }
        return false;
    }

    public int getAt() {
        return this.at_;
    }

    public String getCdata() {
        Object obj = this.cdata_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.cdata_ = stringUtf8;
        return stringUtf8;
    }

    public ByteString getCdataBytes() {
        Object obj = this.cdata_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.cdata_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    public Any getContext() {
        Any any = this.context_;
        return any == null ? Any.getDefaultInstance() : any;
    }

    public fp getContextOrBuilder() {
        return getContext();
    }

    public String getCur(int i2) {
        return (String) this.cur_.get(i2);
    }

    public ByteString getCurBytes(int i2) {
        return this.cur_.getByteString(i2);
    }

    public int getCurCount() {
        return this.cur_.size();
    }

    public Struct getExt() {
        Struct struct = this.ext_;
        return struct == null ? Struct.getDefaultInstance() : struct;
    }

    public mz9 getExtOrBuilder() {
        return getExt();
    }

    public Any getExtProto(int i2) {
        return this.extProto_.get(i2);
    }

    public int getExtProtoCount() {
        return this.extProto_.size();
    }

    public List<Any> getExtProtoList() {
        return this.extProto_;
    }

    public fp getExtProtoOrBuilder(int i2) {
        return this.extProto_.get(i2);
    }

    public List<? extends fp> getExtProtoOrBuilderList() {
        return this.extProto_;
    }

    public String getId() {
        Object obj = this.id_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.id_ = stringUtf8;
        return stringUtf8;
    }

    public ByteString getIdBytes() {
        Object obj = this.id_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.id_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    public Item getItem(int i2) {
        return this.item_.get(i2);
    }

    public int getItemCount() {
        return this.item_.size();
    }

    public List<Item> getItemList() {
        return this.item_;
    }

    public ItemOrBuilder getItemOrBuilder(int i2) {
        return this.item_.get(i2);
    }

    public List<? extends ItemOrBuilder> getItemOrBuilderList() {
        return this.item_;
    }

    public int getPackage() {
        return this.package_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public il7 getParserForType() {
        return PARSER;
    }

    public String getSeat(int i2) {
        return (String) this.seat_.get(i2);
    }

    public ByteString getSeatBytes(int i2) {
        return this.seat_.getByteString(i2);
    }

    public int getSeatCount() {
        return this.seat_.size();
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public int getSerializedSize() {
        int i2 = this.memoizedSize;
        if (i2 != -1) {
            return i2;
        }
        int iComputeStringSize = !getIdBytes().isEmpty() ? GeneratedMessageV3.computeStringSize(1, this.id_) : 0;
        if (this.test_) {
            iComputeStringSize += n.c(2);
        }
        int i3 = this.tmax_;
        if (i3 != 0) {
            iComputeStringSize += n.u(3, i3);
        }
        int i4 = this.at_;
        if (i4 != 0) {
            iComputeStringSize += n.u(4, i4);
        }
        int iE = 0;
        for (int i5 = 0; i5 < this.cur_.size(); i5++) {
            iE = y02.e(this.cur_, i5, iE);
        }
        int size = getCurList().size() + iComputeStringSize + iE;
        int iE2 = 0;
        for (int i6 = 0; i6 < this.seat_.size(); i6++) {
            iE2 = y02.e(this.seat_, i6, iE2);
        }
        int size2 = getSeatList().size() + size + iE2;
        if (this.wseat_) {
            size2 += n.c(7);
        }
        if (!getCdataBytes().isEmpty()) {
            size2 += GeneratedMessageV3.computeStringSize(8, this.cdata_);
        }
        if (this.source_ != null) {
            size2 += n.o(9, getSource());
        }
        for (int i7 = 0; i7 < this.item_.size(); i7++) {
            size2 += n.o(10, this.item_.get(i7));
        }
        int i8 = this.package_;
        if (i8 != 0) {
            size2 += n.u(11, i8);
        }
        if (this.context_ != null) {
            size2 += n.o(12, getContext());
        }
        for (int i9 = 0; i9 < this.extProto_.size(); i9++) {
            size2 += n.o(13, this.extProto_.get(i9));
        }
        if (this.ext_ != null) {
            size2 += n.o(14, getExt());
        }
        int serializedSize = this.unknownFields.getSerializedSize() + size2;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    public Source getSource() {
        Source source = this.source_;
        return source == null ? Source.getDefaultInstance() : source;
    }

    public SourceOrBuilder getSourceOrBuilder() {
        return getSource();
    }

    public boolean getTest() {
        return this.test_;
    }

    public int getTmax() {
        return this.tmax_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
    public final k5 getUnknownFields() {
        return this.unknownFields;
    }

    public boolean getWseat() {
        return this.wseat_;
    }

    public boolean hasContext() {
        return this.context_ != null;
    }

    public boolean hasExt() {
        return this.ext_ != null;
    }

    public boolean hasSource() {
        return this.source_ != null;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public int hashCode() {
        int i2 = this.memoizedHashCode;
        if (i2 != 0) {
            return i2;
        }
        int at = getAt() + ((((getTmax() + ((((w3.c(getTest()) + ((((getId().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53);
        if (getCurCount() > 0) {
            at = k5c.b(at, 37, 5, 53) + getCurList().hashCode();
        }
        if (getSeatCount() > 0) {
            at = k5c.b(at, 37, 6, 53) + getSeatList().hashCode();
        }
        int iHashCode = getCdata().hashCode() + ((((w3.c(getWseat()) + k5c.b(at, 37, 7, 53)) * 37) + 8) * 53);
        if (hasSource()) {
            iHashCode = k5c.b(iHashCode, 37, 9, 53) + getSource().hashCode();
        }
        if (getItemCount() > 0) {
            iHashCode = k5c.b(iHashCode, 37, 10, 53) + getItemList().hashCode();
        }
        int iHashCode2 = getPackage() + k5c.b(iHashCode, 37, 11, 53);
        if (hasContext()) {
            iHashCode2 = getContext().hashCode() + k5c.b(iHashCode2, 37, 12, 53);
        }
        if (hasExt()) {
            iHashCode2 = getExt().hashCode() + k5c.b(iHashCode2, 37, 14, 53);
        }
        if (getExtProtoCount() > 0) {
            iHashCode2 = getExtProtoList().hashCode() + k5c.b(iHashCode2, 37, 13, 53);
        }
        int iHashCode3 = this.unknownFields.a.hashCode() + (iHashCode2 * 29);
        this.memoizedHashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public t3 internalGetFieldAccessorTable() {
        t3 t3Var = yf7.d;
        t3Var.c(Request.class, Builder.class);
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
        return new Request();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        if (!getIdBytes().isEmpty()) {
            GeneratedMessageV3.writeString(nVar, 1, this.id_);
        }
        boolean z = this.test_;
        if (z) {
            nVar.B(2, z);
        }
        int i2 = this.tmax_;
        if (i2 != 0) {
            nVar.U(3, i2);
        }
        int i3 = this.at_;
        if (i3 != 0) {
            nVar.U(4, i3);
        }
        int iF = 0;
        while (iF < this.cur_.size()) {
            iF = y02.f(this.cur_, iF, nVar, 5, iF, 1);
        }
        int iF2 = 0;
        while (iF2 < this.seat_.size()) {
            iF2 = y02.f(this.seat_, iF2, nVar, 6, iF2, 1);
        }
        boolean z2 = this.wseat_;
        if (z2) {
            nVar.B(7, z2);
        }
        if (!getCdataBytes().isEmpty()) {
            GeneratedMessageV3.writeString(nVar, 8, this.cdata_);
        }
        if (this.source_ != null) {
            nVar.N(9, getSource());
        }
        for (int i4 = 0; i4 < this.item_.size(); i4++) {
            nVar.N(10, this.item_.get(i4));
        }
        int i5 = this.package_;
        if (i5 != 0) {
            nVar.U(11, i5);
        }
        if (this.context_ != null) {
            nVar.N(12, getContext());
        }
        for (int i6 = 0; i6 < this.extProto_.size(); i6++) {
            nVar.N(13, this.extProto_.get(i6));
        }
        if (this.ext_ != null) {
            nVar.N(14, getExt());
        }
        this.unknownFields.writeTo(nVar);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Item extends GeneratedMessageV3 implements ItemOrBuilder {
        public static final int DEAL_FIELD_NUMBER = 11;
        public static final int DLVY_FIELD_NUMBER = 9;
        public static final int DT_FIELD_NUMBER = 8;
        public static final int EXP_FIELD_NUMBER = 7;
        public static final int EXT_FIELD_NUMBER = 15;
        public static final int EXT_PROTO_FIELD_NUMBER = 14;
        public static final int FLRCUR_FIELD_NUMBER = 6;
        public static final int FLR_FIELD_NUMBER = 4;
        public static final int ID_FIELD_NUMBER = 1;
        public static final int METRIC_FIELD_NUMBER = 10;
        public static final int PRIVATE_FIELD_NUMBER = 12;
        public static final int QTY_FIELD_NUMBER = 2;
        public static final int SEQ_FIELD_NUMBER = 3;
        public static final int SPEC_FIELD_NUMBER = 13;
        private static final long serialVersionUID = 0;
        private List<Deal> deal_;
        private int dlvy_;
        private volatile Object dt_;
        private int exp_;
        private List<Any> extProto_;
        private Struct ext_;
        private double flr_;
        private volatile Object flrcur_;
        private volatile Object id_;
        private byte memoizedIsInitialized;
        private List<Metric> metric_;
        private boolean private_;
        private int qty_;
        private int seq_;
        private Any spec_;
        private static final Item DEFAULT_INSTANCE = new Item();
        private static final il7 PARSER = new g2() { // from class: com.explorestack.protobuf.openrtb.Request.Item.1
            @Override // defpackage.il7
            public Item parsePartialFrom(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
                return new Item(jVar, a2Var);
            }
        };

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public interface DealOrBuilder extends MessageOrBuilder {
            int getAt();

            @Override // com.explorestack.protobuf.MessageOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ MessageLite mo387getDefaultInstanceForType();

            Struct getExt();

            mz9 getExtOrBuilder();

            Any getExtProto(int i2);

            int getExtProtoCount();

            List<Any> getExtProtoList();

            fp getExtProtoOrBuilder(int i2);

            List<? extends fp> getExtProtoOrBuilderList();

            double getFlr();

            String getFlrcur();

            ByteString getFlrcurBytes();

            String getId();

            ByteString getIdBytes();

            String getWadomain(int i2);

            ByteString getWadomainBytes(int i2);

            int getWadomainCount();

            List<String> getWadomainList();

            String getWseat(int i2);

            ByteString getWseatBytes(int i2);

            int getWseatCount();

            List<String> getWseatList();

            boolean hasExt();

            @Override // com.explorestack.protobuf.MessageOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public interface MetricOrBuilder extends MessageOrBuilder {
            @Override // com.explorestack.protobuf.MessageOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ MessageLite mo387getDefaultInstanceForType();

            Struct getExt();

            mz9 getExtOrBuilder();

            Any getExtProto(int i2);

            int getExtProtoCount();

            List<Any> getExtProtoList();

            fp getExtProtoOrBuilder(int i2);

            List<? extends fp> getExtProtoOrBuilderList();

            String getType();

            ByteString getTypeBytes();

            float getValue();

            String getVendor();

            ByteString getVendorBytes();

            boolean hasExt();

            @Override // com.explorestack.protobuf.MessageOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        private Item(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
            this();
            a2Var.getClass();
            i5 i5VarB = k5.b();
            boolean z = false;
            int i2 = 0;
            while (!z) {
                try {
                    try {
                        int iF = jVar.F();
                        switch (iF) {
                            case 0:
                                break;
                            case 10:
                                this.id_ = jVar.E();
                                continue;
                            case 16:
                                this.qty_ = jVar.G();
                                continue;
                            case 24:
                                this.seq_ = jVar.G();
                                continue;
                            case 33:
                                this.flr_ = jVar.n();
                                continue;
                            case 50:
                                this.flrcur_ = jVar.E();
                                continue;
                            case 56:
                                this.exp_ = jVar.G();
                                continue;
                            case 66:
                                this.dt_ = jVar.E();
                                continue;
                            case 72:
                                this.dlvy_ = jVar.G();
                                continue;
                            case 82:
                                int i3 = (i2 == true ? 1 : 0) & 1;
                                i2 = i2;
                                if (i3 == 0) {
                                    this.metric_ = new ArrayList();
                                    i2 = (i2 == true ? 1 : 0) | 1;
                                }
                                this.metric_.add((Metric) jVar.v(Metric.parser(), a2Var));
                                continue;
                            case 90:
                                int i4 = (i2 == true ? 1 : 0) & 2;
                                i2 = i2;
                                if (i4 == 0) {
                                    this.deal_ = new ArrayList();
                                    i2 = (i2 == true ? 1 : 0) | 2;
                                }
                                this.deal_.add((Deal) jVar.v(Deal.parser(), a2Var));
                                continue;
                            case 96:
                                this.private_ = jVar.l();
                                continue;
                            case 106:
                                Any any = this.spec_;
                                Any.Builder builder = any != null ? any.toBuilder() : null;
                                Any any2 = (Any) jVar.v(Any.parser(), a2Var);
                                this.spec_ = any2;
                                if (builder != null) {
                                    builder.mergeFrom(any2);
                                    this.spec_ = builder.buildPartial();
                                } else {
                                    continue;
                                }
                                break;
                            case 114:
                                int i5 = (i2 == true ? 1 : 0) & 4;
                                i2 = i2;
                                if (i5 == 0) {
                                    this.extProto_ = new ArrayList();
                                    i2 = (i2 == true ? 1 : 0) | 4;
                                }
                                this.extProto_.add((Any) jVar.v(Any.parser(), a2Var));
                                continue;
                            case INVALID_ADS_ENDPOINT_VALUE:
                                Struct struct = this.ext_;
                                Struct.Builder builder2 = struct != null ? struct.toBuilder() : null;
                                Struct struct2 = (Struct) jVar.v(Struct.parser(), a2Var);
                                this.ext_ = struct2;
                                if (builder2 != null) {
                                    builder2.mergeFrom(struct2);
                                    this.ext_ = builder2.buildPartial();
                                } else {
                                    continue;
                                }
                                break;
                            default:
                                if (!parseUnknownField(jVar, i5VarB, a2Var, iF)) {
                                    break;
                                }
                                break;
                        }
                        z = true;
                    } catch (InvalidProtocolBufferException e) {
                        throw e.setUnfinishedMessage(this);
                    } catch (IOException e2) {
                        throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                    }
                } catch (Throwable th) {
                    if (((i2 == true ? 1 : 0) & 1) != 0) {
                        this.metric_ = Collections.unmodifiableList(this.metric_);
                    }
                    if (((i2 == true ? 1 : 0) & 2) != 0) {
                        this.deal_ = Collections.unmodifiableList(this.deal_);
                    }
                    if (((i2 == true ? 1 : 0) & 4) != 0) {
                        this.extProto_ = Collections.unmodifiableList(this.extProto_);
                    }
                    this.unknownFields = i5VarB.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if (((i2 == true ? 1 : 0) & 1) != 0) {
                this.metric_ = Collections.unmodifiableList(this.metric_);
            }
            if (((i2 == true ? 1 : 0) & 2) != 0) {
                this.deal_ = Collections.unmodifiableList(this.deal_);
            }
            if (((i2 == true ? 1 : 0) & 4) != 0) {
                this.extProto_ = Collections.unmodifiableList(this.extProto_);
            }
            this.unknownFields = i5VarB.build();
            makeExtensionsImmutable();
        }

        public static Item getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return yf7.g;
        }

        public static Builder newBuilder(Item item) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(item);
        }

        public static Item parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Item) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Item parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Item) PARSER.parseFrom(byteBuffer);
        }

        public static il7 parser() {
            return PARSER;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Item)) {
                return super.equals(obj);
            }
            Item item = (Item) obj;
            if (!getId().equals(item.getId()) || getQty() != item.getQty() || getSeq() != item.getSeq() || Double.doubleToLongBits(getFlr()) != Double.doubleToLongBits(item.getFlr()) || !getFlrcur().equals(item.getFlrcur()) || getExp() != item.getExp() || !getDt().equals(item.getDt()) || getDlvy() != item.getDlvy() || !getMetricList().equals(item.getMetricList()) || !getDealList().equals(item.getDealList()) || getPrivate() != item.getPrivate() || hasSpec() != item.hasSpec()) {
                return false;
            }
            if ((!hasSpec() || getSpec().equals(item.getSpec())) && hasExt() == item.hasExt()) {
                return (!hasExt() || getExt().equals(item.getExt())) && getExtProtoList().equals(item.getExtProtoList()) && this.unknownFields.equals(item.unknownFields);
            }
            return false;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public Deal getDeal(int i2) {
            return this.deal_.get(i2);
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public int getDealCount() {
            return this.deal_.size();
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public List<Deal> getDealList() {
            return this.deal_;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public DealOrBuilder getDealOrBuilder(int i2) {
            return this.deal_.get(i2);
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public List<? extends DealOrBuilder> getDealOrBuilderList() {
            return this.deal_;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public int getDlvy() {
            return this.dlvy_;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public String getDt() {
            Object obj = this.dt_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.dt_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public ByteString getDtBytes() {
            Object obj = this.dt_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.dt_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public int getExp() {
            return this.exp_;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public Struct getExt() {
            Struct struct = this.ext_;
            return struct == null ? Struct.getDefaultInstance() : struct;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public mz9 getExtOrBuilder() {
            return getExt();
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public Any getExtProto(int i2) {
            return this.extProto_.get(i2);
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public int getExtProtoCount() {
            return this.extProto_.size();
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public List<Any> getExtProtoList() {
            return this.extProto_;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public fp getExtProtoOrBuilder(int i2) {
            return this.extProto_.get(i2);
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public List<? extends fp> getExtProtoOrBuilderList() {
            return this.extProto_;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public double getFlr() {
            return this.flr_;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public String getFlrcur() {
            Object obj = this.flrcur_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.flrcur_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public ByteString getFlrcurBytes() {
            Object obj = this.flrcur_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.flrcur_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public String getId() {
            Object obj = this.id_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.id_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public ByteString getIdBytes() {
            Object obj = this.id_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.id_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public Metric getMetric(int i2) {
            return this.metric_.get(i2);
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public int getMetricCount() {
            return this.metric_.size();
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public List<Metric> getMetricList() {
            return this.metric_;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public MetricOrBuilder getMetricOrBuilder(int i2) {
            return this.metric_.get(i2);
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public List<? extends MetricOrBuilder> getMetricOrBuilderList() {
            return this.metric_;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public il7 getParserForType() {
            return PARSER;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public boolean getPrivate() {
            return this.private_;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public int getQty() {
            return this.qty_;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public int getSeq() {
            return this.seq_;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSize;
            if (i2 != -1) {
                return i2;
            }
            int iComputeStringSize = !getIdBytes().isEmpty() ? GeneratedMessageV3.computeStringSize(1, this.id_) : 0;
            int i3 = this.qty_;
            if (i3 != 0) {
                iComputeStringSize += n.u(2, i3);
            }
            int i4 = this.seq_;
            if (i4 != 0) {
                iComputeStringSize += n.u(3, i4);
            }
            if (this.flr_ != 0.0d) {
                iComputeStringSize += n.f(4);
            }
            if (!getFlrcurBytes().isEmpty()) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(6, this.flrcur_);
            }
            int i5 = this.exp_;
            if (i5 != 0) {
                iComputeStringSize += n.u(7, i5);
            }
            if (!getDtBytes().isEmpty()) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(8, this.dt_);
            }
            int i6 = this.dlvy_;
            if (i6 != 0) {
                iComputeStringSize += n.u(9, i6);
            }
            for (int i7 = 0; i7 < this.metric_.size(); i7++) {
                iComputeStringSize += n.o(10, this.metric_.get(i7));
            }
            for (int i8 = 0; i8 < this.deal_.size(); i8++) {
                iComputeStringSize += n.o(11, this.deal_.get(i8));
            }
            if (this.private_) {
                iComputeStringSize += n.c(12);
            }
            if (this.spec_ != null) {
                iComputeStringSize += n.o(13, getSpec());
            }
            for (int i9 = 0; i9 < this.extProto_.size(); i9++) {
                iComputeStringSize += n.o(14, this.extProto_.get(i9));
            }
            if (this.ext_ != null) {
                iComputeStringSize += n.o(15, getExt());
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iComputeStringSize;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public Any getSpec() {
            Any any = this.spec_;
            return any == null ? Any.getDefaultInstance() : any;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public fp getSpecOrBuilder() {
            return getSpec();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
        public final k5 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public boolean hasExt() {
            return this.ext_ != null;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
        public boolean hasSpec() {
            return this.spec_ != null;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public int hashCode() {
            int i2 = this.memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int dlvy = getDlvy() + ((((getDt().hashCode() + ((((getExp() + ((((getFlrcur().hashCode() + ((((w3.d(Double.doubleToLongBits(getFlr())) + ((((getSeq() + ((((getQty() + ((((getId().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 6) * 53)) * 37) + 7) * 53)) * 37) + 8) * 53)) * 37) + 9) * 53);
            if (getMetricCount() > 0) {
                dlvy = k5c.b(dlvy, 37, 10, 53) + getMetricList().hashCode();
            }
            if (getDealCount() > 0) {
                dlvy = k5c.b(dlvy, 37, 11, 53) + getDealList().hashCode();
            }
            int iC = w3.c(getPrivate()) + k5c.b(dlvy, 37, 12, 53);
            if (hasSpec()) {
                iC = getSpec().hashCode() + k5c.b(iC, 37, 13, 53);
            }
            if (hasExt()) {
                iC = getExt().hashCode() + k5c.b(iC, 37, 15, 53);
            }
            if (getExtProtoCount() > 0) {
                iC = getExtProtoList().hashCode() + k5c.b(iC, 37, 14, 53);
            }
            int iHashCode = this.unknownFields.a.hashCode() + (iC * 29);
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public t3 internalGetFieldAccessorTable() {
            t3 t3Var = yf7.f4627h;
            t3Var.c(Item.class, Builder.class);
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
            return new Item();
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public void writeTo(n nVar) throws IOException {
            if (!getIdBytes().isEmpty()) {
                GeneratedMessageV3.writeString(nVar, 1, this.id_);
            }
            int i2 = this.qty_;
            if (i2 != 0) {
                nVar.U(2, i2);
            }
            int i3 = this.seq_;
            if (i3 != 0) {
                nVar.U(3, i3);
            }
            double d = this.flr_;
            if (d != 0.0d) {
                nVar.F(4, d);
            }
            if (!getFlrcurBytes().isEmpty()) {
                GeneratedMessageV3.writeString(nVar, 6, this.flrcur_);
            }
            int i4 = this.exp_;
            if (i4 != 0) {
                nVar.U(7, i4);
            }
            if (!getDtBytes().isEmpty()) {
                GeneratedMessageV3.writeString(nVar, 8, this.dt_);
            }
            int i5 = this.dlvy_;
            if (i5 != 0) {
                nVar.U(9, i5);
            }
            for (int i6 = 0; i6 < this.metric_.size(); i6++) {
                nVar.N(10, this.metric_.get(i6));
            }
            for (int i7 = 0; i7 < this.deal_.size(); i7++) {
                nVar.N(11, this.deal_.get(i7));
            }
            boolean z = this.private_;
            if (z) {
                nVar.B(12, z);
            }
            if (this.spec_ != null) {
                nVar.N(13, getSpec());
            }
            for (int i8 = 0; i8 < this.extProto_.size(); i8++) {
                nVar.N(14, this.extProto_.get(i8));
            }
            if (this.ext_ != null) {
                nVar.N(15, getExt());
            }
            this.unknownFields.writeTo(nVar);
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class Deal extends GeneratedMessageV3 implements DealOrBuilder {
            public static final int AT_FIELD_NUMBER = 4;
            public static final int EXT_FIELD_NUMBER = 8;
            public static final int EXT_PROTO_FIELD_NUMBER = 7;
            public static final int FLRCUR_FIELD_NUMBER = 3;
            public static final int FLR_FIELD_NUMBER = 2;
            public static final int ID_FIELD_NUMBER = 1;
            public static final int WADOMAIN_FIELD_NUMBER = 6;
            public static final int WSEAT_FIELD_NUMBER = 5;
            private static final long serialVersionUID = 0;
            private int at_;
            private List<Any> extProto_;
            private Struct ext_;
            private double flr_;
            private volatile Object flrcur_;
            private volatile Object id_;
            private byte memoizedIsInitialized;
            private iq5 wadomain_;
            private iq5 wseat_;
            private static final Deal DEFAULT_INSTANCE = new Deal();
            private static final il7 PARSER = new g2() { // from class: com.explorestack.protobuf.openrtb.Request.Item.Deal.1
                @Override // defpackage.il7
                public Deal parsePartialFrom(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
                    return new Deal(jVar, a2Var);
                }
            };

            private Deal(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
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
                                    this.id_ = jVar.E();
                                } else if (iF == 17) {
                                    this.flr_ = jVar.n();
                                } else if (iF == 26) {
                                    this.flrcur_ = jVar.E();
                                } else if (iF == 32) {
                                    this.at_ = jVar.G();
                                } else if (iF == 42) {
                                    String strE = jVar.E();
                                    if ((i2 & 1) == 0) {
                                        this.wseat_ = new hq5();
                                        i2 |= 1;
                                    }
                                    this.wseat_.add(strE);
                                } else if (iF == 50) {
                                    String strE2 = jVar.E();
                                    if ((i2 & 2) == 0) {
                                        this.wadomain_ = new hq5();
                                        i2 |= 2;
                                    }
                                    this.wadomain_.add(strE2);
                                } else if (iF == 58) {
                                    if ((i2 & 4) == 0) {
                                        this.extProto_ = new ArrayList();
                                        i2 |= 4;
                                    }
                                    this.extProto_.add((Any) jVar.v(Any.parser(), a2Var));
                                } else if (iF == 66) {
                                    Struct struct = this.ext_;
                                    Struct.Builder builder = struct != null ? struct.toBuilder() : null;
                                    Struct struct2 = (Struct) jVar.v(Struct.parser(), a2Var);
                                    this.ext_ = struct2;
                                    if (builder != null) {
                                        builder.mergeFrom(struct2);
                                        this.ext_ = builder.buildPartial();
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
                        if ((i2 & 1) != 0) {
                            this.wseat_ = this.wseat_.getUnmodifiableView();
                        }
                        if ((i2 & 2) != 0) {
                            this.wadomain_ = this.wadomain_.getUnmodifiableView();
                        }
                        if ((i2 & 4) != 0) {
                            this.extProto_ = Collections.unmodifiableList(this.extProto_);
                        }
                        this.unknownFields = i5VarB.build();
                        makeExtensionsImmutable();
                        throw th;
                    }
                }
                if ((i2 & 1) != 0) {
                    this.wseat_ = this.wseat_.getUnmodifiableView();
                }
                if ((i2 & 2) != 0) {
                    this.wadomain_ = this.wadomain_.getUnmodifiableView();
                }
                if ((i2 & 4) != 0) {
                    this.extProto_ = Collections.unmodifiableList(this.extProto_);
                }
                this.unknownFields = i5VarB.build();
                makeExtensionsImmutable();
            }

            public static Deal getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return yf7.k;
            }

            public static Builder newBuilder(Deal deal) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(deal);
            }

            public static Deal parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (Deal) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static Deal parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (Deal) PARSER.parseFrom(byteBuffer);
            }

            public static il7 parser() {
                return PARSER;
            }

            @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof Deal)) {
                    return super.equals(obj);
                }
                Deal deal = (Deal) obj;
                if (getId().equals(deal.getId()) && Double.doubleToLongBits(getFlr()) == Double.doubleToLongBits(deal.getFlr()) && getFlrcur().equals(deal.getFlrcur()) && getAt() == deal.getAt() && getWseatList().equals(deal.getWseatList()) && getWadomainList().equals(deal.getWadomainList()) && hasExt() == deal.hasExt()) {
                    return (!hasExt() || getExt().equals(deal.getExt())) && getExtProtoList().equals(deal.getExtProtoList()) && this.unknownFields.equals(deal.unknownFields);
                }
                return false;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
            public int getAt() {
                return this.at_;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
            public Struct getExt() {
                Struct struct = this.ext_;
                return struct == null ? Struct.getDefaultInstance() : struct;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
            public mz9 getExtOrBuilder() {
                return getExt();
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
            public Any getExtProto(int i2) {
                return this.extProto_.get(i2);
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
            public int getExtProtoCount() {
                return this.extProto_.size();
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
            public List<Any> getExtProtoList() {
                return this.extProto_;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
            public fp getExtProtoOrBuilder(int i2) {
                return this.extProto_.get(i2);
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
            public List<? extends fp> getExtProtoOrBuilderList() {
                return this.extProto_;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
            public double getFlr() {
                return this.flr_;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
            public String getFlrcur() {
                Object obj = this.flrcur_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.flrcur_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
            public ByteString getFlrcurBytes() {
                Object obj = this.flrcur_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.flrcur_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
            public String getId() {
                Object obj = this.id_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.id_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
            public ByteString getIdBytes() {
                Object obj = this.id_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.id_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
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
                int iComputeStringSize = !getIdBytes().isEmpty() ? GeneratedMessageV3.computeStringSize(1, this.id_) : 0;
                if (this.flr_ != 0.0d) {
                    iComputeStringSize += n.f(2);
                }
                if (!getFlrcurBytes().isEmpty()) {
                    iComputeStringSize += GeneratedMessageV3.computeStringSize(3, this.flrcur_);
                }
                int i3 = this.at_;
                if (i3 != 0) {
                    iComputeStringSize += n.u(4, i3);
                }
                int iE = 0;
                for (int i4 = 0; i4 < this.wseat_.size(); i4++) {
                    iE = y02.e(this.wseat_, i4, iE);
                }
                int size = getWseatList().size() + iComputeStringSize + iE;
                int iE2 = 0;
                for (int i5 = 0; i5 < this.wadomain_.size(); i5++) {
                    iE2 = y02.e(this.wadomain_, i5, iE2);
                }
                int size2 = getWadomainList().size() + size + iE2;
                for (int i6 = 0; i6 < this.extProto_.size(); i6++) {
                    size2 += n.o(7, this.extProto_.get(i6));
                }
                if (this.ext_ != null) {
                    size2 += n.o(8, getExt());
                }
                int serializedSize = this.unknownFields.getSerializedSize() + size2;
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
            public final k5 getUnknownFields() {
                return this.unknownFields;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
            public String getWadomain(int i2) {
                return (String) this.wadomain_.get(i2);
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
            public ByteString getWadomainBytes(int i2) {
                return this.wadomain_.getByteString(i2);
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
            public int getWadomainCount() {
                return this.wadomain_.size();
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
            public String getWseat(int i2) {
                return (String) this.wseat_.get(i2);
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
            public ByteString getWseatBytes(int i2) {
                return this.wseat_.getByteString(i2);
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
            public int getWseatCount() {
                return this.wseat_.size();
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
            public boolean hasExt() {
                return this.ext_ != null;
            }

            @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
            public int hashCode() {
                int i2 = this.memoizedHashCode;
                if (i2 != 0) {
                    return i2;
                }
                int at = getAt() + ((((getFlrcur().hashCode() + ((((w3.d(Double.doubleToLongBits(getFlr())) + ((((getId().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53);
                if (getWseatCount() > 0) {
                    at = k5c.b(at, 37, 5, 53) + getWseatList().hashCode();
                }
                if (getWadomainCount() > 0) {
                    at = k5c.b(at, 37, 6, 53) + getWadomainList().hashCode();
                }
                if (hasExt()) {
                    at = k5c.b(at, 37, 8, 53) + getExt().hashCode();
                }
                if (getExtProtoCount() > 0) {
                    at = k5c.b(at, 37, 7, 53) + getExtProtoList().hashCode();
                }
                int iHashCode = this.unknownFields.a.hashCode() + (at * 29);
                this.memoizedHashCode = iHashCode;
                return iHashCode;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3
            public t3 internalGetFieldAccessorTable() {
                t3 t3Var = yf7.l;
                t3Var.c(Deal.class, Builder.class);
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
                return new Deal();
            }

            @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
            public Builder toBuilder() {
                return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
            public void writeTo(n nVar) throws IOException {
                if (!getIdBytes().isEmpty()) {
                    GeneratedMessageV3.writeString(nVar, 1, this.id_);
                }
                double d = this.flr_;
                if (d != 0.0d) {
                    nVar.F(2, d);
                }
                if (!getFlrcurBytes().isEmpty()) {
                    GeneratedMessageV3.writeString(nVar, 3, this.flrcur_);
                }
                int i2 = this.at_;
                if (i2 != 0) {
                    nVar.U(4, i2);
                }
                int iF = 0;
                while (iF < this.wseat_.size()) {
                    iF = y02.f(this.wseat_, iF, nVar, 5, iF, 1);
                }
                int iF2 = 0;
                while (iF2 < this.wadomain_.size()) {
                    iF2 = y02.f(this.wadomain_, iF2, nVar, 6, iF2, 1);
                }
                for (int i3 = 0; i3 < this.extProto_.size(); i3++) {
                    nVar.N(7, this.extProto_.get(i3));
                }
                if (this.ext_ != null) {
                    nVar.N(8, getExt());
                }
                this.unknownFields.writeTo(nVar);
            }

            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            public static final class Builder extends d3 implements DealOrBuilder {
                private int at_;
                private int bitField0_;
                private y4 extBuilder_;
                private t4 extProtoBuilder_;
                private List<Any> extProto_;
                private Struct ext_;
                private double flr_;
                private Object flrcur_;
                private Object id_;
                private iq5 wadomain_;
                private iq5 wseat_;

                private Builder() {
                    super(null);
                    this.id_ = "";
                    this.flrcur_ = "";
                    hq5 hq5Var = hq5.c;
                    this.wseat_ = hq5Var;
                    this.wadomain_ = hq5Var;
                    this.extProto_ = Collections.EMPTY_LIST;
                    maybeForceBuilderInitialization();
                }

                private void ensureExtProtoIsMutable() {
                    if ((this.bitField0_ & 4) == 0) {
                        this.extProto_ = new ArrayList(this.extProto_);
                        this.bitField0_ |= 4;
                    }
                }

                private void ensureWadomainIsMutable() {
                    if ((this.bitField0_ & 2) == 0) {
                        this.wadomain_ = new hq5(this.wadomain_);
                        this.bitField0_ |= 2;
                    }
                }

                private void ensureWseatIsMutable() {
                    if ((this.bitField0_ & 1) == 0) {
                        this.wseat_ = new hq5(this.wseat_);
                        this.bitField0_ |= 1;
                    }
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return yf7.k;
                }

                private y4 getExtFieldBuilder() {
                    if (this.extBuilder_ == null) {
                        this.extBuilder_ = new y4(getExt(), getParentForChildren(), isClean());
                        this.ext_ = null;
                    }
                    return this.extBuilder_;
                }

                private t4 getExtProtoFieldBuilder() {
                    if (this.extProtoBuilder_ == null) {
                        this.extProtoBuilder_ = new t4(this.extProto_, (this.bitField0_ & 4) != 0, getParentForChildren(), isClean());
                        this.extProto_ = null;
                    }
                    return this.extProtoBuilder_;
                }

                private void maybeForceBuilderInitialization() {
                    if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                        getExtProtoFieldBuilder();
                    }
                }

                public Builder addAllExtProto(Iterable<? extends Any> iterable) {
                    t4 t4Var = this.extProtoBuilder_;
                    if (t4Var != null) {
                        t4Var.a(iterable);
                        return this;
                    }
                    ensureExtProtoIsMutable();
                    com.explorestack.protobuf.a.addAll((Iterable) iterable, (List) this.extProto_);
                    onChanged();
                    return this;
                }

                public Builder addAllWadomain(Iterable<String> iterable) {
                    ensureWadomainIsMutable();
                    com.explorestack.protobuf.a.addAll((Iterable) iterable, (List) this.wadomain_);
                    onChanged();
                    return this;
                }

                public Builder addAllWseat(Iterable<String> iterable) {
                    ensureWseatIsMutable();
                    com.explorestack.protobuf.a.addAll((Iterable) iterable, (List) this.wseat_);
                    onChanged();
                    return this;
                }

                public Builder addExtProto(Any.Builder builder) {
                    t4 t4Var = this.extProtoBuilder_;
                    if (t4Var != null) {
                        t4Var.e(builder.build());
                        return this;
                    }
                    ensureExtProtoIsMutable();
                    this.extProto_.add(builder.build());
                    onChanged();
                    return this;
                }

                public Any.Builder addExtProtoBuilder() {
                    return (Any.Builder) getExtProtoFieldBuilder().c(Any.getDefaultInstance());
                }

                public Builder addWadomain(String str) {
                    str.getClass();
                    ensureWadomainIsMutable();
                    this.wadomain_.add(str);
                    onChanged();
                    return this;
                }

                public Builder addWadomainBytes(ByteString byteString) {
                    byteString.getClass();
                    com.explorestack.protobuf.b.checkByteStringIsUtf8(byteString);
                    ensureWadomainIsMutable();
                    this.wadomain_.a(byteString);
                    onChanged();
                    return this;
                }

                public Builder addWseat(String str) {
                    str.getClass();
                    ensureWseatIsMutable();
                    this.wseat_.add(str);
                    onChanged();
                    return this;
                }

                public Builder addWseatBytes(ByteString byteString) {
                    byteString.getClass();
                    com.explorestack.protobuf.b.checkByteStringIsUtf8(byteString);
                    ensureWseatIsMutable();
                    this.wseat_.a(byteString);
                    onChanged();
                    return this;
                }

                @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
                public Deal build() {
                    Deal dealBuildPartial = buildPartial();
                    if (dealBuildPartial.isInitialized()) {
                        return dealBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) dealBuildPartial);
                }

                @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
                public Deal buildPartial() {
                    Deal deal = new Deal(this);
                    deal.id_ = this.id_;
                    deal.flr_ = this.flr_;
                    deal.flrcur_ = this.flrcur_;
                    deal.at_ = this.at_;
                    if ((this.bitField0_ & 1) != 0) {
                        this.wseat_ = this.wseat_.getUnmodifiableView();
                        this.bitField0_ &= -2;
                    }
                    deal.wseat_ = this.wseat_;
                    if ((this.bitField0_ & 2) != 0) {
                        this.wadomain_ = this.wadomain_.getUnmodifiableView();
                        this.bitField0_ &= -3;
                    }
                    deal.wadomain_ = this.wadomain_;
                    y4 y4Var = this.extBuilder_;
                    if (y4Var == null) {
                        deal.ext_ = this.ext_;
                    } else {
                        deal.ext_ = (Struct) y4Var.a();
                    }
                    t4 t4Var = this.extProtoBuilder_;
                    if (t4Var == null) {
                        if ((this.bitField0_ & 4) != 0) {
                            this.extProto_ = Collections.unmodifiableList(this.extProto_);
                            this.bitField0_ &= -5;
                        }
                        deal.extProto_ = this.extProto_;
                    } else {
                        deal.extProto_ = t4Var.f();
                    }
                    onBuilt();
                    return deal;
                }

                @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
                public Builder clear() {
                    super.clear();
                    this.id_ = "";
                    this.flr_ = 0.0d;
                    this.flrcur_ = "";
                    this.at_ = 0;
                    hq5 hq5Var = hq5.c;
                    this.wseat_ = hq5Var;
                    int i2 = this.bitField0_;
                    this.wadomain_ = hq5Var;
                    this.bitField0_ = i2 & (-4);
                    if (this.extBuilder_ == null) {
                        this.ext_ = null;
                    } else {
                        this.ext_ = null;
                        this.extBuilder_ = null;
                    }
                    t4 t4Var = this.extProtoBuilder_;
                    if (t4Var != null) {
                        t4Var.g();
                        return this;
                    }
                    this.extProto_ = Collections.EMPTY_LIST;
                    this.bitField0_ = i2 & (-8);
                    return this;
                }

                public Builder clearAt() {
                    this.at_ = 0;
                    onChanged();
                    return this;
                }

                public Builder clearExt() {
                    if (this.extBuilder_ == null) {
                        this.ext_ = null;
                        onChanged();
                        return this;
                    }
                    this.ext_ = null;
                    this.extBuilder_ = null;
                    return this;
                }

                public Builder clearExtProto() {
                    t4 t4Var = this.extProtoBuilder_;
                    if (t4Var != null) {
                        t4Var.g();
                        return this;
                    }
                    this.extProto_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -5;
                    onChanged();
                    return this;
                }

                public Builder clearFlr() {
                    this.flr_ = 0.0d;
                    onChanged();
                    return this;
                }

                public Builder clearFlrcur() {
                    this.flrcur_ = Deal.getDefaultInstance().getFlrcur();
                    onChanged();
                    return this;
                }

                public Builder clearId() {
                    this.id_ = Deal.getDefaultInstance().getId();
                    onChanged();
                    return this;
                }

                public Builder clearWadomain() {
                    this.wadomain_ = hq5.c;
                    this.bitField0_ &= -3;
                    onChanged();
                    return this;
                }

                public Builder clearWseat() {
                    this.wseat_ = hq5.c;
                    this.bitField0_ &= -2;
                    onChanged();
                    return this;
                }

                @Override // com.explorestack.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clone */
                public Builder mo379clone() {
                    return (Builder) super.mo379clone();
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
                public int getAt() {
                    return this.at_;
                }

                @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return yf7.k;
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
                public Struct getExt() {
                    y4 y4Var = this.extBuilder_;
                    if (y4Var != null) {
                        return (Struct) y4Var.d();
                    }
                    Struct struct = this.ext_;
                    return struct == null ? Struct.getDefaultInstance() : struct;
                }

                public Struct.Builder getExtBuilder() {
                    onChanged();
                    return (Struct.Builder) getExtFieldBuilder().c();
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
                public mz9 getExtOrBuilder() {
                    y4 y4Var = this.extBuilder_;
                    if (y4Var != null) {
                        return (mz9) y4Var.e();
                    }
                    Struct struct = this.ext_;
                    return struct == null ? Struct.getDefaultInstance() : struct;
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
                public Any getExtProto(int i2) {
                    t4 t4Var = this.extProtoBuilder_;
                    return t4Var == null ? this.extProto_.get(i2) : (Any) t4Var.l(i2, false);
                }

                public Any.Builder getExtProtoBuilder(int i2) {
                    return (Any.Builder) getExtProtoFieldBuilder().j(i2);
                }

                public List<Any.Builder> getExtProtoBuilderList() {
                    return getExtProtoFieldBuilder().k();
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
                public int getExtProtoCount() {
                    t4 t4Var = this.extProtoBuilder_;
                    return t4Var == null ? this.extProto_.size() : t4Var.b.size();
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
                public List<Any> getExtProtoList() {
                    t4 t4Var = this.extProtoBuilder_;
                    return t4Var == null ? Collections.unmodifiableList(this.extProto_) : t4Var.m();
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
                public fp getExtProtoOrBuilder(int i2) {
                    t4 t4Var = this.extProtoBuilder_;
                    return t4Var == null ? this.extProto_.get(i2) : (fp) t4Var.n(i2);
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
                public List<? extends fp> getExtProtoOrBuilderList() {
                    t4 t4Var = this.extProtoBuilder_;
                    return t4Var != null ? t4Var.o() : Collections.unmodifiableList(this.extProto_);
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
                public double getFlr() {
                    return this.flr_;
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
                public String getFlrcur() {
                    Object obj = this.flrcur_;
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.flrcur_ = stringUtf8;
                    return stringUtf8;
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
                public ByteString getFlrcurBytes() {
                    Object obj = this.flrcur_;
                    if (!(obj instanceof String)) {
                        return (ByteString) obj;
                    }
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.flrcur_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
                public String getId() {
                    Object obj = this.id_;
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.id_ = stringUtf8;
                    return stringUtf8;
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
                public ByteString getIdBytes() {
                    Object obj = this.id_;
                    if (!(obj instanceof String)) {
                        return (ByteString) obj;
                    }
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.id_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
                public String getWadomain(int i2) {
                    return (String) this.wadomain_.get(i2);
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
                public ByteString getWadomainBytes(int i2) {
                    return this.wadomain_.getByteString(i2);
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
                public int getWadomainCount() {
                    return this.wadomain_.size();
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
                public ob8 getWadomainList() {
                    return this.wadomain_.getUnmodifiableView();
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
                public String getWseat(int i2) {
                    return (String) this.wseat_.get(i2);
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
                public ByteString getWseatBytes(int i2) {
                    return this.wseat_.getByteString(i2);
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
                public int getWseatCount() {
                    return this.wseat_.size();
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
                public ob8 getWseatList() {
                    return this.wseat_.getUnmodifiableView();
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
                public boolean hasExt() {
                    return (this.extBuilder_ == null && this.ext_ == null) ? false : true;
                }

                @Override // com.explorestack.protobuf.d3
                public t3 internalGetFieldAccessorTable() {
                    t3 t3Var = yf7.l;
                    t3Var.c(Deal.class, Builder.class);
                    return t3Var;
                }

                @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public Builder mergeExt(Struct struct) {
                    y4 y4Var = this.extBuilder_;
                    if (y4Var != null) {
                        y4Var.f(struct);
                        return this;
                    }
                    Struct struct2 = this.ext_;
                    if (struct2 != null) {
                        this.ext_ = dv9.c(struct2, struct);
                    } else {
                        this.ext_ = struct;
                    }
                    onChanged();
                    return this;
                }

                public Builder mergeFrom(Deal deal) {
                    if (deal == Deal.getDefaultInstance()) {
                        return this;
                    }
                    if (!deal.getId().isEmpty()) {
                        this.id_ = deal.id_;
                        onChanged();
                    }
                    if (deal.getFlr() != 0.0d) {
                        setFlr(deal.getFlr());
                    }
                    if (!deal.getFlrcur().isEmpty()) {
                        this.flrcur_ = deal.flrcur_;
                        onChanged();
                    }
                    if (deal.getAt() != 0) {
                        setAt(deal.getAt());
                    }
                    if (!deal.wseat_.isEmpty()) {
                        if (this.wseat_.isEmpty()) {
                            this.wseat_ = deal.wseat_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureWseatIsMutable();
                            this.wseat_.addAll(deal.wseat_);
                        }
                        onChanged();
                    }
                    if (!deal.wadomain_.isEmpty()) {
                        if (this.wadomain_.isEmpty()) {
                            this.wadomain_ = deal.wadomain_;
                            this.bitField0_ &= -3;
                        } else {
                            ensureWadomainIsMutable();
                            this.wadomain_.addAll(deal.wadomain_);
                        }
                        onChanged();
                    }
                    if (deal.hasExt()) {
                        mergeExt(deal.getExt());
                    }
                    if (this.extProtoBuilder_ == null) {
                        if (!deal.extProto_.isEmpty()) {
                            if (this.extProto_.isEmpty()) {
                                this.extProto_ = deal.extProto_;
                                this.bitField0_ &= -5;
                            } else {
                                ensureExtProtoIsMutable();
                                this.extProto_.addAll(deal.extProto_);
                            }
                            onChanged();
                        }
                    } else if (!deal.extProto_.isEmpty()) {
                        boolean zIsEmpty = this.extProtoBuilder_.b.isEmpty();
                        t4 t4Var = this.extProtoBuilder_;
                        if (zIsEmpty) {
                            t4Var.a = null;
                            this.extProtoBuilder_ = null;
                            this.extProto_ = deal.extProto_;
                            this.bitField0_ &= -5;
                            this.extProtoBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getExtProtoFieldBuilder() : null;
                        } else {
                            t4Var.a(deal.extProto_);
                        }
                    }
                    mergeUnknownFields(((GeneratedMessageV3) deal).unknownFields);
                    onChanged();
                    return this;
                }

                @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
                public final Builder mergeUnknownFields(k5 k5Var) {
                    return (Builder) super.mergeUnknownFields(k5Var);
                }

                public Builder removeExtProto(int i2) {
                    t4 t4Var = this.extProtoBuilder_;
                    if (t4Var != null) {
                        t4Var.r(i2);
                        return this;
                    }
                    ensureExtProtoIsMutable();
                    this.extProto_.remove(i2);
                    onChanged();
                    return this;
                }

                public Builder setAt(int i2) {
                    this.at_ = i2;
                    onChanged();
                    return this;
                }

                public Builder setExt(Struct.Builder builder) {
                    y4 y4Var = this.extBuilder_;
                    if (y4Var != null) {
                        y4Var.h(builder.build());
                        return this;
                    }
                    this.ext_ = builder.build();
                    onChanged();
                    return this;
                }

                public Builder setExtProto(int i2, Any.Builder builder) {
                    t4 t4Var = this.extProtoBuilder_;
                    if (t4Var != null) {
                        t4Var.s(i2, builder.build());
                        return this;
                    }
                    ensureExtProtoIsMutable();
                    this.extProto_.set(i2, builder.build());
                    onChanged();
                    return this;
                }

                public Builder setFlr(double d) {
                    this.flr_ = d;
                    onChanged();
                    return this;
                }

                public Builder setFlrcur(String str) {
                    str.getClass();
                    this.flrcur_ = str;
                    onChanged();
                    return this;
                }

                public Builder setFlrcurBytes(ByteString byteString) {
                    byteString.getClass();
                    com.explorestack.protobuf.b.checkByteStringIsUtf8(byteString);
                    this.flrcur_ = byteString;
                    onChanged();
                    return this;
                }

                public Builder setId(String str) {
                    str.getClass();
                    this.id_ = str;
                    onChanged();
                    return this;
                }

                public Builder setIdBytes(ByteString byteString) {
                    byteString.getClass();
                    com.explorestack.protobuf.b.checkByteStringIsUtf8(byteString);
                    this.id_ = byteString;
                    onChanged();
                    return this;
                }

                public Builder setWadomain(int i2, String str) {
                    str.getClass();
                    ensureWadomainIsMutable();
                    this.wadomain_.set(i2, str);
                    onChanged();
                    return this;
                }

                public Builder setWseat(int i2, String str) {
                    str.getClass();
                    ensureWseatIsMutable();
                    this.wseat_.set(i2, str);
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
                public Deal mo387getDefaultInstanceForType() {
                    return Deal.getDefaultInstance();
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

                public Any.Builder addExtProtoBuilder(int i2) {
                    return (Any.Builder) getExtProtoFieldBuilder().b(i2, Any.getDefaultInstance());
                }

                public Builder setExt(Struct struct) {
                    y4 y4Var = this.extBuilder_;
                    if (y4Var == null) {
                        struct.getClass();
                        this.ext_ = struct;
                        onChanged();
                        return this;
                    }
                    y4Var.h(struct);
                    return this;
                }

                private Builder(e3 e3Var) {
                    super(e3Var);
                    this.id_ = "";
                    this.flrcur_ = "";
                    hq5 hq5Var = hq5.c;
                    this.wseat_ = hq5Var;
                    this.wadomain_ = hq5Var;
                    this.extProto_ = Collections.EMPTY_LIST;
                    maybeForceBuilderInitialization();
                }

                public Builder addExtProto(int i2, Any any) {
                    t4 t4Var = this.extProtoBuilder_;
                    if (t4Var == null) {
                        any.getClass();
                        ensureExtProtoIsMutable();
                        this.extProto_.add(i2, any);
                        onChanged();
                        return this;
                    }
                    t4Var.d(i2, any);
                    return this;
                }

                public Builder setExtProto(int i2, Any any) {
                    t4 t4Var = this.extProtoBuilder_;
                    if (t4Var == null) {
                        any.getClass();
                        ensureExtProtoIsMutable();
                        this.extProto_.set(i2, any);
                        onChanged();
                        return this;
                    }
                    t4Var.s(i2, any);
                    return this;
                }

                public Builder addExtProto(Any any) {
                    t4 t4Var = this.extProtoBuilder_;
                    if (t4Var == null) {
                        any.getClass();
                        ensureExtProtoIsMutable();
                        this.extProto_.add(any);
                        onChanged();
                        return this;
                    }
                    t4Var.e(any);
                    return this;
                }

                public Builder addExtProto(int i2, Any.Builder builder) {
                    t4 t4Var = this.extProtoBuilder_;
                    if (t4Var == null) {
                        ensureExtProtoIsMutable();
                        this.extProto_.add(i2, builder.build());
                        onChanged();
                        return this;
                    }
                    t4Var.d(i2, builder.build());
                    return this;
                }

                @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
                public Builder mergeFrom(Message message) {
                    if (message instanceof Deal) {
                        return mergeFrom((Deal) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:16:0x0023  */
                @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
                public Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
                    Deal deal = null;
                    try {
                        try {
                            Deal deal2 = (Deal) Deal.PARSER.parsePartialFrom(jVar, a2Var);
                            if (deal2 != null) {
                                mergeFrom(deal2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e) {
                            Deal deal3 = (Deal) e.getUnfinishedMessage();
                            try {
                                throw e.unwrapIOException();
                            } catch (Throwable th) {
                                th = th;
                                deal = deal3;
                                if (deal != null) {
                                    mergeFrom(deal);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (deal != null) {
                            mergeFrom(deal);
                        }
                        throw th;
                    }
                }
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
            public ob8 getWadomainList() {
                return this.wadomain_;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.DealOrBuilder
            public ob8 getWseatList() {
                return this.wseat_;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType */
            public Deal mo387getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            public static Deal parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
                return (Deal) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
            }

            public static Deal parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
                return (Deal) PARSER.parseFrom(byteBuffer, a2Var);
            }

            @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            public static Deal parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (Deal) PARSER.parseFrom(byteString);
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Deal parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
                return (Deal) PARSER.parseFrom(byteString, a2Var);
            }

            public static Deal parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (Deal) PARSER.parseFrom(bArr);
            }

            public static Deal parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
                return (Deal) PARSER.parseFrom(bArr, a2Var);
            }

            public static Deal parseFrom(InputStream inputStream) throws IOException {
                return (Deal) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static Deal parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
                return (Deal) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
            }

            public static Deal parseFrom(j jVar) throws IOException {
                return (Deal) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
            }

            public static Deal parseFrom(j jVar, a2 a2Var) throws IOException {
                return (Deal) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
            }

            private Deal(d3 d3Var) {
                super(d3Var);
                this.memoizedIsInitialized = (byte) -1;
            }

            private Deal() {
                this.memoizedIsInitialized = (byte) -1;
                this.id_ = "";
                this.flrcur_ = "";
                hq5 hq5Var = hq5.c;
                this.wseat_ = hq5Var;
                this.wadomain_ = hq5Var;
                this.extProto_ = Collections.EMPTY_LIST;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class Metric extends GeneratedMessageV3 implements MetricOrBuilder {
            public static final int EXT_FIELD_NUMBER = 5;
            public static final int EXT_PROTO_FIELD_NUMBER = 4;
            public static final int TYPE_FIELD_NUMBER = 1;
            public static final int VALUE_FIELD_NUMBER = 2;
            public static final int VENDOR_FIELD_NUMBER = 3;
            private static final long serialVersionUID = 0;
            private List<Any> extProto_;
            private Struct ext_;
            private byte memoizedIsInitialized;
            private volatile Object type_;
            private float value_;
            private volatile Object vendor_;
            private static final Metric DEFAULT_INSTANCE = new Metric();
            private static final il7 PARSER = new g2() { // from class: com.explorestack.protobuf.openrtb.Request.Item.Metric.1
                @Override // defpackage.il7
                public Metric parsePartialFrom(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
                    return new Metric(jVar, a2Var);
                }
            };

            private Metric(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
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
                                        this.type_ = jVar.E();
                                    } else if (iF == 21) {
                                        this.value_ = jVar.r();
                                    } else if (iF == 26) {
                                        this.vendor_ = jVar.E();
                                    } else if (iF == 34) {
                                        if (!z2) {
                                            this.extProto_ = new ArrayList();
                                            z2 = true;
                                        }
                                        this.extProto_.add((Any) jVar.v(Any.parser(), a2Var));
                                    } else if (iF == 42) {
                                        Struct struct = this.ext_;
                                        Struct.Builder builder = struct != null ? struct.toBuilder() : null;
                                        Struct struct2 = (Struct) jVar.v(Struct.parser(), a2Var);
                                        this.ext_ = struct2;
                                        if (builder != null) {
                                            builder.mergeFrom(struct2);
                                            this.ext_ = builder.buildPartial();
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
                        if (z2) {
                            this.extProto_ = Collections.unmodifiableList(this.extProto_);
                        }
                        this.unknownFields = i5VarB.build();
                        makeExtensionsImmutable();
                        throw th;
                    }
                }
                if (z2) {
                    this.extProto_ = Collections.unmodifiableList(this.extProto_);
                }
                this.unknownFields = i5VarB.build();
                makeExtensionsImmutable();
            }

            public static Metric getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return yf7.f4628i;
            }

            public static Builder newBuilder(Metric metric) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(metric);
            }

            public static Metric parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (Metric) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static Metric parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (Metric) PARSER.parseFrom(byteBuffer);
            }

            public static il7 parser() {
                return PARSER;
            }

            @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof Metric)) {
                    return super.equals(obj);
                }
                Metric metric = (Metric) obj;
                if (getType().equals(metric.getType()) && Float.floatToIntBits(getValue()) == Float.floatToIntBits(metric.getValue()) && getVendor().equals(metric.getVendor()) && hasExt() == metric.hasExt()) {
                    return (!hasExt() || getExt().equals(metric.getExt())) && getExtProtoList().equals(metric.getExtProtoList()) && this.unknownFields.equals(metric.unknownFields);
                }
                return false;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.MetricOrBuilder
            public Struct getExt() {
                Struct struct = this.ext_;
                return struct == null ? Struct.getDefaultInstance() : struct;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.MetricOrBuilder
            public mz9 getExtOrBuilder() {
                return getExt();
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.MetricOrBuilder
            public Any getExtProto(int i2) {
                return this.extProto_.get(i2);
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.MetricOrBuilder
            public int getExtProtoCount() {
                return this.extProto_.size();
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.MetricOrBuilder
            public List<Any> getExtProtoList() {
                return this.extProto_;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.MetricOrBuilder
            public fp getExtProtoOrBuilder(int i2) {
                return this.extProto_.get(i2);
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.MetricOrBuilder
            public List<? extends fp> getExtProtoOrBuilderList() {
                return this.extProto_;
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
                int iComputeStringSize = !getTypeBytes().isEmpty() ? GeneratedMessageV3.computeStringSize(1, this.type_) : 0;
                if (this.value_ != 0.0f) {
                    iComputeStringSize += n.j(2);
                }
                if (!getVendorBytes().isEmpty()) {
                    iComputeStringSize += GeneratedMessageV3.computeStringSize(3, this.vendor_);
                }
                for (int i3 = 0; i3 < this.extProto_.size(); i3++) {
                    iComputeStringSize += n.o(4, this.extProto_.get(i3));
                }
                if (this.ext_ != null) {
                    iComputeStringSize += n.o(5, getExt());
                }
                int serializedSize = this.unknownFields.getSerializedSize() + iComputeStringSize;
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.MetricOrBuilder
            public String getType() {
                Object obj = this.type_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.type_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.MetricOrBuilder
            public ByteString getTypeBytes() {
                Object obj = this.type_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.type_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
            public final k5 getUnknownFields() {
                return this.unknownFields;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.MetricOrBuilder
            public float getValue() {
                return this.value_;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.MetricOrBuilder
            public String getVendor() {
                Object obj = this.vendor_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.vendor_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.MetricOrBuilder
            public ByteString getVendorBytes() {
                Object obj = this.vendor_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.vendor_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.Item.MetricOrBuilder
            public boolean hasExt() {
                return this.ext_ != null;
            }

            @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
            public int hashCode() {
                int i2 = this.memoizedHashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = getVendor().hashCode() + ((((Float.floatToIntBits(getValue()) + ((((getType().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53);
                if (hasExt()) {
                    iHashCode = getExt().hashCode() + k5c.b(iHashCode, 37, 5, 53);
                }
                if (getExtProtoCount() > 0) {
                    iHashCode = getExtProtoList().hashCode() + k5c.b(iHashCode, 37, 4, 53);
                }
                int iHashCode2 = this.unknownFields.a.hashCode() + (iHashCode * 29);
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3
            public t3 internalGetFieldAccessorTable() {
                t3 t3Var = yf7.j;
                t3Var.c(Metric.class, Builder.class);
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
                return new Metric();
            }

            @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
            public Builder toBuilder() {
                return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
            public void writeTo(n nVar) throws IOException {
                if (!getTypeBytes().isEmpty()) {
                    GeneratedMessageV3.writeString(nVar, 1, this.type_);
                }
                float f = this.value_;
                if (f != 0.0f) {
                    nVar.K(2, f);
                }
                if (!getVendorBytes().isEmpty()) {
                    GeneratedMessageV3.writeString(nVar, 3, this.vendor_);
                }
                for (int i2 = 0; i2 < this.extProto_.size(); i2++) {
                    nVar.N(4, this.extProto_.get(i2));
                }
                if (this.ext_ != null) {
                    nVar.N(5, getExt());
                }
                this.unknownFields.writeTo(nVar);
            }

            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            public static final class Builder extends d3 implements MetricOrBuilder {
                private int bitField0_;
                private y4 extBuilder_;
                private t4 extProtoBuilder_;
                private List<Any> extProto_;
                private Struct ext_;
                private Object type_;
                private float value_;
                private Object vendor_;

                private Builder() {
                    super(null);
                    this.type_ = "";
                    this.vendor_ = "";
                    this.extProto_ = Collections.EMPTY_LIST;
                    maybeForceBuilderInitialization();
                }

                private void ensureExtProtoIsMutable() {
                    if ((this.bitField0_ & 1) == 0) {
                        this.extProto_ = new ArrayList(this.extProto_);
                        this.bitField0_ |= 1;
                    }
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return yf7.f4628i;
                }

                private y4 getExtFieldBuilder() {
                    if (this.extBuilder_ == null) {
                        this.extBuilder_ = new y4(getExt(), getParentForChildren(), isClean());
                        this.ext_ = null;
                    }
                    return this.extBuilder_;
                }

                private t4 getExtProtoFieldBuilder() {
                    if (this.extProtoBuilder_ == null) {
                        this.extProtoBuilder_ = new t4(this.extProto_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                        this.extProto_ = null;
                    }
                    return this.extProtoBuilder_;
                }

                private void maybeForceBuilderInitialization() {
                    if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                        getExtProtoFieldBuilder();
                    }
                }

                public Builder addAllExtProto(Iterable<? extends Any> iterable) {
                    t4 t4Var = this.extProtoBuilder_;
                    if (t4Var != null) {
                        t4Var.a(iterable);
                        return this;
                    }
                    ensureExtProtoIsMutable();
                    com.explorestack.protobuf.a.addAll((Iterable) iterable, (List) this.extProto_);
                    onChanged();
                    return this;
                }

                public Builder addExtProto(Any.Builder builder) {
                    t4 t4Var = this.extProtoBuilder_;
                    if (t4Var != null) {
                        t4Var.e(builder.build());
                        return this;
                    }
                    ensureExtProtoIsMutable();
                    this.extProto_.add(builder.build());
                    onChanged();
                    return this;
                }

                public Any.Builder addExtProtoBuilder() {
                    return (Any.Builder) getExtProtoFieldBuilder().c(Any.getDefaultInstance());
                }

                @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
                public Metric build() {
                    Metric metricBuildPartial = buildPartial();
                    if (metricBuildPartial.isInitialized()) {
                        return metricBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) metricBuildPartial);
                }

                @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
                public Metric buildPartial() {
                    Metric metric = new Metric(this);
                    metric.type_ = this.type_;
                    metric.value_ = this.value_;
                    metric.vendor_ = this.vendor_;
                    y4 y4Var = this.extBuilder_;
                    if (y4Var == null) {
                        metric.ext_ = this.ext_;
                    } else {
                        metric.ext_ = (Struct) y4Var.a();
                    }
                    t4 t4Var = this.extProtoBuilder_;
                    if (t4Var == null) {
                        if ((this.bitField0_ & 1) != 0) {
                            this.extProto_ = Collections.unmodifiableList(this.extProto_);
                            this.bitField0_ &= -2;
                        }
                        metric.extProto_ = this.extProto_;
                    } else {
                        metric.extProto_ = t4Var.f();
                    }
                    onBuilt();
                    return metric;
                }

                @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
                public Builder clear() {
                    super.clear();
                    this.type_ = "";
                    this.value_ = 0.0f;
                    this.vendor_ = "";
                    if (this.extBuilder_ == null) {
                        this.ext_ = null;
                    } else {
                        this.ext_ = null;
                        this.extBuilder_ = null;
                    }
                    t4 t4Var = this.extProtoBuilder_;
                    if (t4Var != null) {
                        t4Var.g();
                        return this;
                    }
                    this.extProto_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -2;
                    return this;
                }

                public Builder clearExt() {
                    if (this.extBuilder_ == null) {
                        this.ext_ = null;
                        onChanged();
                        return this;
                    }
                    this.ext_ = null;
                    this.extBuilder_ = null;
                    return this;
                }

                public Builder clearExtProto() {
                    t4 t4Var = this.extProtoBuilder_;
                    if (t4Var != null) {
                        t4Var.g();
                        return this;
                    }
                    this.extProto_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -2;
                    onChanged();
                    return this;
                }

                public Builder clearType() {
                    this.type_ = Metric.getDefaultInstance().getType();
                    onChanged();
                    return this;
                }

                public Builder clearValue() {
                    this.value_ = 0.0f;
                    onChanged();
                    return this;
                }

                public Builder clearVendor() {
                    this.vendor_ = Metric.getDefaultInstance().getVendor();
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
                    return yf7.f4628i;
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.MetricOrBuilder
                public Struct getExt() {
                    y4 y4Var = this.extBuilder_;
                    if (y4Var != null) {
                        return (Struct) y4Var.d();
                    }
                    Struct struct = this.ext_;
                    return struct == null ? Struct.getDefaultInstance() : struct;
                }

                public Struct.Builder getExtBuilder() {
                    onChanged();
                    return (Struct.Builder) getExtFieldBuilder().c();
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.MetricOrBuilder
                public mz9 getExtOrBuilder() {
                    y4 y4Var = this.extBuilder_;
                    if (y4Var != null) {
                        return (mz9) y4Var.e();
                    }
                    Struct struct = this.ext_;
                    return struct == null ? Struct.getDefaultInstance() : struct;
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.MetricOrBuilder
                public Any getExtProto(int i2) {
                    t4 t4Var = this.extProtoBuilder_;
                    return t4Var == null ? this.extProto_.get(i2) : (Any) t4Var.l(i2, false);
                }

                public Any.Builder getExtProtoBuilder(int i2) {
                    return (Any.Builder) getExtProtoFieldBuilder().j(i2);
                }

                public List<Any.Builder> getExtProtoBuilderList() {
                    return getExtProtoFieldBuilder().k();
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.MetricOrBuilder
                public int getExtProtoCount() {
                    t4 t4Var = this.extProtoBuilder_;
                    return t4Var == null ? this.extProto_.size() : t4Var.b.size();
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.MetricOrBuilder
                public List<Any> getExtProtoList() {
                    t4 t4Var = this.extProtoBuilder_;
                    return t4Var == null ? Collections.unmodifiableList(this.extProto_) : t4Var.m();
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.MetricOrBuilder
                public fp getExtProtoOrBuilder(int i2) {
                    t4 t4Var = this.extProtoBuilder_;
                    return t4Var == null ? this.extProto_.get(i2) : (fp) t4Var.n(i2);
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.MetricOrBuilder
                public List<? extends fp> getExtProtoOrBuilderList() {
                    t4 t4Var = this.extProtoBuilder_;
                    return t4Var != null ? t4Var.o() : Collections.unmodifiableList(this.extProto_);
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.MetricOrBuilder
                public String getType() {
                    Object obj = this.type_;
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.type_ = stringUtf8;
                    return stringUtf8;
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.MetricOrBuilder
                public ByteString getTypeBytes() {
                    Object obj = this.type_;
                    if (!(obj instanceof String)) {
                        return (ByteString) obj;
                    }
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.type_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.MetricOrBuilder
                public float getValue() {
                    return this.value_;
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.MetricOrBuilder
                public String getVendor() {
                    Object obj = this.vendor_;
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.vendor_ = stringUtf8;
                    return stringUtf8;
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.MetricOrBuilder
                public ByteString getVendorBytes() {
                    Object obj = this.vendor_;
                    if (!(obj instanceof String)) {
                        return (ByteString) obj;
                    }
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.vendor_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }

                @Override // com.explorestack.protobuf.openrtb.Request.Item.MetricOrBuilder
                public boolean hasExt() {
                    return (this.extBuilder_ == null && this.ext_ == null) ? false : true;
                }

                @Override // com.explorestack.protobuf.d3
                public t3 internalGetFieldAccessorTable() {
                    t3 t3Var = yf7.j;
                    t3Var.c(Metric.class, Builder.class);
                    return t3Var;
                }

                @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public Builder mergeExt(Struct struct) {
                    y4 y4Var = this.extBuilder_;
                    if (y4Var != null) {
                        y4Var.f(struct);
                        return this;
                    }
                    Struct struct2 = this.ext_;
                    if (struct2 != null) {
                        this.ext_ = dv9.c(struct2, struct);
                    } else {
                        this.ext_ = struct;
                    }
                    onChanged();
                    return this;
                }

                public Builder mergeFrom(Metric metric) {
                    if (metric == Metric.getDefaultInstance()) {
                        return this;
                    }
                    if (!metric.getType().isEmpty()) {
                        this.type_ = metric.type_;
                        onChanged();
                    }
                    if (metric.getValue() != 0.0f) {
                        setValue(metric.getValue());
                    }
                    if (!metric.getVendor().isEmpty()) {
                        this.vendor_ = metric.vendor_;
                        onChanged();
                    }
                    if (metric.hasExt()) {
                        mergeExt(metric.getExt());
                    }
                    if (this.extProtoBuilder_ == null) {
                        if (!metric.extProto_.isEmpty()) {
                            if (this.extProto_.isEmpty()) {
                                this.extProto_ = metric.extProto_;
                                this.bitField0_ &= -2;
                            } else {
                                ensureExtProtoIsMutable();
                                this.extProto_.addAll(metric.extProto_);
                            }
                            onChanged();
                        }
                    } else if (!metric.extProto_.isEmpty()) {
                        boolean zIsEmpty = this.extProtoBuilder_.b.isEmpty();
                        t4 t4Var = this.extProtoBuilder_;
                        if (zIsEmpty) {
                            t4Var.a = null;
                            this.extProtoBuilder_ = null;
                            this.extProto_ = metric.extProto_;
                            this.bitField0_ &= -2;
                            this.extProtoBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getExtProtoFieldBuilder() : null;
                        } else {
                            t4Var.a(metric.extProto_);
                        }
                    }
                    mergeUnknownFields(((GeneratedMessageV3) metric).unknownFields);
                    onChanged();
                    return this;
                }

                @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
                public final Builder mergeUnknownFields(k5 k5Var) {
                    return (Builder) super.mergeUnknownFields(k5Var);
                }

                public Builder removeExtProto(int i2) {
                    t4 t4Var = this.extProtoBuilder_;
                    if (t4Var != null) {
                        t4Var.r(i2);
                        return this;
                    }
                    ensureExtProtoIsMutable();
                    this.extProto_.remove(i2);
                    onChanged();
                    return this;
                }

                public Builder setExt(Struct.Builder builder) {
                    y4 y4Var = this.extBuilder_;
                    if (y4Var != null) {
                        y4Var.h(builder.build());
                        return this;
                    }
                    this.ext_ = builder.build();
                    onChanged();
                    return this;
                }

                public Builder setExtProto(int i2, Any.Builder builder) {
                    t4 t4Var = this.extProtoBuilder_;
                    if (t4Var != null) {
                        t4Var.s(i2, builder.build());
                        return this;
                    }
                    ensureExtProtoIsMutable();
                    this.extProto_.set(i2, builder.build());
                    onChanged();
                    return this;
                }

                public Builder setType(String str) {
                    str.getClass();
                    this.type_ = str;
                    onChanged();
                    return this;
                }

                public Builder setTypeBytes(ByteString byteString) {
                    byteString.getClass();
                    com.explorestack.protobuf.b.checkByteStringIsUtf8(byteString);
                    this.type_ = byteString;
                    onChanged();
                    return this;
                }

                public Builder setValue(float f) {
                    this.value_ = f;
                    onChanged();
                    return this;
                }

                public Builder setVendor(String str) {
                    str.getClass();
                    this.vendor_ = str;
                    onChanged();
                    return this;
                }

                public Builder setVendorBytes(ByteString byteString) {
                    byteString.getClass();
                    com.explorestack.protobuf.b.checkByteStringIsUtf8(byteString);
                    this.vendor_ = byteString;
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
                public Metric mo387getDefaultInstanceForType() {
                    return Metric.getDefaultInstance();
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

                public Any.Builder addExtProtoBuilder(int i2) {
                    return (Any.Builder) getExtProtoFieldBuilder().b(i2, Any.getDefaultInstance());
                }

                private Builder(e3 e3Var) {
                    super(e3Var);
                    this.type_ = "";
                    this.vendor_ = "";
                    this.extProto_ = Collections.EMPTY_LIST;
                    maybeForceBuilderInitialization();
                }

                public Builder setExt(Struct struct) {
                    y4 y4Var = this.extBuilder_;
                    if (y4Var == null) {
                        struct.getClass();
                        this.ext_ = struct;
                        onChanged();
                        return this;
                    }
                    y4Var.h(struct);
                    return this;
                }

                public Builder addExtProto(int i2, Any any) {
                    t4 t4Var = this.extProtoBuilder_;
                    if (t4Var == null) {
                        any.getClass();
                        ensureExtProtoIsMutable();
                        this.extProto_.add(i2, any);
                        onChanged();
                        return this;
                    }
                    t4Var.d(i2, any);
                    return this;
                }

                public Builder setExtProto(int i2, Any any) {
                    t4 t4Var = this.extProtoBuilder_;
                    if (t4Var == null) {
                        any.getClass();
                        ensureExtProtoIsMutable();
                        this.extProto_.set(i2, any);
                        onChanged();
                        return this;
                    }
                    t4Var.s(i2, any);
                    return this;
                }

                public Builder addExtProto(Any any) {
                    t4 t4Var = this.extProtoBuilder_;
                    if (t4Var == null) {
                        any.getClass();
                        ensureExtProtoIsMutable();
                        this.extProto_.add(any);
                        onChanged();
                        return this;
                    }
                    t4Var.e(any);
                    return this;
                }

                public Builder addExtProto(int i2, Any.Builder builder) {
                    t4 t4Var = this.extProtoBuilder_;
                    if (t4Var == null) {
                        ensureExtProtoIsMutable();
                        this.extProto_.add(i2, builder.build());
                        onChanged();
                        return this;
                    }
                    t4Var.d(i2, builder.build());
                    return this;
                }

                @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
                public Builder mergeFrom(Message message) {
                    if (message instanceof Metric) {
                        return mergeFrom((Metric) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:16:0x0023  */
                @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
                public Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
                    Metric metric = null;
                    try {
                        try {
                            Metric metric2 = (Metric) Metric.PARSER.parsePartialFrom(jVar, a2Var);
                            if (metric2 != null) {
                                mergeFrom(metric2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e) {
                            Metric metric3 = (Metric) e.getUnfinishedMessage();
                            try {
                                throw e.unwrapIOException();
                            } catch (Throwable th) {
                                th = th;
                                metric = metric3;
                                if (metric != null) {
                                    mergeFrom(metric);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (metric != null) {
                            mergeFrom(metric);
                        }
                        throw th;
                    }
                }
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType */
            public Metric mo387getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            public static Metric parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
                return (Metric) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
            }

            public static Metric parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
                return (Metric) PARSER.parseFrom(byteBuffer, a2Var);
            }

            @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            public static Metric parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (Metric) PARSER.parseFrom(byteString);
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Metric parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
                return (Metric) PARSER.parseFrom(byteString, a2Var);
            }

            public static Metric parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (Metric) PARSER.parseFrom(bArr);
            }

            public static Metric parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
                return (Metric) PARSER.parseFrom(bArr, a2Var);
            }

            public static Metric parseFrom(InputStream inputStream) throws IOException {
                return (Metric) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static Metric parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
                return (Metric) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
            }

            public static Metric parseFrom(j jVar) throws IOException {
                return (Metric) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
            }

            public static Metric parseFrom(j jVar, a2 a2Var) throws IOException {
                return (Metric) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
            }

            private Metric(d3 d3Var) {
                super(d3Var);
                this.memoizedIsInitialized = (byte) -1;
            }

            private Metric() {
                this.memoizedIsInitialized = (byte) -1;
                this.type_ = "";
                this.vendor_ = "";
                this.extProto_ = Collections.EMPTY_LIST;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class Builder extends d3 implements ItemOrBuilder {
            private int bitField0_;
            private t4 dealBuilder_;
            private List<Deal> deal_;
            private int dlvy_;
            private Object dt_;
            private int exp_;
            private y4 extBuilder_;
            private t4 extProtoBuilder_;
            private List<Any> extProto_;
            private Struct ext_;
            private double flr_;
            private Object flrcur_;
            private Object id_;
            private t4 metricBuilder_;
            private List<Metric> metric_;
            private boolean private_;
            private int qty_;
            private int seq_;
            private y4 specBuilder_;
            private Any spec_;

            private Builder() {
                super(null);
                this.id_ = "";
                this.flrcur_ = "";
                this.dt_ = "";
                List list = Collections.EMPTY_LIST;
                this.metric_ = list;
                this.deal_ = list;
                this.extProto_ = list;
                maybeForceBuilderInitialization();
            }

            private void ensureDealIsMutable() {
                if ((this.bitField0_ & 2) == 0) {
                    this.deal_ = new ArrayList(this.deal_);
                    this.bitField0_ |= 2;
                }
            }

            private void ensureExtProtoIsMutable() {
                if ((this.bitField0_ & 4) == 0) {
                    this.extProto_ = new ArrayList(this.extProto_);
                    this.bitField0_ |= 4;
                }
            }

            private void ensureMetricIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.metric_ = new ArrayList(this.metric_);
                    this.bitField0_ |= 1;
                }
            }

            private t4 getDealFieldBuilder() {
                if (this.dealBuilder_ == null) {
                    this.dealBuilder_ = new t4(this.deal_, (this.bitField0_ & 2) != 0, getParentForChildren(), isClean());
                    this.deal_ = null;
                }
                return this.dealBuilder_;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return yf7.g;
            }

            private y4 getExtFieldBuilder() {
                if (this.extBuilder_ == null) {
                    this.extBuilder_ = new y4(getExt(), getParentForChildren(), isClean());
                    this.ext_ = null;
                }
                return this.extBuilder_;
            }

            private t4 getExtProtoFieldBuilder() {
                if (this.extProtoBuilder_ == null) {
                    this.extProtoBuilder_ = new t4(this.extProto_, (this.bitField0_ & 4) != 0, getParentForChildren(), isClean());
                    this.extProto_ = null;
                }
                return this.extProtoBuilder_;
            }

            private t4 getMetricFieldBuilder() {
                if (this.metricBuilder_ == null) {
                    this.metricBuilder_ = new t4(this.metric_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    this.metric_ = null;
                }
                return this.metricBuilder_;
            }

            private y4 getSpecFieldBuilder() {
                if (this.specBuilder_ == null) {
                    this.specBuilder_ = new y4(getSpec(), getParentForChildren(), isClean());
                    this.spec_ = null;
                }
                return this.specBuilder_;
            }

            private void maybeForceBuilderInitialization() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    getMetricFieldBuilder();
                    getDealFieldBuilder();
                    getExtProtoFieldBuilder();
                }
            }

            public Builder addAllDeal(Iterable<? extends Deal> iterable) {
                t4 t4Var = this.dealBuilder_;
                if (t4Var != null) {
                    t4Var.a(iterable);
                    return this;
                }
                ensureDealIsMutable();
                com.explorestack.protobuf.a.addAll((Iterable) iterable, (List) this.deal_);
                onChanged();
                return this;
            }

            public Builder addAllExtProto(Iterable<? extends Any> iterable) {
                t4 t4Var = this.extProtoBuilder_;
                if (t4Var != null) {
                    t4Var.a(iterable);
                    return this;
                }
                ensureExtProtoIsMutable();
                com.explorestack.protobuf.a.addAll((Iterable) iterable, (List) this.extProto_);
                onChanged();
                return this;
            }

            public Builder addAllMetric(Iterable<? extends Metric> iterable) {
                t4 t4Var = this.metricBuilder_;
                if (t4Var != null) {
                    t4Var.a(iterable);
                    return this;
                }
                ensureMetricIsMutable();
                com.explorestack.protobuf.a.addAll((Iterable) iterable, (List) this.metric_);
                onChanged();
                return this;
            }

            public Builder addDeal(Deal.Builder builder) {
                t4 t4Var = this.dealBuilder_;
                if (t4Var != null) {
                    t4Var.e(builder.build());
                    return this;
                }
                ensureDealIsMutable();
                this.deal_.add(builder.build());
                onChanged();
                return this;
            }

            public Deal.Builder addDealBuilder() {
                return (Deal.Builder) getDealFieldBuilder().c(Deal.getDefaultInstance());
            }

            public Builder addExtProto(Any.Builder builder) {
                t4 t4Var = this.extProtoBuilder_;
                if (t4Var != null) {
                    t4Var.e(builder.build());
                    return this;
                }
                ensureExtProtoIsMutable();
                this.extProto_.add(builder.build());
                onChanged();
                return this;
            }

            public Any.Builder addExtProtoBuilder() {
                return (Any.Builder) getExtProtoFieldBuilder().c(Any.getDefaultInstance());
            }

            public Builder addMetric(Metric.Builder builder) {
                t4 t4Var = this.metricBuilder_;
                if (t4Var != null) {
                    t4Var.e(builder.build());
                    return this;
                }
                ensureMetricIsMutable();
                this.metric_.add(builder.build());
                onChanged();
                return this;
            }

            public Metric.Builder addMetricBuilder() {
                return (Metric.Builder) getMetricFieldBuilder().c(Metric.getDefaultInstance());
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Item build() {
                Item itemBuildPartial = buildPartial();
                if (itemBuildPartial.isInitialized()) {
                    return itemBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) itemBuildPartial);
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Item buildPartial() {
                Item item = new Item(this);
                item.id_ = this.id_;
                item.qty_ = this.qty_;
                item.seq_ = this.seq_;
                item.flr_ = this.flr_;
                item.flrcur_ = this.flrcur_;
                item.exp_ = this.exp_;
                item.dt_ = this.dt_;
                item.dlvy_ = this.dlvy_;
                t4 t4Var = this.metricBuilder_;
                if (t4Var == null) {
                    if ((this.bitField0_ & 1) != 0) {
                        this.metric_ = Collections.unmodifiableList(this.metric_);
                        this.bitField0_ &= -2;
                    }
                    item.metric_ = this.metric_;
                } else {
                    item.metric_ = t4Var.f();
                }
                t4 t4Var2 = this.dealBuilder_;
                if (t4Var2 == null) {
                    if ((this.bitField0_ & 2) != 0) {
                        this.deal_ = Collections.unmodifiableList(this.deal_);
                        this.bitField0_ &= -3;
                    }
                    item.deal_ = this.deal_;
                } else {
                    item.deal_ = t4Var2.f();
                }
                item.private_ = this.private_;
                y4 y4Var = this.specBuilder_;
                if (y4Var == null) {
                    item.spec_ = this.spec_;
                } else {
                    item.spec_ = (Any) y4Var.a();
                }
                y4 y4Var2 = this.extBuilder_;
                if (y4Var2 == null) {
                    item.ext_ = this.ext_;
                } else {
                    item.ext_ = (Struct) y4Var2.a();
                }
                t4 t4Var3 = this.extProtoBuilder_;
                if (t4Var3 == null) {
                    if ((this.bitField0_ & 4) != 0) {
                        this.extProto_ = Collections.unmodifiableList(this.extProto_);
                        this.bitField0_ &= -5;
                    }
                    item.extProto_ = this.extProto_;
                } else {
                    item.extProto_ = t4Var3.f();
                }
                onBuilt();
                return item;
            }

            @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Builder clear() {
                super.clear();
                this.id_ = "";
                this.qty_ = 0;
                this.seq_ = 0;
                this.flr_ = 0.0d;
                this.flrcur_ = "";
                this.exp_ = 0;
                this.dt_ = "";
                this.dlvy_ = 0;
                t4 t4Var = this.metricBuilder_;
                if (t4Var == null) {
                    this.metric_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -2;
                } else {
                    t4Var.g();
                }
                t4 t4Var2 = this.dealBuilder_;
                if (t4Var2 == null) {
                    this.deal_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -3;
                } else {
                    t4Var2.g();
                }
                this.private_ = false;
                if (this.specBuilder_ == null) {
                    this.spec_ = null;
                } else {
                    this.spec_ = null;
                    this.specBuilder_ = null;
                }
                if (this.extBuilder_ == null) {
                    this.ext_ = null;
                } else {
                    this.ext_ = null;
                    this.extBuilder_ = null;
                }
                t4 t4Var3 = this.extProtoBuilder_;
                if (t4Var3 != null) {
                    t4Var3.g();
                    return this;
                }
                this.extProto_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -5;
                return this;
            }

            public Builder clearDeal() {
                t4 t4Var = this.dealBuilder_;
                if (t4Var != null) {
                    t4Var.g();
                    return this;
                }
                this.deal_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -3;
                onChanged();
                return this;
            }

            public Builder clearDlvy() {
                this.dlvy_ = 0;
                onChanged();
                return this;
            }

            public Builder clearDt() {
                this.dt_ = Item.getDefaultInstance().getDt();
                onChanged();
                return this;
            }

            public Builder clearExp() {
                this.exp_ = 0;
                onChanged();
                return this;
            }

            public Builder clearExt() {
                if (this.extBuilder_ == null) {
                    this.ext_ = null;
                    onChanged();
                    return this;
                }
                this.ext_ = null;
                this.extBuilder_ = null;
                return this;
            }

            public Builder clearExtProto() {
                t4 t4Var = this.extProtoBuilder_;
                if (t4Var != null) {
                    t4Var.g();
                    return this;
                }
                this.extProto_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -5;
                onChanged();
                return this;
            }

            public Builder clearFlr() {
                this.flr_ = 0.0d;
                onChanged();
                return this;
            }

            public Builder clearFlrcur() {
                this.flrcur_ = Item.getDefaultInstance().getFlrcur();
                onChanged();
                return this;
            }

            public Builder clearId() {
                this.id_ = Item.getDefaultInstance().getId();
                onChanged();
                return this;
            }

            public Builder clearMetric() {
                t4 t4Var = this.metricBuilder_;
                if (t4Var != null) {
                    t4Var.g();
                    return this;
                }
                this.metric_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            public Builder clearPrivate() {
                this.private_ = false;
                onChanged();
                return this;
            }

            public Builder clearQty() {
                this.qty_ = 0;
                onChanged();
                return this;
            }

            public Builder clearSeq() {
                this.seq_ = 0;
                onChanged();
                return this;
            }

            public Builder clearSpec() {
                if (this.specBuilder_ == null) {
                    this.spec_ = null;
                    onChanged();
                    return this;
                }
                this.spec_ = null;
                this.specBuilder_ = null;
                return this;
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clone */
            public Builder mo379clone() {
                return (Builder) super.mo379clone();
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public Deal getDeal(int i2) {
                t4 t4Var = this.dealBuilder_;
                return t4Var == null ? this.deal_.get(i2) : (Deal) t4Var.l(i2, false);
            }

            public Deal.Builder getDealBuilder(int i2) {
                return (Deal.Builder) getDealFieldBuilder().j(i2);
            }

            public List<Deal.Builder> getDealBuilderList() {
                return getDealFieldBuilder().k();
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public int getDealCount() {
                t4 t4Var = this.dealBuilder_;
                return t4Var == null ? this.deal_.size() : t4Var.b.size();
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public List<Deal> getDealList() {
                t4 t4Var = this.dealBuilder_;
                return t4Var == null ? Collections.unmodifiableList(this.deal_) : t4Var.m();
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public DealOrBuilder getDealOrBuilder(int i2) {
                t4 t4Var = this.dealBuilder_;
                return t4Var == null ? this.deal_.get(i2) : (DealOrBuilder) t4Var.n(i2);
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public List<? extends DealOrBuilder> getDealOrBuilderList() {
                t4 t4Var = this.dealBuilder_;
                return t4Var != null ? t4Var.o() : Collections.unmodifiableList(this.deal_);
            }

            @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return yf7.g;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public int getDlvy() {
                return this.dlvy_;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public String getDt() {
                Object obj = this.dt_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.dt_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public ByteString getDtBytes() {
                Object obj = this.dt_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.dt_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public int getExp() {
                return this.exp_;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public Struct getExt() {
                y4 y4Var = this.extBuilder_;
                if (y4Var != null) {
                    return (Struct) y4Var.d();
                }
                Struct struct = this.ext_;
                return struct == null ? Struct.getDefaultInstance() : struct;
            }

            public Struct.Builder getExtBuilder() {
                onChanged();
                return (Struct.Builder) getExtFieldBuilder().c();
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public mz9 getExtOrBuilder() {
                y4 y4Var = this.extBuilder_;
                if (y4Var != null) {
                    return (mz9) y4Var.e();
                }
                Struct struct = this.ext_;
                return struct == null ? Struct.getDefaultInstance() : struct;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public Any getExtProto(int i2) {
                t4 t4Var = this.extProtoBuilder_;
                return t4Var == null ? this.extProto_.get(i2) : (Any) t4Var.l(i2, false);
            }

            public Any.Builder getExtProtoBuilder(int i2) {
                return (Any.Builder) getExtProtoFieldBuilder().j(i2);
            }

            public List<Any.Builder> getExtProtoBuilderList() {
                return getExtProtoFieldBuilder().k();
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public int getExtProtoCount() {
                t4 t4Var = this.extProtoBuilder_;
                return t4Var == null ? this.extProto_.size() : t4Var.b.size();
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public List<Any> getExtProtoList() {
                t4 t4Var = this.extProtoBuilder_;
                return t4Var == null ? Collections.unmodifiableList(this.extProto_) : t4Var.m();
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public fp getExtProtoOrBuilder(int i2) {
                t4 t4Var = this.extProtoBuilder_;
                return t4Var == null ? this.extProto_.get(i2) : (fp) t4Var.n(i2);
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public List<? extends fp> getExtProtoOrBuilderList() {
                t4 t4Var = this.extProtoBuilder_;
                return t4Var != null ? t4Var.o() : Collections.unmodifiableList(this.extProto_);
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public double getFlr() {
                return this.flr_;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public String getFlrcur() {
                Object obj = this.flrcur_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.flrcur_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public ByteString getFlrcurBytes() {
                Object obj = this.flrcur_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.flrcur_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public String getId() {
                Object obj = this.id_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.id_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public ByteString getIdBytes() {
                Object obj = this.id_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.id_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public Metric getMetric(int i2) {
                t4 t4Var = this.metricBuilder_;
                return t4Var == null ? this.metric_.get(i2) : (Metric) t4Var.l(i2, false);
            }

            public Metric.Builder getMetricBuilder(int i2) {
                return (Metric.Builder) getMetricFieldBuilder().j(i2);
            }

            public List<Metric.Builder> getMetricBuilderList() {
                return getMetricFieldBuilder().k();
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public int getMetricCount() {
                t4 t4Var = this.metricBuilder_;
                return t4Var == null ? this.metric_.size() : t4Var.b.size();
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public List<Metric> getMetricList() {
                t4 t4Var = this.metricBuilder_;
                return t4Var == null ? Collections.unmodifiableList(this.metric_) : t4Var.m();
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public MetricOrBuilder getMetricOrBuilder(int i2) {
                t4 t4Var = this.metricBuilder_;
                return t4Var == null ? this.metric_.get(i2) : (MetricOrBuilder) t4Var.n(i2);
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public List<? extends MetricOrBuilder> getMetricOrBuilderList() {
                t4 t4Var = this.metricBuilder_;
                return t4Var != null ? t4Var.o() : Collections.unmodifiableList(this.metric_);
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public boolean getPrivate() {
                return this.private_;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public int getQty() {
                return this.qty_;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public int getSeq() {
                return this.seq_;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public Any getSpec() {
                y4 y4Var = this.specBuilder_;
                if (y4Var != null) {
                    return (Any) y4Var.d();
                }
                Any any = this.spec_;
                return any == null ? Any.getDefaultInstance() : any;
            }

            public Any.Builder getSpecBuilder() {
                onChanged();
                return (Any.Builder) getSpecFieldBuilder().c();
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public fp getSpecOrBuilder() {
                y4 y4Var = this.specBuilder_;
                if (y4Var != null) {
                    return (fp) y4Var.e();
                }
                Any any = this.spec_;
                return any == null ? Any.getDefaultInstance() : any;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public boolean hasExt() {
                return (this.extBuilder_ == null && this.ext_ == null) ? false : true;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.ItemOrBuilder
            public boolean hasSpec() {
                return (this.specBuilder_ == null && this.spec_ == null) ? false : true;
            }

            @Override // com.explorestack.protobuf.d3
            public t3 internalGetFieldAccessorTable() {
                t3 t3Var = yf7.f4627h;
                t3Var.c(Item.class, Builder.class);
                return t3Var;
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeExt(Struct struct) {
                y4 y4Var = this.extBuilder_;
                if (y4Var != null) {
                    y4Var.f(struct);
                    return this;
                }
                Struct struct2 = this.ext_;
                if (struct2 != null) {
                    this.ext_ = dv9.c(struct2, struct);
                } else {
                    this.ext_ = struct;
                }
                onChanged();
                return this;
            }

            public Builder mergeFrom(Item item) {
                if (item == Item.getDefaultInstance()) {
                    return this;
                }
                if (!item.getId().isEmpty()) {
                    this.id_ = item.id_;
                    onChanged();
                }
                if (item.getQty() != 0) {
                    setQty(item.getQty());
                }
                if (item.getSeq() != 0) {
                    setSeq(item.getSeq());
                }
                if (item.getFlr() != 0.0d) {
                    setFlr(item.getFlr());
                }
                if (!item.getFlrcur().isEmpty()) {
                    this.flrcur_ = item.flrcur_;
                    onChanged();
                }
                if (item.getExp() != 0) {
                    setExp(item.getExp());
                }
                if (!item.getDt().isEmpty()) {
                    this.dt_ = item.dt_;
                    onChanged();
                }
                if (item.getDlvy() != 0) {
                    setDlvy(item.getDlvy());
                }
                if (this.metricBuilder_ == null) {
                    if (!item.metric_.isEmpty()) {
                        if (this.metric_.isEmpty()) {
                            this.metric_ = item.metric_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureMetricIsMutable();
                            this.metric_.addAll(item.metric_);
                        }
                        onChanged();
                    }
                } else if (!item.metric_.isEmpty()) {
                    boolean zIsEmpty = this.metricBuilder_.b.isEmpty();
                    t4 t4Var = this.metricBuilder_;
                    if (zIsEmpty) {
                        t4Var.a = null;
                        this.metricBuilder_ = null;
                        this.metric_ = item.metric_;
                        this.bitField0_ &= -2;
                        this.metricBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getMetricFieldBuilder() : null;
                    } else {
                        t4Var.a(item.metric_);
                    }
                }
                if (this.dealBuilder_ == null) {
                    if (!item.deal_.isEmpty()) {
                        if (this.deal_.isEmpty()) {
                            this.deal_ = item.deal_;
                            this.bitField0_ &= -3;
                        } else {
                            ensureDealIsMutable();
                            this.deal_.addAll(item.deal_);
                        }
                        onChanged();
                    }
                } else if (!item.deal_.isEmpty()) {
                    boolean zIsEmpty2 = this.dealBuilder_.b.isEmpty();
                    t4 t4Var2 = this.dealBuilder_;
                    if (zIsEmpty2) {
                        t4Var2.a = null;
                        this.dealBuilder_ = null;
                        this.deal_ = item.deal_;
                        this.bitField0_ &= -3;
                        this.dealBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getDealFieldBuilder() : null;
                    } else {
                        t4Var2.a(item.deal_);
                    }
                }
                if (item.getPrivate()) {
                    setPrivate(item.getPrivate());
                }
                if (item.hasSpec()) {
                    mergeSpec(item.getSpec());
                }
                if (item.hasExt()) {
                    mergeExt(item.getExt());
                }
                if (this.extProtoBuilder_ == null) {
                    if (!item.extProto_.isEmpty()) {
                        if (this.extProto_.isEmpty()) {
                            this.extProto_ = item.extProto_;
                            this.bitField0_ &= -5;
                        } else {
                            ensureExtProtoIsMutable();
                            this.extProto_.addAll(item.extProto_);
                        }
                        onChanged();
                    }
                } else if (!item.extProto_.isEmpty()) {
                    boolean zIsEmpty3 = this.extProtoBuilder_.b.isEmpty();
                    t4 t4Var3 = this.extProtoBuilder_;
                    if (zIsEmpty3) {
                        t4Var3.a = null;
                        this.extProtoBuilder_ = null;
                        this.extProto_ = item.extProto_;
                        this.bitField0_ &= -5;
                        this.extProtoBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getExtProtoFieldBuilder() : null;
                    } else {
                        t4Var3.a(item.extProto_);
                    }
                }
                mergeUnknownFields(((GeneratedMessageV3) item).unknownFields);
                onChanged();
                return this;
            }

            public Builder mergeSpec(Any any) {
                y4 y4Var = this.specBuilder_;
                if (y4Var != null) {
                    y4Var.f(any);
                    return this;
                }
                Any any2 = this.spec_;
                if (any2 != null) {
                    this.spec_ = Any.newBuilder(any2).mergeFrom(any).buildPartial();
                } else {
                    this.spec_ = any;
                }
                onChanged();
                return this;
            }

            @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
            public final Builder mergeUnknownFields(k5 k5Var) {
                return (Builder) super.mergeUnknownFields(k5Var);
            }

            public Builder removeDeal(int i2) {
                t4 t4Var = this.dealBuilder_;
                if (t4Var != null) {
                    t4Var.r(i2);
                    return this;
                }
                ensureDealIsMutable();
                this.deal_.remove(i2);
                onChanged();
                return this;
            }

            public Builder removeExtProto(int i2) {
                t4 t4Var = this.extProtoBuilder_;
                if (t4Var != null) {
                    t4Var.r(i2);
                    return this;
                }
                ensureExtProtoIsMutable();
                this.extProto_.remove(i2);
                onChanged();
                return this;
            }

            public Builder removeMetric(int i2) {
                t4 t4Var = this.metricBuilder_;
                if (t4Var != null) {
                    t4Var.r(i2);
                    return this;
                }
                ensureMetricIsMutable();
                this.metric_.remove(i2);
                onChanged();
                return this;
            }

            public Builder setDeal(int i2, Deal.Builder builder) {
                t4 t4Var = this.dealBuilder_;
                if (t4Var != null) {
                    t4Var.s(i2, builder.build());
                    return this;
                }
                ensureDealIsMutable();
                this.deal_.set(i2, builder.build());
                onChanged();
                return this;
            }

            public Builder setDlvy(int i2) {
                this.dlvy_ = i2;
                onChanged();
                return this;
            }

            public Builder setDt(String str) {
                str.getClass();
                this.dt_ = str;
                onChanged();
                return this;
            }

            public Builder setDtBytes(ByteString byteString) {
                byteString.getClass();
                com.explorestack.protobuf.b.checkByteStringIsUtf8(byteString);
                this.dt_ = byteString;
                onChanged();
                return this;
            }

            public Builder setExp(int i2) {
                this.exp_ = i2;
                onChanged();
                return this;
            }

            public Builder setExt(Struct.Builder builder) {
                y4 y4Var = this.extBuilder_;
                if (y4Var != null) {
                    y4Var.h(builder.build());
                    return this;
                }
                this.ext_ = builder.build();
                onChanged();
                return this;
            }

            public Builder setExtProto(int i2, Any.Builder builder) {
                t4 t4Var = this.extProtoBuilder_;
                if (t4Var != null) {
                    t4Var.s(i2, builder.build());
                    return this;
                }
                ensureExtProtoIsMutable();
                this.extProto_.set(i2, builder.build());
                onChanged();
                return this;
            }

            public Builder setFlr(double d) {
                this.flr_ = d;
                onChanged();
                return this;
            }

            public Builder setFlrcur(String str) {
                str.getClass();
                this.flrcur_ = str;
                onChanged();
                return this;
            }

            public Builder setFlrcurBytes(ByteString byteString) {
                byteString.getClass();
                com.explorestack.protobuf.b.checkByteStringIsUtf8(byteString);
                this.flrcur_ = byteString;
                onChanged();
                return this;
            }

            public Builder setId(String str) {
                str.getClass();
                this.id_ = str;
                onChanged();
                return this;
            }

            public Builder setIdBytes(ByteString byteString) {
                byteString.getClass();
                com.explorestack.protobuf.b.checkByteStringIsUtf8(byteString);
                this.id_ = byteString;
                onChanged();
                return this;
            }

            public Builder setMetric(int i2, Metric.Builder builder) {
                t4 t4Var = this.metricBuilder_;
                if (t4Var != null) {
                    t4Var.s(i2, builder.build());
                    return this;
                }
                ensureMetricIsMutable();
                this.metric_.set(i2, builder.build());
                onChanged();
                return this;
            }

            public Builder setPrivate(boolean z) {
                this.private_ = z;
                onChanged();
                return this;
            }

            public Builder setQty(int i2) {
                this.qty_ = i2;
                onChanged();
                return this;
            }

            public Builder setSeq(int i2) {
                this.seq_ = i2;
                onChanged();
                return this;
            }

            public Builder setSpec(Any.Builder builder) {
                y4 y4Var = this.specBuilder_;
                if (y4Var != null) {
                    y4Var.h(builder.build());
                    return this;
                }
                this.spec_ = builder.build();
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
            public Item mo387getDefaultInstanceForType() {
                return Item.getDefaultInstance();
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

            public Deal.Builder addDealBuilder(int i2) {
                return (Deal.Builder) getDealFieldBuilder().b(i2, Deal.getDefaultInstance());
            }

            public Any.Builder addExtProtoBuilder(int i2) {
                return (Any.Builder) getExtProtoFieldBuilder().b(i2, Any.getDefaultInstance());
            }

            public Metric.Builder addMetricBuilder(int i2) {
                return (Metric.Builder) getMetricFieldBuilder().b(i2, Metric.getDefaultInstance());
            }

            public Builder setExt(Struct struct) {
                y4 y4Var = this.extBuilder_;
                if (y4Var == null) {
                    struct.getClass();
                    this.ext_ = struct;
                    onChanged();
                    return this;
                }
                y4Var.h(struct);
                return this;
            }

            public Builder setSpec(Any any) {
                y4 y4Var = this.specBuilder_;
                if (y4Var == null) {
                    any.getClass();
                    this.spec_ = any;
                    onChanged();
                    return this;
                }
                y4Var.h(any);
                return this;
            }

            private Builder(e3 e3Var) {
                super(e3Var);
                this.id_ = "";
                this.flrcur_ = "";
                this.dt_ = "";
                List list = Collections.EMPTY_LIST;
                this.metric_ = list;
                this.deal_ = list;
                this.extProto_ = list;
                maybeForceBuilderInitialization();
            }

            public Builder addDeal(int i2, Deal deal) {
                t4 t4Var = this.dealBuilder_;
                if (t4Var == null) {
                    deal.getClass();
                    ensureDealIsMutable();
                    this.deal_.add(i2, deal);
                    onChanged();
                    return this;
                }
                t4Var.d(i2, deal);
                return this;
            }

            public Builder addExtProto(int i2, Any any) {
                t4 t4Var = this.extProtoBuilder_;
                if (t4Var == null) {
                    any.getClass();
                    ensureExtProtoIsMutable();
                    this.extProto_.add(i2, any);
                    onChanged();
                    return this;
                }
                t4Var.d(i2, any);
                return this;
            }

            public Builder addMetric(int i2, Metric metric) {
                t4 t4Var = this.metricBuilder_;
                if (t4Var == null) {
                    metric.getClass();
                    ensureMetricIsMutable();
                    this.metric_.add(i2, metric);
                    onChanged();
                    return this;
                }
                t4Var.d(i2, metric);
                return this;
            }

            public Builder setDeal(int i2, Deal deal) {
                t4 t4Var = this.dealBuilder_;
                if (t4Var == null) {
                    deal.getClass();
                    ensureDealIsMutable();
                    this.deal_.set(i2, deal);
                    onChanged();
                    return this;
                }
                t4Var.s(i2, deal);
                return this;
            }

            public Builder setExtProto(int i2, Any any) {
                t4 t4Var = this.extProtoBuilder_;
                if (t4Var == null) {
                    any.getClass();
                    ensureExtProtoIsMutable();
                    this.extProto_.set(i2, any);
                    onChanged();
                    return this;
                }
                t4Var.s(i2, any);
                return this;
            }

            public Builder setMetric(int i2, Metric metric) {
                t4 t4Var = this.metricBuilder_;
                if (t4Var == null) {
                    metric.getClass();
                    ensureMetricIsMutable();
                    this.metric_.set(i2, metric);
                    onChanged();
                    return this;
                }
                t4Var.s(i2, metric);
                return this;
            }

            public Builder addDeal(Deal deal) {
                t4 t4Var = this.dealBuilder_;
                if (t4Var == null) {
                    deal.getClass();
                    ensureDealIsMutable();
                    this.deal_.add(deal);
                    onChanged();
                    return this;
                }
                t4Var.e(deal);
                return this;
            }

            public Builder addExtProto(Any any) {
                t4 t4Var = this.extProtoBuilder_;
                if (t4Var == null) {
                    any.getClass();
                    ensureExtProtoIsMutable();
                    this.extProto_.add(any);
                    onChanged();
                    return this;
                }
                t4Var.e(any);
                return this;
            }

            public Builder addMetric(Metric metric) {
                t4 t4Var = this.metricBuilder_;
                if (t4Var == null) {
                    metric.getClass();
                    ensureMetricIsMutable();
                    this.metric_.add(metric);
                    onChanged();
                    return this;
                }
                t4Var.e(metric);
                return this;
            }

            public Builder addDeal(int i2, Deal.Builder builder) {
                t4 t4Var = this.dealBuilder_;
                if (t4Var == null) {
                    ensureDealIsMutable();
                    this.deal_.add(i2, builder.build());
                    onChanged();
                    return this;
                }
                t4Var.d(i2, builder.build());
                return this;
            }

            public Builder addExtProto(int i2, Any.Builder builder) {
                t4 t4Var = this.extProtoBuilder_;
                if (t4Var == null) {
                    ensureExtProtoIsMutable();
                    this.extProto_.add(i2, builder.build());
                    onChanged();
                    return this;
                }
                t4Var.d(i2, builder.build());
                return this;
            }

            public Builder addMetric(int i2, Metric.Builder builder) {
                t4 t4Var = this.metricBuilder_;
                if (t4Var == null) {
                    ensureMetricIsMutable();
                    this.metric_.add(i2, builder.build());
                    onChanged();
                    return this;
                }
                t4Var.d(i2, builder.build());
                return this;
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof Item) {
                    return mergeFrom((Item) message);
                }
                super.mergeFrom(message);
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0023  */
            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
                Item item = null;
                try {
                    try {
                        Item item2 = (Item) Item.PARSER.parsePartialFrom(jVar, a2Var);
                        if (item2 != null) {
                            mergeFrom(item2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        Item item3 = (Item) e.getUnfinishedMessage();
                        try {
                            throw e.unwrapIOException();
                        } catch (Throwable th) {
                            th = th;
                            item = item3;
                            if (item != null) {
                                mergeFrom(item);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (item != null) {
                        mergeFrom(item);
                    }
                    throw th;
                }
            }
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        public Item mo387getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        public static Item parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (Item) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
        }

        public static Item parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
            return (Item) PARSER.parseFrom(byteBuffer, a2Var);
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Item parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Item) PARSER.parseFrom(byteString);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Item parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
            return (Item) PARSER.parseFrom(byteString, a2Var);
        }

        public static Item parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Item) PARSER.parseFrom(bArr);
        }

        public static Item parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
            return (Item) PARSER.parseFrom(bArr, a2Var);
        }

        public static Item parseFrom(InputStream inputStream) throws IOException {
            return (Item) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Item parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (Item) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
        }

        public static Item parseFrom(j jVar) throws IOException {
            return (Item) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
        }

        public static Item parseFrom(j jVar, a2 a2Var) throws IOException {
            return (Item) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
        }

        private Item(d3 d3Var) {
            super(d3Var);
            this.memoizedIsInitialized = (byte) -1;
        }

        private Item() {
            this.memoizedIsInitialized = (byte) -1;
            this.id_ = "";
            this.flrcur_ = "";
            this.dt_ = "";
            List list = Collections.EMPTY_LIST;
            this.metric_ = list;
            this.deal_ = list;
            this.extProto_ = list;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Source extends GeneratedMessageV3 implements SourceOrBuilder {
        public static final int CERT_FIELD_NUMBER = 5;
        public static final int DIGEST_FIELD_NUMBER = 4;
        public static final int DSGVER_FIELD_NUMBER = 3;
        public static final int DS_FIELD_NUMBER = 2;
        public static final int EXT_FIELD_NUMBER = 8;
        public static final int EXT_PROTO_FIELD_NUMBER = 7;
        public static final int PCHAIN_FIELD_NUMBER = 6;
        public static final int TID_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private volatile Object cert_;
        private volatile Object digest_;
        private volatile Object ds_;
        private int dsgver_;
        private List<Any> extProto_;
        private Struct ext_;
        private byte memoizedIsInitialized;
        private volatile Object pchain_;
        private volatile Object tid_;
        private static final Source DEFAULT_INSTANCE = new Source();
        private static final il7 PARSER = new g2() { // from class: com.explorestack.protobuf.openrtb.Request.Source.1
            @Override // defpackage.il7
            public Source parsePartialFrom(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
                return new Source(jVar, a2Var);
            }
        };

        private Source(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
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
                                this.tid_ = jVar.E();
                            } else if (iF == 18) {
                                this.ds_ = jVar.E();
                            } else if (iF == 24) {
                                this.dsgver_ = jVar.G();
                            } else if (iF == 34) {
                                this.digest_ = jVar.E();
                            } else if (iF == 42) {
                                this.cert_ = jVar.E();
                            } else if (iF == 50) {
                                this.pchain_ = jVar.E();
                            } else if (iF == 58) {
                                if (!z2) {
                                    this.extProto_ = new ArrayList();
                                    z2 = true;
                                }
                                this.extProto_.add((Any) jVar.v(Any.parser(), a2Var));
                            } else if (iF == 66) {
                                Struct struct = this.ext_;
                                Struct.Builder builder = struct != null ? struct.toBuilder() : null;
                                Struct struct2 = (Struct) jVar.v(Struct.parser(), a2Var);
                                this.ext_ = struct2;
                                if (builder != null) {
                                    builder.mergeFrom(struct2);
                                    this.ext_ = builder.buildPartial();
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
                    if (z2) {
                        this.extProto_ = Collections.unmodifiableList(this.extProto_);
                    }
                    this.unknownFields = i5VarB.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if (z2) {
                this.extProto_ = Collections.unmodifiableList(this.extProto_);
            }
            this.unknownFields = i5VarB.build();
            makeExtensionsImmutable();
        }

        public static Source getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return yf7.e;
        }

        public static Builder newBuilder(Source source) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(source);
        }

        public static Source parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Source) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Source parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Source) PARSER.parseFrom(byteBuffer);
        }

        public static il7 parser() {
            return PARSER;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Source)) {
                return super.equals(obj);
            }
            Source source = (Source) obj;
            if (getTid().equals(source.getTid()) && getDs().equals(source.getDs()) && getDsgver() == source.getDsgver() && getDigest().equals(source.getDigest()) && getCert().equals(source.getCert()) && getPchain().equals(source.getPchain()) && hasExt() == source.hasExt()) {
                return (!hasExt() || getExt().equals(source.getExt())) && getExtProtoList().equals(source.getExtProtoList()) && this.unknownFields.equals(source.unknownFields);
            }
            return false;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
        public String getCert() {
            Object obj = this.cert_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.cert_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
        public ByteString getCertBytes() {
            Object obj = this.cert_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.cert_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
        public String getDigest() {
            Object obj = this.digest_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.digest_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
        public ByteString getDigestBytes() {
            Object obj = this.digest_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.digest_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
        public String getDs() {
            Object obj = this.ds_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.ds_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
        public ByteString getDsBytes() {
            Object obj = this.ds_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.ds_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
        public int getDsgver() {
            return this.dsgver_;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
        public Struct getExt() {
            Struct struct = this.ext_;
            return struct == null ? Struct.getDefaultInstance() : struct;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
        public mz9 getExtOrBuilder() {
            return getExt();
        }

        @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
        public Any getExtProto(int i2) {
            return this.extProto_.get(i2);
        }

        @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
        public int getExtProtoCount() {
            return this.extProto_.size();
        }

        @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
        public List<Any> getExtProtoList() {
            return this.extProto_;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
        public fp getExtProtoOrBuilder(int i2) {
            return this.extProto_.get(i2);
        }

        @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
        public List<? extends fp> getExtProtoOrBuilderList() {
            return this.extProto_;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public il7 getParserForType() {
            return PARSER;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
        public String getPchain() {
            Object obj = this.pchain_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.pchain_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
        public ByteString getPchainBytes() {
            Object obj = this.pchain_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.pchain_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSize;
            if (i2 != -1) {
                return i2;
            }
            int iComputeStringSize = !getTidBytes().isEmpty() ? GeneratedMessageV3.computeStringSize(1, this.tid_) : 0;
            if (!getDsBytes().isEmpty()) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.ds_);
            }
            int i3 = this.dsgver_;
            if (i3 != 0) {
                iComputeStringSize += n.u(3, i3);
            }
            if (!getDigestBytes().isEmpty()) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(4, this.digest_);
            }
            if (!getCertBytes().isEmpty()) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(5, this.cert_);
            }
            if (!getPchainBytes().isEmpty()) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(6, this.pchain_);
            }
            for (int i4 = 0; i4 < this.extProto_.size(); i4++) {
                iComputeStringSize += n.o(7, this.extProto_.get(i4));
            }
            if (this.ext_ != null) {
                iComputeStringSize += n.o(8, getExt());
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iComputeStringSize;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
        public String getTid() {
            Object obj = this.tid_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.tid_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
        public ByteString getTidBytes() {
            Object obj = this.tid_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.tid_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
        public final k5 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
        public boolean hasExt() {
            return this.ext_ != null;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public int hashCode() {
            int i2 = this.memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = getPchain().hashCode() + ((((getCert().hashCode() + ((((getDigest().hashCode() + ((((getDsgver() + ((((getDs().hashCode() + ((((getTid().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 37) + 6) * 53);
            if (hasExt()) {
                iHashCode = k5c.b(iHashCode, 37, 8, 53) + getExt().hashCode();
            }
            if (getExtProtoCount() > 0) {
                iHashCode = k5c.b(iHashCode, 37, 7, 53) + getExtProtoList().hashCode();
            }
            int iHashCode2 = this.unknownFields.a.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public t3 internalGetFieldAccessorTable() {
            t3 t3Var = yf7.f;
            t3Var.c(Source.class, Builder.class);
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
            return new Source();
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public void writeTo(n nVar) throws IOException {
            if (!getTidBytes().isEmpty()) {
                GeneratedMessageV3.writeString(nVar, 1, this.tid_);
            }
            if (!getDsBytes().isEmpty()) {
                GeneratedMessageV3.writeString(nVar, 2, this.ds_);
            }
            int i2 = this.dsgver_;
            if (i2 != 0) {
                nVar.U(3, i2);
            }
            if (!getDigestBytes().isEmpty()) {
                GeneratedMessageV3.writeString(nVar, 4, this.digest_);
            }
            if (!getCertBytes().isEmpty()) {
                GeneratedMessageV3.writeString(nVar, 5, this.cert_);
            }
            if (!getPchainBytes().isEmpty()) {
                GeneratedMessageV3.writeString(nVar, 6, this.pchain_);
            }
            for (int i3 = 0; i3 < this.extProto_.size(); i3++) {
                nVar.N(7, this.extProto_.get(i3));
            }
            if (this.ext_ != null) {
                nVar.N(8, getExt());
            }
            this.unknownFields.writeTo(nVar);
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class Builder extends d3 implements SourceOrBuilder {
            private int bitField0_;
            private Object cert_;
            private Object digest_;
            private Object ds_;
            private int dsgver_;
            private y4 extBuilder_;
            private t4 extProtoBuilder_;
            private List<Any> extProto_;
            private Struct ext_;
            private Object pchain_;
            private Object tid_;

            private Builder() {
                super(null);
                this.tid_ = "";
                this.ds_ = "";
                this.digest_ = "";
                this.cert_ = "";
                this.pchain_ = "";
                this.extProto_ = Collections.EMPTY_LIST;
                maybeForceBuilderInitialization();
            }

            private void ensureExtProtoIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.extProto_ = new ArrayList(this.extProto_);
                    this.bitField0_ |= 1;
                }
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return yf7.e;
            }

            private y4 getExtFieldBuilder() {
                if (this.extBuilder_ == null) {
                    this.extBuilder_ = new y4(getExt(), getParentForChildren(), isClean());
                    this.ext_ = null;
                }
                return this.extBuilder_;
            }

            private t4 getExtProtoFieldBuilder() {
                if (this.extProtoBuilder_ == null) {
                    this.extProtoBuilder_ = new t4(this.extProto_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    this.extProto_ = null;
                }
                return this.extProtoBuilder_;
            }

            private void maybeForceBuilderInitialization() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    getExtProtoFieldBuilder();
                }
            }

            public Builder addAllExtProto(Iterable<? extends Any> iterable) {
                t4 t4Var = this.extProtoBuilder_;
                if (t4Var != null) {
                    t4Var.a(iterable);
                    return this;
                }
                ensureExtProtoIsMutable();
                com.explorestack.protobuf.a.addAll((Iterable) iterable, (List) this.extProto_);
                onChanged();
                return this;
            }

            public Builder addExtProto(Any.Builder builder) {
                t4 t4Var = this.extProtoBuilder_;
                if (t4Var != null) {
                    t4Var.e(builder.build());
                    return this;
                }
                ensureExtProtoIsMutable();
                this.extProto_.add(builder.build());
                onChanged();
                return this;
            }

            public Any.Builder addExtProtoBuilder() {
                return (Any.Builder) getExtProtoFieldBuilder().c(Any.getDefaultInstance());
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Source build() {
                Source sourceBuildPartial = buildPartial();
                if (sourceBuildPartial.isInitialized()) {
                    return sourceBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) sourceBuildPartial);
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Source buildPartial() {
                Source source = new Source(this);
                source.tid_ = this.tid_;
                source.ds_ = this.ds_;
                source.dsgver_ = this.dsgver_;
                source.digest_ = this.digest_;
                source.cert_ = this.cert_;
                source.pchain_ = this.pchain_;
                y4 y4Var = this.extBuilder_;
                if (y4Var == null) {
                    source.ext_ = this.ext_;
                } else {
                    source.ext_ = (Struct) y4Var.a();
                }
                t4 t4Var = this.extProtoBuilder_;
                if (t4Var == null) {
                    if ((this.bitField0_ & 1) != 0) {
                        this.extProto_ = Collections.unmodifiableList(this.extProto_);
                        this.bitField0_ &= -2;
                    }
                    source.extProto_ = this.extProto_;
                } else {
                    source.extProto_ = t4Var.f();
                }
                onBuilt();
                return source;
            }

            @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Builder clear() {
                super.clear();
                this.tid_ = "";
                this.ds_ = "";
                this.dsgver_ = 0;
                this.digest_ = "";
                this.cert_ = "";
                this.pchain_ = "";
                if (this.extBuilder_ == null) {
                    this.ext_ = null;
                } else {
                    this.ext_ = null;
                    this.extBuilder_ = null;
                }
                t4 t4Var = this.extProtoBuilder_;
                if (t4Var != null) {
                    t4Var.g();
                    return this;
                }
                this.extProto_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
                return this;
            }

            public Builder clearCert() {
                this.cert_ = Source.getDefaultInstance().getCert();
                onChanged();
                return this;
            }

            public Builder clearDigest() {
                this.digest_ = Source.getDefaultInstance().getDigest();
                onChanged();
                return this;
            }

            public Builder clearDs() {
                this.ds_ = Source.getDefaultInstance().getDs();
                onChanged();
                return this;
            }

            public Builder clearDsgver() {
                this.dsgver_ = 0;
                onChanged();
                return this;
            }

            public Builder clearExt() {
                if (this.extBuilder_ == null) {
                    this.ext_ = null;
                    onChanged();
                    return this;
                }
                this.ext_ = null;
                this.extBuilder_ = null;
                return this;
            }

            public Builder clearExtProto() {
                t4 t4Var = this.extProtoBuilder_;
                if (t4Var != null) {
                    t4Var.g();
                    return this;
                }
                this.extProto_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            public Builder clearPchain() {
                this.pchain_ = Source.getDefaultInstance().getPchain();
                onChanged();
                return this;
            }

            public Builder clearTid() {
                this.tid_ = Source.getDefaultInstance().getTid();
                onChanged();
                return this;
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clone */
            public Builder mo379clone() {
                return (Builder) super.mo379clone();
            }

            @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
            public String getCert() {
                Object obj = this.cert_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.cert_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
            public ByteString getCertBytes() {
                Object obj = this.cert_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.cert_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return yf7.e;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
            public String getDigest() {
                Object obj = this.digest_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.digest_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
            public ByteString getDigestBytes() {
                Object obj = this.digest_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.digest_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
            public String getDs() {
                Object obj = this.ds_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.ds_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
            public ByteString getDsBytes() {
                Object obj = this.ds_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.ds_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
            public int getDsgver() {
                return this.dsgver_;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
            public Struct getExt() {
                y4 y4Var = this.extBuilder_;
                if (y4Var != null) {
                    return (Struct) y4Var.d();
                }
                Struct struct = this.ext_;
                return struct == null ? Struct.getDefaultInstance() : struct;
            }

            public Struct.Builder getExtBuilder() {
                onChanged();
                return (Struct.Builder) getExtFieldBuilder().c();
            }

            @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
            public mz9 getExtOrBuilder() {
                y4 y4Var = this.extBuilder_;
                if (y4Var != null) {
                    return (mz9) y4Var.e();
                }
                Struct struct = this.ext_;
                return struct == null ? Struct.getDefaultInstance() : struct;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
            public Any getExtProto(int i2) {
                t4 t4Var = this.extProtoBuilder_;
                return t4Var == null ? this.extProto_.get(i2) : (Any) t4Var.l(i2, false);
            }

            public Any.Builder getExtProtoBuilder(int i2) {
                return (Any.Builder) getExtProtoFieldBuilder().j(i2);
            }

            public List<Any.Builder> getExtProtoBuilderList() {
                return getExtProtoFieldBuilder().k();
            }

            @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
            public int getExtProtoCount() {
                t4 t4Var = this.extProtoBuilder_;
                return t4Var == null ? this.extProto_.size() : t4Var.b.size();
            }

            @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
            public List<Any> getExtProtoList() {
                t4 t4Var = this.extProtoBuilder_;
                return t4Var == null ? Collections.unmodifiableList(this.extProto_) : t4Var.m();
            }

            @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
            public fp getExtProtoOrBuilder(int i2) {
                t4 t4Var = this.extProtoBuilder_;
                return t4Var == null ? this.extProto_.get(i2) : (fp) t4Var.n(i2);
            }

            @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
            public List<? extends fp> getExtProtoOrBuilderList() {
                t4 t4Var = this.extProtoBuilder_;
                return t4Var != null ? t4Var.o() : Collections.unmodifiableList(this.extProto_);
            }

            @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
            public String getPchain() {
                Object obj = this.pchain_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.pchain_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
            public ByteString getPchainBytes() {
                Object obj = this.pchain_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.pchain_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
            public String getTid() {
                Object obj = this.tid_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.tid_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
            public ByteString getTidBytes() {
                Object obj = this.tid_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.tid_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Override // com.explorestack.protobuf.openrtb.Request.SourceOrBuilder
            public boolean hasExt() {
                return (this.extBuilder_ == null && this.ext_ == null) ? false : true;
            }

            @Override // com.explorestack.protobuf.d3
            public t3 internalGetFieldAccessorTable() {
                t3 t3Var = yf7.f;
                t3Var.c(Source.class, Builder.class);
                return t3Var;
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeExt(Struct struct) {
                y4 y4Var = this.extBuilder_;
                if (y4Var != null) {
                    y4Var.f(struct);
                    return this;
                }
                Struct struct2 = this.ext_;
                if (struct2 != null) {
                    this.ext_ = dv9.c(struct2, struct);
                } else {
                    this.ext_ = struct;
                }
                onChanged();
                return this;
            }

            public Builder mergeFrom(Source source) {
                if (source == Source.getDefaultInstance()) {
                    return this;
                }
                if (!source.getTid().isEmpty()) {
                    this.tid_ = source.tid_;
                    onChanged();
                }
                if (!source.getDs().isEmpty()) {
                    this.ds_ = source.ds_;
                    onChanged();
                }
                if (source.getDsgver() != 0) {
                    setDsgver(source.getDsgver());
                }
                if (!source.getDigest().isEmpty()) {
                    this.digest_ = source.digest_;
                    onChanged();
                }
                if (!source.getCert().isEmpty()) {
                    this.cert_ = source.cert_;
                    onChanged();
                }
                if (!source.getPchain().isEmpty()) {
                    this.pchain_ = source.pchain_;
                    onChanged();
                }
                if (source.hasExt()) {
                    mergeExt(source.getExt());
                }
                if (this.extProtoBuilder_ == null) {
                    if (!source.extProto_.isEmpty()) {
                        if (this.extProto_.isEmpty()) {
                            this.extProto_ = source.extProto_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureExtProtoIsMutable();
                            this.extProto_.addAll(source.extProto_);
                        }
                        onChanged();
                    }
                } else if (!source.extProto_.isEmpty()) {
                    boolean zIsEmpty = this.extProtoBuilder_.b.isEmpty();
                    t4 t4Var = this.extProtoBuilder_;
                    if (zIsEmpty) {
                        t4Var.a = null;
                        this.extProtoBuilder_ = null;
                        this.extProto_ = source.extProto_;
                        this.bitField0_ &= -2;
                        this.extProtoBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getExtProtoFieldBuilder() : null;
                    } else {
                        t4Var.a(source.extProto_);
                    }
                }
                mergeUnknownFields(((GeneratedMessageV3) source).unknownFields);
                onChanged();
                return this;
            }

            @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
            public final Builder mergeUnknownFields(k5 k5Var) {
                return (Builder) super.mergeUnknownFields(k5Var);
            }

            public Builder removeExtProto(int i2) {
                t4 t4Var = this.extProtoBuilder_;
                if (t4Var != null) {
                    t4Var.r(i2);
                    return this;
                }
                ensureExtProtoIsMutable();
                this.extProto_.remove(i2);
                onChanged();
                return this;
            }

            public Builder setCert(String str) {
                str.getClass();
                this.cert_ = str;
                onChanged();
                return this;
            }

            public Builder setCertBytes(ByteString byteString) {
                byteString.getClass();
                com.explorestack.protobuf.b.checkByteStringIsUtf8(byteString);
                this.cert_ = byteString;
                onChanged();
                return this;
            }

            public Builder setDigest(String str) {
                str.getClass();
                this.digest_ = str;
                onChanged();
                return this;
            }

            public Builder setDigestBytes(ByteString byteString) {
                byteString.getClass();
                com.explorestack.protobuf.b.checkByteStringIsUtf8(byteString);
                this.digest_ = byteString;
                onChanged();
                return this;
            }

            public Builder setDs(String str) {
                str.getClass();
                this.ds_ = str;
                onChanged();
                return this;
            }

            public Builder setDsBytes(ByteString byteString) {
                byteString.getClass();
                com.explorestack.protobuf.b.checkByteStringIsUtf8(byteString);
                this.ds_ = byteString;
                onChanged();
                return this;
            }

            public Builder setDsgver(int i2) {
                this.dsgver_ = i2;
                onChanged();
                return this;
            }

            public Builder setExt(Struct.Builder builder) {
                y4 y4Var = this.extBuilder_;
                if (y4Var != null) {
                    y4Var.h(builder.build());
                    return this;
                }
                this.ext_ = builder.build();
                onChanged();
                return this;
            }

            public Builder setExtProto(int i2, Any.Builder builder) {
                t4 t4Var = this.extProtoBuilder_;
                if (t4Var != null) {
                    t4Var.s(i2, builder.build());
                    return this;
                }
                ensureExtProtoIsMutable();
                this.extProto_.set(i2, builder.build());
                onChanged();
                return this;
            }

            public Builder setPchain(String str) {
                str.getClass();
                this.pchain_ = str;
                onChanged();
                return this;
            }

            public Builder setPchainBytes(ByteString byteString) {
                byteString.getClass();
                com.explorestack.protobuf.b.checkByteStringIsUtf8(byteString);
                this.pchain_ = byteString;
                onChanged();
                return this;
            }

            public Builder setTid(String str) {
                str.getClass();
                this.tid_ = str;
                onChanged();
                return this;
            }

            public Builder setTidBytes(ByteString byteString) {
                byteString.getClass();
                com.explorestack.protobuf.b.checkByteStringIsUtf8(byteString);
                this.tid_ = byteString;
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
            public Source mo387getDefaultInstanceForType() {
                return Source.getDefaultInstance();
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

            public Any.Builder addExtProtoBuilder(int i2) {
                return (Any.Builder) getExtProtoFieldBuilder().b(i2, Any.getDefaultInstance());
            }

            public Builder setExt(Struct struct) {
                y4 y4Var = this.extBuilder_;
                if (y4Var == null) {
                    struct.getClass();
                    this.ext_ = struct;
                    onChanged();
                    return this;
                }
                y4Var.h(struct);
                return this;
            }

            private Builder(e3 e3Var) {
                super(e3Var);
                this.tid_ = "";
                this.ds_ = "";
                this.digest_ = "";
                this.cert_ = "";
                this.pchain_ = "";
                this.extProto_ = Collections.EMPTY_LIST;
                maybeForceBuilderInitialization();
            }

            public Builder addExtProto(int i2, Any any) {
                t4 t4Var = this.extProtoBuilder_;
                if (t4Var == null) {
                    any.getClass();
                    ensureExtProtoIsMutable();
                    this.extProto_.add(i2, any);
                    onChanged();
                    return this;
                }
                t4Var.d(i2, any);
                return this;
            }

            public Builder setExtProto(int i2, Any any) {
                t4 t4Var = this.extProtoBuilder_;
                if (t4Var == null) {
                    any.getClass();
                    ensureExtProtoIsMutable();
                    this.extProto_.set(i2, any);
                    onChanged();
                    return this;
                }
                t4Var.s(i2, any);
                return this;
            }

            public Builder addExtProto(Any any) {
                t4 t4Var = this.extProtoBuilder_;
                if (t4Var == null) {
                    any.getClass();
                    ensureExtProtoIsMutable();
                    this.extProto_.add(any);
                    onChanged();
                    return this;
                }
                t4Var.e(any);
                return this;
            }

            public Builder addExtProto(int i2, Any.Builder builder) {
                t4 t4Var = this.extProtoBuilder_;
                if (t4Var == null) {
                    ensureExtProtoIsMutable();
                    this.extProto_.add(i2, builder.build());
                    onChanged();
                    return this;
                }
                t4Var.d(i2, builder.build());
                return this;
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof Source) {
                    return mergeFrom((Source) message);
                }
                super.mergeFrom(message);
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0023  */
            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
                Source source = null;
                try {
                    try {
                        Source source2 = (Source) Source.PARSER.parsePartialFrom(jVar, a2Var);
                        if (source2 != null) {
                            mergeFrom(source2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        Source source3 = (Source) e.getUnfinishedMessage();
                        try {
                            throw e.unwrapIOException();
                        } catch (Throwable th) {
                            th = th;
                            source = source3;
                            if (source != null) {
                                mergeFrom(source);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (source != null) {
                        mergeFrom(source);
                    }
                    throw th;
                }
            }
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        public Source mo387getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        public static Source parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (Source) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
        }

        public static Source parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
            return (Source) PARSER.parseFrom(byteBuffer, a2Var);
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Source parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Source) PARSER.parseFrom(byteString);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Source parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
            return (Source) PARSER.parseFrom(byteString, a2Var);
        }

        public static Source parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Source) PARSER.parseFrom(bArr);
        }

        public static Source parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
            return (Source) PARSER.parseFrom(bArr, a2Var);
        }

        public static Source parseFrom(InputStream inputStream) throws IOException {
            return (Source) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Source parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (Source) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
        }

        public static Source parseFrom(j jVar) throws IOException {
            return (Source) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
        }

        public static Source parseFrom(j jVar, a2 a2Var) throws IOException {
            return (Source) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
        }

        private Source(d3 d3Var) {
            super(d3Var);
            this.memoizedIsInitialized = (byte) -1;
        }

        private Source() {
            this.memoizedIsInitialized = (byte) -1;
            this.tid_ = "";
            this.ds_ = "";
            this.digest_ = "";
            this.cert_ = "";
            this.pchain_ = "";
            this.extProto_ = Collections.EMPTY_LIST;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder extends d3 implements b {
        private int at_;
        private int bitField0_;
        private Object cdata_;
        private y4 contextBuilder_;
        private Any context_;
        private iq5 cur_;
        private y4 extBuilder_;
        private t4 extProtoBuilder_;
        private List<Any> extProto_;
        private Struct ext_;
        private Object id_;
        private t4 itemBuilder_;
        private List<Item> item_;
        private int package_;
        private iq5 seat_;
        private y4 sourceBuilder_;
        private Source source_;
        private boolean test_;
        private int tmax_;
        private boolean wseat_;

        private Builder() {
            super(null);
            this.id_ = "";
            hq5 hq5Var = hq5.c;
            this.cur_ = hq5Var;
            this.seat_ = hq5Var;
            this.cdata_ = "";
            List list = Collections.EMPTY_LIST;
            this.item_ = list;
            this.extProto_ = list;
            maybeForceBuilderInitialization();
        }

        private void ensureCurIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.cur_ = new hq5(this.cur_);
                this.bitField0_ |= 1;
            }
        }

        private void ensureExtProtoIsMutable() {
            if ((this.bitField0_ & 8) == 0) {
                this.extProto_ = new ArrayList(this.extProto_);
                this.bitField0_ |= 8;
            }
        }

        private void ensureItemIsMutable() {
            if ((this.bitField0_ & 4) == 0) {
                this.item_ = new ArrayList(this.item_);
                this.bitField0_ |= 4;
            }
        }

        private void ensureSeatIsMutable() {
            if ((this.bitField0_ & 2) == 0) {
                this.seat_ = new hq5(this.seat_);
                this.bitField0_ |= 2;
            }
        }

        private y4 getContextFieldBuilder() {
            if (this.contextBuilder_ == null) {
                this.contextBuilder_ = new y4(getContext(), getParentForChildren(), isClean());
                this.context_ = null;
            }
            return this.contextBuilder_;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return yf7.c;
        }

        private y4 getExtFieldBuilder() {
            if (this.extBuilder_ == null) {
                this.extBuilder_ = new y4(getExt(), getParentForChildren(), isClean());
                this.ext_ = null;
            }
            return this.extBuilder_;
        }

        private t4 getExtProtoFieldBuilder() {
            if (this.extProtoBuilder_ == null) {
                this.extProtoBuilder_ = new t4(this.extProto_, (this.bitField0_ & 8) != 0, getParentForChildren(), isClean());
                this.extProto_ = null;
            }
            return this.extProtoBuilder_;
        }

        private t4 getItemFieldBuilder() {
            if (this.itemBuilder_ == null) {
                this.itemBuilder_ = new t4(this.item_, (this.bitField0_ & 4) != 0, getParentForChildren(), isClean());
                this.item_ = null;
            }
            return this.itemBuilder_;
        }

        private y4 getSourceFieldBuilder() {
            if (this.sourceBuilder_ == null) {
                this.sourceBuilder_ = new y4(getSource(), getParentForChildren(), isClean());
                this.source_ = null;
            }
            return this.sourceBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                getItemFieldBuilder();
                getExtProtoFieldBuilder();
            }
        }

        public Builder addAllCur(Iterable<String> iterable) {
            ensureCurIsMutable();
            com.explorestack.protobuf.a.addAll((Iterable) iterable, (List) this.cur_);
            onChanged();
            return this;
        }

        public Builder addAllExtProto(Iterable<? extends Any> iterable) {
            t4 t4Var = this.extProtoBuilder_;
            if (t4Var != null) {
                t4Var.a(iterable);
                return this;
            }
            ensureExtProtoIsMutable();
            com.explorestack.protobuf.a.addAll((Iterable) iterable, (List) this.extProto_);
            onChanged();
            return this;
        }

        public Builder addAllItem(Iterable<? extends Item> iterable) {
            t4 t4Var = this.itemBuilder_;
            if (t4Var != null) {
                t4Var.a(iterable);
                return this;
            }
            ensureItemIsMutable();
            com.explorestack.protobuf.a.addAll((Iterable) iterable, (List) this.item_);
            onChanged();
            return this;
        }

        public Builder addAllSeat(Iterable<String> iterable) {
            ensureSeatIsMutable();
            com.explorestack.protobuf.a.addAll((Iterable) iterable, (List) this.seat_);
            onChanged();
            return this;
        }

        public Builder addCur(String str) {
            str.getClass();
            ensureCurIsMutable();
            this.cur_.add(str);
            onChanged();
            return this;
        }

        public Builder addCurBytes(ByteString byteString) {
            byteString.getClass();
            com.explorestack.protobuf.b.checkByteStringIsUtf8(byteString);
            ensureCurIsMutable();
            this.cur_.a(byteString);
            onChanged();
            return this;
        }

        public Builder addExtProto(Any.Builder builder) {
            t4 t4Var = this.extProtoBuilder_;
            if (t4Var != null) {
                t4Var.e(builder.build());
                return this;
            }
            ensureExtProtoIsMutable();
            this.extProto_.add(builder.build());
            onChanged();
            return this;
        }

        public Any.Builder addExtProtoBuilder() {
            return (Any.Builder) getExtProtoFieldBuilder().c(Any.getDefaultInstance());
        }

        public Builder addItem(Item.Builder builder) {
            t4 t4Var = this.itemBuilder_;
            if (t4Var != null) {
                t4Var.e(builder.build());
                return this;
            }
            ensureItemIsMutable();
            this.item_.add(builder.build());
            onChanged();
            return this;
        }

        public Item.Builder addItemBuilder() {
            return (Item.Builder) getItemFieldBuilder().c(Item.getDefaultInstance());
        }

        public Builder addSeat(String str) {
            str.getClass();
            ensureSeatIsMutable();
            this.seat_.add(str);
            onChanged();
            return this;
        }

        public Builder addSeatBytes(ByteString byteString) {
            byteString.getClass();
            com.explorestack.protobuf.b.checkByteStringIsUtf8(byteString);
            ensureSeatIsMutable();
            this.seat_.a(byteString);
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Request build() {
            Request requestBuildPartial = buildPartial();
            if (requestBuildPartial.isInitialized()) {
                return requestBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) requestBuildPartial);
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Request buildPartial() {
            Request request = new Request(this);
            request.id_ = this.id_;
            request.test_ = this.test_;
            request.tmax_ = this.tmax_;
            request.at_ = this.at_;
            if ((this.bitField0_ & 1) != 0) {
                this.cur_ = this.cur_.getUnmodifiableView();
                this.bitField0_ &= -2;
            }
            request.cur_ = this.cur_;
            if ((this.bitField0_ & 2) != 0) {
                this.seat_ = this.seat_.getUnmodifiableView();
                this.bitField0_ &= -3;
            }
            request.seat_ = this.seat_;
            request.wseat_ = this.wseat_;
            request.cdata_ = this.cdata_;
            y4 y4Var = this.sourceBuilder_;
            if (y4Var == null) {
                request.source_ = this.source_;
            } else {
                request.source_ = (Source) y4Var.a();
            }
            t4 t4Var = this.itemBuilder_;
            if (t4Var == null) {
                if ((this.bitField0_ & 4) != 0) {
                    this.item_ = Collections.unmodifiableList(this.item_);
                    this.bitField0_ &= -5;
                }
                request.item_ = this.item_;
            } else {
                request.item_ = t4Var.f();
            }
            request.package_ = this.package_;
            y4 y4Var2 = this.contextBuilder_;
            if (y4Var2 == null) {
                request.context_ = this.context_;
            } else {
                request.context_ = (Any) y4Var2.a();
            }
            y4 y4Var3 = this.extBuilder_;
            if (y4Var3 == null) {
                request.ext_ = this.ext_;
            } else {
                request.ext_ = (Struct) y4Var3.a();
            }
            t4 t4Var2 = this.extProtoBuilder_;
            if (t4Var2 == null) {
                if ((this.bitField0_ & 8) != 0) {
                    this.extProto_ = Collections.unmodifiableList(this.extProto_);
                    this.bitField0_ &= -9;
                }
                request.extProto_ = this.extProto_;
            } else {
                request.extProto_ = t4Var2.f();
            }
            onBuilt();
            return request;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Builder clear() {
            super.clear();
            this.id_ = "";
            this.test_ = false;
            this.tmax_ = 0;
            this.at_ = 0;
            hq5 hq5Var = hq5.c;
            this.cur_ = hq5Var;
            int i2 = this.bitField0_;
            this.seat_ = hq5Var;
            this.bitField0_ = i2 & (-4);
            this.wseat_ = false;
            this.cdata_ = "";
            if (this.sourceBuilder_ == null) {
                this.source_ = null;
            } else {
                this.source_ = null;
                this.sourceBuilder_ = null;
            }
            t4 t4Var = this.itemBuilder_;
            if (t4Var == null) {
                this.item_ = Collections.EMPTY_LIST;
                this.bitField0_ = i2 & (-8);
            } else {
                t4Var.g();
            }
            this.package_ = 0;
            if (this.contextBuilder_ == null) {
                this.context_ = null;
            } else {
                this.context_ = null;
                this.contextBuilder_ = null;
            }
            if (this.extBuilder_ == null) {
                this.ext_ = null;
            } else {
                this.ext_ = null;
                this.extBuilder_ = null;
            }
            t4 t4Var2 = this.extProtoBuilder_;
            if (t4Var2 != null) {
                t4Var2.g();
                return this;
            }
            this.extProto_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -9;
            return this;
        }

        public Builder clearAt() {
            this.at_ = 0;
            onChanged();
            return this;
        }

        public Builder clearCdata() {
            this.cdata_ = Request.getDefaultInstance().getCdata();
            onChanged();
            return this;
        }

        public Builder clearContext() {
            if (this.contextBuilder_ == null) {
                this.context_ = null;
                onChanged();
                return this;
            }
            this.context_ = null;
            this.contextBuilder_ = null;
            return this;
        }

        public Builder clearCur() {
            this.cur_ = hq5.c;
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearExt() {
            if (this.extBuilder_ == null) {
                this.ext_ = null;
                onChanged();
                return this;
            }
            this.ext_ = null;
            this.extBuilder_ = null;
            return this;
        }

        public Builder clearExtProto() {
            t4 t4Var = this.extProtoBuilder_;
            if (t4Var != null) {
                t4Var.g();
                return this;
            }
            this.extProto_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -9;
            onChanged();
            return this;
        }

        public Builder clearId() {
            this.id_ = Request.getDefaultInstance().getId();
            onChanged();
            return this;
        }

        public Builder clearItem() {
            t4 t4Var = this.itemBuilder_;
            if (t4Var != null) {
                t4Var.g();
                return this;
            }
            this.item_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -5;
            onChanged();
            return this;
        }

        public Builder clearPackage() {
            this.package_ = 0;
            onChanged();
            return this;
        }

        public Builder clearSeat() {
            this.seat_ = hq5.c;
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        public Builder clearSource() {
            if (this.sourceBuilder_ == null) {
                this.source_ = null;
                onChanged();
                return this;
            }
            this.source_ = null;
            this.sourceBuilder_ = null;
            return this;
        }

        public Builder clearTest() {
            this.test_ = false;
            onChanged();
            return this;
        }

        public Builder clearTmax() {
            this.tmax_ = 0;
            onChanged();
            return this;
        }

        public Builder clearWseat() {
            this.wseat_ = false;
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder
        /* JADX INFO: renamed from: clone */
        public Builder mo379clone() {
            return (Builder) super.mo379clone();
        }

        public int getAt() {
            return this.at_;
        }

        public String getCdata() {
            Object obj = this.cdata_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.cdata_ = stringUtf8;
            return stringUtf8;
        }

        public ByteString getCdataBytes() {
            Object obj = this.cdata_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.cdata_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public Any getContext() {
            y4 y4Var = this.contextBuilder_;
            if (y4Var != null) {
                return (Any) y4Var.d();
            }
            Any any = this.context_;
            return any == null ? Any.getDefaultInstance() : any;
        }

        public Any.Builder getContextBuilder() {
            onChanged();
            return (Any.Builder) getContextFieldBuilder().c();
        }

        public fp getContextOrBuilder() {
            y4 y4Var = this.contextBuilder_;
            if (y4Var != null) {
                return (fp) y4Var.e();
            }
            Any any = this.context_;
            return any == null ? Any.getDefaultInstance() : any;
        }

        public String getCur(int i2) {
            return (String) this.cur_.get(i2);
        }

        public ByteString getCurBytes(int i2) {
            return this.cur_.getByteString(i2);
        }

        public int getCurCount() {
            return this.cur_.size();
        }

        public ob8 getCurList() {
            return this.cur_.getUnmodifiableView();
        }

        @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return yf7.c;
        }

        public Struct getExt() {
            y4 y4Var = this.extBuilder_;
            if (y4Var != null) {
                return (Struct) y4Var.d();
            }
            Struct struct = this.ext_;
            return struct == null ? Struct.getDefaultInstance() : struct;
        }

        public Struct.Builder getExtBuilder() {
            onChanged();
            return (Struct.Builder) getExtFieldBuilder().c();
        }

        public mz9 getExtOrBuilder() {
            y4 y4Var = this.extBuilder_;
            if (y4Var != null) {
                return (mz9) y4Var.e();
            }
            Struct struct = this.ext_;
            return struct == null ? Struct.getDefaultInstance() : struct;
        }

        public Any getExtProto(int i2) {
            t4 t4Var = this.extProtoBuilder_;
            return t4Var == null ? this.extProto_.get(i2) : (Any) t4Var.l(i2, false);
        }

        public Any.Builder getExtProtoBuilder(int i2) {
            return (Any.Builder) getExtProtoFieldBuilder().j(i2);
        }

        public List<Any.Builder> getExtProtoBuilderList() {
            return getExtProtoFieldBuilder().k();
        }

        public int getExtProtoCount() {
            t4 t4Var = this.extProtoBuilder_;
            return t4Var == null ? this.extProto_.size() : t4Var.b.size();
        }

        public List<Any> getExtProtoList() {
            t4 t4Var = this.extProtoBuilder_;
            return t4Var == null ? Collections.unmodifiableList(this.extProto_) : t4Var.m();
        }

        public fp getExtProtoOrBuilder(int i2) {
            t4 t4Var = this.extProtoBuilder_;
            return t4Var == null ? this.extProto_.get(i2) : (fp) t4Var.n(i2);
        }

        public List<? extends fp> getExtProtoOrBuilderList() {
            t4 t4Var = this.extProtoBuilder_;
            return t4Var != null ? t4Var.o() : Collections.unmodifiableList(this.extProto_);
        }

        public String getId() {
            Object obj = this.id_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.id_ = stringUtf8;
            return stringUtf8;
        }

        public ByteString getIdBytes() {
            Object obj = this.id_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.id_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public Item getItem(int i2) {
            t4 t4Var = this.itemBuilder_;
            return t4Var == null ? this.item_.get(i2) : (Item) t4Var.l(i2, false);
        }

        public Item.Builder getItemBuilder(int i2) {
            return (Item.Builder) getItemFieldBuilder().j(i2);
        }

        public List<Item.Builder> getItemBuilderList() {
            return getItemFieldBuilder().k();
        }

        public int getItemCount() {
            t4 t4Var = this.itemBuilder_;
            return t4Var == null ? this.item_.size() : t4Var.b.size();
        }

        public List<Item> getItemList() {
            t4 t4Var = this.itemBuilder_;
            return t4Var == null ? Collections.unmodifiableList(this.item_) : t4Var.m();
        }

        public ItemOrBuilder getItemOrBuilder(int i2) {
            t4 t4Var = this.itemBuilder_;
            return t4Var == null ? this.item_.get(i2) : (ItemOrBuilder) t4Var.n(i2);
        }

        public List<? extends ItemOrBuilder> getItemOrBuilderList() {
            t4 t4Var = this.itemBuilder_;
            return t4Var != null ? t4Var.o() : Collections.unmodifiableList(this.item_);
        }

        public int getPackage() {
            return this.package_;
        }

        public String getSeat(int i2) {
            return (String) this.seat_.get(i2);
        }

        public ByteString getSeatBytes(int i2) {
            return this.seat_.getByteString(i2);
        }

        public int getSeatCount() {
            return this.seat_.size();
        }

        public ob8 getSeatList() {
            return this.seat_.getUnmodifiableView();
        }

        public Source getSource() {
            y4 y4Var = this.sourceBuilder_;
            if (y4Var != null) {
                return (Source) y4Var.d();
            }
            Source source = this.source_;
            return source == null ? Source.getDefaultInstance() : source;
        }

        public Source.Builder getSourceBuilder() {
            onChanged();
            return (Source.Builder) getSourceFieldBuilder().c();
        }

        public SourceOrBuilder getSourceOrBuilder() {
            y4 y4Var = this.sourceBuilder_;
            if (y4Var != null) {
                return (SourceOrBuilder) y4Var.e();
            }
            Source source = this.source_;
            return source == null ? Source.getDefaultInstance() : source;
        }

        public boolean getTest() {
            return this.test_;
        }

        public int getTmax() {
            return this.tmax_;
        }

        public boolean getWseat() {
            return this.wseat_;
        }

        public boolean hasContext() {
            return (this.contextBuilder_ == null && this.context_ == null) ? false : true;
        }

        public boolean hasExt() {
            return (this.extBuilder_ == null && this.ext_ == null) ? false : true;
        }

        public boolean hasSource() {
            return (this.sourceBuilder_ == null && this.source_ == null) ? false : true;
        }

        @Override // com.explorestack.protobuf.d3
        public t3 internalGetFieldAccessorTable() {
            t3 t3Var = yf7.d;
            t3Var.c(Request.class, Builder.class);
            return t3Var;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeContext(Any any) {
            y4 y4Var = this.contextBuilder_;
            if (y4Var != null) {
                y4Var.f(any);
                return this;
            }
            Any any2 = this.context_;
            if (any2 != null) {
                this.context_ = Any.newBuilder(any2).mergeFrom(any).buildPartial();
            } else {
                this.context_ = any;
            }
            onChanged();
            return this;
        }

        public Builder mergeExt(Struct struct) {
            y4 y4Var = this.extBuilder_;
            if (y4Var != null) {
                y4Var.f(struct);
                return this;
            }
            Struct struct2 = this.ext_;
            if (struct2 != null) {
                this.ext_ = dv9.c(struct2, struct);
            } else {
                this.ext_ = struct;
            }
            onChanged();
            return this;
        }

        public Builder mergeFrom(Request request) {
            if (request == Request.getDefaultInstance()) {
                return this;
            }
            if (!request.getId().isEmpty()) {
                this.id_ = request.id_;
                onChanged();
            }
            if (request.getTest()) {
                setTest(request.getTest());
            }
            if (request.getTmax() != 0) {
                setTmax(request.getTmax());
            }
            if (request.getAt() != 0) {
                setAt(request.getAt());
            }
            if (!request.cur_.isEmpty()) {
                if (this.cur_.isEmpty()) {
                    this.cur_ = request.cur_;
                    this.bitField0_ &= -2;
                } else {
                    ensureCurIsMutable();
                    this.cur_.addAll(request.cur_);
                }
                onChanged();
            }
            if (!request.seat_.isEmpty()) {
                if (this.seat_.isEmpty()) {
                    this.seat_ = request.seat_;
                    this.bitField0_ &= -3;
                } else {
                    ensureSeatIsMutable();
                    this.seat_.addAll(request.seat_);
                }
                onChanged();
            }
            if (request.getWseat()) {
                setWseat(request.getWseat());
            }
            if (!request.getCdata().isEmpty()) {
                this.cdata_ = request.cdata_;
                onChanged();
            }
            if (request.hasSource()) {
                mergeSource(request.getSource());
            }
            if (this.itemBuilder_ == null) {
                if (!request.item_.isEmpty()) {
                    if (this.item_.isEmpty()) {
                        this.item_ = request.item_;
                        this.bitField0_ &= -5;
                    } else {
                        ensureItemIsMutable();
                        this.item_.addAll(request.item_);
                    }
                    onChanged();
                }
            } else if (!request.item_.isEmpty()) {
                boolean zIsEmpty = this.itemBuilder_.b.isEmpty();
                t4 t4Var = this.itemBuilder_;
                if (zIsEmpty) {
                    t4Var.a = null;
                    this.itemBuilder_ = null;
                    this.item_ = request.item_;
                    this.bitField0_ &= -5;
                    this.itemBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getItemFieldBuilder() : null;
                } else {
                    t4Var.a(request.item_);
                }
            }
            if (request.getPackage() != 0) {
                setPackage(request.getPackage());
            }
            if (request.hasContext()) {
                mergeContext(request.getContext());
            }
            if (request.hasExt()) {
                mergeExt(request.getExt());
            }
            if (this.extProtoBuilder_ == null) {
                if (!request.extProto_.isEmpty()) {
                    if (this.extProto_.isEmpty()) {
                        this.extProto_ = request.extProto_;
                        this.bitField0_ &= -9;
                    } else {
                        ensureExtProtoIsMutable();
                        this.extProto_.addAll(request.extProto_);
                    }
                    onChanged();
                }
            } else if (!request.extProto_.isEmpty()) {
                boolean zIsEmpty2 = this.extProtoBuilder_.b.isEmpty();
                t4 t4Var2 = this.extProtoBuilder_;
                if (zIsEmpty2) {
                    t4Var2.a = null;
                    this.extProtoBuilder_ = null;
                    this.extProto_ = request.extProto_;
                    this.bitField0_ &= -9;
                    this.extProtoBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getExtProtoFieldBuilder() : null;
                } else {
                    t4Var2.a(request.extProto_);
                }
            }
            mergeUnknownFields(((GeneratedMessageV3) request).unknownFields);
            onChanged();
            return this;
        }

        public Builder mergeSource(Source source) {
            y4 y4Var = this.sourceBuilder_;
            if (y4Var != null) {
                y4Var.f(source);
                return this;
            }
            Source source2 = this.source_;
            if (source2 != null) {
                this.source_ = Source.newBuilder(source2).mergeFrom(source).buildPartial();
            } else {
                this.source_ = source;
            }
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public final Builder mergeUnknownFields(k5 k5Var) {
            return (Builder) super.mergeUnknownFields(k5Var);
        }

        public Builder removeExtProto(int i2) {
            t4 t4Var = this.extProtoBuilder_;
            if (t4Var != null) {
                t4Var.r(i2);
                return this;
            }
            ensureExtProtoIsMutable();
            this.extProto_.remove(i2);
            onChanged();
            return this;
        }

        public Builder removeItem(int i2) {
            t4 t4Var = this.itemBuilder_;
            if (t4Var != null) {
                t4Var.r(i2);
                return this;
            }
            ensureItemIsMutable();
            this.item_.remove(i2);
            onChanged();
            return this;
        }

        public Builder setAt(int i2) {
            this.at_ = i2;
            onChanged();
            return this;
        }

        public Builder setCdata(String str) {
            str.getClass();
            this.cdata_ = str;
            onChanged();
            return this;
        }

        public Builder setCdataBytes(ByteString byteString) {
            byteString.getClass();
            com.explorestack.protobuf.b.checkByteStringIsUtf8(byteString);
            this.cdata_ = byteString;
            onChanged();
            return this;
        }

        public Builder setContext(Any.Builder builder) {
            y4 y4Var = this.contextBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.context_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setCur(int i2, String str) {
            str.getClass();
            ensureCurIsMutable();
            this.cur_.set(i2, str);
            onChanged();
            return this;
        }

        public Builder setExt(Struct.Builder builder) {
            y4 y4Var = this.extBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.ext_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setExtProto(int i2, Any.Builder builder) {
            t4 t4Var = this.extProtoBuilder_;
            if (t4Var != null) {
                t4Var.s(i2, builder.build());
                return this;
            }
            ensureExtProtoIsMutable();
            this.extProto_.set(i2, builder.build());
            onChanged();
            return this;
        }

        public Builder setId(String str) {
            str.getClass();
            this.id_ = str;
            onChanged();
            return this;
        }

        public Builder setIdBytes(ByteString byteString) {
            byteString.getClass();
            com.explorestack.protobuf.b.checkByteStringIsUtf8(byteString);
            this.id_ = byteString;
            onChanged();
            return this;
        }

        public Builder setItem(int i2, Item.Builder builder) {
            t4 t4Var = this.itemBuilder_;
            if (t4Var != null) {
                t4Var.s(i2, builder.build());
                return this;
            }
            ensureItemIsMutable();
            this.item_.set(i2, builder.build());
            onChanged();
            return this;
        }

        public Builder setPackage(int i2) {
            this.package_ = i2;
            onChanged();
            return this;
        }

        public Builder setSeat(int i2, String str) {
            str.getClass();
            ensureSeatIsMutable();
            this.seat_.set(i2, str);
            onChanged();
            return this;
        }

        public Builder setSource(Source.Builder builder) {
            y4 y4Var = this.sourceBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.source_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setTest(boolean z) {
            this.test_ = z;
            onChanged();
            return this;
        }

        public Builder setTmax(int i2) {
            this.tmax_ = i2;
            onChanged();
            return this;
        }

        public Builder setWseat(boolean z) {
            this.wseat_ = z;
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
        public Request mo387getDefaultInstanceForType() {
            return Request.getDefaultInstance();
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

        public Any.Builder addExtProtoBuilder(int i2) {
            return (Any.Builder) getExtProtoFieldBuilder().b(i2, Any.getDefaultInstance());
        }

        public Item.Builder addItemBuilder(int i2) {
            return (Item.Builder) getItemFieldBuilder().b(i2, Item.getDefaultInstance());
        }

        public Builder setContext(Any any) {
            y4 y4Var = this.contextBuilder_;
            if (y4Var == null) {
                any.getClass();
                this.context_ = any;
                onChanged();
                return this;
            }
            y4Var.h(any);
            return this;
        }

        public Builder setExt(Struct struct) {
            y4 y4Var = this.extBuilder_;
            if (y4Var == null) {
                struct.getClass();
                this.ext_ = struct;
                onChanged();
                return this;
            }
            y4Var.h(struct);
            return this;
        }

        public Builder setSource(Source source) {
            y4 y4Var = this.sourceBuilder_;
            if (y4Var == null) {
                source.getClass();
                this.source_ = source;
                onChanged();
                return this;
            }
            y4Var.h(source);
            return this;
        }

        private Builder(e3 e3Var) {
            super(e3Var);
            this.id_ = "";
            hq5 hq5Var = hq5.c;
            this.cur_ = hq5Var;
            this.seat_ = hq5Var;
            this.cdata_ = "";
            List list = Collections.EMPTY_LIST;
            this.item_ = list;
            this.extProto_ = list;
            maybeForceBuilderInitialization();
        }

        public Builder addExtProto(int i2, Any any) {
            t4 t4Var = this.extProtoBuilder_;
            if (t4Var == null) {
                any.getClass();
                ensureExtProtoIsMutable();
                this.extProto_.add(i2, any);
                onChanged();
                return this;
            }
            t4Var.d(i2, any);
            return this;
        }

        public Builder addItem(int i2, Item item) {
            t4 t4Var = this.itemBuilder_;
            if (t4Var == null) {
                item.getClass();
                ensureItemIsMutable();
                this.item_.add(i2, item);
                onChanged();
                return this;
            }
            t4Var.d(i2, item);
            return this;
        }

        public Builder setExtProto(int i2, Any any) {
            t4 t4Var = this.extProtoBuilder_;
            if (t4Var == null) {
                any.getClass();
                ensureExtProtoIsMutable();
                this.extProto_.set(i2, any);
                onChanged();
                return this;
            }
            t4Var.s(i2, any);
            return this;
        }

        public Builder setItem(int i2, Item item) {
            t4 t4Var = this.itemBuilder_;
            if (t4Var == null) {
                item.getClass();
                ensureItemIsMutable();
                this.item_.set(i2, item);
                onChanged();
                return this;
            }
            t4Var.s(i2, item);
            return this;
        }

        public Builder addExtProto(Any any) {
            t4 t4Var = this.extProtoBuilder_;
            if (t4Var == null) {
                any.getClass();
                ensureExtProtoIsMutable();
                this.extProto_.add(any);
                onChanged();
                return this;
            }
            t4Var.e(any);
            return this;
        }

        public Builder addItem(Item item) {
            t4 t4Var = this.itemBuilder_;
            if (t4Var == null) {
                item.getClass();
                ensureItemIsMutable();
                this.item_.add(item);
                onChanged();
                return this;
            }
            t4Var.e(item);
            return this;
        }

        public Builder addExtProto(int i2, Any.Builder builder) {
            t4 t4Var = this.extProtoBuilder_;
            if (t4Var == null) {
                ensureExtProtoIsMutable();
                this.extProto_.add(i2, builder.build());
                onChanged();
                return this;
            }
            t4Var.d(i2, builder.build());
            return this;
        }

        public Builder addItem(int i2, Item.Builder builder) {
            t4 t4Var = this.itemBuilder_;
            if (t4Var == null) {
                ensureItemIsMutable();
                this.item_.add(i2, builder.build());
                onChanged();
                return this;
            }
            t4Var.d(i2, builder.build());
            return this;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof Request) {
                return mergeFrom((Request) message);
            }
            super.mergeFrom(message);
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0023  */
        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
            Request request = null;
            try {
                try {
                    Request request2 = (Request) Request.PARSER.parsePartialFrom(jVar, a2Var);
                    if (request2 != null) {
                        mergeFrom(request2);
                    }
                    return this;
                } catch (InvalidProtocolBufferException e) {
                    Request request3 = (Request) e.getUnfinishedMessage();
                    try {
                        throw e.unwrapIOException();
                    } catch (Throwable th) {
                        th = th;
                        request = request3;
                        if (request != null) {
                            mergeFrom(request);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (request != null) {
                    mergeFrom(request);
                }
                throw th;
            }
        }
    }

    public ob8 getCurList() {
        return this.cur_;
    }

    public ob8 getSeatList() {
        return this.seat_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public Request mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    public static Request parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (Request) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static Request parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (Request) PARSER.parseFrom(byteBuffer, a2Var);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static Request parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Request) PARSER.parseFrom(byteString);
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Request parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (Request) PARSER.parseFrom(byteString, a2Var);
    }

    public static Request parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Request) PARSER.parseFrom(bArr);
    }

    public static Request parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (Request) PARSER.parseFrom(bArr, a2Var);
    }

    public static Request parseFrom(InputStream inputStream) throws IOException {
        return (Request) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static Request parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (Request) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static Request parseFrom(j jVar) throws IOException {
        return (Request) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    public static Request parseFrom(j jVar, a2 a2Var) throws IOException {
        return (Request) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    private Request(d3 d3Var) {
        super(d3Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    private Request() {
        this.memoizedIsInitialized = (byte) -1;
        this.id_ = "";
        hq5 hq5Var = hq5.c;
        this.cur_ = hq5Var;
        this.seat_ = hq5Var;
        this.cdata_ = "";
        List list = Collections.EMPTY_LIST;
        this.item_ = list;
        this.extProto_ = list;
    }
}
