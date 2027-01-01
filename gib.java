package defpackage;

import android.graphics.Rect;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.virtual.VirtualViewMode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class gib implements jib {
    public final /* synthetic */ int a;
    public final int b;
    public final int c;
    public final EventDispatcher d;

    public /* synthetic */ gib(int i2, int i3, EventDispatcher eventDispatcher, int i4) {
        this.a = i4;
        this.b = i2;
        this.c = i3;
        this.d = eventDispatcher;
    }

    @Override // defpackage.jib
    public final void a(VirtualViewMode virtualViewMode, Rect rect, Rect rect2, boolean z) {
        int i2 = this.a;
        EventDispatcher eventDispatcher = this.d;
        switch (i2) {
            case 0:
                virtualViewMode.getClass();
                rect.getClass();
                rect2.getClass();
                eventDispatcher.d(new kib(this.c, this.b, virtualViewMode, rect, rect2, z));
                break;
            default:
                virtualViewMode.getClass();
                rect.getClass();
                rect2.getClass();
                eventDispatcher.d(new kib(this.c, this.b, virtualViewMode, rect, rect2, z));
                break;
        }
    }
}
