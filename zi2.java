package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zi2 extends w7b {
    public static final SparseIntArray A;
    public final View q;
    public final AppCompatEditText r;
    public final FrameLayout s;
    public final View t;
    public final View u;
    public final AppCompatTextView v;
    public final AppCompatTextView w;
    public final AppCompatTextView x;
    public final View y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.bg_view, 1);
        sparseIntArray.put(R.id.view_pre, 2);
        sparseIntArray.put(R.id.space, 3);
        sparseIntArray.put(R.id.cl_layout, 4);
        sparseIntArray.put(R.id.tv_title, 5);
        sparseIntArray.put(R.id.tv_tips, 6);
        sparseIntArray.put(R.id.et_email, 7);
        sparseIntArray.put(R.id.tv_error, 8);
        sparseIntArray.put(R.id.space2, 9);
        sparseIntArray.put(R.id.fl_close, 10);
        sparseIntArray.put(R.id.tv_submit, 11);
        sparseIntArray.put(R.id.view_submit, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zi2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 13, null, A);
        View view2 = (View) objArrM[1];
        AppCompatEditText appCompatEditText = (AppCompatEditText) objArrM[7];
        FrameLayout frameLayout = (FrameLayout) objArrM[10];
        View view3 = (View) objArrM[3];
        View view4 = (View) objArrM[9];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[8];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[11];
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrM[5];
        View view5 = (View) objArrM[12];
        this.q = view2;
        this.r = appCompatEditText;
        this.s = frameLayout;
        this.t = view3;
        this.u = view4;
        this.v = appCompatTextView;
        this.w = appCompatTextView2;
        this.x = appCompatTextView3;
        this.y = view5;
        this.z = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.z = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.z = 2L;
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
