package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.IAPGiftSkuDetail;
import com.newleaf.app.android.victor.view.CountDownText;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class da5 extends w7b {
    public static final SparseIntArray I;
    public final TextView A;
    public final AppCompatTextView B;
    public final TextView C;
    public final AppCompatTextView D;
    public final TextView E;
    public final View F;
    public IAPGiftSkuDetail G;
    public long H;
    public final View q;
    public final View r;
    public final ConstraintLayout s;
    public final ImageView t;
    public final ImageView u;
    public final LinearLayout v;
    public final AppCompatTextView w;
    public final AppCompatTextView x;
    public final CountDownText y;
    public final TextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.bgImg, 2);
        sparseIntArray.put(R.id.bgStroke, 3);
        sparseIntArray.put(R.id.iv_box, 4);
        sparseIntArray.put(R.id.tv_title, 5);
        sparseIntArray.put(R.id.tvImmediately, 6);
        sparseIntArray.put(R.id.img_icon_coins, 7);
        sparseIntArray.put(R.id.tv_coin_num, 8);
        sparseIntArray.put(R.id.tv_plus_sign, 9);
        sparseIntArray.put(R.id.tvDailyCheckIn, 10);
        sparseIntArray.put(R.id.img_icon_bonus, 11);
        sparseIntArray.put(R.id.tv_bonus, 12);
        sparseIntArray.put(R.id.ll_mark, 13);
        sparseIntArray.put(R.id.tv_text_mark, 14);
        sparseIntArray.put(R.id.v_dividing_line, 15);
        sparseIntArray.put(R.id.tv_count_down_mark, 16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 17, null, I);
        View view2 = (View) objArrM[2];
        View view3 = (View) objArrM[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        ImageView imageView = (ImageView) objArrM[11];
        ImageView imageView2 = (ImageView) objArrM[4];
        LinearLayout linearLayout = (LinearLayout) objArrM[13];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[12];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[8];
        CountDownText countDownText = (CountDownText) objArrM[16];
        TextView textView = (TextView) objArrM[10];
        TextView textView2 = (TextView) objArrM[6];
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrM[9];
        TextView textView3 = (TextView) objArrM[1];
        AppCompatTextView appCompatTextView4 = (AppCompatTextView) objArrM[14];
        TextView textView4 = (TextView) objArrM[5];
        View view4 = (View) objArrM[15];
        this.q = view2;
        this.r = view3;
        this.s = constraintLayout;
        this.t = imageView;
        this.u = imageView2;
        this.v = linearLayout;
        this.w = appCompatTextView;
        this.x = appCompatTextView2;
        this.y = countDownText;
        this.z = textView;
        this.A = textView2;
        this.B = appCompatTextView3;
        this.C = textView3;
        this.D = appCompatTextView4;
        this.E = textView4;
        this.F = view4;
        this.H = -1L;
        constraintLayout.setTag(null);
        textView3.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        String price;
        synchronized (this) {
            j = this.H;
            this.H = 0L;
        }
        IAPGiftSkuDetail iAPGiftSkuDetail = this.G;
        long j2 = j & 7;
        String product_id = null;
        if (j2 == 0 || iAPGiftSkuDetail == null) {
            price = null;
        } else {
            product_id = iAPGiftSkuDetail.getProduct_id();
            price = iAPGiftSkuDetail.getPrice();
        }
        if (j2 != 0) {
            c6b.b(this.C, product_id, price);
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.H != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.H = 4L;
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
                this.H |= 1;
            }
            notifyPropertyChanged(5);
            q();
            return true;
        }
        if (4 != i2) {
            return false;
        }
        this.G = (IAPGiftSkuDetail) obj;
        synchronized (this) {
            this.H |= 2;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
