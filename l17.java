package defpackage;

import android.content.DialogInterface;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.player.newunlock.NewAdAndSubUnlockDialog;
import com.newleaf.app.android.victor.player.newunlock.NewRechargeDialog;
import com.newleaf.app.android.victor.player.newunlock.NewSubscribeUnlockDialog;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class l17 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ BaseBottomDialog c;

    public /* synthetic */ l17(int i2, BaseBottomDialog baseBottomDialog, boolean z) {
        this.a = i2;
        this.c = baseBottomDialog;
        this.b = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i2 = this.a;
        boolean z = this.b;
        BaseBottomDialog baseBottomDialog = this.c;
        switch (i2) {
            case 0:
                hta htaVar = ((NewAdAndSubUnlockDialog) baseBottomDialog).j;
                if (htaVar != null) {
                    htaVar.invoke(Boolean.valueOf(!z));
                }
                break;
            case 1:
                ((NewRechargeDialog) baseBottomDialog).L(!z);
                break;
            default:
                hta htaVar2 = ((NewSubscribeUnlockDialog) baseBottomDialog).j;
                if (htaVar2 != null) {
                    htaVar2.invoke(Boolean.valueOf(!z));
                }
                break;
        }
    }
}
