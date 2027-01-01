package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class kj2 extends w7b {
    public static final SparseIntArray y;
    public final View q;
    public final ConstraintLayout r;
    public final ImageView s;
    public final AppCompatTextView t;
    public final AppCompatTextView u;
    public final AppCompatTextView v;
    public final AppCompatTextView w;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 1);
        sparseIntArray.put(R.id.tv_subtitle, 2);
        sparseIntArray.put(R.id.bg_img, 3);
        sparseIntArray.put(R.id.iv_img_vote, 4);
        sparseIntArray.put(R.id.tv_redeem, 5);
        sparseIntArray.put(R.id.tv_cancel, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 7, null, y);
        View view2 = (View) objArrM[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        ImageView imageView = (ImageView) objArrM[4];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[6];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[5];
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrM[2];
        AppCompatTextView appCompatTextView4 = (AppCompatTextView) objArrM[1];
        this.q = view2;
        this.r = constraintLayout;
        this.s = imageView;
        this.t = appCompatTextView;
        this.u = appCompatTextView2;
        this.v = appCompatTextView3;
        this.w = appCompatTextView4;
        this.x = -1L;
        constraintLayout.setTag(null);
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
