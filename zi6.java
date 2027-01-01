package defpackage;

import androidx.fragment.app.Fragment;
import com.newleaf.app.android.victor.base.mvvm.CommonActivity;
import com.newleaf.app.android.victor.profile.message.newdrama.NewDramaFragment;
import com.newleaf.app.android.victor.profile.message.system.SystemMessageFragment;
import com.newleaf.app.android.victor.profile.myprops.coupons.MyCouponsFragment;
import com.newleaf.app.android.victor.profile.myprops.props.MyPropsFragment;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zi6 extends q2b {
    public final /* synthetic */ int r;
    public final int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zi6(CommonActivity commonActivity, int i2, int i3) {
        super(commonActivity);
        this.r = i3;
        this.s = i2;
    }

    @Override // defpackage.q14
    public final Fragment c(int i2) {
        switch (this.r) {
            case 0:
                return i2 == 1 ? new SystemMessageFragment() : new NewDramaFragment();
            default:
                try {
                    return i2 == 1 ? new MyPropsFragment() : new MyCouponsFragment();
                } catch (Exception e) {
                    e.fillInStackTrace();
                    return new Fragment();
                }
        }
    }

    @Override // androidx.recyclerview.widget.q
    public final int getItemCount() {
        switch (this.r) {
            case 0:
                break;
        }
        return this.s;
    }
}
