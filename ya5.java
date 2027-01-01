package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ya5 extends w7b {
    public static final SparseIntArray B;
    public long A;
    public final ConstraintLayout q;
    public final AppCompatImageView r;
    public final RoundImageView s;
    public final AppCompatImageView t;
    public final AppCompatTextView u;
    public final AppCompatTextView v;
    public final TextView w;
    public final TextView x;
    public final AppCompatTextView y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 1);
        sparseIntArray.put(R.id.iv_red_point, 2);
        sparseIntArray.put(R.id.v_line, 3);
        sparseIntArray.put(R.id.iv_book_poster, 4);
        sparseIntArray.put(R.id.tv_book_name, 5);
        sparseIntArray.put(R.id.ll_tag, 6);
        sparseIntArray.put(R.id.tv_tag1, 7);
        sparseIntArray.put(R.id.tv_tag2, 8);
        sparseIntArray.put(R.id.cl_actor, 9);
        sparseIntArray.put(R.id.iv_actor_icon, 10);
        sparseIntArray.put(R.id.tv_actor_name, 11);
        sparseIntArray.put(R.id.iv_icon, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 13, null, B);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[9];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrM[10];
        RoundImageView roundImageView = (RoundImageView) objArrM[4];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrM[2];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[11];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[5];
        TextView textView = (TextView) objArrM[7];
        TextView textView2 = (TextView) objArrM[8];
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrM[1];
        View view2 = (View) objArrM[3];
        this.q = constraintLayout;
        this.r = appCompatImageView;
        this.s = roundImageView;
        this.t = appCompatImageView2;
        this.u = appCompatTextView;
        this.v = appCompatTextView2;
        this.w = textView;
        this.x = textView2;
        this.y = appCompatTextView3;
        this.z = view2;
        this.A = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.A = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.A = 1L;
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
