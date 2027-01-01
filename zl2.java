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
public final class zl2 extends w7b {
    public static final SparseIntArray B;
    public long A;
    public final ConstraintLayout q;
    public final ConstraintLayout r;
    public final ImageView s;
    public final ImageView t;
    public final ImageView u;
    public final LinearLayout v;
    public final TextView w;
    public final AppCompatTextView x;
    public final TextView y;
    public final TextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.iv_pay_main_icon, 1);
        sparseIntArray.put(R.id.tv_pay_name, 2);
        sparseIntArray.put(R.id.cl_pay_desc, 3);
        sparseIntArray.put(R.id.iv_pay_method, 4);
        sparseIntArray.put(R.id.tv_desc, 5);
        sparseIntArray.put(R.id.ll_bonus, 6);
        sparseIntArray.put(R.id.iv_bonus_coin, 7);
        sparseIntArray.put(R.id.tv_bonus, 8);
        sparseIntArray.put(R.id.tv_count_down_mark, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zl2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 10, null, B);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[3];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[0];
        ImageView imageView = (ImageView) objArrM[7];
        ImageView imageView2 = (ImageView) objArrM[1];
        ImageView imageView3 = (ImageView) objArrM[4];
        LinearLayout linearLayout = (LinearLayout) objArrM[6];
        TextView textView = (TextView) objArrM[8];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[9];
        TextView textView2 = (TextView) objArrM[5];
        TextView textView3 = (TextView) objArrM[2];
        this.q = constraintLayout;
        this.r = constraintLayout2;
        this.s = imageView;
        this.t = imageView2;
        this.u = imageView3;
        this.v = linearLayout;
        this.w = textView;
        this.x = appCompatTextView;
        this.y = textView2;
        this.z = textView3;
        this.A = -1L;
        constraintLayout2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.A = 0L;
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
            this.A = 1L;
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
