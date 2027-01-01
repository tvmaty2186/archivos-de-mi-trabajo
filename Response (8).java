package retrofit2;

import defpackage.dv9;
import defpackage.fx8;
import defpackage.kx8;
import defpackage.mu8;
import defpackage.ou8;
import defpackage.yh4;
import defpackage.zg0;
import defpackage.zh4;
import java.util.ArrayList;
import java.util.Objects;
import okhttp3.Protocol;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class Response<T> {
    private final T body;
    private final kx8 errorBody;
    private final fx8 rawResponse;

    private Response(fx8 fx8Var, T t, kx8 kx8Var) {
        this.rawResponse = fx8Var;
        this.body = t;
        this.errorBody = kx8Var;
    }

    public static <T> Response<T> error(int i2, kx8 kx8Var) {
        Objects.requireNonNull(kx8Var, "body == null");
        if (i2 < 400) {
            zg0.p(dv9.h("code < 400: ", i2));
            return null;
        }
        ArrayList arrayList = new ArrayList(20);
        OkHttpCall.NoContentResponseBody noContentResponseBody = new OkHttpCall.NoContentResponseBody(kx8Var.contentType(), kx8Var.contentLength());
        Protocol protocol = Protocol.HTTP_1_1;
        protocol.getClass();
        mu8 mu8Var = new mu8();
        mu8Var.h("http://localhost/");
        ou8 ou8VarB = mu8Var.b();
        if (i2 >= 0) {
            return error(kx8Var, new fx8(ou8VarB, protocol, "Response.error()", i2, null, new zh4((String[]) arrayList.toArray(new String[0])), noContentResponseBody, null, null, null, 0L, 0L, null));
        }
        zg0.u(dv9.h("code < 0: ", i2));
        return null;
    }

    public static <T> Response<T> success(int i2, T t) {
        if (i2 < 200 || i2 >= 300) {
            zg0.p(dv9.h("code < 200 or >= 300: ", i2));
            return null;
        }
        ArrayList arrayList = new ArrayList(20);
        Protocol protocol = Protocol.HTTP_1_1;
        protocol.getClass();
        mu8 mu8Var = new mu8();
        mu8Var.h("http://localhost/");
        ou8 ou8VarB = mu8Var.b();
        if (i2 >= 0) {
            return success(t, new fx8(ou8VarB, protocol, "Response.success()", i2, null, new zh4((String[]) arrayList.toArray(new String[0])), null, null, null, null, 0L, 0L, null));
        }
        zg0.u(dv9.h("code < 0: ", i2));
        return null;
    }

    public T body() {
        return this.body;
    }

    public int code() {
        return this.rawResponse.d;
    }

    public kx8 errorBody() {
        return this.errorBody;
    }

    public zh4 headers() {
        return this.rawResponse.f;
    }

    public boolean isSuccessful() {
        return this.rawResponse.s();
    }

    public String message() {
        return this.rawResponse.c;
    }

    public fx8 raw() {
        return this.rawResponse;
    }

    public String toString() {
        return this.rawResponse.toString();
    }

    public static <T> Response<T> success(T t, fx8 fx8Var) {
        Objects.requireNonNull(fx8Var, "rawResponse == null");
        if (fx8Var.s()) {
            return new Response<>(fx8Var, t, null);
        }
        zg0.p("rawResponse must be successful response");
        return null;
    }

    public static <T> Response<T> success(T t, zh4 zh4Var) {
        Objects.requireNonNull(zh4Var, "headers == null");
        new ArrayList(20);
        Protocol protocol = Protocol.HTTP_1_1;
        protocol.getClass();
        yh4 yh4VarI = zh4Var.i();
        mu8 mu8Var = new mu8();
        mu8Var.h("http://localhost/");
        return success(t, new fx8(mu8Var.b(), protocol, "OK", 200, null, yh4VarI.e(), null, null, null, null, 0L, 0L, null));
    }

    public static <T> Response<T> success(T t) {
        ArrayList arrayList = new ArrayList(20);
        Protocol protocol = Protocol.HTTP_1_1;
        protocol.getClass();
        mu8 mu8Var = new mu8();
        mu8Var.h("http://localhost/");
        return success(t, new fx8(mu8Var.b(), protocol, "OK", 200, null, new zh4((String[]) arrayList.toArray(new String[0])), null, null, null, null, 0L, 0L, null));
    }

    public static <T> Response<T> error(kx8 kx8Var, fx8 fx8Var) {
        Objects.requireNonNull(kx8Var, "body == null");
        Objects.requireNonNull(fx8Var, "rawResponse == null");
        if (!fx8Var.s()) {
            return new Response<>(fx8Var, null, kx8Var);
        }
        zg0.p("rawResponse should not be successful response");
        return null;
    }
}
