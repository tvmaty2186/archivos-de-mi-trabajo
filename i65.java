package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.ItemFilterTagLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i65 extends w7b {
    public static final SparseIntArray A;
    public final BookMarkView q;
    public final FrameLayout r;
    public final ImageView s;
    public final ImageView t;
    public final ItemFilterTagLayout u;
    public final AppCompatTextView v;
    public final TextView w;
    public final TextView x;
    public final FrameLayout y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.img_poster, 1);
        sparseIntArray.put(R.id.img_fg_bottom, 2);
        sparseIntArray.put(R.id.ll_decorator, 3);
        sparseIntArray.put(R.id.img_title, 4);
        sparseIntArray.put(R.id.tag_layout, 5);
        sparseIntArray.put(R.id.book_mark, 6);
        sparseIntArray.put(R.id.tv_tag1, 7);
        sparseIntArray.put(R.id.tv_tag2, 8);
        sparseIntArray.put(R.id.fl_play_view, 9);
        sparseIntArray.put(R.id.tv_play_text, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i65(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 11, null, A);
        BookMarkView bookMarkView = (BookMarkView) objArrM[6];
        FrameLayout frameLayout = (FrameLayout) objArrM[9];
        ImageView imageView = (ImageView) objArrM[1];
        ImageView imageView2 = (ImageView) objArrM[4];
        ItemFilterTagLayout itemFilterTagLayout = (ItemFilterTagLayout) objArrM[5];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[10];
        TextView textView = (TextView) objArrM[7];
        TextView textView2 = (TextView) objArrM[8];
        this.q = bookMarkView;
        this.r = frameLayout;
        this.s = imageView;
        this.t = imageView2;
        this.u = itemFilterTagLayout;
        this.v = appCompatTextView;
        this.w = textView;
        this.x = textView2;
        this.z = -1L;
        FrameLayout frameLayout2 = (FrameLayout) objArrM[0];
        this.y = frameLayout2;
        frameLayout2.setTag(null);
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
