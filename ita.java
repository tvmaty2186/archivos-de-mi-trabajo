package defpackage;

import com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$DialogShowScene;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.view.UnlockControlHelpView;
import com.newleaf.app.android.victor.player.view.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ita implements Function1 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ UnlockControlHelpView b;
    public final /* synthetic */ h c;

    public /* synthetic */ ita(h hVar, UnlockControlHelpView unlockControlHelpView) {
        this.c = hVar;
        this.b = unlockControlHelpView;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        final h hVar = this.c;
        final UnlockControlHelpView unlockControlHelpView = this.b;
        final boolean zBooleanValue = ((Boolean) obj).booleanValue();
        switch (i2) {
            case 0:
                int i3 = UnlockControlHelpView.q;
                if (zBooleanValue) {
                    EpisodeEntity episodeEntity = hVar.F;
                    if (episodeEntity != null) {
                        unlockControlHelpView.A(episodeEntity);
                    }
                } else {
                    unlockControlHelpView.e(new mta(unlockControlHelpView, hVar), 2);
                }
                break;
            default:
                int i4 = UnlockControlHelpView.q;
                if (zBooleanValue) {
                    unlockControlHelpView.C();
                } else {
                    unlockControlHelpView.e(new Function2() { // from class: pta
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                            int i5 = UnlockControlHelpView.q;
                            h hVar2 = hVar;
                            int unlock_process = hVar2.l1.getUnlock_process();
                            UnlockControlHelpView unlockControlHelpView2 = unlockControlHelpView;
                            unlockControlHelpView2.i(((unlock_process != 2 || unlockControlHelpView2.o) && !(hVar2.l1.getUnlock_process() == 1 && unlockControlHelpView2.o)) ? new VipLimitTimeDiscountManager$DialogShowScene[]{VipLimitTimeDiscountManager$DialogShowScene.CLOSE_CHARGE_PANEL, VipLimitTimeDiscountManager$DialogShowScene.BEFORE_UNLOCK_PANEL} : new VipLimitTimeDiscountManager$DialogShowScene[]{VipLimitTimeDiscountManager$DialogShowScene.CLOSE_FIRST_PROCESS_PANEL, VipLimitTimeDiscountManager$DialogShowScene.CLOSE_CHARGE_PANEL, VipLimitTimeDiscountManager$DialogShowScene.BEFORE_UNLOCK_PANEL}, new eta(zBooleanValue2, zBooleanValue, hVar2, unlockControlHelpView2));
                            return Unit.a;
                        }
                    }, 3);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ita(UnlockControlHelpView unlockControlHelpView, h hVar) {
        this.b = unlockControlHelpView;
        this.c = hVar;
    }
}
