package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.crazymaple.reelshort.novel.htmltext.HtmlTextView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class xb5 extends w7b {
    public static final rl7 y;
    public static final SparseIntArray z;
    public final CheckBox q;
    public final AppCompatImageView r;
    public final RecyclerView s;
    public final TextView t;
    public final HtmlTextView u;
    public final AppCompatTextView v;
    public final web w;
    public long x;

    static {
        rl7 rl7Var = new rl7(8);
        y = rl7Var;
        rl7Var.g0(0, new int[]{1}, new String[]{"view_unlock_panel_balance_layout"}, new int[]{R.layout.view_unlock_panel_balance_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(R.id.tv_chapter_name, 2);
        sparseIntArray.put(R.id.tv_html_contet, 3);
        sparseIntArray.put(R.id.img_front, 4);
        sparseIntArray.put(R.id.checkbox, 5);
        sparseIntArray.put(R.id.rv_unlock, 6);
        sparseIntArray.put(R.id.tv_unlock_title, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb5(View view) {
        super(view, 1, null);
        Object[] objArrM = w7b.m(view, 8, y, z);
        CheckBox checkBox = (CheckBox) objArrM[5];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrM[4];
        RecyclerView recyclerView = (RecyclerView) objArrM[6];
        TextView textView = (TextView) objArrM[2];
        HtmlTextView htmlTextView = (HtmlTextView) objArrM[3];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[7];
        web webVar = (web) objArrM[1];
        this.q = checkBox;
        this.r = appCompatImageView;
        this.s = recyclerView;
        this.t = textView;
        this.u = htmlTextView;
        this.v = appCompatTextView;
        this.w = webVar;
        this.x = -1L;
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
            this.x = 0L;
        }
        this.w.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.x != 0) {
                    return true;
                }
                return this.w.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.x = 2L;
        }
        this.w.k();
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
            this.x |= 1;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.w.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
