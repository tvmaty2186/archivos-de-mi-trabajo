package defpackage;

import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.paylib.a;
import com.newleaf.app.android.victor.paylib.resume.b;
import com.newleaf.app.android.victor.player.newunlock.NewSubscribeUnlockDialog;
import com.newleaf.app.android.victor.view.LoadFailView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class w47 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NewSubscribeUnlockDialog b;

    public /* synthetic */ w47(NewSubscribeUnlockDialog newSubscribeUnlockDialog, int i2) {
        this.a = i2;
        this.b = newSubscribeUnlockDialog;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        y47 y47Var;
        LoadFailView loadFailView;
        LoadFailView loadFailView2;
        int i2 = this.a;
        NewSubscribeUnlockDialog newSubscribeUnlockDialog = this.b;
        switch (i2) {
            case 0:
                ((v69) obj).getClass();
                Dialog dialog = newSubscribeUnlockDialog.getDialog();
                if (dialog != null) {
                    y47 y47Var2 = (y47) newSubscribeUnlockDialog.c;
                    boolean z = (y47Var2 == null || (loadFailView2 = y47Var2.r) == null || !goa.k(loadFailView2)) ? false : true;
                    y47 y47Var3 = (y47) z02.c(LayoutInflater.from(newSubscribeUnlockDialog.requireContext()), R.layout.new_subscribe_unlock_dialog, null, false);
                    y47Var3.s(newSubscribeUnlockDialog.getViewLifecycleOwner());
                    View view = y47Var3.d;
                    dialog.setContentView(view);
                    newSubscribeUnlockDialog.c = y47Var3;
                    FragmentActivity activity = newSubscribeUnlockDialog.getActivity();
                    if (activity == null || !u8b.n(activity)) {
                        newSubscribeUnlockDialog.w();
                    }
                    if (z && (y47Var = (y47) newSubscribeUnlockDialog.c) != null && (loadFailView = y47Var.r) != null) {
                        loadFailView.j(true);
                    }
                    newSubscribeUnlockDialog.B();
                    BaseBottomDialog.t(newSubscribeUnlockDialog, view, 6);
                }
                break;
            case 1:
                VipSkuDetail vipSkuDetail = (VipSkuDetail) obj;
                vipSkuDetail.getClass();
                newSubscribeUnlockDialog.o = false;
                newSubscribeUnlockDialog.p = vipSkuDetail;
                newSubscribeUnlockDialog.m = ji1.r();
                a aVar = a.l;
                FragmentActivity fragmentActivityRequireActivity = newSubscribeUnlockDialog.requireActivity();
                fragmentActivityRequireActivity.getClass();
                aVar.h(fragmentActivityRequireActivity, vipSkuDetail, newSubscribeUnlockDialog.q, (x47) newSubscribeUnlockDialog.t.getValue());
                break;
            default:
                SubscriptionCouponInfo subscriptionCouponInfo = (SubscriptionCouponInfo) obj;
                subscriptionCouponInfo.getClass();
                FragmentActivity fragmentActivityRequireActivity2 = newSubscribeUnlockDialog.requireActivity();
                fragmentActivityRequireActivity2.getClass();
                b.b(fragmentActivityRequireActivity2, subscriptionCouponInfo, newSubscribeUnlockDialog.q, 4, (x47) newSubscribeUnlockDialog.t.getValue(), 224);
                break;
        }
        return Unit.a;
    }
}
