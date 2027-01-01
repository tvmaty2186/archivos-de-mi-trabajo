package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class dm2 extends w7b {
    public static final SparseIntArray A;
    public final ConstraintLayout q;
    public final RoundImageView r;
    public final ImageView s;
    public final ImageView t;
    public final TextView u;
    public final TextView v;
    public final TextView w;
    public final View x;
    public final View y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.cl_content, 1);
        sparseIntArray.put(R.id.iv_book_poster, 2);
        sparseIntArray.put(R.id.tv_title, 3);
        sparseIntArray.put(R.id.tv_des, 4);
        sparseIntArray.put(R.id.v_start_btn, 5);
        sparseIntArray.put(R.id.iv_start, 6);
        sparseIntArray.put(R.id.tv_start, 7);
        sparseIntArray.put(R.id.v_collect_bg, 8);
        sparseIntArray.put(R.id.iv_collect, 9);
        sparseIntArray.put(R.id.space, 10);
        sparseIntArray.put(R.id.iv_close, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dm2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 12, null, A);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[1];
        RoundImageView roundImageView = (RoundImageView) objArrM[2];
        ImageView imageView = (ImageView) objArrM[11];
        ImageView imageView2 = (ImageView) objArrM[9];
        TextView textView = (TextView) objArrM[4];
        TextView textView2 = (TextView) objArrM[7];
        TextView textView3 = (TextView) objArrM[3];
        View view2 = (View) objArrM[8];
        View view3 = (View) objArrM[5];
        this.q = constraintLayout;
        this.r = roundImageView;
        this.s = imageView;
        this.t = imageView2;
        this.u = textView;
        this.v = textView2;
        this.w = textView3;
        this.x = view2;
        this.y = view3;
        this.z = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.z = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.z = 1L;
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
