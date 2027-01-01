package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class h0c implements kq5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ i0c b;

    public /* synthetic */ h0c(i0c i0cVar, int i2) {
        this.a = i2;
        this.b = i0cVar;
    }

    @Override // defpackage.kq5
    public final Object get() {
        int i2 = this.a;
        i0c i0cVar = this.b;
        switch (i2) {
            case 0:
                return i0cVar.c + " (" + i0cVar.d + ") - Header bidding collect fail: timeout";
            default:
                return i0cVar.c + " (" + i0cVar.d + ") - Header bidding collect finished";
        }
    }
}
