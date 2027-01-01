package defpackage;

import android.os.CountDownTimer;
import com.newleaf.app.android.victor.dialog.TargetGuideDialog;
import com.newleaf.app.android.victor.report.kissreport.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class mc1 extends CountDownTimer {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mc1(nc1 nc1Var) {
        super(6000L, 1000L);
        this.b = nc1Var;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                nc1 nc1Var = (nc1) obj;
                nc1Var.l = 0;
                nc1.p(nc1Var);
                CountDownTimer countDownTimer = nc1Var.k;
                if (countDownTimer != null) {
                    countDownTimer.cancel();
                }
                r55 r55Var = nc1Var.j;
                if (r55Var != null) {
                    r55Var.invoke();
                }
                nc1Var.k = null;
                c.i0(lt8.a, "close", "unlock_reward_popup", "main_scene", "player", null, 48);
                break;
            default:
                TargetGuideDialog targetGuideDialog = (TargetGuideDialog) obj;
                targetGuideDialog.F(0);
                targetGuideDialog.dismissAllowingStateLoss();
                break;
        }
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                nc1 nc1Var = (nc1) obj;
                nc1Var.l = (int) (j / 1000);
                nc1.p(nc1Var);
                break;
            default:
                ((TargetGuideDialog) obj).F((int) Math.ceil(j / 1000.0d));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mc1(TargetGuideDialog targetGuideDialog, long j) {
        super(j, 1000L);
        this.b = targetGuideDialog;
    }
}
