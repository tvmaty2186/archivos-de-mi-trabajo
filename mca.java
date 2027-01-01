package defpackage;

import com.bumptech.glide.request.RequestCoordinator$RequestState;
import com.bumptech.glide.request.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class mca implements yu8, nu8 {
    public final yu8 a;
    public final Object b;
    public volatile a c;
    public volatile nu8 d;
    public RequestCoordinator$RequestState e;
    public RequestCoordinator$RequestState f;
    public boolean g;

    public mca(Object obj, yu8 yu8Var) {
        RequestCoordinator$RequestState requestCoordinator$RequestState = RequestCoordinator$RequestState.CLEARED;
        this.e = requestCoordinator$RequestState;
        this.f = requestCoordinator$RequestState;
        this.b = obj;
        this.a = yu8Var;
    }

    @Override // defpackage.yu8, defpackage.nu8
    public final boolean a() {
        boolean z;
        synchronized (this.b) {
            try {
                z = this.d.a() || this.c.a();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.yu8
    public final boolean b(nu8 nu8Var) {
        boolean z;
        synchronized (this.b) {
            try {
                yu8 yu8Var = this.a;
                z = (yu8Var == null || yu8Var.b(this)) && nu8Var.equals(this.c) && this.e != RequestCoordinator$RequestState.PAUSED;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.nu8
    public final boolean c(nu8 nu8Var) {
        if (!(nu8Var instanceof mca)) {
            return false;
        }
        mca mcaVar = (mca) nu8Var;
        if (this.c == null) {
            if (mcaVar.c != null) {
                return false;
            }
        } else if (!this.c.c(mcaVar.c)) {
            return false;
        }
        if (this.d == null) {
            return mcaVar.d == null;
        }
        return this.d.c(mcaVar.d);
    }

    @Override // defpackage.nu8
    public final void clear() {
        synchronized (this.b) {
            this.g = false;
            RequestCoordinator$RequestState requestCoordinator$RequestState = RequestCoordinator$RequestState.CLEARED;
            this.e = requestCoordinator$RequestState;
            this.f = requestCoordinator$RequestState;
            this.d.clear();
            this.c.clear();
        }
    }

    @Override // defpackage.nu8
    public final boolean d() {
        boolean z;
        synchronized (this.b) {
            z = this.e == RequestCoordinator$RequestState.CLEARED;
        }
        return z;
    }

    @Override // defpackage.nu8
    public final boolean e() {
        boolean z;
        synchronized (this.b) {
            z = this.e == RequestCoordinator$RequestState.SUCCESS;
        }
        return z;
    }

    @Override // defpackage.yu8
    public final boolean f(nu8 nu8Var) {
        boolean z;
        synchronized (this.b) {
            try {
                yu8 yu8Var = this.a;
                z = (yu8Var == null || yu8Var.f(this)) && nu8Var.equals(this.c) && !a();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.yu8
    public final void g(nu8 nu8Var) {
        synchronized (this.b) {
            try {
                if (nu8Var.equals(this.d)) {
                    this.f = RequestCoordinator$RequestState.SUCCESS;
                    return;
                }
                this.e = RequestCoordinator$RequestState.SUCCESS;
                yu8 yu8Var = this.a;
                if (yu8Var != null) {
                    yu8Var.g(this);
                }
                if (!this.f.isComplete()) {
                    this.d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [yu8] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // defpackage.yu8
    public final yu8 getRoot() {
        ?? root;
        synchronized (this.b) {
            try {
                yu8 yu8Var = this.a;
                this = this;
                if (yu8Var != null) {
                    root = yu8Var.getRoot();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return root;
    }

    @Override // defpackage.yu8
    public final boolean h(nu8 nu8Var) {
        boolean z;
        synchronized (this.b) {
            try {
                yu8 yu8Var = this.a;
                z = (yu8Var == null || yu8Var.h(this)) && (nu8Var.equals(this.c) || this.e != RequestCoordinator$RequestState.SUCCESS);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.yu8
    public final void i(nu8 nu8Var) {
        synchronized (this.b) {
            try {
                if (!nu8Var.equals(this.c)) {
                    this.f = RequestCoordinator$RequestState.FAILED;
                    return;
                }
                this.e = RequestCoordinator$RequestState.FAILED;
                yu8 yu8Var = this.a;
                if (yu8Var != null) {
                    yu8Var.i(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.nu8
    public final boolean isRunning() {
        boolean z;
        synchronized (this.b) {
            z = this.e == RequestCoordinator$RequestState.RUNNING;
        }
        return z;
    }

    @Override // defpackage.nu8
    public final void j() {
        synchronized (this.b) {
            try {
                this.g = true;
                try {
                    if (this.e != RequestCoordinator$RequestState.SUCCESS) {
                        RequestCoordinator$RequestState requestCoordinator$RequestState = this.f;
                        RequestCoordinator$RequestState requestCoordinator$RequestState2 = RequestCoordinator$RequestState.RUNNING;
                        if (requestCoordinator$RequestState != requestCoordinator$RequestState2) {
                            this.f = requestCoordinator$RequestState2;
                            this.d.j();
                        }
                    }
                    if (this.g) {
                        RequestCoordinator$RequestState requestCoordinator$RequestState3 = this.e;
                        RequestCoordinator$RequestState requestCoordinator$RequestState4 = RequestCoordinator$RequestState.RUNNING;
                        if (requestCoordinator$RequestState3 != requestCoordinator$RequestState4) {
                            this.e = requestCoordinator$RequestState4;
                            this.c.j();
                        }
                    }
                    this.g = false;
                } catch (Throwable th) {
                    this.g = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.nu8
    public final void pause() {
        synchronized (this.b) {
            try {
                if (!this.f.isComplete()) {
                    this.f = RequestCoordinator$RequestState.PAUSED;
                    this.d.pause();
                }
                if (!this.e.isComplete()) {
                    this.e = RequestCoordinator$RequestState.PAUSED;
                    this.c.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
