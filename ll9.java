package defpackage;

import com.moloco.sdk.acm.services.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ll9 extends Thread {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ll9(Object obj, int i2) {
        super("ExoPlayer:SimpleDecoder");
        this.a = i2;
        this.b = obj;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                do {
                    try {
                    } catch (InterruptedException e) {
                        gha.q(e);
                        return;
                    }
                    break;
                } while (((cn0) obj).e());
                break;
            case 1:
                do {
                    try {
                    } catch (InterruptedException e2) {
                        gha.q(e2);
                        return;
                    }
                    break;
                } while (((vl9) obj).d());
                break;
            default:
                ((d) obj).invoke();
                break;
        }
    }

    public ll9(d dVar) {
        this.a = 2;
        this.b = dVar;
    }
}
