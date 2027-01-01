package defpackage;

import com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$DialogShowScene;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.view.UnlockControlHelpView;
import com.newleaf.app.android.victor.player.view.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class mta implements Function2 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ h b;
    public final /* synthetic */ UnlockControlHelpView c;

    public /* synthetic */ mta(h hVar, UnlockControlHelpView unlockControlHelpView) {
        this.b = hVar;
        this.c = unlockControlHelpView;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.a;
        UnlockControlHelpView unlockControlHelpView = this.c;
        h hVar = this.b;
        switch (i2) {
            case 0:
                ((Boolean) obj2).getClass();
                int i3 = UnlockControlHelpView.q;
                unlockControlHelpView.i(new VipLimitTimeDiscountManager$DialogShowScene[]{VipLimitTimeDiscountManager$DialogShowScene.BEFORE_FIRST_PROCESS_PANEL, VipLimitTimeDiscountManager$DialogShowScene.BEFORE_CHARGE_PANEL}, new mta(hVar, unlockControlHelpView));
                break;
            default:
                ((Boolean) obj2).getClass();
                int i4 = UnlockControlHelpView.q;
                EpisodeEntity episodeEntity = hVar.F;
                if (episodeEntity != null) {
                    unlockControlHelpView.A(episodeEntity);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ mta(UnlockControlHelpView unlockControlHelpView, h hVar) {
        this.c = unlockControlHelpView;
        this.b = hVar;
    }
}
