package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class gl8 extends wb3 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f2866h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2867i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gl8(int i2, int i3, String str, int i4) {
        super(i2, i3);
        str.getClass();
        this.f2866h = str;
        this.f2867i = i4;
    }

    @Override // defpackage.wb3
    public final WritableMap h() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("text", this.f2866h);
        writableMapCreateMap.putInt("eventCount", this.f2867i);
        writableMapCreateMap.putInt("target", this.c);
        return writableMapCreateMap;
    }

    @Override // defpackage.wb3
    public final String i() {
        return "topChange";
    }
}
