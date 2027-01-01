package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class r85 extends w7b {
    public static final SparseIntArray x;
    public final AppCompatImageView q;
    public final AppCompatImageView r;
    public final AppCompatImageView s;
    public final FrameLayout t;
    public final AppCompatTextView u;
    public final AppCompatTextView v;
    public long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 1);
        sparseIntArray.put(R.id.tv_subtitle, 2);
        sparseIntArray.put(R.id.stacked_covers, 3);
        sparseIntArray.put(R.id.iv_cover_third, 4);
        sparseIntArray.put(R.id.iv_cover_second, 5);
        sparseIntArray.put(R.id.iv_cover_first, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r85(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 7, null, x);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrM[6];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrM[5];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrM[4];
        FrameLayout frameLayout = (FrameLayout) objArrM[3];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[2];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[1];
        this.q = appCompatImageView;
        this.r = appCompatImageView2;
        this.s = appCompatImageView3;
        this.t = frameLayout;
        this.u = appCompatTextView;
        this.v = appCompatTextView2;
        this.w = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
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
