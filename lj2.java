package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class lj2 extends w7b {
    public static final SparseIntArray w;
    public final RelativeLayout q;
    public final TextView r;
    public final TextView s;
    public final TextView t;
    public final TextView u;
    public long v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        w = sparseIntArray;
        sparseIntArray.put(R.id.dialogView, 1);
        sparseIntArray.put(R.id.tv_unlock_free, 2);
        sparseIntArray.put(R.id.tv_desc, 3);
        sparseIntArray.put(R.id.btn_container, 4);
        sparseIntArray.put(R.id.tv_sign_in, 5);
        sparseIntArray.put(R.id.tv_not_now, 6);
        sparseIntArray.put(R.id.iv_gift, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lj2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 8, null, w);
        RelativeLayout relativeLayout = (RelativeLayout) objArrM[4];
        TextView textView = (TextView) objArrM[3];
        TextView textView2 = (TextView) objArrM[6];
        TextView textView3 = (TextView) objArrM[5];
        TextView textView4 = (TextView) objArrM[2];
        this.q = relativeLayout;
        this.r = textView;
        this.s = textView2;
        this.t = textView3;
        this.u = textView4;
        this.v = -1L;
        ((RelativeLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.v = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.v != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.v = 1L;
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
