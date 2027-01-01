package defpackage;

import android.content.DialogInterface;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewAdAndSubUnlockDialog;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b15 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ InteractNewAdAndSubUnlockDialog b;

    public /* synthetic */ b15(InteractNewAdAndSubUnlockDialog interactNewAdAndSubUnlockDialog, int i2) {
        this.a = i2;
        this.b = interactNewAdAndSubUnlockDialog;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i2 = this.a;
        InteractNewAdAndSubUnlockDialog interactNewAdAndSubUnlockDialog = this.b;
        switch (i2) {
            case 0:
                t25 t25Var = interactNewAdAndSubUnlockDialog.f2086i;
                if (t25Var != null) {
                    t25Var.invoke();
                }
                break;
            default:
                t25 t25Var2 = interactNewAdAndSubUnlockDialog.f2086i;
                if (t25Var2 != null) {
                    t25Var2.invoke();
                }
                break;
        }
    }
}
