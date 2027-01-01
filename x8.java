package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class x8 extends w7b {
    public static final SparseIntArray s;
    public final FrameLayout q;
    public long r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        s = sparseIntArray;
        sparseIntArray.put(R.id.included_button, 2);
        sparseIntArray.put(R.id.card_view, 3);
        sparseIntArray.put(R.id.ll_content, 4);
        sparseIntArray.put(R.id.iv_logo, 5);
        sparseIntArray.put(R.id.iv_logo_text, 6);
        sparseIntArray.put(R.id.tv_title, 7);
        sparseIntArray.put(R.id.tv_content, 8);
        sparseIntArray.put(R.id.iv_big_image, 9);
        sparseIntArray.put(R.id.fl_close, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x8(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 11, null, s);
        FrameLayout frameLayout = (FrameLayout) objArrM[10];
        Object obj = objArrM[2];
        if (obj != null) {
            jr0.d((View) obj);
        }
        this.q = frameLayout;
        this.r = -1L;
        ((LinearLayout) objArrM[0]).setTag(null);
        ((LinearLayout) objArrM[1]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.r = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.r != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.r = 1L;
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
