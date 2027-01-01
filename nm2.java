package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class nm2 extends w7b {
    public static final SparseIntArray w;
    public final ImageView q;
    public final RelativeLayout r;
    public final TextView s;
    public final TextView t;
    public final View u;
    public long v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        w = sparseIntArray;
        sparseIntArray.put(R.id.rl_content, 1);
        sparseIntArray.put(R.id.tv_content, 2);
        sparseIntArray.put(R.id.view_line, 3);
        sparseIntArray.put(R.id.tv_ok, 4);
        sparseIntArray.put(R.id.iv_close, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nm2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 6, null, w);
        ImageView imageView = (ImageView) objArrM[5];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        RelativeLayout relativeLayout = (RelativeLayout) objArrM[1];
        TextView textView = (TextView) objArrM[2];
        TextView textView2 = (TextView) objArrM[4];
        View view2 = (View) objArrM[3];
        this.q = imageView;
        this.r = relativeLayout;
        this.s = textView;
        this.t = textView2;
        this.u = view2;
        this.v = -1L;
        constraintLayout.setTag(null);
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
