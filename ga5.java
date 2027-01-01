package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.view.CountDownText;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ga5 extends w7b {
    public static final SparseIntArray A;
    public final ConstraintLayout q;
    public final LinearLayout r;
    public final AppCompatTextView s;
    public final AppCompatTextView t;
    public final CountDownText u;
    public final TextView v;
    public final TextView w;
    public final View x;
    public SkuDetail y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.img_icon_coins, 4);
        sparseIntArray.put(R.id.tv_bonus, 5);
        sparseIntArray.put(R.id.ll_mark, 6);
        sparseIntArray.put(R.id.v_dividing_line, 7);
        sparseIntArray.put(R.id.tv_count_down_mark, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 9, null, A);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        LinearLayout linearLayout = (LinearLayout) objArrM[6];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[5];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[1];
        CountDownText countDownText = (CountDownText) objArrM[8];
        TextView textView = (TextView) objArrM[2];
        TextView textView2 = (TextView) objArrM[3];
        View view2 = (View) objArrM[7];
        this.q = constraintLayout;
        this.r = linearLayout;
        this.s = appCompatTextView;
        this.t = appCompatTextView2;
        this.u = countDownText;
        this.v = textView;
        this.w = textView2;
        this.x = view2;
        this.z = -1L;
        constraintLayout.setTag(null);
        appCompatTextView2.setTag(null);
        textView.setTag(null);
        textView2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        String product_id;
        String price;
        synchronized (this) {
            j = this.z;
            this.z = 0L;
        }
        SkuDetail skuDetail = this.y;
        long j2 = 7 & j;
        String strF = null;
        if (j2 != 0) {
            if (skuDetail != null) {
                product_id = skuDetail.getProduct_id();
                price = skuDetail.getPrice();
            } else {
                product_id = null;
                price = null;
            }
            if ((j & 6) != 0) {
                strF = dv9.f(skuDetail != null ? skuDetail.getCoins() : 0, "");
            }
        } else {
            product_id = null;
            price = null;
        }
        if ((j & 6) != 0) {
            sa2.O(this.t, strF);
            c6b.h(this.w, skuDetail);
        }
        if (j2 != 0) {
            c6b.b(this.v, product_id, price);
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
            this.z = 4L;
        }
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        return false;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (5 == i2) {
            synchronized (this) {
                this.z |= 1;
            }
            notifyPropertyChanged(5);
            q();
            return true;
        }
        if (4 != i2) {
            return false;
        }
        this.y = (SkuDetail) obj;
        synchronized (this) {
            this.z |= 2;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
