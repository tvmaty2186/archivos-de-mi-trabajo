package defpackage;

import android.app.Dialog;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewAdAndSubUnlockDialog;
import com.newleaf.app.android.victor.paylib.a;
import com.newleaf.app.android.victor.paylib.resume.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class z05 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ InteractNewAdAndSubUnlockDialog b;

    public /* synthetic */ z05(InteractNewAdAndSubUnlockDialog interactNewAdAndSubUnlockDialog, int i2) {
        this.a = i2;
        this.b = interactNewAdAndSubUnlockDialog;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004c  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2;
        Resources resources;
        Configuration configuration;
        int i3 = this.a;
        InteractNewAdAndSubUnlockDialog interactNewAdAndSubUnlockDialog = this.b;
        switch (i3) {
            case 0:
                SubscriptionCouponInfo subscriptionCouponInfo = (SubscriptionCouponInfo) obj;
                subscriptionCouponInfo.getClass();
                FragmentActivity fragmentActivityRequireActivity = interactNewAdAndSubUnlockDialog.requireActivity();
                fragmentActivityRequireActivity.getClass();
                b.b(fragmentActivityRequireActivity, subscriptionCouponInfo, interactNewAdAndSubUnlockDialog.n, 0, (c15) interactNewAdAndSubUnlockDialog.v.getValue(), 232);
                break;
            case 1:
                VipSkuDetail vipSkuDetail = (VipSkuDetail) obj;
                vipSkuDetail.getClass();
                if (interactNewAdAndSubUnlockDialog.y().s == null) {
                    rea.g(R.string.network_exception_des);
                } else {
                    interactNewAdAndSubUnlockDialog.q = false;
                    if (interactNewAdAndSubUnlockDialog.y().s != null) {
                        interactNewAdAndSubUnlockDialog.m = vipSkuDetail;
                        a aVar = a.l;
                        FragmentActivity fragmentActivityRequireActivity2 = interactNewAdAndSubUnlockDialog.requireActivity();
                        fragmentActivityRequireActivity2.getClass();
                        aVar.h(fragmentActivityRequireActivity2, vipSkuDetail, interactNewAdAndSubUnlockDialog.n, (c15) interactNewAdAndSubUnlockDialog.v.getValue());
                    }
                }
                break;
            case 2:
                ((v69) obj).getClass();
                FragmentActivity activity = interactNewAdAndSubUnlockDialog.getActivity();
                if (activity != null && (resources = activity.getResources()) != null && (configuration = resources.getConfiguration()) != null) {
                    i2 = configuration.orientation != 2 ? 1 : 2;
                }
                if (interactNewAdAndSubUnlockDialog.s != i2) {
                    interactNewAdAndSubUnlockDialog.s = i2;
                    Dialog dialog = interactNewAdAndSubUnlockDialog.getDialog();
                    if (dialog != null) {
                        FragmentActivity activity2 = interactNewAdAndSubUnlockDialog.getActivity();
                        boolean z = activity2 != null && u8b.n(activity2);
                        z37 z37Var = (z37) z02.c(LayoutInflater.from(interactNewAdAndSubUnlockDialog.requireContext()), R.layout.new_player_ad_sub_unlock_dialog, null, false);
                        z37Var.s(interactNewAdAndSubUnlockDialog.getViewLifecycleOwner());
                        View view = z37Var.d;
                        dialog.setContentView(view);
                        interactNewAdAndSubUnlockDialog.c = z37Var;
                        interactNewAdAndSubUnlockDialog.v(false);
                        if (!z) {
                            interactNewAdAndSubUnlockDialog.w();
                        }
                        interactNewAdAndSubUnlockDialog.C();
                        interactNewAdAndSubUnlockDialog.A();
                        BaseBottomDialog.t(interactNewAdAndSubUnlockDialog, view, 6);
                    }
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    interactNewAdAndSubUnlockDialog.y().m.setValue(1);
                } else {
                    interactNewAdAndSubUnlockDialog.y().m.setValue(0);
                }
                break;
        }
        return Unit.a;
    }
}
