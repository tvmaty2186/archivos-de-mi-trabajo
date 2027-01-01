package defpackage;

import io.bidmachine.AdRequest;
import io.bidmachine.BidMachineFetcher;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class dk0 implements kq5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ AdRequest b;

    public /* synthetic */ dk0(AdRequest adRequest, int i2) {
        this.a = i2;
        this.b = adRequest;
    }

    @Override // defpackage.kq5
    public final Object get() {
        int i2 = this.a;
        AdRequest adRequest = this.b;
        switch (i2) {
            case 0:
                return BidMachineFetcher.lambda$fetch$0(adRequest);
            default:
                return BidMachineFetcher.lambda$toMap$2(adRequest);
        }
    }
}
