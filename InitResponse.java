package io.bidmachine.protobuf;

import com.explorestack.protobuf.AbstractMessage;
import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.GeneratedMessageV3;
import com.explorestack.protobuf.InvalidProtocolBufferException;
import com.explorestack.protobuf.Message;
import com.explorestack.protobuf.WireFormat$FieldType;
import com.explorestack.protobuf.a;
import com.explorestack.protobuf.a2;
import com.explorestack.protobuf.adcom.Ad;
import com.explorestack.protobuf.b;
import com.explorestack.protobuf.b4;
import com.explorestack.protobuf.d3;
import com.explorestack.protobuf.d4;
import com.explorestack.protobuf.e3;
import com.explorestack.protobuf.i5;
import com.explorestack.protobuf.j;
import com.explorestack.protobuf.k5;
import com.explorestack.protobuf.n;
import com.explorestack.protobuf.t3;
import com.explorestack.protobuf.t4;
import com.explorestack.protobuf.w3;
import com.explorestack.protobuf.y3;
import com.explorestack.protobuf.y4;
import defpackage.dv9;
import defpackage.g2;
import defpackage.gx8;
import defpackage.il7;
import defpackage.k5c;
import defpackage.my5;
import defpackage.v64;
import defpackage.y02;
import io.bidmachine.protobuf.sdk.AssetCache;
import io.bidmachine.protobuf.sdk.Configuration;
import io.bidmachine.protobuf.sdk.ConfigurationOrBuilder;
import io.bidmachine.protobuf.sdk.RestrictionMode;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class InitResponse extends GeneratedMessageV3 implements InitResponseOrBuilder {
    public static final int AD_CACHE_CONTROL_FIELD_NUMBER = 5;
    public static final int AD_CACHE_MAX_AGE_FIELD_NUMBER = 6;
    public static final int AD_CACHE_PLACEMENT_CONTROL_FIELD_NUMBER = 8;
    public static final int AD_NETWORKS_FIELD_NUMBER = 4;
    public static final int AD_NETWORKS_LOADING_TIMEOUT_FIELD_NUMBER = 9;
    public static final int AD_REQUEST_TMAX_FIELD_NUMBER = 7;
    public static final int ASSET_CACHE_CONFIGURATION_FIELD_NUMBER = 16;
    public static final int BMIFV_TTL_SESSIONS_FIELD_NUMBER = 18;
    public static final int CRASH_SIGNAL_CONFIG_FIELD_NUMBER = 19;
    public static final int ENDPOINT_FIELD_NUMBER = 1;
    public static final int EVENT_CONFIGURATION_FIELD_NUMBER = 11;
    public static final int EVENT_FIELD_NUMBER = 2;
    public static final int EXTRAS_FIELD_NUMBER = 14;
    public static final int RESTRICTION_MODE_FIELD_NUMBER = 17;
    public static final int SDK_ANALYTIC_CONFIG_FIELD_NUMBER = 10;
    public static final int SDK_ANALYTIC_CONFIG_V2_FIELD_NUMBER = 15;
    public static final int SESSION_RESET_AFTER_FIELD_NUMBER = 3;
    public static final int SHOW_WITHOUT_INTERNET_FIELD_NUMBER = 13;
    public static final int TOKEN_CONFIGURATIONS_FIELD_NUMBER = 12;
    private static final long serialVersionUID = 0;
    private int adCacheControl_;
    private int adCacheMaxAge_;
    private d4 adCachePlacementControl_;
    private int adNetworksLoadingTimeout_;
    private List<AdNetwork> adNetworks_;
    private int adRequestTmax_;
    private AssetCache.Configuration assetCacheConfiguration_;
    private int bmifvTtlSessions_;
    private SdkCrashSignalConfig crashSignalConfig_;
    private volatile Object endpoint_;
    private AdExtension.EventConfiguration eventConfiguration_;
    private List<Ad.Event> event_;
    private Extras extras_;
    private byte memoizedIsInitialized;
    private int restrictionMode_;
    private Configuration sdkAnalyticConfigV2_;
    private SdkAnalyticConfig sdkAnalyticConfig_;
    private int sessionResetAfter_;
    private boolean showWithoutInternet_;
    private List<TokenConfiguration> tokenConfigurations_;
    private static final InitResponse DEFAULT_INSTANCE = new InitResponse();
    private static final il7 PARSER = new g2() { // from class: io.bidmachine.protobuf.InitResponse.1
        @Override // defpackage.il7
        public InitResponse parsePartialFrom(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
            return new InitResponse(jVar, a2Var);
        }
    };

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class AdCachePlacementControlDefaultEntryHolder {
        static final b4 defaultEntry = new b4(InitProto.internal_static_bidmachine_protobuf_InitResponse_AdCachePlacementControlEntry_descriptor, WireFormat$FieldType.STRING, WireFormat$FieldType.MESSAGE, AdCachePlacementControl.getDefaultInstance());

        private AdCachePlacementControlDefaultEntryHolder() {
        }
    }

    private InitResponse(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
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
                            this.endpoint_ = jVar.E();
                            continue;
                        case 18:
                            int i3 = (i2 == true ? 1 : 0) & 1;
                            i2 = i2;
                            if (i3 == 0) {
                                this.event_ = new ArrayList();
                                i2 = (i2 == true ? 1 : 0) | 1;
                            }
                            this.event_.add((Ad.Event) jVar.v(Ad.Event.parser(), a2Var));
                            continue;
                        case 24:
                            this.sessionResetAfter_ = jVar.G();
                            continue;
                        case 34:
                            int i4 = (i2 == true ? 1 : 0) & 2;
                            i2 = i2;
                            if (i4 == 0) {
                                this.adNetworks_ = new ArrayList();
                                i2 = (i2 == true ? 1 : 0) | 2;
                            }
                            this.adNetworks_.add((AdNetwork) jVar.v(AdNetwork.parser(), a2Var));
                            continue;
                        case 40:
                            this.adCacheControl_ = jVar.o();
                            continue;
                        case 48:
                            this.adCacheMaxAge_ = jVar.G();
                            continue;
                        case 56:
                            this.adRequestTmax_ = jVar.G();
                            continue;
                        case 66:
                            int i5 = (i2 == true ? 1 : 0) & 4;
                            i2 = i2;
                            if (i5 == 0) {
                                this.adCachePlacementControl_ = d4.l(AdCachePlacementControlDefaultEntryHolder.defaultEntry);
                                i2 = (i2 == true ? 1 : 0) | 4;
                            }
                            b4 b4Var = (b4) jVar.v(AdCachePlacementControlDefaultEntryHolder.defaultEntry.c.f, a2Var);
                            this.adCachePlacementControl_.j().put(b4Var.a, b4Var.b);
                            continue;
                        case 72:
                            this.adNetworksLoadingTimeout_ = jVar.G();
                            continue;
                        case 82:
                            SdkAnalyticConfig sdkAnalyticConfig = this.sdkAnalyticConfig_;
                            SdkAnalyticConfig.Builder builder = sdkAnalyticConfig != null ? sdkAnalyticConfig.toBuilder() : null;
                            SdkAnalyticConfig sdkAnalyticConfig2 = (SdkAnalyticConfig) jVar.v(SdkAnalyticConfig.parser(), a2Var);
                            this.sdkAnalyticConfig_ = sdkAnalyticConfig2;
                            if (builder != null) {
                                builder.mergeFrom(sdkAnalyticConfig2);
                                this.sdkAnalyticConfig_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 90:
                            AdExtension.EventConfiguration eventConfiguration = this.eventConfiguration_;
                            AdExtension.EventConfiguration.Builder builder2 = eventConfiguration != null ? eventConfiguration.toBuilder() : null;
                            AdExtension.EventConfiguration eventConfiguration2 = (AdExtension.EventConfiguration) jVar.v(AdExtension.EventConfiguration.parser(), a2Var);
                            this.eventConfiguration_ = eventConfiguration2;
                            if (builder2 != null) {
                                builder2.mergeFrom(eventConfiguration2);
                                this.eventConfiguration_ = builder2.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 98:
                            int i6 = (i2 == true ? 1 : 0) & 8;
                            i2 = i2;
                            if (i6 == 0) {
                                this.tokenConfigurations_ = new ArrayList();
                                i2 = (i2 == true ? 1 : 0) | 8;
                            }
                            this.tokenConfigurations_.add((TokenConfiguration) jVar.v(TokenConfiguration.parser(), a2Var));
                            continue;
                        case 104:
                            this.showWithoutInternet_ = jVar.l();
                            continue;
                        case 114:
                            Extras extras = this.extras_;
                            Extras.Builder builder3 = extras != null ? extras.toBuilder() : null;
                            Extras extras2 = (Extras) jVar.v(Extras.parser(), a2Var);
                            this.extras_ = extras2;
                            if (builder3 != null) {
                                builder3.mergeFrom(extras2);
                                this.extras_ = builder3.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case INVALID_ADS_ENDPOINT_VALUE:
                            Configuration configuration = this.sdkAnalyticConfigV2_;
                            Configuration.Builder builder4 = configuration != null ? configuration.toBuilder() : null;
                            Configuration configuration2 = (Configuration) jVar.v(Configuration.parser(), a2Var);
                            this.sdkAnalyticConfigV2_ = configuration2;
                            if (builder4 != null) {
                                builder4.mergeFrom(configuration2);
                                this.sdkAnalyticConfigV2_ = builder4.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 130:
                            AssetCache.Configuration configuration3 = this.assetCacheConfiguration_;
                            AssetCache.Configuration.Builder builder5 = configuration3 != null ? configuration3.toBuilder() : null;
                            AssetCache.Configuration configuration4 = (AssetCache.Configuration) jVar.v(AssetCache.Configuration.parser(), a2Var);
                            this.assetCacheConfiguration_ = configuration4;
                            if (builder5 != null) {
                                builder5.mergeFrom(configuration4);
                                this.assetCacheConfiguration_ = builder5.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 136:
                            this.restrictionMode_ = jVar.o();
                            continue;
                        case 144:
                            this.bmifvTtlSessions_ = jVar.G();
                            continue;
                        case 154:
                            SdkCrashSignalConfig sdkCrashSignalConfig = this.crashSignalConfig_;
                            SdkCrashSignalConfig.Builder builder6 = sdkCrashSignalConfig != null ? sdkCrashSignalConfig.toBuilder() : null;
                            SdkCrashSignalConfig sdkCrashSignalConfig2 = (SdkCrashSignalConfig) jVar.v(SdkCrashSignalConfig.parser(), a2Var);
                            this.crashSignalConfig_ = sdkCrashSignalConfig2;
                            if (builder6 != null) {
                                builder6.mergeFrom(sdkCrashSignalConfig2);
                                this.crashSignalConfig_ = builder6.buildPartial();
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
                    this.event_ = Collections.unmodifiableList(this.event_);
                }
                if (((i2 == true ? 1 : 0) & 2) != 0) {
                    this.adNetworks_ = Collections.unmodifiableList(this.adNetworks_);
                }
                if (((i2 == true ? 1 : 0) & 8) != 0) {
                    this.tokenConfigurations_ = Collections.unmodifiableList(this.tokenConfigurations_);
                }
                this.unknownFields = i5VarB.build();
                makeExtensionsImmutable();
                throw th;
            }
        }
        if (((i2 == true ? 1 : 0) & 1) != 0) {
            this.event_ = Collections.unmodifiableList(this.event_);
        }
        if (((i2 == true ? 1 : 0) & 2) != 0) {
            this.adNetworks_ = Collections.unmodifiableList(this.adNetworks_);
        }
        if (((i2 == true ? 1 : 0) & 8) != 0) {
            this.tokenConfigurations_ = Collections.unmodifiableList(this.tokenConfigurations_);
        }
        this.unknownFields = i5VarB.build();
        makeExtensionsImmutable();
    }

    public static InitResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return InitProto.internal_static_bidmachine_protobuf_InitResponse_descriptor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public d4 internalGetAdCachePlacementControl() {
        d4 d4Var = this.adCachePlacementControl_;
        return d4Var == null ? d4.e(AdCachePlacementControlDefaultEntryHolder.defaultEntry) : d4Var;
    }

    public static Builder newBuilder(InitResponse initResponse) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(initResponse);
    }

    public static InitResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (InitResponse) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static InitResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (InitResponse) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public boolean containsAdCachePlacementControl(String str) {
        str.getClass();
        return internalGetAdCachePlacementControl().h().containsKey(str);
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InitResponse)) {
            return super.equals(obj);
        }
        InitResponse initResponse = (InitResponse) obj;
        if (!getEndpoint().equals(initResponse.getEndpoint()) || !getEventList().equals(initResponse.getEventList()) || getSessionResetAfter() != initResponse.getSessionResetAfter() || !getAdNetworksList().equals(initResponse.getAdNetworksList()) || this.adCacheControl_ != initResponse.adCacheControl_ || getAdCacheMaxAge() != initResponse.getAdCacheMaxAge() || getAdRequestTmax() != initResponse.getAdRequestTmax() || !internalGetAdCachePlacementControl().equals(initResponse.internalGetAdCachePlacementControl()) || getAdNetworksLoadingTimeout() != initResponse.getAdNetworksLoadingTimeout() || hasSdkAnalyticConfig() != initResponse.hasSdkAnalyticConfig()) {
            return false;
        }
        if ((hasSdkAnalyticConfig() && !getSdkAnalyticConfig().equals(initResponse.getSdkAnalyticConfig())) || hasEventConfiguration() != initResponse.hasEventConfiguration()) {
            return false;
        }
        if ((hasEventConfiguration() && !getEventConfiguration().equals(initResponse.getEventConfiguration())) || !getTokenConfigurationsList().equals(initResponse.getTokenConfigurationsList()) || getShowWithoutInternet() != initResponse.getShowWithoutInternet() || hasExtras() != initResponse.hasExtras()) {
            return false;
        }
        if ((hasExtras() && !getExtras().equals(initResponse.getExtras())) || hasSdkAnalyticConfigV2() != initResponse.hasSdkAnalyticConfigV2()) {
            return false;
        }
        if ((hasSdkAnalyticConfigV2() && !getSdkAnalyticConfigV2().equals(initResponse.getSdkAnalyticConfigV2())) || hasAssetCacheConfiguration() != initResponse.hasAssetCacheConfiguration()) {
            return false;
        }
        if ((!hasAssetCacheConfiguration() || getAssetCacheConfiguration().equals(initResponse.getAssetCacheConfiguration())) && this.restrictionMode_ == initResponse.restrictionMode_ && getBmifvTtlSessions() == initResponse.getBmifvTtlSessions() && hasCrashSignalConfig() == initResponse.hasCrashSignalConfig()) {
            return (!hasCrashSignalConfig() || getCrashSignalConfig().equals(initResponse.getCrashSignalConfig())) && this.unknownFields.equals(initResponse.unknownFields);
        }
        return false;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public AdCacheControl getAdCacheControl() {
        AdCacheControl adCacheControlValueOf = AdCacheControl.valueOf(this.adCacheControl_);
        return adCacheControlValueOf == null ? AdCacheControl.UNRECOGNIZED : adCacheControlValueOf;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public int getAdCacheControlValue() {
        return this.adCacheControl_;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public int getAdCacheMaxAge() {
        return this.adCacheMaxAge_;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    @Deprecated
    public Map<String, AdCachePlacementControl> getAdCachePlacementControl() {
        return getAdCachePlacementControlMap();
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public int getAdCachePlacementControlCount() {
        return internalGetAdCachePlacementControl().h().size();
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public Map<String, AdCachePlacementControl> getAdCachePlacementControlMap() {
        return internalGetAdCachePlacementControl().h();
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public AdCachePlacementControl getAdCachePlacementControlOrDefault(String str, AdCachePlacementControl adCachePlacementControl) {
        str.getClass();
        Map mapH = internalGetAdCachePlacementControl().h();
        return mapH.containsKey(str) ? (AdCachePlacementControl) mapH.get(str) : adCachePlacementControl;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public AdCachePlacementControl getAdCachePlacementControlOrThrow(String str) {
        str.getClass();
        Map mapH = internalGetAdCachePlacementControl().h();
        if (mapH.containsKey(str)) {
            return (AdCachePlacementControl) mapH.get(str);
        }
        gx8.c();
        return null;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public AdNetwork getAdNetworks(int i2) {
        return this.adNetworks_.get(i2);
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public int getAdNetworksCount() {
        return this.adNetworks_.size();
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public List<AdNetwork> getAdNetworksList() {
        return this.adNetworks_;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public int getAdNetworksLoadingTimeout() {
        return this.adNetworksLoadingTimeout_;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public AdNetworkOrBuilder getAdNetworksOrBuilder(int i2) {
        return this.adNetworks_.get(i2);
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public List<? extends AdNetworkOrBuilder> getAdNetworksOrBuilderList() {
        return this.adNetworks_;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public int getAdRequestTmax() {
        return this.adRequestTmax_;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public AssetCache.Configuration getAssetCacheConfiguration() {
        AssetCache.Configuration configuration = this.assetCacheConfiguration_;
        return configuration == null ? AssetCache.Configuration.getDefaultInstance() : configuration;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public AssetCache.ConfigurationOrBuilder getAssetCacheConfigurationOrBuilder() {
        return getAssetCacheConfiguration();
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public int getBmifvTtlSessions() {
        return this.bmifvTtlSessions_;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public SdkCrashSignalConfig getCrashSignalConfig() {
        SdkCrashSignalConfig sdkCrashSignalConfig = this.crashSignalConfig_;
        return sdkCrashSignalConfig == null ? SdkCrashSignalConfig.getDefaultInstance() : sdkCrashSignalConfig;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public SdkCrashSignalConfigOrBuilder getCrashSignalConfigOrBuilder() {
        return getCrashSignalConfig();
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public String getEndpoint() {
        Object obj = this.endpoint_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.endpoint_ = stringUtf8;
        return stringUtf8;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public ByteString getEndpointBytes() {
        Object obj = this.endpoint_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.endpoint_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public Ad.Event getEvent(int i2) {
        return this.event_.get(i2);
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public AdExtension.EventConfiguration getEventConfiguration() {
        AdExtension.EventConfiguration eventConfiguration = this.eventConfiguration_;
        return eventConfiguration == null ? AdExtension.EventConfiguration.getDefaultInstance() : eventConfiguration;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public AdExtension.EventConfigurationOrBuilder getEventConfigurationOrBuilder() {
        return getEventConfiguration();
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public int getEventCount() {
        return this.event_.size();
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public List<Ad.Event> getEventList() {
        return this.event_;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public Ad.EventOrBuilder getEventOrBuilder(int i2) {
        return this.event_.get(i2);
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public List<? extends Ad.EventOrBuilder> getEventOrBuilderList() {
        return this.event_;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public Extras getExtras() {
        Extras extras = this.extras_;
        return extras == null ? Extras.getDefaultInstance() : extras;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public ExtrasOrBuilder getExtrasOrBuilder() {
        return getExtras();
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public il7 getParserForType() {
        return PARSER;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public RestrictionMode getRestrictionMode() {
        RestrictionMode restrictionModeValueOf = RestrictionMode.valueOf(this.restrictionMode_);
        return restrictionModeValueOf == null ? RestrictionMode.UNRECOGNIZED : restrictionModeValueOf;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public int getRestrictionModeValue() {
        return this.restrictionMode_;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public SdkAnalyticConfig getSdkAnalyticConfig() {
        SdkAnalyticConfig sdkAnalyticConfig = this.sdkAnalyticConfig_;
        return sdkAnalyticConfig == null ? SdkAnalyticConfig.getDefaultInstance() : sdkAnalyticConfig;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public SdkAnalyticConfigOrBuilder getSdkAnalyticConfigOrBuilder() {
        return getSdkAnalyticConfig();
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public Configuration getSdkAnalyticConfigV2() {
        Configuration configuration = this.sdkAnalyticConfigV2_;
        return configuration == null ? Configuration.getDefaultInstance() : configuration;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public ConfigurationOrBuilder getSdkAnalyticConfigV2OrBuilder() {
        return getSdkAnalyticConfigV2();
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public int getSerializedSize() {
        int i2 = this.memoizedSize;
        if (i2 != -1) {
            return i2;
        }
        int iComputeStringSize = !getEndpointBytes().isEmpty() ? GeneratedMessageV3.computeStringSize(1, this.endpoint_) : 0;
        for (int i3 = 0; i3 < this.event_.size(); i3++) {
            iComputeStringSize += n.o(2, this.event_.get(i3));
        }
        int i4 = this.sessionResetAfter_;
        if (i4 != 0) {
            iComputeStringSize += n.u(3, i4);
        }
        for (int i5 = 0; i5 < this.adNetworks_.size(); i5++) {
            iComputeStringSize += n.o(4, this.adNetworks_.get(i5));
        }
        if (this.adCacheControl_ != AdCacheControl.AD_CACHE_CONTROL_DISABLED.getNumber()) {
            iComputeStringSize += n.g(5, this.adCacheControl_);
        }
        int i6 = this.adCacheMaxAge_;
        if (i6 != 0) {
            iComputeStringSize += n.u(6, i6);
        }
        int i7 = this.adRequestTmax_;
        if (i7 != 0) {
            iComputeStringSize += n.u(7, i7);
        }
        for (Map.Entry entry : internalGetAdCachePlacementControl().h().entrySet()) {
            y3 y3VarNewBuilderForType = AdCachePlacementControlDefaultEntryHolder.defaultEntry.newBuilderForType();
            y3VarNewBuilderForType.b = entry.getKey();
            y3VarNewBuilderForType.d = true;
            y3VarNewBuilderForType.c = entry.getValue();
            y3VarNewBuilderForType.e = true;
            b4 b4VarBuild = y3VarNewBuilderForType.build();
            int iT = n.t(8);
            int serializedSize = b4VarBuild.getSerializedSize();
            iComputeStringSize += n.v(serializedSize) + serializedSize + iT;
        }
        int i8 = this.adNetworksLoadingTimeout_;
        if (i8 != 0) {
            iComputeStringSize += n.u(9, i8);
        }
        if (this.sdkAnalyticConfig_ != null) {
            iComputeStringSize += n.o(10, getSdkAnalyticConfig());
        }
        if (this.eventConfiguration_ != null) {
            iComputeStringSize += n.o(11, getEventConfiguration());
        }
        for (int i9 = 0; i9 < this.tokenConfigurations_.size(); i9++) {
            iComputeStringSize += n.o(12, this.tokenConfigurations_.get(i9));
        }
        if (this.showWithoutInternet_) {
            iComputeStringSize += n.c(13);
        }
        if (this.extras_ != null) {
            iComputeStringSize += n.o(14, getExtras());
        }
        if (this.sdkAnalyticConfigV2_ != null) {
            iComputeStringSize += n.o(15, getSdkAnalyticConfigV2());
        }
        if (this.assetCacheConfiguration_ != null) {
            iComputeStringSize += n.o(16, getAssetCacheConfiguration());
        }
        if (this.restrictionMode_ != RestrictionMode.RESTRICTION_MODE_STRICT.getNumber()) {
            iComputeStringSize += n.g(17, this.restrictionMode_);
        }
        int i10 = this.bmifvTtlSessions_;
        if (i10 != 0) {
            iComputeStringSize += n.u(18, i10);
        }
        if (this.crashSignalConfig_ != null) {
            iComputeStringSize += n.o(19, getCrashSignalConfig());
        }
        int serializedSize2 = this.unknownFields.getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize2;
        return serializedSize2;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public int getSessionResetAfter() {
        return this.sessionResetAfter_;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public boolean getShowWithoutInternet() {
        return this.showWithoutInternet_;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public TokenConfiguration getTokenConfigurations(int i2) {
        return this.tokenConfigurations_.get(i2);
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public int getTokenConfigurationsCount() {
        return this.tokenConfigurations_.size();
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public List<TokenConfiguration> getTokenConfigurationsList() {
        return this.tokenConfigurations_;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public TokenConfigurationOrBuilder getTokenConfigurationsOrBuilder(int i2) {
        return this.tokenConfigurations_.get(i2);
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public List<? extends TokenConfigurationOrBuilder> getTokenConfigurationsOrBuilderList() {
        return this.tokenConfigurations_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
    public final k5 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public boolean hasAssetCacheConfiguration() {
        return this.assetCacheConfiguration_ != null;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public boolean hasCrashSignalConfig() {
        return this.crashSignalConfig_ != null;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public boolean hasEventConfiguration() {
        return this.eventConfiguration_ != null;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public boolean hasExtras() {
        return this.extras_ != null;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public boolean hasSdkAnalyticConfig() {
        return this.sdkAnalyticConfig_ != null;
    }

    @Override // io.bidmachine.protobuf.InitResponseOrBuilder
    public boolean hasSdkAnalyticConfigV2() {
        return this.sdkAnalyticConfigV2_ != null;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public int hashCode() {
        int i2 = this.memoizedHashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = getEndpoint().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53);
        if (getEventCount() > 0) {
            iHashCode = getEventList().hashCode() + k5c.b(iHashCode, 37, 2, 53);
        }
        int sessionResetAfter = getSessionResetAfter() + k5c.b(iHashCode, 37, 3, 53);
        if (getAdNetworksCount() > 0) {
            sessionResetAfter = getAdNetworksList().hashCode() + k5c.b(sessionResetAfter, 37, 4, 53);
        }
        int adRequestTmax = getAdRequestTmax() + ((((getAdCacheMaxAge() + y02.b(k5c.b(sessionResetAfter, 37, 5, 53), this.adCacheControl_, 37, 6, 53)) * 37) + 7) * 53);
        if (!internalGetAdCachePlacementControl().h().isEmpty()) {
            adRequestTmax = k5c.b(adRequestTmax, 37, 8, 53) + internalGetAdCachePlacementControl().hashCode();
        }
        int adNetworksLoadingTimeout = getAdNetworksLoadingTimeout() + k5c.b(adRequestTmax, 37, 9, 53);
        if (hasSdkAnalyticConfig()) {
            adNetworksLoadingTimeout = getSdkAnalyticConfig().hashCode() + k5c.b(adNetworksLoadingTimeout, 37, 10, 53);
        }
        if (hasEventConfiguration()) {
            adNetworksLoadingTimeout = getEventConfiguration().hashCode() + k5c.b(adNetworksLoadingTimeout, 37, 11, 53);
        }
        if (getTokenConfigurationsCount() > 0) {
            adNetworksLoadingTimeout = getTokenConfigurationsList().hashCode() + k5c.b(adNetworksLoadingTimeout, 37, 12, 53);
        }
        int iC = w3.c(getShowWithoutInternet()) + k5c.b(adNetworksLoadingTimeout, 37, 13, 53);
        if (hasExtras()) {
            iC = getExtras().hashCode() + k5c.b(iC, 37, 14, 53);
        }
        if (hasSdkAnalyticConfigV2()) {
            iC = getSdkAnalyticConfigV2().hashCode() + k5c.b(iC, 37, 15, 53);
        }
        if (hasAssetCacheConfiguration()) {
            iC = getAssetCacheConfiguration().hashCode() + k5c.b(iC, 37, 16, 53);
        }
        int bmifvTtlSessions = getBmifvTtlSessions() + y02.b(k5c.b(iC, 37, 17, 53), this.restrictionMode_, 37, 18, 53);
        if (hasCrashSignalConfig()) {
            bmifvTtlSessions = getCrashSignalConfig().hashCode() + k5c.b(bmifvTtlSessions, 37, 19, 53);
        }
        int iHashCode2 = this.unknownFields.a.hashCode() + (bmifvTtlSessions * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public t3 internalGetFieldAccessorTable() {
        t3 t3Var = InitProto.internal_static_bidmachine_protobuf_InitResponse_fieldAccessorTable;
        t3Var.c(InitResponse.class, Builder.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public d4 internalGetMapField(int i2) {
        if (i2 == 8) {
            return internalGetAdCachePlacementControl();
        }
        my5.h(dv9.h("Invalid map field number: ", i2));
        return null;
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
        return new InitResponse();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        if (!getEndpointBytes().isEmpty()) {
            GeneratedMessageV3.writeString(nVar, 1, this.endpoint_);
        }
        for (int i2 = 0; i2 < this.event_.size(); i2++) {
            nVar.N(2, this.event_.get(i2));
        }
        int i3 = this.sessionResetAfter_;
        if (i3 != 0) {
            nVar.U(3, i3);
        }
        for (int i4 = 0; i4 < this.adNetworks_.size(); i4++) {
            nVar.N(4, this.adNetworks_.get(i4));
        }
        if (this.adCacheControl_ != AdCacheControl.AD_CACHE_CONTROL_DISABLED.getNumber()) {
            nVar.L(5, this.adCacheControl_);
        }
        int i5 = this.adCacheMaxAge_;
        if (i5 != 0) {
            nVar.U(6, i5);
        }
        int i6 = this.adRequestTmax_;
        if (i6 != 0) {
            nVar.U(7, i6);
        }
        GeneratedMessageV3.serializeStringMapTo(nVar, internalGetAdCachePlacementControl(), AdCachePlacementControlDefaultEntryHolder.defaultEntry, 8);
        int i7 = this.adNetworksLoadingTimeout_;
        if (i7 != 0) {
            nVar.U(9, i7);
        }
        if (this.sdkAnalyticConfig_ != null) {
            nVar.N(10, getSdkAnalyticConfig());
        }
        if (this.eventConfiguration_ != null) {
            nVar.N(11, getEventConfiguration());
        }
        for (int i8 = 0; i8 < this.tokenConfigurations_.size(); i8++) {
            nVar.N(12, this.tokenConfigurations_.get(i8));
        }
        boolean z = this.showWithoutInternet_;
        if (z) {
            nVar.B(13, z);
        }
        if (this.extras_ != null) {
            nVar.N(14, getExtras());
        }
        if (this.sdkAnalyticConfigV2_ != null) {
            nVar.N(15, getSdkAnalyticConfigV2());
        }
        if (this.assetCacheConfiguration_ != null) {
            nVar.N(16, getAssetCacheConfiguration());
        }
        if (this.restrictionMode_ != RestrictionMode.RESTRICTION_MODE_STRICT.getNumber()) {
            nVar.L(17, this.restrictionMode_);
        }
        int i9 = this.bmifvTtlSessions_;
        if (i9 != 0) {
            nVar.U(18, i9);
        }
        if (this.crashSignalConfig_ != null) {
            nVar.N(19, getCrashSignalConfig());
        }
        this.unknownFields.writeTo(nVar);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder extends d3 implements InitResponseOrBuilder {
        private int adCacheControl_;
        private int adCacheMaxAge_;
        private d4 adCachePlacementControl_;
        private t4 adNetworksBuilder_;
        private int adNetworksLoadingTimeout_;
        private List<AdNetwork> adNetworks_;
        private int adRequestTmax_;
        private y4 assetCacheConfigurationBuilder_;
        private AssetCache.Configuration assetCacheConfiguration_;
        private int bitField0_;
        private int bmifvTtlSessions_;
        private y4 crashSignalConfigBuilder_;
        private SdkCrashSignalConfig crashSignalConfig_;
        private Object endpoint_;
        private t4 eventBuilder_;
        private y4 eventConfigurationBuilder_;
        private AdExtension.EventConfiguration eventConfiguration_;
        private List<Ad.Event> event_;
        private y4 extrasBuilder_;
        private Extras extras_;
        private int restrictionMode_;
        private y4 sdkAnalyticConfigBuilder_;
        private y4 sdkAnalyticConfigV2Builder_;
        private Configuration sdkAnalyticConfigV2_;
        private SdkAnalyticConfig sdkAnalyticConfig_;
        private int sessionResetAfter_;
        private boolean showWithoutInternet_;
        private t4 tokenConfigurationsBuilder_;
        private List<TokenConfiguration> tokenConfigurations_;

        private Builder() {
            super(null);
            this.endpoint_ = "";
            List list = Collections.EMPTY_LIST;
            this.event_ = list;
            this.adNetworks_ = list;
            this.adCacheControl_ = 0;
            this.tokenConfigurations_ = list;
            this.restrictionMode_ = 0;
            maybeForceBuilderInitialization();
        }

        private void ensureAdNetworksIsMutable() {
            if ((this.bitField0_ & 2) == 0) {
                this.adNetworks_ = new ArrayList(this.adNetworks_);
                this.bitField0_ |= 2;
            }
        }

        private void ensureEventIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.event_ = new ArrayList(this.event_);
                this.bitField0_ |= 1;
            }
        }

        private void ensureTokenConfigurationsIsMutable() {
            if ((this.bitField0_ & 8) == 0) {
                this.tokenConfigurations_ = new ArrayList(this.tokenConfigurations_);
                this.bitField0_ |= 8;
            }
        }

        private t4 getAdNetworksFieldBuilder() {
            if (this.adNetworksBuilder_ == null) {
                this.adNetworksBuilder_ = new t4(this.adNetworks_, (this.bitField0_ & 2) != 0, getParentForChildren(), isClean());
                this.adNetworks_ = null;
            }
            return this.adNetworksBuilder_;
        }

        private y4 getAssetCacheConfigurationFieldBuilder() {
            if (this.assetCacheConfigurationBuilder_ == null) {
                this.assetCacheConfigurationBuilder_ = new y4(getAssetCacheConfiguration(), getParentForChildren(), isClean());
                this.assetCacheConfiguration_ = null;
            }
            return this.assetCacheConfigurationBuilder_;
        }

        private y4 getCrashSignalConfigFieldBuilder() {
            if (this.crashSignalConfigBuilder_ == null) {
                this.crashSignalConfigBuilder_ = new y4(getCrashSignalConfig(), getParentForChildren(), isClean());
                this.crashSignalConfig_ = null;
            }
            return this.crashSignalConfigBuilder_;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return InitProto.internal_static_bidmachine_protobuf_InitResponse_descriptor;
        }

        private y4 getEventConfigurationFieldBuilder() {
            if (this.eventConfigurationBuilder_ == null) {
                this.eventConfigurationBuilder_ = new y4(getEventConfiguration(), getParentForChildren(), isClean());
                this.eventConfiguration_ = null;
            }
            return this.eventConfigurationBuilder_;
        }

        private t4 getEventFieldBuilder() {
            if (this.eventBuilder_ == null) {
                this.eventBuilder_ = new t4(this.event_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                this.event_ = null;
            }
            return this.eventBuilder_;
        }

        private y4 getExtrasFieldBuilder() {
            if (this.extrasBuilder_ == null) {
                this.extrasBuilder_ = new y4(getExtras(), getParentForChildren(), isClean());
                this.extras_ = null;
            }
            return this.extrasBuilder_;
        }

        private y4 getSdkAnalyticConfigFieldBuilder() {
            if (this.sdkAnalyticConfigBuilder_ == null) {
                this.sdkAnalyticConfigBuilder_ = new y4(getSdkAnalyticConfig(), getParentForChildren(), isClean());
                this.sdkAnalyticConfig_ = null;
            }
            return this.sdkAnalyticConfigBuilder_;
        }

        private y4 getSdkAnalyticConfigV2FieldBuilder() {
            if (this.sdkAnalyticConfigV2Builder_ == null) {
                this.sdkAnalyticConfigV2Builder_ = new y4(getSdkAnalyticConfigV2(), getParentForChildren(), isClean());
                this.sdkAnalyticConfigV2_ = null;
            }
            return this.sdkAnalyticConfigV2Builder_;
        }

        private t4 getTokenConfigurationsFieldBuilder() {
            if (this.tokenConfigurationsBuilder_ == null) {
                this.tokenConfigurationsBuilder_ = new t4(this.tokenConfigurations_, (this.bitField0_ & 8) != 0, getParentForChildren(), isClean());
                this.tokenConfigurations_ = null;
            }
            return this.tokenConfigurationsBuilder_;
        }

        private d4 internalGetAdCachePlacementControl() {
            d4 d4Var = this.adCachePlacementControl_;
            return d4Var == null ? d4.e(AdCachePlacementControlDefaultEntryHolder.defaultEntry) : d4Var;
        }

        private d4 internalGetMutableAdCachePlacementControl() {
            onChanged();
            if (this.adCachePlacementControl_ == null) {
                this.adCachePlacementControl_ = d4.l(AdCachePlacementControlDefaultEntryHolder.defaultEntry);
            }
            if (!this.adCachePlacementControl_.a) {
                this.adCachePlacementControl_ = this.adCachePlacementControl_.d();
            }
            return this.adCachePlacementControl_;
        }

        private void maybeForceBuilderInitialization() {
            if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                getEventFieldBuilder();
                getAdNetworksFieldBuilder();
                getTokenConfigurationsFieldBuilder();
            }
        }

        public Builder addAdNetworks(AdNetwork.Builder builder) {
            t4 t4Var = this.adNetworksBuilder_;
            if (t4Var != null) {
                t4Var.e(builder.build());
                return this;
            }
            ensureAdNetworksIsMutable();
            this.adNetworks_.add(builder.build());
            onChanged();
            return this;
        }

        public AdNetwork.Builder addAdNetworksBuilder() {
            return (AdNetwork.Builder) getAdNetworksFieldBuilder().c(AdNetwork.getDefaultInstance());
        }

        public Builder addAllAdNetworks(Iterable<? extends AdNetwork> iterable) {
            t4 t4Var = this.adNetworksBuilder_;
            if (t4Var != null) {
                t4Var.a(iterable);
                return this;
            }
            ensureAdNetworksIsMutable();
            a.addAll((Iterable) iterable, (List) this.adNetworks_);
            onChanged();
            return this;
        }

        public Builder addAllEvent(Iterable<? extends Ad.Event> iterable) {
            t4 t4Var = this.eventBuilder_;
            if (t4Var != null) {
                t4Var.a(iterable);
                return this;
            }
            ensureEventIsMutable();
            a.addAll((Iterable) iterable, (List) this.event_);
            onChanged();
            return this;
        }

        public Builder addAllTokenConfigurations(Iterable<? extends TokenConfiguration> iterable) {
            t4 t4Var = this.tokenConfigurationsBuilder_;
            if (t4Var != null) {
                t4Var.a(iterable);
                return this;
            }
            ensureTokenConfigurationsIsMutable();
            a.addAll((Iterable) iterable, (List) this.tokenConfigurations_);
            onChanged();
            return this;
        }

        public Builder addEvent(Ad.Event.Builder builder) {
            t4 t4Var = this.eventBuilder_;
            if (t4Var != null) {
                t4Var.e(builder.build());
                return this;
            }
            ensureEventIsMutable();
            this.event_.add(builder.build());
            onChanged();
            return this;
        }

        public Ad.Event.Builder addEventBuilder() {
            return (Ad.Event.Builder) getEventFieldBuilder().c(Ad.Event.getDefaultInstance());
        }

        public Builder addTokenConfigurations(TokenConfiguration.Builder builder) {
            t4 t4Var = this.tokenConfigurationsBuilder_;
            if (t4Var != null) {
                t4Var.e(builder.build());
                return this;
            }
            ensureTokenConfigurationsIsMutable();
            this.tokenConfigurations_.add(builder.build());
            onChanged();
            return this;
        }

        public TokenConfiguration.Builder addTokenConfigurationsBuilder() {
            return (TokenConfiguration.Builder) getTokenConfigurationsFieldBuilder().c(TokenConfiguration.getDefaultInstance());
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public InitResponse build() {
            InitResponse initResponseBuildPartial = buildPartial();
            if (initResponseBuildPartial.isInitialized()) {
                return initResponseBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) initResponseBuildPartial);
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public InitResponse buildPartial() {
            InitResponse initResponse = new InitResponse(this);
            initResponse.endpoint_ = this.endpoint_;
            t4 t4Var = this.eventBuilder_;
            if (t4Var == null) {
                if ((this.bitField0_ & 1) != 0) {
                    this.event_ = Collections.unmodifiableList(this.event_);
                    this.bitField0_ &= -2;
                }
                initResponse.event_ = this.event_;
            } else {
                initResponse.event_ = t4Var.f();
            }
            initResponse.sessionResetAfter_ = this.sessionResetAfter_;
            t4 t4Var2 = this.adNetworksBuilder_;
            if (t4Var2 == null) {
                if ((this.bitField0_ & 2) != 0) {
                    this.adNetworks_ = Collections.unmodifiableList(this.adNetworks_);
                    this.bitField0_ &= -3;
                }
                initResponse.adNetworks_ = this.adNetworks_;
            } else {
                initResponse.adNetworks_ = t4Var2.f();
            }
            initResponse.adCacheControl_ = this.adCacheControl_;
            initResponse.adCacheMaxAge_ = this.adCacheMaxAge_;
            initResponse.adRequestTmax_ = this.adRequestTmax_;
            initResponse.adCachePlacementControl_ = internalGetAdCachePlacementControl();
            initResponse.adCachePlacementControl_.a = false;
            initResponse.adNetworksLoadingTimeout_ = this.adNetworksLoadingTimeout_;
            y4 y4Var = this.sdkAnalyticConfigBuilder_;
            if (y4Var == null) {
                initResponse.sdkAnalyticConfig_ = this.sdkAnalyticConfig_;
            } else {
                initResponse.sdkAnalyticConfig_ = (SdkAnalyticConfig) y4Var.a();
            }
            y4 y4Var2 = this.eventConfigurationBuilder_;
            if (y4Var2 == null) {
                initResponse.eventConfiguration_ = this.eventConfiguration_;
            } else {
                initResponse.eventConfiguration_ = (AdExtension.EventConfiguration) y4Var2.a();
            }
            t4 t4Var3 = this.tokenConfigurationsBuilder_;
            if (t4Var3 == null) {
                if ((this.bitField0_ & 8) != 0) {
                    this.tokenConfigurations_ = Collections.unmodifiableList(this.tokenConfigurations_);
                    this.bitField0_ &= -9;
                }
                initResponse.tokenConfigurations_ = this.tokenConfigurations_;
            } else {
                initResponse.tokenConfigurations_ = t4Var3.f();
            }
            initResponse.showWithoutInternet_ = this.showWithoutInternet_;
            y4 y4Var3 = this.extrasBuilder_;
            if (y4Var3 == null) {
                initResponse.extras_ = this.extras_;
            } else {
                initResponse.extras_ = (Extras) y4Var3.a();
            }
            y4 y4Var4 = this.sdkAnalyticConfigV2Builder_;
            if (y4Var4 == null) {
                initResponse.sdkAnalyticConfigV2_ = this.sdkAnalyticConfigV2_;
            } else {
                initResponse.sdkAnalyticConfigV2_ = (Configuration) y4Var4.a();
            }
            y4 y4Var5 = this.assetCacheConfigurationBuilder_;
            if (y4Var5 == null) {
                initResponse.assetCacheConfiguration_ = this.assetCacheConfiguration_;
            } else {
                initResponse.assetCacheConfiguration_ = (AssetCache.Configuration) y4Var5.a();
            }
            initResponse.restrictionMode_ = this.restrictionMode_;
            initResponse.bmifvTtlSessions_ = this.bmifvTtlSessions_;
            y4 y4Var6 = this.crashSignalConfigBuilder_;
            if (y4Var6 == null) {
                initResponse.crashSignalConfig_ = this.crashSignalConfig_;
            } else {
                initResponse.crashSignalConfig_ = (SdkCrashSignalConfig) y4Var6.a();
            }
            onBuilt();
            return initResponse;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Builder clear() {
            super.clear();
            this.endpoint_ = "";
            t4 t4Var = this.eventBuilder_;
            if (t4Var == null) {
                this.event_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
            } else {
                t4Var.g();
            }
            this.sessionResetAfter_ = 0;
            t4 t4Var2 = this.adNetworksBuilder_;
            if (t4Var2 == null) {
                this.adNetworks_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -3;
            } else {
                t4Var2.g();
            }
            this.adCacheControl_ = 0;
            this.adCacheMaxAge_ = 0;
            this.adRequestTmax_ = 0;
            internalGetMutableAdCachePlacementControl().a();
            this.adNetworksLoadingTimeout_ = 0;
            if (this.sdkAnalyticConfigBuilder_ == null) {
                this.sdkAnalyticConfig_ = null;
            } else {
                this.sdkAnalyticConfig_ = null;
                this.sdkAnalyticConfigBuilder_ = null;
            }
            if (this.eventConfigurationBuilder_ == null) {
                this.eventConfiguration_ = null;
            } else {
                this.eventConfiguration_ = null;
                this.eventConfigurationBuilder_ = null;
            }
            t4 t4Var3 = this.tokenConfigurationsBuilder_;
            if (t4Var3 == null) {
                this.tokenConfigurations_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -9;
            } else {
                t4Var3.g();
            }
            this.showWithoutInternet_ = false;
            if (this.extrasBuilder_ == null) {
                this.extras_ = null;
            } else {
                this.extras_ = null;
                this.extrasBuilder_ = null;
            }
            if (this.sdkAnalyticConfigV2Builder_ == null) {
                this.sdkAnalyticConfigV2_ = null;
            } else {
                this.sdkAnalyticConfigV2_ = null;
                this.sdkAnalyticConfigV2Builder_ = null;
            }
            if (this.assetCacheConfigurationBuilder_ == null) {
                this.assetCacheConfiguration_ = null;
            } else {
                this.assetCacheConfiguration_ = null;
                this.assetCacheConfigurationBuilder_ = null;
            }
            this.restrictionMode_ = 0;
            this.bmifvTtlSessions_ = 0;
            if (this.crashSignalConfigBuilder_ == null) {
                this.crashSignalConfig_ = null;
                return this;
            }
            this.crashSignalConfig_ = null;
            this.crashSignalConfigBuilder_ = null;
            return this;
        }

        public Builder clearAdCacheControl() {
            this.adCacheControl_ = 0;
            onChanged();
            return this;
        }

        public Builder clearAdCacheMaxAge() {
            this.adCacheMaxAge_ = 0;
            onChanged();
            return this;
        }

        public Builder clearAdCachePlacementControl() {
            internalGetMutableAdCachePlacementControl().j().clear();
            return this;
        }

        public Builder clearAdNetworks() {
            t4 t4Var = this.adNetworksBuilder_;
            if (t4Var != null) {
                t4Var.g();
                return this;
            }
            this.adNetworks_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        public Builder clearAdNetworksLoadingTimeout() {
            this.adNetworksLoadingTimeout_ = 0;
            onChanged();
            return this;
        }

        public Builder clearAdRequestTmax() {
            this.adRequestTmax_ = 0;
            onChanged();
            return this;
        }

        public Builder clearAssetCacheConfiguration() {
            if (this.assetCacheConfigurationBuilder_ == null) {
                this.assetCacheConfiguration_ = null;
                onChanged();
                return this;
            }
            this.assetCacheConfiguration_ = null;
            this.assetCacheConfigurationBuilder_ = null;
            return this;
        }

        public Builder clearBmifvTtlSessions() {
            this.bmifvTtlSessions_ = 0;
            onChanged();
            return this;
        }

        public Builder clearCrashSignalConfig() {
            if (this.crashSignalConfigBuilder_ == null) {
                this.crashSignalConfig_ = null;
                onChanged();
                return this;
            }
            this.crashSignalConfig_ = null;
            this.crashSignalConfigBuilder_ = null;
            return this;
        }

        public Builder clearEndpoint() {
            this.endpoint_ = InitResponse.getDefaultInstance().getEndpoint();
            onChanged();
            return this;
        }

        public Builder clearEvent() {
            t4 t4Var = this.eventBuilder_;
            if (t4Var != null) {
                t4Var.g();
                return this;
            }
            this.event_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearEventConfiguration() {
            if (this.eventConfigurationBuilder_ == null) {
                this.eventConfiguration_ = null;
                onChanged();
                return this;
            }
            this.eventConfiguration_ = null;
            this.eventConfigurationBuilder_ = null;
            return this;
        }

        public Builder clearExtras() {
            if (this.extrasBuilder_ == null) {
                this.extras_ = null;
                onChanged();
                return this;
            }
            this.extras_ = null;
            this.extrasBuilder_ = null;
            return this;
        }

        public Builder clearRestrictionMode() {
            this.restrictionMode_ = 0;
            onChanged();
            return this;
        }

        public Builder clearSdkAnalyticConfig() {
            if (this.sdkAnalyticConfigBuilder_ == null) {
                this.sdkAnalyticConfig_ = null;
                onChanged();
                return this;
            }
            this.sdkAnalyticConfig_ = null;
            this.sdkAnalyticConfigBuilder_ = null;
            return this;
        }

        public Builder clearSdkAnalyticConfigV2() {
            if (this.sdkAnalyticConfigV2Builder_ == null) {
                this.sdkAnalyticConfigV2_ = null;
                onChanged();
                return this;
            }
            this.sdkAnalyticConfigV2_ = null;
            this.sdkAnalyticConfigV2Builder_ = null;
            return this;
        }

        public Builder clearSessionResetAfter() {
            this.sessionResetAfter_ = 0;
            onChanged();
            return this;
        }

        public Builder clearShowWithoutInternet() {
            this.showWithoutInternet_ = false;
            onChanged();
            return this;
        }

        public Builder clearTokenConfigurations() {
            t4 t4Var = this.tokenConfigurationsBuilder_;
            if (t4Var != null) {
                t4Var.g();
                return this;
            }
            this.tokenConfigurations_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -9;
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder
        /* JADX INFO: renamed from: clone */
        public Builder mo379clone() {
            return (Builder) super.mo379clone();
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public boolean containsAdCachePlacementControl(String str) {
            str.getClass();
            return internalGetAdCachePlacementControl().h().containsKey(str);
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public AdCacheControl getAdCacheControl() {
            AdCacheControl adCacheControlValueOf = AdCacheControl.valueOf(this.adCacheControl_);
            return adCacheControlValueOf == null ? AdCacheControl.UNRECOGNIZED : adCacheControlValueOf;
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public int getAdCacheControlValue() {
            return this.adCacheControl_;
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public int getAdCacheMaxAge() {
            return this.adCacheMaxAge_;
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        @Deprecated
        public Map<String, AdCachePlacementControl> getAdCachePlacementControl() {
            return getAdCachePlacementControlMap();
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public int getAdCachePlacementControlCount() {
            return internalGetAdCachePlacementControl().h().size();
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public Map<String, AdCachePlacementControl> getAdCachePlacementControlMap() {
            return internalGetAdCachePlacementControl().h();
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public AdCachePlacementControl getAdCachePlacementControlOrDefault(String str, AdCachePlacementControl adCachePlacementControl) {
            str.getClass();
            Map mapH = internalGetAdCachePlacementControl().h();
            return mapH.containsKey(str) ? (AdCachePlacementControl) mapH.get(str) : adCachePlacementControl;
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public AdCachePlacementControl getAdCachePlacementControlOrThrow(String str) {
            str.getClass();
            Map mapH = internalGetAdCachePlacementControl().h();
            if (mapH.containsKey(str)) {
                return (AdCachePlacementControl) mapH.get(str);
            }
            gx8.c();
            return null;
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public AdNetwork getAdNetworks(int i2) {
            t4 t4Var = this.adNetworksBuilder_;
            return t4Var == null ? this.adNetworks_.get(i2) : (AdNetwork) t4Var.l(i2, false);
        }

        public AdNetwork.Builder getAdNetworksBuilder(int i2) {
            return (AdNetwork.Builder) getAdNetworksFieldBuilder().j(i2);
        }

        public List<AdNetwork.Builder> getAdNetworksBuilderList() {
            return getAdNetworksFieldBuilder().k();
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public int getAdNetworksCount() {
            t4 t4Var = this.adNetworksBuilder_;
            return t4Var == null ? this.adNetworks_.size() : t4Var.b.size();
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public List<AdNetwork> getAdNetworksList() {
            t4 t4Var = this.adNetworksBuilder_;
            return t4Var == null ? Collections.unmodifiableList(this.adNetworks_) : t4Var.m();
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public int getAdNetworksLoadingTimeout() {
            return this.adNetworksLoadingTimeout_;
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public AdNetworkOrBuilder getAdNetworksOrBuilder(int i2) {
            t4 t4Var = this.adNetworksBuilder_;
            return t4Var == null ? this.adNetworks_.get(i2) : (AdNetworkOrBuilder) t4Var.n(i2);
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public List<? extends AdNetworkOrBuilder> getAdNetworksOrBuilderList() {
            t4 t4Var = this.adNetworksBuilder_;
            return t4Var != null ? t4Var.o() : Collections.unmodifiableList(this.adNetworks_);
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public int getAdRequestTmax() {
            return this.adRequestTmax_;
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public AssetCache.Configuration getAssetCacheConfiguration() {
            y4 y4Var = this.assetCacheConfigurationBuilder_;
            if (y4Var != null) {
                return (AssetCache.Configuration) y4Var.d();
            }
            AssetCache.Configuration configuration = this.assetCacheConfiguration_;
            return configuration == null ? AssetCache.Configuration.getDefaultInstance() : configuration;
        }

        public AssetCache.Configuration.Builder getAssetCacheConfigurationBuilder() {
            onChanged();
            return (AssetCache.Configuration.Builder) getAssetCacheConfigurationFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public AssetCache.ConfigurationOrBuilder getAssetCacheConfigurationOrBuilder() {
            y4 y4Var = this.assetCacheConfigurationBuilder_;
            if (y4Var != null) {
                return (AssetCache.ConfigurationOrBuilder) y4Var.e();
            }
            AssetCache.Configuration configuration = this.assetCacheConfiguration_;
            return configuration == null ? AssetCache.Configuration.getDefaultInstance() : configuration;
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public int getBmifvTtlSessions() {
            return this.bmifvTtlSessions_;
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public SdkCrashSignalConfig getCrashSignalConfig() {
            y4 y4Var = this.crashSignalConfigBuilder_;
            if (y4Var != null) {
                return (SdkCrashSignalConfig) y4Var.d();
            }
            SdkCrashSignalConfig sdkCrashSignalConfig = this.crashSignalConfig_;
            return sdkCrashSignalConfig == null ? SdkCrashSignalConfig.getDefaultInstance() : sdkCrashSignalConfig;
        }

        public SdkCrashSignalConfig.Builder getCrashSignalConfigBuilder() {
            onChanged();
            return (SdkCrashSignalConfig.Builder) getCrashSignalConfigFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public SdkCrashSignalConfigOrBuilder getCrashSignalConfigOrBuilder() {
            y4 y4Var = this.crashSignalConfigBuilder_;
            if (y4Var != null) {
                return (SdkCrashSignalConfigOrBuilder) y4Var.e();
            }
            SdkCrashSignalConfig sdkCrashSignalConfig = this.crashSignalConfig_;
            return sdkCrashSignalConfig == null ? SdkCrashSignalConfig.getDefaultInstance() : sdkCrashSignalConfig;
        }

        @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return InitProto.internal_static_bidmachine_protobuf_InitResponse_descriptor;
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public String getEndpoint() {
            Object obj = this.endpoint_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.endpoint_ = stringUtf8;
            return stringUtf8;
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public ByteString getEndpointBytes() {
            Object obj = this.endpoint_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.endpoint_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public Ad.Event getEvent(int i2) {
            t4 t4Var = this.eventBuilder_;
            return t4Var == null ? this.event_.get(i2) : (Ad.Event) t4Var.l(i2, false);
        }

        public Ad.Event.Builder getEventBuilder(int i2) {
            return (Ad.Event.Builder) getEventFieldBuilder().j(i2);
        }

        public List<Ad.Event.Builder> getEventBuilderList() {
            return getEventFieldBuilder().k();
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public AdExtension.EventConfiguration getEventConfiguration() {
            y4 y4Var = this.eventConfigurationBuilder_;
            if (y4Var != null) {
                return (AdExtension.EventConfiguration) y4Var.d();
            }
            AdExtension.EventConfiguration eventConfiguration = this.eventConfiguration_;
            return eventConfiguration == null ? AdExtension.EventConfiguration.getDefaultInstance() : eventConfiguration;
        }

        public AdExtension.EventConfiguration.Builder getEventConfigurationBuilder() {
            onChanged();
            return (AdExtension.EventConfiguration.Builder) getEventConfigurationFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public AdExtension.EventConfigurationOrBuilder getEventConfigurationOrBuilder() {
            y4 y4Var = this.eventConfigurationBuilder_;
            if (y4Var != null) {
                return (AdExtension.EventConfigurationOrBuilder) y4Var.e();
            }
            AdExtension.EventConfiguration eventConfiguration = this.eventConfiguration_;
            return eventConfiguration == null ? AdExtension.EventConfiguration.getDefaultInstance() : eventConfiguration;
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public int getEventCount() {
            t4 t4Var = this.eventBuilder_;
            return t4Var == null ? this.event_.size() : t4Var.b.size();
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public List<Ad.Event> getEventList() {
            t4 t4Var = this.eventBuilder_;
            return t4Var == null ? Collections.unmodifiableList(this.event_) : t4Var.m();
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public Ad.EventOrBuilder getEventOrBuilder(int i2) {
            t4 t4Var = this.eventBuilder_;
            return t4Var == null ? this.event_.get(i2) : (Ad.EventOrBuilder) t4Var.n(i2);
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public List<? extends Ad.EventOrBuilder> getEventOrBuilderList() {
            t4 t4Var = this.eventBuilder_;
            return t4Var != null ? t4Var.o() : Collections.unmodifiableList(this.event_);
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public Extras getExtras() {
            y4 y4Var = this.extrasBuilder_;
            if (y4Var != null) {
                return (Extras) y4Var.d();
            }
            Extras extras = this.extras_;
            return extras == null ? Extras.getDefaultInstance() : extras;
        }

        public Extras.Builder getExtrasBuilder() {
            onChanged();
            return (Extras.Builder) getExtrasFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public ExtrasOrBuilder getExtrasOrBuilder() {
            y4 y4Var = this.extrasBuilder_;
            if (y4Var != null) {
                return (ExtrasOrBuilder) y4Var.e();
            }
            Extras extras = this.extras_;
            return extras == null ? Extras.getDefaultInstance() : extras;
        }

        @Deprecated
        public Map<String, AdCachePlacementControl> getMutableAdCachePlacementControl() {
            return internalGetMutableAdCachePlacementControl().j();
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public RestrictionMode getRestrictionMode() {
            RestrictionMode restrictionModeValueOf = RestrictionMode.valueOf(this.restrictionMode_);
            return restrictionModeValueOf == null ? RestrictionMode.UNRECOGNIZED : restrictionModeValueOf;
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public int getRestrictionModeValue() {
            return this.restrictionMode_;
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public SdkAnalyticConfig getSdkAnalyticConfig() {
            y4 y4Var = this.sdkAnalyticConfigBuilder_;
            if (y4Var != null) {
                return (SdkAnalyticConfig) y4Var.d();
            }
            SdkAnalyticConfig sdkAnalyticConfig = this.sdkAnalyticConfig_;
            return sdkAnalyticConfig == null ? SdkAnalyticConfig.getDefaultInstance() : sdkAnalyticConfig;
        }

        public SdkAnalyticConfig.Builder getSdkAnalyticConfigBuilder() {
            onChanged();
            return (SdkAnalyticConfig.Builder) getSdkAnalyticConfigFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public SdkAnalyticConfigOrBuilder getSdkAnalyticConfigOrBuilder() {
            y4 y4Var = this.sdkAnalyticConfigBuilder_;
            if (y4Var != null) {
                return (SdkAnalyticConfigOrBuilder) y4Var.e();
            }
            SdkAnalyticConfig sdkAnalyticConfig = this.sdkAnalyticConfig_;
            return sdkAnalyticConfig == null ? SdkAnalyticConfig.getDefaultInstance() : sdkAnalyticConfig;
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public Configuration getSdkAnalyticConfigV2() {
            y4 y4Var = this.sdkAnalyticConfigV2Builder_;
            if (y4Var != null) {
                return (Configuration) y4Var.d();
            }
            Configuration configuration = this.sdkAnalyticConfigV2_;
            return configuration == null ? Configuration.getDefaultInstance() : configuration;
        }

        public Configuration.Builder getSdkAnalyticConfigV2Builder() {
            onChanged();
            return (Configuration.Builder) getSdkAnalyticConfigV2FieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public ConfigurationOrBuilder getSdkAnalyticConfigV2OrBuilder() {
            y4 y4Var = this.sdkAnalyticConfigV2Builder_;
            if (y4Var != null) {
                return (ConfigurationOrBuilder) y4Var.e();
            }
            Configuration configuration = this.sdkAnalyticConfigV2_;
            return configuration == null ? Configuration.getDefaultInstance() : configuration;
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public int getSessionResetAfter() {
            return this.sessionResetAfter_;
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public boolean getShowWithoutInternet() {
            return this.showWithoutInternet_;
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public TokenConfiguration getTokenConfigurations(int i2) {
            t4 t4Var = this.tokenConfigurationsBuilder_;
            return t4Var == null ? this.tokenConfigurations_.get(i2) : (TokenConfiguration) t4Var.l(i2, false);
        }

        public TokenConfiguration.Builder getTokenConfigurationsBuilder(int i2) {
            return (TokenConfiguration.Builder) getTokenConfigurationsFieldBuilder().j(i2);
        }

        public List<TokenConfiguration.Builder> getTokenConfigurationsBuilderList() {
            return getTokenConfigurationsFieldBuilder().k();
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public int getTokenConfigurationsCount() {
            t4 t4Var = this.tokenConfigurationsBuilder_;
            return t4Var == null ? this.tokenConfigurations_.size() : t4Var.b.size();
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public List<TokenConfiguration> getTokenConfigurationsList() {
            t4 t4Var = this.tokenConfigurationsBuilder_;
            return t4Var == null ? Collections.unmodifiableList(this.tokenConfigurations_) : t4Var.m();
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public TokenConfigurationOrBuilder getTokenConfigurationsOrBuilder(int i2) {
            t4 t4Var = this.tokenConfigurationsBuilder_;
            return t4Var == null ? this.tokenConfigurations_.get(i2) : (TokenConfigurationOrBuilder) t4Var.n(i2);
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public List<? extends TokenConfigurationOrBuilder> getTokenConfigurationsOrBuilderList() {
            t4 t4Var = this.tokenConfigurationsBuilder_;
            return t4Var != null ? t4Var.o() : Collections.unmodifiableList(this.tokenConfigurations_);
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public boolean hasAssetCacheConfiguration() {
            return (this.assetCacheConfigurationBuilder_ == null && this.assetCacheConfiguration_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public boolean hasCrashSignalConfig() {
            return (this.crashSignalConfigBuilder_ == null && this.crashSignalConfig_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public boolean hasEventConfiguration() {
            return (this.eventConfigurationBuilder_ == null && this.eventConfiguration_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public boolean hasExtras() {
            return (this.extrasBuilder_ == null && this.extras_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public boolean hasSdkAnalyticConfig() {
            return (this.sdkAnalyticConfigBuilder_ == null && this.sdkAnalyticConfig_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.InitResponseOrBuilder
        public boolean hasSdkAnalyticConfigV2() {
            return (this.sdkAnalyticConfigV2Builder_ == null && this.sdkAnalyticConfigV2_ == null) ? false : true;
        }

        @Override // com.explorestack.protobuf.d3
        public t3 internalGetFieldAccessorTable() {
            t3 t3Var = InitProto.internal_static_bidmachine_protobuf_InitResponse_fieldAccessorTable;
            t3Var.c(InitResponse.class, Builder.class);
            return t3Var;
        }

        @Override // com.explorestack.protobuf.d3
        public d4 internalGetMapField(int i2) {
            if (i2 == 8) {
                return internalGetAdCachePlacementControl();
            }
            my5.h(dv9.h("Invalid map field number: ", i2));
            return null;
        }

        @Override // com.explorestack.protobuf.d3
        public d4 internalGetMutableMapField(int i2) {
            if (i2 == 8) {
                return internalGetMutableAdCachePlacementControl();
            }
            my5.h(dv9.h("Invalid map field number: ", i2));
            return null;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeAssetCacheConfiguration(AssetCache.Configuration configuration) {
            y4 y4Var = this.assetCacheConfigurationBuilder_;
            if (y4Var != null) {
                y4Var.f(configuration);
                return this;
            }
            AssetCache.Configuration configuration2 = this.assetCacheConfiguration_;
            if (configuration2 != null) {
                this.assetCacheConfiguration_ = AssetCache.Configuration.newBuilder(configuration2).mergeFrom(configuration).buildPartial();
            } else {
                this.assetCacheConfiguration_ = configuration;
            }
            onChanged();
            return this;
        }

        public Builder mergeCrashSignalConfig(SdkCrashSignalConfig sdkCrashSignalConfig) {
            y4 y4Var = this.crashSignalConfigBuilder_;
            if (y4Var != null) {
                y4Var.f(sdkCrashSignalConfig);
                return this;
            }
            SdkCrashSignalConfig sdkCrashSignalConfig2 = this.crashSignalConfig_;
            if (sdkCrashSignalConfig2 != null) {
                this.crashSignalConfig_ = SdkCrashSignalConfig.newBuilder(sdkCrashSignalConfig2).mergeFrom(sdkCrashSignalConfig).buildPartial();
            } else {
                this.crashSignalConfig_ = sdkCrashSignalConfig;
            }
            onChanged();
            return this;
        }

        public Builder mergeEventConfiguration(AdExtension.EventConfiguration eventConfiguration) {
            y4 y4Var = this.eventConfigurationBuilder_;
            if (y4Var != null) {
                y4Var.f(eventConfiguration);
                return this;
            }
            AdExtension.EventConfiguration eventConfiguration2 = this.eventConfiguration_;
            if (eventConfiguration2 != null) {
                this.eventConfiguration_ = AdExtension.EventConfiguration.newBuilder(eventConfiguration2).mergeFrom(eventConfiguration).buildPartial();
            } else {
                this.eventConfiguration_ = eventConfiguration;
            }
            onChanged();
            return this;
        }

        public Builder mergeExtras(Extras extras) {
            y4 y4Var = this.extrasBuilder_;
            if (y4Var != null) {
                y4Var.f(extras);
                return this;
            }
            Extras extras2 = this.extras_;
            if (extras2 != null) {
                this.extras_ = Extras.newBuilder(extras2).mergeFrom(extras).buildPartial();
            } else {
                this.extras_ = extras;
            }
            onChanged();
            return this;
        }

        public Builder mergeFrom(InitResponse initResponse) {
            if (initResponse == InitResponse.getDefaultInstance()) {
                return this;
            }
            if (!initResponse.getEndpoint().isEmpty()) {
                this.endpoint_ = initResponse.endpoint_;
                onChanged();
            }
            if (this.eventBuilder_ == null) {
                if (!initResponse.event_.isEmpty()) {
                    if (this.event_.isEmpty()) {
                        this.event_ = initResponse.event_;
                        this.bitField0_ &= -2;
                    } else {
                        ensureEventIsMutable();
                        this.event_.addAll(initResponse.event_);
                    }
                    onChanged();
                }
            } else if (!initResponse.event_.isEmpty()) {
                boolean zIsEmpty = this.eventBuilder_.b.isEmpty();
                t4 t4Var = this.eventBuilder_;
                if (zIsEmpty) {
                    t4Var.a = null;
                    this.eventBuilder_ = null;
                    this.event_ = initResponse.event_;
                    this.bitField0_ &= -2;
                    this.eventBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getEventFieldBuilder() : null;
                } else {
                    t4Var.a(initResponse.event_);
                }
            }
            if (initResponse.getSessionResetAfter() != 0) {
                setSessionResetAfter(initResponse.getSessionResetAfter());
            }
            if (this.adNetworksBuilder_ == null) {
                if (!initResponse.adNetworks_.isEmpty()) {
                    if (this.adNetworks_.isEmpty()) {
                        this.adNetworks_ = initResponse.adNetworks_;
                        this.bitField0_ &= -3;
                    } else {
                        ensureAdNetworksIsMutable();
                        this.adNetworks_.addAll(initResponse.adNetworks_);
                    }
                    onChanged();
                }
            } else if (!initResponse.adNetworks_.isEmpty()) {
                boolean zIsEmpty2 = this.adNetworksBuilder_.b.isEmpty();
                t4 t4Var2 = this.adNetworksBuilder_;
                if (zIsEmpty2) {
                    t4Var2.a = null;
                    this.adNetworksBuilder_ = null;
                    this.adNetworks_ = initResponse.adNetworks_;
                    this.bitField0_ &= -3;
                    this.adNetworksBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getAdNetworksFieldBuilder() : null;
                } else {
                    t4Var2.a(initResponse.adNetworks_);
                }
            }
            if (initResponse.adCacheControl_ != 0) {
                setAdCacheControlValue(initResponse.getAdCacheControlValue());
            }
            if (initResponse.getAdCacheMaxAge() != 0) {
                setAdCacheMaxAge(initResponse.getAdCacheMaxAge());
            }
            if (initResponse.getAdRequestTmax() != 0) {
                setAdRequestTmax(initResponse.getAdRequestTmax());
            }
            internalGetMutableAdCachePlacementControl().k(initResponse.internalGetAdCachePlacementControl());
            if (initResponse.getAdNetworksLoadingTimeout() != 0) {
                setAdNetworksLoadingTimeout(initResponse.getAdNetworksLoadingTimeout());
            }
            if (initResponse.hasSdkAnalyticConfig()) {
                mergeSdkAnalyticConfig(initResponse.getSdkAnalyticConfig());
            }
            if (initResponse.hasEventConfiguration()) {
                mergeEventConfiguration(initResponse.getEventConfiguration());
            }
            if (this.tokenConfigurationsBuilder_ == null) {
                if (!initResponse.tokenConfigurations_.isEmpty()) {
                    if (this.tokenConfigurations_.isEmpty()) {
                        this.tokenConfigurations_ = initResponse.tokenConfigurations_;
                        this.bitField0_ &= -9;
                    } else {
                        ensureTokenConfigurationsIsMutable();
                        this.tokenConfigurations_.addAll(initResponse.tokenConfigurations_);
                    }
                    onChanged();
                }
            } else if (!initResponse.tokenConfigurations_.isEmpty()) {
                boolean zIsEmpty3 = this.tokenConfigurationsBuilder_.b.isEmpty();
                t4 t4Var3 = this.tokenConfigurationsBuilder_;
                if (zIsEmpty3) {
                    t4Var3.a = null;
                    this.tokenConfigurationsBuilder_ = null;
                    this.tokenConfigurations_ = initResponse.tokenConfigurations_;
                    this.bitField0_ &= -9;
                    this.tokenConfigurationsBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getTokenConfigurationsFieldBuilder() : null;
                } else {
                    t4Var3.a(initResponse.tokenConfigurations_);
                }
            }
            if (initResponse.getShowWithoutInternet()) {
                setShowWithoutInternet(initResponse.getShowWithoutInternet());
            }
            if (initResponse.hasExtras()) {
                mergeExtras(initResponse.getExtras());
            }
            if (initResponse.hasSdkAnalyticConfigV2()) {
                mergeSdkAnalyticConfigV2(initResponse.getSdkAnalyticConfigV2());
            }
            if (initResponse.hasAssetCacheConfiguration()) {
                mergeAssetCacheConfiguration(initResponse.getAssetCacheConfiguration());
            }
            if (initResponse.restrictionMode_ != 0) {
                setRestrictionModeValue(initResponse.getRestrictionModeValue());
            }
            if (initResponse.getBmifvTtlSessions() != 0) {
                setBmifvTtlSessions(initResponse.getBmifvTtlSessions());
            }
            if (initResponse.hasCrashSignalConfig()) {
                mergeCrashSignalConfig(initResponse.getCrashSignalConfig());
            }
            mergeUnknownFields(((GeneratedMessageV3) initResponse).unknownFields);
            onChanged();
            return this;
        }

        public Builder mergeSdkAnalyticConfig(SdkAnalyticConfig sdkAnalyticConfig) {
            y4 y4Var = this.sdkAnalyticConfigBuilder_;
            if (y4Var != null) {
                y4Var.f(sdkAnalyticConfig);
                return this;
            }
            SdkAnalyticConfig sdkAnalyticConfig2 = this.sdkAnalyticConfig_;
            if (sdkAnalyticConfig2 != null) {
                this.sdkAnalyticConfig_ = SdkAnalyticConfig.newBuilder(sdkAnalyticConfig2).mergeFrom(sdkAnalyticConfig).buildPartial();
            } else {
                this.sdkAnalyticConfig_ = sdkAnalyticConfig;
            }
            onChanged();
            return this;
        }

        public Builder mergeSdkAnalyticConfigV2(Configuration configuration) {
            y4 y4Var = this.sdkAnalyticConfigV2Builder_;
            if (y4Var != null) {
                y4Var.f(configuration);
                return this;
            }
            Configuration configuration2 = this.sdkAnalyticConfigV2_;
            if (configuration2 != null) {
                this.sdkAnalyticConfigV2_ = Configuration.newBuilder(configuration2).mergeFrom(configuration).buildPartial();
            } else {
                this.sdkAnalyticConfigV2_ = configuration;
            }
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public final Builder mergeUnknownFields(k5 k5Var) {
            return (Builder) super.mergeUnknownFields(k5Var);
        }

        public Builder putAdCachePlacementControl(String str, AdCachePlacementControl adCachePlacementControl) {
            str.getClass();
            adCachePlacementControl.getClass();
            internalGetMutableAdCachePlacementControl().j().put(str, adCachePlacementControl);
            return this;
        }

        public Builder putAllAdCachePlacementControl(Map<String, AdCachePlacementControl> map) {
            internalGetMutableAdCachePlacementControl().j().putAll(map);
            return this;
        }

        public Builder removeAdCachePlacementControl(String str) {
            str.getClass();
            internalGetMutableAdCachePlacementControl().j().remove(str);
            return this;
        }

        public Builder removeAdNetworks(int i2) {
            t4 t4Var = this.adNetworksBuilder_;
            if (t4Var != null) {
                t4Var.r(i2);
                return this;
            }
            ensureAdNetworksIsMutable();
            this.adNetworks_.remove(i2);
            onChanged();
            return this;
        }

        public Builder removeEvent(int i2) {
            t4 t4Var = this.eventBuilder_;
            if (t4Var != null) {
                t4Var.r(i2);
                return this;
            }
            ensureEventIsMutable();
            this.event_.remove(i2);
            onChanged();
            return this;
        }

        public Builder removeTokenConfigurations(int i2) {
            t4 t4Var = this.tokenConfigurationsBuilder_;
            if (t4Var != null) {
                t4Var.r(i2);
                return this;
            }
            ensureTokenConfigurationsIsMutable();
            this.tokenConfigurations_.remove(i2);
            onChanged();
            return this;
        }

        public Builder setAdCacheControl(AdCacheControl adCacheControl) {
            adCacheControl.getClass();
            this.adCacheControl_ = adCacheControl.getNumber();
            onChanged();
            return this;
        }

        public Builder setAdCacheControlValue(int i2) {
            this.adCacheControl_ = i2;
            onChanged();
            return this;
        }

        public Builder setAdCacheMaxAge(int i2) {
            this.adCacheMaxAge_ = i2;
            onChanged();
            return this;
        }

        public Builder setAdNetworks(int i2, AdNetwork.Builder builder) {
            t4 t4Var = this.adNetworksBuilder_;
            if (t4Var != null) {
                t4Var.s(i2, builder.build());
                return this;
            }
            ensureAdNetworksIsMutable();
            this.adNetworks_.set(i2, builder.build());
            onChanged();
            return this;
        }

        public Builder setAdNetworksLoadingTimeout(int i2) {
            this.adNetworksLoadingTimeout_ = i2;
            onChanged();
            return this;
        }

        public Builder setAdRequestTmax(int i2) {
            this.adRequestTmax_ = i2;
            onChanged();
            return this;
        }

        public Builder setAssetCacheConfiguration(AssetCache.Configuration.Builder builder) {
            y4 y4Var = this.assetCacheConfigurationBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.assetCacheConfiguration_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setBmifvTtlSessions(int i2) {
            this.bmifvTtlSessions_ = i2;
            onChanged();
            return this;
        }

        public Builder setCrashSignalConfig(SdkCrashSignalConfig.Builder builder) {
            y4 y4Var = this.crashSignalConfigBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.crashSignalConfig_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setEndpoint(String str) {
            str.getClass();
            this.endpoint_ = str;
            onChanged();
            return this;
        }

        public Builder setEndpointBytes(ByteString byteString) {
            byteString.getClass();
            b.checkByteStringIsUtf8(byteString);
            this.endpoint_ = byteString;
            onChanged();
            return this;
        }

        public Builder setEvent(int i2, Ad.Event.Builder builder) {
            t4 t4Var = this.eventBuilder_;
            if (t4Var != null) {
                t4Var.s(i2, builder.build());
                return this;
            }
            ensureEventIsMutable();
            this.event_.set(i2, builder.build());
            onChanged();
            return this;
        }

        public Builder setEventConfiguration(AdExtension.EventConfiguration.Builder builder) {
            y4 y4Var = this.eventConfigurationBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.eventConfiguration_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setExtras(Extras.Builder builder) {
            y4 y4Var = this.extrasBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.extras_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setRestrictionMode(RestrictionMode restrictionMode) {
            restrictionMode.getClass();
            this.restrictionMode_ = restrictionMode.getNumber();
            onChanged();
            return this;
        }

        public Builder setRestrictionModeValue(int i2) {
            this.restrictionMode_ = i2;
            onChanged();
            return this;
        }

        public Builder setSdkAnalyticConfig(SdkAnalyticConfig.Builder builder) {
            y4 y4Var = this.sdkAnalyticConfigBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.sdkAnalyticConfig_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setSdkAnalyticConfigV2(Configuration.Builder builder) {
            y4 y4Var = this.sdkAnalyticConfigV2Builder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.sdkAnalyticConfigV2_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setSessionResetAfter(int i2) {
            this.sessionResetAfter_ = i2;
            onChanged();
            return this;
        }

        public Builder setShowWithoutInternet(boolean z) {
            this.showWithoutInternet_ = z;
            onChanged();
            return this;
        }

        public Builder setTokenConfigurations(int i2, TokenConfiguration.Builder builder) {
            t4 t4Var = this.tokenConfigurationsBuilder_;
            if (t4Var != null) {
                t4Var.s(i2, builder.build());
                return this;
            }
            ensureTokenConfigurationsIsMutable();
            this.tokenConfigurations_.set(i2, builder.build());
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
        public InitResponse mo387getDefaultInstanceForType() {
            return InitResponse.getDefaultInstance();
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

        public AdNetwork.Builder addAdNetworksBuilder(int i2) {
            return (AdNetwork.Builder) getAdNetworksFieldBuilder().b(i2, AdNetwork.getDefaultInstance());
        }

        public Ad.Event.Builder addEventBuilder(int i2) {
            return (Ad.Event.Builder) getEventFieldBuilder().b(i2, Ad.Event.getDefaultInstance());
        }

        public TokenConfiguration.Builder addTokenConfigurationsBuilder(int i2) {
            return (TokenConfiguration.Builder) getTokenConfigurationsFieldBuilder().b(i2, TokenConfiguration.getDefaultInstance());
        }

        public Builder setAssetCacheConfiguration(AssetCache.Configuration configuration) {
            y4 y4Var = this.assetCacheConfigurationBuilder_;
            if (y4Var == null) {
                configuration.getClass();
                this.assetCacheConfiguration_ = configuration;
                onChanged();
                return this;
            }
            y4Var.h(configuration);
            return this;
        }

        public Builder setCrashSignalConfig(SdkCrashSignalConfig sdkCrashSignalConfig) {
            y4 y4Var = this.crashSignalConfigBuilder_;
            if (y4Var == null) {
                sdkCrashSignalConfig.getClass();
                this.crashSignalConfig_ = sdkCrashSignalConfig;
                onChanged();
                return this;
            }
            y4Var.h(sdkCrashSignalConfig);
            return this;
        }

        public Builder setEventConfiguration(AdExtension.EventConfiguration eventConfiguration) {
            y4 y4Var = this.eventConfigurationBuilder_;
            if (y4Var == null) {
                eventConfiguration.getClass();
                this.eventConfiguration_ = eventConfiguration;
                onChanged();
                return this;
            }
            y4Var.h(eventConfiguration);
            return this;
        }

        public Builder setExtras(Extras extras) {
            y4 y4Var = this.extrasBuilder_;
            if (y4Var == null) {
                extras.getClass();
                this.extras_ = extras;
                onChanged();
                return this;
            }
            y4Var.h(extras);
            return this;
        }

        public Builder setSdkAnalyticConfig(SdkAnalyticConfig sdkAnalyticConfig) {
            y4 y4Var = this.sdkAnalyticConfigBuilder_;
            if (y4Var == null) {
                sdkAnalyticConfig.getClass();
                this.sdkAnalyticConfig_ = sdkAnalyticConfig;
                onChanged();
                return this;
            }
            y4Var.h(sdkAnalyticConfig);
            return this;
        }

        public Builder setSdkAnalyticConfigV2(Configuration configuration) {
            y4 y4Var = this.sdkAnalyticConfigV2Builder_;
            if (y4Var == null) {
                configuration.getClass();
                this.sdkAnalyticConfigV2_ = configuration;
                onChanged();
                return this;
            }
            y4Var.h(configuration);
            return this;
        }

        private Builder(e3 e3Var) {
            super(e3Var);
            this.endpoint_ = "";
            List list = Collections.EMPTY_LIST;
            this.event_ = list;
            this.adNetworks_ = list;
            this.adCacheControl_ = 0;
            this.tokenConfigurations_ = list;
            this.restrictionMode_ = 0;
            maybeForceBuilderInitialization();
        }

        public Builder addAdNetworks(int i2, AdNetwork adNetwork) {
            t4 t4Var = this.adNetworksBuilder_;
            if (t4Var == null) {
                adNetwork.getClass();
                ensureAdNetworksIsMutable();
                this.adNetworks_.add(i2, adNetwork);
                onChanged();
                return this;
            }
            t4Var.d(i2, adNetwork);
            return this;
        }

        public Builder addEvent(int i2, Ad.Event event) {
            t4 t4Var = this.eventBuilder_;
            if (t4Var == null) {
                event.getClass();
                ensureEventIsMutable();
                this.event_.add(i2, event);
                onChanged();
                return this;
            }
            t4Var.d(i2, event);
            return this;
        }

        public Builder addTokenConfigurations(int i2, TokenConfiguration tokenConfiguration) {
            t4 t4Var = this.tokenConfigurationsBuilder_;
            if (t4Var == null) {
                tokenConfiguration.getClass();
                ensureTokenConfigurationsIsMutable();
                this.tokenConfigurations_.add(i2, tokenConfiguration);
                onChanged();
                return this;
            }
            t4Var.d(i2, tokenConfiguration);
            return this;
        }

        public Builder setAdNetworks(int i2, AdNetwork adNetwork) {
            t4 t4Var = this.adNetworksBuilder_;
            if (t4Var == null) {
                adNetwork.getClass();
                ensureAdNetworksIsMutable();
                this.adNetworks_.set(i2, adNetwork);
                onChanged();
                return this;
            }
            t4Var.s(i2, adNetwork);
            return this;
        }

        public Builder setEvent(int i2, Ad.Event event) {
            t4 t4Var = this.eventBuilder_;
            if (t4Var == null) {
                event.getClass();
                ensureEventIsMutable();
                this.event_.set(i2, event);
                onChanged();
                return this;
            }
            t4Var.s(i2, event);
            return this;
        }

        public Builder setTokenConfigurations(int i2, TokenConfiguration tokenConfiguration) {
            t4 t4Var = this.tokenConfigurationsBuilder_;
            if (t4Var == null) {
                tokenConfiguration.getClass();
                ensureTokenConfigurationsIsMutable();
                this.tokenConfigurations_.set(i2, tokenConfiguration);
                onChanged();
                return this;
            }
            t4Var.s(i2, tokenConfiguration);
            return this;
        }

        public Builder addAdNetworks(AdNetwork adNetwork) {
            t4 t4Var = this.adNetworksBuilder_;
            if (t4Var == null) {
                adNetwork.getClass();
                ensureAdNetworksIsMutable();
                this.adNetworks_.add(adNetwork);
                onChanged();
                return this;
            }
            t4Var.e(adNetwork);
            return this;
        }

        public Builder addEvent(Ad.Event event) {
            t4 t4Var = this.eventBuilder_;
            if (t4Var == null) {
                event.getClass();
                ensureEventIsMutable();
                this.event_.add(event);
                onChanged();
                return this;
            }
            t4Var.e(event);
            return this;
        }

        public Builder addTokenConfigurations(TokenConfiguration tokenConfiguration) {
            t4 t4Var = this.tokenConfigurationsBuilder_;
            if (t4Var == null) {
                tokenConfiguration.getClass();
                ensureTokenConfigurationsIsMutable();
                this.tokenConfigurations_.add(tokenConfiguration);
                onChanged();
                return this;
            }
            t4Var.e(tokenConfiguration);
            return this;
        }

        public Builder addAdNetworks(int i2, AdNetwork.Builder builder) {
            t4 t4Var = this.adNetworksBuilder_;
            if (t4Var == null) {
                ensureAdNetworksIsMutable();
                this.adNetworks_.add(i2, builder.build());
                onChanged();
                return this;
            }
            t4Var.d(i2, builder.build());
            return this;
        }

        public Builder addEvent(int i2, Ad.Event.Builder builder) {
            t4 t4Var = this.eventBuilder_;
            if (t4Var == null) {
                ensureEventIsMutable();
                this.event_.add(i2, builder.build());
                onChanged();
                return this;
            }
            t4Var.d(i2, builder.build());
            return this;
        }

        public Builder addTokenConfigurations(int i2, TokenConfiguration.Builder builder) {
            t4 t4Var = this.tokenConfigurationsBuilder_;
            if (t4Var == null) {
                ensureTokenConfigurationsIsMutable();
                this.tokenConfigurations_.add(i2, builder.build());
                onChanged();
                return this;
            }
            t4Var.d(i2, builder.build());
            return this;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof InitResponse) {
                return mergeFrom((InitResponse) message);
            }
            super.mergeFrom(message);
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0023  */
        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
            InitResponse initResponse = null;
            try {
                try {
                    InitResponse initResponse2 = (InitResponse) InitResponse.PARSER.parsePartialFrom(jVar, a2Var);
                    if (initResponse2 != null) {
                        mergeFrom(initResponse2);
                    }
                    return this;
                } catch (InvalidProtocolBufferException e) {
                    InitResponse initResponse3 = (InitResponse) e.getUnfinishedMessage();
                    try {
                        throw e.unwrapIOException();
                    } catch (Throwable th) {
                        th = th;
                        initResponse = initResponse3;
                        if (initResponse != null) {
                            mergeFrom(initResponse);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (initResponse != null) {
                    mergeFrom(initResponse);
                }
                throw th;
            }
        }
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public InitResponse mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    public static InitResponse parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (InitResponse) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static InitResponse parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (InitResponse) PARSER.parseFrom(byteBuffer, a2Var);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static InitResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (InitResponse) PARSER.parseFrom(byteString);
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static InitResponse parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (InitResponse) PARSER.parseFrom(byteString, a2Var);
    }

    public static InitResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (InitResponse) PARSER.parseFrom(bArr);
    }

    public static InitResponse parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (InitResponse) PARSER.parseFrom(bArr, a2Var);
    }

    public static InitResponse parseFrom(InputStream inputStream) throws IOException {
        return (InitResponse) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static InitResponse parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (InitResponse) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static InitResponse parseFrom(j jVar) throws IOException {
        return (InitResponse) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    public static InitResponse parseFrom(j jVar, a2 a2Var) throws IOException {
        return (InitResponse) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    private InitResponse(d3 d3Var) {
        super(d3Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    private InitResponse() {
        this.memoizedIsInitialized = (byte) -1;
        this.endpoint_ = "";
        List list = Collections.EMPTY_LIST;
        this.event_ = list;
        this.adNetworks_ = list;
        this.adCacheControl_ = 0;
        this.tokenConfigurations_ = list;
        this.restrictionMode_ = 0;
    }
}
