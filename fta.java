package defpackage;

import com.newleaf.app.android.victor.player.view.UnlockControlHelpView;
import com.newleaf.app.android.victor.player.view.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class fta implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ UnlockControlHelpView b;
    public final /* synthetic */ h c;
    public final /* synthetic */ Function0 d;

    public /* synthetic */ fta(UnlockControlHelpView unlockControlHelpView, h hVar, Function0 function0, int i2) {
        this.a = i2;
        this.b = unlockControlHelpView;
        this.c = hVar;
        this.d = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        Function0 function0 = this.d;
        h hVar = this.c;
        UnlockControlHelpView unlockControlHelpView = this.b;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        switch (i2) {
            case 0:
                int i3 = UnlockControlHelpView.q;
                if (!zBooleanValue || !unlockControlHelpView.F(hVar)) {
                    function0.invoke();
                }
                break;
            default:
                int i4 = UnlockControlHelpView.q;
                if (!zBooleanValue || !unlockControlHelpView.F(hVar)) {
                    function0.invoke();
                }
                break;
        }
        return Unit.a;
    }
}
