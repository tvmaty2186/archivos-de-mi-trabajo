package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.ItemFilterTagLayout;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class t95 extends w7b {
    public static final SparseIntArray A;
    public final BookMarkView q;
    public final ImageView r;
    public final RoundImageView s;
    public final ItemFilterTagLayout t;
    public final TextView u;
    public final TextView v;
    public final TextView w;
    public final TextView x;
    public final TextView y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.img_poster, 2);
        sparseIntArray.put(R.id.bookMarkView, 3);
        sparseIntArray.put(R.id.cl_play_count_view, 4);
        sparseIntArray.put(R.id.tv_book_name, 5);
        sparseIntArray.put(R.id.ll_tag, 6);
        sparseIntArray.put(R.id.tv_tag1, 7);
        sparseIntArray.put(R.id.tv_tag2, 8);
        sparseIntArray.put(R.id.tv_des, 9);
        sparseIntArray.put(R.id.img_collect_icon, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t95(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 11, null, A);
        BookMarkView bookMarkView = (BookMarkView) objArrM[3];
        ImageView imageView = (ImageView) objArrM[10];
        RoundImageView roundImageView = (RoundImageView) objArrM[2];
        ItemFilterTagLayout itemFilterTagLayout = (ItemFilterTagLayout) objArrM[6];
        TextView textView = (TextView) objArrM[5];
        TextView textView2 = (TextView) objArrM[9];
        TextView textView3 = (TextView) objArrM[1];
        TextView textView4 = (TextView) objArrM[7];
        TextView textView5 = (TextView) objArrM[8];
        this.q = bookMarkView;
        this.r = imageView;
        this.s = roundImageView;
        this.t = itemFilterTagLayout;
        this.u = textView;
        this.v = textView2;
        this.w = textView3;
        this.x = textView4;
        this.y = textView5;
        this.z = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        textView3.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.z;
            this.z = 0L;
        }
        if ((j & 1) != 0) {
            ou2.a(this.w);
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.z = 1L;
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
