package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class al2 extends w7b {
    public static final SparseIntArray C;
    public final TextView A;
    public long B;
    public final ConstraintLayout q;
    public final FrameLayout r;
    public final FrameLayout s;
    public final AppCompatImageView t;
    public final ImageView u;
    public final TextView v;
    public final TextView w;
    public final TextView x;
    public final TextView y;
    public final TextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(R.id.cl_sub_view, 1);
        sparseIntArray.put(R.id.iv_img, 2);
        sparseIntArray.put(R.id.tv_title, 3);
        sparseIntArray.put(R.id.tv_content, 4);
        sparseIntArray.put(R.id.fl_notification, 5);
        sparseIntArray.put(R.id.tv_notification, 6);
        sparseIntArray.put(R.id.fl_calendar, 7);
        sparseIntArray.put(R.id.tv_calendar, 8);
        sparseIntArray.put(R.id.tv_notification_maybe_later, 9);
        sparseIntArray.put(R.id.tv_calendar_maybe_later, 10);
        sparseIntArray.put(R.id.iv_close, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public al2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 12, null, C);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[1];
        FrameLayout frameLayout = (FrameLayout) objArrM[7];
        FrameLayout frameLayout2 = (FrameLayout) objArrM[5];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrM[11];
        ImageView imageView = (ImageView) objArrM[2];
        TextView textView = (TextView) objArrM[8];
        TextView textView2 = (TextView) objArrM[10];
        TextView textView3 = (TextView) objArrM[4];
        TextView textView4 = (TextView) objArrM[6];
        TextView textView5 = (TextView) objArrM[9];
        TextView textView6 = (TextView) objArrM[3];
        this.q = constraintLayout;
        this.r = frameLayout;
        this.s = frameLayout2;
        this.t = appCompatImageView;
        this.u = imageView;
        this.v = textView;
        this.w = textView2;
        this.x = textView3;
        this.y = textView4;
        this.z = textView5;
        this.A = textView6;
        this.B = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.B = 0L;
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
            this.B = 1L;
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
