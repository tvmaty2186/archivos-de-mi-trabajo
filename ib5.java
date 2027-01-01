package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.CountDownTextView;
import com.newleaf.app.android.victor.view.HallWatchHistoryProgress;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ib5 extends w7b {
    public static final SparseIntArray D;
    public final AppCompatTextView A;
    public LibraryBookBean B;
    public long C;
    public final BookMarkView q;
    public final CardView r;
    public final ConstraintLayout s;
    public final ImageView t;
    public final View u;
    public final RoundImageView v;
    public final ImageView w;
    public final HallWatchHistoryProgress x;
    public final TextView y;
    public final CountDownTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(R.id.c_poster, 2);
        sparseIntArray.put(R.id.img_poster, 3);
        sparseIntArray.put(R.id.tv_count_down_time, 4);
        sparseIntArray.put(R.id.play_progress, 5);
        sparseIntArray.put(R.id.bookMarkView, 6);
        sparseIntArray.put(R.id.img_front, 7);
        sparseIntArray.put(R.id.iv_collect, 8);
        sparseIntArray.put(R.id.img_check, 9);
        sparseIntArray.put(R.id.tv_progress, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 11, null, D);
        BookMarkView bookMarkView = (BookMarkView) objArrM[6];
        CardView cardView = (CardView) objArrM[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        ImageView imageView = (ImageView) objArrM[9];
        View view2 = (View) objArrM[7];
        RoundImageView roundImageView = (RoundImageView) objArrM[3];
        ImageView imageView2 = (ImageView) objArrM[8];
        HallWatchHistoryProgress hallWatchHistoryProgress = (HallWatchHistoryProgress) objArrM[5];
        TextView textView = (TextView) objArrM[1];
        CountDownTextView countDownTextView = (CountDownTextView) objArrM[4];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[10];
        this.q = bookMarkView;
        this.r = cardView;
        this.s = constraintLayout;
        this.t = imageView;
        this.u = view2;
        this.v = roundImageView;
        this.w = imageView2;
        this.x = hallWatchHistoryProgress;
        this.y = textView;
        this.z = countDownTextView;
        this.A = appCompatTextView;
        this.C = -1L;
        constraintLayout.setTag(null);
        textView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.C;
            this.C = 0L;
        }
        LibraryBookBean libraryBookBean = this.B;
        long j2 = j & 3;
        String book_title = (j2 == 0 || libraryBookBean == null) ? null : libraryBookBean.getBook_title();
        if (j2 != 0) {
            sa2.O(this.y, book_title);
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.C = 2L;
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
        this.B = (LibraryBookBean) obj;
        synchronized (this) {
            this.C |= 1;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
