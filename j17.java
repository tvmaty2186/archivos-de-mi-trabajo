package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.paylib.a;
import com.newleaf.app.android.victor.paylib.resume.b;
import com.newleaf.app.android.victor.player.newunlock.NewAdAndSubUnlockDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class j17 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NewAdAndSubUnlockDialog b;

    public /* synthetic */ j17(NewAdAndSubUnlockDialog newAdAndSubUnlockDialog, int i2) {
        this.a = i2;
        this.b = newAdAndSubUnlockDialog;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        NewAdAndSubUnlockDialog newAdAndSubUnlockDialog = this.b;
        switch (i2) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    newAdAndSubUnlockDialog.y().x.setValue(1);
                } else {
                    newAdAndSubUnlockDialog.y().x.setValue(0);
                }
                break;
            case 1:
                SubscriptionCouponInfo subscriptionCouponInfo = (SubscriptionCouponInfo) obj;
                subscriptionCouponInfo.getClass();
                FragmentActivity fragmentActivityRequireActivity = newAdAndSubUnlockDialog.requireActivity();
                fragmentActivityRequireActivity.getClass();
                b.b(fragmentActivityRequireActivity, subscriptionCouponInfo, newAdAndSubUnlockDialog.p, 0, (m17) newAdAndSubUnlockDialog.v.getValue(), 232);
                break;
            case 2:
                VipSkuDetail vipSkuDetail = (VipSkuDetail) obj;
                vipSkuDetail.getClass();
                if (newAdAndSubUnlockDialog.y().F == null) {
                    rea.g(R.string.network_exception_des);
                } else {
                    newAdAndSubUnlockDialog.r = false;
                    newAdAndSubUnlockDialog.o = vipSkuDetail;
                    a aVar = a.l;
                    Context context = newAdAndSubUnlockDialog.getContext();
                    context.getClass();
                    aVar.h((AppCompatActivity) context, vipSkuDetail, newAdAndSubUnlockDialog.p, (m17) newAdAndSubUnlockDialog.v.getValue());
                }
                break;
            default:
                ((v69) obj).getClass();
                try {
                    Dialog dialog = newAdAndSubUnlockDialog.getDialog();
                    if (dialog != null) {
                        z37 z37Var = (z37) z02.c(LayoutInflater.from(newAdAndSubUnlockDialog.requireContext()), R.layout.new_player_ad_sub_unlock_dialog, null, false);
                        z37Var.s(newAdAndSubUnlockDialog.getViewLifecycleOwner());
                        View view = z37Var.d;
                        dialog.setContentView(view);
                        newAdAndSubUnlockDialog.c = z37Var;
                        Context context2 = newAdAndSubUnlockDialog.getContext();
                        if (context2 != null && !u8b.o(context2)) {
                            newAdAndSubUnlockDialog.w();
                        }
                        newAdAndSubUnlockDialog.A();
                        BaseBottomDialog.t(newAdAndSubUnlockDialog, view, 6);
                        break;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
        }
        return Unit.a;
    }
}
