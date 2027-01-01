package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.BookCoverView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class df5 extends w7b {
    public static final SparseIntArray u;
    public final BookCoverView q;
    public final TextView r;
    public final View s;
    public long t;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        u = sparseIntArray;
        sparseIntArray.put(R.id.book_cover, 1);
        sparseIntArray.put(R.id.v_select_mask, 2);
        sparseIntArray.put(R.id.tv_select_index, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public df5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 4, null, u);
        BookCoverView bookCoverView = (BookCoverView) objArrM[1];
        TextView textView = (TextView) objArrM[3];
        View view2 = (View) objArrM[2];
        this.q = bookCoverView;
        this.r = textView;
        this.s = view2;
        this.t = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.t = 0L;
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
