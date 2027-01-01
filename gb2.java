package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class gb2 implements k48 {
    public final /* synthetic */ dc2 a;

    public /* synthetic */ gb2(dc2 dc2Var) {
        this.a = dc2Var;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0062 A[Catch: all -> 0x0087, FALL_THROUGH, TryCatch #0 {all -> 0x0087, blocks: (B:4:0x0007, B:6:0x000e, B:8:0x0012, B:10:0x0017, B:34:0x0056, B:36:0x005a, B:38:0x005e, B:40:0x0062, B:42:0x0066, B:44:0x006a, B:46:0x006e, B:48:0x0074, B:50:0x007c, B:56:0x008a), top: B:60:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0089  */
    @Override // defpackage.k48
    public final boolean apply(Object obj) {
        boolean z;
        tb2 tb2Var;
        tb2 tb2Var2;
        dc2 dc2Var = this.a;
        ox3 ox3Var = (ox3) obj;
        synchronized (dc2Var.c) {
            try {
                z = true;
                if (dc2Var.g.J && !dc2Var.f) {
                    if (ox3Var.y > 2) {
                        String str = ox3Var.l;
                        if (str != null) {
                            switch (str) {
                                case "audio/eac3-joc":
                                case "audio/ac3":
                                case "audio/ac4":
                                case "audio/eac3":
                                    if (iya.a >= 32 && (tb2Var2 = dc2Var.f2608h) != null && tb2Var2.c) {
                                    }
                                default:
                                    if (iya.a < 32) {
                                        z = false;
                                        break;
                                    } else {
                                        z = false;
                                        break;
                                    }
                                    break;
                            }
                        } else if (iya.a < 32 || (tb2Var = dc2Var.f2608h) == null || !tb2Var.c || !tb2Var.d() || !dc2Var.f2608h.e() || !dc2Var.f2608h.a(dc2Var.f2609i, ox3Var)) {
                            z = false;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }
}
