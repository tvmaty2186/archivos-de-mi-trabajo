package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.SLoadingIndicatorView2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class y65 extends w7b {
    public static final SparseIntArray w;
    public final ImageView q;
    public final ImageView r;
    public final SLoadingIndicatorView2 s;
    public final AppCompatTextView t;
    public final View u;
    public long v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        w = sparseIntArray;
        sparseIntArray.put(R.id.img_bg, 1);
        sparseIntArray.put(R.id.tv_chapter_name, 2);
        sparseIntArray.put(R.id.view_recent_update, 3);
        sparseIntArray.put(R.id.lottie_view, 4);
        sparseIntArray.put(R.id.img_mark, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y65(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 6, null, w);
        ImageView imageView = (ImageView) objArrM[1];
        ImageView imageView2 = (ImageView) objArrM[5];
        SLoadingIndicatorView2 sLoadingIndicatorView2 = (SLoadingIndicatorView2) objArrM[4];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[2];
        View view2 = (View) objArrM[3];
        this.q = imageView;
        this.r = imageView2;
        this.s = sLoadingIndicatorView2;
        this.t = appCompatTextView;
        this.u = view2;
        this.v = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.v = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.v != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.v = 1L;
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
