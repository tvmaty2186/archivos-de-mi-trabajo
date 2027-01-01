package defpackage;

import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$DialogShowScene;
import com.newleaf.app.android.victor.marketing.a;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.view.UnlockControlHelpView;
import com.newleaf.app.android.victor.player.view.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class hta implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ UnlockControlHelpView b;

    public /* synthetic */ hta(UnlockControlHelpView unlockControlHelpView, int i2) {
        this.a = i2;
        this.b = unlockControlHelpView;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        EpisodeEntity episodeEntity;
        EpisodeEntity episodeEntity2;
        int popupBundleSwitch = 0;
        switch (this.a) {
            case 0:
                UnlockControlHelpView unlockControlHelpView = this.b;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                unlockControlHelpView.f2255h = null;
                Integer num = a.d;
                if (num == null || !Intrinsics.b(a.c, xxa.a.A())) {
                    UserInfo userInfoB = xxa.a.B();
                    if (userInfoB != null) {
                        popupBundleSwitch = userInfoB.getPopupBundleSwitch();
                    }
                } else {
                    popupBundleSwitch = num.intValue();
                }
                if (popupBundleSwitch == 1) {
                    unlockControlHelpView.x(105, !zBooleanValue, true, new VipLimitTimeDiscountManager$DialogShowScene[]{VipLimitTimeDiscountManager$DialogShowScene.CLOSE_FIRST_PROCESS_PANEL, VipLimitTimeDiscountManager$DialogShowScene.CLOSE_CHARGE_PANEL}, null, new hta(unlockControlHelpView, 5));
                    return Unit.a;
                }
                cta ctaVar = new cta(unlockControlHelpView, 9);
                if (zBooleanValue) {
                    ctaVar.invoke();
                } else {
                    unlockControlHelpView.g(ctaVar);
                }
                return Unit.a;
            case 1:
                UnlockControlHelpView unlockControlHelpView2 = this.b;
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                h hVar = unlockControlHelpView2.d;
                if (hVar != null && (episodeEntity = hVar.F) != null) {
                    unlockControlHelpView2.E(episodeEntity, true, zBooleanValue2);
                }
                return Unit.a;
            case 2:
                UnlockControlHelpView unlockControlHelpView3 = this.b;
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                unlockControlHelpView3.f2256i = null;
                Integer num2 = a.d;
                if (num2 == null || !Intrinsics.b(a.c, xxa.a.A())) {
                    UserInfo userInfoB2 = xxa.a.B();
                    if (userInfoB2 != null) {
                        popupBundleSwitch = userInfoB2.getPopupBundleSwitch();
                    }
                } else {
                    popupBundleSwitch = num2.intValue();
                }
                if (popupBundleSwitch == 1) {
                    unlockControlHelpView3.x(105, !zBooleanValue3, true, new VipLimitTimeDiscountManager$DialogShowScene[]{VipLimitTimeDiscountManager$DialogShowScene.CLOSE_FIRST_PROCESS_PANEL, VipLimitTimeDiscountManager$DialogShowScene.CLOSE_UNLOCK_PANEL}, null, new hta(unlockControlHelpView3, 6));
                    return Unit.a;
                }
                cta ctaVar2 = new cta(unlockControlHelpView3, 11);
                if (zBooleanValue3) {
                    ctaVar2.invoke();
                } else {
                    unlockControlHelpView3.g(ctaVar2);
                }
                return Unit.a;
            case 3:
                UnlockControlHelpView unlockControlHelpView4 = this.b;
                boolean zBooleanValue4 = ((Boolean) obj).booleanValue();
                h hVar2 = unlockControlHelpView4.d;
                if (hVar2 != null && (episodeEntity2 = hVar2.F) != null) {
                    unlockControlHelpView4.E(episodeEntity2, true, zBooleanValue4);
                }
                return Unit.a;
            case 4:
                return UnlockControlHelpView.a(this.b);
            case 5:
                UnlockControlHelpView unlockControlHelpView5 = this.b;
                ((Boolean) obj).getClass();
                int i2 = UnlockControlHelpView.q;
                unlockControlHelpView5.j(true);
                return Unit.a;
            default:
                UnlockControlHelpView unlockControlHelpView6 = this.b;
                ((Boolean) obj).getClass();
                int i3 = UnlockControlHelpView.q;
                unlockControlHelpView6.j(true);
                return Unit.a;
        }
    }
}
