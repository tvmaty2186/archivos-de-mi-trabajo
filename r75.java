package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class r75 extends w7b {
    public static final SparseIntArray y;
    public final LinearLayout q;
    public final LinearLayout r;
    public final AppCompatTextView s;
    public final AppCompatTextView t;
    public final AppCompatTextView u;
    public final AppCompatTextView v;
    public final View w;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.tv_wallet_title, 1);
        sparseIntArray.put(R.id.v_wallet_divider, 2);
        sparseIntArray.put(R.id.iv_coins, 3);
        sparseIntArray.put(R.id.tv_coins, 4);
        sparseIntArray.put(R.id.ll_bonus, 5);
        sparseIntArray.put(R.id.iv_bonus, 6);
        sparseIntArray.put(R.id.tv_bonus, 7);
        sparseIntArray.put(R.id.iv_vip_points, 8);
        sparseIntArray.put(R.id.tv_vip_points, 9);
        sparseIntArray.put(R.id.ll_vip, 10);
        sparseIntArray.put(R.id.iv_vip, 11);
        sparseIntArray.put(R.id.tv_vip_days, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r75(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 13, null, y);
        LinearLayout linearLayout = (LinearLayout) objArrM[5];
        LinearLayout linearLayout2 = (LinearLayout) objArrM[10];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[7];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[4];
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrM[12];
        AppCompatTextView appCompatTextView4 = (AppCompatTextView) objArrM[9];
        View view2 = (View) objArrM[2];
        this.q = linearLayout;
        this.r = linearLayout2;
        this.s = appCompatTextView;
        this.t = appCompatTextView2;
        this.u = appCompatTextView3;
        this.v = appCompatTextView4;
        this.w = view2;
        this.x = -1L;
        ((LinearLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.x = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.x != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.x = 1L;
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
