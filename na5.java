package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.widgetView.IaaIapOutDisplayRecyclerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class na5 extends w7b {
    public static final SparseIntArray A;
    public final ConstraintLayout q;
    public final ImageView r;
    public final View s;
    public final IaaIapOutDisplayRecyclerView t;
    public final TextView u;
    public final TextView v;
    public final TextView w;
    public final TextView x;
    public final TextView y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.cl_title, 1);
        sparseIntArray.put(R.id.tv_paywall_title, 2);
        sparseIntArray.put(R.id.img_paywall_subtitle_icon, 3);
        sparseIntArray.put(R.id.tv_paywall_subtitle, 4);
        sparseIntArray.put(R.id.line, 5);
        sparseIntArray.put(R.id.balance_group, 6);
        sparseIntArray.put(R.id.tv_balance_label, 7);
        sparseIntArray.put(R.id.iv_balance_coins_icon, 8);
        sparseIntArray.put(R.id.tv_balance_coins_text, 9);
        sparseIntArray.put(R.id.iv_balance_bonus_icon, 10);
        sparseIntArray.put(R.id.tv_balance_bonus_text, 11);
        sparseIntArray.put(R.id.rv_sku, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 13, null, A);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[1];
        ImageView imageView = (ImageView) objArrM[10];
        View view2 = (View) objArrM[5];
        IaaIapOutDisplayRecyclerView iaaIapOutDisplayRecyclerView = (IaaIapOutDisplayRecyclerView) objArrM[12];
        TextView textView = (TextView) objArrM[11];
        TextView textView2 = (TextView) objArrM[9];
        TextView textView3 = (TextView) objArrM[7];
        TextView textView4 = (TextView) objArrM[4];
        TextView textView5 = (TextView) objArrM[2];
        this.q = constraintLayout;
        this.r = imageView;
        this.s = view2;
        this.t = iaaIapOutDisplayRecyclerView;
        this.u = textView;
        this.v = textView2;
        this.w = textView3;
        this.x = textView4;
        this.y = textView5;
        this.z = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.z = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.z = 1L;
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
