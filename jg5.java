package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.CountDownText;
import com.newleaf.app.android.victor.view.NoTouchRecyclerView;
import com.newleaf.app.android.victor.view.ObliqueLineTextView;
import com.newleaf.app.android.victor.view.PriceAnimTextView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class jg5 extends w7b {
    public static final SparseIntArray F;
    public final ObliqueLineTextView A;
    public final PriceAnimTextView B;
    public final View C;
    public final View D;
    public long E;
    public final ConstraintLayout q;
    public final ConstraintLayout r;
    public final ImageView s;
    public final LinearLayout t;
    public final RelativeLayout u;
    public final NoTouchRecyclerView v;
    public final CountDownText w;
    public final AppCompatTextView x;
    public final TextView y;
    public final AppCompatTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R.id.rl_vip, 1);
        sparseIntArray.put(R.id.img_bg_icon, 2);
        sparseIntArray.put(R.id.tv_title, 3);
        sparseIntArray.put(R.id.tv_subtitle, 4);
        sparseIntArray.put(R.id.fl_vip_btn, 5);
        sparseIntArray.put(R.id.tv_vip_price, 6);
        sparseIntArray.put(R.id.tv_underline_price, 7);
        sparseIntArray.put(R.id.ll_mark, 8);
        sparseIntArray.put(R.id.tv_count_down_mark, 9);
        sparseIntArray.put(R.id.v_dividing_line, 10);
        sparseIntArray.put(R.id.tv_text_mark, 11);
        sparseIntArray.put(R.id.cl_benefits, 12);
        sparseIntArray.put(R.id.rv_benefits_list, 13);
        sparseIntArray.put(R.id.view_shimmer, 14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jg5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 15, null, F);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[12];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[0];
        ImageView imageView = (ImageView) objArrM[2];
        LinearLayout linearLayout = (LinearLayout) objArrM[8];
        RelativeLayout relativeLayout = (RelativeLayout) objArrM[1];
        NoTouchRecyclerView noTouchRecyclerView = (NoTouchRecyclerView) objArrM[13];
        CountDownText countDownText = (CountDownText) objArrM[9];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[4];
        TextView textView = (TextView) objArrM[11];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[3];
        ObliqueLineTextView obliqueLineTextView = (ObliqueLineTextView) objArrM[7];
        PriceAnimTextView priceAnimTextView = (PriceAnimTextView) objArrM[6];
        View view2 = (View) objArrM[10];
        View view3 = (View) objArrM[14];
        this.q = constraintLayout;
        this.r = constraintLayout2;
        this.s = imageView;
        this.t = linearLayout;
        this.u = relativeLayout;
        this.v = noTouchRecyclerView;
        this.w = countDownText;
        this.x = appCompatTextView;
        this.y = textView;
        this.z = appCompatTextView2;
        this.A = obliqueLineTextView;
        this.B = priceAnimTextView;
        this.C = view2;
        this.D = view3;
        this.E = -1L;
        constraintLayout2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.E = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.E = 1L;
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
