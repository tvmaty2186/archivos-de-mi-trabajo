package com.google.ads.interactivemedia.v3.impl.data;

import defpackage.j2b;
import defpackage.v10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_MarketAppInfo extends MarketAppInfo {
    private final int appVersion;
    private final String packageName;

    public AutoValue_MarketAppInfo(int i2, String str) {
        this.appVersion = i2;
        if (str != null) {
            this.packageName = str;
        } else {
            j2b.o("Null packageName");
            throw null;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.MarketAppInfo
    public int appVersion() {
        return this.appVersion;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof MarketAppInfo) {
            MarketAppInfo marketAppInfo = (MarketAppInfo) obj;
            if (this.appVersion == marketAppInfo.appVersion() && this.packageName.equals(marketAppInfo.packageName())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i2 = this.appVersion;
        return this.packageName.hashCode() ^ ((i2 ^ 1000003) * 1000003);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.MarketAppInfo
    public String packageName() {
        return this.packageName;
    }

    public String toString() {
        int i2 = this.appVersion;
        int length = String.valueOf(i2).length();
        String str = this.packageName;
        StringBuilder sb = new StringBuilder(length + 39 + String.valueOf(str).length() + 1);
        v10.r(i2, "MarketAppInfo{appVersion=", ", packageName=", str, sb);
        sb.append("}");
        return sb.toString();
    }
}
