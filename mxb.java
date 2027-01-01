package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class mxb implements u6c {
    public final /* synthetic */ int a;
    public final /* synthetic */ uyb b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ mxb(uyb uybVar, Integer num, int i2) {
        this.a = i2;
        this.b = uybVar;
        this.c = num;
    }

    @Override // defpackage.h49
    public final void p() {
        int i2 = this.a;
        Integer num = this.c;
        uyb uybVar = this.b;
        switch (i2) {
            case 0:
                vyb vybVar = uybVar.y;
                if (vybVar != null) {
                    vybVar.d(num);
                }
                break;
            default:
                vyb vybVar2 = uybVar.y;
                if (vybVar2 != null) {
                    vybVar2.a(num);
                }
                break;
        }
    }
}
