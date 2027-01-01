package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class pi6 implements gg3 {
    public final gg3 a;
    public final vga b;

    public pi6(gg3 gg3Var, vga vgaVar) {
        this.a = gg3Var;
        this.b = vgaVar;
    }

    @Override // defpackage.gg3
    public final void a() {
        this.a.a();
    }

    @Override // defpackage.gg3
    public final void b() {
        this.a.b();
    }

    @Override // defpackage.gg3
    public final void c(boolean z) {
        this.a.c(z);
    }

    @Override // defpackage.gg3
    public final void disable() {
        this.a.disable();
    }

    @Override // defpackage.gg3
    public final void enable() {
        this.a.enable();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pi6)) {
            return false;
        }
        pi6 pi6Var = (pi6) obj;
        return this.a.equals(pi6Var.a) && this.b.equals(pi6Var.b);
    }

    @Override // defpackage.gg3
    public final ox3 getFormat(int i2) {
        return this.a.getFormat(i2);
    }

    @Override // defpackage.gg3
    public final int getIndexInTrackGroup(int i2) {
        return this.a.getIndexInTrackGroup(i2);
    }

    @Override // defpackage.gg3
    public final ox3 getSelectedFormat() {
        return this.a.getSelectedFormat();
    }

    @Override // defpackage.gg3
    public final vga getTrackGroup() {
        return this.b;
    }

    public final int hashCode() {
        return this.a.hashCode() + ((this.b.hashCode() + 527) * 31);
    }

    @Override // defpackage.gg3
    public final int indexOf(int i2) {
        return this.a.indexOf(i2);
    }

    @Override // defpackage.gg3
    public final int length() {
        return this.a.length();
    }

    @Override // defpackage.gg3
    public final void onPlaybackSpeed(float f) {
        this.a.onPlaybackSpeed(f);
    }
}
