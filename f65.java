package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.BookMarkView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class f65 extends w7b {
    public static final SparseIntArray z;
    public final BookMarkView q;
    public final FrameLayout r;
    public final FrameLayout s;
    public final ImageView t;
    public final ImageView u;
    public final AppCompatTextView v;
    public final TextView w;
    public final TextView x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(R.id.img_poster, 1);
        sparseIntArray.put(R.id.img_fg_bottom, 2);
        sparseIntArray.put(R.id.ll_decorator, 3);
        sparseIntArray.put(R.id.img_title, 4);
        sparseIntArray.put(R.id.book_mark, 5);
        sparseIntArray.put(R.id.tv_tag1, 6);
        sparseIntArray.put(R.id.tv_tag2, 7);
        sparseIntArray.put(R.id.fl_play_view, 8);
        sparseIntArray.put(R.id.tv_play_text, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f65(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 10, null, z);
        BookMarkView bookMarkView = (BookMarkView) objArrM[5];
        FrameLayout frameLayout = (FrameLayout) objArrM[0];
        FrameLayout frameLayout2 = (FrameLayout) objArrM[8];
        ImageView imageView = (ImageView) objArrM[1];
        ImageView imageView2 = (ImageView) objArrM[4];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[9];
        TextView textView = (TextView) objArrM[6];
        TextView textView2 = (TextView) objArrM[7];
        this.q = bookMarkView;
        this.r = frameLayout;
        this.s = frameLayout2;
        this.t = imageView;
        this.u = imageView2;
        this.v = appCompatTextView;
        this.w = textView;
        this.x = textView2;
        this.y = -1L;
        frameLayout.setTag(null);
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
