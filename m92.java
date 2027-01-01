package defpackage;

import android.os.Handler;
import io.bidmachine.media3.exoplayer.ExoPlaybackException;
import io.bidmachine.media3.exoplayer.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class m92 implements mb6, nb6 {
    public final /* synthetic */ int a = 1;
    public boolean b = true;
    public boolean c;
    public final Object d;
    public final Handler.Callback e;
    public Object f;
    public Object g;

    public m92(a aVar, h5a h5aVar) {
        this.e = aVar;
        this.d = new zt9(h5aVar);
    }

    @Override // defpackage.nb6
    public void a(zt7 zt7Var) {
        nb6 nb6Var = (nb6) this.g;
        if (nb6Var != null) {
            nb6Var.a(zt7Var);
            zt7Var = ((nb6) this.g).mo825getPlaybackParameters();
        }
        ((zt9) this.d).a(zt7Var);
    }

    @Override // defpackage.mb6
    public void b(au7 au7Var) {
        mb6 mb6Var = (mb6) this.g;
        if (mb6Var != null) {
            mb6Var.b(au7Var);
            au7Var = ((mb6) this.g).getPlaybackParameters();
        }
        ((zt9) this.d).b(au7Var);
    }

    @Override // defpackage.mb6
    public boolean c() {
        if (this.b) {
            ((zt9) this.d).getClass();
            return false;
        }
        mb6 mb6Var = (mb6) this.g;
        mb6Var.getClass();
        return mb6Var.c();
    }

    public void d(tg0 tg0Var) {
        mb6 mb6Var;
        mb6 mb6VarF = tg0Var.f();
        if (mb6VarF == null || mb6VarF == (mb6Var = (mb6) this.g)) {
            return;
        }
        if (mb6Var != null) {
            throw ExoPlaybackException.createForUnexpected(new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.g = mb6VarF;
        this.f = tg0Var;
        ((ub6) mb6VarF).b((au7) ((zt9) this.d).f);
    }

    @Override // defpackage.nb6
    /* JADX INFO: renamed from: getPlaybackParameters, reason: collision with other method in class */
    public zt7 mo825getPlaybackParameters() {
        nb6 nb6Var = (nb6) this.g;
        return nb6Var != null ? nb6Var.mo825getPlaybackParameters() : (zt7) ((zt9) this.d).f;
    }

    @Override // defpackage.mb6, defpackage.nb6
    public final long getPositionUs() {
        int i2 = this.a;
        Object obj = this.d;
        switch (i2) {
            case 0:
                if (this.b) {
                    return ((zt9) obj).getPositionUs();
                }
                mb6 mb6Var = (mb6) this.g;
                mb6Var.getClass();
                return mb6Var.getPositionUs();
            default:
                if (this.b) {
                    return ((zt9) obj).getPositionUs();
                }
                nb6 nb6Var = (nb6) this.g;
                nb6Var.getClass();
                return nb6Var.getPositionUs();
        }
    }

    public m92(com.google.android.exoplayer2.a aVar, g5a g5aVar) {
        this.e = aVar;
        this.d = new zt9(g5aVar);
    }

    @Override // defpackage.mb6
    public au7 getPlaybackParameters() {
        mb6 mb6Var = (mb6) this.g;
        if (mb6Var != null) {
            return mb6Var.getPlaybackParameters();
        }
        return (au7) ((zt9) this.d).f;
    }
}
