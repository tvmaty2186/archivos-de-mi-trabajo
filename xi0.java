package defpackage;

import android.content.DialogInterface;
import com.newleaf.app.android.victor.dialog.BindEmailDialog;
import com.newleaf.app.android.victor.player.dialog.beforeComplete.BeforeCompleteRecommendDialog;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class xi0 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xi0(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((BeforeCompleteRecommendDialog) obj).z("close", null);
                break;
            case 1:
                BindEmailDialog bindEmailDialog = (BindEmailDialog) obj;
                lt8.a.e(null, "close", bindEmailDialog.f1949i, bindEmailDialog.j);
                break;
            default:
                ((qv7) obj).invoke();
                break;
        }
    }
}
