package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.ItemFilterTagLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class cf5 extends w7b {
    public static final SparseIntArray A;
    public final BookMarkView q;
    public final ConstraintLayout r;
    public final ImageView s;
    public final ImageView t;
    public final ItemFilterTagLayout u;
    public final TextView v;
    public final TextView w;
    public final TextView x;
    public final TextView y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.iv_checkbox, 1);
        sparseIntArray.put(R.id.cl_book_content, 2);
        sparseIntArray.put(R.id.iv_cover, 3);
        sparseIntArray.put(R.id.book_mark_view, 4);
        sparseIntArray.put(R.id.tv_book_title, 5);
        sparseIntArray.put(R.id.ll_tags, 6);
        sparseIntArray.put(R.id.tv_tag_1, 7);
        sparseIntArray.put(R.id.tv_tag_2, 8);
        sparseIntArray.put(R.id.tv_book_desc, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 10, null, A);
        BookMarkView bookMarkView = (BookMarkView) objArrM[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[2];
        ImageView imageView = (ImageView) objArrM[1];
        ImageView imageView2 = (ImageView) objArrM[3];
        ItemFilterTagLayout itemFilterTagLayout = (ItemFilterTagLayout) objArrM[6];
        TextView textView = (TextView) objArrM[9];
        TextView textView2 = (TextView) objArrM[5];
        TextView textView3 = (TextView) objArrM[7];
        TextView textView4 = (TextView) objArrM[8];
        this.q = bookMarkView;
        this.r = constraintLayout;
        this.s = imageView;
        this.t = imageView2;
        this.u = itemFilterTagLayout;
        this.v = textView;
        this.w = textView2;
        this.x = textView3;
        this.y = textView4;
        this.z = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.z = 0L;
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
