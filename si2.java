package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.MaxDialogHeightNestedScrollView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class si2 extends w7b {
    public static final SparseIntArray x;
    public final MaxDialogHeightNestedScrollView q;
    public final AppCompatTextView r;
    public final AppCompatTextView s;
    public final AppCompatTextView t;
    public final TextView u;
    public final View v;
    public long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 1);
        sparseIntArray.put(R.id.nested_scroll_view, 2);
        sparseIntArray.put(R.id.tv_des, 3);
        sparseIntArray.put(R.id.view_mask, 4);
        sparseIntArray.put(R.id.tv_ok, 5);
        sparseIntArray.put(R.id.tv_fb, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 7, null, x);
        MaxDialogHeightNestedScrollView maxDialogHeightNestedScrollView = (MaxDialogHeightNestedScrollView) objArrM[2];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[3];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[6];
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) objArrM[5];
        TextView textView = (TextView) objArrM[1];
        View view2 = (View) objArrM[4];
        this.q = maxDialogHeightNestedScrollView;
        this.r = appCompatTextView;
        this.s = appCompatTextView2;
        this.t = appCompatTextView3;
        this.u = textView;
        this.v = view2;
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
