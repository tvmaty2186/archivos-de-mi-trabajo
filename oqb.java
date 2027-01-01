package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class oqb extends np {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oqb(String str, String str2, int i2) {
        super(str, str2, 2);
        this.e = i2;
    }

    @Override // defpackage.op
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !bxb.F("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = mqb.a;
                if (pqb.f.b()) {
                    return tqb.a.getStatics().isMultiProcessEnabled();
                }
                throw pqb.a();
            default:
                if (bxb.F("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
