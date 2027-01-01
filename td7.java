package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class td7 extends wb3 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f4189h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f4190i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ td7(int i2, int i3, int i4, boolean z) {
        super(i2, i3);
        this.f4189h = i4;
        this.f4190i = z;
    }

    @Override // defpackage.wb3
    public short e() {
        switch (this.f4189h) {
            case 0:
                return (short) 0;
            default:
                return super.e();
        }
    }

    @Override // defpackage.wb3
    public final WritableMap h() {
        int i2 = this.f4189h;
        boolean z = this.f4190i;
        switch (i2) {
            case 0:
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putBoolean("isCancelled", z);
                return writableMapCreateMap;
            default:
                WritableMap writableMapCreateMap2 = Arguments.createMap();
                writableMapCreateMap2.putInt("target", this.c);
                writableMapCreateMap2.putBoolean("value", z);
                return writableMapCreateMap2;
        }
    }

    @Override // defpackage.wb3
    public final String i() {
        switch (this.f4189h) {
            case 0:
                return "topAnimationFinish";
            default:
                return "topChange";
        }
    }
}
