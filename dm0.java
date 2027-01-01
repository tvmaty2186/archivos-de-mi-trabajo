package defpackage;

import android.content.Context;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.dialog.BindEmailDialog;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.rewards.a;
import com.newleaf.app.android.victor.util.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class dm0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BindEmailDialog b;

    public /* synthetic */ dm0(BindEmailDialog bindEmailDialog, int i2) {
        this.a = i2;
        this.b = bindEmailDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        BindEmailDialog bindEmailDialog = this.b;
        switch (i2) {
            case 0:
                Context contextRequireContext = bindEmailDialog.requireContext();
                contextRequireContext.getClass();
                return new xw5(contextRequireContext);
            case 1:
                c cVar = lt8.a;
                cVar.e(null, "submit_click", bindEmailDialog.f1949i, bindEmailDialog.j);
                if (new Regex("[\\w!#$%&'*+/=?^_`{|}~-]+(?:\\.[\\w!#$%&'*+/=?^_`{|}~-]+)*@(?:[\\w](?:[\\w-]*[\\w])?\\.)+[\\w](?:[\\w-]*[\\w])?").matches(StringsKt.x0(String.valueOf(((zi2) bindEmailDialog.o()).r.getText())).toString())) {
                    e.a(((zi2) bindEmailDialog.o()).r);
                    ((a) bindEmailDialog.p()).j(StringsKt.x0(String.valueOf(((zi2) bindEmailDialog.o()).r.getText())).toString());
                    AppCompatTextView appCompatTextView = ((zi2) bindEmailDialog.o()).v;
                    appCompatTextView.getClass();
                    appCompatTextView.setVisibility(4);
                } else {
                    cVar.e(1, "fill_error", bindEmailDialog.f1949i, bindEmailDialog.j);
                    ((zi2) bindEmailDialog.o()).v.setText(R.string.bind_email_input_email_error_tips);
                    AppCompatTextView appCompatTextView2 = ((zi2) bindEmailDialog.o()).v;
                    appCompatTextView2.getClass();
                    appCompatTextView2.setVisibility(0);
                }
                return Unit.a;
            default:
                lt8.a.e(null, "close", bindEmailDialog.f1949i, bindEmailDialog.j);
                e.a(((zi2) bindEmailDialog.o()).r);
                bindEmailDialog.dismiss();
                return Unit.a;
        }
    }
}
