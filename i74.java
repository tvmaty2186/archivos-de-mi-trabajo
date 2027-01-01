package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class i74 extends c74 {
    private vj5 jsonFactory;

    @Override // defpackage.c74, java.util.AbstractMap
    public i74 clone() {
        return (i74) super.clone();
    }

    public final vj5 getFactory() {
        return this.jsonFactory;
    }

    public final void setFactory(vj5 vj5Var) {
        this.jsonFactory = vj5Var;
    }

    public String toPrettyString() throws IOException {
        vj5 vj5Var = this.jsonFactory;
        return vj5Var != null ? vj5Var.toPrettyString(this) : super.toString();
    }

    @Override // defpackage.c74, java.util.AbstractMap
    public String toString() {
        vj5 vj5Var = this.jsonFactory;
        if (vj5Var == null) {
            return super.toString();
        }
        try {
            return vj5Var.toString(this);
        } catch (IOException e) {
            Object obj = gca.a;
            kd4.k(e);
            return null;
        }
    }

    @Override // defpackage.c74
    public i74 set(String str, Object obj) {
        super.set(str, obj);
        return this;
    }
}
