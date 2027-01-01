package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.MaxDialogHeightNestedScrollView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class wi2 extends w7b {
    public static final SparseIntArray y;
    public final AppCompatImageView q;
    public final MaxDialogHeightNestedScrollView r;
    public final TextView s;
    public final TextView t;
    public final TextView u;
    public final View v;
    public final View w;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.v_center_glow, 1);
        sparseIntArray.put(R.id.v_top_bg, 2);
        sparseIntArray.put(R.id.iv_ais_logo, 3);
        sparseIntArray.put(R.id.v_text_start, 4);
        sparseIntArray.put(R.id.tv_title, 5);
        sparseIntArray.put(R.id.tv_description, 6);
        sparseIntArray.put(R.id.tv_ok, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wi2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 8, null, y);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrM[3];
        MaxDialogHeightNestedScrollView maxDialogHeightNestedScrollView = (MaxDialogHeightNestedScrollView) objArrM[0];
        TextView textView = (TextView) objArrM[6];
        TextView textView2 = (TextView) objArrM[7];
        TextView textView3 = (TextView) objArrM[5];
        View view2 = (View) objArrM[1];
        View view3 = (View) objArrM[2];
        this.q = appCompatImageView;
        this.r = maxDialogHeightNestedScrollView;
        this.s = textView;
        this.t = textView2;
        this.u = textView3;
        this.v = view2;
        this.w = view3;
        this.x = -1L;
        maxDialogHeightNestedScrollView.setTag(null);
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
