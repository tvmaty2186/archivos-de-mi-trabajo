package defpackage;

import io.bidmachine.AdProcessCallback;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class q54 implements o45 {
    public final ora a;

    public q54(ora oraVar) {
        this.a = oraVar;
    }

    public final void a() {
        this.a.onAdClicked();
    }

    public final void b() {
        ((AdProcessCallback) ((ve) this.a).b).processShown();
    }
}
