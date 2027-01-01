package defpackage;

import io.bidmachine.internal.r;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class o6c implements Runnable {
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;
    public final /* synthetic */ r c;

    public o6c(r rVar, float f, float f2) {
        this.c = rVar;
        this.a = f;
        this.b = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r rVar = this.c;
        try {
            if (rVar.f != null) {
                rVar.f.start(this.a / 1000.0f, this.b);
                rVar.b("onMediaStarted");
            }
        } catch (Throwable th) {
            az5.i(th);
        }
    }
}
