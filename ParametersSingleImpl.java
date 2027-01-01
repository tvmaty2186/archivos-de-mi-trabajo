package io.ktor.http;

import io.ktor.util.StringValuesSingleImpl;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/http/ParametersSingleImpl;", "Lio/ktor/http/Parameters;", "Lio/ktor/util/StringValuesSingleImpl;", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ParametersSingleImpl extends StringValuesSingleImpl implements Parameters {
    @Override // io.ktor.util.StringValuesSingleImpl
    public final String toString() {
        return "Parameters " + entries();
    }
}
