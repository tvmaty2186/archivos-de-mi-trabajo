package defpackage;

import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.rewards.BindEmailActivity;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class rl0 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BindEmailActivity b;

    public /* synthetic */ rl0(BindEmailActivity bindEmailActivity, int i2) {
        this.a = i2;
        this.b = bindEmailActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        BindEmailActivity bindEmailActivity = this.b;
        switch (i2) {
            case 0:
                UIStatus uIStatus = (UIStatus) obj;
                int i3 = BindEmailActivity.G;
                UIStatus uIStatus2 = UIStatus.STATE_SHOW_LOADING;
                Lazy lazy = bindEmailActivity.E;
                if (uIStatus2 == uIStatus) {
                    ((xw5) lazy.getValue()).show();
                } else {
                    ((xw5) lazy.getValue()).dismiss();
                }
                break;
            case 1:
                BaseResp baseResp = (BaseResp) obj;
                int i4 = BindEmailActivity.G;
                int i5 = baseResp.code;
                if (i5 == 0) {
                    bindEmailActivity.F = true;
                    ConstraintLayout constraintLayout = ((p6) bindEmailActivity.C()).r;
                    constraintLayout.getClass();
                    constraintLayout.setVisibility(8);
                    ConstraintLayout constraintLayout2 = ((p6) bindEmailActivity.C()).q;
                    constraintLayout2.getClass();
                    constraintLayout2.setVisibility(0);
                    ((p6) bindEmailActivity.C()).B.setText(StringsKt.x0(((p6) bindEmailActivity.C()).s.getText().toString()).toString());
                } else if (i5 != 6100004) {
                    switch (i5) {
                        case 6200100:
                            rea.j(bindEmailActivity.getString(R.string.bind_email_error_tip2));
                            break;
                        case 6200101:
                            rea.j(bindEmailActivity.getString(R.string.bind_email_error_tip1));
                            break;
                        default:
                            rea.j(baseResp.msg);
                            break;
                    }
                } else {
                    rea.j(bindEmailActivity.getString(R.string.email_send_max_limit));
                }
                break;
            default:
                CharSequence charSequence = (CharSequence) obj;
                int i6 = BindEmailActivity.G;
                ((p6) bindEmailActivity.C()).D.setEnabled(charSequence != null && charSequence.length() > 0);
                TextView textView = ((p6) bindEmailActivity.C()).x;
                textView.getClass();
                textView.setVisibility(8);
                ((p6) bindEmailActivity.C()).s.setSelected(false);
                break;
        }
        return Unit.a;
    }
}
