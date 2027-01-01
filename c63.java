package defpackage;

import android.view.View;
import android.widget.TextView;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.login.email.v2.EmailCodeActivity;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class c63 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ EmailCodeActivity b;

    public /* synthetic */ c63(EmailCodeActivity emailCodeActivity, int i2) {
        this.a = i2;
        this.b = emailCodeActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        EmailCodeActivity emailCodeActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = EmailCodeActivity.G;
                ((v69) obj).getClass();
                try {
                    View view = ((n7) emailCodeActivity.C()).q;
                    view.getClass();
                    yzb.J(view);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            case 1:
                String str = (String) obj;
                int i4 = EmailCodeActivity.G;
                str.getClass();
                if (str.length() > 0) {
                    TextView textView = ((n7) emailCodeActivity.C()).w;
                    textView.getClass();
                    textView.setVisibility(8);
                }
                break;
            default:
                Lazy lazy = emailCodeActivity.E;
                UIStatus uIStatus = (UIStatus) obj;
                int i5 = EmailCodeActivity.G;
                int i6 = uIStatus == null ? -1 : e63.$EnumSwitchMapping$0[uIStatus.ordinal()];
                if (i6 == 1) {
                    ((xw5) lazy.getValue()).show();
                } else if (i6 == 2) {
                    ((xw5) lazy.getValue()).dismiss();
                }
                break;
        }
        return Unit.a;
    }
}
