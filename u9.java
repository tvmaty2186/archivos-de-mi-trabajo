package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class u9 extends w7b {
    public static final rl7 x;
    public static final SparseIntArray y;
    public final ConstraintLayout q;
    public final EditText r;
    public final NestedScrollView s;
    public final ww4 t;
    public final TextView u;
    public final TextView v;
    public long w;

    static {
        rl7 rl7Var = new rl7(10);
        x = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"include_title_transparent_background_bar"}, new int[]{R.layout.include_title_transparent_background_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.nsv_content, 2);
        sparseIntArray.put(R.id.iv_header, 3);
        sparseIntArray.put(R.id.v_top_light, 4);
        sparseIntArray.put(R.id.tv_code_title, 5);
        sparseIntArray.put(R.id.et_exchange, 6);
        sparseIntArray.put(R.id.tv_exchange, 7);
        sparseIntArray.put(R.id.note_top_space, 8);
        sparseIntArray.put(R.id.tv_tips_content, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u9(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 10, x, y);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        EditText editText = (EditText) objArrM[6];
        NestedScrollView nestedScrollView = (NestedScrollView) objArrM[2];
        ww4 ww4Var = (ww4) objArrM[1];
        TextView textView = (TextView) objArrM[7];
        TextView textView2 = (TextView) objArrM[9];
        this.q = constraintLayout;
        this.r = editText;
        this.s = nestedScrollView;
        this.t = ww4Var;
        this.u = textView;
        this.v = textView2;
        this.w = -1L;
        constraintLayout.setTag(null);
        if (ww4Var != null) {
            ww4Var.f4466i = this;
        }
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.w = 0L;
        }
        this.t.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.w != 0) {
                    return true;
                }
                return this.t.j();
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
        this.t.k();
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
        this.t.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
