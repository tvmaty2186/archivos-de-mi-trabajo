package defpackage;

import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.rewards.bindemail.BindEmailCodeActivity;
import defpackage.cm0;
import defpackage.ki1;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class zl0 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BindEmailCodeActivity b;

    public /* synthetic */ zl0(BindEmailCodeActivity bindEmailCodeActivity, int i2) {
        this.a = i2;
        this.b = bindEmailCodeActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        final BindEmailCodeActivity bindEmailCodeActivity = this.b;
        switch (i2) {
            case 0:
                Lazy lazy = bindEmailCodeActivity.E;
                UIStatus uIStatus = (UIStatus) obj;
                int i3 = BindEmailCodeActivity.G;
                int i4 = uIStatus == null ? -1 : am0.$EnumSwitchMapping$0[uIStatus.ordinal()];
                if (i4 == 1) {
                    ((xw5) lazy.getValue()).show();
                } else if (i4 == 2) {
                    ((xw5) lazy.getValue()).dismiss();
                }
                break;
            case 1:
                int i5 = BindEmailCodeActivity.G;
                ((v69) obj).getClass();
                ((q6) bindEmailCodeActivity.C()).q.setBackground(BindEmailCodeActivity.K());
                break;
            case 2:
                String str = (String) obj;
                int i6 = BindEmailCodeActivity.G;
                str.getClass();
                if (!bindEmailCodeActivity.F) {
                    bindEmailCodeActivity.F = true;
                    ((cm0) bindEmailCodeActivity.D()).j((12 & 4) != 0 ? -1 : 1, "verify_page_input", ((cm0) bindEmailCodeActivity.D()).f458h, "");
                }
                if (str.length() > 0) {
                    TextView textView = ((q6) bindEmailCodeActivity.C()).w;
                    textView.getClass();
                    textView.setVisibility(8);
                }
                break;
            case 3:
                u23 u23Var = (u23) obj;
                int i7 = BindEmailCodeActivity.G;
                u23Var.getClass();
                u23Var.a(pq1.getColor(bindEmailCodeActivity, R.color.white));
                break;
            default:
                u23 u23Var2 = (u23) obj;
                int i8 = BindEmailCodeActivity.G;
                u23Var2.getClass();
                u23Var2.a(pq1.getColor(bindEmailCodeActivity, R.color.texticon_yellow_normal));
                Function0 function0 = new Function0() { // from class: com.newleaf.app.android.victor.rewards.bindemail.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i9 = BindEmailCodeActivity.G;
                        BindEmailCodeActivity bindEmailCodeActivity2 = bindEmailCodeActivity;
                        ki1.C(androidx.lifecycle.b.a(bindEmailCodeActivity2), null, null, new BindEmailCodeActivity$initView$2$4$2$1$1(bindEmailCodeActivity2, null), 3);
                        ((cm0) bindEmailCodeActivity2.D()).j((12 & 4) != 0 ? -1 : 1, "verify_page_resend", ((cm0) bindEmailCodeActivity2.D()).f458h, "");
                        return Unit.a;
                    }
                };
                u23Var2.c = true;
                u23Var2.d = function0;
                break;
        }
        return Unit.a;
    }
}
