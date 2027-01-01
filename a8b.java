package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a8b extends z7b {
    public static final SparseIntArray C;
    public final View A;
    public long B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(R.id.tv_cancel, 4);
        sparseIntArray.put(R.id.fl_select_all, 5);
        sparseIntArray.put(R.id.cb_check_all, 6);
        sparseIntArray.put(R.id.tv_select_all, 7);
        sparseIntArray.put(R.id.ll_delete, 8);
        sparseIntArray.put(R.id.img_icon_delete, 9);
        sparseIntArray.put(R.id.tv_delete, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a8b(View[] viewArr) {
        Object[] objArrN = w7b.n(viewArr, 11, C);
        super(null, viewArr[0], (CheckBox) objArrN[6], (FrameLayout) objArrN[5], (ImageView) objArrN[9], (LinearLayout) objArrN[8], (RelativeLayout) objArrN[3], (RelativeLayout) objArrN[1], (View) objArrN[0], (TextView) objArrN[4], (TextView) objArrN[10], (TextView) objArrN[7]);
        this.B = -1L;
        View view = (View) objArrN[2];
        this.A = view;
        view.setTag(null);
        this.u.setTag(null);
        this.v.setTag(null);
        this.w.setTag(null);
        t(viewArr);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.B;
            this.B = 0L;
        }
        long j2 = j & 1;
        int i2 = j2 != 0 ? z69.b : 0;
        if (j2 != 0) {
            c6b.a(this.w, -1, Integer.valueOf(i2));
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.B = 1L;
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
