package defpackage;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class q8c {
    public static final m8c a;
    public static final Api b;

    static {
        Api.ClientKey clientKey = new Api.ClientKey();
        Api.ClientKey clientKey2 = new Api.ClientKey();
        m8c m8cVar = new m8c();
        a = m8cVar;
        n8c n8cVar = new n8c();
        new Scope("profile");
        new Scope("email");
        b = new Api("SignIn.API", m8cVar, clientKey);
        new Api("SignIn.INTERNAL_API", n8cVar, clientKey2);
    }
}
