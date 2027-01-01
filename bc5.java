package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.CountDownText;
import com.newleaf.app.android.victor.view.ObliqueLineTextView;
import com.newleaf.app.android.victor.view.PriceAnimTextView;
import com.newleaf.app.android.victor.view.roundview.RoundConstraintLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class bc5 extends w7b {
    public static final SparseIntArray D;
    public final View A;
    public final View B;
    public long C;
    public final FrameLayout q;
    public final LinearLayout r;
    public final RoundConstraintLayout s;
    public final CountDownText t;
    public final AppCompatTextView u;
    public final PriceAnimTextView v;
    public final AppCompatTextView w;
    public final TextView x;
    public final AppCompatTextView y;
    public final ObliqueLineTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(R.id.content_container, 1);
        sparseIntArray.put(R.id.iv_icon, 2);
        sparseIntArray.put(R.id.text_container, 3);
        sparseIntArray.put(R.id.tv_vip_desc, 4);
        sparseIntArray.put(R.id.tv_vip_title, 5);
        sparseIntArray.put(R.id.ll_price, 6);
        sparseIntArray.put(R.id.tv_vip_price, 7);
        sparseIntArray.put(R.id.tv_vip_underline_price, 8);
        sparseIntArray.put(R.id.ll_mark, 9);
        sparseIntArray.put(R.id.tv_vip_count_down_mark, 10);
        sparseIntArray.put(R.id.v_dividing_line, 11);
        sparseIntArray.put(R.id.tv_vip_text_mark, 12);
        sparseIntArray.put(R.id.footer_container, 13);
        sparseIntArray.put(R.id.tv_vip_subtitle, 14);
        sparseIntArray.put(R.id.view_shimmer, 15);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bc5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 16, null, D);
        FrameLayout frameLayout = (FrameLayout) objArrM[13];
        LinearLayout linearLayout = (LinearLayout) objArrM[9];
        RoundConstraintLayout roundConstraintLayout = (RoundConstraintLayout) objArrM[0];
        CountDownText countDownText = (CountDownText) objArrM[10];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[4];
        PriceAnimTextView priceAnimTextView = (PriceAnimTextView) objArrM[7];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[14];
        TextView textView = (TextView) objArrM[12];
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrM[5];
        ObliqueLineTextView obliqueLineTextView = (ObliqueLineTextView) objArrM[8];
        View view2 = (View) objArrM[11];
        View view3 = (View) objArrM[15];
        this.q = frameLayout;
        this.r = linearLayout;
        this.s = roundConstraintLayout;
        this.t = countDownText;
        this.u = appCompatTextView;
        this.v = priceAnimTextView;
        this.w = appCompatTextView2;
        this.x = textView;
        this.y = appCompatTextView3;
        this.z = obliqueLineTextView;
        this.A = view2;
        this.B = view3;
        this.C = -1L;
        roundConstraintLayout.setTag(null);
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
