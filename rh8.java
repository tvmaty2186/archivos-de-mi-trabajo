package defpackage;

import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.drawer.ReactDrawerLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class rh8 implements k13 {
    public final DrawerLayout a;
    public final EventDispatcher b;

    public rh8(ReactDrawerLayout reactDrawerLayout, EventDispatcher eventDispatcher) {
        reactDrawerLayout.getClass();
        this.a = reactDrawerLayout;
        this.b = eventDispatcher;
    }

    @Override // defpackage.k13
    public final void a(View view) {
        view.getClass();
        DrawerLayout drawerLayout = this.a;
        this.b.d(new h13(jr0.y(drawerLayout), drawerLayout.getId(), 1));
    }

    @Override // defpackage.k13
    public final void b(View view) {
        view.getClass();
        DrawerLayout drawerLayout = this.a;
        this.b.d(new h13(jr0.y(drawerLayout), drawerLayout.getId(), 0));
    }

    @Override // defpackage.k13
    public final void c(int i2) {
        DrawerLayout drawerLayout = this.a;
        this.b.d(new o13(jr0.y(drawerLayout), drawerLayout.getId(), i2));
    }

    @Override // defpackage.k13
    public final void d(View view, float f) {
        view.getClass();
        DrawerLayout drawerLayout = this.a;
        this.b.d(new n13(jr0.y(drawerLayout), drawerLayout.getId(), f));
    }
}
