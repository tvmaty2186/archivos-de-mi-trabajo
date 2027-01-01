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
import com.newleaf.app.android.victor.dialog.vip.SubscribeVipDialog;
import com.newleaf.app.android.victor.paylib.a;
import com.newleaf.app.android.victor.paylib.resume.b;
import com.newleaf.app.android.victor.view.LoadFailView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class u0a implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ SubscribeVipDialog b;

    public /* synthetic */ u0a(SubscribeVipDialog subscribeVipDialog, int i2) {
        this.a = i2;
        this.b = subscribeVipDialog;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        y47 y47Var;
        LoadFailView loadFailView;
        LoadFailView loadFailView2;
        int i2 = this.a;
        SubscribeVipDialog subscribeVipDialog = this.b;
        switch (i2) {
            case 0:
                ((v69) obj).getClass();
                Dialog dialog = subscribeVipDialog.getDialog();
                if (dialog != null) {
                    y47 y47Var2 = (y47) subscribeVipDialog.c;
                    boolean z = (y47Var2 == null || (loadFailView2 = y47Var2.r) == null || !goa.k(loadFailView2)) ? false : true;
                    y47 y47Var3 = (y47) z02.c(LayoutInflater.from(subscribeVipDialog.requireContext()), R.layout.new_subscribe_unlock_dialog, null, false);
                    y47Var3.s(subscribeVipDialog.getViewLifecycleOwner());
                    View view = y47Var3.d;
                    dialog.setContentView(view);
                    subscribeVipDialog.c = y47Var3;
                    subscribeVipDialog.v(false);
                    Context context = subscribeVipDialog.getContext();
                    if (context != null && !u8b.o(context)) {
                        subscribeVipDialog.w();
                    }
                    if (z && (y47Var = (y47) subscribeVipDialog.c) != null && (loadFailView = y47Var.r) != null) {
                        loadFailView.j(true);
                    }
                    subscribeVipDialog.z();
                    subscribeVipDialog.y();
                    BaseBottomDialog.t(subscribeVipDialog, view, 6);
                }
                break;
            case 1:
                VipSkuDetail vipSkuDetail = (VipSkuDetail) obj;
                vipSkuDetail.getClass();
                if (!xxa.a.p0()) {
                    subscribeVipDialog.m = false;
                    subscribeVipDialog.n = vipSkuDetail;
                    a aVar = a.l;
                    FragmentActivity fragmentActivityRequireActivity = subscribeVipDialog.requireActivity();
                    fragmentActivityRequireActivity.getClass();
                    aVar.h(fragmentActivityRequireActivity, vipSkuDetail, subscribeVipDialog.o, (v0a) subscribeVipDialog.t.getValue());
                }
                break;
            default:
                SubscriptionCouponInfo subscriptionCouponInfo = (SubscriptionCouponInfo) obj;
                subscriptionCouponInfo.getClass();
                FragmentActivity fragmentActivityRequireActivity2 = subscribeVipDialog.requireActivity();
                fragmentActivityRequireActivity2.getClass();
                b.b(fragmentActivityRequireActivity2, subscriptionCouponInfo, subscribeVipDialog.o, 0, (v0a) subscribeVipDialog.t.getValue(), 232);
                break;
        }
        return Unit.a;
    }
}
