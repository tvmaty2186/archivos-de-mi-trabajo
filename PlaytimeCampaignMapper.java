package io.adjoe.sdk.studio;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import defpackage.dd1;
import io.adjoe.core.net.a4;
import io.adjoe.core.net.ff;
import io.adjoe.sdk.custom.PlaytimeAdvancePlusConfig;
import io.adjoe.sdk.custom.PlaytimeAdvancePlusEvent;
import io.adjoe.sdk.custom.PlaytimeCPAConfig;
import io.adjoe.sdk.custom.PlaytimeCPAEvent;
import io.adjoe.sdk.custom.PlaytimeInAppPurchaseReward;
import io.adjoe.sdk.custom.PlaytimeInAppPurchaseRewardConfig;
import io.adjoe.sdk.custom.PlaytimeInAppPurchaseRewardEvent;
import io.adjoe.sdk.internal.PlaytimePartnerApp;
import io.adjoe.sdk.internal.PlaytimePromoEvent;
import io.adjoe.sdk.internal.TimedRewardMultiplierConfig;
import io.adjoe.sdk.internal.TimedRewardMultiplierEvent;
import io.adjoe.sdk.studio.helper.MediaUrlBuilder;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lio/adjoe/sdk/studio/PlaytimeCampaignMapper;", "", "<init>", "()V", "Lio/adjoe/sdk/internal/PlaytimePartnerApp;", "playtimePartnerApp", "Lio/adjoe/sdk/studio/PlaytimeCampaign;", "constructCampaignFrom", "(Lio/adjoe/sdk/internal/PlaytimePartnerApp;)Lio/adjoe/sdk/studio/PlaytimeCampaign;", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PlaytimeCampaignMapper {

    @NotNull
    public static final PlaytimeCampaignMapper INSTANCE = new PlaytimeCampaignMapper();

    private PlaytimeCampaignMapper() {
    }

    public static PlaytimeCampaign.PlaytimeRewardAction a(PlaytimeAdvancePlusEvent playtimeAdvancePlusEvent, String str, Date date) {
        String strA = ff.a(playtimeAdvancePlusEvent.name);
        String strA2 = ff.a(playtimeAdvancePlusEvent.com.tiktok.appevents.contents.TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION java.lang.String);
        int i2 = playtimeAdvancePlusEvent.coins;
        String str2 = playtimeAdvancePlusEvent.rewardedAt;
        if (str2 == null) {
            str2 = null;
            break;
        }
        Iterator it = a4.a.iterator();
        while (it.hasNext()) {
            if (StringsKt.M(str2, (String) it.next(), false)) {
                str2 = null;
                break;
            }
        }
        String str3 = str2;
        int i3 = playtimeAdvancePlusEvent.rewardsCount;
        int i4 = playtimeAdvancePlusEvent.completedRewards;
        int i5 = (int) playtimeAdvancePlusEvent.timedCoinsDuration;
        int i6 = playtimeAdvancePlusEvent.timedCoins;
        int i7 = playtimeAdvancePlusEvent.coinsWithoutPromotion;
        boolean z = playtimeAdvancePlusEvent.isTimed;
        boolean z2 = playtimeAdvancePlusEvent.isRewardedForPromotion;
        return new PlaytimeCampaign.PlaytimeRewardAction(strA, strA2, null, str, null, i2, str3, Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Boolean.valueOf(z), Boolean.valueOf(z2), playtimeAdvancePlusEvent.calculateBoosterExpiresAt(a4.a(date)));
    }

    /* JADX WARN: Code duplicated, block: B:244:0x043d  */
    /* JADX WARN: Code duplicated, block: B:245:0x0442  */
    /* JADX WARN: Code duplicated, block: B:248:0x044a  */
    /* JADX WARN: Code duplicated, block: B:250:0x044f  */
    /* JADX WARN: Code duplicated, block: B:77:0x01df  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r21v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v30, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v32, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v4, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r5v0, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v34, types: [java.util.ArrayList] */
    @NotNull
    public final PlaytimeCampaign constructCampaignFrom(@NotNull PlaytimePartnerApp playtimePartnerApp) {
        String str;
        List list;
        ?? arrayList;
        Integer num;
        String str2;
        List list2;
        ?? arrayList2;
        ?? arrayList3;
        PlaytimeCampaign.PlaytimePromotion playtimePromotion;
        PlaytimeCampaign.PlaytimeMedia playtimeMedia;
        PlaytimeCampaign.PlaytimeMedia playtimeMedia2;
        PlaytimeCampaign.PlaytimeMedia playtimeMedia3;
        PlaytimeCampaign.PlaytimeCampaignStatus playtimeCampaignStatus;
        PlaytimeCPAConfig cPAConfig;
        boolean z;
        PlaytimeCPAConfig cPAConfig2;
        float f;
        Date date;
        Date date2;
        Date date3;
        Date date4;
        List list3;
        List list4;
        ArrayList arrayList4;
        ArrayList arrayList5;
        playtimePartnerApp.getClass();
        String str3 = playtimePartnerApp.d;
        String str4 = playtimePartnerApp.e;
        String str5 = playtimePartnerApp.b;
        Date date5 = playtimePartnerApp.f3099i;
        String strA = date5 != null ? a4.a(date5) : null;
        Date date6 = playtimePartnerApp.j;
        String strA2 = date6 != null ? a4.a(date6) : null;
        Date date7 = playtimePartnerApp.k;
        String strA3 = date7 != null ? a4.a(date7) : null;
        int i2 = playtimePartnerApp.X;
        Integer numValueOf = i2 == -1 ? null : Integer.valueOf(i2);
        int i3 = playtimePartnerApp.z;
        Integer numValueOf2 = i3 == -1 ? null : Integer.valueOf(i3);
        int i4 = playtimePartnerApp.A;
        int i5 = playtimePartnerApp.B;
        PlaytimeAdvancePlusConfig playtimeAdvancePlusConfig = playtimePartnerApp.T;
        if (playtimeAdvancePlusConfig == null || (arrayList5 = playtimeAdvancePlusConfig.a) == null) {
            str = strA;
            list = EmptyList.INSTANCE;
        } else {
            ArrayList arrayList6 = new ArrayList(dd1.o(arrayList5, 10));
            int size = arrayList5.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList5.get(i6);
                i6++;
                PlaytimeAdvancePlusEvent playtimeAdvancePlusEvent = (PlaytimeAdvancePlusEvent) obj;
                PlaytimeCampaignMapper playtimeCampaignMapper = INSTANCE;
                Date date8 = playtimePartnerApp.f3099i;
                playtimeCampaignMapper.getClass();
                arrayList6.add(a(playtimeAdvancePlusEvent, RequestParameters.SUBRESOURCE_SEQUENTIAL, date8));
                strA = strA;
            }
            str = strA;
            list = arrayList6;
        }
        List list5 = list;
        PlaytimeAdvancePlusConfig playtimeAdvancePlusConfig2 = playtimePartnerApp.T;
        if (playtimeAdvancePlusConfig2 == null || (arrayList4 = playtimeAdvancePlusConfig2.b) == null) {
            arrayList = EmptyList.INSTANCE;
        } else {
            arrayList = new ArrayList(dd1.o(arrayList4, 10));
            int size2 = arrayList4.size();
            int i7 = 0;
            while (i7 < size2) {
                Object obj2 = arrayList4.get(i7);
                i7++;
                PlaytimeCampaignMapper playtimeCampaignMapper2 = INSTANCE;
                ArrayList arrayList7 = arrayList4;
                Date date9 = playtimePartnerApp.f3099i;
                playtimeCampaignMapper2.getClass();
                arrayList.add(a((PlaytimeAdvancePlusEvent) obj2, "bonus", date9));
                arrayList4 = arrayList7;
            }
        }
        ?? r13 = arrayList;
        Integer secondsToNextLevel = playtimePartnerApp.getSecondsToNextLevel();
        List<PlaytimePartnerApp.RewardLevel> list6 = playtimePartnerApp.m;
        if (list6 != null) {
            ArrayList arrayList8 = new ArrayList(dd1.o(list6, 10));
            for (PlaytimePartnerApp.RewardLevel rewardLevel : list6) {
                PlaytimeCampaignMapper playtimeCampaignMapper3 = INSTANCE;
                rewardLevel.getClass();
                playtimeCampaignMapper3.getClass();
                Integer numValueOf3 = Integer.valueOf(rewardLevel.a);
                Integer num2 = secondsToNextLevel;
                String str6 = str3;
                Integer numValueOf4 = Integer.valueOf((int) rewardLevel.b);
                int i8 = (int) rewardLevel.c;
                Date date10 = rewardLevel.f;
                arrayList8.add(new PlaytimeCampaign.PlaytimeRewardAction(null, null, numValueOf3, "playtime", numValueOf4, i8, date10 != null ? a4.a(date10) : null, null, null, null, null, Integer.valueOf((int) rewardLevel.d), null, null, null));
                secondsToNextLevel = num2;
                str3 = str6;
            }
            num = secondsToNextLevel;
            str2 = str3;
            list2 = arrayList8;
        } else {
            num = secondsToNextLevel;
            str2 = str3;
            list2 = EmptyList.INSTANCE;
        }
        List list7 = list2;
        PlaytimeInAppPurchaseRewardConfig inAppPurchaseRewardConfig = playtimePartnerApp.getInAppPurchaseRewardConfig();
        PlaytimeCampaign.PlaytimeCashbackConfig playtimeCashbackConfig = inAppPurchaseRewardConfig == null ? null : new PlaytimeCampaign.PlaytimeCashbackConfig(inAppPurchaseRewardConfig.exchangeRate, inAppPurchaseRewardConfig.com.tiktok.appevents.contents.TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION java.lang.String, inAppPurchaseRewardConfig.maxLimitPerCampaignUSD, inAppPurchaseRewardConfig.maxLimitPerCampaignCoins, a(inAppPurchaseRewardConfig.completedRewards), a(inAppPurchaseRewardConfig.pendingRewards));
        TimedRewardMultiplierConfig timedRewardMultiplierConfig = playtimePartnerApp.getTimedRewardMultiplierConfig();
        if (timedRewardMultiplierConfig == null) {
            arrayList2 = EmptyList.INSTANCE;
        } else {
            if (!timedRewardMultiplierConfig.isPlaytimeWithMultiplier) {
                timedRewardMultiplierConfig = null;
            }
            if (timedRewardMultiplierConfig == null || (list4 = timedRewardMultiplierConfig.events) == null) {
                arrayList2 = EmptyList.INSTANCE;
            } else {
                arrayList2 = new ArrayList(dd1.o(list4, 10));
                Iterator it = list4.iterator();
                while (it.hasNext()) {
                    TimedRewardMultiplierEvent timedRewardMultiplierEvent = (TimedRewardMultiplierEvent) it.next();
                    String str7 = timedRewardMultiplierEvent.eventName;
                    Iterator it2 = it;
                    String str8 = timedRewardMultiplierEvent.description;
                    Integer numValueOf5 = Integer.valueOf(timedRewardMultiplierEvent.multiplierFactorPercentage);
                    Integer numValueOf6 = Integer.valueOf(timedRewardMultiplierEvent.multiplierLevels);
                    TimedRewardMultiplierEvent.Status status = timedRewardMultiplierEvent.androidx.core.app.NotificationCompat.CATEGORY_STATUS java.lang.String;
                    arrayList2.add(new PlaytimeCampaign.PlaytimeRewardActionMultiplier(str7, str8, numValueOf5, numValueOf6, status != null ? status.getValue() : null, Integer.valueOf(timedRewardMultiplierEvent.usedLevels)));
                    it = it2;
                }
            }
        }
        ?? r21 = arrayList2;
        PlaytimeAdvancePlusConfig playtimeAdvancePlusConfig3 = playtimePartnerApp.T;
        Integer numValueOf7 = playtimeAdvancePlusConfig3 != null ? Integer.valueOf(playtimeAdvancePlusConfig3.totalSequentialCoins) : null;
        PlaytimeAdvancePlusConfig playtimeAdvancePlusConfig4 = playtimePartnerApp.T;
        Integer numValueOf8 = playtimeAdvancePlusConfig4 != null ? Integer.valueOf(playtimeAdvancePlusConfig4.totalSequentialCoinsWithoutPromotion) : null;
        PlaytimeAdvancePlusConfig playtimeAdvancePlusConfig5 = playtimePartnerApp.T;
        Integer numValueOf9 = playtimeAdvancePlusConfig5 != null ? Integer.valueOf(playtimeAdvancePlusConfig5.totalBonusCoins) : null;
        PlaytimeAdvancePlusConfig playtimeAdvancePlusConfig6 = playtimePartnerApp.T;
        Integer numValueOf10 = playtimeAdvancePlusConfig6 != null ? Integer.valueOf(playtimeAdvancePlusConfig6.totalBonusCoinsWithoutPromotion) : null;
        PlaytimeCPAConfig cPAConfig3 = playtimePartnerApp.getCPAConfig();
        if (cPAConfig3 == null || (list3 = cPAConfig3.events) == null) {
            arrayList3 = EmptyList.INSTANCE;
        } else {
            arrayList3 = new ArrayList(dd1.o(list3, 10));
            for (Iterator it3 = list3.iterator(); it3.hasNext(); it3 = it3) {
                PlaytimeCPAEvent playtimeCPAEvent = (PlaytimeCPAEvent) it3.next();
                INSTANCE.getClass();
                arrayList3.add(new PlaytimeCampaign.PlaytimeRewardAction(playtimeCPAEvent.name, playtimeCPAEvent.com.tiktok.appevents.contents.TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION java.lang.String, null, "cpa", null, playtimeCPAEvent.coins, null, null, null, null, null, Integer.valueOf(playtimeCPAEvent.coinsWithoutPromotion), null, null, null));
            }
        }
        PlaytimeCampaign.EventConfig eventConfig = new PlaytimeCampaign.EventConfig(list5, r13, list7, arrayList3, numValueOf2, Integer.valueOf(i4), num, Integer.valueOf(i5), playtimeCashbackConfig, r21, numValueOf7, numValueOf8, numValueOf9, numValueOf10);
        String str9 = playtimePartnerApp.u;
        String strA4 = str9 != null ? ff.a(str9) : null;
        String str10 = playtimePartnerApp.M;
        String strA5 = str10 != null ? ff.a(str10) : null;
        int i9 = playtimePartnerApp.H;
        Integer numValueOf11 = i9 == -1 ? null : Integer.valueOf(i9);
        float f2 = playtimePartnerApp.I;
        PlaytimePartnerApp.Promotion promotion = playtimePartnerApp.Z;
        String str11 = promotion != null ? promotion.a : null;
        String str12 = promotion != null ? promotion.b : null;
        PlaytimePromoEvent playtimePromoEvent = playtimePartnerApp.N;
        String strA6 = (playtimePromoEvent == null || (date4 = playtimePromoEvent.b) == null) ? null : a4.a(date4);
        PlaytimePromoEvent playtimePromoEvent2 = playtimePartnerApp.N;
        String[] strArr = {str11, str12, strA6, (playtimePromoEvent2 == null || (date3 = playtimePromoEvent2.c) == null) ? null : a4.a(date3)};
        int i10 = 0;
        while (true) {
            if (i10 >= 4) {
                playtimePromotion = null;
                break;
            }
            String str13 = strArr[i10];
            if (str13 != null && str13.length() != 0) {
                PlaytimePartnerApp.Promotion promotion2 = playtimePartnerApp.Z;
                String str14 = promotion2 != null ? promotion2.a : null;
                String str15 = promotion2 != null ? promotion2.b : null;
                PlaytimePromoEvent playtimePromoEvent3 = playtimePartnerApp.N;
                Float fValueOf = playtimePromoEvent3 != null ? Float.valueOf((float) playtimePromoEvent3.a) : null;
                PlaytimePromoEvent playtimePromoEvent4 = playtimePartnerApp.N;
                String strA7 = (playtimePromoEvent4 == null || (date2 = playtimePromoEvent4.b) == null) ? null : a4.a(date2);
                PlaytimePromoEvent playtimePromoEvent5 = playtimePartnerApp.N;
                playtimePromotion = new PlaytimeCampaign.PlaytimePromotion(str14, str15, fValueOf, strA7, (playtimePromoEvent5 == null || (date = playtimePromoEvent5.c) == null) ? null : a4.a(date), playtimePartnerApp.a0);
                break;
            }
            i10++;
            f2 = f2;
        }
        String str16 = playtimePartnerApp.c;
        String strA8 = str16 != null ? ff.a(str16) : null;
        String str17 = playtimePartnerApp.v;
        String strA9 = str17 != null ? ff.a(str17) : null;
        String str18 = playtimePartnerApp.g;
        String strA10 = str18 != null ? ff.a(str18) : null;
        String[] strArr2 = {strA9, strA10};
        String str19 = strA8;
        int i11 = 0;
        while (true) {
            if (i11 >= 2) {
                playtimeMedia = null;
                break;
            }
            String str20 = strArr2[i11];
            if (str20 != null && str20.length() != 0) {
                MediaUrlBuilder mediaUrlBuilder = MediaUrlBuilder.INSTANCE;
                playtimeMedia = new PlaytimeCampaign.PlaytimeMedia(mediaUrlBuilder.normalize(strA9), mediaUrlBuilder.normalize(strA10));
                break;
            }
            i11++;
        }
        String str21 = playtimePartnerApp.w;
        String strA11 = str21 != null ? ff.a(str21) : null;
        String str22 = playtimePartnerApp.f3098h;
        String strA12 = str22 != null ? ff.a(str22) : null;
        String[] strArr3 = {strA11, strA12};
        int i12 = 0;
        while (true) {
            if (i12 >= 2) {
                playtimeMedia2 = null;
                break;
            }
            String str23 = strArr3[i12];
            if (str23 != null && str23.length() != 0) {
                MediaUrlBuilder mediaUrlBuilder2 = MediaUrlBuilder.INSTANCE;
                playtimeMedia2 = new PlaytimeCampaign.PlaytimeMedia(mediaUrlBuilder2.normalize(strA11), mediaUrlBuilder2.normalize(strA12));
                break;
            }
            i12++;
        }
        MediaUrlBuilder mediaUrlBuilder3 = MediaUrlBuilder.INSTANCE;
        String str24 = playtimePartnerApp.f;
        String strNormalize = mediaUrlBuilder3.normalize(str24 != null ? ff.a(str24) : null);
        Date date11 = playtimePartnerApp.l;
        String strA13 = date11 != null ? a4.a(date11) : null;
        boolean z2 = playtimePartnerApp.Y;
        String str25 = playtimePartnerApp.J;
        if (str25 != null) {
            int iHashCode = str25.hashCode();
            playtimeMedia3 = playtimeMedia2;
            if (iHashCode != -1281977283) {
                if (iHashCode != -682587753) {
                    if (iHashCode == 29046650 && str25.equals("installed")) {
                        playtimeCampaignStatus = PlaytimeCampaign.PlaytimeCampaignStatus.INSTALLED;
                    }
                } else if (str25.equals("pending")) {
                    playtimeCampaignStatus = PlaytimeCampaign.PlaytimeCampaignStatus.PENDING;
                }
            } else if (str25.equals("failed")) {
                playtimeCampaignStatus = PlaytimeCampaign.PlaytimeCampaignStatus.FAILED;
            }
            PlaytimeCampaign.PlaytimeCampaignStatus playtimeCampaignStatus2 = playtimeCampaignStatus;
            cPAConfig = playtimePartnerApp.getCPAConfig();
            if (cPAConfig != null) {
                z = cPAConfig.isCpa;
            } else {
                z = false;
            }
            cPAConfig2 = playtimePartnerApp.getCPAConfig();
            if (cPAConfig2 != null) {
                f = cPAConfig2.cpa;
            } else {
                f = 0.0f;
            }
            float f3 = f;
            str2.getClass();
            str4.getClass();
            str5.getClass();
            return new PlaytimeCampaign(str19, str2, str4, str5, str, strA2, numValueOf, strA3, strA13, eventConfig, strA4, strA5, numValueOf11, Float.valueOf(f2), playtimeMedia, playtimeMedia3, strNormalize, playtimePromotion, z2, playtimeCampaignStatus2, z, f3);
        }
        playtimeMedia3 = playtimeMedia2;
        playtimeCampaignStatus = PlaytimeCampaign.PlaytimeCampaignStatus.AVAIlABLE;
        PlaytimeCampaign.PlaytimeCampaignStatus playtimeCampaignStatus3 = playtimeCampaignStatus;
        cPAConfig = playtimePartnerApp.getCPAConfig();
        if (cPAConfig != null) {
            z = cPAConfig.isCpa;
        } else {
            z = false;
        }
        cPAConfig2 = playtimePartnerApp.getCPAConfig();
        if (cPAConfig2 != null) {
            f = cPAConfig2.cpa;
        } else {
            f = 0.0f;
        }
        float f4 = f;
        str2.getClass();
        str4.getClass();
        str5.getClass();
        return new PlaytimeCampaign(str19, str2, str4, str5, str, strA2, numValueOf, strA3, strA13, eventConfig, strA4, strA5, numValueOf11, Float.valueOf(f2), playtimeMedia, playtimeMedia3, strNormalize, playtimePromotion, z2, playtimeCampaignStatus3, z, f4);
    }

    public static PlaytimeCampaign.PlaytimeCashbackReward a(PlaytimeInAppPurchaseReward playtimeInAppPurchaseReward) {
        if (playtimeInAppPurchaseReward == null) {
            return null;
        }
        Integer num = playtimeInAppPurchaseReward.totalCoins;
        List<PlaytimeInAppPurchaseRewardEvent> list = playtimeInAppPurchaseReward.events;
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        for (PlaytimeInAppPurchaseRewardEvent playtimeInAppPurchaseRewardEvent : list) {
            INSTANCE.getClass();
            Integer num2 = playtimeInAppPurchaseRewardEvent.coins;
            Date date = playtimeInAppPurchaseRewardEvent.processAt;
            String strA = date != null ? a4.a(date) : null;
            Date date2 = playtimeInAppPurchaseRewardEvent.receivedAt;
            arrayList.add(new PlaytimeCampaign.PlaytimeCashbackRewardEvent(num2, strA, date2 != null ? a4.a(date2) : null));
        }
        return new PlaytimeCampaign.PlaytimeCashbackReward(num, arrayList);
    }
}
