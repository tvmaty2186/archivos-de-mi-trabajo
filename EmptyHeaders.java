package io.ktor.http;

import defpackage.ya;
import io.ktor.util.StringValues;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/http/EmptyHeaders;", "Lio/ktor/http/Headers;", "<init>", "()V", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class EmptyHeaders implements Headers {
    public static final EmptyHeaders c = new EmptyHeaders();

    private EmptyHeaders() {
    }

    @Override // io.ktor.util.StringValues
    public final List a(String str) {
        str.getClass();
        return null;
    }

    @Override // io.ktor.util.StringValues
    /* JADX INFO: renamed from: b */
    public final boolean getC() {
        return true;
    }

    @Override // io.ktor.util.StringValues
    public final void c(Function2 function2) {
        StringValues.DefaultImpls.a(this, (ya) function2);
    }

    @Override // io.ktor.util.StringValues
    public final Set entries() {
        return EmptySet.INSTANCE;
    }

    @Override // io.ktor.util.StringValues
    public final String get(String str) {
        str.getClass();
        return null;
    }

    @Override // io.ktor.util.StringValues
    public final Set names() {
        return EmptySet.INSTANCE;
    }

    public final String toString() {
        return "Headers " + EmptySet.INSTANCE;
    }
}
