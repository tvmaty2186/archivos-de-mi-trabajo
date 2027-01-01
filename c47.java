package defpackage;

import android.content.Context;
import android.os.SystemClock;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.paylib.a;
import com.newleaf.app.android.victor.paylib.resume.b;
import com.newleaf.app.android.victor.player.newunlock.NewPlayerPanelView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class c47 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ RecyclerView b;
    public final /* synthetic */ NewPlayerPanelView c;

    public /* synthetic */ c47(NewPlayerPanelView newPlayerPanelView, RecyclerView recyclerView) {
        this.a = 3;
        this.c = newPlayerPanelView;
        this.b = recyclerView;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AppCompatActivity appCompatActivity;
        int i2 = this.a;
        NewPlayerPanelView newPlayerPanelView = this.c;
        RecyclerView recyclerView = this.b;
        switch (i2) {
            case 0:
                VipSkuDetail vipSkuDetail = (VipSkuDetail) obj;
                int i3 = NewPlayerPanelView.z;
                vipSkuDetail.getClass();
                Context context = recyclerView.getContext();
                appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
                if (appCompatActivity != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (jElapsedRealtime - newPlayerPanelView.j >= newPlayerPanelView.k) {
                        newPlayerPanelView.j = jElapsedRealtime;
                        newPlayerPanelView.f2212i = vipSkuDetail;
                        newPlayerPanelView.e = true;
                        a.l.h(appCompatActivity, vipSkuDetail, newPlayerPanelView.n, newPlayerPanelView);
                        newPlayerPanelView.w("sku_click", vipSkuDetail.getProduct_id());
                    }
                }
                break;
            case 1:
                SubscriptionCouponInfo subscriptionCouponInfo = (SubscriptionCouponInfo) obj;
                int i4 = NewPlayerPanelView.z;
                subscriptionCouponInfo.getClass();
                Context context2 = recyclerView.getContext();
                context2.getClass();
                FragmentActivity fragmentActivityC = goa.c(context2);
                if (fragmentActivityC != null) {
                    NewPlayerPanelView newPlayerPanelView2 = this.c;
                    newPlayerPanelView2.e = true;
                    b.b(fragmentActivityC, subscriptionCouponInfo, newPlayerPanelView2.n, 6, newPlayerPanelView2, 224);
                }
                break;
            case 2:
                VipSkuDetail vipSkuDetail2 = (VipSkuDetail) obj;
                int i5 = NewPlayerPanelView.z;
                vipSkuDetail2.getClass();
                Context context3 = recyclerView.getContext();
                appCompatActivity = context3 instanceof AppCompatActivity ? (AppCompatActivity) context3 : null;
                if (appCompatActivity != null) {
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    if (jElapsedRealtime2 - newPlayerPanelView.j >= newPlayerPanelView.k) {
                        newPlayerPanelView.j = jElapsedRealtime2;
                        newPlayerPanelView.f2212i = vipSkuDetail2;
                        newPlayerPanelView.e = true;
                        a.l.h(appCompatActivity, vipSkuDetail2, newPlayerPanelView.n, newPlayerPanelView);
                        newPlayerPanelView.w("sku_click", vipSkuDetail2.getProduct_id());
                    }
                }
                break;
            case 3:
                SkuDetail skuDetail = (SkuDetail) obj;
                int i6 = NewPlayerPanelView.z;
                skuDetail.getClass();
                newPlayerPanelView.f2212i = skuDetail;
                newPlayerPanelView.e = false;
                Context context4 = recyclerView.getContext();
                appCompatActivity = context4 instanceof AppCompatActivity ? (AppCompatActivity) context4 : null;
                if (appCompatActivity != null) {
                    a.l.h(appCompatActivity, skuDetail, newPlayerPanelView.n, newPlayerPanelView);
                }
                newPlayerPanelView.w("sku_click", skuDetail.getProduct_id());
                break;
            default:
                SubscriptionCouponInfo subscriptionCouponInfo2 = (SubscriptionCouponInfo) obj;
                int i7 = NewPlayerPanelView.z;
                subscriptionCouponInfo2.getClass();
                Context context5 = recyclerView.getContext();
                context5.getClass();
                FragmentActivity fragmentActivityC2 = goa.c(context5);
                if (fragmentActivityC2 != null) {
                    NewPlayerPanelView newPlayerPanelView3 = this.c;
                    newPlayerPanelView3.e = true;
                    b.b(fragmentActivityC2, subscriptionCouponInfo2, newPlayerPanelView3.n, 11, newPlayerPanelView3, 224);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ c47(RecyclerView recyclerView, NewPlayerPanelView newPlayerPanelView, int i2) {
        this.a = i2;
        this.b = recyclerView;
        this.c = newPlayerPanelView;
    }
}
