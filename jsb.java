package defpackage;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.b;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class jsb extends x5 implements fh6 {
    public final Context c;
    public final hh6 d;
    public pz e;
    public WeakReference f;
    public final /* synthetic */ ksb g;

    public jsb(ksb ksbVar, Context context, pz pzVar) {
        this.g = ksbVar;
        this.c = context;
        this.e = pzVar;
        hh6 hh6Var = new hh6(context);
        hh6Var.l = 1;
        this.d = hh6Var;
        hh6Var.e = this;
    }

    @Override // defpackage.x5
    public final void a() {
        ksb ksbVar = this.g;
        if (ksbVar.j != this) {
            return;
        }
        if (ksbVar.q) {
            ksbVar.k = this;
            ksbVar.l = this.e;
        } else {
            this.e.f(this);
        }
        this.e = null;
        ksbVar.p(false);
        ActionBarContextView actionBarContextView = ksbVar.g;
        if (actionBarContextView.k == null) {
            actionBarContextView.e();
        }
        ksbVar.d.setHideOnContentScrollEnabled(ksbVar.v);
        ksbVar.j = null;
    }

    @Override // defpackage.x5
    public final View b() {
        WeakReference weakReference = this.f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // defpackage.x5
    public final hh6 c() {
        return this.d;
    }

    @Override // defpackage.x5
    public final MenuInflater d() {
        return new q2a(this.c);
    }

    @Override // defpackage.x5
    public final CharSequence e() {
        return this.g.g.getSubtitle();
    }

    @Override // defpackage.x5
    public final CharSequence f() {
        return this.g.g.getTitle();
    }

    @Override // defpackage.x5
    public final void g() {
        if (this.g.j != this) {
            return;
        }
        hh6 hh6Var = this.d;
        hh6Var.B();
        try {
            this.e.p(this, hh6Var);
        } finally {
            hh6Var.A();
        }
    }

    @Override // defpackage.x5
    public final boolean h() {
        return this.g.g.s;
    }

    @Override // defpackage.x5
    public final void i(View view) {
        this.g.g.setCustomView(view);
        this.f = new WeakReference(view);
    }

    @Override // defpackage.x5
    public final void j(int i2) {
        k(this.g.a.getResources().getString(i2));
    }

    @Override // defpackage.x5
    public final void k(CharSequence charSequence) {
        this.g.g.setSubtitle(charSequence);
    }

    @Override // defpackage.x5
    public final void l(int i2) {
        m(this.g.a.getResources().getString(i2));
    }

    @Override // defpackage.x5
    public final void m(CharSequence charSequence) {
        this.g.g.setTitle(charSequence);
    }

    @Override // defpackage.x5
    public final void n(boolean z) {
        this.b = z;
        this.g.g.setTitleOptional(z);
    }

    @Override // defpackage.fh6
    public final void v(hh6 hh6Var) {
        if (this.e == null) {
            return;
        }
        g();
        b bVar = this.g.g.d;
        if (bVar != null) {
            bVar.n();
        }
    }

    @Override // defpackage.fh6
    public final boolean w(hh6 hh6Var, MenuItem menuItem) {
        pz pzVar = this.e;
        if (pzVar != null) {
            return ((w5) pzVar.a).e(this, menuItem);
        }
        return false;
    }
}
