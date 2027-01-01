package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class dl2 extends w7b {
    public static final SparseIntArray z;
    public final ImageView q;
    public final ImageView r;
    public final LinearLayout s;
    public final TextView t;
    public final AppCompatTextView u;
    public final TextView v;
    public final TextView w;
    public final TextView x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(R.id.tv_pay_name, 1);
        sparseIntArray.put(R.id.iv_pay_method, 2);
        sparseIntArray.put(R.id.tv_desc, 3);
        sparseIntArray.put(R.id.iv_arror, 4);
        sparseIntArray.put(R.id.tv_price, 5);
        sparseIntArray.put(R.id.ll_bonus, 6);
        sparseIntArray.put(R.id.iv_bonus_coin, 7);
        sparseIntArray.put(R.id.tv_bonus, 8);
        sparseIntArray.put(R.id.tv_count_down_mark, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dl2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 10, null, z);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        ImageView imageView = (ImageView) objArrM[7];
        ImageView imageView2 = (ImageView) objArrM[2];
        LinearLayout linearLayout = (LinearLayout) objArrM[6];
        TextView textView = (TextView) objArrM[8];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[9];
        TextView textView2 = (TextView) objArrM[3];
        TextView textView3 = (TextView) objArrM[1];
        TextView textView4 = (TextView) objArrM[5];
        this.q = imageView;
        this.r = imageView2;
        this.s = linearLayout;
        this.t = textView;
        this.u = appCompatTextView;
        this.v = textView2;
        this.w = textView3;
        this.x = textView4;
        this.y = -1L;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.y = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.y = 1L;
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
