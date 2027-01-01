package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class rs4 extends wb3 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4069h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f4070i;
    public final String j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;

    public rs4(int i2, int i3, int i4, String str, String str2, int i5, int i6, int i7, int i8) {
        super(i2, i3);
        this.f4069h = i4;
        this.f4070i = str;
        this.j = str2;
        this.k = i5;
        this.l = i6;
        this.m = i7;
        this.n = i8;
    }

    @Override // defpackage.wb3
    public final short e() {
        return (short) this.f4069h;
    }

    @Override // defpackage.wb3
    public final WritableMap h() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        int i2 = this.f4069h;
        if (i2 == 1) {
            writableMapCreateMap.putString("error", this.f4070i);
            return writableMapCreateMap;
        }
        if (i2 == 2) {
            WritableMap writableMapCreateMap2 = Arguments.createMap();
            writableMapCreateMap2.putString("uri", this.j);
            writableMapCreateMap2.putDouble(TJAdUnitConstants.String.WIDTH, this.k);
            writableMapCreateMap2.putDouble(TJAdUnitConstants.String.HEIGHT, this.l);
            writableMapCreateMap.putMap("source", writableMapCreateMap2);
            return writableMapCreateMap;
        }
        if (i2 != 5) {
            return writableMapCreateMap;
        }
        int i3 = this.m;
        writableMapCreateMap.putInt("loaded", i3);
        int i4 = this.n;
        writableMapCreateMap.putInt("total", i4);
        writableMapCreateMap.putDouble("progress", ((double) i3) / ((double) i4));
        return writableMapCreateMap;
    }

    @Override // defpackage.wb3
    public final String i() {
        return mq5.t(this.f4069h);
    }

    public /* synthetic */ rs4(int i2, int i3, int i4) {
        this(i2, i3, i4, null, null, 0, 0, 0, 0);
    }
}
