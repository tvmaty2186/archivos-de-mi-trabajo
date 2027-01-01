package defpackage;

import androidx.fragment.app.FragmentContainerView;
import com.newleaf.app.android.victor.dialog.web.IAPGiftWebDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class hn4 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ IAPGiftWebDialog b;

    public /* synthetic */ hn4(IAPGiftWebDialog iAPGiftWebDialog, int i2) {
        this.a = i2;
        this.b = iAPGiftWebDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        IAPGiftWebDialog iAPGiftWebDialog = this.b;
        switch (i2) {
            case 0:
                iAPGiftWebDialog.dismissAllowingStateLoss();
                return Unit.a;
            case 1:
                FragmentContainerView fragmentContainerView = ((y0a) iAPGiftWebDialog.o()).t;
                fragmentContainerView.getClass();
                fragmentContainerView.setVisibility(0);
                iAPGiftWebDialog.g = true;
                iAPGiftWebDialog.z.removeCallbacksAndMessages(null);
                ((y0a) iAPGiftWebDialog.o()).q.setVisibility(8);
                nr nrVar = iAPGiftWebDialog.m;
                if (nrVar != null) {
                    iAPGiftWebDialog.m = null;
                    nrVar.invoke();
                }
                return Unit.a;
            default:
                return iAPGiftWebDialog.f1982h;
        }
    }
}
