package defpackage;

import io.bidmachine.BidMachine;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class vj0 implements kq5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Boolean b;

    public /* synthetic */ vj0(int i2, Boolean bool) {
        this.a = i2;
        this.b = bool;
    }

    @Override // defpackage.kq5
    public final Object get() {
        int i2 = this.a;
        Boolean bool = this.b;
        switch (i2) {
            case 0:
                return BidMachine.lambda$setCoppa$9(bool);
            case 1:
                return BidMachine.lambda$setSubjectToGDPR$7(bool);
            default:
                return BidMachine.lambda$setNonPersonalized$15(bool);
        }
    }
}
