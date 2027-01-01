package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.view.CatalogView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i14 extends w7b {
    public static final rl7 x;
    public static final SparseIntArray y;
    public final LinearLayout q;
    public final CatalogView r;
    public final oo5 s;
    public final ConstraintLayout t;
    public final ImageView u;
    public final AppCompatTextView v;
    public long w;

    static {
        rl7 rl7Var = new rl7(7);
        x = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"layout_early_access_tips"}, new int[]{R.layout.layout_early_access_tips});
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.catalog_view, 2);
        sparseIntArray.put(R.id.follow_layout, 3);
        sparseIntArray.put(R.id.btn_follow, 4);
        sparseIntArray.put(R.id.iv_follow, 5);
        sparseIntArray.put(R.id.tv_follow, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i14(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 7, x, y);
        LinearLayout linearLayout = (LinearLayout) objArrM[4];
        CatalogView catalogView = (CatalogView) objArrM[2];
        oo5 oo5Var = (oo5) objArrM[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[3];
        ImageView imageView = (ImageView) objArrM[5];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[6];
        this.q = linearLayout;
        this.r = catalogView;
        this.s = oo5Var;
        this.t = constraintLayout;
        this.u = imageView;
        this.v = appCompatTextView;
        this.w = -1L;
        if (oo5Var != null) {
            oo5Var.f4466i = this;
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
        this.s.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.w != 0) {
                    return true;
                }
                return this.s.j();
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
        this.s.k();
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
        this.s.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
