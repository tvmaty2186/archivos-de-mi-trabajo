package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class xm2 extends w7b {
    public static final SparseIntArray y;
    public final LinearLayout q;
    public final ImageView r;
    public final ConstraintLayout s;
    public final TextView t;
    public final TextView u;
    public final AppCompatTextView v;
    public final TextView w;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.main_container, 1);
        sparseIntArray.put(R.id.tv_title, 2);
        sparseIntArray.put(R.id.tv_description, 3);
        sparseIntArray.put(R.id.btn_purchase, 4);
        sparseIntArray.put(R.id.tv_btn_text, 5);
        sparseIntArray.put(R.id.tv_countdown, 6);
        sparseIntArray.put(R.id.iv_header, 7);
        sparseIntArray.put(R.id.iv_close, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xm2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 9, null, y);
        LinearLayout linearLayout = (LinearLayout) objArrM[4];
        ImageView imageView = (ImageView) objArrM[8];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[1];
        TextView textView = (TextView) objArrM[5];
        TextView textView2 = (TextView) objArrM[6];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[3];
        TextView textView3 = (TextView) objArrM[2];
        this.q = linearLayout;
        this.r = imageView;
        this.s = constraintLayout;
        this.t = textView;
        this.u = textView2;
        this.v = appCompatTextView;
        this.w = textView3;
        this.x = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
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
