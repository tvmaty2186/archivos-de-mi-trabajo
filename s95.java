package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.interackPlayer.view.InteractOptionLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class s95 extends w7b {
    public static final SparseIntArray C;
    public final AppCompatTextView A;
    public long B;
    public final ConstraintLayout q;
    public final InteractOptionLayout r;
    public final LottieAnimationView s;
    public final LinearLayout t;
    public final TextView u;
    public final TextView v;
    public final TextView w;
    public final View x;
    public n25 y;
    public final FrameLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(R.id.fl_option, 4);
        sparseIntArray.put(R.id.img_bg, 5);
        sparseIntArray.put(R.id.ll_coins, 6);
        sparseIntArray.put(R.id.view_line, 7);
        sparseIntArray.put(R.id.cl_card_view, 8);
        sparseIntArray.put(R.id.iv_icon_card, 9);
        sparseIntArray.put(R.id.tv_card_num, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s95(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 11, null, C);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[8];
        InteractOptionLayout interactOptionLayout = (InteractOptionLayout) objArrM[4];
        LottieAnimationView lottieAnimationView = (LottieAnimationView) objArrM[5];
        LinearLayout linearLayout = (LinearLayout) objArrM[6];
        TextView textView = (TextView) objArrM[10];
        TextView textView2 = (TextView) objArrM[3];
        TextView textView3 = (TextView) objArrM[2];
        View view2 = (View) objArrM[7];
        this.q = constraintLayout;
        this.r = interactOptionLayout;
        this.s = lottieAnimationView;
        this.t = linearLayout;
        this.u = textView;
        this.v = textView2;
        this.w = textView3;
        this.x = view2;
        this.B = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrM[0];
        this.z = frameLayout;
        frameLayout.setTag(null);
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[1];
        this.A = appCompatTextView;
        appCompatTextView.setTag(null);
        textView2.setTag(null);
        textView3.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        String strValueOf;
        String str;
        int i2;
        String str2;
        int i3;
        synchronized (this) {
            j = this.B;
            this.B = 0L;
        }
        n25 n25Var = this.y;
        long j2 = j & 3;
        String str3 = null;
        if (j2 != 0) {
            if (n25Var != null) {
                i3 = n25Var.c;
                i2 = n25Var.b;
                str2 = n25Var.d;
            } else {
                i2 = 0;
                str2 = null;
                i3 = 0;
            }
            String strValueOf2 = String.valueOf(i3);
            strValueOf = String.valueOf(i2);
            String str4 = str2;
            str = strValueOf2;
            str3 = str4;
        } else {
            strValueOf = null;
            str = null;
        }
        if (j2 != 0) {
            sa2.O(this.A, str3);
            sa2.O(this.v, strValueOf);
            sa2.O(this.w, str);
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
            this.B = 2L;
        }
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        return false;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (4 != i2) {
            return false;
        }
        this.y = (n25) obj;
        synchronized (this) {
            this.B |= 1;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
