package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class eeb extends w7b {
    public static final SparseIntArray v;
    public final LinearLayout q;
    public final AppCompatTextView r;
    public final TextView s;
    public final View t;
    public long u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        v = sparseIntArray;
        sparseIntArray.put(R.id.tv_text_mark, 1);
        sparseIntArray.put(R.id.v_dividing_line, 2);
        sparseIntArray.put(R.id.tv_count_down_mark, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eeb(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 4, null, v);
        LinearLayout linearLayout = (LinearLayout) objArrM[0];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[3];
        TextView textView = (TextView) objArrM[1];
        View view2 = (View) objArrM[2];
        this.q = linearLayout;
        this.r = appCompatTextView;
        this.s = textView;
        this.t = view2;
        this.u = -1L;
        linearLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.u = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.u != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.u = 1L;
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
