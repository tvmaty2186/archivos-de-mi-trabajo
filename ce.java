package defpackage;

import io.bidmachine.AdRequest;
import io.bidmachine.AdResponseAdProcessCallback;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ce implements kq5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ eb0 b;

    public /* synthetic */ ce(eb0 eb0Var, int i2) {
        this.a = i2;
        this.b = eb0Var;
    }

    @Override // defpackage.kq5
    public final Object get() {
        int i2 = this.a;
        eb0 eb0Var = this.b;
        switch (i2) {
            case 0:
                return AdRequest.lambda$processRequestFail$11(eb0Var);
            case 1:
                return AdResponseAdProcessCallback.processShowFail$lambda$7$lambda$6(eb0Var);
            case 2:
                return AdResponseAdProcessCallback.processLoadFail$lambda$3$lambda$2(eb0Var);
            default:
                return "Dispatching tracking fail to server - " + eb0Var;
        }
    }
}
