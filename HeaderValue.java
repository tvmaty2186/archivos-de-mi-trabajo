package io.ktor.http;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.jl5;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/HeaderValue;", "", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class HeaderValue {
    public final String a;
    public final List b;
    public final double c;

    public HeaderValue(String str, List list) {
        Double d;
        Object next;
        String str2;
        Double dH;
        str.getClass();
        list.getClass();
        this.a = str;
        this.b = list;
        Iterator it = list.iterator();
        do {
            d = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.b(((HeaderValueParam) next).a, CampaignEx.JSON_KEY_AD_Q));
        HeaderValueParam headerValueParam = (HeaderValueParam) next;
        double dDoubleValue = 1.0d;
        if (headerValueParam != null && (str2 = headerValueParam.b) != null && (dH = c.h(str2)) != null) {
            double dDoubleValue2 = dH.doubleValue();
            if (0.0d <= dDoubleValue2 && dDoubleValue2 <= 1.0d) {
                d = dH;
            }
            if (d != null) {
                dDoubleValue = d.doubleValue();
            }
        }
        this.c = dDoubleValue;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeaderValue)) {
            return false;
        }
        HeaderValue headerValue = (HeaderValue) obj;
        return Intrinsics.b(this.a, headerValue.a) && Intrinsics.b(this.b, headerValue.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HeaderValue(value=");
        sb.append(this.a);
        sb.append(", params=");
        return jl5.k(sb, this.b, ')');
    }

    public HeaderValue(String str) {
        this(str, EmptyList.INSTANCE);
    }
}
