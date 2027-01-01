package defpackage;

import com.google.android.gms.common.api.Api;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class t30 {
    public static final Api a;

    static {
        Api.ClientKey clientKey = new Api.ClientKey();
        Api.ClientKey clientKey2 = new Api.ClientKey();
        u8c u8cVar = new u8c();
        w8c w8cVar = new w8c();
        Api api = u30.a;
        new Api("Auth.CREDENTIALS_API", u8cVar, clientKey);
        a = new Api("Auth.GOOGLE_SIGN_IN_API", w8cVar, clientKey2);
    }
}
