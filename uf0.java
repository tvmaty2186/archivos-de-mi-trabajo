package defpackage;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class uf0 implements bc7 {
    private transient ta8 mCallbacks;

    @Override // defpackage.bc7
    public void addOnPropertyChangedCallback(@NonNull ac7 ac7Var) {
        synchronized (this) {
            try {
                if (this.mCallbacks == null) {
                    this.mCallbacks = new ta8(ta8.f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.mCallbacks.a(ac7Var);
    }

    public void notifyChange() {
        synchronized (this) {
            try {
                ta8 ta8Var = this.mCallbacks;
                if (ta8Var == null) {
                    return;
                }
                ta8Var.c(0, this, null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void notifyPropertyChanged(int i2) {
        synchronized (this) {
            try {
                ta8 ta8Var = this.mCallbacks;
                if (ta8Var == null) {
                    return;
                }
                ta8Var.c(i2, this, null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void removeOnPropertyChangedCallback(@NonNull ac7 ac7Var) {
        synchronized (this) {
            try {
                ta8 ta8Var = this.mCallbacks;
                if (ta8Var == null) {
                    return;
                }
                ta8Var.f(ac7Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
