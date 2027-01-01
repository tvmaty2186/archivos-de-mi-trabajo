package defpackage;

import android.content.DialogInterface;
import com.newleaf.app.android.victor.dialog.TestDialogActivity;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class kk9 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ yt9 b;

    public /* synthetic */ kk9(yt9 yt9Var, int i2) {
        this.a = i2;
        this.b = yt9Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        int i2 = this.a;
        yt9 yt9Var = this.b;
        switch (i2) {
            case 0:
                yt9Var.h(null);
                break;
            case 1:
                yt9Var.h(null);
                break;
            default:
                int i3 = TestDialogActivity.O;
                yt9Var.h(null);
                break;
        }
    }
}
