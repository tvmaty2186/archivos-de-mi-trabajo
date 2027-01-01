package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class n9b extends w7b {
    public static final SparseIntArray u;
    public final TextView q;
    public final View r;
    public final TextView s;
    public long t;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        u = sparseIntArray;
        sparseIntArray.put(R.id.space_ripple, 2);
        sparseIntArray.put(R.id.svg_ripple, 3);
        sparseIntArray.put(R.id.iv_collect, 4);
        sparseIntArray.put(R.id.iv_line, 5);
        sparseIntArray.put(R.id.guide_pop, 6);
        sparseIntArray.put(R.id.tv_ok, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n9b(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 8, null, u);
        TextView textView = (TextView) objArrM[6];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        View view2 = (View) objArrM[1];
        TextView textView2 = (TextView) objArrM[7];
        this.q = textView;
        this.r = view2;
        this.s = textView2;
        this.t = -1L;
        constraintLayout.setTag(null);
        view2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.t;
            this.t = 0L;
        }
        long j2 = j & 1;
        int i2 = j2 != 0 ? z69.b : 0;
        if (j2 != 0) {
            c6b.a(this.r, -1, Integer.valueOf(i2));
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.t != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.t = 1L;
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
