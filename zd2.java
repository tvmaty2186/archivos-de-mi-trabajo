package defpackage;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountReasonFragmentV2;
import com.newleaf.app.android.victor.util.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class zd2 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DeleteAccountReasonFragmentV2 b;

    public /* synthetic */ zd2(DeleteAccountReasonFragmentV2 deleteAccountReasonFragmentV2, int i2) {
        this.a = i2;
        this.b = deleteAccountReasonFragmentV2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        View view;
        int i2 = this.a;
        DeleteAccountReasonFragmentV2 deleteAccountReasonFragmentV2 = this.b;
        switch (i2) {
            case 0:
                UIStatus uIStatus = (UIStatus) obj;
                int i3 = uIStatus == null ? -1 : ge2.$EnumSwitchMapping$0[uIStatus.ordinal()];
                if (i3 == 1) {
                    ((jz3) deleteAccountReasonFragmentV2.k()).q.k();
                } else if (i3 == 2) {
                    ((jz3) deleteAccountReasonFragmentV2.k()).q.f();
                } else if (i3 == 3) {
                    ((jz3) deleteAccountReasonFragmentV2.k()).q.h();
                } else if (i3 == 4) {
                    ((jz3) deleteAccountReasonFragmentV2.k()).q.i();
                }
                return Unit.a;
            case 1:
                Boolean bool = (Boolean) obj;
                AppCompatTextView appCompatTextView = ((jz3) deleteAccountReasonFragmentV2.k()).u;
                bool.getClass();
                appCompatTextView.setEnabled(bool.booleanValue());
                return Unit.a;
            case 2:
                ((jz3) deleteAccountReasonFragmentV2.k()).v.setText((String) obj);
                return Unit.a;
            case 3:
                Integer num = (Integer) obj;
                if (deleteAccountReasonFragmentV2.f2290h != null) {
                    int size = deleteAccountReasonFragmentV2.w().l.size();
                    num.getClass();
                    int iIntValue = num.intValue();
                    if (iIntValue >= 0 && iIntValue < size) {
                        yd2 yd2Var = (yd2) deleteAccountReasonFragmentV2.w().l.get(num.intValue());
                        if ((yd2Var instanceof xd2) && !((xd2) yd2Var).c) {
                            ((jz3) deleteAccountReasonFragmentV2.k()).s.removeCallbacks(deleteAccountReasonFragmentV2.p);
                            ((jz3) deleteAccountReasonFragmentV2.k()).s.removeCallbacks(deleteAccountReasonFragmentV2.n);
                            View viewFindFocus = ((jz3) deleteAccountReasonFragmentV2.k()).d.findFocus();
                            if (viewFindFocus == null) {
                                view = ((jz3) deleteAccountReasonFragmentV2.k()).d;
                                view.getClass();
                            } else {
                                view = viewFindFocus;
                            }
                            e.a(view);
                            if (viewFindFocus != null) {
                                viewFindFocus.clearFocus();
                            }
                        }
                        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = deleteAccountReasonFragmentV2.f2290h;
                        if (observableListMultiTypeAdapter == null) {
                            Intrinsics.h("reasonAdapter");
                            throw null;
                        }
                        observableListMultiTypeAdapter.notifyItemChanged(num.intValue());
                    }
                }
                return Unit.a;
            default:
                int iIntValue2 = ((Integer) obj).intValue();
                if (deleteAccountReasonFragmentV2.isAdded() && deleteAccountReasonFragmentV2.q()) {
                    deleteAccountReasonFragmentV2.x(iIntValue2, iIntValue2 > 0);
                }
                return Unit.a;
        }
    }
}
