package com.cms.ad.sdk.serviceconfig;

import android.util.Log;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.cms.ad.sdk.api.AdmobRewardAdFastUnit;
import com.cms.ad.sdk.api.CmsSdkConfig;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.Logger;
import com.cms.ad.sdk.core.AdSdkCore;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.serviceconfig.AdServiceConfig;
import com.cms.ad.sdk.serviceconfig.UnitConfig;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.cb;
import defpackage.db;
import defpackage.dd1;
import defpackage.dv9;
import defpackage.hd1;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.js1;
import defpackage.qub;
import defpackage.t76;
import defpackage.y02;
import defpackage.yz0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b(\n\u0002\u0010$\n\u0000\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b.\b\u0086\b\u0018\u0000 s2\u00020\u0001:\u0001sB\u009d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\t\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0011\u0012\u0006\u0010\u0016\u001a\u00020\u0011\u0012\u0006\u0010\u0017\u001a\u00020\t\u0012\u0006\u0010\u0018\u001a\u00020\t\u0012\u0006\u0010\u0019\u001a\u00020\t\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u000f¢\u0006\u0004\b\u001b\u0010\u001cJ\u0006\u00108\u001a\u00020\u000fJ\u0010\u0010A\u001a\u0004\u0018\u00010\r2\u0006\u0010B\u001a\u00020\u0003J\f\u0010C\u001a\b\u0012\u0004\u0012\u00020D0\u0006J\u0015\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\u0000H\u0000¢\u0006\u0002\bHJ\u001d\u0010I\u001a\u00020D2\u0006\u0010B\u001a\u00020\u00032\u0006\u0010J\u001a\u00020DH\u0000¢\u0006\u0002\bKJ\u001b\u0010L\u001a\b\u0012\u0004\u0012\u00020D0\u00062\u0006\u0010M\u001a\u00020\rH\u0000¢\u0006\u0002\bNJ\u0006\u0010O\u001a\u00020\u000fJ\u0006\u0010P\u001a\u00020\u000fJ\u0006\u0010Q\u001a\u00020\u000fJ\u0006\u0010R\u001a\u00020\u000fJ\b\u0010S\u001a\u0004\u0018\u00010\u0003J\b\u0010T\u001a\u0004\u0018\u00010\u0007J\f\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00030<J\u0006\u0010V\u001a\u00020\u000fJ\u0006\u0010W\u001a\u00020\u000fJ\b\u0010X\u001a\u0004\u0018\u00010\u0007J\u0006\u0010Y\u001a\u00020\u0003J\u0006\u0010Z\u001a\u00020\u0003J\u0006\u0010[\u001a\u00020\u000fJ\n\u0010\\\u001a\u00020\u0003H\u0096\u0080\u0004J\u0006\u0010]\u001a\u00020\tJ\t\u0010^\u001a\u00020\u0003HÆ\u0003J\t\u0010_\u001a\u00020\u0003HÆ\u0003J\u000f\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010a\u001a\u00020\tHÆ\u0003J\t\u0010b\u001a\u00020\u000bHÆ\u0003J\u000f\u0010c\u001a\b\u0012\u0004\u0012\u00020\r0\u0006HÆ\u0003J\t\u0010d\u001a\u00020\u000fHÆ\u0003J\t\u0010e\u001a\u00020\u0011HÆ\u0003J\t\u0010f\u001a\u00020\tHÆ\u0003J\t\u0010g\u001a\u00020\u0003HÆ\u0003J\t\u0010h\u001a\u00020\u0003HÆ\u0003J\t\u0010i\u001a\u00020\u0011HÆ\u0003J\t\u0010j\u001a\u00020\u0011HÆ\u0003J\t\u0010k\u001a\u00020\tHÆ\u0003J\t\u0010l\u001a\u00020\tHÆ\u0003J\t\u0010m\u001a\u00020\tHÆ\u0003J\t\u0010n\u001a\u00020\u000fHÆ\u0003J¿\u0001\u0010o\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00112\b\b\u0002\u0010\u0016\u001a\u00020\u00112\b\b\u0002\u0010\u0017\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\t2\b\b\u0002\u0010\u0019\u001a\u00020\t2\b\b\u0002\u0010\u001a\u001a\u00020\u000fHÆ\u0001J\u0014\u0010p\u001a\u00020\u000f2\b\u0010q\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010r\u001a\u00020\tHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0006¢\u0006\b\n\u0000\u001a\u0004\b&\u0010!R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0012\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b+\u0010#R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001eR\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001eR\u0011\u0010\u0015\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b.\u0010*R\u0011\u0010\u0016\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b/\u0010*R\u0011\u0010\u0017\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b0\u0010#R\u0011\u0010\u0018\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b1\u0010#R\u0011\u0010\u0019\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b2\u0010#R\u0011\u0010\u001a\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b3\u0010(R\u001c\u00104\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u001e\"\u0004\b6\u00107R\u001a\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0:X\u0082\u0004¢\u0006\u0002\n\u0000R-\u0010;\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030<0:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b=\u0010>¨\u0006t"}, d2 = {"Lcom/cms/ad/sdk/serviceconfig/AdServiceConfig;", "", "appId", "", "configVersion", "adChannelList", "", "Lcom/cms/ad/sdk/serviceconfig/AdChannel;", "failRetry", "", "reportConfig", "Lcom/cms/ad/sdk/serviceconfig/ReportConfig;", "subSlots", "Lcom/cms/ad/sdk/serviceconfig/SubSlot;", "pollingQuery", "", "pollingHeartbeat", "", "sdkInitStrategy", "subConfigVersion", "tid", "adCacheRefreshTime", "nativeSpreadTime", "fallbackChannel", "code", "adChannelInitTimeOut", "preloadSwitch", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ILcom/cms/ad/sdk/serviceconfig/ReportConfig;Ljava/util/List;ZJILjava/lang/String;Ljava/lang/String;JJIIIZ)V", "getAppId", "()Ljava/lang/String;", "getConfigVersion", "getAdChannelList", "()Ljava/util/List;", "getFailRetry", "()I", "getReportConfig", "()Lcom/cms/ad/sdk/serviceconfig/ReportConfig;", "getSubSlots", "getPollingQuery", "()Z", "getPollingHeartbeat", "()J", "getSdkInitStrategy", "getSubConfigVersion", "getTid", "getAdCacheRefreshTime", "getNativeSpreadTime", "getFallbackChannel", "getCode", "getAdChannelInitTimeOut", "getPreloadSwitch", "json", "getJson", "setJson", "(Ljava/lang/String;)V", "needUseThirdSdk", "subSlotPointMap", "", "sharedUnitSubSlots", "", "getSharedUnitSubSlots", "()Ljava/util/Map;", "sharedUnitSubSlots$delegate", "Lkotlin/Lazy;", "getSubSlot", "subSlotId", "getAllUnitConfigs", "Lcom/cms/ad/sdk/serviceconfig/UnitConfig;", "updateGamDeliveryCpmFrom", "", "newConfig", "updateGamDeliveryCpmFrom$cms_ad_sdk_release", "resolveCurrentGamUnitConfig", "cachedUnitConfig", "resolveCurrentGamUnitConfig$cms_ad_sdk_release", "getRequestableUnits", "subSlot", "getRequestableUnits$cms_ad_sdk_release", "hasMetaS2sUnit", "hasGamUnit", "hasMainAggregationUnit", "isS2sOnly", "getChannelName", "getMainAggregationChannel", "enabledChannelIds", "isMetaS2sChannelEnabled", "isGamChannelEnabled", "getAdChannel", "getChannelNameNoEnable", "getChannelNameEnable", "needRequestServer", "toString", "getConfigFailRetry", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "other", "hashCode", "Companion", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AdServiceConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private static volatile Boolean sessionPreloadSwitch;
    private final long adCacheRefreshTime;
    private final int adChannelInitTimeOut;

    @NotNull
    private final List<AdChannel> adChannelList;

    @NotNull
    private final String appId;
    private final int code;

    @NotNull
    private final String configVersion;
    private final int failRetry;
    private final int fallbackChannel;

    @Nullable
    private String json;
    private final long nativeSpreadTime;
    private final long pollingHeartbeat;
    private final boolean pollingQuery;
    private final boolean preloadSwitch;

    @NotNull
    private final ReportConfig reportConfig;
    private final int sdkInitStrategy;

    /* JADX INFO: renamed from: sharedUnitSubSlots$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy sharedUnitSubSlots;

    @NotNull
    private final String subConfigVersion;

    @NotNull
    private final Map<String, SubSlot> subSlotPointMap;

    @NotNull
    private final List<SubSlot> subSlots;

    @NotNull
    private final String tid;

    public AdServiceConfig(@NotNull String str, @NotNull String str2, @NotNull List<AdChannel> list, int i2, @NotNull ReportConfig reportConfig, @NotNull List<SubSlot> list2, boolean z, long j, int i3, @NotNull String str3, @NotNull String str4, long j2, long j3, int i4, int i5, int i6, boolean z2) {
        str.getClass();
        str2.getClass();
        list.getClass();
        reportConfig.getClass();
        list2.getClass();
        str3.getClass();
        str4.getClass();
        this.appId = str;
        this.configVersion = str2;
        this.adChannelList = list;
        this.failRetry = i2;
        this.reportConfig = reportConfig;
        this.subSlots = list2;
        this.pollingQuery = z;
        this.pollingHeartbeat = j;
        this.sdkInitStrategy = i3;
        this.subConfigVersion = str3;
        this.tid = str4;
        this.adCacheRefreshTime = j2;
        this.nativeSpreadTime = j3;
        this.fallbackChannel = i4;
        this.code = i5;
        this.adChannelInitTimeOut = i6;
        this.preloadSwitch = z2;
        List<SubSlot> list3 = list2;
        int iB = t76.b(dd1.o(list3, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB < 16 ? 16 : iB);
        for (Object obj : list3) {
            linkedHashMap.put(((SubSlot) obj).getSubSlotId(), obj);
        }
        this.subSlotPointMap = linkedHashMap;
        this.sharedUnitSubSlots = a.b(new db(this, 5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdServiceConfig copy$default(AdServiceConfig adServiceConfig, String str, String str2, List list, int i2, ReportConfig reportConfig, List list2, boolean z, long j, int i3, String str3, String str4, long j2, long j3, int i4, int i5, int i6, boolean z2, int i7, Object obj) {
        boolean z3;
        int i8;
        String str5 = (i7 & 1) != 0 ? adServiceConfig.appId : str;
        String str6 = (i7 & 2) != 0 ? adServiceConfig.configVersion : str2;
        List list3 = (i7 & 4) != 0 ? adServiceConfig.adChannelList : list;
        int i9 = (i7 & 8) != 0 ? adServiceConfig.failRetry : i2;
        ReportConfig reportConfig2 = (i7 & 16) != 0 ? adServiceConfig.reportConfig : reportConfig;
        List list4 = (i7 & 32) != 0 ? adServiceConfig.subSlots : list2;
        boolean z4 = (i7 & 64) != 0 ? adServiceConfig.pollingQuery : z;
        long j4 = (i7 & 128) != 0 ? adServiceConfig.pollingHeartbeat : j;
        int i10 = (i7 & 256) != 0 ? adServiceConfig.sdkInitStrategy : i3;
        String str7 = (i7 & 512) != 0 ? adServiceConfig.subConfigVersion : str3;
        String str8 = (i7 & 1024) != 0 ? adServiceConfig.tid : str4;
        long j5 = (i7 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? adServiceConfig.adCacheRefreshTime : j2;
        String str9 = str5;
        String str10 = str6;
        long j6 = (i7 & 4096) != 0 ? adServiceConfig.nativeSpreadTime : j3;
        int i11 = (i7 & 8192) != 0 ? adServiceConfig.fallbackChannel : i4;
        int i12 = (i7 & 16384) != 0 ? adServiceConfig.code : i5;
        int i13 = (i7 & 32768) != 0 ? adServiceConfig.adChannelInitTimeOut : i6;
        if ((i7 & 65536) != 0) {
            i8 = i13;
            z3 = adServiceConfig.preloadSwitch;
        } else {
            z3 = z2;
            i8 = i13;
        }
        return adServiceConfig.copy(str9, str10, list3, i9, reportConfig2, list4, z4, j4, i10, str7, str8, j5, j6, i11, i12, i8, z3);
    }

    private final Map<String, Set<String>> getSharedUnitSubSlots() {
        return (Map) this.sharedUnitSubSlots.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map sharedUnitSubSlots_delegate$lambda$0(AdServiceConfig adServiceConfig) {
        return AdUnitLoadPolicy.INSTANCE.buildSharedIndex(adServiceConfig.subSlots);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSubConfigVersion() {
        return this.subConfigVersion;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getTid() {
        return this.tid;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final long getAdCacheRefreshTime() {
        return this.adCacheRefreshTime;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final long getNativeSpreadTime() {
        return this.nativeSpreadTime;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getFallbackChannel() {
        return this.fallbackChannel;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getAdChannelInitTimeOut() {
        return this.adChannelInitTimeOut;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getPreloadSwitch() {
        return this.preloadSwitch;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConfigVersion() {
        return this.configVersion;
    }

    @NotNull
    public final List<AdChannel> component3() {
        return this.adChannelList;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getFailRetry() {
        return this.failRetry;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ReportConfig getReportConfig() {
        return this.reportConfig;
    }

    @NotNull
    public final List<SubSlot> component6() {
        return this.subSlots;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getPollingQuery() {
        return this.pollingQuery;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getPollingHeartbeat() {
        return this.pollingHeartbeat;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getSdkInitStrategy() {
        return this.sdkInitStrategy;
    }

    @NotNull
    public final AdServiceConfig copy(@NotNull String appId, @NotNull String configVersion, @NotNull List<AdChannel> adChannelList, int failRetry, @NotNull ReportConfig reportConfig, @NotNull List<SubSlot> subSlots, boolean pollingQuery, long pollingHeartbeat, int sdkInitStrategy, @NotNull String subConfigVersion, @NotNull String tid, long adCacheRefreshTime, long nativeSpreadTime, int fallbackChannel, int code, int adChannelInitTimeOut, boolean preloadSwitch) {
        appId.getClass();
        configVersion.getClass();
        adChannelList.getClass();
        reportConfig.getClass();
        subSlots.getClass();
        subConfigVersion.getClass();
        tid.getClass();
        return new AdServiceConfig(appId, configVersion, adChannelList, failRetry, reportConfig, subSlots, pollingQuery, pollingHeartbeat, sdkInitStrategy, subConfigVersion, tid, adCacheRefreshTime, nativeSpreadTime, fallbackChannel, code, adChannelInitTimeOut, preloadSwitch);
    }

    @NotNull
    public final Set<String> enabledChannelIds() {
        List<AdChannel> list = this.adChannelList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((AdChannel) obj).getEnable()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            arrayList2.add(((AdChannel) obj2).getChannelId());
        }
        return CollectionsKt.t0(arrayList2);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdServiceConfig)) {
            return false;
        }
        AdServiceConfig adServiceConfig = (AdServiceConfig) other;
        return Intrinsics.b(this.appId, adServiceConfig.appId) && Intrinsics.b(this.configVersion, adServiceConfig.configVersion) && Intrinsics.b(this.adChannelList, adServiceConfig.adChannelList) && this.failRetry == adServiceConfig.failRetry && Intrinsics.b(this.reportConfig, adServiceConfig.reportConfig) && Intrinsics.b(this.subSlots, adServiceConfig.subSlots) && this.pollingQuery == adServiceConfig.pollingQuery && this.pollingHeartbeat == adServiceConfig.pollingHeartbeat && this.sdkInitStrategy == adServiceConfig.sdkInitStrategy && Intrinsics.b(this.subConfigVersion, adServiceConfig.subConfigVersion) && Intrinsics.b(this.tid, adServiceConfig.tid) && this.adCacheRefreshTime == adServiceConfig.adCacheRefreshTime && this.nativeSpreadTime == adServiceConfig.nativeSpreadTime && this.fallbackChannel == adServiceConfig.fallbackChannel && this.code == adServiceConfig.code && this.adChannelInitTimeOut == adServiceConfig.adChannelInitTimeOut && this.preloadSwitch == adServiceConfig.preloadSwitch;
    }

    public final long getAdCacheRefreshTime() {
        return this.adCacheRefreshTime;
    }

    @Nullable
    public final AdChannel getAdChannel() {
        return getMainAggregationChannel();
    }

    public final int getAdChannelInitTimeOut() {
        return this.adChannelInitTimeOut;
    }

    @NotNull
    public final List<AdChannel> getAdChannelList() {
        return this.adChannelList;
    }

    @NotNull
    public final List<UnitConfig> getAllUnitConfigs() {
        List<SubSlot> list = this.subSlots;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            hd1.s(((SubSlot) it.next()).getAdUnitList(), arrayList);
        }
        return arrayList;
    }

    @NotNull
    public final String getAppId() {
        return this.appId;
    }

    @Nullable
    public final String getChannelName() {
        AdChannel mainAggregationChannel = getMainAggregationChannel();
        if (mainAggregationChannel != null && hasMainAggregationUnit()) {
            return mainAggregationChannel.getChannel();
        }
        if (hasGamUnit()) {
            return Const.ADMOB_GAM;
        }
        if (isMetaS2sChannelEnabled()) {
            return Const.META_S2S;
        }
        return null;
    }

    @NotNull
    public final String getChannelNameEnable() {
        List<AdChannel> list = this.adChannelList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((AdChannel) obj).getEnable()) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        String string = "";
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            StringBuilder sbN = js1.n(string);
            sbN.append(((AdChannel) obj2).getChannel());
            sbN.append((char) 12289);
            string = sbN.toString();
        }
        return string.length() > 0 ? jl5.d(1, 0, string) : string;
    }

    @NotNull
    public final String getChannelNameNoEnable() {
        List<AdChannel> list = this.adChannelList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((AdChannel) obj).getEnable()) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        String string = "";
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            StringBuilder sbN = js1.n(string);
            sbN.append(((AdChannel) obj2).getChannel());
            sbN.append((char) 12289);
            string = sbN.toString();
        }
        return string.length() > 0 ? jl5.d(1, 0, string) : string;
    }

    public final int getCode() {
        return this.code;
    }

    public final int getConfigFailRetry() {
        int i2 = this.failRetry;
        if (i2 == 1 || i2 == 2) {
            return i2;
        }
        return 3;
    }

    @NotNull
    public final String getConfigVersion() {
        return this.configVersion;
    }

    public final int getFailRetry() {
        return this.failRetry;
    }

    public final int getFallbackChannel() {
        return this.fallbackChannel;
    }

    @Nullable
    public final String getJson() {
        return this.json;
    }

    @Nullable
    public final AdChannel getMainAggregationChannel() {
        Object next;
        Iterator<T> it = this.adChannelList.iterator();
        while (it.hasNext()) {
            next = it.next();
            AdChannel adChannel = (AdChannel) next;
            if (adChannel.getEnable() && (Intrinsics.b(adChannel.getChannel(), Const.ChannelType.ADMOB.getValue()) || Intrinsics.b(adChannel.getChannel(), Const.ChannelType.MAX.getValue()))) {
                return (AdChannel) next;
            }
        }
        next = null;
        return (AdChannel) next;
    }

    public final long getNativeSpreadTime() {
        return this.nativeSpreadTime;
    }

    public final long getPollingHeartbeat() {
        return this.pollingHeartbeat;
    }

    public final boolean getPollingQuery() {
        return this.pollingQuery;
    }

    public final boolean getPreloadSwitch() {
        return this.preloadSwitch;
    }

    @NotNull
    public final ReportConfig getReportConfig() {
        return this.reportConfig;
    }

    @NotNull
    public final List<UnitConfig> getRequestableUnits$cms_ad_sdk_release(@NotNull SubSlot subSlot) {
        subSlot.getClass();
        return AdUnitLoadPolicy.INSTANCE.getRequestableUnits(subSlot, getSharedUnitSubSlots());
    }

    public final int getSdkInitStrategy() {
        return this.sdkInitStrategy;
    }

    @NotNull
    public final String getSubConfigVersion() {
        return this.subConfigVersion;
    }

    @Nullable
    public final SubSlot getSubSlot(@NotNull String subSlotId) {
        subSlotId.getClass();
        return this.subSlotPointMap.get(subSlotId);
    }

    @NotNull
    public final List<SubSlot> getSubSlots() {
        return this.subSlots;
    }

    @NotNull
    public final String getTid() {
        return this.tid;
    }

    public final boolean hasGamUnit() {
        List<UnitConfig> allUnitConfigs = getAllUnitConfigs();
        if ((allUnitConfigs instanceof Collection) && allUnitConfigs.isEmpty()) {
            return false;
        }
        Iterator<T> it = allUnitConfigs.iterator();
        while (it.hasNext()) {
            if (((UnitConfig) it.next()).isGamDirect()) {
                return true;
            }
        }
        return false;
    }

    public final boolean hasMainAggregationUnit() {
        String channelId;
        AdChannel adChannel = getAdChannel();
        if (adChannel != null && (channelId = adChannel.getChannelId()) != null) {
            List<UnitConfig> allUnitConfigs = getAllUnitConfigs();
            if ((allUnitConfigs instanceof Collection) && allUnitConfigs.isEmpty()) {
                return false;
            }
            Iterator<T> it = allUnitConfigs.iterator();
            while (it.hasNext()) {
                if (Intrinsics.b(((UnitConfig) it.next()).getUnitChannel(), channelId)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean hasMetaS2sUnit() {
        List<UnitConfig> allUnitConfigs = getAllUnitConfigs();
        if ((allUnitConfigs instanceof Collection) && allUnitConfigs.isEmpty()) {
            return false;
        }
        Iterator<T> it = allUnitConfigs.iterator();
        while (it.hasNext()) {
            if (((UnitConfig) it.next()).isMetaS2s()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Boolean.hashCode(this.preloadSwitch) + ij6.d(this.adChannelInitTimeOut, ij6.d(this.code, ij6.d(this.fallbackChannel, y02.c(y02.c(y02.d(y02.d(ij6.d(this.sdkInitStrategy, y02.c(qub.a(dv9.a((this.reportConfig.hashCode() + ij6.d(this.failRetry, dv9.a(y02.d(this.appId.hashCode() * 31, 31, this.configVersion), 31, this.adChannelList), 31)) * 31, 31, this.subSlots), 31, this.pollingQuery), 31, this.pollingHeartbeat), 31), 31, this.subConfigVersion), 31, this.tid), 31, this.adCacheRefreshTime), 31, this.nativeSpreadTime), 31), 31), 31);
    }

    public final boolean isGamChannelEnabled() {
        return ChannelPolicy.INSTANCE.isGamEnabled(this.adChannelList);
    }

    public final boolean isMetaS2sChannelEnabled() {
        return AdServiceConfigKt.isMetaChannelEnabled(this.adChannelList);
    }

    public final boolean isS2sOnly() {
        List<UnitConfig> allUnitConfigs = getAllUnitConfigs();
        if (allUnitConfigs.isEmpty()) {
            return false;
        }
        List<UnitConfig> list = allUnitConfigs;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((UnitConfig) it.next()).isMetaS2s()) {
                return false;
            }
        }
        return true;
    }

    public final boolean needRequestServer() {
        return this.sdkInitStrategy == 2;
    }

    public final boolean needUseThirdSdk() {
        return this.code == 2003;
    }

    @NotNull
    public final UnitConfig resolveCurrentGamUnitConfig$cms_ad_sdk_release(@NotNull String subSlotId, @NotNull UnitConfig cachedUnitConfig) {
        SubSlot subSlot;
        List<UnitConfig> adUnitList;
        Object next;
        subSlotId.getClass();
        cachedUnitConfig.getClass();
        if (cachedUnitConfig.isGamDirect() && (subSlot = getSubSlot(subSlotId)) != null && (adUnitList = subSlot.getAdUnitList()) != null) {
            Iterator<T> it = adUnitList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                UnitConfig unitConfig = (UnitConfig) next;
                if (Intrinsics.b(unitConfig.getAdUnitId(), cachedUnitConfig.getAdUnitId()) && unitConfig.isGamDirect()) {
                    break;
                }
            }
            UnitConfig unitConfig2 = (UnitConfig) next;
            if (unitConfig2 != null) {
                return unitConfig2;
            }
        }
        return cachedUnitConfig;
    }

    public final void setJson(@Nullable String str) {
        this.json = str;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("(appId='");
        sb.append(this.appId);
        sb.append("', configVersion='");
        sb.append(this.configVersion);
        sb.append("', adChannelList=");
        sb.append(this.adChannelList);
        sb.append(", failRetry=");
        sb.append(this.failRetry);
        sb.append(", reportConfig=");
        sb.append(this.reportConfig);
        sb.append(", subSlots=");
        sb.append(this.subSlots);
        sb.append(", pollingQuery=");
        sb.append(this.pollingQuery);
        sb.append(", pollingHeartbeat=");
        sb.append(this.pollingHeartbeat);
        sb.append(", sdkInitStrategy=");
        sb.append(this.sdkInitStrategy);
        sb.append(", subConfigVersion='");
        sb.append(this.subConfigVersion);
        sb.append("', tid='");
        sb.append(this.tid);
        sb.append("', adCacheRefreshTime=");
        sb.append(this.adCacheRefreshTime);
        sb.append(", nativeSpreadTime=");
        sb.append(this.nativeSpreadTime);
        sb.append(", json=");
        sb.append(this.json);
        sb.append(", subSlotPointMap=");
        return jl5.l(sb, this.subSlotPointMap, ')');
    }

    public final void updateGamDeliveryCpmFrom$cms_ad_sdk_release(@NotNull AdServiceConfig newConfig) {
        newConfig.getClass();
        for (SubSlot subSlot : this.subSlots) {
            subSlot.updateGamDeliveryCpmFrom$cms_ad_sdk_release(newConfig.getSubSlot(subSlot.getSubSlotId()));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u000bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\bJ\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0002J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0002R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u0013"}, d2 = {"Lcom/cms/ad/sdk/serviceconfig/AdServiceConfig$Companion;", "", "<init>", "()V", "sessionPreloadSwitch", "", "Ljava/lang/Boolean;", "disableChannelsNotIn", "", "json", "allowedIds", "", "fromJson", "Lcom/cms/ad/sdk/serviceconfig/AdServiceConfig;", "parseForwardInfo", "Lorg/json/JSONObject;", "value", "getSessionPreloadSwitch", "parsedValue", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean fromJson$lambda$2$0(boolean z, boolean z2, UnitConfig unitConfig) {
            unitConfig.getClass();
            return !ChannelPolicy.INSTANCE.keepUnit(unitConfig.getUnitChannel(), z, z2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean fromJson$lambda$3(SubSlot subSlot) {
            subSlot.getClass();
            return subSlot.getAdUnitList().isEmpty();
        }

        private final boolean getSessionPreloadSwitch(boolean parsedValue) {
            Boolean bool = AdServiceConfig.sessionPreloadSwitch;
            if (bool != null) {
                return bool.booleanValue();
            }
            synchronized (this) {
                try {
                    Boolean bool2 = AdServiceConfig.sessionPreloadSwitch;
                    if (bool2 != null) {
                        parsedValue = bool2.booleanValue();
                    } else {
                        AdServiceConfig.sessionPreloadSwitch = Boolean.valueOf(parsedValue);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return parsedValue;
        }

        private final JSONObject parseForwardInfo(Object value) {
            try {
                if (value instanceof JSONObject) {
                    return (JSONObject) value;
                }
                if (value instanceof String) {
                    if (StringsKt.V((String) value)) {
                        value = null;
                    }
                    String str = (String) value;
                    if (str != null) {
                        return new JSONObject(str);
                    }
                }
                return null;
            } catch (Exception unused) {
            }
        }

        @NotNull
        public final String disableChannelsNotIn(@NotNull String json, @NotNull Set<String> allowedIds) {
            json.getClass();
            allowedIds.getClass();
            try {
                JSONObject jSONObject = new JSONObject(json);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ad_channels");
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optInt("enable") == 1 && !allowedIds.contains(jSONObjectOptJSONObject.optString("channel_id"))) {
                            jSONObjectOptJSONObject.put("enable", 0);
                        }
                    }
                    String string = jSONObject.toString();
                    string.getClass();
                    return string;
                }
            } catch (Exception unused) {
            }
            return json;
        }

        /* JADX WARN: Code duplicated, block: B:65:0x01ce  */
        @Nullable
        public final AdServiceConfig fromJson(@NotNull String json) {
            boolean z;
            int i2;
            boolean z2;
            String channel;
            String channelId;
            UnitConfig unitConfigCreateFastAdUnit;
            json.getClass();
            if (json.length() == 0) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(json);
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ad_channels");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                int length = jSONArrayOptJSONArray.length();
                for (int i3 = 0; i3 < length; i3++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                    if (jSONObjectOptJSONObject != null) {
                        arrayList.add(AdChannel.INSTANCE.fromJson(jSONObjectOptJSONObject));
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("slot_list");
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                int length2 = jSONArrayOptJSONArray2.length();
                for (int i4 = 0; i4 < length2; i4++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i4);
                    if (jSONObjectOptJSONObject2 != null) {
                        String strOptString = jSONObjectOptJSONObject2.optString("slot_name");
                        String strOptString2 = jSONObjectOptJSONObject2.optString("slot_id");
                        JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject2.optJSONArray("sub_slot_list");
                        if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                            int length3 = jSONArrayOptJSONArray3.length();
                            for (int i5 = 0; i5 < length3; i5++) {
                                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray3.optJSONObject(i5);
                                if (jSONObjectOptJSONObject3 != null) {
                                    SubSlot.Companion companion = SubSlot.INSTANCE;
                                    strOptString.getClass();
                                    strOptString2.getClass();
                                    SubSlot subSlotFromJson = companion.fromJson(strOptString, strOptString2, jSONObjectOptJSONObject3);
                                    if (subSlotFromJson != null) {
                                        arrayList2.add(subSlotFromJson);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList2.get(i6);
                i6++;
                hd1.s(((SubSlot) obj).getAdUnitList(), arrayList3);
            }
            ArrayList arrayList4 = new ArrayList(dd1.o(arrayList3, 10));
            int size2 = arrayList3.size();
            int i7 = 0;
            while (i7 < size2) {
                Object obj2 = arrayList3.get(i7);
                i7++;
                arrayList4.add(((UnitConfig) obj2).getUnitChannel());
            }
            final boolean zIsGamAllowed = ChannelPolicy.INSTANCE.isGamAllowed(arrayList, CollectionsKt.t0(arrayList4));
            final boolean zIsMetaChannelEnabled = AdServiceConfigKt.isMetaChannelEnabled(arrayList);
            int size3 = arrayList2.size();
            int i8 = 0;
            while (i8 < size3) {
                Object obj3 = arrayList2.get(i8);
                i8++;
                hd1.w(new Function1() { // from class: me
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        return Boolean.valueOf(AdServiceConfig.Companion.fromJson$lambda$2$0(zIsGamAllowed, zIsMetaChannelEnabled, (UnitConfig) obj4));
                    }
                }, ((SubSlot) obj3).getAdUnitList());
            }
            hd1.w(new cb(5), arrayList2);
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("config");
            JSONObject forwardInfo = parseForwardInfo(jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.opt("forward_info") : null);
            String strOptString3 = jSONObject.optString(MBridgeConstans.APP_ID);
            strOptString3.getClass();
            String strOptString4 = jSONObject.optString("config_version");
            strOptString4.getClass();
            int iOptInt = jSONObject.optInt("fail_retry", 3);
            ReportConfig.Companion companion2 = ReportConfig.INSTANCE;
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("report_config");
            if (jSONObjectOptJSONObject5 == null) {
                jSONObjectOptJSONObject5 = new JSONObject();
            }
            ReportConfig reportConfigFromJson = companion2.fromJson(jSONObjectOptJSONObject5);
            if (jSONObject.optInt("polling_query") == 1) {
                i2 = iOptInt;
                z = true;
            } else {
                z = false;
                i2 = iOptInt;
            }
            long jOptLong = jSONObject.optLong("polling_heartbeat");
            int iOptInt2 = jSONObject.optInt("sdk_init_type");
            String strOptString5 = jSONObject.optString("sub_config_version");
            strOptString5.getClass();
            String strOptString6 = jSONObject.optString("tid");
            strOptString6.getClass();
            long jOptLong2 = jSONObject.optLong("ad_cache_refresh_time", 120000L);
            long jOptLong3 = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optLong("native_spread_time", jSONObject.optLong("native_spread_time", 0L)) : jSONObject.optLong("native_spread_time", 0L);
            int iOptInt3 = jSONObject.optInt("fallback_channel");
            int iOptInt4 = jSONObject.optInt("code");
            long j = jOptLong3;
            int iOptInt5 = jSONObject.optInt("ad_channel_init_time_out", 3);
            if (forwardInfo != null) {
                z2 = forwardInfo.optInt("preload_switch") == 1;
            }
            AdServiceConfig adServiceConfig = new AdServiceConfig(strOptString3, strOptString4, arrayList, i2, reportConfigFromJson, arrayList2, z, jOptLong, iOptInt2, strOptString5, strOptString6, jOptLong2, j, iOptInt3, iOptInt4, iOptInt5, getSessionPreloadSwitch(z2));
            adServiceConfig.setJson(json);
            AdChannel adChannel = adServiceConfig.getAdChannel();
            if (adChannel == null || (channel = adChannel.getChannel()) == null) {
                channel = "";
            }
            if (channel.equals(Const.ChannelType.ADMOB.getValue())) {
                CmsSdkConfig cmsSdkConfig = AdSdkCore.INSTANCE.getCmsSdkConfig();
                AdmobRewardAdFastUnit admobRewardAdFastUnit = cmsSdkConfig != null ? cmsSdkConfig.getAdmobRewardAdFastUnit() : null;
                if (admobRewardAdFastUnit != null ? admobRewardAdFastUnit.canUse() : false) {
                    for (SubSlot subSlot : adServiceConfig.getSubSlots()) {
                        if (subSlot.getAdType() == Const.AdType.REWARD) {
                            ArrayList arrayList5 = new ArrayList();
                            List<UnitConfig> adUnitList = subSlot.getAdUnitList();
                            ArrayList arrayList6 = new ArrayList();
                            for (Object obj4 : adUnitList) {
                                if (Intrinsics.b(((UnitConfig) obj4).getAdUnitId(), admobRewardAdFastUnit.getUnitId())) {
                                    arrayList6.add(obj4);
                                }
                            }
                            if (arrayList6.isEmpty()) {
                                Logger.Companion companion3 = Logger.INSTANCE;
                                if (AdSdkCoreKt.getDebugLog()) {
                                    dv9.w(new StringBuilder(" thread: "), " admob激励视频 创建快速加载广告单元 ", "CmsAdSdk_cms");
                                }
                                UnitConfig.Companion companion4 = UnitConfig.INSTANCE;
                                String unitId = admobRewardAdFastUnit.getUnitId();
                                AdChannel adChannel2 = adServiceConfig.getAdChannel();
                                if (adChannel2 == null || (channelId = adChannel2.getChannelId()) == null) {
                                    channelId = "";
                                }
                                unitConfigCreateFastAdUnit = companion4.createFastAdUnit(unitId, channelId);
                                arrayList5.add(unitConfigCreateFastAdUnit);
                            } else {
                                unitConfigCreateFastAdUnit = (UnitConfig) arrayList6.get(0);
                                Logger.Companion companion5 = Logger.INSTANCE;
                                if (AdSdkCoreKt.getDebugLog()) {
                                    dv9.w(new StringBuilder(" thread: "), " admob激励视频 更新快速加载广告单元", "CmsAdSdk_cms");
                                }
                            }
                            if (AdSdkCoreKt.getDebugLog()) {
                                StringBuilder sb = new StringBuilder(" thread: ");
                                StringBuilder sbK = yz0.k(' ', "admob激励视频 初始化快速加载广告单元  子展示位 ", sb);
                                sbK.append(subSlot.getSubSlotId());
                                sbK.append("  adUnit.adUnitId=");
                                sbK.append(unitConfigCreateFastAdUnit.getAdUnitId());
                                sbK.append(' ');
                                sb.append(sbK.toString());
                                Log.i("CmsAdSdk_cms", sb.toString());
                            }
                            UnitConfig.INSTANCE.initFastAdUnit(unitConfigCreateFastAdUnit, admobRewardAdFastUnit);
                            if (!arrayList5.isEmpty()) {
                                subSlot.getAdUnitList().addAll(arrayList5);
                            }
                        }
                    }
                } else {
                    Logger.Companion companion6 = Logger.INSTANCE;
                    if (AdSdkCoreKt.getDebugLog()) {
                        dv9.w(new StringBuilder(" thread: "), " admob激励视频 初始化快速加载广告单元 没有配置", "CmsAdSdk_cms");
                    }
                }
            }
            return adServiceConfig;
        }

        private Companion() {
        }
    }

    public /* synthetic */ AdServiceConfig(String str, String str2, List list, int i2, ReportConfig reportConfig, List list2, boolean z, long j, int i3, String str3, String str4, long j2, long j3, int i4, int i5, int i6, boolean z2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, list, i2, reportConfig, list2, z, j, i3, str3, str4, j2, j3, i4, i5, i6, (i7 & 65536) != 0 ? false : z2);
    }
}
