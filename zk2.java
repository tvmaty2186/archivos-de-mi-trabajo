package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.RoundImageView;
import com.opensource.svgaplayer.SVGAImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zk2 extends w7b {
    public static final SparseIntArray v;
    public final ConstraintLayout q;
    public final AppCompatImageView r;
    public final RoundImageView s;
    public final SVGAImageView t;
    public long u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        v = sparseIntArray;
        sparseIntArray.put(R.id.cl_content, 1);
        sparseIntArray.put(R.id.iv_img, 2);
        sparseIntArray.put(R.id.svga_img, 3);
        sparseIntArray.put(R.id.iv_close, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 5, null, v);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[1];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrM[4];
        RoundImageView roundImageView = (RoundImageView) objArrM[2];
        SVGAImageView sVGAImageView = (SVGAImageView) objArrM[3];
        this.q = constraintLayout;
        this.r = appCompatImageView;
        this.s = roundImageView;
        this.t = sVGAImageView;
        this.u = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.u = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.u != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.u = 1L;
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
