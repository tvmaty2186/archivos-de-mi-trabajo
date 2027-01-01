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
public final class xt9 extends x5 implements fh6 {
    public final Context c;
    public final ActionBarContextView d;
    public final pz e;
    public WeakReference f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final hh6 f4591h;

    public xt9(Context context, ActionBarContextView actionBarContextView, pz pzVar) {
        this.c = context;
        this.d = actionBarContextView;
        this.e = pzVar;
        hh6 hh6Var = new hh6(actionBarContextView.getContext());
        hh6Var.l = 1;
        this.f4591h = hh6Var;
        hh6Var.e = this;
    }

    @Override // defpackage.x5
    public final void a() {
        if (this.g) {
            return;
        }
        this.g = true;
        this.e.f(this);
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
        return this.f4591h;
    }

    @Override // defpackage.x5
    public final MenuInflater d() {
        return new q2a(this.d.getContext());
    }

    @Override // defpackage.x5
    public final CharSequence e() {
        return this.d.getSubtitle();
    }

    @Override // defpackage.x5
    public final CharSequence f() {
        return this.d.getTitle();
    }

    @Override // defpackage.x5
    public final void g() {
        this.e.p(this, this.f4591h);
    }

    @Override // defpackage.x5
    public final boolean h() {
        return this.d.s;
    }

    @Override // defpackage.x5
    public final void i(View view) {
        this.d.setCustomView(view);
        this.f = view != null ? new WeakReference(view) : null;
    }

    @Override // defpackage.x5
    public final void j(int i2) {
        k(this.c.getString(i2));
    }

    @Override // defpackage.x5
    public final void k(CharSequence charSequence) {
        this.d.setSubtitle(charSequence);
    }

    @Override // defpackage.x5
    public final void l(int i2) {
        m(this.c.getString(i2));
    }

    @Override // defpackage.x5
    public final void m(CharSequence charSequence) {
        this.d.setTitle(charSequence);
    }

    @Override // defpackage.x5
    public final void n(boolean z) {
        this.b = z;
        this.d.setTitleOptional(z);
    }

    @Override // defpackage.fh6
    public final void v(hh6 hh6Var) {
        g();
        b bVar = this.d.d;
        if (bVar != null) {
            bVar.n();
        }
    }

    @Override // defpackage.fh6
    public final boolean w(hh6 hh6Var, MenuItem menuItem) {
        return ((w5) this.e.a).e(this, menuItem);
    }
}
