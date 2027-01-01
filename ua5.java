package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.CountDownTextView;
import com.newleaf.app.android.victor.view.HallWatchHistoryProgress;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ua5 extends w7b {
    public static final SparseIntArray B;
    public long A;
    public final BookMarkView q;
    public final ConstraintLayout r;
    public final ImageView s;
    public final ImageView t;
    public final RoundImageView u;
    public final HallWatchHistoryProgress v;
    public final TextView w;
    public final CountDownTextView x;
    public final AppCompatTextView y;
    public LibraryBookBean z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.cl_poster, 2);
        sparseIntArray.put(R.id.c_poster, 3);
        sparseIntArray.put(R.id.img_poster, 4);
        sparseIntArray.put(R.id.tv_count_down_time, 5);
        sparseIntArray.put(R.id.play_progress, 6);
        sparseIntArray.put(R.id.bookMarkView, 7);
        sparseIntArray.put(R.id.img_front, 8);
        sparseIntArray.put(R.id.img_check, 9);
        sparseIntArray.put(R.id.tv_progress, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ua5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 11, null, B);
        BookMarkView bookMarkView = (BookMarkView) objArrM[7];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[2];
        ImageView imageView = (ImageView) objArrM[9];
        ImageView imageView2 = (ImageView) objArrM[8];
        RoundImageView roundImageView = (RoundImageView) objArrM[4];
        HallWatchHistoryProgress hallWatchHistoryProgress = (HallWatchHistoryProgress) objArrM[6];
        TextView textView = (TextView) objArrM[1];
        CountDownTextView countDownTextView = (CountDownTextView) objArrM[5];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[10];
        this.q = bookMarkView;
        this.r = constraintLayout;
        this.s = imageView;
        this.t = imageView2;
        this.u = roundImageView;
        this.v = hallWatchHistoryProgress;
        this.w = textView;
        this.x = countDownTextView;
        this.y = appCompatTextView;
        this.A = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        textView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.A;
            this.A = 0L;
        }
        LibraryBookBean libraryBookBean = this.z;
        long j2 = j & 3;
        String book_title = (j2 == 0 || libraryBookBean == null) ? null : libraryBookBean.getBook_title();
        if (j2 != 0) {
            sa2.O(this.w, book_title);
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.A = 2L;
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
        this.z = (LibraryBookBean) obj;
        synchronized (this) {
            this.A |= 1;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
