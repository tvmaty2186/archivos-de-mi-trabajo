package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.CountDownText;
import com.newleaf.app.android.victor.view.NoTouchRecyclerView;
import com.newleaf.app.android.victor.view.ObliqueLineTextView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class jc5 extends w7b {
    public static final SparseIntArray E;
    public final AppCompatTextView A;
    public final ConstraintLayout B;
    public final View C;
    public long D;
    public final FrameLayout q;
    public final LinearLayout r;
    public final AppCompatImageView s;
    public final LinearLayout t;
    public final NoTouchRecyclerView u;
    public final CountDownText v;
    public final AppCompatTextView w;
    public final AppCompatTextView x;
    public final AppCompatTextView y;
    public final ObliqueLineTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(R.id.v_content_bg, 1);
        sparseIntArray.put(R.id.img_bg_icon, 2);
        sparseIntArray.put(R.id.tv_title, 3);
        sparseIntArray.put(R.id.tv_vip_price, 4);
        sparseIntArray.put(R.id.tv_underline_price, 5);
        sparseIntArray.put(R.id.tv_subtitle, 6);
        sparseIntArray.put(R.id.bottom_space, 7);
        sparseIntArray.put(R.id.ll_mark, 8);
        sparseIntArray.put(R.id.tv_text_mark, 9);
        sparseIntArray.put(R.id.v_dividing_line, 10);
        sparseIntArray.put(R.id.tv_count_down_mark, 11);
        sparseIntArray.put(R.id.cl_benefits, 12);
        sparseIntArray.put(R.id.rv_benefits_list, 13);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jc5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 14, null, E);
        FrameLayout frameLayout = (FrameLayout) objArrM[12];
        LinearLayout linearLayout = (LinearLayout) objArrM[0];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrM[2];
        LinearLayout linearLayout2 = (LinearLayout) objArrM[8];
        NoTouchRecyclerView noTouchRecyclerView = (NoTouchRecyclerView) objArrM[13];
        CountDownText countDownText = (CountDownText) objArrM[11];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[6];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[9];
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrM[3];
        ObliqueLineTextView obliqueLineTextView = (ObliqueLineTextView) objArrM[5];
        AppCompatTextView appCompatTextView4 = (AppCompatTextView) objArrM[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[1];
        View view2 = (View) objArrM[10];
        this.q = frameLayout;
        this.r = linearLayout;
        this.s = appCompatImageView;
        this.t = linearLayout2;
        this.u = noTouchRecyclerView;
        this.v = countDownText;
        this.w = appCompatTextView;
        this.x = appCompatTextView2;
        this.y = appCompatTextView3;
        this.z = obliqueLineTextView;
        this.A = appCompatTextView4;
        this.B = constraintLayout;
        this.C = view2;
        this.D = -1L;
        linearLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.D = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.D = 1L;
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
