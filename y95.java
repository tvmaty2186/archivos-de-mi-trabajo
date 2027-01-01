package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class y95 extends w7b {
    public static final SparseIntArray x;
    public final ConstraintLayout q;
    public final ImageView r;
    public final RecyclerView s;
    public final AppCompatTextView t;
    public final TextView u;
    public final AppCompatTextView v;
    public long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.cl_title, 1);
        sparseIntArray.put(R.id.tv_tips_balance, 2);
        sparseIntArray.put(R.id.img_icon_coins2, 3);
        sparseIntArray.put(R.id.tv_balance_coins, 4);
        sparseIntArray.put(R.id.tv_view_all, 5);
        sparseIntArray.put(R.id.rv_sku, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y95(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 7, null, x);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[1];
        ImageView imageView = (ImageView) objArrM[3];
        RecyclerView recyclerView = (RecyclerView) objArrM[6];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[4];
        TextView textView = (TextView) objArrM[2];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[5];
        this.q = constraintLayout;
        this.r = imageView;
        this.s = recyclerView;
        this.t = appCompatTextView;
        this.u = textView;
        this.v = appCompatTextView2;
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
