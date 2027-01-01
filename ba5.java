package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.legacy.widget.Space;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.ObliqueLineTextView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ba5 extends w7b {
    public static final SparseIntArray H;
    public final TextView A;
    public final TextView B;
    public final TextView C;
    public final TextView D;
    public final ObliqueLineTextView E;
    public final View F;
    public long G;
    public final ImageView q;
    public final ImageView r;
    public final ImageView s;
    public final Space t;
    public final Space u;
    public final TextView v;
    public final TextView w;
    public final TextView x;
    public final TextView y;
    public final AppCompatTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.ll_episode_label, 1);
        sparseIntArray.put(R.id.tv_episode_label, 2);
        sparseIntArray.put(R.id.tv_price_title, 3);
        sparseIntArray.put(R.id.iv_balance_icon, 4);
        sparseIntArray.put(R.id.tv_underline_price, 5);
        sparseIntArray.put(R.id.tv_episode_price, 6);
        sparseIntArray.put(R.id.v_divider, 7);
        sparseIntArray.put(R.id.space_top, 8);
        sparseIntArray.put(R.id.tv_balance_label, 9);
        sparseIntArray.put(R.id.iv_explain_coins_icon, 10);
        sparseIntArray.put(R.id.tv_explain_coins_text, 11);
        sparseIntArray.put(R.id.tv_explain_equal, 12);
        sparseIntArray.put(R.id.iv_explain_bonus_icon, 13);
        sparseIntArray.put(R.id.tv_explain_bonus_text, 14);
        sparseIntArray.put(R.id.space_bottom, 15);
        sparseIntArray.put(R.id.iv_balance_coins_icon, 16);
        sparseIntArray.put(R.id.tv_balance_coins_text, 17);
        sparseIntArray.put(R.id.iv_balance_bonus_icon, 18);
        sparseIntArray.put(R.id.tv_balance_bonus_text, 19);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 20, null, H);
        ImageView imageView = (ImageView) objArrM[18];
        ImageView imageView2 = (ImageView) objArrM[13];
        ImageView imageView3 = (ImageView) objArrM[10];
        Space space = (Space) objArrM[15];
        Space space2 = (Space) objArrM[8];
        TextView textView = (TextView) objArrM[19];
        TextView textView2 = (TextView) objArrM[17];
        TextView textView3 = (TextView) objArrM[9];
        TextView textView4 = (TextView) objArrM[2];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[6];
        TextView textView5 = (TextView) objArrM[14];
        TextView textView6 = (TextView) objArrM[11];
        TextView textView7 = (TextView) objArrM[12];
        TextView textView8 = (TextView) objArrM[3];
        ObliqueLineTextView obliqueLineTextView = (ObliqueLineTextView) objArrM[5];
        View view2 = (View) objArrM[7];
        this.q = imageView;
        this.r = imageView2;
        this.s = imageView3;
        this.t = space;
        this.u = space2;
        this.v = textView;
        this.w = textView2;
        this.x = textView3;
        this.y = textView4;
        this.z = appCompatTextView;
        this.A = textView5;
        this.B = textView6;
        this.C = textView7;
        this.D = textView8;
        this.E = obliqueLineTextView;
        this.F = view2;
        this.G = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.G = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.G = 1L;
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
