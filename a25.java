package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.interackPlayer.InteractPlayerActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a25 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ InteractPlayerActivity b;

    public /* synthetic */ a25(InteractPlayerActivity interactPlayerActivity, int i2) {
        this.a = i2;
        this.b = interactPlayerActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        InteractPlayerActivity interactPlayerActivity = this.b;
        switch (i2) {
            case 0:
                Regex regex = InteractPlayerActivity.X;
                ((vd7) obj).getClass();
                interactPlayerActivity.M();
                break;
            default:
                Boolean bool = interactPlayerActivity.U;
                boolean z = ((n07) obj).b;
                if (!Intrinsics.b(bool, Boolean.valueOf(z))) {
                    interactPlayerActivity.U = Boolean.valueOf(z);
                    if (!z) {
                        rea.g(R.string.no_network_check_network);
                    }
                }
                break;
        }
        return Unit.a;
    }
}
