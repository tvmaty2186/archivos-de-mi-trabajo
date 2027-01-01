package defpackage;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.mbridge.msdk.foundation.entity.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class a34 extends un {
    public long e;
    public double[] f;
    public double g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f22h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f23i;
    public int j;
    public int k;

    @Override // defpackage.un
    public final void a(ReadableMap readableMap) {
        int size;
        readableMap.getClass();
        ReadableArray array = readableMap.getArray(b.JSON_KEY_FRAME_ADS);
        if (array != null && this.f.length != (size = array.size())) {
            double[] dArr = new double[size];
            for (int i2 = 0; i2 < size; i2++) {
                dArr[i2] = array.getDouble(i2);
            }
            this.f = dArr;
        }
        this.g = (readableMap.hasKey("toValue") && readableMap.getType("toValue") == ReadableType.Number) ? readableMap.getDouble("toValue") : 0.0d;
        int i3 = (readableMap.hasKey("iterations") && readableMap.getType("iterations") == ReadableType.Number) ? readableMap.getInt("iterations") : 1;
        this.f23i = i3;
        this.j = 1;
        this.a = i3 == 0;
        this.e = -1L;
    }

    @Override // defpackage.un
    public final void b(long j) {
        double d;
        eza ezaVar = this.b;
        if (ezaVar == null) {
            zg0.p("Animated value should not be null");
            return;
        }
        if (this.e < 0) {
            this.e = j;
            if (this.j == 1) {
                this.f22h = ezaVar.e;
            }
        }
        int iRound = (int) Math.round(((j - this.e) / 1000000) / 16.666666666666668d);
        if (iRound < 0) {
            long j2 = this.e;
            StringBuilder sbR = ij6.r(j, "Calculated frame index should never be lower than 0. Called with frameTimeNanos ", " and mStartFrameTimeNanos ");
            sbR.append(j2);
            String string = sbR.toString();
            if (this.k < 100) {
                xi3.o("ReactNative", string);
                this.k++;
                return;
            }
            return;
        }
        if (this.a) {
            return;
        }
        double[] dArr = this.f;
        if (iRound >= dArr.length - 1) {
            int i2 = this.f23i;
            if (i2 == -1 || this.j < i2) {
                double d2 = this.f22h;
                d = ((this.g - d2) * dArr[dArr.length - 1]) + d2;
                this.e = -1L;
                this.j++;
            } else {
                d = this.g;
                this.a = true;
            }
        } else {
            double d3 = this.f22h;
            d = ((this.g - d3) * dArr[iRound]) + d3;
        }
        ezaVar.e = d;
    }
}
