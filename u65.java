package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class u65 extends w7b {
    public static final SparseIntArray w;
    public final RoundImageView q;
    public final TextView r;
    public final TextView s;
    public final TextView t;
    public final View u;
    public long v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        w = sparseIntArray;
        sparseIntArray.put(R.id.iv_book_poster, 2);
        sparseIntArray.put(R.id.bookMarkView, 3);
        sparseIntArray.put(R.id.v_play_count_cover, 4);
        sparseIntArray.put(R.id.tv_book_name, 5);
        sparseIntArray.put(R.id.tv_book_theme, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u65(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 7, null, w);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        RoundImageView roundImageView = (RoundImageView) objArrM[2];
        TextView textView = (TextView) objArrM[5];
        TextView textView2 = (TextView) objArrM[6];
        TextView textView3 = (TextView) objArrM[1];
        View view2 = (View) objArrM[4];
        this.q = roundImageView;
        this.r = textView;
        this.s = textView2;
        this.t = textView3;
        this.u = view2;
        this.v = -1L;
        constraintLayout.setTag(null);
        textView3.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.v;
            this.v = 0L;
        }
        if ((j & 1) != 0) {
            ou2.a(this.t);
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
