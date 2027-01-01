package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class o13 extends wb3 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3773h;

    public o13(int i2, int i3, int i4) {
        super(i2, i3);
        this.f3773h = i4;
    }

    @Override // defpackage.wb3
    public final WritableMap h() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("drawerState", this.f3773h);
        return writableMapCreateMap;
    }

    @Override // defpackage.wb3
    public final String i() {
        return "topDrawerStateChanged";
    }
}
