package defpackage;

import io.bidmachine.media3.common.b;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class oi6 implements fg3 {
    public final fg3 a;
    public final uga b;

    public oi6(fg3 fg3Var, uga ugaVar) {
        this.a = fg3Var;
        this.b = ugaVar;
    }

    @Override // defpackage.fg3
    public final void a() {
        this.a.a();
    }

    @Override // defpackage.fg3
    public final void b() {
        this.a.b();
    }

    @Override // defpackage.fg3
    public final void c(boolean z) {
        this.a.c(z);
    }

    @Override // defpackage.fg3
    public final boolean d(int i2, long j) {
        return this.a.d(i2, j);
    }

    @Override // defpackage.fg3
    public final void disable() {
        this.a.disable();
    }

    @Override // defpackage.fg3
    public final int e(b bVar) {
        return this.a.indexOf(this.b.a(bVar));
    }

    @Override // defpackage.fg3
    public final void enable() {
        this.a.enable();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oi6)) {
            return false;
        }
        oi6 oi6Var = (oi6) obj;
        return this.a.equals(oi6Var.a) && this.b.equals(oi6Var.b);
    }

    @Override // defpackage.fg3
    public final int evaluateQueueSize(long j, List list) {
        return this.a.evaluateQueueSize(j, list);
    }

    @Override // defpackage.fg3
    public final boolean f(long j, s61 s61Var, List list) {
        return this.a.f(j, s61Var, list);
    }

    @Override // defpackage.fg3
    public final boolean g(int i2, long j) {
        return this.a.g(i2, j);
    }

    @Override // defpackage.fg3
    public final b getFormat(int i2) {
        return this.b.d[this.a.getIndexInTrackGroup(i2)];
    }

    @Override // defpackage.fg3
    public final int getIndexInTrackGroup(int i2) {
        return this.a.getIndexInTrackGroup(i2);
    }

    @Override // defpackage.fg3
    public final b getSelectedFormat() {
        return this.b.d[this.a.getSelectedIndexInTrackGroup()];
    }

    @Override // defpackage.fg3
    public final int getSelectedIndex() {
        return this.a.getSelectedIndex();
    }

    @Override // defpackage.fg3
    public final int getSelectedIndexInTrackGroup() {
        return this.a.getSelectedIndexInTrackGroup();
    }

    @Override // defpackage.fg3
    public final Object getSelectionData() {
        return this.a.getSelectionData();
    }

    @Override // defpackage.fg3
    public final int getSelectionReason() {
        return this.a.getSelectionReason();
    }

    @Override // defpackage.fg3
    public final uga getTrackGroup() {
        return this.b;
    }

    @Override // defpackage.fg3
    public final void h(long j, long j2, long j3, List list, lb6[] lb6VarArr) {
        this.a.h(j, j2, j3, list, lb6VarArr);
    }

    public final int hashCode() {
        return this.a.hashCode() + ((this.b.hashCode() + 527) * 31);
    }

    @Override // defpackage.fg3
    public final int indexOf(int i2) {
        return this.a.indexOf(i2);
    }

    @Override // defpackage.fg3
    public final int length() {
        return this.a.length();
    }

    @Override // defpackage.fg3
    public final void onPlaybackSpeed(float f) {
        this.a.onPlaybackSpeed(f);
    }
}
