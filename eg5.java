package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.vip.v2.ResumeSubscriptionModuleView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class eg5 extends w7b {
    public static final SparseIntArray x;
    public final ConstraintLayout q;
    public final ConstraintLayout r;
    public final ResumeSubscriptionModuleView s;
    public final TextView t;
    public final TextView u;
    public final FrameLayout v;
    public long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.cl_root, 1);
        sparseIntArray.put(R.id.tv_des, 2);
        sparseIntArray.put(R.id.cl_resume, 3);
        sparseIntArray.put(R.id.iv_crown, 4);
        sparseIntArray.put(R.id.tv_resume, 5);
        sparseIntArray.put(R.id.resume_subscription_view, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eg5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 7, null, x);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[3];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[1];
        ResumeSubscriptionModuleView resumeSubscriptionModuleView = (ResumeSubscriptionModuleView) objArrM[6];
        TextView textView = (TextView) objArrM[2];
        TextView textView2 = (TextView) objArrM[5];
        this.q = constraintLayout;
        this.r = constraintLayout2;
        this.s = resumeSubscriptionModuleView;
        this.t = textView;
        this.u = textView2;
        this.w = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrM[0];
        this.v = frameLayout;
        frameLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.w = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.w != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.w = 1L;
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
