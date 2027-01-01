package com.google.ads.interactivemedia.v3.impl.data;

import defpackage.j2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_VolumeUpdateData extends VolumeUpdateData {
    private final float volume;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder extends VolumeUpdateData.Builder {
        private byte set$0;
        private float volume;

        @Override // com.google.ads.interactivemedia.v3.impl.data.VolumeUpdateData.Builder
        public VolumeUpdateData build() {
            if (this.set$0 == 1) {
                return new AutoValue_VolumeUpdateData(this.volume, null);
            }
            j2b.h("Missing required properties: volume");
            return null;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.VolumeUpdateData.Builder
        public VolumeUpdateData.Builder volume(float f) {
            this.volume = f;
            this.set$0 = (byte) (this.set$0 | 1);
            return this;
        }
    }

    private AutoValue_VolumeUpdateData(float f) {
        this.volume = f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof VolumeUpdateData) && Float.floatToIntBits(this.volume) == Float.floatToIntBits(((VolumeUpdateData) obj).volume());
    }

    public int hashCode() {
        return Float.floatToIntBits(this.volume) ^ 1000003;
    }

    public String toString() {
        float f = this.volume;
        StringBuilder sb = new StringBuilder(String.valueOf(f).length() + 25);
        sb.append("VolumeUpdateData{volume=");
        sb.append(f);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.VolumeUpdateData
    public float volume() {
        return this.volume;
    }

    public /* synthetic */ AutoValue_VolumeUpdateData(float f, byte[] bArr) {
        this(f);
    }
}
