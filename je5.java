package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.manager.l;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class je5 extends w7b {
    public static final SparseIntArray D;
    public final ConstraintLayout A;
    public l B;
    public long C;
    public final ImageView q;
    public final ImageView r;
    public final ImageView s;
    public final ImageView t;
    public final TextView u;
    public final TextView v;
    public final TextView w;
    public final TextView x;
    public final AppCompatTextView y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(R.id.iv_coin, 3);
        sparseIntArray.put(R.id.tv_balance, 4);
        sparseIntArray.put(R.id.iv_question, 5);
        sparseIntArray.put(R.id.cl_coins_view, 6);
        sparseIntArray.put(R.id.iv_coins_icon, 7);
        sparseIntArray.put(R.id.tv_coin_text, 8);
        sparseIntArray.put(R.id.v_divider, 9);
        sparseIntArray.put(R.id.cl_reward_coins_view, 10);
        sparseIntArray.put(R.id.iv_bonus_icon, 11);
        sparseIntArray.put(R.id.tv_reward_coin_text, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public je5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 13, null, D);
        ImageView imageView = (ImageView) objArrM[11];
        ImageView imageView2 = (ImageView) objArrM[3];
        ImageView imageView3 = (ImageView) objArrM[7];
        ImageView imageView4 = (ImageView) objArrM[5];
        TextView textView = (TextView) objArrM[4];
        TextView textView2 = (TextView) objArrM[1];
        TextView textView3 = (TextView) objArrM[8];
        TextView textView4 = (TextView) objArrM[2];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[12];
        View view2 = (View) objArrM[9];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        this.q = imageView;
        this.r = imageView2;
        this.s = imageView3;
        this.t = imageView4;
        this.u = textView;
        this.v = textView2;
        this.w = textView3;
        this.x = textView4;
        this.y = appCompatTextView;
        this.z = view2;
        this.A = constraintLayout;
        this.C = -1L;
        textView2.setTag(null);
        textView4.setTag(null);
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        String strH;
        String strH2;
        int iJ;
        int iG;
        synchronized (this) {
            j = this.C;
            this.C = 0L;
        }
        l lVar = this.B;
        long j2 = j & 3;
        if (j2 != 0) {
            if (lVar != null) {
                iJ = lVar.j();
                iG = lVar.g();
            } else {
                iJ = 0;
                iG = 0;
            }
            strH = dv9.h("", iJ);
            strH2 = dv9.h("", iG);
        } else {
            strH = null;
            strH2 = null;
        }
        if (j2 != 0) {
            sa2.O(this.v, strH);
            sa2.O(this.x, strH2);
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
            this.C = 2L;
        }
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        return false;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (7 != i2) {
            return false;
        }
        this.B = (l) obj;
        synchronized (this) {
            this.C |= 1;
        }
        notifyPropertyChanged(7);
        q();
        return true;
    }
}
