package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.HallSecondChannelTabViewV2;
import com.newleaf.app.android.victor.view.HorizontalScrollTabView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class g8b extends w7b {
    public static final SparseIntArray z;
    public final ConstraintLayout q;
    public final FrameLayout r;
    public final Group s;
    public final LottieAnimationView t;
    public final HorizontalScrollTabView u;
    public final HallSecondChannelTabViewV2 v;
    public final TextView w;
    public final View x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(R.id.fl_tab_container, 1);
        sparseIntArray.put(R.id.tab_layout, 2);
        sparseIntArray.put(R.id.tab_layout_v2, 3);
        sparseIntArray.put(R.id.group_filter, 4);
        sparseIntArray.put(R.id.v_filter, 5);
        sparseIntArray.put(R.id.tv_filter, 6);
        sparseIntArray.put(R.id.iv_filter, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g8b(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 8, null, z);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        FrameLayout frameLayout = (FrameLayout) objArrM[1];
        Group group = (Group) objArrM[4];
        LottieAnimationView lottieAnimationView = (LottieAnimationView) objArrM[7];
        HorizontalScrollTabView horizontalScrollTabView = (HorizontalScrollTabView) objArrM[2];
        HallSecondChannelTabViewV2 hallSecondChannelTabViewV2 = (HallSecondChannelTabViewV2) objArrM[3];
        TextView textView = (TextView) objArrM[6];
        View view2 = (View) objArrM[5];
        this.q = constraintLayout;
        this.r = frameLayout;
        this.s = group;
        this.t = lottieAnimationView;
        this.u = horizontalScrollTabView;
        this.v = hallSecondChannelTabViewV2;
        this.w = textView;
        this.x = view2;
        this.y = -1L;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.y = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.y = 1L;
        }
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        return false;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
