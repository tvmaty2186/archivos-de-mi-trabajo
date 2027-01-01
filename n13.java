package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class n13 extends wb3 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f3691h;

    public n13(int i2, int i3, float f) {
        super(i2, i3);
        this.f3691h = f;
    }

    @Override // defpackage.wb3
    public final WritableMap h() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("offset", this.f3691h);
        return writableMapCreateMap;
    }

    @Override // defpackage.wb3
    public final String i() {
        return "topDrawerSlide";
    }
}
