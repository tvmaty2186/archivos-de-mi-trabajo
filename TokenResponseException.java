package com.google.api.client.auth.oauth2;

import com.google.api.client.http.HttpResponseException;
import com.google.api.client.json.JsonToken;
import defpackage.d94;
import defpackage.em4;
import defpackage.hk5;
import defpackage.mq5;
import defpackage.om4;
import defpackage.rm4;
import defpackage.tea;
import defpackage.vj5;
import defpackage.wy9;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class TokenResponseException extends HttpResponseException {
    private static final long serialVersionUID = 4020689092957439244L;
    private final transient tea details;

    public TokenResponseException(rm4 rm4Var, tea teaVar) {
        super(rm4Var);
    }

    public static TokenResponseException from(vj5 vj5Var, om4 om4Var) {
        String strE;
        rm4 rm4Var = new rm4(om4Var.f, om4Var.g, om4Var.f3821h.c);
        vj5Var.getClass();
        String str = om4Var.c;
        try {
            if (!d94.F(om4Var.f) && str != null && om4Var.a() != null) {
                em4 em4Var = new em4("application/json; charset=UTF-8");
                em4 em4Var2 = new em4(str);
                boolean z = false;
                if (em4Var.a.equalsIgnoreCase(em4Var2.a) && em4Var.b.equalsIgnoreCase(em4Var2.b)) {
                    HashSet hashSet = new HashSet(new HashSet());
                    hk5 hk5VarCreateJsonParser = vj5Var.createJsonParser(om4Var.a(), om4Var.b());
                    if (!hashSet.isEmpty()) {
                        try {
                            if (hk5VarCreateJsonParser.skipToKey(hashSet) != null && hk5VarCreateJsonParser.getCurrentToken() != JsonToken.END_OBJECT) {
                                z = true;
                            }
                            mq5.k(z, "wrapper key(s) not found: %s", hashSet);
                        } catch (Throwable th) {
                            hk5VarCreateJsonParser.close();
                            throw th;
                        }
                    }
                    if (hk5VarCreateJsonParser.parse((Type) tea.class, true) == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                }
            }
            strE = om4Var.e();
        } catch (IOException e) {
            e.printStackTrace();
            strE = null;
        }
        StringBuilder sbComputeMessageBuffer = HttpResponseException.computeMessageBuffer(om4Var);
        if (strE != null && !strE.isEmpty()) {
            sbComputeMessageBuffer.append(wy9.a);
            sbComputeMessageBuffer.append(strE);
            rm4Var.d = strE;
        }
        rm4Var.e = sbComputeMessageBuffer.toString();
        return new TokenResponseException(rm4Var, null);
    }

    public final tea getDetails() {
        return null;
    }
}
