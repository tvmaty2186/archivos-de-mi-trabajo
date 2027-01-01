package com.google.ads.interactivemedia.v3.impl.data;

import defpackage.do3;
import defpackage.dv9;
import defpackage.j2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_NetworkResponseData extends NetworkResponseData {
    private final String content;
    private final String contentType;
    private final int errorCode;
    private final String id;

    public AutoValue_NetworkResponseData(String str, String str2, String str3, int i2) {
        if (str == null) {
            j2b.o("Null id");
            throw null;
        }
        this.id = str;
        if (str2 == null) {
            j2b.o("Null content");
            throw null;
        }
        this.content = str2;
        if (str3 == null) {
            j2b.o("Null contentType");
            throw null;
        }
        this.contentType = str3;
        this.errorCode = i2;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.NetworkResponseData
    public String content() {
        return this.content;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.NetworkResponseData
    public String contentType() {
        return this.contentType;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof NetworkResponseData) {
            NetworkResponseData networkResponseData = (NetworkResponseData) obj;
            if (this.id.equals(networkResponseData.id()) && this.content.equals(networkResponseData.content()) && this.contentType.equals(networkResponseData.contentType()) && this.errorCode == networkResponseData.errorCode()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.NetworkResponseData
    public int errorCode() {
        return this.errorCode;
    }

    public int hashCode() {
        return this.errorCode ^ ((((((this.id.hashCode() ^ 1000003) * 1000003) ^ this.content.hashCode()) * 1000003) ^ this.contentType.hashCode()) * 1000003);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.NetworkResponseData
    public String id() {
        return this.id;
    }

    public String toString() {
        String str = this.id;
        int length = String.valueOf(str).length();
        String str2 = this.content;
        int length2 = String.valueOf(str2).length();
        String str3 = this.contentType;
        int length3 = String.valueOf(str3).length();
        int i2 = this.errorCode;
        StringBuilder sb = new StringBuilder(length + 33 + length2 + 14 + length3 + 12 + String.valueOf(i2).length() + 1);
        dv9.x(sb, "NetworkResponseData{id=", str, ", content=", str2);
        do3.p(i2, ", contentType=", str3, ", errorCode=", sb);
        sb.append("}");
        return sb.toString();
    }
}
