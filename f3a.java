package defpackage;

import android.view.View;
import com.facebook.react.fabric.events.EventEmitterWrapper;
import com.facebook.react.uimanager.ViewManager;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class f3a {
    public View a;
    public final int b;
    public final boolean c;
    public ViewManager d;
    public bl8 e;
    public pv9 f;
    public EventEmitterWrapper g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public LinkedList f2734h;

    public f3a(int i2, View view, ViewManager viewManager, boolean z) {
        this.e = null;
        this.f = null;
        this.g = null;
        this.f2734h = null;
        this.b = i2;
        this.a = view;
        this.c = z;
        this.d = viewManager;
    }

    public final String toString() {
        return "ViewState [" + this.b + "] - isRoot: " + this.c + " - props: " + this.e + " - viewManager: " + this.d + " - isLayoutOnly: " + (this.d == null);
    }

    public f3a(int i2) {
        this(i2, null, null, false);
    }
}
