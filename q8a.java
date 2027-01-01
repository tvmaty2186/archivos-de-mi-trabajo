package defpackage;

import android.content.Intent;
import android.net.Uri;
import com.newleaf.app.android.victor.dialog.TestDialogActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class q8a implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ mjb b;

    public /* synthetic */ q8a(mjb mjbVar, int i2) {
        this.a = i2;
        this.b = mjbVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        mjb mjbVar = this.b;
        switch (i2) {
            case 0:
                int i3 = TestDialogActivity.O;
                mjbVar.dismiss();
                break;
            case 1:
                Function0 function0 = (Function0) mjbVar.l;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            default:
                lt8.a.l1("feedback_click");
                String strJ = iw6.J("vpn", "", "", "", "");
                if (strJ != null) {
                    mjbVar.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strJ)));
                }
                break;
        }
        return Unit.a;
    }
}
