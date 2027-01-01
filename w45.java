package defpackage;

import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class w45 extends wb3 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4451h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final WritableMap f4452i;

    static {
        d12.d("InteropEvent");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w45(int i2, int i3, String str, WritableMap writableMap) {
        super(i2, i3);
        str.getClass();
        this.f4451h = str;
        this.f4452i = writableMap;
    }

    @Override // defpackage.wb3
    public final WritableMap h() {
        return this.f4452i;
    }

    @Override // defpackage.wb3
    public final String i() {
        return this.f4451h;
    }
}
