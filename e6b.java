package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.HallWatchHistoryProgress;
import com.newleaf.app.android.victor.view.roundview.RoundConstraintLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class e6b extends d6b {
    public static final SparseIntArray D;
    public long C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(R.id.iv_book_cover, 2);
        sparseIntArray.put(R.id.view_bottom_mask, 3);
        sparseIntArray.put(R.id.play_progress, 4);
        sparseIntArray.put(R.id.tv_play_count, 5);
        sparseIntArray.put(R.id.bookMarkView, 6);
        sparseIntArray.put(R.id.book_cover_collect_stub, 7);
        sparseIntArray.put(R.id.book_cover_selection_stub, 8);
        sparseIntArray.put(R.id.tv_book_name, 9);
        sparseIntArray.put(R.id.tv_tag, 10);
        sparseIntArray.put(R.id.tv_progress, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public e6b(View[] viewArr) {
        Object[] objArrN = w7b.n(viewArr, 12, D);
        super(null, viewArr[0], (ConstraintLayout) objArrN[1], new geb((ViewStub) objArrN[7]), new geb((ViewStub) objArrN[8]), (BookMarkView) objArrN[6], (RoundConstraintLayout) objArrN[0], (AppCompatImageView) objArrN[2], (HallWatchHistoryProgress) objArrN[4], (TextView) objArrN[9], (TextView) objArrN[5], (TextView) objArrN[11], (TextView) objArrN[10], (View) objArrN[3]);
        this.C = -1L;
        this.q.setTag(null);
        this.r.c = this;
        this.s.c = this;
        this.u.setTag(null);
        t(viewArr);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.C = 0L;
        }
        w7b w7bVar = (w7b) this.r.b;
        if (w7bVar != null) {
            w7bVar.g();
        }
        w7b w7bVar2 = (w7b) this.s.b;
        if (w7bVar2 != null) {
            w7bVar2.g();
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
            this.C = 1L;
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
