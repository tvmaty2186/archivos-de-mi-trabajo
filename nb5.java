package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.BookCoverView;
import com.newleaf.app.android.victor.view.CountDownTextView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class nb5 extends w7b {
    public static final SparseIntArray u;
    public final BookCoverView q;
    public final CountDownTextView r;
    public final FrameLayout s;
    public long t;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        u = sparseIntArray;
        sparseIntArray.put(R.id.book_cover, 1);
        sparseIntArray.put(R.id.tv_count_down_time, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 3, null, u);
        BookCoverView bookCoverView = (BookCoverView) objArrM[1];
        CountDownTextView countDownTextView = (CountDownTextView) objArrM[2];
        this.q = bookCoverView;
        this.r = countDownTextView;
        this.t = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrM[0];
        this.s = frameLayout;
        frameLayout.setTag(null);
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
            this.t = 2L;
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
        return true;
    }
}
