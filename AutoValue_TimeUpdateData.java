package com.google.ads.interactivemedia.v3.impl.data;

import defpackage.ij6;
import defpackage.j2b;
import defpackage.js1;
import defpackage.qub;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_TimeUpdateData extends TimeUpdateData {
    private final long currentTime;
    private final long duration;
    private final String timeUnit;

    public AutoValue_TimeUpdateData(long j, long j2, String str) {
        this.currentTime = j;
        this.duration = j2;
        if (str != null) {
            this.timeUnit = str;
        } else {
            j2b.o("Null timeUnit");
            throw null;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.TimeUpdateData
    public long currentTime() {
        return this.currentTime;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.TimeUpdateData
    public long duration() {
        return this.duration;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof TimeUpdateData) {
            TimeUpdateData timeUpdateData = (TimeUpdateData) obj;
            if (this.currentTime == timeUpdateData.currentTime() && this.duration == timeUpdateData.duration() && this.timeUnit.equals(timeUpdateData.timeUnit())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j = this.duration;
        long j2 = this.currentTime;
        int i2 = (int) (j ^ (j >>> 32));
        return this.timeUnit.hashCode() ^ ((i2 ^ ((((int) (j2 ^ (j2 >>> 32))) ^ 1000003) * 1000003)) * 1000003);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.TimeUpdateData
    public String timeUnit() {
        return this.timeUnit;
    }

    public String toString() {
        long j = this.currentTime;
        int length = String.valueOf(j).length();
        long j2 = this.duration;
        int length2 = String.valueOf(j2).length();
        String str = this.timeUnit;
        StringBuilder sb = new StringBuilder(js1.c(length, 38, length2, 11, String.valueOf(str).length()) + 1);
        ij6.y(sb, j, "TimeUpdateData{currentTime=", ", duration=");
        qub.w(sb, j2, ", timeUnit=", str);
        sb.append("}");
        return sb.toString();
    }
}
