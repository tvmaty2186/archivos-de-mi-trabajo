package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f85 extends w7b {
    public static final SparseIntArray w;
    public final ConstraintLayout q;
    public final RecyclerView r;
    public final AppCompatTextView s;
    public final AppCompatTextView t;
    public final View u;
    public long v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        w = sparseIntArray;
        sparseIntArray.put(R.id.img_title_logo, 1);
        sparseIntArray.put(R.id.tv_title, 2);
        sparseIntArray.put(R.id.rv_list, 3);
        sparseIntArray.put(R.id.tv_button, 4);
        sparseIntArray.put(R.id.v_bottom_space, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f85(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 6, null, w);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        RecyclerView recyclerView = (RecyclerView) objArrM[3];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[4];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[2];
        View view2 = (View) objArrM[5];
        this.q = constraintLayout;
        this.r = recyclerView;
        this.s = appCompatTextView;
        this.t = appCompatTextView2;
        this.u = view2;
        this.v = -1L;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.v = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.v != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.v = 1L;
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
