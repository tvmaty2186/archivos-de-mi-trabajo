package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class em2 extends w7b {
    public static final SparseIntArray w;
    public final ConstraintLayout q;
    public final ImageView r;
    public final TextView s;
    public final TextView t;
    public final TextView u;
    public long v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        w = sparseIntArray;
        sparseIntArray.put(R.id.cl_content, 1);
        sparseIntArray.put(R.id.tv_title, 2);
        sparseIntArray.put(R.id.tv_message, 3);
        sparseIntArray.put(R.id.tv_got_it, 4);
        sparseIntArray.put(R.id.iv_close, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public em2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 6, null, w);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[1];
        ImageView imageView = (ImageView) objArrM[5];
        TextView textView = (TextView) objArrM[4];
        TextView textView2 = (TextView) objArrM[3];
        TextView textView3 = (TextView) objArrM[2];
        this.q = constraintLayout;
        this.r = imageView;
        this.s = textView;
        this.t = textView2;
        this.u = textView3;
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
