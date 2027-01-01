package com.newleaf.app.android.victor.common;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.w;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.actor.ActorDetailActivity;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.common.vote.EpisodeVoteActivity;
import com.newleaf.app.android.victor.config.CommonWebViewConfigKt;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.config.WebPageConfig;
import com.newleaf.app.android.victor.hall.bean.AdvertPopBean;
import com.newleaf.app.android.victor.hall.plantgrass.PlantGrassSeriesDetailActivity;
import com.newleaf.app.android.victor.profile.actor.MyFollowedActorActivity;
import com.newleaf.app.android.victor.profile.mylist.MyListActivity;
import com.newleaf.app.android.victor.profile.myprops.MyPropsManageActivity;
import com.newleaf.app.android.victor.profile.rewards.EarnRewardsActivity;
import com.newleaf.app.android.victor.profile.store.StoreActivity;
import com.newleaf.app.android.victor.profile.ugcPlayList.UgcPlaylistPublishActivity;
import com.newleaf.app.android.victor.webReward.RewardWebActivity;
import defpackage.ds5;
import defpackage.dx9;
import defpackage.ep4;
import defpackage.h36;
import defpackage.h3b;
import defpackage.ji1;
import defpackage.k53;
import defpackage.ki1;
import defpackage.kx9;
import defpackage.lt8;
import defpackage.mf9;
import defpackage.ol4;
import defpackage.os6;
import defpackage.p57;
import defpackage.ql4;
import defpackage.sa2;
import defpackage.v57;
import defpackage.w34;
import defpackage.ye4;
import io.bidmachine.protobuf.EventTypeExtended;
import kotlin.Lazy;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(ep4 ep4Var, int i2, String str, String str2, int i3, int i4, int i5, StartPlay startPlay, Integer num, String str3, String str4, int i6, int i7, String str5, dx9 dx9Var, String str6, int i8) {
        String strActivityUrl;
        Activity activityD;
        int i9;
        String str7;
        String str8;
        int i10;
        int i11;
        int i12 = (i8 & 2) != 0 ? 0 : i2;
        String str9 = (i8 & 8) != 0 ? "" : str;
        String str10 = (i8 & 16) != 0 ? "" : str2;
        int i13 = (i8 & 32) != 0 ? 0 : i3;
        int i14 = (i8 & 64) != 0 ? 0 : i4;
        int i15 = (i8 & 128) != 0 ? -1 : i5;
        StartPlay startPlay2 = (i8 & 256) != 0 ? null : startPlay;
        Integer num2 = (i8 & 512) != 0 ? null : num;
        String str11 = (i8 & 1024) != 0 ? "" : str3;
        String str12 = (i8 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "discover" : str4;
        int i16 = (i8 & 4096) != 0 ? -1 : i6;
        int i17 = (i8 & 8192) != 0 ? -1 : i7;
        String str13 = (i8 & 16384) != 0 ? "" : str5;
        dx9 dx9Var2 = (32768 & i8) != 0 ? null : dx9Var;
        String str14 = (i8 & 65536) != 0 ? "main_scene" : str6;
        ep4Var.getClass();
        str11.getClass();
        str12.getClass();
        str14.getClass();
        int i18 = i15;
        if (1 == ep4Var.getJumpType()) {
            String strUrl = ep4Var.url();
            Activity activityD2 = os6.a.d();
            if (activityD2 == null || strUrl == null || strUrl.length() <= 0) {
                return;
            }
            if (ep4Var instanceof AdvertPopBean) {
                Lazy lazy = com.newleaf.app.android.victor.webReward.b.d;
                String strL = com.newleaf.app.android.victor.webReward.b.l(v57.p(), strUrl, null, 24);
                int i19 = RewardWebActivity.H;
                w34.A(activityD2, new kx9(ep4Var, strL, 1));
            }
            int i20 = WebActivity.R;
            WebPageConfig webPageConfig = new WebPageConfig(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
            webPageConfig.setPageTitle(ep4Var.title());
            webPageConfig.setPageUrl(strUrl);
            webPageConfig.setFromSrc(str10);
            Unit unit = Unit.a;
            Intent intent = new Intent(activityD2, (Class<?>) WebActivity.class);
            intent.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageConfig);
            activityD2.startActivity(intent);
            return;
        }
        if (3 == ep4Var.getJumpType()) {
            String strUrl2 = ep4Var.url();
            if (strUrl2 == null || strUrl2.length() == 0) {
                return;
            }
            try {
                Intent intent2 = new Intent("android.intent.action.VIEW");
                intent2.setDataAndType(Uri.parse(ep4Var.url()), "text/html");
                os6.a.d().startActivity(intent2);
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        if (2 != ep4Var.getJumpType()) {
            String str15 = str11;
            if ((4 != ep4Var.getJumpType() && 5 != ep4Var.getJumpType()) || (strActivityUrl = ep4Var.activityUrl()) == null || strActivityUrl.length() == 0 || (activityD = os6.a.d()) == 0) {
                return;
            }
            ds5 ds5Var = activityD instanceof ds5 ? (ds5) activityD : null;
            if (ds5Var == null) {
                return;
            }
            ki1.C(androidx.lifecycle.b.a(ds5Var), null, null, new ViewDealUtils$noticeJumpDeal$18(ep4Var, str15, ds5Var, activityD, str10, null), 3);
            return;
        }
        switch (ep4Var.getAppPage()) {
            case 1:
                String str16 = str11;
                Activity activityD3 = os6.a.d();
                if (activityD3 != null) {
                    String str17 = dx9Var2 != null ? "player" : lt8.a.a;
                    if (dx9Var2 != null && (i9 = dx9Var2.a) > 0 && (activityD3 instanceof AppCompatActivity)) {
                        int i21 = StoreActivity.E;
                        ql4.G(activityD3, i9, str17, dx9Var2.b, dx9Var2.c, dx9Var2.d, dx9Var2.e, "", "", "", dx9Var2.f, dx9Var2.g, str16);
                    } else {
                        int i22 = StoreActivity.E;
                        ql4.F(activityD3, str17, dx9Var2 != null ? dx9Var2.b : "main_scene_shop", dx9Var2 != null ? dx9Var2.g : -1, null, str16, 16);
                    }
                }
                break;
            case 2:
                int i23 = i16;
                int i24 = i14;
                String book_id = ep4Var.getBook_id();
                if (book_id != null) {
                    String strK = ji1.k(i13 + 1, i12, i24 + 1, String.valueOf(i18));
                    if (i12 != 11001) {
                        String str18 = str12;
                        str8 = strK;
                        str7 = str18;
                        com.newleaf.app.android.victor.report.kissreport.c.j(lt8.a, "discover", book_id, null, null, i12, 0, ep4Var.tBookId(), null, str8, ep4Var.getBook_type() == 2, num2, ep4Var.reportInfo(), null, null, i23, i17, str13, 12460);
                    } else {
                        str7 = str12;
                        str8 = strK;
                    }
                    Activity activityD4 = os6.a.d();
                    AppCompatActivity appCompatActivity = activityD4 instanceof AppCompatActivity ? (AppCompatActivity) activityD4 : null;
                    if (ep4Var.isDirectShowBookDetailDialog() && appCompatActivity != null) {
                        w supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        com.newleaf.app.android.victor.hall.discover.dialog.b.a(appCompatActivity, supportFragmentManager, appCompatActivity.getLifecycle(), str7, book_id, i12, str8, ep4Var.reportInfo(), str14, null, 512);
                    } else {
                        LiveEventBus.get(EventBusConfigKt.EVENT_HALL_SHOW_BOOK_DETAIL).post(new ye4(book_id, i12, str8, ep4Var.reportInfo()));
                    }
                }
                break;
            case 3:
                int i25 = i14;
                String str19 = str11;
                String book_id2 = ep4Var.getBook_id();
                if (book_id2 != null) {
                    String strK2 = ji1.k(i13 + 1, i12, i25 + 1, String.valueOf(i18));
                    if (i12 != 11001) {
                        i11 = 2;
                        i10 = i16;
                        com.newleaf.app.android.victor.report.kissreport.c.j(lt8.a, "discover", book_id2, null, null, i12, 0, ep4Var.tBookId(), str9, strK2, ep4Var.getBook_type() == 2, num2, ep4Var.reportInfo(), null, null, i10, i17, str13, 12332);
                    } else {
                        i10 = i16;
                        i11 = 2;
                    }
                    Activity activityD5 = os6.a.d();
                    if (activityD5 != null) {
                        a.f(activityD5, ep4Var.getBook_id(), ep4Var.getBook_type(), null, 0L, lt8.a.a, false, i12, strK2, startPlay2, null, null, ep4Var.reportInfo(), false, i10, i17, str13, null, null, null, null, false, ep4Var.getMsgType() == i11 || str19.equals("activity_popup") || str19.equals("homeBanner"), 258193728);
                    }
                }
                break;
            case 4:
                Activity activityD6 = os6.a.d();
                if (activityD6 != null) {
                    ql4.D(activityD6, "discover", null, null, null, null, null, 0, str11, null, 1532);
                }
                break;
            case 5:
                Activity activityD7 = os6.a.d();
                if (activityD7 != null) {
                    int i26 = EarnRewardsActivity.H;
                    mf9.m(activityD7, "discover", null, 20);
                }
                break;
            case 6:
                Activity activityD8 = os6.a.d();
                int i27 = EpisodeVoteActivity.E;
                activityD8.getClass();
                sa2.G(activityD8, new kx9(ep4Var, str11, 2));
                break;
            case 7:
                Activity activityD9 = os6.a.d();
                int i28 = EpisodeVoteActivity.E;
                activityD9.getClass();
                sa2.G(activityD9, new h3b(str11, 13));
                break;
            case 8:
                Activity activityD10 = os6.a.d();
                if (activityD10 != null) {
                    int i29 = MyListActivity.E;
                    w34.z(activityD10, lt8.a.a, "");
                }
                break;
            case 9:
                Activity activityD11 = os6.a.d();
                if (activityD11 != null) {
                    int i30 = MyPropsManageActivity.E;
                    p57.l(activityD11, lt8.a.a, "");
                }
                break;
            case 10:
                Activity activityD12 = os6.a.d();
                if (activityD12 != null) {
                    int i31 = ActorDetailActivity.E;
                    String str20 = lt8.a.a;
                    String actorId = ep4Var.getActorId();
                    h36.p(activityD12, str20, actorId != null ? actorId : "", null, 56);
                }
                break;
            case 11:
                Activity activityD13 = os6.a.d();
                if (activityD13 != null) {
                    int i32 = MyFollowedActorActivity.G;
                    activityD13.startActivity(new Intent(activityD13, (Class<?>) MyFollowedActorActivity.class));
                }
                break;
            case 12:
                Activity activityD14 = os6.a.d();
                if (activityD14 != null) {
                    int i33 = EarnRewardsActivity.H;
                    mf9.m(activityD14, lt8.a.a, null, 28);
                }
                break;
            case 15:
                Activity activityD15 = os6.a.d();
                if (activityD15 != null) {
                    int i34 = PlantGrassSeriesDetailActivity.G;
                    String playListId = ep4Var.getPlayListId();
                    ol4.B(activityD15, str12, i16, playListId != null ? playListId : "");
                }
                break;
            case 16:
                Activity activityD16 = os6.a.d();
                if (activityD16 != null) {
                    int i35 = UgcPlaylistPublishActivity.E;
                    String playListId2 = ep4Var.getPlayListId();
                    k53.r(activityD16, str12, 1, playListId2 != null ? playListId2 : "");
                }
                break;
        }
    }
}
