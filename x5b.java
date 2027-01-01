package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.Space;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.xbanner.XBanner;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class x5b extends w7b {
    public static final SparseIntArray u;
    public final XBanner q;
    public final ImageView r;
    public final Space s;
    public long t;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        u = sparseIntArray;
        sparseIntArray.put(R.id.banner, 2);
        sparseIntArray.put(R.id.iv_close, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5b(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 4, null, u);
        XBanner xBanner = (XBanner) objArrM[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        ImageView imageView = (ImageView) objArrM[3];
        Space space = (Space) objArrM[1];
        this.q = xBanner;
        this.r = imageView;
        this.s = space;
        this.t = -1L;
        constraintLayout.setTag(null);
        space.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.t;
            this.t = 0L;
        }
        long j2 = j & 1;
        int i2 = j2 != 0 ? z69.b : 0;
        if (j2 != 0) {
            c6b.a(this.s, -1, Integer.valueOf(i2));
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
