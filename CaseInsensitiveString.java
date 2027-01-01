package io.ktor.util;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/util/CaseInsensitiveString;", "", "ktor-utils"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CaseInsensitiveString {
    public final String a;
    public final int b;

    public CaseInsensitiveString(String str) {
        str.getClass();
        this.a = str;
        int length = str.length();
        int lowerCase = 0;
        for (int i2 = 0; i2 < length; i2++) {
            lowerCase = (lowerCase * 31) + Character.toLowerCase(str.charAt(i2));
        }
        this.b = lowerCase;
    }

    public final boolean equals(Object obj) {
        String str;
        CaseInsensitiveString caseInsensitiveString = obj instanceof CaseInsensitiveString ? (CaseInsensitiveString) obj : null;
        return (caseInsensitiveString == null || (str = caseInsensitiveString.a) == null || !str.equalsIgnoreCase(this.a)) ? false : true;
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public final int getB() {
        return this.b;
    }

    /* JADX INFO: renamed from: toString, reason: from getter */
    public final String getA() {
        return this.a;
    }
}
