package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class hc5 extends w7b {
    public static final SparseIntArray w;
    public final BookMarkView q;
    public final RoundImageView r;
    public final TextView s;
    public final TextView t;
    public LibraryBookBean u;
    public long v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        w = sparseIntArray;
        sparseIntArray.put(R.id.img_check, 4);
        sparseIntArray.put(R.id.c_poster, 5);
        sparseIntArray.put(R.id.play_progress, 6);
        sparseIntArray.put(R.id.tv_history_date, 7);
        sparseIntArray.put(R.id.img_collect_icon, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 9, null, w);
        BookMarkView bookMarkView = (BookMarkView) objArrM[2];
        RoundImageView roundImageView = (RoundImageView) objArrM[1];
        TextView textView = (TextView) objArrM[3];
        TextView textView2 = (TextView) objArrM[7];
        this.q = bookMarkView;
        this.r = roundImageView;
        this.s = textView;
        this.t = textView2;
        this.v = -1L;
        bookMarkView.setTag(null);
        roundImageView.setTag(null);
        ((ConstraintLayout) objArrM[0]).setTag(null);
        textView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002e  */
    /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.w7b
    public final void d() {
        long j;
        int i2;
        String str;
        String book_title;
        synchronized (this) {
            j = this.v;
            this.v = 0L;
        }
        LibraryBookBean libraryBookBean = this.u;
        long j2 = j & 3;
        BookMarkInfo book_mark = null;
        if (j2 != 0) {
            i2 = R.drawable.icon_poster_default;
            if (libraryBookBean != null) {
                String book_pic = libraryBookBean.getBook_pic();
                book_title = libraryBookBean.getBook_title();
                str = book_pic;
                book_mark = libraryBookBean.getBook_mark();
            }
            if (j2 != 0) {
                ou2.b(this.q, book_mark);
                int i3 = i2;
                RoundImageView roundImageView = this.r;
                Integer numValueOf = Integer.valueOf(i3);
                Set set = x94.a;
                f6c.z(roundImageView, str, numValueOf, null, null, null, x94.q(90, 120), false, false, false, Integer.valueOf(z69.a(90.0f)));
                sa2.O(this.s, book_title);
            }
        }
        i2 = 0;
        str = null;
        book_title = null;
        if (j2 != 0) {
            ou2.b(this.q, book_mark);
            int i4 = i2;
            RoundImageView roundImageView2 = this.r;
            Integer numValueOf2 = Integer.valueOf(i4);
            Set set2 = x94.a;
            f6c.z(roundImageView2, str, numValueOf2, null, null, null, x94.q(90, 120), false, false, false, Integer.valueOf(z69.a(90.0f)));
            sa2.O(this.s, book_title);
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
            this.v = 2L;
        }
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        return false;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (4 != i2) {
            return false;
        }
        this.u = (LibraryBookBean) obj;
        synchronized (this) {
            this.v |= 1;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
