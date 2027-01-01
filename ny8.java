package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import com.crazymaple.common.base.AppConfig;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdapterResponseInfo;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.ad.g;
import com.newleaf.app.android.victor.bean.AdGroupDetail;
import com.newleaf.app.android.victor.bean.AdRemoteConfig;
import com.newleaf.app.android.victor.bean.AdRemoteConfigList;
import com.newleaf.app.android.victor.bean.AdUnitGroupDetail;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.bean.UserTestGroupInfo;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ny8 extends FullScreenContentCallback {
    public final String a;
    public final String b;
    public final String c = "ca-app-pub-8061354412279216/5932823921";
    public final int d;
    public final String e;
    public RewardedAd f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public uc f3768h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3769i;
    public int j;
    public final long k;
    public String l;
    public final yz7 m;
    public boolean n;
    public long o;
    public final kc p;
    public boolean q;
    public long r;
    public Double s;
    public final String t;
    public final String u;
    public AdReportInfo v;
    public final long w;
    public long x;

    public ny8(String str, String str2, int i2) {
        this.a = str;
        this.b = str2;
        this.d = i2;
        Lazy lazy = g.u;
        this.e = "AdmobAdManager";
        this.g = "ad_show_fail";
        this.f3769i = 3;
        this.k = 10000L;
        this.l = str2;
        this.m = new yz7(this, 12);
        this.p = new kc(lc.d, "admob_reward");
        this.t = "userGroup";
        this.u = "admob_custom_keyvals";
        this.w = 3600000L;
    }

    public static String a(RewardedAd rewardedAd) {
        AdapterResponseInfo loadedAdapterResponseInfo;
        ResponseInfo responseInfo = rewardedAd != null ? rewardedAd.getResponseInfo() : null;
        String adSourceName = (responseInfo == null || (loadedAdapterResponseInfo = responseInfo.getLoadedAdapterResponseInfo()) == null) ? null : loadedAdapterResponseInfo.getAdSourceName();
        String mediationAdapterClassName = responseInfo != null ? responseInfo.getMediationAdapterClassName() : null;
        if (adSourceName == null || adSourceName.length() == 0) {
            adSourceName = (mediationAdapterClassName == null || mediationAdapterClassName.length() == 0) ? "unknown" : mediationAdapterClassName;
        }
        return yz0.h("adSource=", adSourceName, "  ");
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0079  */
    /* JADX WARN: Code duplicated, block: B:40:0x008c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0091  */
    /* JADX WARN: Code duplicated, block: B:44:0x0096  */
    /* JADX WARN: Code duplicated, block: B:47:0x009b  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d7  */
    /* JADX WARN: Multi-variable type inference failed */
    public static void e(ny8 ny8Var, String str, String str2, String str3, String str4, int i2) {
        Integer numValueOf;
        int changeAmount;
        Integer numValueOf2;
        AdReportInfo adReportInfo;
        Integer numValueOf3;
        String str5;
        RewardedAd rewardedAd;
        String mediationAdapterClassName;
        AdReportInfo adReportInfo2;
        String storyId;
        AdReportInfo adReportInfo3;
        String chapterId;
        AdReportInfo adReportInfo4;
        Object objValueOf;
        AdReportInfo adReportInfo5;
        String tBookId;
        AdReportInfo adReportInfo6;
        String playTraceId;
        RewardedAd rewardedAd2;
        String responseId;
        ResponseInfo responseInfo;
        ResponseInfo responseInfo2;
        String str6 = (i2 & 2) != 0 ? "" : str2;
        String str7 = (i2 & 4) != 0 ? "" : str3;
        String str8 = (i2 & 8) != 0 ? "" : str4;
        ny8Var.getClass();
        if (str.equals("start")) {
            ny8Var.x = System.currentTimeMillis();
        }
        if (!str.equals(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE) || ny8Var.x == 0) {
            numValueOf = null;
        } else {
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - ny8Var.x);
            ny8Var.x = 0L;
            numValueOf = Integer.valueOf(iCurrentTimeMillis);
        }
        c cVar = lt8.a;
        if (str.equals(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE)) {
            AdReportInfo adReportInfo7 = ny8Var.v;
            if (adReportInfo7 != null) {
                changeAmount = adReportInfo7.getChangeAmount();
            } else {
                numValueOf2 = null;
            }
            adReportInfo = ny8Var.v;
            if (adReportInfo != null) {
                numValueOf3 = Integer.valueOf(adReportInfo.getLocation());
                str5 = null;
            } else {
                numValueOf3 = null;
                str5 = null;
            }
            String str9 = ny8Var.l;
            rewardedAd = ny8Var.f;
            if (rewardedAd != null || (responseInfo2 = rewardedAd.getResponseInfo()) == null) {
                mediationAdapterClassName = str5;
            } else {
                mediationAdapterClassName = responseInfo2.getMediationAdapterClassName();
            }
            adReportInfo2 = ny8Var.v;
            if (adReportInfo2 != null) {
                storyId = adReportInfo2.getStoryId();
            } else {
                storyId = str5;
            }
            adReportInfo3 = ny8Var.v;
            if (adReportInfo3 != null) {
                chapterId = adReportInfo3.getChapterId();
            } else {
                chapterId = str5;
            }
            adReportInfo4 = ny8Var.v;
            if (adReportInfo4 != null) {
                objValueOf = Integer.valueOf(adReportInfo4.getChapOrder());
            } else {
                objValueOf = str5;
            }
            adReportInfo5 = ny8Var.v;
            if (adReportInfo5 != null) {
                tBookId = adReportInfo5.getTBookId();
            } else {
                tBookId = str5;
            }
            adReportInfo6 = ny8Var.v;
            if (adReportInfo6 != null) {
                playTraceId = adReportInfo6.getPlayTraceId();
            } else {
                playTraceId = str5;
            }
            rewardedAd2 = ny8Var.f;
            if (rewardedAd2 != null || (responseInfo = rewardedAd2.getResponseInfo()) == null) {
                responseId = str5;
            } else {
                responseId = responseInfo.getResponseId();
            }
            c.n1(cVar, str, numValueOf2, numValueOf3, str9, mediationAdapterClassName, str6, storyId, chapterId, objValueOf, tBookId, str8, numValueOf, null, null, 0, playTraceId, responseId, str7, null, null, null, null, null, null, null, null, 66875392);
        }
        changeAmount = 0;
        numValueOf2 = Integer.valueOf(changeAmount);
        adReportInfo = ny8Var.v;
        if (adReportInfo != null) {
            numValueOf3 = Integer.valueOf(adReportInfo.getLocation());
            str5 = null;
        } else {
            numValueOf3 = null;
            str5 = null;
        }
        String str10 = ny8Var.l;
        rewardedAd = ny8Var.f;
        if (rewardedAd != null) {
            mediationAdapterClassName = str5;
        } else {
            mediationAdapterClassName = str5;
        }
        adReportInfo2 = ny8Var.v;
        if (adReportInfo2 != null) {
            storyId = adReportInfo2.getStoryId();
        } else {
            storyId = str5;
        }
        adReportInfo3 = ny8Var.v;
        if (adReportInfo3 != null) {
            chapterId = adReportInfo3.getChapterId();
        } else {
            chapterId = str5;
        }
        adReportInfo4 = ny8Var.v;
        if (adReportInfo4 != null) {
            objValueOf = Integer.valueOf(adReportInfo4.getChapOrder());
        } else {
            objValueOf = str5;
        }
        adReportInfo5 = ny8Var.v;
        if (adReportInfo5 != null) {
            tBookId = adReportInfo5.getTBookId();
        } else {
            tBookId = str5;
        }
        adReportInfo6 = ny8Var.v;
        if (adReportInfo6 != null) {
            playTraceId = adReportInfo6.getPlayTraceId();
        } else {
            playTraceId = str5;
        }
        rewardedAd2 = ny8Var.f;
        if (rewardedAd2 != null) {
            responseId = str5;
        } else {
            responseId = str5;
        }
        c.n1(cVar, str, numValueOf2, numValueOf3, str10, mediationAdapterClassName, str6, storyId, chapterId, objValueOf, tBookId, str8, numValueOf, null, null, 0, playTraceId, responseId, str7, null, null, null, null, null, null, null, null, 66875392);
    }

    public final String b() {
        String group;
        UserInfoDetail user_info;
        ArrayList<UserTestGroupInfo> test_group;
        UserInfo userInfoB = xxa.a.B();
        int ad_mode = 0;
        if (userInfoB != null && (test_group = userInfoB.getTest_group()) != null) {
            int size = test_group.size();
            int i2 = 0;
            while (true) {
                if (i2 < size) {
                    UserTestGroupInfo userTestGroupInfo = test_group.get(i2);
                    i2++;
                    UserTestGroupInfo userTestGroupInfo2 = userTestGroupInfo;
                    if (Intrinsics.b(userTestGroupInfo2.getName(), "ads_mode")) {
                        group = userTestGroupInfo2.getGroup();
                        if (group != null) {
                            break;
                        }
                        break;
                    }
                }
                group = "new_experience_ads";
                break;
            }
        } else {
            group = "new_experience_ads";
            break;
        }
        if (group.equals("new_experience_ads")) {
            UserInfo userInfoB2 = xxa.a.B();
            if (userInfoB2 != null && (user_info = userInfoB2.getUser_info()) != null) {
                ad_mode = user_info.getAd_mode();
            }
            if (ad_mode == 0) {
                return this.b;
            }
        }
        return this.a;
    }

    public final void c() {
        RewardedAd rewardedAd;
        ResponseInfo responseInfo;
        ResponseInfo responseInfo2;
        ResponseInfo responseInfo3;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.o;
        if (jElapsedRealtime - j <= this.w || j == 0 || this.q || (rewardedAd = this.f) == null || this.n) {
            return;
        }
        String strA = a(rewardedAd);
        String str = this.l;
        RewardedAd rewardedAd2 = this.f;
        String responseId = (rewardedAd2 == null || (responseInfo3 = rewardedAd2.getResponseInfo()) == null) ? null : responseInfo3.getResponseId();
        StringBuilder sbO = dv9.o("RewardAdLoader ", strA, "ad expired adUnitId = ", str, "  responseId = ");
        sbO.append(responseId);
        rv.S(this.e, sbO.toString());
        c cVar = lt8.a;
        String str2 = this.l;
        RewardedAd rewardedAd3 = this.f;
        String mediationAdapterClassName = (rewardedAd3 == null || (responseInfo2 = rewardedAd3.getResponseInfo()) == null) ? null : responseInfo2.getMediationAdapterClassName();
        RewardedAd rewardedAd4 = this.f;
        c.n1(cVar, "ad_invalid", null, null, str2, mediationAdapterClassName, null, null, null, null, null, null, null, null, null, 0, null, (rewardedAd4 == null || (responseInfo = rewardedAd4.getResponseInfo()) == null) ? null : responseInfo.getResponseId(), null, null, null, null, null, null, null, null, null, 67043302);
        RewardedAd rewardedAd5 = this.f;
        if (rewardedAd5 != null) {
            rewardedAd5.setFullScreenContentCallback(null);
        }
        this.f = null;
        d(false);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x01dd A[EDGE_INSN: B:85:0x01dd->B:87:0x01fb BREAK  A[LOOP:2: B:59:0x00f9->B:115:0x00f9]] */
    /* JADX WARN: Code duplicated, block: B:97:0x0297  */
    public final void d(boolean z) {
        UserTestGroupInfo userTestGroupInfo;
        Bundle bundle;
        AdRequest.Builder builder;
        AdRequest adRequestBuild;
        String value;
        Object next;
        AdRemoteConfigList adRewarded;
        ArrayList<UserTestGroupInfo> test_group;
        UserTestGroupInfo userTestGroupInfo2;
        String strB = this.c;
        if (this.f != null || this.n) {
            return;
        }
        this.n = true;
        this.r = System.currentTimeMillis();
        Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
        if (mainHandler != null) {
            mainHandler.removeCallbacks(this.m);
        }
        UserInfo userInfoB = xxa.a.B();
        int i2 = 0;
        if (userInfoB == null || (test_group = userInfoB.getTest_group()) == null) {
            userTestGroupInfo = null;
        } else {
            int size = test_group.size();
            int i3 = 0;
            do {
                if (i3 >= size) {
                    userTestGroupInfo2 = null;
                    break;
                } else {
                    userTestGroupInfo2 = test_group.get(i3);
                    i3++;
                }
            } while (!TextUtils.equals(userTestGroupInfo2.getName(), "Waterfall_Layering"));
            userTestGroupInfo = userTestGroupInfo2;
        }
        boolean zEquals = TextUtils.equals(userTestGroupInfo != null ? userTestGroupInfo.getGroup() : null, "pam_group");
        String str = this.e;
        if (zEquals) {
            AdRemoteConfig adConf = k.k.r().getAdConf();
            List<AdUnitGroupDetail> adUnitGroups = (adConf == null || (adRewarded = adConf.getAdRewarded()) == null) ? null : adRewarded.getAdUnitGroups();
            if (this.s == null) {
                Lazy lazy = g.u;
                n39.o().getClass();
                g.q("PAM LastAdValue is null");
                strB = b();
            } else {
                List<AdUnitGroupDetail> list = adUnitGroups;
                if (list != null && !list.isEmpty()) {
                    Lazy lazy2 = g.u;
                    g gVarO = n39.o();
                    Double d = this.s;
                    d.getClass();
                    double dDoubleValue = d.doubleValue();
                    gVarO.getClass();
                    adUnitGroups.getClass();
                    try {
                        Iterator<T> it = adUnitGroups.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!TextUtils.equals(((AdUnitGroupDetail) next).getAdUnitId(), strB));
                        AdUnitGroupDetail adUnitGroupDetail = (AdUnitGroupDetail) next;
                        List<AdGroupDetail> groupList = adUnitGroupDetail != null ? adUnitGroupDetail.getGroupList() : null;
                        if (groupList != null && (!groupList.isEmpty())) {
                            Iterator<T> it2 = groupList.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    AdGroupDetail adGroupDetail = (AdGroupDetail) CollectionsKt.W(groupList);
                                    List<Double> range = adGroupDetail != null ? adGroupDetail.getRange() : null;
                                    AdGroupDetail adGroupDetail2 = (AdGroupDetail) CollectionsKt.W(groupList);
                                    rv.r("AdmobAdManager", "matchAdUnit fail  backup config  adUnitId=" + strB + "  lastAdValue=" + dDoubleValue + "  groupRang=" + range + "  groupValue=" + (adGroupDetail2 != null ? adGroupDetail2.getValue() : null) + " ");
                                    AdGroupDetail adGroupDetail3 = (AdGroupDetail) CollectionsKt.W(groupList);
                                    if (adGroupDetail3 == null) {
                                        value = null;
                                        break;
                                    } else {
                                        value = adGroupDetail3.getValue();
                                        break;
                                    }
                                }
                                AdGroupDetail adGroupDetail4 = (AdGroupDetail) it2.next();
                                List<Double> range2 = adGroupDetail4.getRange();
                                if (range2 != null && (!range2.isEmpty())) {
                                    List<Double> range3 = adGroupDetail4.getRange();
                                    range3.getClass();
                                    if (range3.size() > 1) {
                                        List<Double> range4 = adGroupDetail4.getRange();
                                        range4.getClass();
                                        double dDoubleValue2 = range4.get(0).doubleValue();
                                        List<Double> range5 = adGroupDetail4.getRange();
                                        range5.getClass();
                                        double dDoubleValue3 = range5.get(1).doubleValue();
                                        if (dDoubleValue >= dDoubleValue2 && dDoubleValue < dDoubleValue3) {
                                            rv.r("AdmobAdManager", "matchAdUnit ok   adUnitId=" + strB + "  lastAdValue=" + dDoubleValue + "  groupRang=" + adGroupDetail4.getRange() + "  groupValue=" + adGroupDetail4.getValue() + " ");
                                            value = adGroupDetail4.getValue();
                                            break;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        } else {
                            value = null;
                            break;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        g.q("PAM matchAdUnitId exception：" + e.getMessage() + " ");
                    }
                    if (value == null || value.length() <= 0) {
                        rv.r(str, "RewardAdLoader: match fail reward ad  matchValue=" + value + "  ");
                        Lazy lazy3 = g.u;
                        n39.o().getClass();
                        g.q("PAM Ad unit group not matching adUnitId");
                        strB = b();
                    } else {
                        Bundle bundle2 = new Bundle();
                        bundle2.putString(this.t, value);
                        Bundle bundle3 = new Bundle();
                        bundle3.putBundle(this.u, bundle2);
                        rv.r(str, "RewardAdLoader: match success reward ad  matchValue=" + value + "  ");
                        bundle = bundle3;
                    }
                    this.l = strB;
                    e(this, "request", null, null, null, 14);
                    rv.r(str, "RewardAdLoader: request reward ad adUnitId=" + this.l);
                    builder = new AdRequest.Builder();
                    if (bundle != null) {
                        builder.addNetworkExtrasBundle(AdMobAdapter.class, bundle);
                    }
                    adRequestBuild = builder.build();
                    adRequestBuild.getClass();
                    Lazy lazy4 = g.u;
                    n39.o().getClass();
                    if (g.b() != null) {
                        n39.o().getClass();
                        Activity activityB = g.b();
                        activityB.getClass();
                        RewardedAd.load(activityB, this.l, adRequestBuild, new com.newleaf.app.android.victor.ad.k(this, z, i2));
                    }
                }
                Lazy lazy5 = g.u;
                n39.o().getClass();
                g.q("PAM rewardAdGroups is null or empty");
                strB = b();
            }
        } else {
            strB = b();
        }
        bundle = null;
        this.l = strB;
        e(this, "request", null, null, null, 14);
        rv.r(str, "RewardAdLoader: request reward ad adUnitId=" + this.l);
        builder = new AdRequest.Builder();
        if (bundle != null) {
            builder.addNetworkExtrasBundle(AdMobAdapter.class, bundle);
        }
        adRequestBuild = builder.build();
        adRequestBuild.getClass();
        Lazy lazy6 = g.u;
        n39.o().getClass();
        if (g.b() != null) {
            n39.o().getClass();
            Activity activityB2 = g.b();
            activityB2.getClass();
            RewardedAd.load(activityB2, this.l, adRequestBuild, new com.newleaf.app.android.victor.ad.k(this, z, i2));
        }
    }

    public final void f(AdReportInfo adReportInfo) {
        Unit unit;
        this.v = adReportInfo;
        Lazy lazy = g.u;
        n39.o().getClass();
        if (g.b() == null) {
            rea.g(R.string.video_not_ready);
            return;
        }
        RewardedAd rewardedAd = this.f;
        if (rewardedAd != null) {
            rv.r(this.e, "RewardAdLoader: " + a(rewardedAd) + "User show the reward ad.   adUnitId=" + this.l);
            n39.o().getClass();
            Activity activityB = g.b();
            if (activityB != null) {
                e(this, "show", null, null, null, 14);
                RewardedAd rewardedAd2 = this.f;
                if (rewardedAd2 != null) {
                    rewardedAd2.setFullScreenContentCallback(this);
                }
                RewardedAd rewardedAd3 = this.f;
                if (rewardedAd3 != null) {
                    rewardedAd3.show(activityB, new da8(this, 9));
                    unit = Unit.a;
                } else {
                    unit = null;
                }
                if (unit != null) {
                    return;
                }
            }
            rea.g(R.string.video_not_ready);
        }
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdClicked() {
        String strA = a(this.f);
        String str = this.l;
        uc ucVar = this.f3768h;
        StringBuilder sbO = dv9.o("RewardAdLoader: ", strA, "Ad onAdClicked adUnitId=", str, " adListener = ");
        sbO.append(ucVar);
        rv.r(this.e, sbO.toString());
        uc ucVar2 = this.f3768h;
        if (ucVar2 != null) {
            uc.f(ucVar2, this.l, null, 6);
        }
        e(this, "click", null, null, null, 14);
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdDismissedFullScreenContent() {
        String strA = a(this.f);
        String str = this.l;
        uc ucVar = this.f3768h;
        StringBuilder sbO = dv9.o("RewardAdLoader: ", strA, "onAdDismissedFullScreenContent  adUnitId=", str, " adListener = ");
        sbO.append(ucVar);
        rv.r(this.e, sbO.toString());
        this.p.b();
        uc ucVar2 = this.f3768h;
        if (ucVar2 != null) {
            uc.q(ucVar2, this.l, null, null, 6);
        }
        e(this, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, null, null, null, 14);
        this.q = false;
        RewardedAd rewardedAd = this.f;
        if (rewardedAd != null) {
            rewardedAd.setFullScreenContentCallback(null);
        }
        this.f = null;
        this.v = null;
        this.o = SystemClock.elapsedRealtime();
        Lazy lazy = g.u;
        n39.o().n(false);
        n39.o().a = null;
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdFailedToShowFullScreenContent(AdError adError) {
        adError.getClass();
        String strA = a(this.f);
        String str = this.l;
        String message = adError.getMessage();
        uc ucVar = this.f3768h;
        StringBuilder sbO = dv9.o("RewardAdLoader: ", strA, "onAdFailedToShowFullScreenContent:adUnitId=", str, "  ");
        sbO.append(message);
        sbO.append(" adListener = ");
        sbO.append(ucVar);
        rv.r(this.e, sbO.toString());
        this.p.b();
        LiveEventBus.get(this.g).post("");
        e(this, "fail", null, "show_fail", adError.getMessage(), 2);
        uc ucVar2 = this.f3768h;
        if (ucVar2 != null) {
            uc.n(ucVar2, adError, this.l, null, 12);
        }
        rea.g(R.string.video_not_ready);
        this.q = false;
        RewardedAd rewardedAd = this.f;
        if (rewardedAd != null) {
            rewardedAd.setFullScreenContentCallback(null);
        }
        this.f = null;
        this.v = null;
        this.o = SystemClock.elapsedRealtime();
        Lazy lazy = g.u;
        n39.o().n(false);
        n39.o().a = null;
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdImpression() {
        String strA = a(this.f);
        String str = this.l;
        uc ucVar = this.f3768h;
        StringBuilder sbO = dv9.o("RewardAdLoader: ", strA, "Ad recorded an impression. adUnitId=", str, " adListener = ");
        sbO.append(ucVar);
        rv.r(this.e, sbO.toString());
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdShowedFullScreenContent() {
        String strA = a(this.f);
        String str = this.l;
        uc ucVar = this.f3768h;
        StringBuilder sbO = dv9.o("RewardAdLoader: ", strA, "Ad showed fullscreen content .adUnitId=", str, " adListener = ");
        sbO.append(ucVar);
        rv.r(this.e, sbO.toString());
        this.p.c();
        uc ucVar2 = this.f3768h;
        if (ucVar2 != null) {
            uc.p(ucVar2, this.l, null, null, 6);
        }
        this.q = true;
        e(this, "start", null, null, null, 14);
    }
}
