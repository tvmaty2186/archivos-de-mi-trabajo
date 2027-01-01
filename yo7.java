package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class yo7 extends dp7 {
    public static final yo7 g = new yo7(pka.e, 0);

    @Override // defpackage.dp7, defpackage.o1, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof pb8) {
            return super.containsKey((pb8) obj);
        }
        return false;
    }

    @Override // defpackage.o1, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof lza) {
            return super.containsValue((lza) obj);
        }
        return false;
    }

    @Override // defpackage.dp7, defpackage.o1, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof pb8) {
            return (lza) super.get((pb8) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof pb8) ? obj2 : (lza) super.getOrDefault((pb8) obj, (lza) obj2);
    }

    @Override // defpackage.dp7
    public final fp7 i() {
        xo7 xo7Var = new xo7(this);
        xo7Var.g = this;
        return xo7Var;
    }

    @Override // defpackage.dp7
    public final fp7 j() {
        xo7 xo7Var = new xo7(this);
        xo7Var.g = this;
        return xo7Var;
    }
}
