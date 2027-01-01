package defpackage;

import android.view.Window;
import com.newleaf.app.android.victor.rewards.bindemail.BindEmailCodeActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class yl0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BindEmailCodeActivity b;

    public /* synthetic */ yl0(BindEmailCodeActivity bindEmailCodeActivity, int i2) {
        this.a = i2;
        this.b = bindEmailCodeActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        BindEmailCodeActivity bindEmailCodeActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = BindEmailCodeActivity.G;
                xw5 xw5Var = new xw5(bindEmailCodeActivity);
                Window window = xw5Var.getWindow();
                if (window != null) {
                    window.setFlags(8, 8);
                }
                return xw5Var;
            default:
                int i4 = BindEmailCodeActivity.G;
                ((cm0) bindEmailCodeActivity.D()).j((12 & 4) != 0 ? -1 : 1, "verify_page_back", ((cm0) bindEmailCodeActivity.D()).f458h, "");
                bindEmailCodeActivity.finish();
                return Unit.a;
        }
    }
}
