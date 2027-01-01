package defpackage;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractClipEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewRechargeDialog;
import com.newleaf.app.android.victor.interackPlayer.viewmodel.a;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.newleaf.app.android.victor.profile.rewards.EarnRewardsActivity;
import com.newleaf.app.android.victor.profile.store.EnterStoreBookData;
import com.newleaf.app.android.victor.profile.store.StoreActivity;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class i15 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ InteractNewRechargeDialog b;

    public /* synthetic */ i15(InteractNewRechargeDialog interactNewRechargeDialog, int i2) {
        this.a = i2;
        this.b = interactNewRechargeDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AdReportInfo adReportInfo;
        AdReportInfo adReportInfoConvertToAdReportInfo;
        AdvUnlockEntity advUnlock;
        int i2 = this.a;
        InteractNewRechargeDialog interactNewRechargeDialog = this.b;
        switch (i2) {
            case 0:
                interactNewRechargeDialog.dismissAllowingStateLoss();
                return Unit.a;
            case 1:
                interactNewRechargeDialog.dismissAllowingStateLoss();
                return Unit.a;
            case 2:
                InteractEntity interactEntity = interactNewRechargeDialog.B().s;
                if (interactEntity != null) {
                    a.w(interactNewRechargeDialog.B(), interactEntity.getBook_id(), false, null, 28);
                }
                return Unit.a;
            case 3:
                interactNewRechargeDialog.K("reward_claim");
                int i3 = EarnRewardsActivity.H;
                Context context = interactNewRechargeDialog.getContext();
                context.getClass();
                mf9.p((AppCompatActivity) context, "player", 12);
                return Unit.a;
            case 4:
                InteractEntity interactEntity2 = interactNewRechargeDialog.B().s;
                if (interactEntity2 != null) {
                    interactNewRechargeDialog.K("iap_icon_click");
                    if (interactNewRechargeDialog.B().R.getUiStyle() == 0) {
                        c.S(lt8.a, "chap_play_scene", "book_store", interactEntity2.getBook_id(), interactEntity2.getChapter_id(), Integer.valueOf(interactNewRechargeDialog.B().u(interactEntity2.getChapter_id())), 0, 96);
                    }
                    int i4 = StoreActivity.E;
                    Context context2 = interactNewRechargeDialog.getContext();
                    context2.getClass();
                    AppCompatActivity appCompatActivity = (AppCompatActivity) context2;
                    EnterStoreBookData enterStoreBookData = new EnterStoreBookData(interactEntity2.getBook_id(), interactEntity2.getT_book_id(), interactEntity2.getChapter_id(), interactEntity2.getSerial_number());
                    int unlock_flow = interactNewRechargeDialog.B().R.getUnlock_flow();
                    String str = interactNewRechargeDialog.B().w;
                    String str2 = interactNewRechargeDialog.B().W;
                    String str3 = interactNewRechargeDialog.t;
                    InteractClipEntity interactClipEntity = interactNewRechargeDialog.B().t;
                    ql4.G(appCompatActivity, 102, "player", "store_from_fast_pay", enterStoreBookData, unlock_flow, str, "interact", str3, interactClipEntity != null ? interactClipEntity.getClip_id() : null, str2, interactNewRechargeDialog.B().R.getPay_mode(), "player");
                }
                return Unit.a;
            case 5:
                interactNewRechargeDialog.K("vip_icon_click");
                InteractEntity interactEntity3 = interactNewRechargeDialog.B().s;
                if (interactEntity3 != null) {
                    Context context3 = interactNewRechargeDialog.getContext();
                    context3.getClass();
                    ql4.E((AppCompatActivity) context3, "player", interactEntity3.getT_book_id(), interactEntity3.getBook_id(), interactEntity3.getChapter_id(), Integer.valueOf(interactEntity3.getSerial_number()), 111, interactNewRechargeDialog.B().w, interactEntity3.getReport(), interactNewRechargeDialog.B().R.getPay_mode(), "interact", VttCssStyle.STYLE_HAS_SHADOW_WIDTH);
                }
                return Unit.a;
            case 6:
                interactNewRechargeDialog.K("vip_more_show");
                return Unit.a;
            case 7:
                InteractEntity interactEntity4 = interactNewRechargeDialog.B().s;
                if (interactEntity4 != null) {
                    return interactEntity4.getAdvUnlock();
                }
                return null;
            case 8:
                InteractEntity interactEntity5 = interactNewRechargeDialog.B().s;
                if (interactEntity5 != null) {
                    a.w(interactNewRechargeDialog.B(), interactEntity5.getBook_id(), false, null, 28);
                }
                return Unit.a;
            case 9:
                InteractEntity interactEntity6 = interactNewRechargeDialog.B().s;
                if (interactEntity6 != null) {
                    interactNewRechargeDialog.K("iap_icon_click");
                    if (interactNewRechargeDialog.B().R.getUiStyle() == 0) {
                        c.S(lt8.a, "chap_play_scene", "book_store", interactEntity6.getBook_id(), interactEntity6.getChapter_id(), Integer.valueOf(interactNewRechargeDialog.B().u(interactEntity6.getChapter_id())), 0, 96);
                    }
                    int i5 = StoreActivity.E;
                    Context context4 = interactNewRechargeDialog.getContext();
                    context4.getClass();
                    AppCompatActivity appCompatActivity2 = (AppCompatActivity) context4;
                    EnterStoreBookData enterStoreBookData2 = new EnterStoreBookData(interactEntity6.getBook_id(), interactEntity6.getT_book_id(), interactEntity6.getChapter_id(), interactEntity6.getSerial_number());
                    int unlock_flow2 = interactNewRechargeDialog.B().R.getUnlock_flow();
                    String str4 = interactNewRechargeDialog.B().w;
                    String str5 = interactNewRechargeDialog.B().W;
                    String str6 = interactNewRechargeDialog.t;
                    InteractClipEntity interactClipEntity2 = interactNewRechargeDialog.B().t;
                    ql4.G(appCompatActivity2, 102, "player", "store_from_fast_pay", enterStoreBookData2, unlock_flow2, str4, "interact", str6, interactClipEntity2 != null ? interactClipEntity2.getClip_id() : null, str5, interactNewRechargeDialog.B().R.getPay_mode(), "player");
                }
                return Unit.a;
            case 10:
                interactNewRechargeDialog.K("vip_icon_click");
                InteractEntity interactEntity7 = interactNewRechargeDialog.B().s;
                if (interactEntity7 != null) {
                    Context context5 = interactNewRechargeDialog.getContext();
                    context5.getClass();
                    ql4.E((AppCompatActivity) context5, "player", interactEntity7.getT_book_id(), interactEntity7.getBook_id(), interactEntity7.getChapter_id(), Integer.valueOf(interactEntity7.getSerial_number()), 111, interactNewRechargeDialog.B().w, interactEntity7.getReport(), interactNewRechargeDialog.B().R.getPay_mode(), "interact", VttCssStyle.STYLE_HAS_SHADOW_WIDTH);
                }
                return Unit.a;
            case 11:
                InteractEntity interactEntity8 = interactNewRechargeDialog.B().s;
                if (interactEntity8 != null) {
                    return interactEntity8.getAdvUnlock();
                }
                return null;
            case 12:
                interactNewRechargeDialog.K("reward_claim");
                int i6 = EarnRewardsActivity.H;
                Context context6 = interactNewRechargeDialog.getContext();
                context6.getClass();
                mf9.p((AppCompatActivity) context6, "player", 12);
                return Unit.a;
            case 13:
                Context context7 = interactNewRechargeDialog.getContext();
                return new xc(context7 instanceof AppCompatActivity ? (AppCompatActivity) context7 : null);
            case 14:
                if (ji1.t()) {
                    return Unit.a;
                }
                interactNewRechargeDialog.B();
                Context context8 = interactNewRechargeDialog.getContext();
                AppCompatActivity appCompatActivity3 = context8 instanceof AppCompatActivity ? (AppCompatActivity) context8 : null;
                if (appCompatActivity3 != null) {
                    InteractEntity interactEntity9 = interactNewRechargeDialog.B().s;
                    List<Integer> adPriority = (interactEntity9 == null || (advUnlock = interactEntity9.getAdvUnlock()) == null) ? null : advUnlock.getAdPriority();
                    InteractEntity interactEntity10 = interactNewRechargeDialog.B().s;
                    xc xcVar = (xc) interactNewRechargeDialog.x.getValue();
                    String str7 = interactNewRechargeDialog.B().w;
                    if (str7 == null) {
                        str7 = "";
                    }
                    String str8 = str7;
                    uc ucVar = (uc) appCompatActivity3;
                    InteractEntity interactEntity11 = interactNewRechargeDialog.B().s;
                    if (interactEntity11 == null || (adReportInfoConvertToAdReportInfo = interactEntity11.convertToAdReportInfo()) == null) {
                        adReportInfo = null;
                    } else {
                        adReportInfoConvertToAdReportInfo.setBookType(2);
                        adReportInfoConvertToAdReportInfo.setLocation(20002);
                        adReportInfoConvertToAdReportInfo.setPlayTraceId(interactNewRechargeDialog.B().w);
                        adReportInfo = adReportInfoConvertToAdReportInfo;
                    }
                    gc1.l(appCompatActivity3, adPriority, interactEntity10, str8, xcVar, ucVar, adReportInfo, null);
                }
                interactNewRechargeDialog.K("ad_claim");
                return Unit.a;
            case 15:
                return new p15(interactNewRechargeDialog);
            case 16:
                interactNewRechargeDialog.dismissAllowingStateLoss();
                return Unit.a;
            case 17:
                interactNewRechargeDialog.Q();
                return Unit.a;
            default:
                xw5 xw5Var = interactNewRechargeDialog.f2089h;
                if (xw5Var != null) {
                    xw5Var.dismiss();
                }
                return Unit.a;
        }
    }
}
