package defpackage;

import android.view.View;
import com.newleaf.app.android.victor.login.email.v2.BindEmailActivityV3;
import com.newleaf.app.android.victor.login.email.v2.EnterEmailActivity;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ul0 implements View.OnFocusChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ w7 b;

    public /* synthetic */ ul0(w7 w7Var, int i2) {
        this.a = i2;
        this.b = w7Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int i2 = this.a;
        w7 w7Var = this.b;
        switch (i2) {
            case 0:
                int i3 = BindEmailActivityV3.F;
                w7Var.r.setSelected(z);
                break;
            default:
                int i4 = EnterEmailActivity.F;
                w7Var.r.setSelected(z);
                break;
        }
    }
}
