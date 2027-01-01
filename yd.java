package defpackage;

import io.bidmachine.AdRequest;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class yd implements kq5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ AdRequest b;
    public final /* synthetic */ kq5 c;

    public /* synthetic */ yd(AdRequest adRequest, kq5 kq5Var, int i2) {
        this.a = i2;
        this.b = adRequest;
        this.c = kq5Var;
    }

    @Override // defpackage.kq5
    public final Object get() {
        int i2 = this.a;
        kq5 kq5Var = this.c;
        AdRequest adRequest = this.b;
        switch (i2) {
            case 0:
                return adRequest.lambda$logError$13(kq5Var);
            default:
                return adRequest.lambda$log$12(kq5Var);
        }
    }
}
