package defpackage;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.newunlock.NewRechargeDialog;
import com.newleaf.app.android.victor.player.view.UnlockControlHelpView;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.profile.rewards.EarnRewardsActivity;
import com.newleaf.app.android.victor.profile.store.EnterStoreBookData;
import com.newleaf.app.android.victor.profile.store.StoreActivity;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class q47 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NewRechargeDialog b;

    public /* synthetic */ q47(NewRechargeDialog newRechargeDialog, int i2) {
        this.a = i2;
        this.b = newRechargeDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AdReportInfo adReportInfo;
        AdReportInfo adReportInfoConvertToAdReportInfo;
        AdvUnlockEntity advUnlock;
        int i2 = this.a;
        int i3 = 3;
        NewRechargeDialog newRechargeDialog = this.b;
        switch (i2) {
            case 0:
                Context context = newRechargeDialog.getContext();
                return new xc(context instanceof AppCompatActivity ? (AppCompatActivity) context : null);
            case 1:
                EpisodeEntity episodeEntity = newRechargeDialog.A().F;
                if (episodeEntity != null) {
                    return episodeEntity.getAdvUnlock();
                }
                return null;
            case 2:
                newRechargeDialog.J("reward_claim");
                int i4 = EarnRewardsActivity.H;
                Context context2 = newRechargeDialog.getContext();
                context2.getClass();
                mf9.p((AppCompatActivity) context2, "player", 12);
                return Unit.a;
            case 3:
                EpisodeEntity episodeEntity2 = newRechargeDialog.A().F;
                if (episodeEntity2 != null) {
                    h.V(newRechargeDialog.A(), episodeEntity2.getBook_id(), false, null, null, 0, 60);
                }
                return Unit.a;
            case 4:
                EpisodeEntity episodeEntity3 = newRechargeDialog.A().F;
                if (episodeEntity3 != null) {
                    int uiStyle = newRechargeDialog.A().l1.getUiStyle();
                    if (uiStyle == 0) {
                        newRechargeDialog.J("iap_icon_click");
                        c.S(lt8.a, "chap_play_scene", "book_store", episodeEntity3.getBook_id(), episodeEntity3.getChapter_id(), Integer.valueOf(newRechargeDialog.A().T(episodeEntity3.getChapter_id())), 0, 96);
                    } else if (uiStyle == 1 || uiStyle == 2) {
                        newRechargeDialog.J("iap_icon_click");
                    } else if (uiStyle == 3) {
                        newRechargeDialog.J("jump_store_bth_click");
                    }
                    int i5 = StoreActivity.E;
                    Context context3 = newRechargeDialog.getContext();
                    context3.getClass();
                    ql4.G((AppCompatActivity) context3, 102, "player", "store_from_fast_pay", new EnterStoreBookData(episodeEntity3.getBook_id(), episodeEntity3.getT_book_id(), episodeEntity3.getChapter_id(), episodeEntity3.getSerial_number()), newRechargeDialog.A().l1.getUnlock_flow(), newRechargeDialog.A().R0, (768 & 128) != 0 ? "" : null, "", "", newRechargeDialog.A().x1, newRechargeDialog.A().l1.getPay_mode(), "player");
                }
                return Unit.a;
            case 5:
                newRechargeDialog.J("vip_icon_click");
                EpisodeEntity episodeEntity4 = newRechargeDialog.A().F;
                if (episodeEntity4 != null) {
                    Context context4 = newRechargeDialog.getContext();
                    context4.getClass();
                    ql4.E((AppCompatActivity) context4, "player", episodeEntity4.getT_book_id(), episodeEntity4.getBook_id(), episodeEntity4.getChapter_id(), Integer.valueOf(episodeEntity4.getSerial_number()), 111, newRechargeDialog.A().R0, episodeEntity4.getReport(), newRechargeDialog.A().l1.getPay_mode(), null, 1024);
                }
                return Unit.a;
            case 6:
                newRechargeDialog.J("vip_more_show");
                return Unit.a;
            case 7:
                newRechargeDialog.dismissAllowingStateLoss();
                return Unit.a;
            case 8:
                EpisodeEntity episodeEntity5 = newRechargeDialog.A().F;
                if (episodeEntity5 != null) {
                    h.V(newRechargeDialog.A(), episodeEntity5.getBook_id(), true, new t47(newRechargeDialog, i3), null, 0, 52);
                }
                return Unit.a;
            case 9:
                newRechargeDialog.dismissAllowingStateLoss();
                return Unit.a;
            case 10:
                if (ji1.t()) {
                    return Unit.a;
                }
                newRechargeDialog.A();
                Context context5 = newRechargeDialog.getContext();
                AppCompatActivity appCompatActivity = context5 instanceof AppCompatActivity ? (AppCompatActivity) context5 : null;
                if (appCompatActivity != null) {
                    EpisodeEntity episodeEntity6 = newRechargeDialog.A().F;
                    List<Integer> adPriority = (episodeEntity6 == null || (advUnlock = episodeEntity6.getAdvUnlock()) == null) ? null : advUnlock.getAdPriority();
                    EpisodeEntity episodeEntity7 = newRechargeDialog.A().F;
                    xc xcVar = (xc) newRechargeDialog.t.getValue();
                    String str = newRechargeDialog.A().R0;
                    uc ucVar = (uc) appCompatActivity;
                    ki kiVarE = newRechargeDialog.A().W().e();
                    EpisodeEntity episodeEntity8 = newRechargeDialog.A().F;
                    if (episodeEntity8 == null || (adReportInfoConvertToAdReportInfo = episodeEntity8.convertToAdReportInfo()) == null) {
                        adReportInfo = null;
                    } else {
                        adReportInfoConvertToAdReportInfo.setLocation(20002);
                        adReportInfoConvertToAdReportInfo.setPlayTraceId(newRechargeDialog.A().R0);
                        PlayletEntity playletEntity = newRechargeDialog.A().E;
                        adReportInfoConvertToAdReportInfo.setConvertFree(playletEntity != null ? playletEntity.getConvert_free() : 0);
                        adReportInfo = adReportInfoConvertToAdReportInfo;
                    }
                    gc1.l(appCompatActivity, adPriority, episodeEntity7, str, xcVar, ucVar, adReportInfo, kiVarE);
                }
                newRechargeDialog.J("ad_claim");
                return Unit.a;
            case 11:
                newRechargeDialog.A().y1 = true;
                return Unit.a;
            case 12:
                cta ctaVar = newRechargeDialog.l;
                return Boolean.valueOf(ctaVar != null ? ((Boolean) ctaVar.invoke()).booleanValue() : false);
            case 13:
                return new u47(newRechargeDialog);
            case 14:
                newRechargeDialog.L(false);
                return Unit.a;
            default:
                int i6 = UnlockControlHelpView.q;
                newRechargeDialog.g = null;
                a86.b();
                return Unit.a;
        }
    }
}
