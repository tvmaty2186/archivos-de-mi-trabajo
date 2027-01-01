package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.CountDownText;
import com.newleaf.app.android.victor.view.ObliqueLineTextView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ze5 extends w7b {
    public static final SparseIntArray A;
    public final ConstraintLayout q;
    public final LinearLayout r;
    public final CountDownText s;
    public final AppCompatTextView t;
    public final AppCompatTextView u;
    public final AppCompatTextView v;
    public final ObliqueLineTextView w;
    public final AppCompatTextView x;
    public final View y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.ll_price, 1);
        sparseIntArray.put(R.id.tv_vip_price, 2);
        sparseIntArray.put(R.id.tv_underline_price, 3);
        sparseIntArray.put(R.id.tv_title, 4);
        sparseIntArray.put(R.id.tv_subtitle, 5);
        sparseIntArray.put(R.id.ll_mark, 6);
        sparseIntArray.put(R.id.tv_text_mark, 7);
        sparseIntArray.put(R.id.v_dividing_line, 8);
        sparseIntArray.put(R.id.tv_count_down_mark, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ze5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 10, null, A);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        LinearLayout linearLayout = (LinearLayout) objArrM[6];
        CountDownText countDownText = (CountDownText) objArrM[9];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[5];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[7];
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrM[4];
        ObliqueLineTextView obliqueLineTextView = (ObliqueLineTextView) objArrM[3];
        AppCompatTextView appCompatTextView4 = (AppCompatTextView) objArrM[2];
        View view2 = (View) objArrM[8];
        this.q = constraintLayout;
        this.r = linearLayout;
        this.s = countDownText;
        this.t = appCompatTextView;
        this.u = appCompatTextView2;
        this.v = appCompatTextView3;
        this.w = obliqueLineTextView;
        this.x = appCompatTextView4;
        this.y = view2;
        this.z = -1L;
        constraintLayout.setTag(null);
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
