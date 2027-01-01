package defpackage;

import io.bidmachine.BidMachine;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class wj0 implements kq5, jv5, kv5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ wj0(boolean z, int i2) {
        this.a = i2;
        this.b = z;
    }

    @Override // defpackage.kq5
    public Object get() {
        int i2 = this.a;
        boolean z = this.b;
        switch (i2) {
            case 0:
                return BidMachine.lambda$setTestMode$2(z);
            default:
                return BidMachine.lambda$setConsentStatus$5(z);
        }
    }

    @Override // defpackage.jv5
    public void invoke(Object obj) {
        int i2 = this.a;
        boolean z = this.b;
        switch (i2) {
            case 2:
                ((ou7) obj).onShuffleModeEnabledChanged(z);
                break;
            case 3:
                ((pu7) obj).onShuffleModeEnabledChanged(z);
                break;
            case 4:
                ((ou7) obj).j(z);
                break;
            default:
                ((pu7) obj).j(z);
                break;
        }
    }
}
