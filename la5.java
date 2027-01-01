package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.view.CountDownText;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class la5 extends w7b {
    public static final SparseIntArray M;
    public final CountDownText A;
    public final AppCompatTextView B;
    public final AppCompatTextView C;
    public final AppCompatTextView D;
    public final AppCompatTextView E;
    public final AppCompatTextView F;
    public final AppCompatTextView G;
    public final View H;
    public final View I;
    public final View J;
    public SkuDetail K;
    public long L;
    public final ConstraintLayout q;
    public final ConstraintLayout r;
    public final Group s;
    public final Group t;
    public final ImageView u;
    public final ImageView v;
    public final ImageView w;
    public final ImageView x;
    public final ConstraintLayout y;
    public final AppCompatTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R.id.iv_highlight_bg, 3);
        sparseIntArray.put(R.id.v_highlight_border, 4);
        sparseIntArray.put(R.id.ll_mark, 5);
        sparseIntArray.put(R.id.v_dividing_line, 6);
        sparseIntArray.put(R.id.tv_count_down_mark, 7);
        sparseIntArray.put(R.id.group_normal_card, 8);
        sparseIntArray.put(R.id.img_icon_coins, 9);
        sparseIntArray.put(R.id.tv_coin_num, 10);
        sparseIntArray.put(R.id.group_gift_preview, 11);
        sparseIntArray.put(R.id.tv_gift_title, 12);
        sparseIntArray.put(R.id.gift_preview_row, 13);
        sparseIntArray.put(R.id.iv_gift_primary, 14);
        sparseIntArray.put(R.id.tv_gift_primary_num, 15);
        sparseIntArray.put(R.id.tv_gift_plus, 16);
        sparseIntArray.put(R.id.iv_gift_secondary, 17);
        sparseIntArray.put(R.id.tv_gift_secondary_num, 18);
        sparseIntArray.put(R.id.view_price_bar, 19);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 20, null, M);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[13];
        Group group = (Group) objArrM[11];
        Group group2 = (Group) objArrM[8];
        ImageView imageView = (ImageView) objArrM[9];
        ImageView imageView2 = (ImageView) objArrM[14];
        ImageView imageView3 = (ImageView) objArrM[17];
        ImageView imageView4 = (ImageView) objArrM[3];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrM[5];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[10];
        CountDownText countDownText = (CountDownText) objArrM[7];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[16];
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrM[15];
        AppCompatTextView appCompatTextView4 = (AppCompatTextView) objArrM[18];
        AppCompatTextView appCompatTextView5 = (AppCompatTextView) objArrM[12];
        AppCompatTextView appCompatTextView6 = (AppCompatTextView) objArrM[2];
        AppCompatTextView appCompatTextView7 = (AppCompatTextView) objArrM[1];
        View view2 = (View) objArrM[6];
        View view3 = (View) objArrM[4];
        View view4 = (View) objArrM[19];
        this.q = constraintLayout;
        this.r = constraintLayout2;
        this.s = group;
        this.t = group2;
        this.u = imageView;
        this.v = imageView2;
        this.w = imageView3;
        this.x = imageView4;
        this.y = constraintLayout3;
        this.z = appCompatTextView;
        this.A = countDownText;
        this.B = appCompatTextView2;
        this.C = appCompatTextView3;
        this.D = appCompatTextView4;
        this.E = appCompatTextView5;
        this.F = appCompatTextView6;
        this.G = appCompatTextView7;
        this.H = view2;
        this.I = view3;
        this.J = view4;
        this.L = -1L;
        constraintLayout.setTag(null);
        appCompatTextView6.setTag(null);
        appCompatTextView7.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        String price;
        synchronized (this) {
            j = this.L;
            this.L = 0L;
        }
        SkuDetail skuDetail = this.K;
        long j2 = 7 & j;
        String product_id = null;
        if (j2 == 0 || skuDetail == null) {
            price = null;
        } else {
            product_id = skuDetail.getProduct_id();
            price = skuDetail.getPrice();
        }
        if (j2 != 0) {
            c6b.b(this.F, product_id, price);
        }
        if ((j & 6) != 0) {
            c6b.h(this.G, skuDetail);
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.L != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.L = 4L;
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
                this.L |= 1;
            }
            notifyPropertyChanged(5);
            q();
            return true;
        }
        if (4 != i2) {
            return false;
        }
        this.K = (SkuDetail) obj;
        synchronized (this) {
            this.L |= 2;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
