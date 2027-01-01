package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.legacy.widget.Space;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.CountDownText;
import com.newleaf.app.android.victor.view.NoTouchRecyclerView;
import com.newleaf.app.android.victor.view.ObliqueLineTextView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class lg5 extends w7b {
    public static final SparseIntArray D;
    public final View A;
    public final View B;
    public long C;
    public final ConstraintLayout q;
    public final LinearLayout r;
    public final NoTouchRecyclerView s;
    public final Space t;
    public final CountDownText u;
    public final TextView v;
    public final TextView w;
    public final AppCompatTextView x;
    public final ObliqueLineTextView y;
    public final AppCompatTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 1);
        sparseIntArray.put(R.id.rv_benefits_list, 2);
        sparseIntArray.put(R.id.fl_vip_btn, 3);
        sparseIntArray.put(R.id.tv_underline_price, 4);
        sparseIntArray.put(R.id.tv_vip_price, 5);
        sparseIntArray.put(R.id.space_benefits_list, 6);
        sparseIntArray.put(R.id.tv_subtitle, 7);
        sparseIntArray.put(R.id.ll_mark, 8);
        sparseIntArray.put(R.id.tv_count_down_mark, 9);
        sparseIntArray.put(R.id.v_dividing_line, 10);
        sparseIntArray.put(R.id.tv_text_mark, 11);
        sparseIntArray.put(R.id.view_shimmer, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lg5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 13, null, D);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        LinearLayout linearLayout = (LinearLayout) objArrM[8];
        NoTouchRecyclerView noTouchRecyclerView = (NoTouchRecyclerView) objArrM[2];
        Space space = (Space) objArrM[6];
        CountDownText countDownText = (CountDownText) objArrM[9];
        TextView textView = (TextView) objArrM[7];
        TextView textView2 = (TextView) objArrM[11];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[1];
        ObliqueLineTextView obliqueLineTextView = (ObliqueLineTextView) objArrM[4];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[5];
        View view2 = (View) objArrM[10];
        View view3 = (View) objArrM[12];
        this.q = constraintLayout;
        this.r = linearLayout;
        this.s = noTouchRecyclerView;
        this.t = space;
        this.u = countDownText;
        this.v = textView;
        this.w = textView2;
        this.x = appCompatTextView;
        this.y = obliqueLineTextView;
        this.z = appCompatTextView2;
        this.A = view2;
        this.B = view3;
        this.C = -1L;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.C = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.C = 1L;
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
