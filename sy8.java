package defpackage;

import com.newleaf.app.android.victor.dialog.RewardGuideDialog;
import java.util.Arrays;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class sy8 implements jc7 {
    public final /* synthetic */ Ref$IntRef a;
    public final /* synthetic */ RewardGuideDialog b;
    public final /* synthetic */ String c;

    public sy8(Ref$IntRef ref$IntRef, RewardGuideDialog rewardGuideDialog, String str) {
        this.a = ref$IntRef;
        this.b = rewardGuideDialog;
        this.c = str;
    }

    @Override // defpackage.jc7
    public final void onChanged(Object obj) {
        bt1 bt1Var;
        ((Number) obj).intValue();
        Ref$IntRef ref$IntRef = this.a;
        int i2 = ref$IntRef.element;
        RewardGuideDialog rewardGuideDialog = this.b;
        if (i2 < 0) {
            ab6 ab6Var = ct1.a;
            if (ab6Var.B().containsKey(1000)) {
                bt1Var = (bt1) js1.g(1000, ab6Var.B());
            } else {
                bt1Var = new bt1(1000);
                ab6Var.B().put(1000, bt1Var);
            }
            bt1Var.d(this);
            if (rewardGuideDialog.isAdded()) {
                rewardGuideDialog.dismissAllowingStateLoss();
            }
            rewardGuideDialog.J("auto_close");
        }
        ((im2) rewardGuideDialog.o()).v.setText(String.format(this.c, Arrays.copyOf(new Object[]{Integer.valueOf(ref$IntRef.element)}, 1)));
        ref$IntRef.element--;
    }
}
