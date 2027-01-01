package io.ktor.client.request.forms;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001¨\u0006\u0003"}, d2 = {"Lio/ktor/client/request/forms/FormPart;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FormPart<T> {
    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof FormPart);
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        return "FormPart(key=null, value=null, headers=null)";
    }
}
