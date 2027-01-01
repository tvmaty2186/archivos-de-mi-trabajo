package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentContainerView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class fj2 extends w7b {
    public static final SparseIntArray w;
    public final LinearLayout q;
    public final TextView r;
    public final View s;
    public final FragmentContainerView t;
    public final FrameLayout u;
    public long v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        w = sparseIntArray;
        sparseIntArray.put(R.id.web_container, 1);
        sparseIntArray.put(R.id.ll_loading, 2);
        sparseIntArray.put(R.id.view_line, 3);
        sparseIntArray.put(R.id.tv_cancel, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 5, null, w);
        LinearLayout linearLayout = (LinearLayout) objArrM[2];
        TextView textView = (TextView) objArrM[4];
        View view2 = (View) objArrM[3];
        FragmentContainerView fragmentContainerView = (FragmentContainerView) objArrM[1];
        this.q = linearLayout;
        this.r = textView;
        this.s = view2;
        this.t = fragmentContainerView;
        this.v = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrM[0];
        this.u = frameLayout;
        frameLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.v = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.v != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.v = 1L;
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
