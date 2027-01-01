package com.google.ads.interactivemedia.v3.impl.data;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_CustomUiOptionsData extends CustomUiOptionsData {
    private final boolean aboutThisAdSupport;
    private final boolean skippableSupport;

    public AutoValue_CustomUiOptionsData(boolean z, boolean z2) {
        this.skippableSupport = z;
        this.aboutThisAdSupport = z2;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.CustomUiOptionsData
    public boolean aboutThisAdSupport() {
        return this.aboutThisAdSupport;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CustomUiOptionsData) {
            CustomUiOptionsData customUiOptionsData = (CustomUiOptionsData) obj;
            if (this.skippableSupport == customUiOptionsData.skippableSupport() && this.aboutThisAdSupport == customUiOptionsData.aboutThisAdSupport()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((true != this.skippableSupport ? 1237 : 1231) ^ 1000003) * 1000003) ^ (true != this.aboutThisAdSupport ? 1237 : 1231);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.CustomUiOptionsData
    public boolean skippableSupport() {
        return this.skippableSupport;
    }

    public String toString() {
        boolean z = this.skippableSupport;
        int length = String.valueOf(z).length();
        boolean z2 = this.aboutThisAdSupport;
        StringBuilder sb = new StringBuilder(length + 58 + String.valueOf(z2).length() + 1);
        sb.append("CustomUiOptionsData{skippableSupport=");
        sb.append(z);
        sb.append(", aboutThisAdSupport=");
        sb.append(z2);
        sb.append("}");
        return sb.toString();
    }
}
