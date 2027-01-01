package defpackage;

import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewRechargeDialog;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class j15 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ InteractNewRechargeDialog b;

    public /* synthetic */ j15(InteractNewRechargeDialog interactNewRechargeDialog, int i2) {
        this.a = i2;
        this.b = interactNewRechargeDialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        InteractNewRechargeDialog interactNewRechargeDialog = this.b;
        switch (i2) {
            case 0:
                interactNewRechargeDialog.u();
                break;
            default:
                interactNewRechargeDialog.u();
                break;
        }
    }
}
