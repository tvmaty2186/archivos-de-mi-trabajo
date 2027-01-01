package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.lifecycle.Lifecycle$Event;
import defpackage.abb;
import defpackage.bbb;
import defpackage.cr6;
import defpackage.cw1;
import defpackage.ebb;
import defpackage.fbb;
import defpackage.fh4;
import defpackage.fs5;
import defpackage.i59;
import defpackage.lw3;
import defpackage.n59;
import defpackage.o59;
import defpackage.p59;
import defpackage.q59;
import defpackage.qr5;
import defpackage.r59;
import defpackage.u58;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class b0 implements fh4, q59, fbb {
    public final Fragment a;
    public final ebb b;
    public final lw3 c;
    public bbb d;
    public fs5 e = null;
    public o59 f = null;

    public b0(Fragment fragment, ebb ebbVar, lw3 lw3Var) {
        this.a = fragment;
        this.b = ebbVar;
        this.c = lw3Var;
    }

    public final void a(Lifecycle$Event lifecycle$Event) {
        this.e.f(lifecycle$Event);
    }

    public final void b() {
        if (this.e == null) {
            this.e = new fs5(this);
            p59 p59Var = new p59(this, new u58(this, 16));
            this.f = new o59(p59Var);
            p59Var.a();
            this.c.run();
        }
    }

    @Override // defpackage.fh4
    public final cw1 getDefaultViewModelCreationExtras() {
        Application application;
        Fragment fragment = this.a;
        Context applicationContext = fragment.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        cr6 cr6Var = new cr6(0);
        LinkedHashMap linkedHashMap = cr6Var.a;
        if (application != null) {
            linkedHashMap.put(abb.d, application);
        }
        linkedHashMap.put(i59.a, fragment);
        linkedHashMap.put(i59.b, this);
        if (fragment.getArguments() != null) {
            linkedHashMap.put(i59.c, fragment.getArguments());
        }
        return cr6Var;
    }

    @Override // defpackage.fh4
    public final bbb getDefaultViewModelProviderFactory() {
        Application application;
        Fragment fragment = this.a;
        bbb defaultViewModelProviderFactory = fragment.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(fragment.mDefaultFactory)) {
            this.d = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.d == null) {
            Context applicationContext = fragment.requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            this.d = new r59(application, fragment, fragment.getArguments());
        }
        return this.d;
    }

    @Override // defpackage.ds5
    public final qr5 getLifecycle() {
        b();
        return this.e;
    }

    @Override // defpackage.q59
    public final n59 getSavedStateRegistry() {
        b();
        return this.f.b;
    }

    @Override // defpackage.fbb
    public final ebb getViewModelStore() {
        b();
        return this.b;
    }
}
