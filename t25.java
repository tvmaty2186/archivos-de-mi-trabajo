package defpackage;

import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.view.InteractUnlockControlHelpView;
import com.newleaf.app.android.victor.interackPlayer.viewmodel.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class t25 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ InteractUnlockControlHelpView b;

    public /* synthetic */ t25(InteractUnlockControlHelpView interactUnlockControlHelpView, a aVar) {
        this.a = 2;
        this.b = interactUnlockControlHelpView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        InteractEntity interactEntity;
        InteractEntity interactEntity2;
        int i2 = this.a;
        InteractUnlockControlHelpView interactUnlockControlHelpView = this.b;
        switch (i2) {
            case 0:
                a aVar = interactUnlockControlHelpView.c;
                if (aVar != null && (interactEntity = aVar.s) != null) {
                    interactUnlockControlHelpView.j(interactEntity);
                }
                break;
            case 1:
                a aVar2 = interactUnlockControlHelpView.c;
                if (aVar2 != null && (interactEntity2 = aVar2.s) != null) {
                    interactUnlockControlHelpView.j(interactEntity2);
                }
                break;
            case 2:
                int i3 = InteractUnlockControlHelpView.j;
                interactUnlockControlHelpView.i();
                break;
            case 3:
                int i4 = InteractUnlockControlHelpView.j;
                interactUnlockControlHelpView.a();
                break;
            default:
                if (interactUnlockControlHelpView.c != null) {
                    interactUnlockControlHelpView.i();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ t25(InteractUnlockControlHelpView interactUnlockControlHelpView, int i2) {
        this.a = i2;
        this.b = interactUnlockControlHelpView;
    }
}
