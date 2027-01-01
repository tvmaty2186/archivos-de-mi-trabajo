package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class hn2 extends w7b {
    public static final SparseIntArray y;
    public final ConstraintLayout q;
    public final ConstraintLayout r;
    public final ImageView s;
    public final View t;
    public final TextView u;
    public final TextView v;
    public final View w;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.cl_content, 1);
        sparseIntArray.put(R.id.tv_title, 2);
        sparseIntArray.put(R.id.iv_close, 3);
        sparseIntArray.put(R.id.view_light_shadow, 4);
        sparseIntArray.put(R.id.line, 5);
        sparseIntArray.put(R.id.ll_scroll, 6);
        sparseIntArray.put(R.id.scroll_layout, 7);
        sparseIntArray.put(R.id.tv_content, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hn2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 9, null, y);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[1];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[0];
        ImageView imageView = (ImageView) objArrM[3];
        View view2 = (View) objArrM[5];
        TextView textView = (TextView) objArrM[8];
        TextView textView2 = (TextView) objArrM[2];
        View view3 = (View) objArrM[4];
        this.q = constraintLayout;
        this.r = constraintLayout2;
        this.s = imageView;
        this.t = view2;
        this.u = textView;
        this.v = textView2;
        this.w = view3;
        this.x = -1L;
        constraintLayout2.setTag(null);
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
