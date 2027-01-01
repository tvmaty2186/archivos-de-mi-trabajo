package defpackage;

import android.graphics.PathMeasure;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class dm implements cm7 {
    public final PathMeasure a;

    public dm(PathMeasure pathMeasure) {
        this.a = pathMeasure;
    }

    public final boolean a(float f, float f2, cm cmVar) {
        cmVar.getClass();
        return this.a.getSegment(f, f2, cmVar.a, true);
    }
}
