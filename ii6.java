package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.foryou.view.ForYouPlayListRecyclerView;
import com.newleaf.app.android.victor.view.DrawableLeftTextView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ii6 extends w7b {
    public static final SparseIntArray t;
    public final TextView q;
    public final View r;
    public long s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        t = sparseIntArray;
        sparseIntArray.put(R.id.tv_ai_badge, 4);
        sparseIntArray.put(R.id.tv_title, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ii6(View[] viewArr) {
        Object[] objArrN = w7b.n(viewArr, 6, t);
        View view = viewArr[0];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrN[1];
        ForYouPlayListRecyclerView forYouPlayListRecyclerView = (ForYouPlayListRecyclerView) objArrN[2];
        TextView textView = (TextView) objArrN[5];
        DrawableLeftTextView drawableLeftTextView = (DrawableLeftTextView) objArrN[3];
        View view2 = (View) objArrN[0];
        super(view, 0, null);
        this.q = textView;
        this.r = view2;
        this.s = -1L;
        constraintLayout.setTag(null);
        forYouPlayListRecyclerView.setTag(null);
        drawableLeftTextView.setTag(null);
        view2.setTag(null);
        t(viewArr);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.s = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.s != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.s = 1L;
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
