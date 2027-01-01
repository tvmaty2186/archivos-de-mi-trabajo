package defpackage;

import android.content.Context;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.b;
import androidx.appcompat.widget.j;
import androidx.appcompat.widget.l;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class dfa extends f5 {
    public final l a;
    public final Window.Callback b;
    public final fo4 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final ArrayList g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final cfa f2621h = new cfa(this, 0);

    public dfa(Toolbar toolbar, CharSequence charSequence, yt ytVar) {
        iy4 iy4Var = new iy4(this);
        l lVar = new l(toolbar, false);
        this.a = lVar;
        ytVar.getClass();
        this.b = ytVar;
        lVar.k = ytVar;
        toolbar.setOnMenuItemClickListener(iy4Var);
        boolean z = lVar.g;
        if (!z) {
            lVar.f105h = charSequence;
            if ((lVar.b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (z) {
                    d7b.p(toolbar.getRootView(), charSequence);
                }
            }
        }
        this.c = new fo4(this);
    }

    @Override // defpackage.f5
    public final boolean a() {
        b bVar;
        ActionMenuView actionMenuView = this.a.a.a;
        return (actionMenuView == null || (bVar = actionMenuView.t) == null || !bVar.h()) ? false : true;
    }

    @Override // defpackage.f5
    public final boolean b() {
        qh6 qh6Var;
        j jVar = this.a.a.M;
        if (jVar == null || (qh6Var = jVar.b) == null) {
            return false;
        }
        if (jVar == null) {
            qh6Var = null;
        }
        if (qh6Var == null) {
            return true;
        }
        qh6Var.collapseActionView();
        return true;
    }

    @Override // defpackage.f5
    public final void c(boolean z) {
        if (z == this.f) {
            return;
        }
        this.f = z;
        ArrayList arrayList = this.g;
        if (arrayList.size() > 0) {
            throw dv9.d(0, arrayList);
        }
    }

    @Override // defpackage.f5
    public final int d() {
        return this.a.b;
    }

    @Override // defpackage.f5
    public final Context e() {
        return this.a.a.getContext();
    }

    @Override // defpackage.f5
    public final boolean f() {
        l lVar = this.a;
        Toolbar toolbar = lVar.a;
        cfa cfaVar = this.f2621h;
        toolbar.removeCallbacks(cfaVar);
        Toolbar toolbar2 = lVar.a;
        WeakHashMap weakHashMap = d7b.a;
        toolbar2.postOnAnimation(cfaVar);
        return true;
    }

    @Override // defpackage.f5
    public final void h() {
        this.a.a.removeCallbacks(this.f2621h);
    }

    @Override // defpackage.f5
    public final boolean i(int i2, KeyEvent keyEvent) {
        Menu menuP = p();
        if (menuP == null) {
            return false;
        }
        menuP.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return menuP.performShortcut(i2, keyEvent, 0);
    }

    @Override // defpackage.f5
    public final boolean j(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            k();
        }
        return true;
    }

    @Override // defpackage.f5
    public final boolean k() {
        return this.a.a.v();
    }

    @Override // defpackage.f5
    public final void n(CharSequence charSequence) {
        l lVar = this.a;
        if (lVar.g) {
            return;
        }
        Toolbar toolbar = lVar.a;
        lVar.f105h = charSequence;
        if ((lVar.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (lVar.g) {
                d7b.p(toolbar.getRootView(), charSequence);
            }
        }
    }

    public final Menu p() {
        boolean z = this.e;
        l lVar = this.a;
        if (!z) {
            eg0 eg0Var = new eg0((Object) this, (byte) 0);
            gb6 gb6Var = new gb6(this);
            Toolbar toolbar = lVar.a;
            toolbar.N = eg0Var;
            toolbar.O = gb6Var;
            ActionMenuView actionMenuView = toolbar.a;
            if (actionMenuView != null) {
                actionMenuView.u = eg0Var;
                actionMenuView.v = gb6Var;
            }
            this.e = true;
        }
        return lVar.a.getMenu();
    }

    @Override // defpackage.f5
    public final void g() {
    }

    @Override // defpackage.f5
    public final void l(boolean z) {
    }

    @Override // defpackage.f5
    public final void m(boolean z) {
    }
}
