package defpackage;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$DialogShowScene;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.newunlock.NewAdAndSubUnlockDialog;
import com.newleaf.app.android.victor.player.newunlock.NewRechargeDialog;
import com.newleaf.app.android.victor.player.newunlock.NewSubscribeUnlockDialog;
import com.newleaf.app.android.victor.player.view.UnlockControlHelpView;
import com.newleaf.app.android.victor.player.view.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class cta implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ UnlockControlHelpView b;

    public /* synthetic */ cta(UnlockControlHelpView unlockControlHelpView, int i2) {
        this.a = i2;
        this.b = unlockControlHelpView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        EpisodeEntity episodeEntity;
        EpisodeEntity episodeEntityL;
        int i2 = this.a;
        boolean zF = false;
        UnlockControlHelpView unlockControlHelpView = this.b;
        switch (i2) {
            case 0:
                int i3 = UnlockControlHelpView.q;
                unlockControlHelpView.C();
                return Unit.a;
            case 1:
                int i4 = UnlockControlHelpView.q;
                LiveEventBus.get("show_new_unlock").post("");
                unlockControlHelpView.j(false);
                return Unit.a;
            case 2:
                h hVar = unlockControlHelpView.d;
                if (hVar != null && hVar.F != null) {
                    NewSubscribeUnlockDialog newSubscribeUnlockDialog = unlockControlHelpView.f2255h;
                    if (newSubscribeUnlockDialog != null) {
                        newSubscribeUnlockDialog.r = false;
                        newSubscribeUnlockDialog.dismissAllowingStateLoss();
                    }
                    unlockControlHelpView.f2255h = null;
                    Unit unit = Unit.a;
                    zF = unlockControlHelpView.F(hVar);
                }
                return Boolean.valueOf(zF);
            case 3:
                return UnlockControlHelpView.c(unlockControlHelpView);
            case 4:
                h hVar2 = unlockControlHelpView.d;
                if (hVar2 != null && hVar2.F != null) {
                    NewAdAndSubUnlockDialog newAdAndSubUnlockDialog = unlockControlHelpView.f2256i;
                    if (newAdAndSubUnlockDialog != null) {
                        newAdAndSubUnlockDialog.f2209h = false;
                        newAdAndSubUnlockDialog.dismissAllowingStateLoss();
                    }
                    unlockControlHelpView.f2256i = null;
                    Unit unit2 = Unit.a;
                    zF = unlockControlHelpView.F(hVar2);
                }
                return Boolean.valueOf(zF);
            case 5:
                h hVar3 = unlockControlHelpView.d;
                if (hVar3 != null) {
                    hVar3.t0();
                }
                return Unit.a;
            case 6:
                h hVar4 = unlockControlHelpView.d;
                if (hVar4 != null && hVar4.F != null) {
                    NewRechargeDialog newRechargeDialog = unlockControlHelpView.f;
                    if (newRechargeDialog != null) {
                        newRechargeDialog.x = false;
                        newRechargeDialog.dismissAllowingStateLoss();
                    }
                    unlockControlHelpView.f = null;
                    Unit unit3 = Unit.a;
                    zF = unlockControlHelpView.F(hVar4);
                }
                return Boolean.valueOf(zF);
            case 7:
                h hVar5 = unlockControlHelpView.d;
                if (hVar5 != null && (episodeEntity = hVar5.F) != null) {
                    unlockControlHelpView.E(episodeEntity, false, false);
                }
                return Unit.a;
            case 8:
                return UnlockControlHelpView.b(unlockControlHelpView);
            case 9:
                int i5 = UnlockControlHelpView.q;
                unlockControlHelpView.i(new VipLimitTimeDiscountManager$DialogShowScene[]{VipLimitTimeDiscountManager$DialogShowScene.CLOSE_FIRST_PROCESS_PANEL, VipLimitTimeDiscountManager$DialogShowScene.CLOSE_CHARGE_PANEL}, new gta(unlockControlHelpView, 6));
                return Unit.a;
            case 10:
                unlockControlHelpView.k(unlockControlHelpView.d);
                return Unit.a;
            case 11:
                int i6 = UnlockControlHelpView.q;
                unlockControlHelpView.i(new VipLimitTimeDiscountManager$DialogShowScene[]{VipLimitTimeDiscountManager$DialogShowScene.CLOSE_FIRST_PROCESS_PANEL, VipLimitTimeDiscountManager$DialogShowScene.CLOSE_UNLOCK_PANEL}, new gta(unlockControlHelpView, 5));
                return Unit.a;
            case 12:
                int i7 = UnlockControlHelpView.q;
                unlockControlHelpView.C();
                return Unit.a;
            case 13:
                int i8 = UnlockControlHelpView.q;
                unlockControlHelpView.j(false);
                return Unit.a;
            case 14:
                if (unlockControlHelpView.d != null) {
                    unlockControlHelpView.C();
                }
                return Unit.a;
            case 15:
                h hVar6 = unlockControlHelpView.d;
                if (hVar6 != null && (episodeEntityL = hVar6.L()) != null) {
                    unlockControlHelpView.E(episodeEntityL, true, false);
                }
                return Unit.a;
            case 16:
                int i9 = UnlockControlHelpView.q;
                unlockControlHelpView.B();
                return Unit.a;
            case 17:
                int i10 = UnlockControlHelpView.q;
                unlockControlHelpView.y();
                return Unit.a;
            default:
                int i11 = UnlockControlHelpView.q;
                LiveEventBus.get("show_new_unlock").post("");
                unlockControlHelpView.j(false);
                return Unit.a;
        }
    }

    public /* synthetic */ cta(UnlockControlHelpView unlockControlHelpView, h hVar, int i2) {
        this.a = i2;
        this.b = unlockControlHelpView;
    }
}
