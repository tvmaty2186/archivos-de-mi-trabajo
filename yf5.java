package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class yf5 extends w7b {
    public static final SparseIntArray x;
    public final ImageView q;
    public final ImageView r;
    public final ConstraintLayout s;
    public final TextView t;
    public final TextView u;
    public final TextView v;
    public long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.iv_icon, 1);
        sparseIntArray.put(R.id.text_container, 2);
        sparseIntArray.put(R.id.tv_text, 3);
        sparseIntArray.put(R.id.tv_sub_text, 4);
        sparseIntArray.put(R.id.tv_novel_new, 5);
        sparseIntArray.put(R.id.arrow, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yf5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 7, null, x);
        ImageView imageView = (ImageView) objArrM[6];
        ImageView imageView2 = (ImageView) objArrM[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        TextView textView = (TextView) objArrM[5];
        TextView textView2 = (TextView) objArrM[4];
        TextView textView3 = (TextView) objArrM[3];
        this.q = imageView;
        this.r = imageView2;
        this.s = constraintLayout;
        this.t = textView;
        this.u = textView2;
        this.v = textView3;
        this.w = -1L;
        constraintLayout.setTag(null);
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
