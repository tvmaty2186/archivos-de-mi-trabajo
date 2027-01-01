package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.crazymaple.reelshort.comic.view.ComicNoTouchRecyclerView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class k75 extends w7b {
    public static final rl7 x;
    public static final SparseIntArray y;
    public final CheckBox q;
    public final AppCompatImageView r;
    public final ComicNoTouchRecyclerView s;
    public final RecyclerView t;
    public final AppCompatTextView u;
    public final web v;
    public long w;

    static {
        rl7 rl7Var = new rl7(7);
        x = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"view_unlock_panel_balance_layout"}, new int[]{R.layout.view_unlock_panel_balance_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.rv_list, 2);
        sparseIntArray.put(R.id.img_front, 3);
        sparseIntArray.put(R.id.checkbox, 4);
        sparseIntArray.put(R.id.rv_unlock, 5);
        sparseIntArray.put(R.id.tv_unlock_title, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k75(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 7, x, y);
        CheckBox checkBox = (CheckBox) objArrM[4];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrM[3];
        ComicNoTouchRecyclerView comicNoTouchRecyclerView = (ComicNoTouchRecyclerView) objArrM[2];
        RecyclerView recyclerView = (RecyclerView) objArrM[5];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[6];
        web webVar = (web) objArrM[1];
        this.q = checkBox;
        this.r = appCompatImageView;
        this.s = comicNoTouchRecyclerView;
        this.t = recyclerView;
        this.u = appCompatTextView;
        this.v = webVar;
        this.w = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        if (webVar != null) {
            webVar.f4466i = this;
        }
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.w = 0L;
        }
        this.v.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.w != 0) {
                    return true;
                }
                return this.v.j();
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
        this.v.k();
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
        this.v.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
