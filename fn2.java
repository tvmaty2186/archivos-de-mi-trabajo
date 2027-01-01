package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class fn2 extends w7b {
    public static final SparseIntArray x;
    public final ConstraintLayout q;
    public final AppCompatTextView r;
    public final AppCompatTextView s;
    public final AppCompatTextView t;
    public final AppCompatTextView u;
    public final AppCompatTextView v;
    public long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.cl_content, 1);
        sparseIntArray.put(R.id.tv_vote_num, 2);
        sparseIntArray.put(R.id.tv_title, 3);
        sparseIntArray.put(R.id.tv_subtitle, 4);
        sparseIntArray.put(R.id.tv_action, 5);
        sparseIntArray.put(R.id.tv_cancel, 6);
        sparseIntArray.put(R.id.tv_get_vote_midnight, 7);
        sparseIntArray.put(R.id.iv_img, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fn2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 9, null, x);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[1];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[0];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[5];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[6];
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrM[4];
        AppCompatTextView appCompatTextView4 = (AppCompatTextView) objArrM[3];
        AppCompatTextView appCompatTextView5 = (AppCompatTextView) objArrM[2];
        this.q = constraintLayout;
        this.r = appCompatTextView;
        this.s = appCompatTextView2;
        this.t = appCompatTextView3;
        this.u = appCompatTextView4;
        this.v = appCompatTextView5;
        this.w = -1L;
        constraintLayout2.setTag(null);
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
