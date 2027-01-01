package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.CustomHorizontalProgress;
import com.newleaf.app.android.victor.view.ItemFilterTagLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ec5 extends w7b {
    public static final SparseIntArray A;
    public final BookMarkView q;
    public final FrameLayout r;
    public final AppCompatImageView s;
    public final ItemFilterTagLayout t;
    public final CustomHorizontalProgress u;
    public final AppCompatTextView v;
    public final AppCompatTextView w;
    public final AppCompatTextView x;
    public final AppCompatTextView y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.fl_cover, 1);
        sparseIntArray.put(R.id.iv_cover, 2);
        sparseIntArray.put(R.id.play_progress, 3);
        sparseIntArray.put(R.id.book_mark_view, 4);
        sparseIntArray.put(R.id.tv_title, 5);
        sparseIntArray.put(R.id.ll_tags, 6);
        sparseIntArray.put(R.id.tv_tag_first, 7);
        sparseIntArray.put(R.id.tv_tag_second, 8);
        sparseIntArray.put(R.id.tv_description, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 10, null, A);
        BookMarkView bookMarkView = (BookMarkView) objArrM[4];
        FrameLayout frameLayout = (FrameLayout) objArrM[1];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrM[2];
        ItemFilterTagLayout itemFilterTagLayout = (ItemFilterTagLayout) objArrM[6];
        CustomHorizontalProgress customHorizontalProgress = (CustomHorizontalProgress) objArrM[3];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[9];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[7];
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrM[8];
        AppCompatTextView appCompatTextView4 = (AppCompatTextView) objArrM[5];
        this.q = bookMarkView;
        this.r = frameLayout;
        this.s = appCompatImageView;
        this.t = itemFilterTagLayout;
        this.u = customHorizontalProgress;
        this.v = appCompatTextView;
        this.w = appCompatTextView2;
        this.x = appCompatTextView3;
        this.y = appCompatTextView4;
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
