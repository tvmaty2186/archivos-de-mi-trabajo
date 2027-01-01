package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class kd5 extends w7b {
    public static final SparseIntArray z;
    public final BookMarkView q;
    public final RoundImageView r;
    public final ProgressBar s;
    public final RelativeLayout t;
    public final TextView u;
    public final TextView v;
    public final TextView w;
    public final TextView x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(R.id.iv_book_poster, 1);
        sparseIntArray.put(R.id.bookMarkView, 2);
        sparseIntArray.put(R.id.tv_viewed, 3);
        sparseIntArray.put(R.id.tv_title, 4);
        sparseIntArray.put(R.id.tv_desc, 5);
        sparseIntArray.put(R.id.rl_play, 6);
        sparseIntArray.put(R.id.pb_progress, 7);
        sparseIntArray.put(R.id.tv_play, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 9, null, z);
        BookMarkView bookMarkView = (BookMarkView) objArrM[2];
        RoundImageView roundImageView = (RoundImageView) objArrM[1];
        ProgressBar progressBar = (ProgressBar) objArrM[7];
        RelativeLayout relativeLayout = (RelativeLayout) objArrM[6];
        TextView textView = (TextView) objArrM[5];
        TextView textView2 = (TextView) objArrM[8];
        TextView textView3 = (TextView) objArrM[4];
        TextView textView4 = (TextView) objArrM[3];
        this.q = bookMarkView;
        this.r = roundImageView;
        this.s = progressBar;
        this.t = relativeLayout;
        this.u = textView;
        this.v = textView2;
        this.w = textView3;
        this.x = textView4;
        this.y = -1L;
        ((RelativeLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.y = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.y = 1L;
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
