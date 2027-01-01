package defpackage;

import com.newleaf.app.android.victor.hall.discover.dialog.SameCastDialog;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.g;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class j49 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ SameCastDialog b;

    public /* synthetic */ j49(SameCastDialog sameCastDialog, int i2) {
        this.a = i2;
        this.b = sameCastDialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        SameCastDialog sameCastDialog = this.b;
        switch (i2) {
            case 0:
                ((g) sameCastDialog.p()).j(true);
                break;
            default:
                ((sl2) sameCastDialog.o()).t.requestLayout();
                ((sl2) sameCastDialog.o()).s.requestLayout();
                break;
        }
    }
}
