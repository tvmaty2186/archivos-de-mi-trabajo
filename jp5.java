package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class jp5 extends w7b {
    public static final SparseIntArray A;
    public final RoundImageView q;
    public final ImageView r;
    public final TextView s;
    public final TextView t;
    public final TextView u;
    public final TextView v;
    public String w;
    public String x;
    public String y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.cl_book_subtitle, 4);
        sparseIntArray.put(R.id.iv_series_divider, 5);
        sparseIntArray.put(R.id.tv_latest_episode, 6);
        sparseIntArray.put(R.id.tv_schedule_text, 7);
        sparseIntArray.put(R.id.iv_arrow, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jp5(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 9, null, A);
        RoundImageView roundImageView = (RoundImageView) objArrM[1];
        ImageView imageView = (ImageView) objArrM[5];
        TextView textView = (TextView) objArrM[3];
        TextView textView2 = (TextView) objArrM[2];
        TextView textView3 = (TextView) objArrM[6];
        TextView textView4 = (TextView) objArrM[7];
        this.q = roundImageView;
        this.r = imageView;
        this.s = textView;
        this.t = textView2;
        this.u = textView3;
        this.v = textView4;
        this.z = -1L;
        roundImageView.setTag(null);
        ((ConstraintLayout) objArrM[0]).setTag(null);
        textView.setTag(null);
        textView2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.z;
            this.z = 0L;
        }
        String str = this.y;
        String str2 = this.w;
        String str3 = this.x;
        long j2 = 10 & j;
        int i2 = j2 != 0 ? R.drawable.icon_poster_default : 0;
        long j3 = 9 & j;
        long j4 = j & 12;
        if (j2 != 0) {
            RoundImageView roundImageView = this.q;
            Integer numValueOf = Integer.valueOf(i2);
            Set set = x94.a;
            f6c.z(roundImageView, str2, numValueOf, null, null, null, x94.q(54, 72), false, false, false, Integer.valueOf(z69.a(54.0f)));
        }
        if (j3 != 0) {
            sa2.O(this.s, str);
        }
        if (j4 != 0) {
            sa2.O(this.t, str3);
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.z = 8L;
        }
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        return false;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (2 == i2) {
            x((String) obj);
            return true;
        }
        if (1 == i2) {
            w((String) obj);
            return true;
        }
        if (3 != i2) {
            return false;
        }
        y((String) obj);
        return true;
    }

    public final void w(String str) {
        this.w = str;
        synchronized (this) {
            this.z |= 2;
        }
        notifyPropertyChanged(1);
        q();
    }

    public final void x(String str) {
        this.y = str;
        synchronized (this) {
            this.z |= 1;
        }
        notifyPropertyChanged(2);
        q();
    }

    public final void y(String str) {
        this.x = str;
        synchronized (this) {
            this.z |= 4;
        }
        notifyPropertyChanged(3);
        q();
    }
}
