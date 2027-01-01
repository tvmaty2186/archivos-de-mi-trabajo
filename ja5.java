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
public final class ja5 extends w7b {
    public static final SparseIntArray C;
    public SkuDetail A;
    public long B;
    public final ImageView q;
    public final ImageView r;
    public final LinearLayout s;
    public final AppCompatTextView t;
    public final AppCompatTextView u;
    public final AppCompatTextView v;
    public final CountDownText w;
    public final AppCompatTextView x;
    public final AppCompatTextView y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(R.id.img_icon_coins, 3);
        sparseIntArray.put(R.id.tv_coin_num, 4);
        sparseIntArray.put(R.id.img_icon_bonus, 5);
        sparseIntArray.put(R.id.tv_bonus_num, 6);
        sparseIntArray.put(R.id.tv_bonus, 7);
        sparseIntArray.put(R.id.ll_mark, 8);
        sparseIntArray.put(R.id.v_dividing_line, 9);
        sparseIntArray.put(R.id.tv_count_down_mark, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 11, null, C);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        ImageView imageView = (ImageView) objArrM[5];
        ImageView imageView2 = (ImageView) objArrM[3];
        LinearLayout linearLayout = (LinearLayout) objArrM[8];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[7];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[6];
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrM[4];
        CountDownText countDownText = (CountDownText) objArrM[10];
        AppCompatTextView appCompatTextView4 = (AppCompatTextView) objArrM[1];
        AppCompatTextView appCompatTextView5 = (AppCompatTextView) objArrM[2];
        View view2 = (View) objArrM[9];
        this.q = imageView;
        this.r = imageView2;
        this.s = linearLayout;
        this.t = appCompatTextView;
        this.u = appCompatTextView2;
        this.v = appCompatTextView3;
        this.w = countDownText;
        this.x = appCompatTextView4;
        this.y = appCompatTextView5;
        this.z = view2;
        this.B = -1L;
        constraintLayout.setTag(null);
        appCompatTextView4.setTag(null);
        appCompatTextView5.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        String price;
        synchronized (this) {
            j = this.B;
            this.B = 0L;
        }
        SkuDetail skuDetail = this.A;
        long j2 = 7 & j;
        String product_id = null;
        if (j2 == 0 || skuDetail == null) {
            price = null;
        } else {
            product_id = skuDetail.getProduct_id();
            price = skuDetail.getPrice();
        }
        if (j2 != 0) {
            c6b.b(this.x, product_id, price);
        }
        if ((j & 6) != 0) {
            c6b.h(this.y, skuDetail);
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.B = 4L;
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
                this.B |= 1;
            }
            notifyPropertyChanged(5);
            q();
            return true;
        }
        if (4 != i2) {
            return false;
        }
        this.A = (SkuDetail) obj;
        synchronized (this) {
            this.B |= 2;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
