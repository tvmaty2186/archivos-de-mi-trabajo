package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class yc5 extends w7b {
    public static final SparseIntArray v;
    public final LinearLayout q;
    public final RecyclerView r;
    public final TextView s;
    public final TextView t;
    public long u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        v = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 1);
        sparseIntArray.put(R.id.ll_view_all, 2);
        sparseIntArray.put(R.id.tv_view_all, 3);
        sparseIntArray.put(R.id.iv_view_all, 4);
        sparseIntArray.put(R.id.rv_series_book, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 6, null, v);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        LinearLayout linearLayout = (LinearLayout) objArrM[2];
        RecyclerView recyclerView = (RecyclerView) objArrM[5];
        TextView textView = (TextView) objArrM[1];
        TextView textView2 = (TextView) objArrM[3];
        this.q = linearLayout;
        this.r = recyclerView;
        this.s = textView;
        this.t = textView2;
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
