package defpackage;

import android.text.Editable;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.dialog.BindEmailDialog;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class fm0 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BindEmailDialog b;

    public /* synthetic */ fm0(BindEmailDialog bindEmailDialog, int i2) {
        this.a = i2;
        this.b = bindEmailDialog;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        BindEmailDialog bindEmailDialog = this.b;
        switch (i2) {
            case 0:
                Editable text = ((zi2) bindEmailDialog.o()).r.getText();
                CharSequence charSequenceX0 = text != null ? StringsKt.x0(text) : null;
                if (charSequenceX0 == null || charSequenceX0.length() == 0) {
                    ((zi2) bindEmailDialog.o()).w.setEnabled(false);
                    View view = ((zi2) bindEmailDialog.o()).y;
                    view.getClass();
                    view.setVisibility(0);
                    AppCompatTextView appCompatTextView = ((zi2) bindEmailDialog.o()).v;
                    appCompatTextView.getClass();
                    appCompatTextView.setVisibility(4);
                } else {
                    if (!bindEmailDialog.k) {
                        bindEmailDialog.k = true;
                        lt8.a.e(null, "filling", bindEmailDialog.f1949i, bindEmailDialog.j);
                    }
                    ((zi2) bindEmailDialog.o()).w.setEnabled(true);
                    View view2 = ((zi2) bindEmailDialog.o()).y;
                    view2.getClass();
                    view2.setVisibility(8);
                }
                break;
            case 1:
                UIStatus uIStatus = (UIStatus) obj;
                UIStatus uIStatus2 = UIStatus.STATE_SHOW_LOADING;
                Lazy lazy = bindEmailDialog.g;
                if (uIStatus2 == uIStatus) {
                    ((xw5) lazy.getValue()).show();
                } else {
                    ((xw5) lazy.getValue()).dismiss();
                }
                break;
            default:
                BaseResp baseResp = (BaseResp) obj;
                int i3 = baseResp.code;
                if (i3 == 0) {
                    lt8.a.e(null, "complete_binding", bindEmailDialog.f1949i, bindEmailDialog.j);
                    rea.j(bindEmailDialog.getString(R.string.bind_email_dialog_complete_binding));
                    bindEmailDialog.dismiss();
                } else if (i3 != 6100004) {
                    switch (i3) {
                        case 6200100:
                            rea.j(bindEmailDialog.getString(R.string.bind_email_error_tip2));
                            ((zi2) bindEmailDialog.o()).v.setText(R.string.bind_email_error_tip2);
                            AppCompatTextView appCompatTextView2 = ((zi2) bindEmailDialog.o()).v;
                            appCompatTextView2.getClass();
                            appCompatTextView2.setVisibility(0);
                            lt8.a.e(3, "fill_error", bindEmailDialog.f1949i, bindEmailDialog.j);
                            break;
                        case 6200101:
                            rea.j(bindEmailDialog.getString(R.string.bind_email_error_tip1));
                            ((zi2) bindEmailDialog.o()).v.setText(R.string.bind_email_error_tip1);
                            AppCompatTextView appCompatTextView3 = ((zi2) bindEmailDialog.o()).v;
                            appCompatTextView3.getClass();
                            appCompatTextView3.setVisibility(0);
                            lt8.a.e(2, "fill_error", bindEmailDialog.f1949i, bindEmailDialog.j);
                            break;
                        default:
                            lt8.a.e(4, "fill_error", bindEmailDialog.f1949i, bindEmailDialog.j);
                            rea.j(baseResp.msg);
                            AppCompatTextView appCompatTextView4 = ((zi2) bindEmailDialog.o()).v;
                            appCompatTextView4.getClass();
                            appCompatTextView4.setVisibility(4);
                            break;
                    }
                } else {
                    rea.j(bindEmailDialog.getString(R.string.email_send_max_limit));
                    ((zi2) bindEmailDialog.o()).v.setText(R.string.email_send_max_limit);
                    AppCompatTextView appCompatTextView5 = ((zi2) bindEmailDialog.o()).v;
                    appCompatTextView5.getClass();
                    appCompatTextView5.setVisibility(0);
                    lt8.a.e(4, "fill_error", bindEmailDialog.f1949i, bindEmailDialog.j);
                }
                break;
        }
        return Unit.a;
    }
}
