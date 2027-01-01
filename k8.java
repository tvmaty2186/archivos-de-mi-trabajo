package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.MainBottomTabView;
import com.newleaf.app.android.victor.rewards.widget.EarnRewardBubbleAnimatorView;
import com.newleaf.app.android.victor.rewards.widget.VipRewardBubbleView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class k8 extends w7b {
    public static final SparseIntArray D;
    public final View A;
    public final geb B;
    public long C;
    public final FrameLayout q;
    public final ConstraintLayout r;
    public final VipRewardBubbleView s;
    public final FragmentContainerView t;
    public final FrameLayout u;
    public final FrameLayout v;
    public final FragmentContainerView w;
    public final MainBottomTabView x;
    public final View y;
    public final EarnRewardBubbleAnimatorView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(R.id.cl_layout, 1);
        sparseIntArray.put(R.id.main_fragment_container, 2);
        sparseIntArray.put(R.id.view_line, 3);
        sparseIntArray.put(R.id.bottom_tab_container, 4);
        sparseIntArray.put(R.id.tab_layout, 5);
        sparseIntArray.put(R.id.fl_continue_watch, 6);
        sparseIntArray.put(R.id.view_earn_reward_tab_bubble, 7);
        sparseIntArray.put(R.id.cl_vip_bubble, 8);
        sparseIntArray.put(R.id.view_earn_reward_bubble_location, 9);
        sparseIntArray.put(R.id.vs_for_you_speed, 10);
        sparseIntArray.put(R.id.cl_for_you_watch_task_host, 11);
        sparseIntArray.put(R.id.fc_web_checkin, 12);
    }

    public k8(View view) {
        Object[] objArrM = w7b.m(view, 13, null, D);
        FrameLayout frameLayout = (FrameLayout) objArrM[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[11];
        VipRewardBubbleView vipRewardBubbleView = (VipRewardBubbleView) objArrM[8];
        FragmentContainerView fragmentContainerView = (FragmentContainerView) objArrM[12];
        FrameLayout frameLayout2 = (FrameLayout) objArrM[0];
        FrameLayout frameLayout3 = (FrameLayout) objArrM[6];
        FragmentContainerView fragmentContainerView2 = (FragmentContainerView) objArrM[2];
        MainBottomTabView mainBottomTabView = (MainBottomTabView) objArrM[5];
        View view2 = (View) objArrM[9];
        EarnRewardBubbleAnimatorView earnRewardBubbleAnimatorView = (EarnRewardBubbleAnimatorView) objArrM[7];
        View view3 = (View) objArrM[3];
        geb gebVar = new geb((ViewStub) objArrM[10]);
        super(view, 0, null);
        this.q = frameLayout;
        this.r = constraintLayout;
        this.s = vipRewardBubbleView;
        this.t = fragmentContainerView;
        this.u = frameLayout2;
        this.v = frameLayout3;
        this.w = fragmentContainerView2;
        this.x = mainBottomTabView;
        this.y = view2;
        this.z = earnRewardBubbleAnimatorView;
        this.A = view3;
        this.B = gebVar;
        this.C = -1L;
        frameLayout2.setTag(null);
        gebVar.c = this;
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.C = 0L;
        }
        w7b w7bVar = (w7b) this.B.b;
        if (w7bVar != null) {
            w7bVar.g();
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.C = 2L;
        }
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        return false;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (4 != i2) {
            return false;
        }
        return true;
    }
}
