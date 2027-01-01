package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class u8 extends w7b {
    public static final SparseIntArray t;
    public final FrameLayout q;
    public final TextView r;
    public long s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        t = sparseIntArray;
        sparseIntArray.put(R.id.included_button, 2);
        sparseIntArray.put(R.id.card_view, 3);
        sparseIntArray.put(R.id.ll_content, 4);
        sparseIntArray.put(R.id.iv_logo, 5);
        sparseIntArray.put(R.id.iv_logo_text, 6);
        sparseIntArray.put(R.id.tv_tag, 7);
        sparseIntArray.put(R.id.tv_title, 8);
        sparseIntArray.put(R.id.tv_content, 9);
        sparseIntArray.put(R.id.iv_big_image, 10);
        sparseIntArray.put(R.id.fl_close, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u8(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 12, null, t);
        FrameLayout frameLayout = (FrameLayout) objArrM[11];
        Object obj = objArrM[2];
        if (obj != null) {
            jr0.d((View) obj);
        }
        TextView textView = (TextView) objArrM[7];
        this.q = frameLayout;
        this.r = textView;
        this.s = -1L;
        ((LinearLayout) objArrM[0]).setTag(null);
        ((LinearLayout) objArrM[1]).setTag(null);
        view.setTag(R.id.dataBinding, this);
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
