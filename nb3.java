package defpackage;

import com.bumptech.glide.request.RequestCoordinator$RequestState;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class nb3 implements yu8, nu8 {
    public final Object a;
    public final yu8 b;
    public volatile nu8 c;
    public volatile nu8 d;
    public RequestCoordinator$RequestState e;
    public RequestCoordinator$RequestState f;

    public nb3(Object obj, yu8 yu8Var) {
        RequestCoordinator$RequestState requestCoordinator$RequestState = RequestCoordinator$RequestState.CLEARED;
        this.e = requestCoordinator$RequestState;
        this.f = requestCoordinator$RequestState;
        this.a = obj;
        this.b = yu8Var;
    }

    @Override // defpackage.yu8, defpackage.nu8
    public final boolean a() {
        boolean z;
        synchronized (this.a) {
            try {
                z = this.c.a() || this.d.a();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.yu8
    public final boolean b(nu8 nu8Var) {
        boolean z;
        synchronized (this.a) {
            yu8 yu8Var = this.b;
            z = (yu8Var == null || yu8Var.b(this)) && nu8Var.equals(this.c);
        }
        return z;
    }

    @Override // defpackage.nu8
    public final boolean c(nu8 nu8Var) {
        if (nu8Var instanceof nb3) {
            nb3 nb3Var = (nb3) nu8Var;
            if (this.c.c(nb3Var.c) && this.d.c(nb3Var.d)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.nu8
    public final void clear() {
        synchronized (this.a) {
            try {
                RequestCoordinator$RequestState requestCoordinator$RequestState = RequestCoordinator$RequestState.CLEARED;
                this.e = requestCoordinator$RequestState;
                this.c.clear();
                if (this.f != requestCoordinator$RequestState) {
                    this.f = requestCoordinator$RequestState;
                    this.d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.nu8
    public final boolean d() {
        boolean z;
        synchronized (this.a) {
            try {
                RequestCoordinator$RequestState requestCoordinator$RequestState = this.e;
                RequestCoordinator$RequestState requestCoordinator$RequestState2 = RequestCoordinator$RequestState.CLEARED;
                z = requestCoordinator$RequestState == requestCoordinator$RequestState2 && this.f == requestCoordinator$RequestState2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.nu8
    public final boolean e() {
        boolean z;
        synchronized (this.a) {
            try {
                RequestCoordinator$RequestState requestCoordinator$RequestState = this.e;
                RequestCoordinator$RequestState requestCoordinator$RequestState2 = RequestCoordinator$RequestState.SUCCESS;
                z = requestCoordinator$RequestState == requestCoordinator$RequestState2 || this.f == requestCoordinator$RequestState2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.yu8
    public final boolean f(nu8 nu8Var) {
        boolean z;
        boolean zEquals;
        RequestCoordinator$RequestState requestCoordinator$RequestState;
        synchronized (this.a) {
            yu8 yu8Var = this.b;
            z = false;
            if (yu8Var == null || yu8Var.f(this)) {
                RequestCoordinator$RequestState requestCoordinator$RequestState2 = this.e;
                RequestCoordinator$RequestState requestCoordinator$RequestState3 = RequestCoordinator$RequestState.FAILED;
                if (requestCoordinator$RequestState2 != requestCoordinator$RequestState3) {
                    zEquals = nu8Var.equals(this.c);
                } else {
                    zEquals = nu8Var.equals(this.d) && ((requestCoordinator$RequestState = this.f) == RequestCoordinator$RequestState.SUCCESS || requestCoordinator$RequestState == requestCoordinator$RequestState3);
                }
                if (zEquals) {
                    z = true;
                }
            }
        }
        return z;
    }

    @Override // defpackage.yu8
    public final void g(nu8 nu8Var) {
        synchronized (this.a) {
            try {
                if (nu8Var.equals(this.c)) {
                    this.e = RequestCoordinator$RequestState.SUCCESS;
                } else if (nu8Var.equals(this.d)) {
                    this.f = RequestCoordinator$RequestState.SUCCESS;
                }
                yu8 yu8Var = this.b;
                if (yu8Var != null) {
                    yu8Var.g(this);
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
        synchronized (this.a) {
            try {
                yu8 yu8Var = this.b;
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
        synchronized (this.a) {
            yu8 yu8Var = this.b;
            z = yu8Var == null || yu8Var.h(this);
        }
        return z;
    }

    @Override // defpackage.yu8
    public final void i(nu8 nu8Var) {
        synchronized (this.a) {
            try {
                if (nu8Var.equals(this.d)) {
                    this.f = RequestCoordinator$RequestState.FAILED;
                    yu8 yu8Var = this.b;
                    if (yu8Var != null) {
                        yu8Var.i(this);
                    }
                    return;
                }
                this.e = RequestCoordinator$RequestState.FAILED;
                RequestCoordinator$RequestState requestCoordinator$RequestState = this.f;
                RequestCoordinator$RequestState requestCoordinator$RequestState2 = RequestCoordinator$RequestState.RUNNING;
                if (requestCoordinator$RequestState != requestCoordinator$RequestState2) {
                    this.f = requestCoordinator$RequestState2;
                    this.d.j();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.nu8
    public final boolean isRunning() {
        boolean z;
        synchronized (this.a) {
            try {
                RequestCoordinator$RequestState requestCoordinator$RequestState = this.e;
                RequestCoordinator$RequestState requestCoordinator$RequestState2 = RequestCoordinator$RequestState.RUNNING;
                z = requestCoordinator$RequestState == requestCoordinator$RequestState2 || this.f == requestCoordinator$RequestState2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.nu8
    public final void j() {
        synchronized (this.a) {
            try {
                RequestCoordinator$RequestState requestCoordinator$RequestState = this.e;
                RequestCoordinator$RequestState requestCoordinator$RequestState2 = RequestCoordinator$RequestState.RUNNING;
                if (requestCoordinator$RequestState != requestCoordinator$RequestState2) {
                    this.e = requestCoordinator$RequestState2;
                    this.c.j();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.nu8
    public final void pause() {
        synchronized (this.a) {
            try {
                RequestCoordinator$RequestState requestCoordinator$RequestState = this.e;
                RequestCoordinator$RequestState requestCoordinator$RequestState2 = RequestCoordinator$RequestState.RUNNING;
                if (requestCoordinator$RequestState == requestCoordinator$RequestState2) {
                    this.e = RequestCoordinator$RequestState.PAUSED;
                    this.c.pause();
                }
                if (this.f == requestCoordinator$RequestState2) {
                    this.f = RequestCoordinator$RequestState.PAUSED;
                    this.d.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
