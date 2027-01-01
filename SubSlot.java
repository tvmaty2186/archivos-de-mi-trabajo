package com.cms.ad.sdk.serviceconfig;

import com.cms.ad.sdk.api.CmsSdkConfig;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.UserInfo;
import com.cms.ad.sdk.core.AdSdkCore;
import com.cms.ad.sdk.report.ReportManager;
import defpackage.dd1;
import defpackage.ij6;
import defpackage.t76;
import defpackage.ti1;
import defpackage.v10;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0019\b\u0086\b\u0018\u0000 J2\u00020\u0001:\u0001JB\u008f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\r00J\u0017\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0002\b4J\u0014\u00105\u001a\u00020\u00172\b\u00106\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u00107\u001a\u00020\nH\u0096\u0080\u0004J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\bHÆ\u0003J\t\u0010=\u001a\u00020\nHÆ\u0003J\u000f\u0010>\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0017HÆ\u0003J¯\u0001\u0010H\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u0017HÆ\u0001J\n\u0010I\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001bR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001bR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001bR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001bR\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001bR\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001bR\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001bR\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.¨\u0006K"}, d2 = {"Lcom/cms/ad/sdk/serviceconfig/SubSlot;", "", "slotName", "", "slotId", "subSlotName", "subSlotId", "adType", "Lcom/cms/ad/sdk/api/Const$AdType;", "comparePrice", "", "adUnitList", "", "Lcom/cms/ad/sdk/serviceconfig/UnitConfig;", "strategy", "strategyId", "crowId", "templateType", "userType", "testId", "testCrowdId", "testGroupId", "gamTrafficPriority", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cms/ad/sdk/api/Const$AdType;ILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getSlotName", "()Ljava/lang/String;", "getSlotId", "getSubSlotName", "getSubSlotId", "getAdType", "()Lcom/cms/ad/sdk/api/Const$AdType;", "getComparePrice", "()I", "getAdUnitList", "()Ljava/util/List;", "getStrategy", "getStrategyId", "getCrowId", "getTemplateType", "getUserType", "getTestId", "getTestCrowdId", "getTestGroupId", "getGamTrafficPriority", "()Z", "getSortAdUnitList", "", "updateGamDeliveryCpmFrom", "", "newSubSlot", "updateGamDeliveryCpmFrom$cms_ad_sdk_release", "equals", "other", "hashCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "toString", "Companion", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SubSlot {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final Const.AdType adType;

    @NotNull
    private final List<UnitConfig> adUnitList;
    private final int comparePrice;

    @NotNull
    private final String crowId;
    private final boolean gamTrafficPriority;

    @NotNull
    private final String slotId;

    @NotNull
    private final String slotName;

    @NotNull
    private final String strategy;

    @NotNull
    private final String strategyId;

    @NotNull
    private final String subSlotId;

    @NotNull
    private final String subSlotName;

    @NotNull
    private final String templateType;

    @NotNull
    private final String testCrowdId;

    @NotNull
    private final String testGroupId;

    @NotNull
    private final String testId;

    @NotNull
    private final String userType;

    public SubSlot(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull Const.AdType adType, int i2, @NotNull List<UnitConfig> list, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12, boolean z) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        adType.getClass();
        list.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        ij6.w(str9, str10, str11, str12);
        this.slotName = str;
        this.slotId = str2;
        this.subSlotName = str3;
        this.subSlotId = str4;
        this.adType = adType;
        this.comparePrice = i2;
        this.adUnitList = list;
        this.strategy = str5;
        this.strategyId = str6;
        this.crowId = str7;
        this.templateType = str8;
        this.userType = str9;
        this.testId = str10;
        this.testCrowdId = str11;
        this.testGroupId = str12;
        this.gamTrafficPriority = z;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSlotName() {
        return this.slotName;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCrowId() {
        return this.crowId;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getTemplateType() {
        return this.templateType;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getUserType() {
        return this.userType;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getTestId() {
        return this.testId;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getTestCrowdId() {
        return this.testCrowdId;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getTestGroupId() {
        return this.testGroupId;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getGamTrafficPriority() {
        return this.gamTrafficPriority;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSlotId() {
        return this.slotId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubSlotName() {
        return this.subSlotName;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubSlotId() {
        return this.subSlotId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Const.AdType getAdType() {
        return this.adType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getComparePrice() {
        return this.comparePrice;
    }

    @NotNull
    public final List<UnitConfig> component7() {
        return this.adUnitList;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getStrategy() {
        return this.strategy;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getStrategyId() {
        return this.strategyId;
    }

    @NotNull
    public final SubSlot copy(@NotNull String slotName, @NotNull String slotId, @NotNull String subSlotName, @NotNull String subSlotId, @NotNull Const.AdType adType, int comparePrice, @NotNull List<UnitConfig> adUnitList, @NotNull String strategy, @NotNull String strategyId, @NotNull String crowId, @NotNull String templateType, @NotNull String userType, @NotNull String testId, @NotNull String testCrowdId, @NotNull String testGroupId, boolean gamTrafficPriority) {
        slotName.getClass();
        slotId.getClass();
        subSlotName.getClass();
        subSlotId.getClass();
        adType.getClass();
        adUnitList.getClass();
        strategy.getClass();
        strategyId.getClass();
        crowId.getClass();
        templateType.getClass();
        userType.getClass();
        testId.getClass();
        testCrowdId.getClass();
        testGroupId.getClass();
        return new SubSlot(slotName, slotId, subSlotName, subSlotId, adType, comparePrice, adUnitList, strategy, strategyId, crowId, templateType, userType, testId, testCrowdId, testGroupId, gamTrafficPriority);
    }

    public boolean equals(@Nullable Object other) {
        return (other instanceof SubSlot) && Intrinsics.b(this.subSlotId, ((SubSlot) other).subSlotId);
    }

    @NotNull
    public final Const.AdType getAdType() {
        return this.adType;
    }

    @NotNull
    public final List<UnitConfig> getAdUnitList() {
        return this.adUnitList;
    }

    public final int getComparePrice() {
        return this.comparePrice;
    }

    @NotNull
    public final String getCrowId() {
        return this.crowId;
    }

    public final boolean getGamTrafficPriority() {
        return this.gamTrafficPriority;
    }

    @NotNull
    public final String getSlotId() {
        return this.slotId;
    }

    @NotNull
    public final String getSlotName() {
        return this.slotName;
    }

    @NotNull
    public final List<UnitConfig> getSortAdUnitList() {
        return CollectionsKt.i0(this.adUnitList, new Comparator() { // from class: com.cms.ad.sdk.serviceconfig.SubSlot$getSortAdUnitList$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ti1.b(Integer.valueOf(((UnitConfig) t).getWeight()), Integer.valueOf(((UnitConfig) t2).getWeight()));
            }
        });
    }

    @NotNull
    public final String getStrategy() {
        return this.strategy;
    }

    @NotNull
    public final String getStrategyId() {
        return this.strategyId;
    }

    @NotNull
    public final String getSubSlotId() {
        return this.subSlotId;
    }

    @NotNull
    public final String getSubSlotName() {
        return this.subSlotName;
    }

    @NotNull
    public final String getTemplateType() {
        return this.templateType;
    }

    @NotNull
    public final String getTestCrowdId() {
        return this.testCrowdId;
    }

    @NotNull
    public final String getTestGroupId() {
        return this.testGroupId;
    }

    @NotNull
    public final String getTestId() {
        return this.testId;
    }

    @NotNull
    public final String getUserType() {
        return this.userType;
    }

    public int hashCode() {
        return this.subSlotId.hashCode();
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("SubSlot(slotName=");
        sb.append(this.slotName);
        sb.append(", slotId=");
        sb.append(this.slotId);
        sb.append(", subSlotName=");
        sb.append(this.subSlotName);
        sb.append(", subSlotId=");
        sb.append(this.subSlotId);
        sb.append(", adType=");
        sb.append(this.adType);
        sb.append(", comparePrice=");
        sb.append(this.comparePrice);
        sb.append(", adUnitList=");
        sb.append(this.adUnitList);
        sb.append(", strategy=");
        sb.append(this.strategy);
        sb.append(", strategyId=");
        sb.append(this.strategyId);
        sb.append(", crowId=");
        sb.append(this.crowId);
        sb.append(", templateType=");
        sb.append(this.templateType);
        sb.append(", userType=");
        sb.append(this.userType);
        sb.append(", testId=");
        sb.append(this.testId);
        sb.append(", testCrowdId=");
        sb.append(this.testCrowdId);
        sb.append(", testGroupId=");
        sb.append(this.testGroupId);
        sb.append(", gamTrafficPriority=");
        return v10.k(sb, this.gamTrafficPriority, ')');
    }

    public final void updateGamDeliveryCpmFrom$cms_ad_sdk_release(@Nullable SubSlot newSubSlot) {
        Map mapD;
        UnitConfig unitConfig;
        List<UnitConfig> list;
        if (newSubSlot == null || (list = newSubSlot.adUnitList) == null) {
            mapD = null;
        } else {
            List<UnitConfig> list2 = list;
            int iB = t76.b(dd1.o(list2, 10));
            if (iB < 16) {
                iB = 16;
            }
            mapD = new LinkedHashMap(iB);
            for (Object obj : list2) {
                mapD.put(((UnitConfig) obj).getAdUnitId(), obj);
            }
        }
        if (mapD == null) {
            mapD = b.d();
        }
        for (UnitConfig unitConfig2 : this.adUnitList) {
            if (unitConfig2.isGamDirect() && (unitConfig = (UnitConfig) mapD.get(unitConfig2.getAdUnitId())) != null && unitConfig.isGamDirect()) {
                unitConfig2.updateRuntimeDeliveryCpm$cms_ad_sdk_release(unitConfig.getRuntimeDeliveryCpm());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/cms/ad/sdk/serviceconfig/SubSlot$Companion;", "", "<init>", "()V", "fromJson", "Lcom/cms/ad/sdk/serviceconfig/SubSlot;", "slotName", "", "slotId", "json", "Lorg/json/JSONObject;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final SubSlot fromJson(@NotNull String slotName, @NotNull String slotId, @NotNull JSONObject json) {
            Object next;
            boolean z;
            String str;
            UserInfo userInfo;
            Const.UserType userType;
            JSONArray jSONArray;
            Const.AdType adType;
            int i2;
            UserInfo userInfo2;
            Const.UserType userType2;
            slotName.getClass();
            slotId.getClass();
            json.getClass();
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = json.optJSONArray("unit_list");
            Iterator<E> it = Const.AdType.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((Const.AdType) next).getValue() != json.optInt("ad_type"));
            Const.AdType adType2 = (Const.AdType) next;
            if (adType2 == null) {
                adType2 = Const.AdType.IDLE;
            }
            String strOptString = json.optString("sub_slot_id");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                int length = jSONArrayOptJSONArray.length();
                int i3 = 0;
                while (i3 < length) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                    if (jSONObjectOptJSONObject != null) {
                        UnitConfig unitConfigFromJson = UnitConfig.INSTANCE.fromJson(adType2, jSONObjectOptJSONObject);
                        int size = arrayList.size();
                        jSONArray = jSONArrayOptJSONArray;
                        adType = adType2;
                        int i4 = 0;
                        int i5 = 0;
                        while (true) {
                            if (i4 >= size) {
                                i2 = -1;
                                break;
                            }
                            Object obj = arrayList.get(i4);
                            int i6 = i4 + 1;
                            if (Intrinsics.b(((UnitConfig) obj).getAdUnitId(), unitConfigFromJson.getAdUnitId())) {
                                i2 = i5;
                                break;
                            }
                            i5++;
                            i4 = i6;
                        }
                        if (i2 != -1) {
                            if (unitConfigFromJson.getWeight() < ((UnitConfig) arrayList.get(i2)).getWeight()) {
                                arrayList.set(i2, unitConfigFromJson);
                            }
                        } else if (unitConfigFromJson.canUseUnit()) {
                            arrayList.add(unitConfigFromJson);
                        } else {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            AdSdkCore adSdkCore = AdSdkCore.INSTANCE;
                            CmsSdkConfig cmsSdkConfig = adSdkCore.getCmsSdkConfig();
                            linkedHashMap.put("current_user_type", String.valueOf((cmsSdkConfig == null || (userInfo2 = cmsSdkConfig.getUserInfo()) == null || (userType2 = userInfo2.getUserType()) == null) ? 0 : userType2.getValue()));
                            linkedHashMap.put("config_user_type_group", unitConfigFromJson.getUseTypeList().toString());
                            strOptString.getClass();
                            linkedHashMap.put("config_sub_slot_id", strOptString);
                            linkedHashMap.put("config_slot_id", slotId);
                            linkedHashMap.put("config_unit_id", unitConfigFromJson.getAdUnitId());
                            linkedHashMap.put("type", ReportManager.KEY_DELETE_UNIT_FOR_USER_TYPE);
                            adSdkCore.getAdInitLifecycle().action("", linkedHashMap, ReportManager.EVENT_SDK_C_FILTER_USER_TYPE_DATA);
                        }
                    } else {
                        jSONArray = jSONArrayOptJSONArray;
                        adType = adType2;
                    }
                    i3++;
                    jSONArrayOptJSONArray = jSONArray;
                    adType2 = adType;
                }
            }
            Const.AdType adType3 = adType2;
            if (arrayList.isEmpty()) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                AdSdkCore adSdkCore2 = AdSdkCore.INSTANCE;
                CmsSdkConfig cmsSdkConfig2 = adSdkCore2.getCmsSdkConfig();
                linkedHashMap2.put("current_user_type", String.valueOf((cmsSdkConfig2 == null || (userInfo = cmsSdkConfig2.getUserInfo()) == null || (userType = userInfo.getUserType()) == null) ? 0 : userType.getValue()));
                strOptString.getClass();
                linkedHashMap2.put("config_sub_slot_id", strOptString);
                linkedHashMap2.put("config_slot_id", slotId);
                linkedHashMap2.put("type", ReportManager.KEY_DELETE_SUB_SLOT_FOR_USER_TYPE);
                adSdkCore2.getAdInitLifecycle().action("", linkedHashMap2, ReportManager.EVENT_SDK_C_FILTER_USER_TYPE_DATA);
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            int size2 = arrayList.size();
            int i7 = 0;
            while (i7 < size2) {
                Object obj2 = arrayList.get(i7);
                i7++;
                if (((UnitConfig) obj2).getStrategy().length() > 0) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList(dd1.o(arrayList2, 10));
            int size3 = arrayList2.size();
            int i8 = 0;
            while (i8 < size3) {
                Object obj3 = arrayList2.get(i8);
                i8++;
                arrayList3.add(((UnitConfig) obj3).getStrategy());
            }
            String str2 = (String) CollectionsKt.firstOrNull(arrayList3);
            JSONObject jSONObject = new JSONObject();
            if (str2 != null && str2.length() != 0) {
                jSONObject = new JSONObject(str2);
            }
            String strOptString2 = json.optString("sub_slot_name");
            strOptString2.getClass();
            strOptString.getClass();
            int iOptInt = json.optInt("compare_price");
            if (str2 == null) {
                str2 = "";
            }
            String strOptString3 = jSONObject.optString("id");
            if (strOptString3 == null) {
                strOptString3 = "";
            }
            String strOptString4 = jSONObject.optString("crow_id");
            if (strOptString4 == null) {
                strOptString4 = "";
            }
            String strOptString5 = jSONObject.optString("template_type");
            if (strOptString5 == null) {
                strOptString5 = "";
            }
            String strOptString6 = jSONObject.optString("user_type");
            if (strOptString6 == null) {
                strOptString6 = "";
            }
            String strOptString7 = jSONObject.optString("test_id");
            if (strOptString7 == null) {
                strOptString7 = "";
            }
            String strOptString8 = jSONObject.optString("test_crowd_id");
            if (strOptString8 == null) {
                strOptString8 = "";
            }
            String str3 = str2;
            String strOptString9 = jSONObject.optString("test_group_id");
            String str4 = strOptString9 != null ? strOptString9 : "";
            if (json.optInt("gam_traffic_priority", 0) == 1) {
                z = true;
                str = strOptString8;
            } else {
                z = false;
                str = strOptString8;
            }
            return new SubSlot(slotName, slotId, strOptString2, strOptString, adType3, iOptInt, arrayList, str3, strOptString3, strOptString4, strOptString5, strOptString6, strOptString7, str, str4, z);
        }

        private Companion() {
        }
    }

    public /* synthetic */ SubSlot(String str, String str2, String str3, String str4, Const.AdType adType, int i2, List list, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, adType, i2, list, str5, str6, str7, str8, str9, str10, str11, str12, (i3 & 32768) != 0 ? false : z);
    }
}
