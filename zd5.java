package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zd5 extends w7b {
    public static final SparseIntArray x;
    public final BookMarkView q;
    public final ConstraintLayout r;
    public final RoundImageView s;
    public final TextView t;
    public final TextView u;
    public final TextView v;
    public long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.cl_poster_container, 1);
        sparseIntArray.put(R.id.iv_book_poster, 2);
        sparseIntArray.put(R.id.bookMarkView, 3);
        sparseIntArray.put(R.id.cl_play_count_view, 4);
        sparseIntArray.put(R.id.tv_play_count, 5);
        sparseIntArray.put(R.id.tv_book_name, 6);
        sparseIntArray.put(R.id.tv_sub_title, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zd5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 8, null, x);
        BookMarkView bookMarkView = (BookMarkView) objArrM[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[1];
        RoundImageView roundImageView = (RoundImageView) objArrM[2];
        TextView textView = (TextView) objArrM[6];
        TextView textView2 = (TextView) objArrM[5];
        TextView textView3 = (TextView) objArrM[7];
        this.q = bookMarkView;
        this.r = constraintLayout;
        this.s = roundImageView;
        this.t = textView;
        this.u = textView2;
        this.v = textView3;
        this.w = -1L;
        ((LinearLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.w = 0L;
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
            this.w = 1L;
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
