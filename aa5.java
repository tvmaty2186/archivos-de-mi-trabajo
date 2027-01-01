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
/* JADX INFO: loaded from: classes4.dex */
public final class aa5 extends w7b {
    public static final rl7 x;
    public static final SparseIntArray y;
    public final ImageView q;
    public final ig5 r;
    public final RecyclerView s;
    public final AppCompatTextView t;
    public final TextView u;
    public final AppCompatTextView v;
    public long w;

    static {
        rl7 rl7Var = new rl7(8);
        x = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"item_vip_subscribe_more_button_layout"}, new int[]{R.layout.item_vip_subscribe_more_button_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.cl_title, 2);
        sparseIntArray.put(R.id.tv_tips_balance, 3);
        sparseIntArray.put(R.id.img_icon_coins2, 4);
        sparseIntArray.put(R.id.tv_balance_coins, 5);
        sparseIntArray.put(R.id.tv_view_all, 6);
        sparseIntArray.put(R.id.rv_sku, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa5(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 8, x, y);
        ImageView imageView = (ImageView) objArrM[4];
        ig5 ig5Var = (ig5) objArrM[1];
        RecyclerView recyclerView = (RecyclerView) objArrM[7];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[5];
        TextView textView = (TextView) objArrM[3];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[6];
        this.q = imageView;
        this.r = ig5Var;
        this.s = recyclerView;
        this.t = appCompatTextView;
        this.u = textView;
        this.v = appCompatTextView2;
        this.w = -1L;
        if (ig5Var != null) {
            ig5Var.f4466i = this;
        }
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.w = 0L;
        }
        this.r.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.w != 0) {
                    return true;
                }
                return this.r.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.w = 2L;
        }
        this.r.k();
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.w |= 1;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.r.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
