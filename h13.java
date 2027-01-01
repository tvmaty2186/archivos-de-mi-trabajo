package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class h13 extends wb3 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f2903h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h13(int i2, int i3, int i4) {
        super(i2, i3);
        this.f2903h = i4;
    }

    @Override // defpackage.wb3
    public boolean a() {
        switch (this.f2903h) {
            case 2:
                return false;
            case 7:
                return false;
            default:
                return super.a();
        }
    }

    @Override // defpackage.wb3
    public final WritableMap h() {
        switch (this.f2903h) {
            case 0:
                return Arguments.createMap();
            case 1:
                return Arguments.createMap();
            case 2:
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putInt("target", this.c);
                return writableMapCreateMap;
            case 3:
                return Arguments.createMap();
            case 4:
                return Arguments.createMap();
            case 5:
                return Arguments.createMap();
            case 6:
                return Arguments.createMap();
            default:
                return Arguments.createMap();
        }
    }

    @Override // defpackage.wb3
    public final String i() {
        switch (this.f2903h) {
            case 0:
                return "topDrawerClose";
            case 1:
                return "topDrawerOpen";
            case 2:
                return "topFocus";
            case 3:
                return "topAnimationLoaded";
            case 4:
                return "topRefresh";
            case 5:
                return "topRequestClose";
            case 6:
                return "topShow";
            default:
                return "topClick";
        }
    }
}
