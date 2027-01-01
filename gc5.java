package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class gc5 extends w7b {
    public static final SparseIntArray x;
    public final BookMarkView q;
    public final ConstraintLayout r;
    public final RoundImageView s;
    public final View t;
    public final RelativeLayout u;
    public RecommendBook v;
    public long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.mask, 3);
        sparseIntArray.put(R.id.subtitle_layout, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 5, null, x);
        BookMarkView bookMarkView = (BookMarkView) objArrM[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        RoundImageView roundImageView = (RoundImageView) objArrM[1];
        View view2 = (View) objArrM[3];
        RelativeLayout relativeLayout = (RelativeLayout) objArrM[4];
        this.q = bookMarkView;
        this.r = constraintLayout;
        this.s = roundImageView;
        this.t = view2;
        this.u = relativeLayout;
        this.w = -1L;
        bookMarkView.setTag(null);
        constraintLayout.setTag(null);
        roundImageView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.w7b
    public final void d() {
        long j;
        int i2;
        String book_pic;
        synchronized (this) {
            j = this.w;
            this.w = 0L;
        }
        RecommendBook recommendBook = this.v;
        long j2 = j & 3;
        BookMarkInfo book_mark = null;
        if (j2 != 0) {
            i2 = R.drawable.icon_poster_default;
            if (recommendBook != null) {
                book_pic = recommendBook.getBook_pic();
                book_mark = recommendBook.getBook_mark();
            }
            if (j2 != 0) {
                ou2.b(this.q, book_mark);
                int i3 = i2;
                RoundImageView roundImageView = this.s;
                Integer numValueOf = Integer.valueOf(i3);
                Set set = x94.a;
                f6c.z(roundImageView, book_pic, numValueOf, null, null, null, x94.q(247, 330), false, false, false, Integer.valueOf(z69.a(247.0f)));
            }
        }
        i2 = 0;
        book_pic = null;
        if (j2 != 0) {
            ou2.b(this.q, book_mark);
            int i4 = i2;
            RoundImageView roundImageView2 = this.s;
            Integer numValueOf2 = Integer.valueOf(i4);
            Set set2 = x94.a;
            f6c.z(roundImageView2, book_pic, numValueOf2, null, null, null, x94.q(247, 330), false, false, false, Integer.valueOf(z69.a(247.0f)));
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
            this.w = 2L;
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
        this.v = (RecommendBook) obj;
        synchronized (this) {
            this.w |= 1;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
