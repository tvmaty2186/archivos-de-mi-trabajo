package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.view.CountDownText;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ac5 extends w7b {
    public static final SparseIntArray B;
    public long A;
    public final ConstraintLayout q;
    public final ImageView r;
    public final ConstraintLayout s;
    public final CountDownText t;
    public final AppCompatTextView u;
    public final AppCompatTextView v;
    public final AppCompatTextView w;
    public final AppCompatTextView x;
    public final View y;
    public SkuDetail z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.iv_icon, 2);
        sparseIntArray.put(R.id.ll_content, 3);
        sparseIntArray.put(R.id.tv_title, 4);
        sparseIntArray.put(R.id.tv_subtitle, 5);
        sparseIntArray.put(R.id.tv_price, 6);
        sparseIntArray.put(R.id.ll_mark, 7);
        sparseIntArray.put(R.id.tv_count_down_mark, 8);
        sparseIntArray.put(R.id.v_dividing_line, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 10, null, B);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        ImageView imageView = (ImageView) objArrM[2];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[7];
        CountDownText countDownText = (CountDownText) objArrM[8];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[6];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[5];
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrM[1];
        AppCompatTextView appCompatTextView4 = (AppCompatTextView) objArrM[4];
        View view2 = (View) objArrM[9];
        this.q = constraintLayout;
        this.r = imageView;
        this.s = constraintLayout2;
        this.t = countDownText;
        this.u = appCompatTextView;
        this.v = appCompatTextView2;
        this.w = appCompatTextView3;
        this.x = appCompatTextView4;
        this.y = view2;
        this.A = -1L;
        constraintLayout.setTag(null);
        appCompatTextView3.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.A;
            this.A = 0L;
        }
        SkuDetail skuDetail = this.z;
        if ((j & 3) != 0) {
            c6b.h(this.w, skuDetail);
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
            this.A = 2L;
        }
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        return false;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (4 != i2) {
            return false;
        }
        w((SkuDetail) obj);
        return true;
    }

    public final void w(SkuDetail skuDetail) {
        this.z = skuDetail;
        synchronized (this) {
            this.A |= 1;
        }
        notifyPropertyChanged(4);
        q();
    }
}
