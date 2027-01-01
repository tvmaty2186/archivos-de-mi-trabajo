package defpackage;

import com.newleaf.app.android.victor.hall.discover.dialog.SameTagDialog;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.h;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class l49 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ SameTagDialog b;

    public /* synthetic */ l49(SameTagDialog sameTagDialog, int i2) {
        this.a = i2;
        this.b = sameTagDialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        SameTagDialog sameTagDialog = this.b;
        switch (i2) {
            case 0:
                ((h) sameTagDialog.p()).j(true);
                break;
            case 1:
                ((tl2) sameTagDialog.o()).t.requestLayout();
                ((tl2) sameTagDialog.o()).s.requestLayout();
                break;
            default:
                ((tl2) sameTagDialog.o()).t.r(true);
                break;
        }
    }
}
