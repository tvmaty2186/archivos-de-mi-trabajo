package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class lb5 extends w7b {
    public static final SparseIntArray z;
    public final BookMarkView q;
    public final CardView r;
    public final RoundImageView s;
    public final ImageView t;
    public final View u;
    public final TextView v;
    public final TextView w;
    public final AppCompatTextView x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(R.id.c_poster, 1);
        sparseIntArray.put(R.id.img_poster, 2);
        sparseIntArray.put(R.id.bookMarkView, 3);
        sparseIntArray.put(R.id.iv_collect, 4);
        sparseIntArray.put(R.id.play_count_background, 5);
        sparseIntArray.put(R.id.tv_play_count, 6);
        sparseIntArray.put(R.id.tv_book_name, 7);
        sparseIntArray.put(R.id.tv_tag, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 9, null, z);
        BookMarkView bookMarkView = (BookMarkView) objArrM[3];
        CardView cardView = (CardView) objArrM[1];
        RoundImageView roundImageView = (RoundImageView) objArrM[2];
        ImageView imageView = (ImageView) objArrM[4];
        View view2 = (View) objArrM[5];
        TextView textView = (TextView) objArrM[7];
        TextView textView2 = (TextView) objArrM[6];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[8];
        this.q = bookMarkView;
        this.r = cardView;
        this.s = roundImageView;
        this.t = imageView;
        this.u = view2;
        this.v = textView;
        this.w = textView2;
        this.x = appCompatTextView;
        this.y = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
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
            this.y = 2L;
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
