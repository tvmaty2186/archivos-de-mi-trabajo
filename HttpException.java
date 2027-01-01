package coil.network;

import defpackage.fx8;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcoil/network/HttpException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Lfx8;", "response", "<init>", "(Lfx8;)V", "Lfx8;", "getResponse", "()Lfx8;", "coil-base_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HttpException extends RuntimeException {

    @NotNull
    private final fx8 response;

    public HttpException(@NotNull fx8 fx8Var) {
        super("HTTP " + fx8Var.d + ": " + fx8Var.c);
        this.response = fx8Var;
    }

    @NotNull
    public final fx8 getResponse() {
        return this.response;
    }
}
