package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class za5 extends w7b {
    public static final SparseIntArray x;
    public final FrameLayout q;
    public final AppCompatImageView r;
    public final AppCompatImageView s;
    public final AppCompatTextView t;
    public final AppCompatTextView u;
    public final View v;
    public long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 1);
        sparseIntArray.put(R.id.iv_red_point, 2);
        sparseIntArray.put(R.id.v_line, 3);
        sparseIntArray.put(R.id.tv_des, 4);
        sparseIntArray.put(R.id.fl_icon, 5);
        sparseIntArray.put(R.id.iv_icon, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 7, null, x);
        FrameLayout frameLayout = (FrameLayout) objArrM[5];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrM[6];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrM[2];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[4];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[1];
        View view2 = (View) objArrM[3];
        this.q = frameLayout;
        this.r = appCompatImageView;
        this.s = appCompatImageView2;
        this.t = appCompatTextView;
        this.u = appCompatTextView2;
        this.v = view2;
        this.w = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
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
