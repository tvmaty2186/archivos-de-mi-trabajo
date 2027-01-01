package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.vip.v2.ResumeSubscriptionModuleView;
import com.newleaf.app.android.victor.vip.v2.VipListViewV4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class jbb extends w7b {
    public static final SparseIntArray v;
    public final ConstraintLayout q;
    public final ResumeSubscriptionModuleView r;
    public final VipListViewV4 s;
    public final TextView t;
    public long u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        v = sparseIntArray;
        sparseIntArray.put(R.id.tv_sub_title, 1);
        sparseIntArray.put(R.id.resume_subscription_module, 2);
        sparseIntArray.put(R.id.rv_sub, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jbb(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 4, null, v);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        ResumeSubscriptionModuleView resumeSubscriptionModuleView = (ResumeSubscriptionModuleView) objArrM[2];
        VipListViewV4 vipListViewV4 = (VipListViewV4) objArrM[3];
        TextView textView = (TextView) objArrM[1];
        this.q = constraintLayout;
        this.r = resumeSubscriptionModuleView;
        this.s = vipListViewV4;
        this.t = textView;
        this.u = -1L;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.u = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.u != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.u = 1L;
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
