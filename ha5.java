package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.view.CountDownText;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ha5 extends w7b {
    public static final SparseIntArray B;
    public long A;
    public final ConstraintLayout q;
    public final Group r;
    public final LinearLayout s;
    public final AppCompatTextView t;
    public final AppCompatTextView u;
    public final CountDownText v;
    public final TextView w;
    public final TextView x;
    public final View y;
    public SkuDetail z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.img_icon_coins, 3);
        sparseIntArray.put(R.id.tv_coin_num, 4);
        sparseIntArray.put(R.id.iv_plus_sign, 5);
        sparseIntArray.put(R.id.img_icon_bonus, 6);
        sparseIntArray.put(R.id.tv_bonus, 7);
        sparseIntArray.put(R.id.group_bonus, 8);
        sparseIntArray.put(R.id.ll_mark, 9);
        sparseIntArray.put(R.id.v_dividing_line, 10);
        sparseIntArray.put(R.id.tv_count_down_mark, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 12, null, B);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        Group group = (Group) objArrM[8];
        LinearLayout linearLayout = (LinearLayout) objArrM[9];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[7];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[4];
        CountDownText countDownText = (CountDownText) objArrM[11];
        TextView textView = (TextView) objArrM[1];
        TextView textView2 = (TextView) objArrM[2];
        View view2 = (View) objArrM[10];
        this.q = constraintLayout;
        this.r = group;
        this.s = linearLayout;
        this.t = appCompatTextView;
        this.u = appCompatTextView2;
        this.v = countDownText;
        this.w = textView;
        this.x = textView2;
        this.y = view2;
        this.A = -1L;
        constraintLayout.setTag(null);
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
