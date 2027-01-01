package defpackage;

import com.google.android.gms.measurement.internal.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class ugc extends sgc {
    public boolean d;

    public ugc(b bVar) {
        super(bVar);
        this.c.r++;
    }

    public final void M() {
        if (this.d) {
            return;
        }
        j2b.h("Not initialized");
    }

    public final void N() {
        if (this.d) {
            j2b.h("Can't initialize twice");
            return;
        }
        O();
        this.c.s++;
        this.d = true;
    }

    public abstract boolean O();
}
