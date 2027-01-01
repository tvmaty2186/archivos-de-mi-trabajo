package defpackage;

import android.view.View;
import com.newleaf.app.android.victor.share.ui.CustomShareDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class hy1 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ CustomShareDialog b;

    public /* synthetic */ hy1(CustomShareDialog customShareDialog, int i2) {
        this.a = i2;
        this.b = customShareDialog;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        View view;
        int i2 = this.a;
        CustomShareDialog customShareDialog = this.b;
        switch (i2) {
            case 0:
                ((v69) obj).getClass();
                int iM = customShareDialog.m(true);
                uj2 uj2Var = (uj2) customShareDialog.c;
                if (uj2Var != null && (view = uj2Var.d) != null) {
                    u8b.a(view, Integer.valueOf(iM), Integer.valueOf(goa.e(186.0f)));
                }
                break;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    CustomShareDialog.z(customShareDialog);
                }
                break;
            case 2:
                if (((Boolean) obj).booleanValue()) {
                    CustomShareDialog.z(customShareDialog);
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    CustomShareDialog.z(customShareDialog);
                }
                break;
        }
        return Unit.a;
    }
}
