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
public final class mbb extends lbb {
    public static final SparseIntArray y;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.fl_select_all, 1);
        sparseIntArray.put(R.id.cb_check_all, 2);
        sparseIntArray.put(R.id.tv_select_all, 3);
        sparseIntArray.put(R.id.ll_delete, 4);
        sparseIntArray.put(R.id.img_icon_delete, 5);
        sparseIntArray.put(R.id.tv_delete, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public mbb(View[] viewArr) {
        Object[] objArrN = w7b.n(viewArr, 7, y);
        super(null, viewArr[0], (CheckBox) objArrN[2], (FrameLayout) objArrN[1], (ImageView) objArrN[5], (LinearLayout) objArrN[4], (RelativeLayout) objArrN[0], (TextView) objArrN[6], (TextView) objArrN[3]);
        this.x = -1L;
        this.u.setTag(null);
        t(viewArr);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.x = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.x != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.x = 1L;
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
