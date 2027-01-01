package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.CustomHorizontalProgress;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class db5 extends w7b {
    public static final SparseIntArray A;
    public final BookMarkView q;
    public final CheckBox r;
    public final View s;
    public final FrameLayout t;
    public final RoundImageView u;
    public final LinearLayout v;
    public final CustomHorizontalProgress w;
    public final TextView x;
    public final TextView y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.cb_select, 1);
        sparseIntArray.put(R.id.fl_cover, 2);
        sparseIntArray.put(R.id.iv_cover, 3);
        sparseIntArray.put(R.id.cover_bottom_mask, 4);
        sparseIntArray.put(R.id.play_progress, 5);
        sparseIntArray.put(R.id.book_mark, 6);
        sparseIntArray.put(R.id.tv_title, 7);
        sparseIntArray.put(R.id.ll_tags, 8);
        sparseIntArray.put(R.id.tv_status, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 10, null, A);
        BookMarkView bookMarkView = (BookMarkView) objArrM[6];
        CheckBox checkBox = (CheckBox) objArrM[1];
        View view2 = (View) objArrM[4];
        FrameLayout frameLayout = (FrameLayout) objArrM[2];
        RoundImageView roundImageView = (RoundImageView) objArrM[3];
        LinearLayout linearLayout = (LinearLayout) objArrM[8];
        CustomHorizontalProgress customHorizontalProgress = (CustomHorizontalProgress) objArrM[5];
        TextView textView = (TextView) objArrM[9];
        TextView textView2 = (TextView) objArrM[7];
        this.q = bookMarkView;
        this.r = checkBox;
        this.s = view2;
        this.t = frameLayout;
        this.u = roundImageView;
        this.v = linearLayout;
        this.w = customHorizontalProgress;
        this.x = textView;
        this.y = textView2;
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
