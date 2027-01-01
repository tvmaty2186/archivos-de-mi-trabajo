package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class sd7 extends wb3 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f4120h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f4121i;

    public sd7(int i2, int i3, Throwable th) {
        super(i2, i3);
        this.f4121i = th;
    }

    @Override // defpackage.wb3
    public short e() {
        switch (this.f4120h) {
            case 0:
                return (short) 0;
            default:
                return super.e();
        }
    }

    @Override // defpackage.wb3
    public final WritableMap h() {
        int i2 = this.f4120h;
        Object obj = this.f4121i;
        switch (i2) {
            case 0:
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putString("error", ((Throwable) obj).getMessage());
                return writableMapCreateMap;
            default:
                return (WritableMap) obj;
        }
    }

    @Override // defpackage.wb3
    public final String i() {
        switch (this.f4120h) {
            case 0:
                return "topAnimationFailure";
            default:
                return "topAccessibilityAction";
        }
    }

    public sd7(WritableMap writableMap, int i2, int i3) {
        super(i2, i3);
        this.f4121i = writableMap;
    }
}
