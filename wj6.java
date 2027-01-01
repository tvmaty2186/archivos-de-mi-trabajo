package defpackage;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class wj6 {
    public final py5 a;
    public final jw b;
    public final HashMap c;

    public wj6(Context context, jw jwVar) {
        py5 py5Var = new py5(context, 10);
        this.c = new HashMap();
        this.a = py5Var;
        this.b = jwVar;
    }

    public final synchronized bka a(String str) {
        if (this.c.containsKey(str)) {
            return (bka) this.c.get(str);
        }
        CctBackendFactory cctBackendFactoryW = this.a.w(str);
        if (cctBackendFactoryW == null) {
            return null;
        }
        jw jwVar = this.b;
        bka bkaVarCreate = cctBackendFactoryW.create(new s80((Context) jwVar.d, (ra1) jwVar.b, (ra1) jwVar.c, str));
        this.c.put(str, bkaVarCreate);
        return bkaVarCreate;
    }
}
