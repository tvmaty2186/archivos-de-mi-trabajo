package defpackage;

import com.newleaf.app.android.victor.player.dialog.beforeComplete.BeforeCompleteRecommendDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class vi0 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BeforeCompleteRecommendDialog b;

    public /* synthetic */ vi0(BeforeCompleteRecommendDialog beforeCompleteRecommendDialog, int i2) {
        this.a = i2;
        this.b = beforeCompleteRecommendDialog;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        BeforeCompleteRecommendDialog beforeCompleteRecommendDialog = this.b;
        switch (i2) {
            case 0:
                ((v69) obj).getClass();
                beforeCompleteRecommendDialog.l();
                break;
            default:
                beforeCompleteRecommendDialog.dismissAllowingStateLoss();
                break;
        }
        return Unit.a;
    }
}
