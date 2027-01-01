package defpackage;

import android.os.Build;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.profile.myprops.coupons.MyCouponsFragment;
import com.newleaf.app.android.victor.profile.myprops.coupons.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class is6 implements ne7, y9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ MyCouponsFragment b;

    public /* synthetic */ is6(MyCouponsFragment myCouponsFragment, int i2) {
        this.a = i2;
        this.b = myCouponsFragment;
    }

    @Override // defpackage.ne7
    public void o(fr8 fr8Var) {
        MyCouponsFragment myCouponsFragment = this.b;
        ((a) myCouponsFragment.l()).j(((a) myCouponsFragment.l()).f2266h);
    }

    @Override // defpackage.y9
    public void onActivityResult(Object obj) {
        FragmentActivity activity;
        int i2 = this.a;
        ed8 ed8Var = ed8.a;
        MyCouponsFragment myCouponsFragment = this.b;
        switch (i2) {
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (Build.VERSION.SDK_INT >= 33 && (activity = myCouponsFragment.getActivity()) != null) {
                    boolean zH = i7.h(activity, "android.permission.POST_NOTIFICATIONS");
                    if (zBooleanValue) {
                        ((a) myCouponsFragment.l()).f2267i.remove(ed8Var);
                    } else if (!zH) {
                        myCouponsFragment.f2265h.b(c94.p(activity));
                    }
                    break;
                }
                break;
            default:
                ((ActivityResult) obj).getClass();
                FragmentActivity activity2 = myCouponsFragment.getActivity();
                if (activity2 != null && c94.b(activity2)) {
                    ((a) myCouponsFragment.l()).f2267i.remove(ed8Var);
                    break;
                }
                break;
        }
    }
}
