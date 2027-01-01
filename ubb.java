package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ubb extends w7b {
    public static final SparseIntArray v;
    public final RecyclerView q;
    public final TextView r;
    public final TextView s;
    public final View t;
    public long u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        v = sparseIntArray;
        sparseIntArray.put(R.id.tv_module_name, 3);
        sparseIntArray.put(R.id.tv_cancel, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ubb(View[] viewArr) {
        Object[] objArrN = w7b.n(viewArr, 5, v);
        View view = viewArr[0];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrN[0];
        RecyclerView recyclerView = (RecyclerView) objArrN[2];
        TextView textView = (TextView) objArrN[4];
        TextView textView2 = (TextView) objArrN[3];
        View view2 = (View) objArrN[1];
        super(view, 0, null);
        this.q = recyclerView;
        this.r = textView;
        this.s = textView2;
        this.t = view2;
        this.u = -1L;
        constraintLayout.setTag(null);
        recyclerView.setTag(null);
        view2.setTag(null);
        t(viewArr);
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
