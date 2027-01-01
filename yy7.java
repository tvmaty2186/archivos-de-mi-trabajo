package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class yy7 extends w7b {
    public static final SparseIntArray u;
    public final TextView q;
    public final TextView r;
    public final TextView s;
    public long t;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        u = sparseIntArray;
        sparseIntArray.put(R.id.iv_recommend_poster, 1);
        sparseIntArray.put(R.id.tv_title, 2);
        sparseIntArray.put(R.id.tv_book_name, 3);
        sparseIntArray.put(R.id.tv_coming_date, 4);
        sparseIntArray.put(R.id.ll_remind, 5);
        sparseIntArray.put(R.id.tv_remind, 6);
        sparseIntArray.put(R.id.iv_close, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yy7(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 8, null, u);
        TextView textView = (TextView) objArrM[3];
        TextView textView2 = (TextView) objArrM[4];
        TextView textView3 = (TextView) objArrM[6];
        this.q = textView;
        this.r = textView2;
        this.s = textView3;
        this.t = -1L;
        ((CardView) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.t = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.t != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.t = 1L;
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
