package defpackage;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class qd implements ku0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a23 f3953i = new a23(26);
    public final long a;
    public final int b;
    public final int c;
    public final Uri[] d;
    public final int[] e;
    public final long[] f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f3954h;

    public qd(long j, int i2, int i3, int[] iArr, Uri[] uriArr, long[] jArr, long j2, boolean z) {
        jna.d(iArr.length == uriArr.length);
        this.a = j;
        this.b = i2;
        this.c = i3;
        this.e = iArr;
        this.d = uriArr;
        this.f = jArr;
        this.g = j2;
        this.f3954h = z;
    }

    public final int a(int i2) {
        int i3;
        int i4 = i2 + 1;
        while (true) {
            int[] iArr = this.e;
            if (i4 >= iArr.length || this.f3954h || (i3 = iArr[i4]) == 0 || i3 == 1) {
                break;
            }
            i4++;
        }
        return i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && qd.class == obj.getClass()) {
            qd qdVar = (qd) obj;
            if (this.a == qdVar.a && this.b == qdVar.b && this.c == qdVar.c && Arrays.equals(this.d, qdVar.d) && Arrays.equals(this.e, qdVar.e) && Arrays.equals(this.f, qdVar.f) && this.g == qdVar.g && this.f3954h == qdVar.f3954h) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = ((this.b * 31) + this.c) * 31;
        long j = this.a;
        int iHashCode = (Arrays.hashCode(this.f) + ((Arrays.hashCode(this.e) + ((((i2 + ((int) (j ^ (j >>> 32)))) * 31) + Arrays.hashCode(this.d)) * 31)) * 31)) * 31;
        long j2 = this.g;
        return ((iHashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.f3954h ? 1 : 0);
    }
}
