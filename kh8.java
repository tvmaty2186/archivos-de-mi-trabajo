package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;
import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class kh8 extends wb3 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f3491h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f3492i;

    public kh8(float f, int i2, float f2, int i3) {
        super(i2, i3);
        this.f3491h = f;
        this.f3492i = f2;
    }

    @Override // defpackage.wb3
    public final WritableMap h() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
        readableMapBuilder.put(TJAdUnitConstants.String.WIDTH, this.f3491h);
        readableMapBuilder.put(TJAdUnitConstants.String.HEIGHT, this.f3492i);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putMap("contentSize", writableMapCreateMap);
        writableMapCreateMap2.putInt("target", this.c);
        return writableMapCreateMap2;
    }

    @Override // defpackage.wb3
    public final String i() {
        return "topContentSizeChange";
    }
}
