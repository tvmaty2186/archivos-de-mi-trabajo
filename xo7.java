package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class xo7 extends fp7 {
    public yo7 g;

    @Override // defpackage.fp7, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof pb8) {
            return super.containsKey((pb8) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof lza) {
            return super.containsValue((lza) obj);
        }
        return false;
    }

    @Override // defpackage.fp7, java.util.AbstractMap, java.util.Map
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

    @Override // defpackage.fp7
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final yo7 j() {
        pka pkaVar = this.c;
        yo7 yo7Var = this.g;
        if (pkaVar != yo7Var.d) {
            this.b = new ql4(13);
            yo7Var = new yo7(this.c, size());
        }
        this.g = yo7Var;
        return yo7Var;
    }

    @Override // defpackage.fp7, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof pb8) {
            return (lza) super.remove((pb8) obj);
        }
        return null;
    }
}
