package defpackage;

import android.util.SparseIntArray;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class l8 extends w7b {
    public static final SparseIntArray w;
    public final ImageView q;
    public final ProgressBar r;
    public final TextureView s;
    public final TextView t;
    public final ImageView u;
    public long v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        w = sparseIntArray;
        sparseIntArray.put(R.id.texture_view, 1);
        sparseIntArray.put(R.id.volume_btn, 2);
        sparseIntArray.put(R.id.close_btn, 3);
        sparseIntArray.put(R.id.pb_progress, 4);
        sparseIntArray.put(R.id.tv_down_time, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l8(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 6, null, w);
        ImageView imageView = (ImageView) objArrM[3];
        ProgressBar progressBar = (ProgressBar) objArrM[4];
        TextureView textureView = (TextureView) objArrM[1];
        TextView textView = (TextView) objArrM[5];
        ImageView imageView2 = (ImageView) objArrM[2];
        this.q = imageView;
        this.r = progressBar;
        this.s = textureView;
        this.t = textView;
        this.u = imageView2;
        this.v = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.v = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.v != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.v = 1L;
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
