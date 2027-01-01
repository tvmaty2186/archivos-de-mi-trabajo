package defpackage;

import android.net.Uri;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class pwa implements ql6 {
    public static final Set b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "android.resource", "content")));
    public final owa a;

    public pwa(owa owaVar) {
        this.a = owaVar;
    }

    @Override // defpackage.ql6
    public final pl6 a(Object obj, int i2, int i3, ih7 ih7Var) {
        i12 zzVar;
        Uri uri = (Uri) obj;
        tb7 tb7Var = new tb7(uri);
        owa owaVar = this.a;
        int i4 = 1;
        switch (owaVar.a) {
            case 0:
                zzVar = new zz(owaVar.b, uri, 0);
                break;
            case 1:
                zzVar = new zz(owaVar.b, uri, i4);
                break;
            default:
                zzVar = new dy9(1, uri, owaVar.b);
                break;
        }
        return new pl6(tb7Var, zzVar);
    }

    @Override // defpackage.ql6
    public final boolean b(Object obj) {
        return b.contains(((Uri) obj).getScheme());
    }
}
