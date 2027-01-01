package defpackage;

import android.app.Activity;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.q;
import com.cms.ad.sdk.api.nativeAd.NativeAdBinder;
import com.cms.ad.sdk.inner.InnerNative;
import com.cms.ad.sdk.strategy.CoroutineResult;
import com.google.gson.Gson;
import com.newleaf.app.android.victor.dialog.c;
import com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSecondChannelFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class es2 implements Function1 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ es2(InnerNative innerNative, Activity activity, ViewGroup viewGroup, NativeAdBinder nativeAdBinder, String str) {
        this.b = innerNative;
        this.c = activity;
        this.d = viewGroup;
        this.e = nativeAdBinder;
        this.f = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.b;
        switch (i2) {
            case 0:
                final DiscoverSecondChannelFragment discoverSecondChannelFragment = (DiscoverSecondChannelFragment) obj5;
                FragmentActivity fragmentActivity = (FragmentActivity) this.c;
                Function0 function0 = (Function0) obj4;
                View view = (View) obj2;
                final Function0 function1 = (Function0) obj3;
                List list = (List) obj;
                list.getClass();
                xw5 xw5Var = (xw5) discoverSecondChannelFragment.p.getValue();
                try {
                    if (xw5Var.isShowing()) {
                        xw5Var.dismiss();
                    }
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                }
                try {
                    Object objFromJson = new Gson().fromJson(new Gson().toJson(list), new hs2().getType());
                    objFromJson.getClass();
                    list = (List) objFromJson;
                } catch (Exception e2) {
                    e2.fillInStackTrace();
                }
                int iD = discoverSecondChannelFragment.D();
                c cVar = new c(fragmentActivity, list);
                cVar.f = new zr2(discoverSecondChannelFragment, 3);
                cVar.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: fs2
                    @Override // android.widget.PopupWindow.OnDismissListener
                    public final void onDismiss() {
                        View viewV;
                        DiscoverSecondChannelFragment discoverSecondChannelFragment2 = discoverSecondChannelFragment;
                        function1.invoke();
                        try {
                            q adapter = ((zz3) discoverSecondChannelFragment2.k()).s.getAdapter();
                            if (adapter instanceof gs2) {
                                int size = ((gs2) adapter).r.size();
                                for (int i3 = 0; i3 < size; i3++) {
                                    Fragment fragmentH = ((gs2) adapter).h(i3);
                                    if ((fragmentH instanceof BaseDiscoverFragment) && ((BaseDiscoverFragment) fragmentH).isAdded() && (viewV = ((BaseDiscoverFragment) fragmentH).v()) != null) {
                                        viewV.setBackgroundColor(Color.argb(0, 0, 0, 0));
                                    }
                                }
                            }
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                });
                cVar.g = new ds2(discoverSecondChannelFragment, 2);
                cVar.f1966h = new b52(22);
                discoverSecondChannelFragment.l = cVar;
                function0.invoke();
                c cVar2 = discoverSecondChannelFragment.l;
                if (cVar2 != null) {
                    cVar2.b(iD, view);
                }
                return Unit.a;
            default:
                return InnerNative.registerView$lambda$0((InnerNative) obj5, this.c, (ViewGroup) obj4, (NativeAdBinder) obj3, (String) obj2, (CoroutineResult) obj);
        }
    }

    public /* synthetic */ es2(DiscoverSecondChannelFragment discoverSecondChannelFragment, FragmentActivity fragmentActivity, Function0 function0, View view, Function0 function1) {
        this.b = discoverSecondChannelFragment;
        this.c = fragmentActivity;
        this.d = function0;
        this.f = view;
        this.e = function1;
    }
}
