package defpackage;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class yc0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ BaseBottomDialog b;

    public /* synthetic */ yc0(BaseBottomDialog baseBottomDialog, int i2) {
        this.a = i2;
        this.b = baseBottomDialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        BaseBottomDialog baseBottomDialog = this.b;
        switch (i2) {
            case 0:
                BaseBottomDialog.l(baseBottomDialog);
                break;
            default:
                BottomSheetBehavior bottomSheetBehavior = baseBottomDialog.b;
                if (bottomSheetBehavior != null) {
                    bottomSheetBehavior.N(3);
                }
                break;
        }
    }
}
