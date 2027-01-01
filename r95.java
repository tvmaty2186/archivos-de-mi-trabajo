package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class r95 extends w7b {
    public static final SparseIntArray y;
    public final ImageView q;
    public final View r;
    public final ImageView s;
    public final ConstraintLayout t;
    public final View u;
    public final TextView v;
    public final TextView w;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.iv_icon, 1);
        sparseIntArray.put(R.id.tv_text, 2);
        sparseIntArray.put(R.id.tv_sub_text, 3);
        sparseIntArray.put(R.id.red_point, 4);
        sparseIntArray.put(R.id.arrow, 5);
        sparseIntArray.put(R.id.divider, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r95(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 7, null, y);
        ImageView imageView = (ImageView) objArrM[5];
        View view2 = (View) objArrM[6];
        ImageView imageView2 = (ImageView) objArrM[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        View view3 = (View) objArrM[4];
        TextView textView = (TextView) objArrM[3];
        TextView textView2 = (TextView) objArrM[2];
        this.q = imageView;
        this.r = view2;
        this.s = imageView2;
        this.t = constraintLayout;
        this.u = view3;
        this.v = textView;
        this.w = textView2;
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
