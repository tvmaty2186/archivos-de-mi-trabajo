package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.ObliqueLineTextView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class g75 extends w7b {
    public static final SparseIntArray v;
    public final Group q;
    public final TextView r;
    public final ObliqueLineTextView s;
    public final TextView t;
    public long u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        v = sparseIntArray;
        sparseIntArray.put(R.id.tv_chapter_name, 1);
        sparseIntArray.put(R.id.iv_coins, 2);
        sparseIntArray.put(R.id.tv_underline_price, 3);
        sparseIntArray.put(R.id.tv_unlock_amount, 4);
        sparseIntArray.put(R.id.group_unlock_mark, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g75(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 6, null, v);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        Group group = (Group) objArrM[5];
        TextView textView = (TextView) objArrM[1];
        ObliqueLineTextView obliqueLineTextView = (ObliqueLineTextView) objArrM[3];
        TextView textView2 = (TextView) objArrM[4];
        this.q = group;
        this.r = textView;
        this.s = obliqueLineTextView;
        this.t = textView2;
        this.u = -1L;
        constraintLayout.setTag(null);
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
