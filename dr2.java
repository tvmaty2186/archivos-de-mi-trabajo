package defpackage;

import android.content.Context;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.profile.preference.DiscoverPreferenceDialog;
import com.newleaf.app.android.victor.profile.preference.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class dr2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DiscoverPreferenceDialog b;

    public /* synthetic */ dr2(DiscoverPreferenceDialog discoverPreferenceDialog, int i2) {
        this.a = i2;
        this.b = discoverPreferenceDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String strA;
        int i2 = this.a;
        DiscoverPreferenceDialog discoverPreferenceDialog = this.b;
        switch (i2) {
            case 0:
                a.e("close", "discover", Integer.valueOf(((jr2) discoverPreferenceDialog.p()).f3421i), null, 8);
                discoverPreferenceDialog.dismissAllowingStateLoss();
                return Unit.a;
            case 1:
                final jr2 jr2Var = (jr2) discoverPreferenceDialog.p();
                if (!jr2Var.n && (strA = a.a(jr2Var.g)) != null) {
                    a.d(Integer.valueOf(jr2Var.f3421i), "save_click", "discover", strA);
                    final int i3 = 1;
                    jr2Var.n = true;
                    Boolean bool = Boolean.TRUE;
                    final int i4 = 0;
                    a.f(strA, bool, bool, hya.L(jr2Var), new jx1(jr2Var, 7), new Function1() { // from class: ir2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            int i5 = i4;
                            jr2 jr2Var2 = jr2Var;
                            switch (i5) {
                                case 0:
                                    ((Throwable) obj).getClass();
                                    jr2Var2.n = false;
                                    jr2Var2.k.setValue(UIStatus.STATE_REQUEST_ERROR);
                                    break;
                                default:
                                    ((BaseResp) obj).getClass();
                                    jr2Var2.n = false;
                                    jr2Var2.j.setValue(Boolean.FALSE);
                                    jr2Var2.k.setValue(UIStatus.STATE_HIDE_DIALOG_LOADING);
                                    jr2Var2.l.setValue(null);
                                    break;
                            }
                            return Unit.a;
                        }
                    }, new Function1() { // from class: ir2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            int i5 = i3;
                            jr2 jr2Var2 = jr2Var;
                            switch (i5) {
                                case 0:
                                    ((Throwable) obj).getClass();
                                    jr2Var2.n = false;
                                    jr2Var2.k.setValue(UIStatus.STATE_REQUEST_ERROR);
                                    break;
                                default:
                                    ((BaseResp) obj).getClass();
                                    jr2Var2.n = false;
                                    jr2Var2.j.setValue(Boolean.FALSE);
                                    jr2Var2.k.setValue(UIStatus.STATE_HIDE_DIALOG_LOADING);
                                    jr2Var2.l.setValue(null);
                                    break;
                            }
                            return Unit.a;
                        }
                    });
                }
                return Unit.a;
            default:
                Context contextRequireContext = discoverPreferenceDialog.requireContext();
                contextRequireContext.getClass();
                return new xw5(contextRequireContext);
        }
    }
}
