package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.view.CountDownText;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ia5 extends w7b {
    public static final SparseIntArray B;
    public long A;
    public final ImageView q;
    public final LinearLayout r;
    public final AppCompatTextView s;
    public final AppCompatTextView t;
    public final AppCompatTextView u;
    public final CountDownText v;
    public final AppCompatTextView w;
    public final AppCompatTextView x;
    public final View y;
    public SkuDetail z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.img_icon_coins, 3);
        sparseIntArray.put(R.id.tv_coin_num, 4);
        sparseIntArray.put(R.id.tv_coins_org, 5);
        sparseIntArray.put(R.id.tv_bonus, 6);
        sparseIntArray.put(R.id.ll_mark, 7);
        sparseIntArray.put(R.id.v_dividing_line, 8);
        sparseIntArray.put(R.id.tv_count_down_mark, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 10, null, B);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        ImageView imageView = (ImageView) objArrM[3];
        LinearLayout linearLayout = (LinearLayout) objArrM[7];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[6];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[4];
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrM[5];
        CountDownText countDownText = (CountDownText) objArrM[9];
        AppCompatTextView appCompatTextView4 = (AppCompatTextView) objArrM[1];
        AppCompatTextView appCompatTextView5 = (AppCompatTextView) objArrM[2];
        View view2 = (View) objArrM[8];
        this.q = imageView;
        this.r = linearLayout;
        this.s = appCompatTextView;
        this.t = appCompatTextView2;
        this.u = appCompatTextView3;
        this.v = countDownText;
        this.w = appCompatTextView4;
        this.x = appCompatTextView5;
        this.y = view2;
        this.A = -1L;
        constraintLayout.setTag(null);
        appCompatTextView4.setTag(null);
        appCompatTextView5.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        String product_id;
        String price;
        synchronized (this) {
            j = this.A;
            this.A = 0L;
        }
        SkuDetail skuDetail = this.z;
        long j2 = j & 3;
        if (j2 == 0 || skuDetail == null) {
            product_id = null;
            price = null;
        } else {
            product_id = skuDetail.getProduct_id();
            price = skuDetail.getPrice();
        }
        if (j2 != 0) {
            c6b.b(this.w, product_id, price);
            c6b.h(this.x, skuDetail);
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
        this.z = (SkuDetail) obj;
        synchronized (this) {
            this.A |= 1;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
