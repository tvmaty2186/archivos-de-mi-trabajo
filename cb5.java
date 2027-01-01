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

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class cb5 extends w7b {
    public static final SparseIntArray v;
    public final BookMarkView q;
    public final RoundImageView r;
    public final TextView s;
    public LibraryBookBean t;
    public long u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        v = sparseIntArray;
        sparseIntArray.put(R.id.cl_poster, 4);
        sparseIntArray.put(R.id.c_poster, 5);
        sparseIntArray.put(R.id.play_progress, 6);
        sparseIntArray.put(R.id.img_collect_icon, 7);
        sparseIntArray.put(R.id.img_check, 8);
        sparseIntArray.put(R.id.tv_history_date, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 10, null, v);
        BookMarkView bookMarkView = (BookMarkView) objArrM[2];
        RoundImageView roundImageView = (RoundImageView) objArrM[1];
        TextView textView = (TextView) objArrM[3];
        this.q = bookMarkView;
        this.r = roundImageView;
        this.s = textView;
        this.u = -1L;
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
            j = this.u;
            this.u = 0L;
        }
        LibraryBookBean libraryBookBean = this.t;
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
                f6c.z(this.r, str, Integer.valueOf(i2), null, null, null, null, false, false, false, null);
                sa2.O(this.s, book_title);
            }
        }
        i2 = 0;
        str = null;
        book_title = null;
        if (j2 != 0) {
            ou2.b(this.q, book_mark);
            f6c.z(this.r, str, Integer.valueOf(i2), null, null, null, null, false, false, false, null);
            sa2.O(this.s, book_title);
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
            this.u = 2L;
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
        this.t = (LibraryBookBean) obj;
        synchronized (this) {
            this.u |= 1;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
