package defpackage;

import android.content.DialogInterface;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewSubscribeUnlockDialog;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class s15 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ InteractNewSubscribeUnlockDialog b;

    public /* synthetic */ s15(InteractNewSubscribeUnlockDialog interactNewSubscribeUnlockDialog, int i2) {
        this.a = i2;
        this.b = interactNewSubscribeUnlockDialog;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i2 = this.a;
        InteractNewSubscribeUnlockDialog interactNewSubscribeUnlockDialog = this.b;
        switch (i2) {
            case 0:
                t25 t25Var = interactNewSubscribeUnlockDialog.j;
                if (t25Var != null) {
                    t25Var.invoke();
                }
                break;
            default:
                t25 t25Var2 = interactNewSubscribeUnlockDialog.j;
                if (t25Var2 != null) {
                    t25Var2.invoke();
                }
                break;
        }
    }
}
