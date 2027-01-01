package defpackage;

import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$DialogShowScene;
import com.newleaf.app.android.victor.manager.a;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.view.UnlockControlHelpView;
import com.newleaf.app.android.victor.player.view.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class kta implements Function2 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ UnlockControlHelpView b;
    public final /* synthetic */ h c;
    public final /* synthetic */ EpisodeEntity d;

    public /* synthetic */ kta(h hVar, UnlockControlHelpView unlockControlHelpView, EpisodeEntity episodeEntity) {
        this.c = hVar;
        this.b = unlockControlHelpView;
        this.d = episodeEntity;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int popupBundleSwitch;
        int i2 = 2;
        switch (this.a) {
            case 0:
                h hVar = this.c;
                UnlockControlHelpView unlockControlHelpView = this.b;
                EpisodeEntity episodeEntity = this.d;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                int i3 = UnlockControlHelpView.q;
                a.b(hVar.l1);
                Integer num = com.newleaf.app.android.victor.marketing.a.d;
                if (num == null || !Intrinsics.b(com.newleaf.app.android.victor.marketing.a.c, xxa.a.A())) {
                    UserInfo userInfoB = xxa.a.B();
                    popupBundleSwitch = userInfoB != null ? userInfoB.getPopupBundleSwitch() : 0;
                } else {
                    popupBundleSwitch = num.intValue();
                }
                boolean z = popupBundleSwitch == 1;
                if (zBooleanValue2) {
                    if (z) {
                        unlockControlHelpView.l(hVar);
                    } else {
                        unlockControlHelpView.k(hVar);
                    }
                } else if (episodeEntity.getIs_lock() == 1 && z) {
                    Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                    unlockControlHelpView.x(105, !zBooleanValue, true, ((hVar.l1.getUnlock_process() != 2 || unlockControlHelpView.o) && !(hVar.l1.getUnlock_process() == 1 && unlockControlHelpView.o)) ? new VipLimitTimeDiscountManager$DialogShowScene[]{VipLimitTimeDiscountManager$DialogShowScene.CLOSE_CHARGE_PANEL, VipLimitTimeDiscountManager$DialogShowScene.BEFORE_UNLOCK_PANEL} : new VipLimitTimeDiscountManager$DialogShowScene[]{VipLimitTimeDiscountManager$DialogShowScene.CLOSE_FIRST_PROCESS_PANEL, VipLimitTimeDiscountManager$DialogShowScene.CLOSE_CHARGE_PANEL, VipLimitTimeDiscountManager$DialogShowScene.BEFORE_UNLOCK_PANEL}, new pr9(ref$BooleanRef, 12), new wd0(ref$BooleanRef, 24, unlockControlHelpView, hVar));
                } else if (episodeEntity.getIs_lock() == 1) {
                    dta dtaVar = new dta(unlockControlHelpView, hVar, i2);
                    if (zBooleanValue) {
                        dtaVar.invoke();
                    } else {
                        unlockControlHelpView.g(dtaVar);
                    }
                } else {
                    unlockControlHelpView.j(true);
                }
                break;
            default:
                UnlockControlHelpView unlockControlHelpView2 = this.b;
                h hVar2 = this.c;
                EpisodeEntity episodeEntity2 = this.d;
                ((Boolean) obj2).getClass();
                int i4 = UnlockControlHelpView.q;
                unlockControlHelpView2.i(((hVar2.l1.getUnlock_process() != 2 || unlockControlHelpView2.o) && !(hVar2.l1.getUnlock_process() == 1 && unlockControlHelpView2.o)) ? new VipLimitTimeDiscountManager$DialogShowScene[]{VipLimitTimeDiscountManager$DialogShowScene.BEFORE_CHARGE_PANEL} : new VipLimitTimeDiscountManager$DialogShowScene[]{VipLimitTimeDiscountManager$DialogShowScene.BEFORE_FIRST_PROCESS_PANEL, VipLimitTimeDiscountManager$DialogShowScene.BEFORE_CHARGE_PANEL}, new ee1(16, unlockControlHelpView2, episodeEntity2));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ kta(UnlockControlHelpView unlockControlHelpView, h hVar, EpisodeEntity episodeEntity) {
        this.b = unlockControlHelpView;
        this.c = hVar;
        this.d = episodeEntity;
    }
}
