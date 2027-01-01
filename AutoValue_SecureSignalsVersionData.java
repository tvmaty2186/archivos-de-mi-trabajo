package com.google.ads.interactivemedia.v3.impl.data;

import defpackage.js1;
import defpackage.v10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_SecureSignalsVersionData extends SecureSignalsVersionData {
    private final int major;
    private final int micro;
    private final int minor;

    public AutoValue_SecureSignalsVersionData(int i2, int i3, int i4) {
        this.major = i2;
        this.minor = i3;
        this.micro = i4;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SecureSignalsVersionData) {
            SecureSignalsVersionData secureSignalsVersionData = (SecureSignalsVersionData) obj;
            if (this.major == secureSignalsVersionData.major() && this.minor == secureSignalsVersionData.minor() && this.micro == secureSignalsVersionData.micro()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.micro ^ ((((this.major ^ 1000003) * 1000003) ^ this.minor) * 1000003);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.SecureSignalsVersionData
    public int major() {
        return this.major;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.SecureSignalsVersionData
    public int micro() {
        return this.micro;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.SecureSignalsVersionData
    public int minor() {
        return this.minor;
    }

    public String toString() {
        int i2 = this.major;
        int length = String.valueOf(i2).length();
        int i3 = this.minor;
        int length2 = String.valueOf(i3).length();
        int i4 = this.micro;
        StringBuilder sb = new StringBuilder(js1.c(length, 39, length2, 8, String.valueOf(i4).length()) + 1);
        v10.p(i2, i3, "SecureSignalsVersionData{major=", ", minor=", sb);
        return v10.i(sb, ", micro=", i4, "}");
    }
}
