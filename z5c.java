package defpackage;

import io.bidmachine.BidToken;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class z5c implements kq5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BidToken b;

    public /* synthetic */ z5c(BidToken bidToken, int i2) {
        this.a = i2;
        this.b = bidToken;
    }

    @Override // defpackage.kq5
    public final Object get() {
        String id;
        String str;
        int i2 = this.a;
        BidToken bidToken = this.b;
        switch (i2) {
            case 0:
                id = bidToken.getId();
                str = "BidTokenId - ";
                break;
            default:
                id = bidToken.getId();
                str = "BidToken expired - ";
                break;
        }
        return jl5.h(str, id);
    }
}
