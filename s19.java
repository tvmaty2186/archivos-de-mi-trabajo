package defpackage;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$State;
import com.newleaf.app.android.victor.login.rstvauth.RstvAuthActivity;
import com.newleaf.app.android.victor.login.rstvauth.RstvAuthViewModel;
import com.newleaf.app.android.victor.login.rstvauth.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class s19 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ RstvAuthActivity b;

    public /* synthetic */ s19(RstvAuthActivity rstvAuthActivity, int i2) {
        this.a = i2;
        this.b = rstvAuthActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        RstvAuthActivity rstvAuthActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = RstvAuthActivity.I;
                rstvAuthActivity.M();
                c cVar = (c) ((RstvAuthViewModel) rstvAuthActivity.D()).g.getValue();
                boolean z = false;
                if (cVar != null && cVar.f) {
                    z = true;
                }
                rstvAuthActivity.N(z);
                rstvAuthActivity.K();
                break;
            default:
                int i4 = RstvAuthActivity.I;
                if (!rstvAuthActivity.isFinishing() && !rstvAuthActivity.isDestroyed() && !rstvAuthActivity.isChangingConfigurations() && !rstvAuthActivity.F) {
                    ps6 ps6Var = os6.a;
                    Activity activity = ps6Var.c;
                    FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
                    if (fragmentActivity != null && ps6Var.h() && fragmentActivity != rstvAuthActivity && fragmentActivity.getTaskId() == rstvAuthActivity.getTaskId() && !fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed() && ps6Var.b.contains(fragmentActivity) && fragmentActivity.getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED)) {
                        Intent intent = new Intent(fragmentActivity, (Class<?>) RstvAuthActivity.class);
                        intent.addFlags(537001984);
                        fragmentActivity.startActivity(intent);
                    }
                    break;
                }
                break;
        }
    }
}
