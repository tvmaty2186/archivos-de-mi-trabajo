package defpackage;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.paylib.resume.b;
import com.newleaf.app.android.victor.player.newunlock.NewRechargeDialog;
import com.newleaf.app.android.victor.view.LoadFailView;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class t47 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NewRechargeDialog b;

    public /* synthetic */ t47(NewRechargeDialog newRechargeDialog, int i2) {
        this.a = i2;
        this.b = newRechargeDialog;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List<Object> items;
        LoadFailView loadFailView;
        bv7 bv7Var;
        LoadFailView loadFailView2;
        WindowManager.LayoutParams attributes;
        LoadFailView loadFailView3;
        int i2 = this.a;
        NewRechargeDialog newRechargeDialog = this.b;
        switch (i2) {
            case 0:
                SkuDetail skuDetail = (SkuDetail) obj;
                skuDetail.getClass();
                if (newRechargeDialog.A().F == null) {
                    rea.g(R.string.network_exception_des);
                } else {
                    AppConfig.INSTANCE.setLastProductId(skuDetail.getProduct_id());
                    ObservableListMultiTypeAdapter observableListMultiTypeAdapter = newRechargeDialog.o;
                    if (observableListMultiTypeAdapter != null && (items = observableListMultiTypeAdapter.getItems()) != null) {
                        for (Object obj2 : items) {
                            if (obj2 instanceof SkuDetail) {
                                SkuDetail skuDetail2 = (SkuDetail) obj2;
                                skuDetail2.set_select(obj2.equals(skuDetail) ? 1 : 0);
                                skuDetail2.getItemSelectLiveData().setValue(Boolean.valueOf(obj2.equals(skuDetail)));
                            }
                        }
                    }
                    newRechargeDialog.E(skuDetail, 11);
                }
                break;
            case 1:
                SubscriptionCouponInfo subscriptionCouponInfo = (SubscriptionCouponInfo) obj;
                subscriptionCouponInfo.getClass();
                newRechargeDialog.m = 13;
                FragmentActivity fragmentActivityRequireActivity = newRechargeDialog.requireActivity();
                fragmentActivityRequireActivity.getClass();
                b.b(fragmentActivityRequireActivity, subscriptionCouponInfo, newRechargeDialog.q, 0, (u47) newRechargeDialog.C.getValue(), 232);
                break;
            case 2:
                VipSkuDetail vipSkuDetail = (VipSkuDetail) obj;
                vipSkuDetail.getClass();
                newRechargeDialog.E(vipSkuDetail, 13);
                break;
            case 3:
                bv7 bv7Var2 = (bv7) newRechargeDialog.c;
                if (bv7Var2 != null && (loadFailView = bv7Var2.s) != null) {
                    loadFailView.i();
                }
                break;
            case 4:
                ((v69) obj).getClass();
                Dialog dialog = newRechargeDialog.getDialog();
                if (dialog != null) {
                    bv7 bv7Var3 = (bv7) newRechargeDialog.c;
                    Object[] objArr = (bv7Var3 == null || (loadFailView3 = bv7Var3.s) == null || !goa.k(loadFailView3)) ? false : true;
                    FragmentActivity activity = newRechargeDialog.getActivity();
                    Object[] objArr2 = activity != null && u8b.n(activity);
                    bv7 bv7Var4 = (bv7) z02.c(LayoutInflater.from(newRechargeDialog.requireContext()), R.layout.player_charge_new_layout, null, false);
                    bv7Var4.s(newRechargeDialog.getViewLifecycleOwner());
                    View view = bv7Var4.d;
                    dialog.setContentView(view);
                    newRechargeDialog.c = bv7Var4;
                    newRechargeDialog.v(false);
                    if (objArr2 == false) {
                        newRechargeDialog.w();
                    }
                    Bundle arguments = newRechargeDialog.getArguments();
                    Boolean boolValueOf = arguments != null ? Boolean.valueOf(arguments.getBoolean("need_show_background", true)) : null;
                    Window window = dialog.getWindow();
                    if (window != null && (attributes = window.getAttributes()) != null) {
                        attributes.dimAmount = Intrinsics.b(boolValueOf, Boolean.TRUE) ? 0.65f : 0.0f;
                    }
                    if (objArr != false && (bv7Var = (bv7) newRechargeDialog.c) != null && (loadFailView2 = bv7Var.s) != null) {
                        loadFailView2.j(true);
                    }
                    newRechargeDialog.P();
                    BaseBottomDialog.t(newRechargeDialog, view, 6);
                }
                break;
            default:
                ((Boolean) obj).getClass();
                NewRechargeDialog.y(newRechargeDialog, false);
                break;
        }
        return Unit.a;
    }
}
