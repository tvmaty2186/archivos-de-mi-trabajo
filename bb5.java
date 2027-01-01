package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class bb5 extends w7b {
    public static final SparseIntArray y;
    public final RoundImageView q;
    public final AppCompatImageView r;
    public final AppCompatTextView s;
    public final AppCompatTextView t;
    public final AppCompatTextView u;
    public final AppCompatTextView v;
    public final View w;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.img_avatar, 1);
        sparseIntArray.put(R.id.tv_name, 2);
        sparseIntArray.put(R.id.tv_series, 3);
        sparseIntArray.put(R.id.view_line, 4);
        sparseIntArray.put(R.id.tv_followed, 5);
        sparseIntArray.put(R.id.tv_message_num, 6);
        sparseIntArray.put(R.id.img_more, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 8, null, y);
        RoundImageView roundImageView = (RoundImageView) objArrM[1];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrM[7];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[5];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[6];
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrM[2];
        AppCompatTextView appCompatTextView4 = (AppCompatTextView) objArrM[3];
        View view2 = (View) objArrM[4];
        this.q = roundImageView;
        this.r = appCompatImageView;
        this.s = appCompatTextView;
        this.t = appCompatTextView2;
        this.u = appCompatTextView3;
        this.v = appCompatTextView4;
        this.w = view2;
        this.x = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.x = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.x != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.x = 2L;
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
