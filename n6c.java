package defpackage;

import io.bidmachine.internal.r;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class n6c implements Runnable {
    public final /* synthetic */ float a;
    public final /* synthetic */ r b;

    public n6c(r rVar, float f) {
        this.b = rVar;
        this.a = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r rVar = this.b;
        try {
            if (rVar.f != null) {
                rVar.f.volumeChange(this.a);
                rVar.b("onMediaVolumeChanged");
            }
        } catch (Throwable th) {
            az5.i(th);
        }
    }
}
