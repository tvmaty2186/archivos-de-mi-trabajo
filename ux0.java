package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ux0 extends uy {
    public int g;

    @Override // defpackage.hl9, java.util.Map
    public final void clear() {
        this.g = 0;
        super.clear();
    }

    @Override // defpackage.hl9
    public final void h(hl9 hl9Var) {
        this.g = 0;
        super.h(hl9Var);
    }

    @Override // defpackage.hl9, java.util.Map
    public final int hashCode() {
        if (this.g == 0) {
            this.g = super.hashCode();
        }
        return this.g;
    }

    @Override // defpackage.hl9
    public final Object i(int i2) {
        this.g = 0;
        return super.i(i2);
    }

    @Override // defpackage.hl9
    public final Object j(int i2, Object obj) {
        this.g = 0;
        return super.j(i2, obj);
    }

    @Override // defpackage.hl9, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.g = 0;
        return super.put(obj, obj2);
    }
}
