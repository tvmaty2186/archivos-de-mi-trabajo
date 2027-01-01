package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.roundview.RoundFrameLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class kbb extends w7b {
    public static final SparseIntArray D;
    public final ConstraintLayout A;
    public final TextView B;
    public long C;
    public final ImageView q;
    public final TextView r;
    public final AppCompatButton s;
    public final ConstraintLayout t;
    public final TextView u;
    public final TextView v;
    public final LinearLayout w;
    public final ImageView x;
    public final ConstraintLayout y;
    public final RoundFrameLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(R.id.layout_top, 1);
        sparseIntArray.put(R.id.ad_card, 2);
        sparseIntArray.put(R.id.ad_app_icon, 3);
        sparseIntArray.put(R.id.ad_headline, 4);
        sparseIntArray.put(R.id.ad_body, 5);
        sparseIntArray.put(R.id.ad_call_to_action, 6);
        sparseIntArray.put(R.id.layout_bottom, 7);
        sparseIntArray.put(R.id.img_icon, 8);
        sparseIntArray.put(R.id.tv_tips, 9);
        sparseIntArray.put(R.id.btn_vip, 10);
        sparseIntArray.put(R.id.ad_label, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kbb(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 12, null, D);
        ImageView imageView = (ImageView) objArrM[3];
        TextView textView = (TextView) objArrM[5];
        AppCompatButton appCompatButton = (AppCompatButton) objArrM[6];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[2];
        TextView textView2 = (TextView) objArrM[4];
        TextView textView3 = (TextView) objArrM[11];
        LinearLayout linearLayout = (LinearLayout) objArrM[10];
        ImageView imageView2 = (ImageView) objArrM[8];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[7];
        RoundFrameLayout roundFrameLayout = (RoundFrameLayout) objArrM[1];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrM[0];
        TextView textView4 = (TextView) objArrM[9];
        this.q = imageView;
        this.r = textView;
        this.s = appCompatButton;
        this.t = constraintLayout;
        this.u = textView2;
        this.v = textView3;
        this.w = linearLayout;
        this.x = imageView2;
        this.y = constraintLayout2;
        this.z = roundFrameLayout;
        this.A = constraintLayout3;
        this.B = textView4;
        this.C = -1L;
        constraintLayout3.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.C = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.C = 1L;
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
