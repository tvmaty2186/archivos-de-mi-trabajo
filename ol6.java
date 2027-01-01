package defpackage;

import com.mbridge.msdk.config.component.model.ModelCpt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ol6 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ModelCpt b;

    public /* synthetic */ ol6(ModelCpt modelCpt, int i2) {
        this.a = i2;
        this.b = modelCpt;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        ModelCpt modelCpt = this.b;
        switch (i2) {
            case 0:
                modelCpt.i();
                break;
            default:
                modelCpt.h();
                break;
        }
    }
}
