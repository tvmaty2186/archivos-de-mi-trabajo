package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ld5 extends w7b {
    public static final SparseIntArray y;
    public final View q;
    public final AppCompatEditText r;
    public final Group s;
    public final AppCompatImageView t;
    public final AppCompatTextView u;
    public final AppCompatTextView v;
    public final View w;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.cl_reason, 1);
        sparseIntArray.put(R.id.tv_reason, 2);
        sparseIntArray.put(R.id.iv_selected, 3);
        sparseIntArray.put(R.id.v_other_input_bg, 4);
        sparseIntArray.put(R.id.et_other_description, 5);
        sparseIntArray.put(R.id.tv_description_count, 6);
        sparseIntArray.put(R.id.group_other_input, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 8, null, y);
        View view2 = (View) objArrM[1];
        AppCompatEditText appCompatEditText = (AppCompatEditText) objArrM[5];
        Group group = (Group) objArrM[7];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrM[3];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[6];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[2];
        View view3 = (View) objArrM[4];
        this.q = view2;
        this.r = appCompatEditText;
        this.s = group;
        this.t = appCompatImageView;
        this.u = appCompatTextView;
        this.v = appCompatTextView2;
        this.w = view3;
        this.x = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.x = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.x != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.x = 1L;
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
