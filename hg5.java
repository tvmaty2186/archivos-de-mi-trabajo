package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.CountDownText;
import com.newleaf.app.android.victor.view.ObliqueLineTextView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class hg5 extends w7b {
    public static final SparseIntArray A;
    public final ConstraintLayout q;
    public final ImageView r;
    public final LinearLayout s;
    public final CountDownText t;
    public final TextView u;
    public final AppCompatTextView v;
    public final ObliqueLineTextView w;
    public final AppCompatTextView x;
    public final View y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.img_bg_icon, 1);
        sparseIntArray.put(R.id.tv_title, 2);
        sparseIntArray.put(R.id.tv_underline_price, 3);
        sparseIntArray.put(R.id.tv_vip_price, 4);
        sparseIntArray.put(R.id.ll_mark, 5);
        sparseIntArray.put(R.id.tv_count_down_mark, 6);
        sparseIntArray.put(R.id.v_dividing_line, 7);
        sparseIntArray.put(R.id.tv_text_mark, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hg5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 9, null, A);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        ImageView imageView = (ImageView) objArrM[1];
        LinearLayout linearLayout = (LinearLayout) objArrM[5];
        CountDownText countDownText = (CountDownText) objArrM[6];
        TextView textView = (TextView) objArrM[8];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[2];
        ObliqueLineTextView obliqueLineTextView = (ObliqueLineTextView) objArrM[3];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[4];
        View view2 = (View) objArrM[7];
        this.q = constraintLayout;
        this.r = imageView;
        this.s = linearLayout;
        this.t = countDownText;
        this.u = textView;
        this.v = appCompatTextView;
        this.w = obliqueLineTextView;
        this.x = appCompatTextView2;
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
