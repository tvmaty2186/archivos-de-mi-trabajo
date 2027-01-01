package com.newleaf.app.android.victor.player.view;

import android.app.Activity;
import android.content.Context;
import com.cms.ad.sdk.api.CmsAdSdk;
import com.cms.ad.sdk.api.interstitial.InterstitialAd;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.player.PlayBackStatistics$PopupTypes;
import com.newleaf.app.android.victor.player.bean.AdStrategyReportInfo;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.InsertAdStrategy;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.bean.SwitchBookBean;
import defpackage.hi;
import defpackage.j2b;
import defpackage.ji;
import defpackage.ki;
import defpackage.m55;
import defpackage.qv7;
import defpackage.rv7;
import defpackage.sv7;
import defpackage.uc;
import defpackage.wg;
import defpackage.xxa;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d {
    public PlayerContainerView2 a;
    public h b;
    public sv7 c;

    public static final void a(d dVar, boolean z) {
        h hVar = dVar.b;
        if (z) {
            dVar.a.a0(false);
            return;
        }
        String str = hVar.V1;
        if (str == null || str.length() == 0) {
            return;
        }
        String str2 = hVar.V1;
        PlayletEntity playletEntity = hVar.E;
        if (Intrinsics.b(str2, playletEntity != null ? playletEntity.getBook_id() : null)) {
            hVar.V1 = null;
            return;
        }
        Observable<Object> observable = LiveEventBus.get("book_switch");
        String str3 = hVar.V1;
        str3.getClass();
        observable.post(new SwitchBookBean(str3, null, 0L, hVar.I, hVar.R0, null, 38, null));
        hVar.V1 = null;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0126  */
    /* JADX WARN: Code duplicated, block: B:46:0x0131  */
    /* JADX WARN: Code duplicated, block: B:49:0x0141  */
    /* JADX WARN: Code duplicated, block: B:51:0x014d  */
    /* JADX WARN: Code duplicated, block: B:66:0x019a  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:77:0x01be  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:85:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:86:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:88:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:89:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:91:0x01fc  */
    public final Object b(Context context, AdReportInfo adReportInfo, String str, String str2, boolean z, ContinuationImpl continuationImpl) {
        PlayerContainerHelper$showInterstitialAd$1 playerContainerHelper$showInterstitialAd$1;
        String chapterId;
        AdReportInfo adReportInfo2;
        ki kiVar;
        boolean z2;
        String str3;
        Activity activity;
        String str4;
        Context context2;
        InterstitialAd interstitialAd;
        String str5;
        String str6;
        String str7;
        ki kiVar2;
        AdReportInfo adReportInfo3;
        String str8;
        AdReportInfo adReportInfo4;
        ki kiVar3;
        uc ucVar;
        boolean zE;
        Integer num;
        int i2;
        String strValueOf;
        uc rv7Var;
        String str9;
        EpisodeEntity episodeEntity;
        AdStrategyReportInfo ad_strategy_report_info;
        Integer num2;
        Integer numValueOf;
        PlayerContainerView2 playerContainerView2 = this.a;
        h hVar = this.b;
        if (continuationImpl instanceof PlayerContainerHelper$showInterstitialAd$1) {
            playerContainerHelper$showInterstitialAd$1 = (PlayerContainerHelper$showInterstitialAd$1) continuationImpl;
            int i3 = playerContainerHelper$showInterstitialAd$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                playerContainerHelper$showInterstitialAd$1.label = i3 - Integer.MIN_VALUE;
            } else {
                playerContainerHelper$showInterstitialAd$1 = new PlayerContainerHelper$showInterstitialAd$1(this, continuationImpl);
            }
        } else {
            playerContainerHelper$showInterstitialAd$1 = new PlayerContainerHelper$showInterstitialAd$1(this, continuationImpl);
        }
        Object obj = playerContainerHelper$showInterstitialAd$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = playerContainerHelper$showInterstitialAd$1.label;
        int i5 = 0;
        if (i4 == 0) {
            kotlin.b.b(obj);
            ki kiVarE = hVar.W().e();
            if (kiVarE.f()) {
                return Unit.a;
            }
            chapterId = adReportInfo != null ? adReportInfo.getChapterId() : null;
            Activity activityB = com.newleaf.app.android.victor.common.a.b(context);
            if (activityB == null) {
                playerContainerView2.d1(hVar.y);
                return Unit.a;
            }
            AdFromChannel adFromChannel = com.newleaf.app.android.victor.ad.cmsAd.c.a;
            if (com.newleaf.app.android.victor.ad.cmsAd.c.i()) {
                if (str == null) {
                    playerContainerView2.d1(hVar.y);
                    return Unit.a;
                }
                CmsAdSdk.Companion companion = CmsAdSdk.INSTANCE;
                playerContainerHelper$showInterstitialAd$1.L$0 = SpillingKt.nullOutSpilledVariable(context);
                playerContainerHelper$showInterstitialAd$1.L$1 = adReportInfo;
                playerContainerHelper$showInterstitialAd$1.L$2 = str;
                playerContainerHelper$showInterstitialAd$1.L$3 = str2;
                playerContainerHelper$showInterstitialAd$1.L$4 = kiVarE;
                playerContainerHelper$showInterstitialAd$1.L$5 = chapterId;
                playerContainerHelper$showInterstitialAd$1.L$6 = activityB;
                playerContainerHelper$showInterstitialAd$1.Z$0 = z;
                playerContainerHelper$showInterstitialAd$1.label = 1;
                Object interstitialInstance = companion.getInterstitialInstance(str, playerContainerHelper$showInterstitialAd$1);
                if (interstitialInstance != coroutine_suspended) {
                    adReportInfo2 = adReportInfo;
                    kiVar = kiVarE;
                    obj = interstitialInstance;
                    z2 = z;
                    str3 = str;
                    activity = activityB;
                    str4 = str2;
                    context2 = context;
                }
                return coroutine_suspended;
            }
            wg.c.h().a(activityB, "chap_play_scene", "player", false, new qv7(i5, adReportInfo, this), null);
            hVar.v1.n(PlayBackStatistics$PopupTypes.POPUP_INTERSTITIAL_SCREEN_AD);
            return Unit.a;
        }
        if (i4 == 1) {
            z2 = playerContainerHelper$showInterstitialAd$1.Z$0;
            Activity activity2 = (Activity) playerContainerHelper$showInterstitialAd$1.L$6;
            String str10 = (String) playerContainerHelper$showInterstitialAd$1.L$5;
            ki kiVar4 = (ki) playerContainerHelper$showInterstitialAd$1.L$4;
            str4 = (String) playerContainerHelper$showInterstitialAd$1.L$3;
            str3 = (String) playerContainerHelper$showInterstitialAd$1.L$2;
            adReportInfo2 = (AdReportInfo) playerContainerHelper$showInterstitialAd$1.L$1;
            context2 = (Context) playerContainerHelper$showInterstitialAd$1.L$0;
            kotlin.b.b(obj);
            activity = activity2;
            kiVar = kiVar4;
            chapterId = str10;
        } else {
            if (i4 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z2 = playerContainerHelper$showInterstitialAd$1.Z$0;
            interstitialAd = (InterstitialAd) playerContainerHelper$showInterstitialAd$1.L$7;
            activity = (Activity) playerContainerHelper$showInterstitialAd$1.L$6;
            str5 = (String) playerContainerHelper$showInterstitialAd$1.L$5;
            kiVar3 = (ki) playerContainerHelper$showInterstitialAd$1.L$4;
            str6 = (String) playerContainerHelper$showInterstitialAd$1.L$3;
            str8 = (String) playerContainerHelper$showInterstitialAd$1.L$2;
            adReportInfo4 = (AdReportInfo) playerContainerHelper$showInterstitialAd$1.L$1;
            kotlin.b.b(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            i5 = 1;
        }
        str7 = str8;
        adReportInfo3 = adReportInfo4;
        kiVar2 = kiVar3;
        if (i5 != 0) {
            activity.getClass();
            ucVar = (uc) activity;
            zE = kiVar2.e();
            if (zE) {
                if (kiVar2.e() || kiVar2.f()) {
                    kiVar2.e();
                    kiVar2.f();
                } else {
                    hi hiVar = kiVar2.b;
                    if (hiVar != null) {
                        List<InsertAdStrategy> list = hiVar.a.getList();
                        if ((list != null ? (InsertAdStrategy) CollectionsKt.R(hiVar.b, list) : null) != null) {
                            int i6 = kiVar2.k + 1;
                            kiVar2.k = i6;
                            kiVar2.l = new ji(i6, kiVar2.e, kiVar2.f, hiVar, hiVar.b);
                            numValueOf = Integer.valueOf(i6);
                        }
                    }
                    num = numValueOf;
                }
                numValueOf = null;
                num = numValueOf;
            } else {
                num = null;
            }
            if (!zE && num == null) {
                return Unit.a;
            }
            i2 = kiVar2.m;
            strValueOf = String.valueOf(xxa.a.z());
            if (num == null) {
                rv7Var = ucVar;
            } else {
                rv7Var = new rv7(ucVar, kiVar2, num, str6, str5, str7, i2, strValueOf);
            }
            str9 = str6;
            AdFromChannel adFromChannel2 = com.newleaf.app.android.victor.ad.cmsAd.c.a;
            episodeEntity = hVar.F;
            if (episodeEntity == null) {
                ad_strategy_report_info = null;
            } else {
                if (!Intrinsics.b(episodeEntity.getBook_id(), str9)) {
                    episodeEntity = null;
                }
                if (episodeEntity != null) {
                    ad_strategy_report_info = episodeEntity.getAd_strategy_report_info();
                } else {
                    ad_strategy_report_info = null;
                }
            }
            if (z2) {
                num2 = num;
            } else {
                num2 = null;
            }
            com.newleaf.app.android.victor.ad.cmsAd.c.m(interstitialAd, activity, null, null, adReportInfo3, rv7Var, str9, kiVar2.c(str9, ad_strategy_report_info, num2), 76);
        } else {
            playerContainerView2.d1(hVar.y);
        }
        hVar.v1.n(PlayBackStatistics$PopupTypes.POPUP_INTERSTITIAL_SCREEN_AD);
        return Unit.a;
        interstitialAd = (InterstitialAd) obj;
        if (interstitialAd != null) {
            playerContainerHelper$showInterstitialAd$1.L$0 = SpillingKt.nullOutSpilledVariable(context2);
            playerContainerHelper$showInterstitialAd$1.L$1 = adReportInfo2;
            playerContainerHelper$showInterstitialAd$1.L$2 = str3;
            playerContainerHelper$showInterstitialAd$1.L$3 = str4;
            playerContainerHelper$showInterstitialAd$1.L$4 = kiVar;
            playerContainerHelper$showInterstitialAd$1.L$5 = chapterId;
            playerContainerHelper$showInterstitialAd$1.L$6 = activity;
            playerContainerHelper$showInterstitialAd$1.L$7 = interstitialAd;
            playerContainerHelper$showInterstitialAd$1.Z$0 = z2;
            playerContainerHelper$showInterstitialAd$1.label = 2;
            Object objIsReady = interstitialAd.isReady(playerContainerHelper$showInterstitialAd$1);
            if (objIsReady != coroutine_suspended) {
                str5 = chapterId;
                str6 = str4;
                str8 = str3;
                adReportInfo4 = adReportInfo2;
                kiVar3 = kiVar;
                interstitialAd = interstitialAd;
                obj = objIsReady;
                if (((Boolean) obj).booleanValue()) {
                    i5 = 1;
                }
                str7 = str8;
                adReportInfo3 = adReportInfo4;
                kiVar2 = kiVar3;
            }
            return coroutine_suspended;
        }
        str5 = chapterId;
        str6 = str4;
        str7 = str3;
        kiVar2 = kiVar;
        adReportInfo3 = adReportInfo2;
        if (i5 != 0) {
            activity.getClass();
            ucVar = (uc) activity;
            zE = kiVar2.e();
            if (zE) {
                if (kiVar2.e()) {
                    kiVar2.e();
                    kiVar2.f();
                    numValueOf = null;
                } else {
                    kiVar2.e();
                    kiVar2.f();
                    numValueOf = null;
                }
                num = numValueOf;
            } else {
                num = null;
            }
            if (!zE) {
            }
            i2 = kiVar2.m;
            strValueOf = String.valueOf(xxa.a.z());
            if (num == null) {
                rv7Var = ucVar;
            } else {
                rv7Var = new rv7(ucVar, kiVar2, num, str6, str5, str7, i2, strValueOf);
            }
            str9 = str6;
            AdFromChannel adFromChannel3 = com.newleaf.app.android.victor.ad.cmsAd.c.a;
            episodeEntity = hVar.F;
            if (episodeEntity == null) {
                ad_strategy_report_info = null;
            } else {
                if (!Intrinsics.b(episodeEntity.getBook_id(), str9)) {
                    episodeEntity = null;
                }
                if (episodeEntity != null) {
                    ad_strategy_report_info = episodeEntity.getAd_strategy_report_info();
                } else {
                    ad_strategy_report_info = null;
                }
            }
            if (z2) {
                num2 = num;
            } else {
                num2 = null;
            }
            com.newleaf.app.android.victor.ad.cmsAd.c.m(interstitialAd, activity, null, null, adReportInfo3, rv7Var, str9, kiVar2.c(str9, ad_strategy_report_info, num2), 76);
        } else {
            playerContainerView2.d1(hVar.y);
        }
        hVar.v1.n(PlayBackStatistics$PopupTypes.POPUP_INTERSTITIAL_SCREEN_AD);
        return Unit.a;
    }
}
