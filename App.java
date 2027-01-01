package io.bidmachine.protobuf.sdk;

import com.explorestack.protobuf.AbstractMessage;
import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.GeneratedMessageV3;
import com.explorestack.protobuf.InvalidProtocolBufferException;
import com.explorestack.protobuf.Message;
import com.explorestack.protobuf.Timestamp;
import com.explorestack.protobuf.a;
import com.explorestack.protobuf.a2;
import com.explorestack.protobuf.b;
import com.explorestack.protobuf.d3;
import com.explorestack.protobuf.e3;
import com.explorestack.protobuf.i5;
import com.explorestack.protobuf.j;
import com.explorestack.protobuf.k5;
import com.explorestack.protobuf.n;
import com.explorestack.protobuf.t3;
import com.explorestack.protobuf.w3;
import com.explorestack.protobuf.y4;
import defpackage.g2;
import defpackage.hq5;
import defpackage.il7;
import defpackage.iq5;
import defpackage.k5c;
import defpackage.ob8;
import defpackage.uda;
import defpackage.v64;
import defpackage.y02;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class App extends GeneratedMessageV3 implements AppOrBuilder {
    public static final int APP_NAME_FIELD_NUMBER = 1;
    public static final int APP_VER_FIELD_NUMBER = 2;
    public static final int FIRST_LAUNCH_TIME_FIELD_NUMBER = 5;
    public static final int FMWNAME_FIELD_NUMBER = 8;
    public static final int INSTALL_BEGIN_SERVER_TIMESTAMP_FIELD_NUMBER = 13;
    public static final int INSTALL_REFERRER_CLICK_SERVER_TIMESTAMP_FIELD_NUMBER = 12;
    public static final int INSTALL_REFERRER_CLICK_TIMESTAMP_FIELD_NUMBER = 10;
    public static final int INSTALL_REFERRER_URL_FIELD_NUMBER = 9;
    public static final int INSTALL_TIME_FIELD_NUMBER = 4;
    public static final int INSTALL_VERSION_FIELD_NUMBER = 14;
    public static final int IS_GOOGLE_PLAY_INSTANT_FIELD_NUMBER = 15;
    public static final int RELEASE_FIELD_NUMBER = 3;
    public static final int SDK_INSTALL_TIME_FIELD_NUMBER = 16;
    public static final int STORECAT_FIELD_NUMBER = 6;
    public static final int STORESUBCAT_FIELD_NUMBER = 7;
    private static final long serialVersionUID = 0;
    private volatile Object appName_;
    private volatile Object appVer_;
    private Timestamp firstLaunchTime_;
    private volatile Object fmwname_;
    private Timestamp installBeginServerTimestamp_;
    private Timestamp installReferrerClickServerTimestamp_;
    private Timestamp installReferrerClickTimestamp_;
    private volatile Object installReferrerUrl_;
    private Timestamp installTime_;
    private volatile Object installVersion_;
    private boolean isGooglePlayInstant_;
    private byte memoizedIsInitialized;
    private com.explorestack.protobuf.adcom.Context.App.Release release_;
    private Timestamp sdkInstallTime_;
    private volatile Object storecat_;
    private iq5 storesubcat_;
    private static final App DEFAULT_INSTANCE = new App();
    private static final il7 PARSER = new g2() { // from class: io.bidmachine.protobuf.sdk.App.1
        @Override // defpackage.il7
        public App parsePartialFrom(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
            return new App(jVar, a2Var);
        }
    };

    private App(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
        this();
        a2Var.getClass();
        i5 i5VarB = k5.b();
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                try {
                    int iF = jVar.F();
                    switch (iF) {
                        case 0:
                            break;
                        case 10:
                            this.appName_ = jVar.E();
                            continue;
                        case 18:
                            this.appVer_ = jVar.E();
                            continue;
                        case 26:
                            com.explorestack.protobuf.adcom.Context.App.Release release = this.release_;
                            com.explorestack.protobuf.adcom.Context.App.Release.Builder builder = release != null ? release.toBuilder() : null;
                            com.explorestack.protobuf.adcom.Context.App.Release release2 = (com.explorestack.protobuf.adcom.Context.App.Release) jVar.v(com.explorestack.protobuf.adcom.Context.App.Release.parser(), a2Var);
                            this.release_ = release2;
                            if (builder != null) {
                                builder.mergeFrom(release2);
                                this.release_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 34:
                            Timestamp timestamp = this.installTime_;
                            Timestamp.Builder builder2 = timestamp != null ? timestamp.toBuilder() : null;
                            Timestamp timestamp2 = (Timestamp) jVar.v(Timestamp.parser(), a2Var);
                            this.installTime_ = timestamp2;
                            if (builder2 != null) {
                                builder2.mergeFrom(timestamp2);
                                this.installTime_ = builder2.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 42:
                            Timestamp timestamp3 = this.firstLaunchTime_;
                            Timestamp.Builder builder3 = timestamp3 != null ? timestamp3.toBuilder() : null;
                            Timestamp timestamp4 = (Timestamp) jVar.v(Timestamp.parser(), a2Var);
                            this.firstLaunchTime_ = timestamp4;
                            if (builder3 != null) {
                                builder3.mergeFrom(timestamp4);
                                this.firstLaunchTime_ = builder3.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 50:
                            this.storecat_ = jVar.E();
                            continue;
                        case 58:
                            String strE = jVar.E();
                            z2 = z2;
                            if (!z2) {
                                this.storesubcat_ = new hq5();
                                z2 = true;
                            }
                            this.storesubcat_.add(strE);
                            continue;
                        case 66:
                            this.fmwname_ = jVar.E();
                            continue;
                        case 74:
                            this.installReferrerUrl_ = jVar.E();
                            continue;
                        case 82:
                            Timestamp timestamp5 = this.installReferrerClickTimestamp_;
                            Timestamp.Builder builder4 = timestamp5 != null ? timestamp5.toBuilder() : null;
                            Timestamp timestamp6 = (Timestamp) jVar.v(Timestamp.parser(), a2Var);
                            this.installReferrerClickTimestamp_ = timestamp6;
                            if (builder4 != null) {
                                builder4.mergeFrom(timestamp6);
                                this.installReferrerClickTimestamp_ = builder4.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 98:
                            Timestamp timestamp7 = this.installReferrerClickServerTimestamp_;
                            Timestamp.Builder builder5 = timestamp7 != null ? timestamp7.toBuilder() : null;
                            Timestamp timestamp8 = (Timestamp) jVar.v(Timestamp.parser(), a2Var);
                            this.installReferrerClickServerTimestamp_ = timestamp8;
                            if (builder5 != null) {
                                builder5.mergeFrom(timestamp8);
                                this.installReferrerClickServerTimestamp_ = builder5.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 106:
                            Timestamp timestamp9 = this.installBeginServerTimestamp_;
                            Timestamp.Builder builder6 = timestamp9 != null ? timestamp9.toBuilder() : null;
                            Timestamp timestamp10 = (Timestamp) jVar.v(Timestamp.parser(), a2Var);
                            this.installBeginServerTimestamp_ = timestamp10;
                            if (builder6 != null) {
                                builder6.mergeFrom(timestamp10);
                                this.installBeginServerTimestamp_ = builder6.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 114:
                            this.installVersion_ = jVar.E();
                            continue;
                        case 120:
                            this.isGooglePlayInstant_ = jVar.l();
                            continue;
                        case 130:
                            Timestamp timestamp11 = this.sdkInstallTime_;
                            Timestamp.Builder builder7 = timestamp11 != null ? timestamp11.toBuilder() : null;
                            Timestamp timestamp12 = (Timestamp) jVar.v(Timestamp.parser(), a2Var);
                            this.sdkInstallTime_ = timestamp12;
                            if (builder7 != null) {
                                builder7.mergeFrom(timestamp12);
                                this.sdkInstallTime_ = builder7.buildPartial();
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
                if (z2) {
                    this.storesubcat_ = this.storesubcat_.getUnmodifiableView();
                }
                this.unknownFields = i5VarB.build();
                makeExtensionsImmutable();
                throw th;
            }
        }
        if (z2) {
            this.storesubcat_ = this.storesubcat_.getUnmodifiableView();
        }
        this.unknownFields = i5VarB.build();
        makeExtensionsImmutable();
    }

    public static App getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SDKContextProto.internal_static_bidmachine_protobuf_sdk_context_App_descriptor;
    }

    public static Builder newBuilder(App app) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(app);
    }

    public static App parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (App) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static App parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (App) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof App)) {
            return super.equals(obj);
        }
        App app = (App) obj;
        if (!getAppName().equals(app.getAppName()) || !getAppVer().equals(app.getAppVer()) || hasRelease() != app.hasRelease()) {
            return false;
        }
        if ((hasRelease() && !getRelease().equals(app.getRelease())) || hasInstallTime() != app.hasInstallTime()) {
            return false;
        }
        if ((hasInstallTime() && !getInstallTime().equals(app.getInstallTime())) || hasFirstLaunchTime() != app.hasFirstLaunchTime()) {
            return false;
        }
        if ((hasFirstLaunchTime() && !getFirstLaunchTime().equals(app.getFirstLaunchTime())) || !getStorecat().equals(app.getStorecat()) || !getStoresubcatList().equals(app.getStoresubcatList()) || !getFmwname().equals(app.getFmwname()) || !getInstallReferrerUrl().equals(app.getInstallReferrerUrl()) || hasInstallReferrerClickTimestamp() != app.hasInstallReferrerClickTimestamp()) {
            return false;
        }
        if ((hasInstallReferrerClickTimestamp() && !getInstallReferrerClickTimestamp().equals(app.getInstallReferrerClickTimestamp())) || hasInstallReferrerClickServerTimestamp() != app.hasInstallReferrerClickServerTimestamp()) {
            return false;
        }
        if ((hasInstallReferrerClickServerTimestamp() && !getInstallReferrerClickServerTimestamp().equals(app.getInstallReferrerClickServerTimestamp())) || hasInstallBeginServerTimestamp() != app.hasInstallBeginServerTimestamp()) {
            return false;
        }
        if ((!hasInstallBeginServerTimestamp() || getInstallBeginServerTimestamp().equals(app.getInstallBeginServerTimestamp())) && getInstallVersion().equals(app.getInstallVersion()) && getIsGooglePlayInstant() == app.getIsGooglePlayInstant() && hasSdkInstallTime() == app.hasSdkInstallTime()) {
            return (!hasSdkInstallTime() || getSdkInstallTime().equals(app.getSdkInstallTime())) && this.unknownFields.equals(app.unknownFields);
        }
        return false;
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public String getAppName() {
        Object obj = this.appName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.appName_ = stringUtf8;
        return stringUtf8;
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public ByteString getAppNameBytes() {
        Object obj = this.appName_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.appName_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public String getAppVer() {
        Object obj = this.appVer_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.appVer_ = stringUtf8;
        return stringUtf8;
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public ByteString getAppVerBytes() {
        Object obj = this.appVer_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.appVer_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public Timestamp getFirstLaunchTime() {
        Timestamp timestamp = this.firstLaunchTime_;
        return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public uda getFirstLaunchTimeOrBuilder() {
        return getFirstLaunchTime();
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public String getFmwname() {
        Object obj = this.fmwname_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.fmwname_ = stringUtf8;
        return stringUtf8;
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public ByteString getFmwnameBytes() {
        Object obj = this.fmwname_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.fmwname_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public Timestamp getInstallBeginServerTimestamp() {
        Timestamp timestamp = this.installBeginServerTimestamp_;
        return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public uda getInstallBeginServerTimestampOrBuilder() {
        return getInstallBeginServerTimestamp();
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public Timestamp getInstallReferrerClickServerTimestamp() {
        Timestamp timestamp = this.installReferrerClickServerTimestamp_;
        return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public uda getInstallReferrerClickServerTimestampOrBuilder() {
        return getInstallReferrerClickServerTimestamp();
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public Timestamp getInstallReferrerClickTimestamp() {
        Timestamp timestamp = this.installReferrerClickTimestamp_;
        return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public uda getInstallReferrerClickTimestampOrBuilder() {
        return getInstallReferrerClickTimestamp();
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public String getInstallReferrerUrl() {
        Object obj = this.installReferrerUrl_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.installReferrerUrl_ = stringUtf8;
        return stringUtf8;
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public ByteString getInstallReferrerUrlBytes() {
        Object obj = this.installReferrerUrl_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.installReferrerUrl_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public Timestamp getInstallTime() {
        Timestamp timestamp = this.installTime_;
        return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public uda getInstallTimeOrBuilder() {
        return getInstallTime();
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public String getInstallVersion() {
        Object obj = this.installVersion_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.installVersion_ = stringUtf8;
        return stringUtf8;
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public ByteString getInstallVersionBytes() {
        Object obj = this.installVersion_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.installVersion_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public boolean getIsGooglePlayInstant() {
        return this.isGooglePlayInstant_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public il7 getParserForType() {
        return PARSER;
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public com.explorestack.protobuf.adcom.Context.App.Release getRelease() {
        com.explorestack.protobuf.adcom.Context.App.Release release = this.release_;
        return release == null ? com.explorestack.protobuf.adcom.Context.App.Release.getDefaultInstance() : release;
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public com.explorestack.protobuf.adcom.Context.App.ReleaseOrBuilder getReleaseOrBuilder() {
        return getRelease();
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public Timestamp getSdkInstallTime() {
        Timestamp timestamp = this.sdkInstallTime_;
        return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public uda getSdkInstallTimeOrBuilder() {
        return getSdkInstallTime();
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public int getSerializedSize() {
        int i2 = this.memoizedSize;
        if (i2 != -1) {
            return i2;
        }
        int iComputeStringSize = !getAppNameBytes().isEmpty() ? GeneratedMessageV3.computeStringSize(1, this.appName_) : 0;
        if (!getAppVerBytes().isEmpty()) {
            iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.appVer_);
        }
        if (this.release_ != null) {
            iComputeStringSize += n.o(3, getRelease());
        }
        if (this.installTime_ != null) {
            iComputeStringSize += n.o(4, getInstallTime());
        }
        if (this.firstLaunchTime_ != null) {
            iComputeStringSize += n.o(5, getFirstLaunchTime());
        }
        if (!getStorecatBytes().isEmpty()) {
            iComputeStringSize += GeneratedMessageV3.computeStringSize(6, this.storecat_);
        }
        int iE = 0;
        for (int i3 = 0; i3 < this.storesubcat_.size(); i3++) {
            iE = y02.e(this.storesubcat_, i3, iE);
        }
        int size = getStoresubcatList().size() + iComputeStringSize + iE;
        if (!getFmwnameBytes().isEmpty()) {
            size += GeneratedMessageV3.computeStringSize(8, this.fmwname_);
        }
        if (!getInstallReferrerUrlBytes().isEmpty()) {
            size += GeneratedMessageV3.computeStringSize(9, this.installReferrerUrl_);
        }
        if (this.installReferrerClickTimestamp_ != null) {
            size += n.o(10, getInstallReferrerClickTimestamp());
        }
        if (this.installReferrerClickServerTimestamp_ != null) {
            size += n.o(12, getInstallReferrerClickServerTimestamp());
        }
        if (this.installBeginServerTimestamp_ != null) {
            size += n.o(13, getInstallBeginServerTimestamp());
        }
        if (!getInstallVersionBytes().isEmpty()) {
            size += GeneratedMessageV3.computeStringSize(14, this.installVersion_);
        }
        if (this.isGooglePlayInstant_) {
            size += n.c(15);
        }
        if (this.sdkInstallTime_ != null) {
            size += n.o(16, getSdkInstallTime());
        }
        int serializedSize = this.unknownFields.getSerializedSize() + size;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public String getStorecat() {
        Object obj = this.storecat_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.storecat_ = stringUtf8;
        return stringUtf8;
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public ByteString getStorecatBytes() {
        Object obj = this.storecat_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.storecat_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public String getStoresubcat(int i2) {
        return (String) this.storesubcat_.get(i2);
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public ByteString getStoresubcatBytes(int i2) {
        return this.storesubcat_.getByteString(i2);
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public int getStoresubcatCount() {
        return this.storesubcat_.size();
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
    public final k5 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public boolean hasFirstLaunchTime() {
        return this.firstLaunchTime_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public boolean hasInstallBeginServerTimestamp() {
        return this.installBeginServerTimestamp_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public boolean hasInstallReferrerClickServerTimestamp() {
        return this.installReferrerClickServerTimestamp_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public boolean hasInstallReferrerClickTimestamp() {
        return this.installReferrerClickTimestamp_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public boolean hasInstallTime() {
        return this.installTime_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public boolean hasRelease() {
        return this.release_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public boolean hasSdkInstallTime() {
        return this.sdkInstallTime_ != null;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public int hashCode() {
        int i2 = this.memoizedHashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = getAppVer().hashCode() + ((((getAppName().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53);
        if (hasRelease()) {
            iHashCode = k5c.b(iHashCode, 37, 3, 53) + getRelease().hashCode();
        }
        if (hasInstallTime()) {
            iHashCode = k5c.b(iHashCode, 37, 4, 53) + getInstallTime().hashCode();
        }
        if (hasFirstLaunchTime()) {
            iHashCode = k5c.b(iHashCode, 37, 5, 53) + getFirstLaunchTime().hashCode();
        }
        int iHashCode2 = getStorecat().hashCode() + k5c.b(iHashCode, 37, 6, 53);
        if (getStoresubcatCount() > 0) {
            iHashCode2 = getStoresubcatList().hashCode() + k5c.b(iHashCode2, 37, 7, 53);
        }
        int iHashCode3 = getInstallReferrerUrl().hashCode() + ((((getFmwname().hashCode() + k5c.b(iHashCode2, 37, 8, 53)) * 37) + 9) * 53);
        if (hasInstallReferrerClickTimestamp()) {
            iHashCode3 = k5c.b(iHashCode3, 37, 10, 53) + getInstallReferrerClickTimestamp().hashCode();
        }
        if (hasInstallReferrerClickServerTimestamp()) {
            iHashCode3 = k5c.b(iHashCode3, 37, 12, 53) + getInstallReferrerClickServerTimestamp().hashCode();
        }
        if (hasInstallBeginServerTimestamp()) {
            iHashCode3 = k5c.b(iHashCode3, 37, 13, 53) + getInstallBeginServerTimestamp().hashCode();
        }
        int iC = w3.c(getIsGooglePlayInstant()) + ((((getInstallVersion().hashCode() + k5c.b(iHashCode3, 37, 14, 53)) * 37) + 15) * 53);
        if (hasSdkInstallTime()) {
            iC = k5c.b(iC, 37, 16, 53) + getSdkInstallTime().hashCode();
        }
        int iHashCode4 = this.unknownFields.a.hashCode() + (iC * 29);
        this.memoizedHashCode = iHashCode4;
        return iHashCode4;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public t3 internalGetFieldAccessorTable() {
        t3 t3Var = SDKContextProto.internal_static_bidmachine_protobuf_sdk_context_App_fieldAccessorTable;
        t3Var.c(App.class, Builder.class);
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
        return new App();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        if (!getAppNameBytes().isEmpty()) {
            GeneratedMessageV3.writeString(nVar, 1, this.appName_);
        }
        if (!getAppVerBytes().isEmpty()) {
            GeneratedMessageV3.writeString(nVar, 2, this.appVer_);
        }
        if (this.release_ != null) {
            nVar.N(3, getRelease());
        }
        if (this.installTime_ != null) {
            nVar.N(4, getInstallTime());
        }
        if (this.firstLaunchTime_ != null) {
            nVar.N(5, getFirstLaunchTime());
        }
        if (!getStorecatBytes().isEmpty()) {
            GeneratedMessageV3.writeString(nVar, 6, this.storecat_);
        }
        int iF = 0;
        while (iF < this.storesubcat_.size()) {
            iF = y02.f(this.storesubcat_, iF, nVar, 7, iF, 1);
        }
        if (!getFmwnameBytes().isEmpty()) {
            GeneratedMessageV3.writeString(nVar, 8, this.fmwname_);
        }
        if (!getInstallReferrerUrlBytes().isEmpty()) {
            GeneratedMessageV3.writeString(nVar, 9, this.installReferrerUrl_);
        }
        if (this.installReferrerClickTimestamp_ != null) {
            nVar.N(10, getInstallReferrerClickTimestamp());
        }
        if (this.installReferrerClickServerTimestamp_ != null) {
            nVar.N(12, getInstallReferrerClickServerTimestamp());
        }
        if (this.installBeginServerTimestamp_ != null) {
            nVar.N(13, getInstallBeginServerTimestamp());
        }
        if (!getInstallVersionBytes().isEmpty()) {
            GeneratedMessageV3.writeString(nVar, 14, this.installVersion_);
        }
        boolean z = this.isGooglePlayInstant_;
        if (z) {
            nVar.B(15, z);
        }
        if (this.sdkInstallTime_ != null) {
            nVar.N(16, getSdkInstallTime());
        }
        this.unknownFields.writeTo(nVar);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder extends d3 implements AppOrBuilder {
        private Object appName_;
        private Object appVer_;
        private int bitField0_;
        private y4 firstLaunchTimeBuilder_;
        private Timestamp firstLaunchTime_;
        private Object fmwname_;
        private y4 installBeginServerTimestampBuilder_;
        private Timestamp installBeginServerTimestamp_;
        private y4 installReferrerClickServerTimestampBuilder_;
        private Timestamp installReferrerClickServerTimestamp_;
        private y4 installReferrerClickTimestampBuilder_;
        private Timestamp installReferrerClickTimestamp_;
        private Object installReferrerUrl_;
        private y4 installTimeBuilder_;
        private Timestamp installTime_;
        private Object installVersion_;
        private boolean isGooglePlayInstant_;
        private y4 releaseBuilder_;
        private com.explorestack.protobuf.adcom.Context.App.Release release_;
        private y4 sdkInstallTimeBuilder_;
        private Timestamp sdkInstallTime_;
        private Object storecat_;
        private iq5 storesubcat_;

        private Builder() {
            super(null);
            this.appName_ = "";
            this.appVer_ = "";
            this.storecat_ = "";
            this.storesubcat_ = hq5.c;
            this.fmwname_ = "";
            this.installReferrerUrl_ = "";
            this.installVersion_ = "";
            maybeForceBuilderInitialization();
        }

        private void ensureStoresubcatIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.storesubcat_ = new hq5(this.storesubcat_);
                this.bitField0_ |= 1;
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return SDKContextProto.internal_static_bidmachine_protobuf_sdk_context_App_descriptor;
        }

        private y4 getFirstLaunchTimeFieldBuilder() {
            if (this.firstLaunchTimeBuilder_ == null) {
                this.firstLaunchTimeBuilder_ = new y4(getFirstLaunchTime(), getParentForChildren(), isClean());
                this.firstLaunchTime_ = null;
            }
            return this.firstLaunchTimeBuilder_;
        }

        private y4 getInstallBeginServerTimestampFieldBuilder() {
            if (this.installBeginServerTimestampBuilder_ == null) {
                this.installBeginServerTimestampBuilder_ = new y4(getInstallBeginServerTimestamp(), getParentForChildren(), isClean());
                this.installBeginServerTimestamp_ = null;
            }
            return this.installBeginServerTimestampBuilder_;
        }

        private y4 getInstallReferrerClickServerTimestampFieldBuilder() {
            if (this.installReferrerClickServerTimestampBuilder_ == null) {
                this.installReferrerClickServerTimestampBuilder_ = new y4(getInstallReferrerClickServerTimestamp(), getParentForChildren(), isClean());
                this.installReferrerClickServerTimestamp_ = null;
            }
            return this.installReferrerClickServerTimestampBuilder_;
        }

        private y4 getInstallReferrerClickTimestampFieldBuilder() {
            if (this.installReferrerClickTimestampBuilder_ == null) {
                this.installReferrerClickTimestampBuilder_ = new y4(getInstallReferrerClickTimestamp(), getParentForChildren(), isClean());
                this.installReferrerClickTimestamp_ = null;
            }
            return this.installReferrerClickTimestampBuilder_;
        }

        private y4 getInstallTimeFieldBuilder() {
            if (this.installTimeBuilder_ == null) {
                this.installTimeBuilder_ = new y4(getInstallTime(), getParentForChildren(), isClean());
                this.installTime_ = null;
            }
            return this.installTimeBuilder_;
        }

        private y4 getReleaseFieldBuilder() {
            if (this.releaseBuilder_ == null) {
                this.releaseBuilder_ = new y4(getRelease(), getParentForChildren(), isClean());
                this.release_ = null;
            }
            return this.releaseBuilder_;
        }

        private y4 getSdkInstallTimeFieldBuilder() {
            if (this.sdkInstallTimeBuilder_ == null) {
                this.sdkInstallTimeBuilder_ = new y4(getSdkInstallTime(), getParentForChildren(), isClean());
                this.sdkInstallTime_ = null;
            }
            return this.sdkInstallTimeBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
        }

        public Builder addAllStoresubcat(Iterable<String> iterable) {
            ensureStoresubcatIsMutable();
            a.addAll((Iterable) iterable, (List) this.storesubcat_);
            onChanged();
            return this;
        }

        public Builder addStoresubcat(String str) {
            str.getClass();
            ensureStoresubcatIsMutable();
            this.storesubcat_.add(str);
            onChanged();
            return this;
        }

        public Builder addStoresubcatBytes(ByteString byteString) {
            byteString.getClass();
            b.checkByteStringIsUtf8(byteString);
            ensureStoresubcatIsMutable();
            this.storesubcat_.a(byteString);
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public App build() {
            App appBuildPartial = buildPartial();
            if (appBuildPartial.isInitialized()) {
                return appBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) appBuildPartial);
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public App buildPartial() {
            App app = new App(this);
            app.appName_ = this.appName_;
            app.appVer_ = this.appVer_;
            y4 y4Var = this.releaseBuilder_;
            if (y4Var == null) {
                app.release_ = this.release_;
            } else {
                app.release_ = (com.explorestack.protobuf.adcom.Context.App.Release) y4Var.a();
            }
            y4 y4Var2 = this.installTimeBuilder_;
            if (y4Var2 == null) {
                app.installTime_ = this.installTime_;
            } else {
                app.installTime_ = (Timestamp) y4Var2.a();
            }
            y4 y4Var3 = this.firstLaunchTimeBuilder_;
            if (y4Var3 == null) {
                app.firstLaunchTime_ = this.firstLaunchTime_;
            } else {
                app.firstLaunchTime_ = (Timestamp) y4Var3.a();
            }
            app.storecat_ = this.storecat_;
            if ((this.bitField0_ & 1) != 0) {
                this.storesubcat_ = this.storesubcat_.getUnmodifiableView();
                this.bitField0_ &= -2;
            }
            app.storesubcat_ = this.storesubcat_;
            app.fmwname_ = this.fmwname_;
            app.installReferrerUrl_ = this.installReferrerUrl_;
            y4 y4Var4 = this.installReferrerClickTimestampBuilder_;
            if (y4Var4 == null) {
                app.installReferrerClickTimestamp_ = this.installReferrerClickTimestamp_;
            } else {
                app.installReferrerClickTimestamp_ = (Timestamp) y4Var4.a();
            }
            y4 y4Var5 = this.installReferrerClickServerTimestampBuilder_;
            if (y4Var5 == null) {
                app.installReferrerClickServerTimestamp_ = this.installReferrerClickServerTimestamp_;
            } else {
                app.installReferrerClickServerTimestamp_ = (Timestamp) y4Var5.a();
            }
            y4 y4Var6 = this.installBeginServerTimestampBuilder_;
            if (y4Var6 == null) {
                app.installBeginServerTimestamp_ = this.installBeginServerTimestamp_;
            } else {
                app.installBeginServerTimestamp_ = (Timestamp) y4Var6.a();
            }
            app.installVersion_ = this.installVersion_;
            app.isGooglePlayInstant_ = this.isGooglePlayInstant_;
            y4 y4Var7 = this.sdkInstallTimeBuilder_;
            if (y4Var7 == null) {
                app.sdkInstallTime_ = this.sdkInstallTime_;
            } else {
                app.sdkInstallTime_ = (Timestamp) y4Var7.a();
            }
            onBuilt();
            return app;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Builder clear() {
            super.clear();
            this.appName_ = "";
            this.appVer_ = "";
            if (this.releaseBuilder_ == null) {
                this.release_ = null;
            } else {
                this.release_ = null;
                this.releaseBuilder_ = null;
            }
            if (this.installTimeBuilder_ == null) {
                this.installTime_ = null;
            } else {
                this.installTime_ = null;
                this.installTimeBuilder_ = null;
            }
            if (this.firstLaunchTimeBuilder_ == null) {
                this.firstLaunchTime_ = null;
            } else {
                this.firstLaunchTime_ = null;
                this.firstLaunchTimeBuilder_ = null;
            }
            this.storecat_ = "";
            this.storesubcat_ = hq5.c;
            this.bitField0_ &= -2;
            this.fmwname_ = "";
            this.installReferrerUrl_ = "";
            if (this.installReferrerClickTimestampBuilder_ == null) {
                this.installReferrerClickTimestamp_ = null;
            } else {
                this.installReferrerClickTimestamp_ = null;
                this.installReferrerClickTimestampBuilder_ = null;
            }
            if (this.installReferrerClickServerTimestampBuilder_ == null) {
                this.installReferrerClickServerTimestamp_ = null;
            } else {
                this.installReferrerClickServerTimestamp_ = null;
                this.installReferrerClickServerTimestampBuilder_ = null;
            }
            if (this.installBeginServerTimestampBuilder_ == null) {
                this.installBeginServerTimestamp_ = null;
            } else {
                this.installBeginServerTimestamp_ = null;
                this.installBeginServerTimestampBuilder_ = null;
            }
            this.installVersion_ = "";
            this.isGooglePlayInstant_ = false;
            if (this.sdkInstallTimeBuilder_ == null) {
                this.sdkInstallTime_ = null;
                return this;
            }
            this.sdkInstallTime_ = null;
            this.sdkInstallTimeBuilder_ = null;
            return this;
        }

        public Builder clearAppName() {
            this.appName_ = App.getDefaultInstance().getAppName();
            onChanged();
            return this;
        }

        public Builder clearAppVer() {
            this.appVer_ = App.getDefaultInstance().getAppVer();
            onChanged();
            return this;
        }

        public Builder clearFirstLaunchTime() {
            if (this.firstLaunchTimeBuilder_ == null) {
                this.firstLaunchTime_ = null;
                onChanged();
                return this;
            }
            this.firstLaunchTime_ = null;
            this.firstLaunchTimeBuilder_ = null;
            return this;
        }

        public Builder clearFmwname() {
            this.fmwname_ = App.getDefaultInstance().getFmwname();
            onChanged();
            return this;
        }

        public Builder clearInstallBeginServerTimestamp() {
            if (this.installBeginServerTimestampBuilder_ == null) {
                this.installBeginServerTimestamp_ = null;
                onChanged();
                return this;
            }
            this.installBeginServerTimestamp_ = null;
            this.installBeginServerTimestampBuilder_ = null;
            return this;
        }

        public Builder clearInstallReferrerClickServerTimestamp() {
            if (this.installReferrerClickServerTimestampBuilder_ == null) {
                this.installReferrerClickServerTimestamp_ = null;
                onChanged();
                return this;
            }
            this.installReferrerClickServerTimestamp_ = null;
            this.installReferrerClickServerTimestampBuilder_ = null;
            return this;
        }

        public Builder clearInstallReferrerClickTimestamp() {
            if (this.installReferrerClickTimestampBuilder_ == null) {
                this.installReferrerClickTimestamp_ = null;
                onChanged();
                return this;
            }
            this.installReferrerClickTimestamp_ = null;
            this.installReferrerClickTimestampBuilder_ = null;
            return this;
        }

        public Builder clearInstallReferrerUrl() {
            this.installReferrerUrl_ = App.getDefaultInstance().getInstallReferrerUrl();
            onChanged();
            return this;
        }

        public Builder clearInstallTime() {
            if (this.installTimeBuilder_ == null) {
                this.installTime_ = null;
                onChanged();
                return this;
            }
            this.installTime_ = null;
            this.installTimeBuilder_ = null;
            return this;
        }

        public Builder clearInstallVersion() {
            this.installVersion_ = App.getDefaultInstance().getInstallVersion();
            onChanged();
            return this;
        }

        public Builder clearIsGooglePlayInstant() {
            this.isGooglePlayInstant_ = false;
            onChanged();
            return this;
        }

        public Builder clearRelease() {
            if (this.releaseBuilder_ == null) {
                this.release_ = null;
                onChanged();
                return this;
            }
            this.release_ = null;
            this.releaseBuilder_ = null;
            return this;
        }

        public Builder clearSdkInstallTime() {
            if (this.sdkInstallTimeBuilder_ == null) {
                this.sdkInstallTime_ = null;
                onChanged();
                return this;
            }
            this.sdkInstallTime_ = null;
            this.sdkInstallTimeBuilder_ = null;
            return this;
        }

        public Builder clearStorecat() {
            this.storecat_ = App.getDefaultInstance().getStorecat();
            onChanged();
            return this;
        }

        public Builder clearStoresubcat() {
            this.storesubcat_ = hq5.c;
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder
        /* JADX INFO: renamed from: clone */
        public Builder mo379clone() {
            return (Builder) super.mo379clone();
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public String getAppName() {
            Object obj = this.appName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.appName_ = stringUtf8;
            return stringUtf8;
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public ByteString getAppNameBytes() {
            Object obj = this.appName_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.appName_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public String getAppVer() {
            Object obj = this.appVer_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.appVer_ = stringUtf8;
            return stringUtf8;
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public ByteString getAppVerBytes() {
            Object obj = this.appVer_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.appVer_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return SDKContextProto.internal_static_bidmachine_protobuf_sdk_context_App_descriptor;
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public Timestamp getFirstLaunchTime() {
            y4 y4Var = this.firstLaunchTimeBuilder_;
            if (y4Var != null) {
                return (Timestamp) y4Var.d();
            }
            Timestamp timestamp = this.firstLaunchTime_;
            return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
        }

        public Timestamp.Builder getFirstLaunchTimeBuilder() {
            onChanged();
            return (Timestamp.Builder) getFirstLaunchTimeFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public uda getFirstLaunchTimeOrBuilder() {
            y4 y4Var = this.firstLaunchTimeBuilder_;
            if (y4Var != null) {
                return (uda) y4Var.e();
            }
            Timestamp timestamp = this.firstLaunchTime_;
            return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public String getFmwname() {
            Object obj = this.fmwname_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.fmwname_ = stringUtf8;
            return stringUtf8;
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public ByteString getFmwnameBytes() {
            Object obj = this.fmwname_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.fmwname_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public Timestamp getInstallBeginServerTimestamp() {
            y4 y4Var = this.installBeginServerTimestampBuilder_;
            if (y4Var != null) {
                return (Timestamp) y4Var.d();
            }
            Timestamp timestamp = this.installBeginServerTimestamp_;
            return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
        }

        public Timestamp.Builder getInstallBeginServerTimestampBuilder() {
            onChanged();
            return (Timestamp.Builder) getInstallBeginServerTimestampFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public uda getInstallBeginServerTimestampOrBuilder() {
            y4 y4Var = this.installBeginServerTimestampBuilder_;
            if (y4Var != null) {
                return (uda) y4Var.e();
            }
            Timestamp timestamp = this.installBeginServerTimestamp_;
            return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public Timestamp getInstallReferrerClickServerTimestamp() {
            y4 y4Var = this.installReferrerClickServerTimestampBuilder_;
            if (y4Var != null) {
                return (Timestamp) y4Var.d();
            }
            Timestamp timestamp = this.installReferrerClickServerTimestamp_;
            return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
        }

        public Timestamp.Builder getInstallReferrerClickServerTimestampBuilder() {
            onChanged();
            return (Timestamp.Builder) getInstallReferrerClickServerTimestampFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public uda getInstallReferrerClickServerTimestampOrBuilder() {
            y4 y4Var = this.installReferrerClickServerTimestampBuilder_;
            if (y4Var != null) {
                return (uda) y4Var.e();
            }
            Timestamp timestamp = this.installReferrerClickServerTimestamp_;
            return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public Timestamp getInstallReferrerClickTimestamp() {
            y4 y4Var = this.installReferrerClickTimestampBuilder_;
            if (y4Var != null) {
                return (Timestamp) y4Var.d();
            }
            Timestamp timestamp = this.installReferrerClickTimestamp_;
            return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
        }

        public Timestamp.Builder getInstallReferrerClickTimestampBuilder() {
            onChanged();
            return (Timestamp.Builder) getInstallReferrerClickTimestampFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public uda getInstallReferrerClickTimestampOrBuilder() {
            y4 y4Var = this.installReferrerClickTimestampBuilder_;
            if (y4Var != null) {
                return (uda) y4Var.e();
            }
            Timestamp timestamp = this.installReferrerClickTimestamp_;
            return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public String getInstallReferrerUrl() {
            Object obj = this.installReferrerUrl_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.installReferrerUrl_ = stringUtf8;
            return stringUtf8;
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public ByteString getInstallReferrerUrlBytes() {
            Object obj = this.installReferrerUrl_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.installReferrerUrl_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public Timestamp getInstallTime() {
            y4 y4Var = this.installTimeBuilder_;
            if (y4Var != null) {
                return (Timestamp) y4Var.d();
            }
            Timestamp timestamp = this.installTime_;
            return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
        }

        public Timestamp.Builder getInstallTimeBuilder() {
            onChanged();
            return (Timestamp.Builder) getInstallTimeFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public uda getInstallTimeOrBuilder() {
            y4 y4Var = this.installTimeBuilder_;
            if (y4Var != null) {
                return (uda) y4Var.e();
            }
            Timestamp timestamp = this.installTime_;
            return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public String getInstallVersion() {
            Object obj = this.installVersion_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.installVersion_ = stringUtf8;
            return stringUtf8;
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public ByteString getInstallVersionBytes() {
            Object obj = this.installVersion_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.installVersion_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public boolean getIsGooglePlayInstant() {
            return this.isGooglePlayInstant_;
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public com.explorestack.protobuf.adcom.Context.App.Release getRelease() {
            y4 y4Var = this.releaseBuilder_;
            if (y4Var != null) {
                return (com.explorestack.protobuf.adcom.Context.App.Release) y4Var.d();
            }
            com.explorestack.protobuf.adcom.Context.App.Release release = this.release_;
            return release == null ? com.explorestack.protobuf.adcom.Context.App.Release.getDefaultInstance() : release;
        }

        public com.explorestack.protobuf.adcom.Context.App.Release.Builder getReleaseBuilder() {
            onChanged();
            return (com.explorestack.protobuf.adcom.Context.App.Release.Builder) getReleaseFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public com.explorestack.protobuf.adcom.Context.App.ReleaseOrBuilder getReleaseOrBuilder() {
            y4 y4Var = this.releaseBuilder_;
            if (y4Var != null) {
                return (com.explorestack.protobuf.adcom.Context.App.ReleaseOrBuilder) y4Var.e();
            }
            com.explorestack.protobuf.adcom.Context.App.Release release = this.release_;
            return release == null ? com.explorestack.protobuf.adcom.Context.App.Release.getDefaultInstance() : release;
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public Timestamp getSdkInstallTime() {
            y4 y4Var = this.sdkInstallTimeBuilder_;
            if (y4Var != null) {
                return (Timestamp) y4Var.d();
            }
            Timestamp timestamp = this.sdkInstallTime_;
            return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
        }

        public Timestamp.Builder getSdkInstallTimeBuilder() {
            onChanged();
            return (Timestamp.Builder) getSdkInstallTimeFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public uda getSdkInstallTimeOrBuilder() {
            y4 y4Var = this.sdkInstallTimeBuilder_;
            if (y4Var != null) {
                return (uda) y4Var.e();
            }
            Timestamp timestamp = this.sdkInstallTime_;
            return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public String getStorecat() {
            Object obj = this.storecat_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.storecat_ = stringUtf8;
            return stringUtf8;
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public ByteString getStorecatBytes() {
            Object obj = this.storecat_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.storecat_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public String getStoresubcat(int i2) {
            return (String) this.storesubcat_.get(i2);
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public ByteString getStoresubcatBytes(int i2) {
            return this.storesubcat_.getByteString(i2);
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public int getStoresubcatCount() {
            return this.storesubcat_.size();
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public ob8 getStoresubcatList() {
            return this.storesubcat_.getUnmodifiableView();
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public boolean hasFirstLaunchTime() {
            return (this.firstLaunchTimeBuilder_ == null && this.firstLaunchTime_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public boolean hasInstallBeginServerTimestamp() {
            return (this.installBeginServerTimestampBuilder_ == null && this.installBeginServerTimestamp_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public boolean hasInstallReferrerClickServerTimestamp() {
            return (this.installReferrerClickServerTimestampBuilder_ == null && this.installReferrerClickServerTimestamp_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public boolean hasInstallReferrerClickTimestamp() {
            return (this.installReferrerClickTimestampBuilder_ == null && this.installReferrerClickTimestamp_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public boolean hasInstallTime() {
            return (this.installTimeBuilder_ == null && this.installTime_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public boolean hasRelease() {
            return (this.releaseBuilder_ == null && this.release_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
        public boolean hasSdkInstallTime() {
            return (this.sdkInstallTimeBuilder_ == null && this.sdkInstallTime_ == null) ? false : true;
        }

        @Override // com.explorestack.protobuf.d3
        public t3 internalGetFieldAccessorTable() {
            t3 t3Var = SDKContextProto.internal_static_bidmachine_protobuf_sdk_context_App_fieldAccessorTable;
            t3Var.c(App.class, Builder.class);
            return t3Var;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeFirstLaunchTime(Timestamp timestamp) {
            y4 y4Var = this.firstLaunchTimeBuilder_;
            if (y4Var != null) {
                y4Var.f(timestamp);
                return this;
            }
            Timestamp timestamp2 = this.firstLaunchTime_;
            if (timestamp2 != null) {
                this.firstLaunchTime_ = Timestamp.newBuilder(timestamp2).mergeFrom(timestamp).buildPartial();
            } else {
                this.firstLaunchTime_ = timestamp;
            }
            onChanged();
            return this;
        }

        public Builder mergeFrom(App app) {
            if (app == App.getDefaultInstance()) {
                return this;
            }
            if (!app.getAppName().isEmpty()) {
                this.appName_ = app.appName_;
                onChanged();
            }
            if (!app.getAppVer().isEmpty()) {
                this.appVer_ = app.appVer_;
                onChanged();
            }
            if (app.hasRelease()) {
                mergeRelease(app.getRelease());
            }
            if (app.hasInstallTime()) {
                mergeInstallTime(app.getInstallTime());
            }
            if (app.hasFirstLaunchTime()) {
                mergeFirstLaunchTime(app.getFirstLaunchTime());
            }
            if (!app.getStorecat().isEmpty()) {
                this.storecat_ = app.storecat_;
                onChanged();
            }
            if (!app.storesubcat_.isEmpty()) {
                if (this.storesubcat_.isEmpty()) {
                    this.storesubcat_ = app.storesubcat_;
                    this.bitField0_ &= -2;
                } else {
                    ensureStoresubcatIsMutable();
                    this.storesubcat_.addAll(app.storesubcat_);
                }
                onChanged();
            }
            if (!app.getFmwname().isEmpty()) {
                this.fmwname_ = app.fmwname_;
                onChanged();
            }
            if (!app.getInstallReferrerUrl().isEmpty()) {
                this.installReferrerUrl_ = app.installReferrerUrl_;
                onChanged();
            }
            if (app.hasInstallReferrerClickTimestamp()) {
                mergeInstallReferrerClickTimestamp(app.getInstallReferrerClickTimestamp());
            }
            if (app.hasInstallReferrerClickServerTimestamp()) {
                mergeInstallReferrerClickServerTimestamp(app.getInstallReferrerClickServerTimestamp());
            }
            if (app.hasInstallBeginServerTimestamp()) {
                mergeInstallBeginServerTimestamp(app.getInstallBeginServerTimestamp());
            }
            if (!app.getInstallVersion().isEmpty()) {
                this.installVersion_ = app.installVersion_;
                onChanged();
            }
            if (app.getIsGooglePlayInstant()) {
                setIsGooglePlayInstant(app.getIsGooglePlayInstant());
            }
            if (app.hasSdkInstallTime()) {
                mergeSdkInstallTime(app.getSdkInstallTime());
            }
            mergeUnknownFields(((GeneratedMessageV3) app).unknownFields);
            onChanged();
            return this;
        }

        public Builder mergeInstallBeginServerTimestamp(Timestamp timestamp) {
            y4 y4Var = this.installBeginServerTimestampBuilder_;
            if (y4Var != null) {
                y4Var.f(timestamp);
                return this;
            }
            Timestamp timestamp2 = this.installBeginServerTimestamp_;
            if (timestamp2 != null) {
                this.installBeginServerTimestamp_ = Timestamp.newBuilder(timestamp2).mergeFrom(timestamp).buildPartial();
            } else {
                this.installBeginServerTimestamp_ = timestamp;
            }
            onChanged();
            return this;
        }

        public Builder mergeInstallReferrerClickServerTimestamp(Timestamp timestamp) {
            y4 y4Var = this.installReferrerClickServerTimestampBuilder_;
            if (y4Var != null) {
                y4Var.f(timestamp);
                return this;
            }
            Timestamp timestamp2 = this.installReferrerClickServerTimestamp_;
            if (timestamp2 != null) {
                this.installReferrerClickServerTimestamp_ = Timestamp.newBuilder(timestamp2).mergeFrom(timestamp).buildPartial();
            } else {
                this.installReferrerClickServerTimestamp_ = timestamp;
            }
            onChanged();
            return this;
        }

        public Builder mergeInstallReferrerClickTimestamp(Timestamp timestamp) {
            y4 y4Var = this.installReferrerClickTimestampBuilder_;
            if (y4Var != null) {
                y4Var.f(timestamp);
                return this;
            }
            Timestamp timestamp2 = this.installReferrerClickTimestamp_;
            if (timestamp2 != null) {
                this.installReferrerClickTimestamp_ = Timestamp.newBuilder(timestamp2).mergeFrom(timestamp).buildPartial();
            } else {
                this.installReferrerClickTimestamp_ = timestamp;
            }
            onChanged();
            return this;
        }

        public Builder mergeInstallTime(Timestamp timestamp) {
            y4 y4Var = this.installTimeBuilder_;
            if (y4Var != null) {
                y4Var.f(timestamp);
                return this;
            }
            Timestamp timestamp2 = this.installTime_;
            if (timestamp2 != null) {
                this.installTime_ = Timestamp.newBuilder(timestamp2).mergeFrom(timestamp).buildPartial();
            } else {
                this.installTime_ = timestamp;
            }
            onChanged();
            return this;
        }

        public Builder mergeRelease(com.explorestack.protobuf.adcom.Context.App.Release release) {
            y4 y4Var = this.releaseBuilder_;
            if (y4Var != null) {
                y4Var.f(release);
                return this;
            }
            com.explorestack.protobuf.adcom.Context.App.Release release2 = this.release_;
            if (release2 != null) {
                this.release_ = com.explorestack.protobuf.adcom.Context.App.Release.newBuilder(release2).mergeFrom(release).buildPartial();
            } else {
                this.release_ = release;
            }
            onChanged();
            return this;
        }

        public Builder mergeSdkInstallTime(Timestamp timestamp) {
            y4 y4Var = this.sdkInstallTimeBuilder_;
            if (y4Var != null) {
                y4Var.f(timestamp);
                return this;
            }
            Timestamp timestamp2 = this.sdkInstallTime_;
            if (timestamp2 != null) {
                this.sdkInstallTime_ = Timestamp.newBuilder(timestamp2).mergeFrom(timestamp).buildPartial();
            } else {
                this.sdkInstallTime_ = timestamp;
            }
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public final Builder mergeUnknownFields(k5 k5Var) {
            return (Builder) super.mergeUnknownFields(k5Var);
        }

        public Builder setAppName(String str) {
            str.getClass();
            this.appName_ = str;
            onChanged();
            return this;
        }

        public Builder setAppNameBytes(ByteString byteString) {
            byteString.getClass();
            b.checkByteStringIsUtf8(byteString);
            this.appName_ = byteString;
            onChanged();
            return this;
        }

        public Builder setAppVer(String str) {
            str.getClass();
            this.appVer_ = str;
            onChanged();
            return this;
        }

        public Builder setAppVerBytes(ByteString byteString) {
            byteString.getClass();
            b.checkByteStringIsUtf8(byteString);
            this.appVer_ = byteString;
            onChanged();
            return this;
        }

        public Builder setFirstLaunchTime(Timestamp.Builder builder) {
            y4 y4Var = this.firstLaunchTimeBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.firstLaunchTime_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setFmwname(String str) {
            str.getClass();
            this.fmwname_ = str;
            onChanged();
            return this;
        }

        public Builder setFmwnameBytes(ByteString byteString) {
            byteString.getClass();
            b.checkByteStringIsUtf8(byteString);
            this.fmwname_ = byteString;
            onChanged();
            return this;
        }

        public Builder setInstallBeginServerTimestamp(Timestamp.Builder builder) {
            y4 y4Var = this.installBeginServerTimestampBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.installBeginServerTimestamp_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setInstallReferrerClickServerTimestamp(Timestamp.Builder builder) {
            y4 y4Var = this.installReferrerClickServerTimestampBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.installReferrerClickServerTimestamp_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setInstallReferrerClickTimestamp(Timestamp.Builder builder) {
            y4 y4Var = this.installReferrerClickTimestampBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.installReferrerClickTimestamp_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setInstallReferrerUrl(String str) {
            str.getClass();
            this.installReferrerUrl_ = str;
            onChanged();
            return this;
        }

        public Builder setInstallReferrerUrlBytes(ByteString byteString) {
            byteString.getClass();
            b.checkByteStringIsUtf8(byteString);
            this.installReferrerUrl_ = byteString;
            onChanged();
            return this;
        }

        public Builder setInstallTime(Timestamp.Builder builder) {
            y4 y4Var = this.installTimeBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.installTime_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setInstallVersion(String str) {
            str.getClass();
            this.installVersion_ = str;
            onChanged();
            return this;
        }

        public Builder setInstallVersionBytes(ByteString byteString) {
            byteString.getClass();
            b.checkByteStringIsUtf8(byteString);
            this.installVersion_ = byteString;
            onChanged();
            return this;
        }

        public Builder setIsGooglePlayInstant(boolean z) {
            this.isGooglePlayInstant_ = z;
            onChanged();
            return this;
        }

        public Builder setRelease(com.explorestack.protobuf.adcom.Context.App.Release.Builder builder) {
            y4 y4Var = this.releaseBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.release_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setSdkInstallTime(Timestamp.Builder builder) {
            y4 y4Var = this.sdkInstallTimeBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.sdkInstallTime_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setStorecat(String str) {
            str.getClass();
            this.storecat_ = str;
            onChanged();
            return this;
        }

        public Builder setStorecatBytes(ByteString byteString) {
            byteString.getClass();
            b.checkByteStringIsUtf8(byteString);
            this.storecat_ = byteString;
            onChanged();
            return this;
        }

        public Builder setStoresubcat(int i2, String str) {
            str.getClass();
            ensureStoresubcatIsMutable();
            this.storesubcat_.set(i2, str);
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
        public App mo387getDefaultInstanceForType() {
            return App.getDefaultInstance();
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

        public Builder setFirstLaunchTime(Timestamp timestamp) {
            y4 y4Var = this.firstLaunchTimeBuilder_;
            if (y4Var == null) {
                timestamp.getClass();
                this.firstLaunchTime_ = timestamp;
                onChanged();
                return this;
            }
            y4Var.h(timestamp);
            return this;
        }

        public Builder setInstallBeginServerTimestamp(Timestamp timestamp) {
            y4 y4Var = this.installBeginServerTimestampBuilder_;
            if (y4Var == null) {
                timestamp.getClass();
                this.installBeginServerTimestamp_ = timestamp;
                onChanged();
                return this;
            }
            y4Var.h(timestamp);
            return this;
        }

        public Builder setInstallReferrerClickServerTimestamp(Timestamp timestamp) {
            y4 y4Var = this.installReferrerClickServerTimestampBuilder_;
            if (y4Var == null) {
                timestamp.getClass();
                this.installReferrerClickServerTimestamp_ = timestamp;
                onChanged();
                return this;
            }
            y4Var.h(timestamp);
            return this;
        }

        public Builder setInstallReferrerClickTimestamp(Timestamp timestamp) {
            y4 y4Var = this.installReferrerClickTimestampBuilder_;
            if (y4Var == null) {
                timestamp.getClass();
                this.installReferrerClickTimestamp_ = timestamp;
                onChanged();
                return this;
            }
            y4Var.h(timestamp);
            return this;
        }

        public Builder setInstallTime(Timestamp timestamp) {
            y4 y4Var = this.installTimeBuilder_;
            if (y4Var == null) {
                timestamp.getClass();
                this.installTime_ = timestamp;
                onChanged();
                return this;
            }
            y4Var.h(timestamp);
            return this;
        }

        public Builder setRelease(com.explorestack.protobuf.adcom.Context.App.Release release) {
            y4 y4Var = this.releaseBuilder_;
            if (y4Var == null) {
                release.getClass();
                this.release_ = release;
                onChanged();
                return this;
            }
            y4Var.h(release);
            return this;
        }

        public Builder setSdkInstallTime(Timestamp timestamp) {
            y4 y4Var = this.sdkInstallTimeBuilder_;
            if (y4Var == null) {
                timestamp.getClass();
                this.sdkInstallTime_ = timestamp;
                onChanged();
                return this;
            }
            y4Var.h(timestamp);
            return this;
        }

        private Builder(e3 e3Var) {
            super(e3Var);
            this.appName_ = "";
            this.appVer_ = "";
            this.storecat_ = "";
            this.storesubcat_ = hq5.c;
            this.fmwname_ = "";
            this.installReferrerUrl_ = "";
            this.installVersion_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof App) {
                return mergeFrom((App) message);
            }
            super.mergeFrom(message);
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0023  */
        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
            App app = null;
            try {
                try {
                    App app2 = (App) App.PARSER.parsePartialFrom(jVar, a2Var);
                    if (app2 != null) {
                        mergeFrom(app2);
                    }
                    return this;
                } catch (InvalidProtocolBufferException e) {
                    App app3 = (App) e.getUnfinishedMessage();
                    try {
                        throw e.unwrapIOException();
                    } catch (Throwable th) {
                        th = th;
                        app = app3;
                        if (app != null) {
                            mergeFrom(app);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (app != null) {
                    mergeFrom(app);
                }
                throw th;
            }
        }
    }

    @Override // io.bidmachine.protobuf.sdk.AppOrBuilder
    public ob8 getStoresubcatList() {
        return this.storesubcat_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public App mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    public static App parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (App) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static App parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (App) PARSER.parseFrom(byteBuffer, a2Var);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static App parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (App) PARSER.parseFrom(byteString);
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static App parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (App) PARSER.parseFrom(byteString, a2Var);
    }

    public static App parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (App) PARSER.parseFrom(bArr);
    }

    public static App parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (App) PARSER.parseFrom(bArr, a2Var);
    }

    public static App parseFrom(InputStream inputStream) throws IOException {
        return (App) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static App parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (App) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static App parseFrom(j jVar) throws IOException {
        return (App) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    public static App parseFrom(j jVar, a2 a2Var) throws IOException {
        return (App) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    private App(d3 d3Var) {
        super(d3Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    private App() {
        this.memoizedIsInitialized = (byte) -1;
        this.appName_ = "";
        this.appVer_ = "";
        this.storecat_ = "";
        this.storesubcat_ = hq5.c;
        this.fmwname_ = "";
        this.installReferrerUrl_ = "";
        this.installVersion_ = "";
    }
}
