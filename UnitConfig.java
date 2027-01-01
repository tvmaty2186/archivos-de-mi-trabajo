package com.cms.ad.sdk.serviceconfig;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.cms.ad.sdk.api.AdmobRewardAdFastUnit;
import com.cms.ad.sdk.api.CmsSdkConfig;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.UserInfo;
import com.cms.ad.sdk.cache.AdUnitCacheManager;
import com.cms.ad.sdk.core.AdSdkCore;
import com.cms.ad.sdk.report.ReportManager;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.dv9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\"\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b \b\u0086\b\u0018\u0000 g2\u00020\u0001:\u0001gB\u0099\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ\u0006\u0010A\u001a\u000206J\u0006\u0010B\u001a\u000206J\u000e\u0010C\u001a\u00020\u00152\u0006\u0010D\u001a\u00020\u0015J\r\u0010E\u001a\u00020\u0015H\u0000¢\u0006\u0002\bFJ\u0015\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020\u0015H\u0000¢\u0006\u0002\bJJ\u0006\u0010K\u001a\u00020\u0005J\r\u0010L\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010MJ\r\u0010N\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010MJ\u0006\u0010O\u001a\u000206J\u0006\u0010P\u001a\u000206J\u0006\u0010Q\u001a\u000206J\u0014\u0010R\u001a\u0002062\b\u0010S\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010T\u001a\u00020\u0003H\u0096\u0080\u0004J\n\u0010U\u001a\u00020\u0005H\u0096\u0080\u0004J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\t\u0010W\u001a\u00020\u0005HÆ\u0003J\t\u0010X\u001a\u00020\u0003HÆ\u0003J\t\u0010Y\u001a\u00020\u0005HÆ\u0003J\t\u0010Z\u001a\u00020\tHÆ\u0003J\t\u0010[\u001a\u00020\u0003HÆ\u0003J\t\u0010\\\u001a\u00020\fHÆ\u0003J\t\u0010]\u001a\u00020\u0005HÆ\u0003J\t\u0010^\u001a\u00020\u0005HÆ\u0003J\t\u0010_\u001a\u00020\u0005HÆ\u0003J\t\u0010`\u001a\u00020\u0005HÆ\u0003J\t\u0010a\u001a\u00020\u0005HÆ\u0003J\u000f\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013HÆ\u0003J\t\u0010c\u001a\u00020\u0015HÆ\u0003J\u000f\u0010d\u001a\b\u0012\u0004\u0012\u00020\f0\u0017HÆ\u0003J\t\u0010e\u001a\u00020\u0015HÆ\u0003Jµ\u0001\u0010f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0015HÆ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001eR\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001eR\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001eR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u0017¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\u0018\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b3\u00100R\u000e\u00104\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00105\u001a\u000206X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00107\"\u0004\b8\u00109R\u001a\u0010:\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u001e\"\u0004\b<\u0010=R\u001a\u0010>\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u001e\"\u0004\b@\u0010=¨\u0006h"}, d2 = {"Lcom/cms/ad/sdk/serviceconfig/UnitConfig;", "", "id", "", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "", TJAdUnitConstants.String.WEIGHT, "unitChannel", "cacheType", "Lcom/cms/ad/sdk/api/Const$CacheType;", "cacheNumber", "expiredTime", "", "unitCrowId", "unitTestId", "unitTestCrowId", "unitTestGroupId", "strategy", "useTypeList", "", "priceCoefficient", "", "bookPackageIds", "", "deliveryCpm", "<init>", "(ILjava/lang/String;ILjava/lang/String;Lcom/cms/ad/sdk/api/Const$CacheType;IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;DLjava/util/Set;D)V", "getId", "()I", "getAdUnitId", "()Ljava/lang/String;", "getWeight", "getUnitChannel", "getCacheType", "()Lcom/cms/ad/sdk/api/Const$CacheType;", "setCacheType", "(Lcom/cms/ad/sdk/api/Const$CacheType;)V", "getCacheNumber", "getExpiredTime", "()J", "getUnitCrowId", "getUnitTestId", "getUnitTestCrowId", "getUnitTestGroupId", "getStrategy", "getUseTypeList", "()Ljava/util/List;", "getPriceCoefficient", "()D", "getBookPackageIds", "()Ljava/util/Set;", "getDeliveryCpm", "runtimeDeliveryCpm", "isAdLoadFastAdUnit", "", "()Z", "setAdLoadFastAdUnit", "(Z)V", "adLoadFastKey", "getAdLoadFastKey", "setAdLoadFastKey", "(Ljava/lang/String;)V", "adLoadFastValue", "getAdLoadFastValue", "setAdLoadFastValue", "isMetaS2s", "isGamDirect", "resolveComparePrice", "sdkPrice", "getEffectiveDeliveryCpm", "getEffectiveDeliveryCpm$cms_ad_sdk_release", "updateRuntimeDeliveryCpm", "", "newDeliveryCpm", "updateRuntimeDeliveryCpm$cms_ad_sdk_release", "getChannelName", "getS2sBidFloor", "()Ljava/lang/Double;", "getComparePriceCoefficient", "canFastLoad", "isPreload", "canUseUnit", "equals", "other", "hashCode", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "Companion", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UnitConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private String adLoadFastKey;

    @NotNull
    private String adLoadFastValue;

    @NotNull
    private final String adUnitId;

    @NotNull
    private final Set<Long> bookPackageIds;
    private final int cacheNumber;

    @NotNull
    private Const.CacheType cacheType;
    private final double deliveryCpm;
    private final long expiredTime;
    private final int id;
    private boolean isAdLoadFastAdUnit;
    private final double priceCoefficient;
    private volatile double runtimeDeliveryCpm;

    @NotNull
    private final String strategy;

    @NotNull
    private final String unitChannel;

    @NotNull
    private final String unitCrowId;

    @NotNull
    private final String unitTestCrowId;

    @NotNull
    private final String unitTestGroupId;

    @NotNull
    private final String unitTestId;

    @NotNull
    private final List<Integer> useTypeList;
    private final int weight;

    public UnitConfig(int i2, @NotNull String str, int i3, @NotNull String str2, @NotNull Const.CacheType cacheType, int i4, long j, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull List<Integer> list, double d, @NotNull Set<Long> set, double d2) {
        str.getClass();
        str2.getClass();
        cacheType.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        list.getClass();
        set.getClass();
        this.id = i2;
        this.adUnitId = str;
        this.weight = i3;
        this.unitChannel = str2;
        this.cacheType = cacheType;
        this.cacheNumber = i4;
        this.expiredTime = j;
        this.unitCrowId = str3;
        this.unitTestId = str4;
        this.unitTestCrowId = str5;
        this.unitTestGroupId = str6;
        this.strategy = str7;
        this.useTypeList = list;
        this.priceCoefficient = d;
        this.bookPackageIds = set;
        this.deliveryCpm = d2;
        this.runtimeDeliveryCpm = d2;
        this.adLoadFastKey = "";
        this.adLoadFastValue = "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UnitConfig copy$default(UnitConfig unitConfig, int i2, String str, int i3, String str2, Const.CacheType cacheType, int i4, long j, String str3, String str4, String str5, String str6, String str7, List list, double d, Set set, double d2, int i5, Object obj) {
        double d3;
        Set set2;
        int i6 = (i5 & 1) != 0 ? unitConfig.id : i2;
        String str8 = (i5 & 2) != 0 ? unitConfig.adUnitId : str;
        int i7 = (i5 & 4) != 0 ? unitConfig.weight : i3;
        String str9 = (i5 & 8) != 0 ? unitConfig.unitChannel : str2;
        Const.CacheType cacheType2 = (i5 & 16) != 0 ? unitConfig.cacheType : cacheType;
        int i8 = (i5 & 32) != 0 ? unitConfig.cacheNumber : i4;
        long j2 = (i5 & 64) != 0 ? unitConfig.expiredTime : j;
        String str10 = (i5 & 128) != 0 ? unitConfig.unitCrowId : str3;
        String str11 = (i5 & 256) != 0 ? unitConfig.unitTestId : str4;
        String str12 = (i5 & 512) != 0 ? unitConfig.unitTestCrowId : str5;
        String str13 = (i5 & 1024) != 0 ? unitConfig.unitTestGroupId : str6;
        String str14 = (i5 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? unitConfig.strategy : str7;
        List list2 = (i5 & 4096) != 0 ? unitConfig.useTypeList : list;
        int i9 = i6;
        String str15 = str8;
        double d4 = (i5 & 8192) != 0 ? unitConfig.priceCoefficient : d;
        Set set3 = (i5 & 16384) != 0 ? unitConfig.bookPackageIds : set;
        if ((i5 & 32768) != 0) {
            set2 = set3;
            d3 = unitConfig.deliveryCpm;
        } else {
            d3 = d2;
            set2 = set3;
        }
        return unitConfig.copy(i9, str15, i7, str9, cacheType2, i8, j2, str10, str11, str12, str13, str14, list2, d4, set2, d3);
    }

    public final boolean canFastLoad() {
        if (!this.isAdLoadFastAdUnit) {
            return false;
        }
        AdUnitCacheManager adUnitCacheManager = AdUnitCacheManager.INSTANCE;
        return !adUnitCacheManager.isFastAdUnitLoad() && !adUnitCacheManager.isFastAdUnitShow() && this.adLoadFastKey.length() > 0 && this.adLoadFastValue.length() > 0;
    }

    public final boolean canUseUnit() {
        UserInfo userInfo;
        Const.UserType userType;
        List<Integer> list = this.useTypeList;
        CmsSdkConfig cmsSdkConfig = AdSdkCore.INSTANCE.getCmsSdkConfig();
        return list.contains(Integer.valueOf((cmsSdkConfig == null || (userInfo = cmsSdkConfig.getUserInfo()) == null || (userType = userInfo.getUserType()) == null) ? 0 : userType.getValue()));
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getUnitTestCrowId() {
        return this.unitTestCrowId;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getUnitTestGroupId() {
        return this.unitTestGroupId;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getStrategy() {
        return this.strategy;
    }

    @NotNull
    public final List<Integer> component13() {
        return this.useTypeList;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final double getPriceCoefficient() {
        return this.priceCoefficient;
    }

    @NotNull
    public final Set<Long> component15() {
        return this.bookPackageIds;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final double getDeliveryCpm() {
        return this.deliveryCpm;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getWeight() {
        return this.weight;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUnitChannel() {
        return this.unitChannel;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Const.CacheType getCacheType() {
        return this.cacheType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getCacheNumber() {
        return this.cacheNumber;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getExpiredTime() {
        return this.expiredTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getUnitCrowId() {
        return this.unitCrowId;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getUnitTestId() {
        return this.unitTestId;
    }

    @NotNull
    public final UnitConfig copy(int id, @NotNull String adUnitId, int weight, @NotNull String unitChannel, @NotNull Const.CacheType cacheType, int cacheNumber, long expiredTime, @NotNull String unitCrowId, @NotNull String unitTestId, @NotNull String unitTestCrowId, @NotNull String unitTestGroupId, @NotNull String strategy, @NotNull List<Integer> useTypeList, double priceCoefficient, @NotNull Set<Long> bookPackageIds, double deliveryCpm) {
        adUnitId.getClass();
        unitChannel.getClass();
        cacheType.getClass();
        unitCrowId.getClass();
        unitTestId.getClass();
        unitTestCrowId.getClass();
        unitTestGroupId.getClass();
        strategy.getClass();
        useTypeList.getClass();
        bookPackageIds.getClass();
        return new UnitConfig(id, adUnitId, weight, unitChannel, cacheType, cacheNumber, expiredTime, unitCrowId, unitTestId, unitTestCrowId, unitTestGroupId, strategy, useTypeList, priceCoefficient, bookPackageIds, deliveryCpm);
    }

    public boolean equals(@Nullable Object other) {
        return (other instanceof UnitConfig) && Intrinsics.b(this.adUnitId, ((UnitConfig) other).adUnitId);
    }

    @NotNull
    public final String getAdLoadFastKey() {
        return this.adLoadFastKey;
    }

    @NotNull
    public final String getAdLoadFastValue() {
        return this.adLoadFastValue;
    }

    @NotNull
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    @NotNull
    public final Set<Long> getBookPackageIds() {
        return this.bookPackageIds;
    }

    public final int getCacheNumber() {
        return this.cacheNumber;
    }

    @NotNull
    public final Const.CacheType getCacheType() {
        return this.cacheType;
    }

    @NotNull
    public final String getChannelName() {
        String str = this.unitChannel;
        if (Intrinsics.b(str, String.valueOf(Const.AggType.ADMOB.getValue()))) {
            return Const.ChannelType.ADMOB.getValue();
        }
        if (Intrinsics.b(str, String.valueOf(Const.AggType.MAX.getValue()))) {
            return Const.ChannelType.MAX.getValue();
        }
        if (Intrinsics.b(str, String.valueOf(Const.AggType.META_S2S.getValue()))) {
            return Const.META_S2S;
        }
        return Intrinsics.b(str, String.valueOf(Const.AggType.ADMOB_GAM.getValue())) ? Const.ADMOB_GAM : this.unitChannel;
    }

    @Nullable
    public final Double getComparePriceCoefficient() {
        if (Double.isNaN(this.priceCoefficient)) {
            return null;
        }
        double d = this.priceCoefficient;
        if (d <= 0.0d) {
            return null;
        }
        return Double.valueOf(d);
    }

    public final double getDeliveryCpm() {
        return this.deliveryCpm;
    }

    /* JADX INFO: renamed from: getEffectiveDeliveryCpm$cms_ad_sdk_release, reason: from getter */
    public final double getRuntimeDeliveryCpm() {
        return this.runtimeDeliveryCpm;
    }

    public final long getExpiredTime() {
        return this.expiredTime;
    }

    public final int getId() {
        return this.id;
    }

    public final double getPriceCoefficient() {
        return this.priceCoefficient;
    }

    @Nullable
    public final Double getS2sBidFloor() {
        if (this.strategy.length() == 0) {
            return null;
        }
        try {
            double dOptDouble = new JSONObject(this.strategy).optDouble("bid_floor", Double.NaN);
            if (Double.isNaN(dOptDouble)) {
                return null;
            }
            return Double.valueOf(dOptDouble);
        } catch (Exception unused) {
            return null;
        }
    }

    @NotNull
    public final String getStrategy() {
        return this.strategy;
    }

    @NotNull
    public final String getUnitChannel() {
        return this.unitChannel;
    }

    @NotNull
    public final String getUnitCrowId() {
        return this.unitCrowId;
    }

    @NotNull
    public final String getUnitTestCrowId() {
        return this.unitTestCrowId;
    }

    @NotNull
    public final String getUnitTestGroupId() {
        return this.unitTestGroupId;
    }

    @NotNull
    public final String getUnitTestId() {
        return this.unitTestId;
    }

    @NotNull
    public final List<Integer> getUseTypeList() {
        return this.useTypeList;
    }

    public final int getWeight() {
        return this.weight;
    }

    public int hashCode() {
        return this.adUnitId.hashCode();
    }

    /* JADX INFO: renamed from: isAdLoadFastAdUnit, reason: from getter */
    public final boolean getIsAdLoadFastAdUnit() {
        return this.isAdLoadFastAdUnit;
    }

    public final boolean isGamDirect() {
        return Intrinsics.b(this.unitChannel, String.valueOf(Const.AggType.ADMOB_GAM.getValue()));
    }

    public final boolean isMetaS2s() {
        return Intrinsics.b(this.unitChannel, String.valueOf(Const.AggType.META_S2S.getValue()));
    }

    public final boolean isPreload() {
        return this.cacheType == Const.CacheType.PRELOAD;
    }

    public final double resolveComparePrice(double sdkPrice) {
        if (!isGamDirect() || (Math.abs(sdkPrice) <= Double.MAX_VALUE && sdkPrice > 0.0d)) {
            return sdkPrice;
        }
        double runtimeDeliveryCpm = getRuntimeDeliveryCpm();
        if (Math.abs(runtimeDeliveryCpm) > Double.MAX_VALUE || runtimeDeliveryCpm <= 0.0d) {
            return 0.0d;
        }
        return runtimeDeliveryCpm;
    }

    public final void setAdLoadFastAdUnit(boolean z) {
        this.isAdLoadFastAdUnit = z;
    }

    public final void setAdLoadFastKey(@NotNull String str) {
        str.getClass();
        this.adLoadFastKey = str;
    }

    public final void setAdLoadFastValue(@NotNull String str) {
        str.getClass();
        this.adLoadFastValue = str;
    }

    public final void setCacheType(@NotNull Const.CacheType cacheType) {
        cacheType.getClass();
        this.cacheType = cacheType;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("UnitConfig(adUnitId='");
        sb.append(this.adUnitId);
        sb.append("', weight=");
        sb.append(this.weight);
        sb.append(", unitChannel='");
        sb.append(this.unitChannel);
        sb.append("', cacheType=");
        sb.append(this.cacheType);
        sb.append(", cacheNumber=");
        sb.append(this.cacheNumber);
        sb.append(", expiredTime=");
        sb.append(this.expiredTime);
        sb.append(", unitCrowId='");
        sb.append(this.unitCrowId);
        sb.append("', unitTestId='");
        sb.append(this.unitTestId);
        sb.append("', unitTestCrowId='");
        sb.append(this.unitTestCrowId);
        sb.append("', unitTestGroupId='");
        sb.append(this.unitTestGroupId);
        sb.append("', strategy='");
        sb.append(this.strategy);
        sb.append("', isAdLoadFastAdUnit=");
        sb.append(this.isAdLoadFastAdUnit);
        sb.append(", isFastAdUnitUsed=");
        AdUnitCacheManager adUnitCacheManager = AdUnitCacheManager.INSTANCE;
        sb.append(adUnitCacheManager.isFastAdUnitLoad());
        sb.append(",isFastAdUnitShow=");
        sb.append(adUnitCacheManager.isFastAdUnitShow());
        sb.append(", iadLoadFastKey='");
        sb.append(this.adLoadFastKey);
        sb.append("', adLoadFastValue='");
        return dv9.l(sb, this.adLoadFastValue, "')");
    }

    public final void updateRuntimeDeliveryCpm$cms_ad_sdk_release(double newDeliveryCpm) {
        this.runtimeDeliveryCpm = newDeliveryCpm;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0011\u001a\u00020\u0012H\u0002¨\u0006\u0016"}, d2 = {"Lcom/cms/ad/sdk/serviceconfig/UnitConfig$Companion;", "", "<init>", "()V", "createFastAdUnit", "Lcom/cms/ad/sdk/serviceconfig/UnitConfig;", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "", "unitChannel", "initFastAdUnit", "", "unitConfig", "adFastUnit", "Lcom/cms/ad/sdk/api/AdmobRewardAdFastUnit;", "fromJson", "adType", "Lcom/cms/ad/sdk/api/Const$AdType;", "json", "Lorg/json/JSONObject;", "parseBookPackageIds", "", "", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Set<Long> parseBookPackageIds(JSONObject json) {
            Long lValueOf;
            JSONArray jSONArrayOptJSONArray = json.optJSONArray("book_package_id");
            if (jSONArrayOptJSONArray == null) {
                return EmptySet.INSTANCE;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int length = jSONArrayOptJSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                Object objOpt = jSONArrayOptJSONArray.opt(i2);
                if ((objOpt instanceof Byte) || (objOpt instanceof Short) || (objOpt instanceof Integer) || (objOpt instanceof Long)) {
                    objOpt.getClass();
                    lValueOf = Long.valueOf(((Number) objOpt).longValue());
                } else {
                    lValueOf = objOpt instanceof String ? StringsKt.w0((String) objOpt) : null;
                }
                if (lValueOf != null) {
                    linkedHashSet.add(Long.valueOf(lValueOf.longValue()));
                }
            }
            return linkedHashSet;
        }

        @NotNull
        public final UnitConfig createFastAdUnit(@NotNull String adUnitId, @NotNull String unitChannel) {
            adUnitId.getClass();
            unitChannel.getClass();
            return new UnitConfig(1, adUnitId, Integer.MAX_VALUE, unitChannel, Const.CacheType.NORMAL, 1, 3600000L, "", "", "", "", "", EmptyList.INSTANCE, 0.0d, null, 0.0d, 57344, null);
        }

        @NotNull
        public final UnitConfig fromJson(@NotNull Const.AdType adType, @NotNull JSONObject json) {
            Object next;
            adType.getClass();
            json.getClass();
            long jOptLong = json.optLong("expired_time", -1L);
            if (jOptLong == -1) {
                jOptLong = (adType == Const.AdType.SPLASH || adType == Const.AdType.SPLASH_FULL_SCREEN) ? Const.EXPIRED_SPLASH_TIME : 3600000L;
            }
            long j = jOptLong;
            String strOptString = json.optString("strategy");
            Iterator<E> it = Const.CacheType.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((Const.CacheType) next).getValue() != json.optInt(ReportManager.KEY_CACHE_TYPE));
            Const.CacheType cacheType = (Const.CacheType) next;
            if (cacheType == null) {
                cacheType = Const.CacheType.NORMAL;
            }
            Const.CacheType cacheType2 = cacheType;
            JSONObject jSONObjectOptJSONObject = json.optJSONObject("strategy");
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONArray("user_type") : null;
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                int length = jSONArrayOptJSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i2)));
                }
            }
            int iOptInt = json.optInt("id");
            String strOptString2 = json.optString("unit_id");
            strOptString2.getClass();
            int iOptInt2 = json.optInt(TJAdUnitConstants.String.WEIGHT);
            String strOptString3 = json.optString("agg_type");
            strOptString3.getClass();
            int iOptInt3 = json.optInt("cache_number", 1);
            String strOptString4 = json.optString("unit_crow_id");
            strOptString4.getClass();
            String strOptString5 = json.optString("unit_test_id");
            strOptString5.getClass();
            String strOptString6 = json.optString("unit_test_crowd_id");
            strOptString6.getClass();
            String strOptString7 = json.optString("unit_test_group_id");
            strOptString7.getClass();
            strOptString.getClass();
            return new UnitConfig(iOptInt, strOptString2, iOptInt2, strOptString3, cacheType2, iOptInt3, j, strOptString4, strOptString5, strOptString6, strOptString7, strOptString, arrayList, json.optDouble("price_coefficient", Double.NaN), parseBookPackageIds(json), json.optDouble("delivery_cpm", Double.NaN));
        }

        public final void initFastAdUnit(@NotNull UnitConfig unitConfig, @NotNull AdmobRewardAdFastUnit adFastUnit) {
            unitConfig.getClass();
            adFastUnit.getClass();
            unitConfig.setCacheType(Const.CacheType.NORMAL);
            unitConfig.setAdLoadFastAdUnit(true);
            unitConfig.setAdLoadFastKey(adFastUnit.getKey());
            unitConfig.setAdLoadFastValue(adFastUnit.getValue());
        }

        private Companion() {
        }
    }

    public UnitConfig(int i2, String str, int i3, String str2, Const.CacheType cacheType, int i4, long j, String str3, String str4, String str5, String str6, String str7, List list, double d, Set set, double d2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, str, i3, str2, cacheType, i4, j, str3, str4, str5, str6, str7, list, (i5 & 8192) != 0 ? Double.NaN : d, (i5 & 16384) != 0 ? EmptySet.INSTANCE : set, (i5 & 32768) != 0 ? Double.NaN : d2);
    }
}
