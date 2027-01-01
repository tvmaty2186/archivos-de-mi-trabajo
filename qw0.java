package defpackage;

import com.newleaf.app.android.victor.cmsrn.CMSReactActivity;
import com.newleaf.app.android.victor.view.LoadFailView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class qw0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ CMSReactActivity b;

    public /* synthetic */ qw0(CMSReactActivity cMSReactActivity, int i2) {
        this.a = i2;
        this.b = cMSReactActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LoadFailView loadFailView;
        int i2 = this.a;
        CMSReactActivity cMSReactActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = CMSReactActivity.L;
                cMSReactActivity.x().e();
                break;
            default:
                cx0 cx0Var = cMSReactActivity.I;
                if ((cx0Var == null || !cx0Var.d) && (loadFailView = cMSReactActivity.K) != null) {
                    loadFailView.f();
                }
                break;
        }
    }
}
