package io.adjoe.johttp;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class v extends Lambda implements Function2 {
    public static final v a = new v();

    public v() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int code;
        ((Number) obj).intValue();
        HttpError httpError = (HttpError) obj2;
        httpError.getClass();
        boolean z = true;
        if (!(httpError instanceof HttpError.Timeout ? true : httpError instanceof HttpError.Network ? true : httpError instanceof HttpError.Unknown) && (!(httpError instanceof HttpError.Http) || 500 > (code = ((HttpError.Http) httpError).getCode()) || code >= 600)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
