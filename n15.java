package defpackage;

import android.content.DialogInterface;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewRechargeDialog;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class n15 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ InteractNewRechargeDialog b;

    public /* synthetic */ n15(InteractNewRechargeDialog interactNewRechargeDialog, int i2) {
        this.a = i2;
        this.b = interactNewRechargeDialog;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i2 = this.a;
        InteractNewRechargeDialog interactNewRechargeDialog = this.b;
        switch (i2) {
            case 0:
                interactNewRechargeDialog.Q();
                break;
            default:
                interactNewRechargeDialog.Q();
                break;
        }
    }
}
