package defpackage;

import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.crazymaple.common.base.AppConfig;
import com.crazymaple.reelshort.common.pay.BookRechargeDialog;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.paylib.a;
import com.newleaf.app.android.victor.paylib.resume.b;
import com.newleaf.app.android.victor.player.bean.UnlockModelBean;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class pp0 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BookRechargeDialog b;

    public /* synthetic */ pp0(BookRechargeDialog bookRechargeDialog, int i2) {
        this.a = i2;
        this.b = bookRechargeDialog;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List<Object> items;
        LoadFailView loadFailView;
        MaxHeightRecyclerView maxHeightRecyclerView;
        LoadFailView loadFailView2;
        boolean z;
        WindowManager.LayoutParams attributes;
        int i2 = this.a;
        BookRechargeDialog bookRechargeDialog = this.b;
        switch (i2) {
            case 0:
                VipSkuDetail vipSkuDetail = (VipSkuDetail) obj;
                vipSkuDetail.getClass();
                bookRechargeDialog.o = false;
                bookRechargeDialog.q = vipSkuDetail;
                bookRechargeDialog.n = 13;
                a aVar = a.l;
                FragmentActivity fragmentActivityRequireActivity = bookRechargeDialog.requireActivity();
                fragmentActivityRequireActivity.getClass();
                aVar.h(fragmentActivityRequireActivity, bookRechargeDialog.q, bookRechargeDialog.u, (up0) bookRechargeDialog.w.getValue());
                break;
            case 1:
                SkuDetail skuDetail = (SkuDetail) obj;
                skuDetail.getClass();
                if (bookRechargeDialog.A() == null) {
                    rea.g(R.string.network_exception_des);
                } else {
                    AppConfig.INSTANCE.setLastProductId(skuDetail.getProduct_id());
                    ObservableListMultiTypeAdapter observableListMultiTypeAdapter = bookRechargeDialog.p;
                    if (observableListMultiTypeAdapter != null && (items = observableListMultiTypeAdapter.getItems()) != null) {
                        for (Object obj2 : items) {
                            if (obj2 instanceof SkuDetail) {
                                SkuDetail skuDetail2 = (SkuDetail) obj2;
                                skuDetail2.set_select(obj2.equals(skuDetail) ? 1 : 0);
                                skuDetail2.getItemSelectLiveData().setValue(Boolean.valueOf(obj2.equals(skuDetail)));
                            }
                        }
                    }
                    bookRechargeDialog.o = false;
                    bookRechargeDialog.q = skuDetail;
                    bookRechargeDialog.n = 11;
                    a aVar2 = a.l;
                    FragmentActivity fragmentActivityRequireActivity2 = bookRechargeDialog.requireActivity();
                    fragmentActivityRequireActivity2.getClass();
                    aVar2.h(fragmentActivityRequireActivity2, bookRechargeDialog.q, bookRechargeDialog.u, (up0) bookRechargeDialog.w.getValue());
                }
                break;
            case 2:
                SubscriptionCouponInfo subscriptionCouponInfo = (SubscriptionCouponInfo) obj;
                subscriptionCouponInfo.getClass();
                bookRechargeDialog.n = 13;
                FragmentActivity fragmentActivityRequireActivity3 = bookRechargeDialog.requireActivity();
                fragmentActivityRequireActivity3.getClass();
                b.b(fragmentActivityRequireActivity3, subscriptionCouponInfo, bookRechargeDialog.u, 0, (up0) bookRechargeDialog.w.getValue(), 232);
                break;
            case 3:
                bv7 bv7Var = (bv7) bookRechargeDialog.c;
                if (bv7Var != null && (loadFailView = bv7Var.s) != null) {
                    loadFailView.i();
                }
                break;
            case 4:
                if (((UnlockModelBean) obj) != null) {
                    bv7 bv7Var2 = (bv7) bookRechargeDialog.c;
                    if (bv7Var2 != null && (loadFailView2 = bv7Var2.s) != null) {
                        loadFailView2.f();
                    }
                    bookRechargeDialog.H();
                    bookRechargeDialog.P();
                    bv7 bv7Var3 = (bv7) bookRechargeDialog.c;
                    if (bv7Var3 != null && (maxHeightRecyclerView = bv7Var3.A) != null) {
                        bookRechargeDialog.L(maxHeightRecyclerView);
                    }
                }
                break;
            case 5:
                ((v69) obj).getClass();
                Dialog dialog = bookRechargeDialog.getDialog();
                if (dialog != null) {
                    FragmentActivity activity = bookRechargeDialog.getActivity();
                    if (activity != null) {
                        z = u8b.n(activity);
                    }
                    bv7 bv7Var4 = (bv7) z02.c(LayoutInflater.from(bookRechargeDialog.requireContext()), R.layout.player_charge_new_layout, null, false);
                    bv7Var4.s(bookRechargeDialog.getViewLifecycleOwner());
                    View view = bv7Var4.d;
                    dialog.setContentView(view);
                    bookRechargeDialog.c = bv7Var4;
                    Window window = dialog.getWindow();
                    if (window != null && (attributes = window.getAttributes()) != null) {
                        attributes.dimAmount = 0.0f;
                    }
                    if (!z) {
                        bookRechargeDialog.w();
                    }
                    bookRechargeDialog.Q();
                    BaseBottomDialog.t(bookRechargeDialog, view, 6);
                }
                break;
            default:
                ((Boolean) obj).getClass();
                BookRechargeDialog.y(bookRechargeDialog);
                break;
        }
        return Unit.a;
    }
}
