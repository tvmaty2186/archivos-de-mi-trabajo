package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class o75 extends w7b {
    public static final SparseIntArray x;
    public final ImageView q;
    public final TextView r;
    public final TextView s;
    public final TextView t;
    public final TextView u;
    public final View v;
    public long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.iv_coin_icon, 1);
        sparseIntArray.put(R.id.tv_coin, 2);
        sparseIntArray.put(R.id.tv_coin_des, 3);
        sparseIntArray.put(R.id.v_ver_line, 4);
        sparseIntArray.put(R.id.iv_bonus_icon, 5);
        sparseIntArray.put(R.id.tv_bonus, 6);
        sparseIntArray.put(R.id.tv_bonus_des, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o75(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 8, null, x);
        ImageView imageView = (ImageView) objArrM[5];
        TextView textView = (TextView) objArrM[6];
        TextView textView2 = (TextView) objArrM[7];
        TextView textView3 = (TextView) objArrM[2];
        TextView textView4 = (TextView) objArrM[3];
        View view2 = (View) objArrM[4];
        this.q = imageView;
        this.r = textView;
        this.s = textView2;
        this.t = textView3;
        this.u = textView4;
        this.v = view2;
        this.w = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.w = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.w != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.w = 1L;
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
