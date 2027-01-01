package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class u84 extends fz1 {
    public final Handler d;
    public final int e;
    public final long f;
    public Bitmap g;

    public u84(Handler handler, int i2, long j) {
        super(0);
        this.d = handler;
        this.e = i2;
        this.f = j;
    }

    @Override // defpackage.q7a
    public final void b(Drawable drawable) {
        this.g = null;
    }

    @Override // defpackage.q7a
    public final void e(Object obj) {
        this.g = (Bitmap) obj;
        Handler handler = this.d;
        handler.sendMessageAtTime(handler.obtainMessage(1, this), this.f);
    }
}
