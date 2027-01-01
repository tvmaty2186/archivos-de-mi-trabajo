package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewSubscribeUnlockDialog;
import com.newleaf.app.android.victor.paylib.a;
import com.newleaf.app.android.victor.paylib.resume.b;
import com.newleaf.app.android.victor.view.LoadFailView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class q15 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ InteractNewSubscribeUnlockDialog b;

    public /* synthetic */ q15(InteractNewSubscribeUnlockDialog interactNewSubscribeUnlockDialog, int i2) {
        this.a = i2;
        this.b = interactNewSubscribeUnlockDialog;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LoadFailView loadFailView;
        LoadFailView loadFailView2;
        int i2 = this.a;
        InteractNewSubscribeUnlockDialog interactNewSubscribeUnlockDialog = this.b;
        switch (i2) {
            case 0:
                ((v69) obj).getClass();
                Dialog dialog = interactNewSubscribeUnlockDialog.getDialog();
                if (dialog != null) {
                    y47 y47Var = (y47) interactNewSubscribeUnlockDialog.c;
                    boolean z = (y47Var == null || (loadFailView2 = y47Var.r) == null || !goa.k(loadFailView2)) ? false : true;
                    y47 y47Var2 = (y47) z02.c(LayoutInflater.from(interactNewSubscribeUnlockDialog.requireContext()), R.layout.new_subscribe_unlock_dialog, null, false);
                    y47Var2.s(interactNewSubscribeUnlockDialog.getViewLifecycleOwner());
                    View view = y47Var2.d;
                    dialog.setContentView(view);
                    interactNewSubscribeUnlockDialog.c = y47Var2;
                    if (z && (loadFailView = y47Var2.r) != null) {
                        loadFailView.j(true);
                    }
                    Context context = interactNewSubscribeUnlockDialog.getContext();
                    if (context != null && !u8b.o(context)) {
                        interactNewSubscribeUnlockDialog.w();
                    }
                    interactNewSubscribeUnlockDialog.C();
                    interactNewSubscribeUnlockDialog.A();
                    interactNewSubscribeUnlockDialog.z();
                    interactNewSubscribeUnlockDialog.D();
                    BaseBottomDialog.t(interactNewSubscribeUnlockDialog, view, 6);
                }
                break;
            case 1:
                VipSkuDetail vipSkuDetail = (VipSkuDetail) obj;
                vipSkuDetail.getClass();
                interactNewSubscribeUnlockDialog.n = false;
                interactNewSubscribeUnlockDialog.p = vipSkuDetail;
                a aVar = a.l;
                FragmentActivity fragmentActivityRequireActivity = interactNewSubscribeUnlockDialog.requireActivity();
                fragmentActivityRequireActivity.getClass();
                aVar.h(fragmentActivityRequireActivity, vipSkuDetail, interactNewSubscribeUnlockDialog.q, (u15) interactNewSubscribeUnlockDialog.s.getValue());
                break;
            default:
                SubscriptionCouponInfo subscriptionCouponInfo = (SubscriptionCouponInfo) obj;
                subscriptionCouponInfo.getClass();
                FragmentActivity fragmentActivityRequireActivity2 = interactNewSubscribeUnlockDialog.requireActivity();
                fragmentActivityRequireActivity2.getClass();
                b.b(fragmentActivityRequireActivity2, subscriptionCouponInfo, interactNewSubscribeUnlockDialog.q, 0, (u15) interactNewSubscribeUnlockDialog.s.getValue(), 232);
                break;
        }
        return Unit.a;
    }
}
