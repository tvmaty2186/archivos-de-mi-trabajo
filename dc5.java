package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.CustomHorizontalProgress;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class dc5 extends w7b {
    public static final SparseIntArray w;
    public final BookMarkView q;
    public final FrameLayout r;
    public final RoundImageView s;
    public final CustomHorizontalProgress t;
    public final AppCompatTextView u;
    public long v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        w = sparseIntArray;
        sparseIntArray.put(R.id.fl_cover, 1);
        sparseIntArray.put(R.id.iv_cover, 2);
        sparseIntArray.put(R.id.play_progress, 3);
        sparseIntArray.put(R.id.bookMarkView, 4);
        sparseIntArray.put(R.id.tv_book_title, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 6, null, w);
        BookMarkView bookMarkView = (BookMarkView) objArrM[4];
        FrameLayout frameLayout = (FrameLayout) objArrM[1];
        RoundImageView roundImageView = (RoundImageView) objArrM[2];
        CustomHorizontalProgress customHorizontalProgress = (CustomHorizontalProgress) objArrM[3];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[5];
        this.q = bookMarkView;
        this.r = frameLayout;
        this.s = roundImageView;
        this.t = customHorizontalProgress;
        this.u = appCompatTextView;
        this.v = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.v = 0L;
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
