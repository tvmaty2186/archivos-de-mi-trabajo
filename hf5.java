package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.profile.record.RecordDetail;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class hf5 extends w7b {
    public static final SparseIntArray x;
    public final TextView q;
    public final TextView r;
    public final TextView s;
    public final TextView t;
    public final TextView u;
    public RecordDetail v;
    public long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.iv_coin, 5);
        sparseIntArray.put(R.id.tv_other, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hf5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 7, null, x);
        TextView textView = (TextView) objArrM[2];
        TextView textView2 = (TextView) objArrM[1];
        TextView textView3 = (TextView) objArrM[3];
        TextView textView4 = (TextView) objArrM[6];
        TextView textView5 = (TextView) objArrM[4];
        this.q = textView;
        this.r = textView2;
        this.s = textView3;
        this.t = textView4;
        this.u = textView5;
        this.w = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        textView.setTag(null);
        textView2.setTag(null);
        textView3.setTag(null);
        textView5.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        String strA;
        String strF;
        int i2;
        String remark;
        int opt;
        int optime;
        int num;
        synchronized (this) {
            j = this.w;
            this.w = 0L;
        }
        RecordDetail recordDetail = this.v;
        long j2 = j & 3;
        String str = null;
        if (j2 != 0) {
            if (recordDetail != null) {
                opt = recordDetail.getOpt();
                remark = recordDetail.getRemark();
                num = recordDetail.getNum();
                optime = recordDetail.getOptime();
            } else {
                remark = null;
                opt = 0;
                optime = 0;
                num = 0;
            }
            strF = dv9.f(num, "");
            strA = mq5.A(optime);
            String str2 = remark;
            i2 = opt;
            str = str2;
        } else {
            strA = null;
            strF = null;
            i2 = 0;
        }
        if (j2 != 0) {
            yk7.e0(this.q, str, false);
            yk7.e0(this.r, str, true);
            sa2.O(this.s, strA);
            yk7.d0(this.u, 2, strF, i2);
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.w != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.w = 2L;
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
        this.v = (RecordDetail) obj;
        synchronized (this) {
            this.w |= 1;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
