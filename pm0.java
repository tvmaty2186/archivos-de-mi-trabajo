package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.login.phone.dialog.BindPhoneErrorDialog$State;
import kotlin.Lazy;
import kotlin.a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class pm0 extends td0 {
    public static final /* synthetic */ int m = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final BindPhoneErrorDialog$State f3893h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3894i;
    public final String j;
    public Function1 k;
    public final Lazy l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pm0(Context context, BindPhoneErrorDialog$State bindPhoneErrorDialog$State, String str, String str2) {
        super(context, R.style.commonDialog);
        context.getClass();
        bindPhoneErrorDialog$State.getClass();
        this.f3893h = bindPhoneErrorDialog$State;
        this.f3894i = str;
        this.j = str2;
        this.l = a.b(new a5(this, 2));
    }

    @Override // defpackage.td0
    public final void h() {
        o(343, 0);
    }

    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Lazy lazy = this.l;
        if (((aj2) lazy.getValue()) != null) {
            aj2 aj2Var = (aj2) lazy.getValue();
            int i2 = om0.$EnumSwitchMapping$0[this.f3893h.ordinal()];
            String str = this.j;
            String str2 = this.f3894i;
            if (i2 == 1) {
                aj2Var.q.setImageResource(R.drawable.icon_phone_login_dialog_success);
                AppCompatTextView appCompatTextView = aj2Var.s;
                if (str2 == null) {
                    str2 = "";
                }
                appCompatTextView.setText(str2);
                AppCompatTextView appCompatTextView2 = aj2Var.r;
                if (str == null) {
                    str = "";
                }
                appCompatTextView2.setText(str);
            } else {
                if (i2 != 2) {
                    l2c.g();
                    return;
                }
                aj2Var.q.setImageResource(R.drawable.icon_phone_login_dialog_error);
                AppCompatTextView appCompatTextView3 = aj2Var.s;
                if (str2 == null) {
                    str2 = "";
                }
                appCompatTextView3.setText(str2);
                AppCompatTextView appCompatTextView4 = aj2Var.r;
                if (str == null) {
                    str = "";
                }
                appCompatTextView4.setText(str);
            }
            goa.n(new qd0(this, 5), aj2Var.r);
            o(343, 0);
        }
    }
}
