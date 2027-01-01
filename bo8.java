package defpackage;

import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.newleaf.app.android.victor.paylib.dialog.RechargeMethodV2Dialog;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class bo8 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ RechargeMethodV2Dialog b;

    public /* synthetic */ bo8(RechargeMethodV2Dialog rechargeMethodV2Dialog, int i2) {
        this.a = i2;
        this.b = rechargeMethodV2Dialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        RechargeMethodV2Dialog rechargeMethodV2Dialog = this.b;
        switch (i2) {
            case 0:
                rechargeMethodV2Dialog.I();
                BottomSheetBehavior bottomSheetBehavior = rechargeMethodV2Dialog.b;
                if (bottomSheetBehavior != null) {
                    bottomSheetBehavior.N(3);
                }
                break;
            case 1:
                FragmentActivity activity = rechargeMethodV2Dialog.getActivity();
                if (activity == null || !u8b.m(activity)) {
                    rechargeMethodV2Dialog.m(false);
                }
                rechargeMethodV2Dialog.I();
                break;
            default:
                rechargeMethodV2Dialog.u();
                break;
        }
    }
}
