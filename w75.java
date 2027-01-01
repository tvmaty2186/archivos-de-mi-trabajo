package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class w75 extends w7b {
    public static final SparseIntArray w;
    public final BookMarkView q;
    public final RoundImageView r;
    public final View s;
    public final TextView t;
    public final TextView u;
    public long v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        w = sparseIntArray;
        sparseIntArray.put(R.id.iv_book_poster, 2);
        sparseIntArray.put(R.id.bookMarkView, 3);
        sparseIntArray.put(R.id.play_count_background, 4);
        sparseIntArray.put(R.id.tv_book_name, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w75(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 6, null, w);
        BookMarkView bookMarkView = (BookMarkView) objArrM[3];
        RoundImageView roundImageView = (RoundImageView) objArrM[2];
        View view2 = (View) objArrM[4];
        TextView textView = (TextView) objArrM[5];
        TextView textView2 = (TextView) objArrM[1];
        this.q = bookMarkView;
        this.r = roundImageView;
        this.s = view2;
        this.t = textView;
        this.u = textView2;
        this.v = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        textView2.setTag(null);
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
            ou2.a(this.u);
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
