package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class yk2 extends w7b {
    public static final SparseIntArray y;
    public final ConstraintLayout q;
    public final AppCompatImageView r;
    public final TextView s;
    public final TextView t;
    public final TextView u;
    public final View v;
    public final View w;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.cl_sub_view, 1);
        sparseIntArray.put(R.id.view_backgroud, 2);
        sparseIntArray.put(R.id.iv_head_img, 3);
        sparseIntArray.put(R.id.iv_decoration_img, 4);
        sparseIntArray.put(R.id.tv_desc1, 5);
        sparseIntArray.put(R.id.tv_desc2, 6);
        sparseIntArray.put(R.id.tv_turn_on, 7);
        sparseIntArray.put(R.id.view_place, 8);
        sparseIntArray.put(R.id.iv_close, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 10, null, y);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[1];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrM[9];
        TextView textView = (TextView) objArrM[5];
        TextView textView2 = (TextView) objArrM[6];
        TextView textView3 = (TextView) objArrM[7];
        View view2 = (View) objArrM[2];
        View view3 = (View) objArrM[8];
        this.q = constraintLayout;
        this.r = appCompatImageView;
        this.s = textView;
        this.t = textView2;
        this.u = textView3;
        this.v = view2;
        this.w = view3;
        this.x = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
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
