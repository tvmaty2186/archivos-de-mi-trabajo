package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class v65 extends w7b {
    public static final SparseIntArray y;
    public final ConstraintLayout q;
    public final ImageView r;
    public final ImageView s;
    public final TextView t;
    public final AppCompatTextView u;
    public final AppCompatTextView v;
    public final View w;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.tv_special_gifts_title, 1);
        sparseIntArray.put(R.id.business_btn_layout, 2);
        sparseIntArray.put(R.id.iv_highlight_bg, 3);
        sparseIntArray.put(R.id.v_highlight_border, 4);
        sparseIntArray.put(R.id.iv_business_icon, 5);
        sparseIntArray.put(R.id.tv_button, 6);
        sparseIntArray.put(R.id.tv_unlock, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v65(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 8, null, y);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[2];
        ImageView imageView = (ImageView) objArrM[5];
        ImageView imageView2 = (ImageView) objArrM[3];
        TextView textView = (TextView) objArrM[6];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[1];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[7];
        View view2 = (View) objArrM[4];
        this.q = constraintLayout;
        this.r = imageView;
        this.s = imageView2;
        this.t = textView;
        this.u = appCompatTextView;
        this.v = appCompatTextView2;
        this.w = view2;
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
