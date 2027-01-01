package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class xk2 extends w7b {
    public static final SparseIntArray z;
    public final ConstraintLayout q;
    public final ConstraintLayout r;
    public final AppCompatImageView s;
    public final RecyclerView t;
    public final TextView u;
    public final TextView v;
    public final View w;
    public final View x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(R.id.cl_sub_view, 1);
        sparseIntArray.put(R.id.cl_content, 2);
        sparseIntArray.put(R.id.view_stroke_bg, 3);
        sparseIntArray.put(R.id.tv_title, 4);
        sparseIntArray.put(R.id.rv_list, 5);
        sparseIntArray.put(R.id.tv_detail, 6);
        sparseIntArray.put(R.id.view_place, 7);
        sparseIntArray.put(R.id.iv_box, 8);
        sparseIntArray.put(R.id.iv_close, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 10, null, z);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[2];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[1];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrM[9];
        RecyclerView recyclerView = (RecyclerView) objArrM[5];
        TextView textView = (TextView) objArrM[6];
        TextView textView2 = (TextView) objArrM[4];
        View view2 = (View) objArrM[7];
        View view3 = (View) objArrM[3];
        this.q = constraintLayout;
        this.r = constraintLayout2;
        this.s = appCompatImageView;
        this.t = recyclerView;
        this.u = textView;
        this.v = textView2;
        this.w = view2;
        this.x = view3;
        this.y = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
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
