package defpackage;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$DialogShowScene;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.profile.store.StoreOldFragment;
import com.newleaf.app.android.victor.profile.store.StoreOldFragment$observe$lambda$2$0$$inlined$withOnResumed$1;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class fx9 implements jc7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ StoreOldFragment b;

    public /* synthetic */ fx9(StoreOldFragment storeOldFragment, int i2) {
        this.a = i2;
        this.b = storeOldFragment;
    }

    @Override // defpackage.jc7
    public final void onChanged(Object obj) {
        Context context;
        int i2 = this.a;
        boolean z = false;
        StoreOldFragment storeOldFragment = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj;
                Context context2 = storeOldFragment.getContext();
                if (context2 != null) {
                    yt9 yt9Var = storeOldFragment.m;
                    if (yt9Var != null) {
                        yt9Var.h(null);
                    }
                    storeOldFragment.m = ki1.C(b.a(storeOldFragment), null, null, new StoreOldFragment$observe$lambda$2$0$$inlined$withOnResumed$1(storeOldFragment, null, context2, str), 3);
                }
                break;
            case 1:
                UserInfo userInfoB = xxa.a.B();
                if ((userInfoB != null ? userInfoB.getThirdLoginDialogGuideSwitch() : false) && (context = storeOldFragment.getContext()) != null) {
                    rm0 rm0Var = new rm0(context);
                    rm0Var.setOnDismissListener(new v71(7));
                    rm0Var.show();
                    break;
                }
                break;
            case 2:
                p pVar = p.a;
                VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.STORE;
                if (p.g(vipLimitTimeDiscountManager$DialogShowScene)) {
                    igb igbVar = igb.d;
                    if (igbVar.a(vipLimitTimeDiscountManager$DialogShowScene)) {
                        try {
                            ((zx9) storeOldFragment.l()).k(false);
                            igbVar.b(vipLimitTimeDiscountManager$DialogShowScene);
                            storeOldFragment.w(true);
                            FragmentActivity activity = storeOldFragment.getActivity();
                            if (activity != null && storeOldFragment.g == 102) {
                                activity.setResult(103);
                                break;
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            return;
                        }
                    }
                }
                break;
            case 3:
                obj.getClass();
                ((zx9) storeOldFragment.l()).k(true);
                LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_SUCCESS).removeObserver((jc7) storeOldFragment.u.getValue());
                break;
            default:
                FragmentActivity activity2 = storeOldFragment.getActivity();
                if (activity2 != null) {
                    if (TextUtils.equals(((zx9) storeOldFragment.l()).o, "interact") && storeOldFragment.g == 102) {
                        LiveEventBus.get("recharge_success").post("");
                        FragmentActivity activity3 = storeOldFragment.getActivity();
                        if (activity3 != null) {
                            activity3.setResult(101);
                            activity3.finish();
                        }
                    } else {
                        ds5 viewLifecycleOwner = storeOldFragment.getViewLifecycleOwner();
                        viewLifecycleOwner.getClass();
                        xl0 xl0Var = new xl0(viewLifecycleOwner);
                        if (!Intrinsics.b(((zx9) storeOldFragment.l()).o, "novel") && !Intrinsics.b(((zx9) storeOldFragment.l()).o, "comic")) {
                            z = true;
                        }
                        xl0.b(xl0Var, activity2, "store_scene_", 0, false, Boolean.valueOf(z), new ex9(storeOldFragment, 2), Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
                    }
                }
                break;
        }
    }
}
