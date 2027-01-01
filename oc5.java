package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class oc5 extends w7b {
    public static final SparseIntArray x;
    public final BookMarkView q;
    public final RoundImageView r;
    public final TextView s;
    public final TextView t;
    public final TextView u;
    public HallBookBean v;
    public long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.iv_book_poster, 4);
        sparseIntArray.put(R.id.cl_play_count_view, 5);
        sparseIntArray.put(R.id.tv_book_theme, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oc5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 7, null, x);
        BookMarkView bookMarkView = (BookMarkView) objArrM[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        RoundImageView roundImageView = (RoundImageView) objArrM[4];
        TextView textView = (TextView) objArrM[3];
        TextView textView2 = (TextView) objArrM[6];
        TextView textView3 = (TextView) objArrM[2];
        this.q = bookMarkView;
        this.r = roundImageView;
        this.s = textView;
        this.t = textView2;
        this.u = textView3;
        this.w = -1L;
        bookMarkView.setTag(null);
        constraintLayout.setTag(null);
        textView.setTag(null);
        textView3.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        String book_title;
        BookMarkInfo book_mark;
        synchronized (this) {
            j = this.w;
            this.w = 0L;
        }
        HallBookBean hallBookBean = this.v;
        long j2 = 6 & j;
        if (j2 == 0 || hallBookBean == null) {
            book_title = null;
            book_mark = null;
        } else {
            book_title = hallBookBean.getBook_title();
            book_mark = hallBookBean.getBook_mark();
        }
        if (j2 != 0) {
            ou2.b(this.q, book_mark);
            sa2.O(this.s, book_title);
        }
        if ((j & 4) != 0) {
            ou2.a(this.u);
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.w != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.w = 4L;
        }
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        return false;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (6 == i2) {
            return true;
        }
        if (4 != i2) {
            return false;
        }
        this.v = (HallBookBean) obj;
        synchronized (this) {
            this.w |= 2;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
