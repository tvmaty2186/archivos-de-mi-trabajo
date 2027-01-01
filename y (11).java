package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class y extends w {
    @Override // androidx.datastore.preferences.protobuf.w
    public final x a(Object obj) {
        n nVar = (n) obj;
        x xVar = nVar.unknownFields;
        if (xVar != x.f) {
            return xVar;
        }
        x xVarC = x.c();
        nVar.unknownFields = xVarC;
        return xVarC;
    }
}
