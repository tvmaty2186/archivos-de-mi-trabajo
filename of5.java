package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class of5 extends w7b {
    public static final SparseIntArray y;
    public final ConstraintLayout q;
    public final AppCompatImageView r;
    public final LinearLayout s;
    public final AppCompatTextView t;
    public final AppCompatTextView u;
    public final AppCompatTextView v;
    public final FrameLayout w;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.cl_content, 1);
        sparseIntArray.put(R.id.ll_text, 2);
        sparseIntArray.put(R.id.tv_title, 3);
        sparseIntArray.put(R.id.tv_content, 4);
        sparseIntArray.put(R.id.icon_coins, 5);
        sparseIntArray.put(R.id.tv_price, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public of5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 7, null, y);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[1];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrM[5];
        LinearLayout linearLayout = (LinearLayout) objArrM[2];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[4];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[6];
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrM[3];
        this.q = constraintLayout;
        this.r = appCompatImageView;
        this.s = linearLayout;
        this.t = appCompatTextView;
        this.u = appCompatTextView2;
        this.v = appCompatTextView3;
        this.x = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrM[0];
        this.w = frameLayout;
        frameLayout.setTag(null);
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
            this.x = 1L;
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
