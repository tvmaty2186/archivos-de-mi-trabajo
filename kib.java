package defpackage;

import android.graphics.Rect;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.views.virtual.VirtualViewMode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class kib extends wb3 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final VirtualViewMode f3501h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f3502i;
    public final WritableMap j;
    public final WritableMap k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kib(int i2, int i3, VirtualViewMode virtualViewMode, Rect rect, Rect rect2, boolean z) {
        super(i2, i3);
        virtualViewMode.getClass();
        rect.getClass();
        rect2.getClass();
        this.f3501h = virtualViewMode;
        this.f3502i = z;
        this.j = iw6.d(rect);
        this.k = iw6.d(rect2);
    }

    @Override // defpackage.wb3
    public final boolean d() {
        return this.f3502i;
    }

    @Override // defpackage.wb3
    public final WritableMap h() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("mode", this.f3501h.getValue());
        writableMapCreateMap.putMap("targetRect", this.j);
        writableMapCreateMap.putMap("thresholdRect", this.k);
        return writableMapCreateMap;
    }

    @Override // defpackage.wb3
    public final String i() {
        return "modeChange";
    }
}
