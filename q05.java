package defpackage;

import com.newleaf.app.android.victor.interackPlayer.dialog.InteractCatalogDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class q05 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ InteractCatalogDialog b;

    public /* synthetic */ q05(InteractCatalogDialog interactCatalogDialog, int i2) {
        this.a = i2;
        this.b = interactCatalogDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        InteractCatalogDialog interactCatalogDialog = this.b;
        switch (i2) {
            case 0:
                interactCatalogDialog.dismissAllowingStateLoss();
                break;
            case 1:
                interactCatalogDialog.dismissAllowingStateLoss();
                break;
            case 2:
                jv7 jv7Var = interactCatalogDialog.w;
                if (jv7Var != null) {
                    jv7Var.invoke();
                }
                break;
            default:
                interactCatalogDialog.dismissAllowingStateLoss();
                break;
        }
        return Unit.a;
    }
}
