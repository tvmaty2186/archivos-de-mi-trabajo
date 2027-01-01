package com.google.ads.interactivemedia.v3.impl.data;

import defpackage.j2b;
import defpackage.js1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_PauseAdHideData extends PauseAdHideData {
    private final double fadeDuration;
    private final String pauseAdId;

    public AutoValue_PauseAdHideData(String str, double d) {
        if (str == null) {
            j2b.o("Null pauseAdId");
            throw null;
        }
        this.pauseAdId = str;
        this.fadeDuration = d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof PauseAdHideData) {
            PauseAdHideData pauseAdHideData = (PauseAdHideData) obj;
            if (this.pauseAdId.equals(pauseAdHideData.pauseAdId()) && Double.doubleToLongBits(this.fadeDuration) == Double.doubleToLongBits(pauseAdHideData.fadeDuration())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.PauseAdHideData
    public double fadeDuration() {
        return this.fadeDuration;
    }

    public int hashCode() {
        int iHashCode = this.pauseAdId.hashCode() ^ 1000003;
        return ((int) ((Double.doubleToLongBits(this.fadeDuration) >>> 32) ^ Double.doubleToLongBits(this.fadeDuration))) ^ (iHashCode * 1000003);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.PauseAdHideData
    public String pauseAdId() {
        return this.pauseAdId;
    }

    public String toString() {
        String str = this.pauseAdId;
        int length = String.valueOf(str).length();
        double d = this.fadeDuration;
        StringBuilder sb = new StringBuilder(length + 41 + String.valueOf(d).length() + 1);
        js1.s(sb, "PauseAdHideData{pauseAdId=", str, ", fadeDuration=");
        sb.append(d);
        sb.append("}");
        return sb.toString();
    }
}
