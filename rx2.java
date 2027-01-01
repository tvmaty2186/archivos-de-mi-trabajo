package defpackage;

import android.graphics.PointF;
import com.airbnb.lottie.model.DocumentData$Justification;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class rx2 {
    public String a;
    public String b;
    public float c;
    public DocumentData$Justification d;
    public int e;
    public float f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4080h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4081i;
    public float j;
    public boolean k;
    public PointF l;
    public PointF m;

    public final int hashCode() {
        int iOrdinal = ((this.d.ordinal() + (((int) (y02.d(this.a.hashCode() * 31, 31, this.b) + this.c)) * 31)) * 31) + this.e;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.f);
        return (((iOrdinal * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.f4080h;
    }
}
