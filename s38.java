package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class s38 extends w7b {
    public static final SparseIntArray y;
    public final View q;
    public final ConstraintLayout r;
    public final MaxHeightRecyclerView s;
    public final TextView t;
    public final TextView u;
    public final View v;
    public final View w;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.v_space, 1);
        sparseIntArray.put(R.id.v_covert, 2);
        sparseIntArray.put(R.id.cl_content, 3);
        sparseIntArray.put(R.id.rlv_list, 4);
        sparseIntArray.put(R.id.bottom_view, 5);
        sparseIntArray.put(R.id.tv_clear, 6);
        sparseIntArray.put(R.id.tv_apply, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s38(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 8, null, y);
        View view2 = (View) objArrM[5];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[3];
        MaxHeightRecyclerView maxHeightRecyclerView = (MaxHeightRecyclerView) objArrM[4];
        TextView textView = (TextView) objArrM[7];
        TextView textView2 = (TextView) objArrM[6];
        View view3 = (View) objArrM[2];
        View view4 = (View) objArrM[1];
        this.q = view2;
        this.r = constraintLayout;
        this.s = maxHeightRecyclerView;
        this.t = textView;
        this.u = textView2;
        this.v = view3;
        this.w = view4;
        this.x = -1L;
        ((LinearLayout) objArrM[0]).setTag(null);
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
