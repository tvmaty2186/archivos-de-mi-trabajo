package defpackage;

import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import com.newleaf.app.android.victor.player.view.UnlockControlHelpView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ih1 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ ih1(int i2, Function0 function0) {
        this.a = i2;
        this.b = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        Function0 function0 = this.b;
        switch (i2) {
            case 0:
                ((ErrException) obj).getClass();
                function0.invoke();
                return Unit.a;
            case 1:
                function0.invoke();
                return Unit.a;
            case 2:
                return function0.invoke();
            case 3:
                ((Boolean) obj).getClass();
                Regex regex = EpisodePlayerActivity.c0;
                function0.invoke();
                return Unit.a;
            case 4:
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.a;
            case 5:
                ((ErrException) obj).getClass();
                function0.invoke();
                return Unit.a;
            case 6:
                function0.invoke();
                return Unit.a;
            case 7:
                if (!((Boolean) obj).booleanValue()) {
                    function0.invoke();
                }
                return Unit.a;
            case 8:
                ((g29) obj).getClass();
                return function0.invoke();
            case 9:
                obj.getClass();
                return function0.invoke();
            case 10:
                ((Boolean) obj).getClass();
                int i3 = UnlockControlHelpView.q;
                function0.invoke();
                return Unit.a;
            case 11:
                int i4 = UnlockControlHelpView.q;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.a;
            default:
                int i5 = UnlockControlHelpView.q;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.a;
        }
    }
}
