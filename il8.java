package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.tapjoy.TJKeyValueStorageKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class il8 extends wb3 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3031h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3032i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public il8(int i2, int i3, String str) {
        super(i2, i3);
        this.f3031h = 1;
        str.getClass();
        this.f3032i = str;
    }

    @Override // defpackage.wb3
    public final boolean a() {
        switch (this.f3031h) {
        }
        return false;
    }

    @Override // defpackage.wb3
    public final WritableMap h() {
        int i2 = this.f3031h;
        String str = this.f3032i;
        switch (i2) {
            case 0:
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putInt("target", this.c);
                writableMapCreateMap.putString("text", str);
                return writableMapCreateMap;
            case 1:
                WritableMap writableMapCreateMap2 = Arguments.createMap();
                writableMapCreateMap2.putString(TJKeyValueStorageKt.KEY, str);
                return writableMapCreateMap2;
            default:
                WritableMap writableMapCreateMap3 = Arguments.createMap();
                writableMapCreateMap3.putInt("target", this.c);
                writableMapCreateMap3.putString("text", str);
                return writableMapCreateMap3;
        }
    }

    @Override // defpackage.wb3
    public final String i() {
        switch (this.f3031h) {
            case 0:
                return "topEndEditing";
            case 1:
                return "topKeyPress";
            default:
                return "topSubmitEditing";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ il8(int i2, int i3, String str, int i4) {
        super(i2, i3);
        this.f3031h = i4;
        this.f3032i = str;
    }
}
