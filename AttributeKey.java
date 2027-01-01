package io.ktor.util;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.zg0;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001¨\u0006\u0003"}, d2 = {"Lio/ktor/util/AttributeKey;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "ktor-utils"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AttributeKey<T> {
    public final String a;
    public final TypeInfo b;

    public AttributeKey(String str, TypeInfo typeInfo) {
        this.a = str;
        this.b = typeInfo;
        if (StringsKt.V(str)) {
            zg0.p("Name can't be blank");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AttributeKey)) {
            return false;
        }
        AttributeKey attributeKey = (AttributeKey) obj;
        return this.a.equals(attributeKey.a) && this.b.equals(attributeKey.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "AttributeKey: ".concat(this.a);
    }
}
