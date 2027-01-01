package defpackage;

import android.view.View;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.login.email.v2.EmailLoginActivityV2;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class r63 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ EmailLoginActivityV2 b;

    public /* synthetic */ r63(EmailLoginActivityV2 emailLoginActivityV2, int i2) {
        this.a = i2;
        this.b = emailLoginActivityV2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        EmailLoginActivityV2 emailLoginActivityV2 = this.b;
        switch (i2) {
            case 0:
                int i3 = EmailLoginActivityV2.F;
                ((v69) obj).getClass();
                try {
                    View view = ((r7) emailLoginActivityV2.C()).q;
                    view.getClass();
                    yzb.J(view);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            case 1:
                Lazy lazy = emailLoginActivityV2.E;
                UIStatus uIStatus = (UIStatus) obj;
                int i4 = EmailLoginActivityV2.F;
                int i5 = uIStatus == null ? -1 : t63.$EnumSwitchMapping$0[uIStatus.ordinal()];
                if (i5 == 1) {
                    ((xw5) lazy.getValue()).show();
                } else if (i5 == 2) {
                    ((xw5) lazy.getValue()).dismiss();
                }
                break;
            default:
                String str = (String) obj;
                int i6 = EmailLoginActivityV2.F;
                str.getClass();
                if (str.length() == 0) {
                    ((r7) emailLoginActivityV2.C()).y.setTextColor(pq1.getColor(emailLoginActivityV2, R.color.texticon_tertiary));
                    TextView textView = ((r7) emailLoginActivityV2.C()).y;
                    textView.getClass();
                    textView.setVisibility(8);
                    ((r7) emailLoginActivityV2.C()).y.setText(emailLoginActivityV2.getString(R.string.email_password_rules));
                } else {
                    ((r7) emailLoginActivityV2.C()).y.setTextColor(pq1.getColor(emailLoginActivityV2, R.color.texticon_brand_normal));
                    TextView textView2 = ((r7) emailLoginActivityV2.C()).y;
                    textView2.getClass();
                    textView2.setVisibility(0);
                    ((r7) emailLoginActivityV2.C()).y.setText(str);
                }
                break;
        }
        return Unit.a;
    }
}
