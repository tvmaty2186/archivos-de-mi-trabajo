package defpackage;

import android.content.DialogInterface;
import com.applovin.impl.l;
import com.crazymaple.reelshort.common.pay.BookRechargeDialog;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.dialog.TestDialogActivity;
import com.newleaf.app.android.victor.interackPlayer.fragment.PlayerContainerFragment;
import com.newleaf.app.android.victor.login.phone.BindPhoneActivity;
import com.newleaf.app.android.victor.login.phone.PhoneLoginActivity;
import com.newleaf.app.android.victor.login.phone.viewmodel.c;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.dialog.VipUpgradeDialog;
import com.newleaf.app.android.victor.player.newunlock.NewAdAndSubUnlockDialog;
import com.newleaf.app.android.victor.player.newunlock.NewRechargeDialog;
import com.newleaf.app.android.victor.player.newunlock.NewSubscribeUnlockDialog;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import com.newleaf.app.android.victor.vip.v2.VipMainActivityV2;
import com.newleaf.app.android.victor.vip.v2.a;
import com.vungle.ads.internal.presenter.w;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class y4 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y4(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                if (((i7a) ((b5) obj).o) != null) {
                    int i3 = TestDialogActivity.O;
                    Unit unit = Unit.a;
                }
                break;
            case 1:
                xe0 xe0Var = (xe0) obj;
                xe0Var.k = System.currentTimeMillis();
                k67 k67Var = xe0Var.f4558i;
                if (k67Var != null) {
                    k67Var.invoke();
                }
                xe0Var.q();
                HashMap map = nk2.a;
                nk2.a(xe0Var.f4557h).o();
                nk2.a(xe0Var.f4557h).s();
                break;
            case 2:
                int i4 = BindPhoneActivity.I;
                ((BindPhoneActivity) obj).finish();
                break;
            case 3:
                ((yt9) obj).h(null);
                break;
            case 4:
                ((BookRechargeDialog) obj).M();
                break;
            case 5:
                EpisodeEntity episodeEntity = (EpisodeEntity) obj;
                Regex regex = EpisodePlayerActivity.c0;
                String book_id = episodeEntity != null ? episodeEntity.getBook_id() : null;
                String chapter_id = episodeEntity != null ? episodeEntity.getChapter_id() : null;
                Integer numValueOf = episodeEntity != null ? Integer.valueOf(episodeEntity.getSerial_number()) : null;
                LiveEventBus.get("recharge_success").post(new fo8(book_id == null ? "" : book_id, chapter_id == null ? "" : chapter_id, "player_dialog", numValueOf != null ? numValueOf.intValue() : 0, true, "normal"));
                break;
            case 6:
                hta htaVar = ((NewAdAndSubUnlockDialog) obj).j;
                if (htaVar != null) {
                    htaVar.invoke(Boolean.FALSE);
                }
                break;
            case 7:
                ((NewRechargeDialog) obj).L(false);
                break;
            case 8:
                hta htaVar2 = ((NewSubscribeUnlockDialog) obj).j;
                if (htaVar2 != null) {
                    htaVar2.invoke(Boolean.FALSE);
                }
                break;
            case 9:
                ((so7) obj).c = null;
                break;
            case 10:
                PhoneLoginActivity phoneLoginActivity = (PhoneLoginActivity) obj;
                int i5 = PhoneLoginActivity.J;
                LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_SUCCESS).post(((c) phoneLoginActivity.D()).m);
                LiveEventBus.get(EventBusConfigKt.EVENT_LOGIN_SUCCESS_TOAST).post("phone_login");
                phoneLoginActivity.finish();
                break;
            case 11:
                PlayerContainerFragment playerContainerFragment = (PlayerContainerFragment) obj;
                mr6 mr6Var = ((sx7) playerContainerFragment.l()).l;
                Integer num = (Integer) mr6Var.getValue();
                int iIntValue = (num != null ? num.intValue() : 0) - 1;
                mr6Var.setValue(Integer.valueOf(iIntValue >= 0 ? iIntValue : 0));
                playerContainerFragment.K().d = true;
                break;
            case 12:
                if (((ic8) obj).p != null) {
                    int i6 = TestDialogActivity.O;
                    Unit unit2 = Unit.a;
                }
                break;
            case 13:
                sc8 sc8Var = (sc8) obj;
                Function0 function0 = sc8Var.n;
                if (function0 != null) {
                    function0.invoke();
                }
                Function0 function1 = sc8Var.p;
                if (function1 != null) {
                    function1.invoke();
                }
                break;
            case 14:
                Function0 function2 = ((cgb) ((w71) obj).j).g;
                if (function2 != null) {
                    function2.invoke();
                }
                break;
            case 15:
                VipMainActivityV2 vipMainActivityV2 = (VipMainActivityV2) obj;
                int i7 = VipMainActivityV2.W;
                xl0.b(new xl0(vipMainActivityV2), vipMainActivityV2, "store_scene_", 0, !Intrinsics.b(((a) vipMainActivityV2.D()).q, "story_vote"), Boolean.valueOf((Intrinsics.b(((a) vipMainActivityV2.D()).q, "novel") || Intrinsics.b(((a) vipMainActivityV2.D()).q, "comic")) ? false : true), new bhb(vipMainActivityV2, 2), 20);
                break;
            case 16:
                VipUpgradeDialog vipUpgradeDialog = (VipUpgradeDialog) obj;
                cta ctaVar = vipUpgradeDialog.p;
                if (ctaVar != null) {
                    ctaVar.invoke();
                }
                vipUpgradeDialog.dismissAllowingStateLoss();
                break;
            case 17:
                Function0 function3 = ((ejb) obj).k;
                if (function3 != null) {
                    function3.invoke();
                }
                break;
            case 18:
                pa3 pa3Var = (pa3) ((w71) obj).j;
                if (pa3Var != null) {
                    pa3Var.invoke();
                }
                break;
            case 19:
                ((com.applovin.impl.adview.a) obj).a(dialogInterface);
                break;
            case 20:
                ((l) obj).a(dialogInterface);
                break;
            default:
                w.a((w) obj, dialogInterface);
                break;
        }
    }
}
