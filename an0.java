package defpackage;

import coil.decode.ExifOrientationPolicy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class an0 {
    public final ExifOrientationPolicy a;
    public final ab9 b;

    public an0(int i2, ExifOrientationPolicy exifOrientationPolicy) {
        this.a = exifOrientationPolicy;
        int i3 = bb9.a;
        this.b = new ab9(i2);
    }

    public final boolean equals(Object obj) {
        return obj instanceof an0;
    }

    public final int hashCode() {
        return an0.class.hashCode();
    }
}
