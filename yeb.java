package defpackage;

import android.view.View;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class yeb extends w7b {
    public final ImageView q;
    public final ImageView r;
    public long s;

    /* JADX WARN: Illegal instructions before constructor call */
    public yeb(View[] viewArr) {
        Object[] objArrN = w7b.n(viewArr, 2, null);
        View view = viewArr[0];
        ImageView imageView = (ImageView) objArrN[1];
        ImageView imageView2 = (ImageView) objArrN[0];
        super(view, 0, null);
        this.q = imageView;
        this.r = imageView2;
        this.s = -1L;
        imageView.setTag(null);
        imageView2.setTag(null);
        t(viewArr);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.s = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.s != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.s = 1L;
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
