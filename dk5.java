package defpackage;

import com.google.api.client.json.JsonToken;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class dk5 implements ub7 {
    public final vj5 a;
    public final HashSet b;

    public dk5(vj5 vj5Var) {
        HashSet hashSet = new HashSet();
        vj5Var.getClass();
        this.a = vj5Var;
        this.b = new HashSet(hashSet);
    }

    public final Object a(InputStream inputStream, Charset charset, Class cls) throws IOException {
        hk5 hk5VarCreateJsonParser = this.a.createJsonParser(inputStream, charset);
        HashSet hashSet = this.b;
        if (!hashSet.isEmpty()) {
            try {
                mq5.k((hk5VarCreateJsonParser.skipToKey(hashSet) == null || hk5VarCreateJsonParser.getCurrentToken() == JsonToken.END_OBJECT) ? false : true, "wrapper key(s) not found: %s", hashSet);
            } catch (Throwable th) {
                hk5VarCreateJsonParser.close();
                throw th;
            }
        }
        return hk5VarCreateJsonParser.parse((Type) cls, true);
    }
}
