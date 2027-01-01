package defpackage;

import com.newleaf.app.android.victor.hall.discover.floating.RewardFloatingView;
import com.newleaf.app.android.victor.player.view.UnlockControlHelpView;
import java.io.File;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class nr implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ nr(int i2, Function0 function0) {
        this.a = i2;
        this.b = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object objH;
        int i2 = this.a;
        Function0 function0 = this.b;
        switch (i2) {
            case 0:
                try {
                    px8 px8Var = Result.Companion;
                    objH = Result.m806constructorimpl(function0.invoke());
                    break;
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th);
                }
                if (Result.m812isFailureimpl(objH)) {
                    objH = null;
                }
                return (File) objH;
            case 1:
                function0.invoke();
                return Unit.a;
            case 2:
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.a;
            case 3:
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.a;
            case 4:
                function0.invoke();
                return Unit.a;
            case 5:
                function0.invoke();
                return Unit.a;
            case 6:
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.a;
            case 7:
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.a;
            case 8:
                int i3 = RewardFloatingView.F;
                function0.invoke();
                return Unit.a;
            case 9:
                function0.invoke();
                return Unit.a;
            default:
                int i4 = UnlockControlHelpView.q;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.a;
        }
    }
}
