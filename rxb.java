package defpackage;

import io.bidmachine.media3.common.PlaybackException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class rxb implements ou7 {
    public final /* synthetic */ wyb a;

    public rxb(wyb wybVar) {
        this.a = wybVar;
    }

    @Override // defpackage.ou7
    public final void g(boolean z) {
        wyb wybVar = this.a;
        if (z) {
            wybVar.w();
        } else {
            wybVar.v();
        }
    }

    @Override // defpackage.ou7
    public final void i(int i2) {
        wyb wybVar = this.a;
        if (i2 == 3) {
            wybVar.x();
        } else {
            if (i2 != 4) {
                return;
            }
            wybVar.b();
        }
    }

    @Override // defpackage.ou7
    public final void l(float f) {
        this.a.i(f);
    }

    @Override // defpackage.ou7
    public final void s(ru7 ru7Var, ru7 ru7Var2, int i2) {
        this.a.l(Long.valueOf(ru7Var2.f));
    }

    @Override // defpackage.ou7
    public final void y(PlaybackException playbackException) {
        iqb iqbVar;
        playbackException.getClass();
        wyb wybVar = this.a;
        eb3 eb3Var = new eb3(playbackException);
        if (wybVar.f4430i) {
            wybVar.j(eb3Var);
        } else {
            if (wybVar.f.get() || (iqbVar = wybVar.f4429h) == null) {
                return;
            }
            ((uyb) iqbVar.b).E(eb3Var);
        }
    }
}
