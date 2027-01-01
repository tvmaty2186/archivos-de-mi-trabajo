package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import com.google.android.gms.common.internal.Preconditions;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.VideoFrameProcessingException;
import io.bidmachine.media3.common.b;
import io.bidmachine.media3.exoplayer.video.VideoSink$VideoSinkException;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class eu7 {
    public long a;
    public Serializable b;
    public Object c;
    public Object d;
    public final /* synthetic */ Object e;

    public eu7(ydc ydcVar, long j) {
        this.e = ydcVar;
        Preconditions.checkNotEmpty("health_monitor");
        Preconditions.checkArgument(j > 0);
        this.b = "health_monitor:start";
        this.c = "health_monitor:count";
        this.d = "health_monitor:value";
        this.a = j;
    }

    public void a(boolean z) {
        this.a = C.TIME_UNSET;
        hu7 hu7Var = (hu7) this.e;
        jc2 jc2Var = hu7Var.f;
        dda ddaVar = hu7Var.b;
        if (hu7Var.k == 1) {
            if (z) {
                j4b j4bVar = jc2Var.a;
                p4b p4bVar = j4bVar.b;
                p4bVar.k = 0L;
                p4bVar.n = -1L;
                p4bVar.l = -1L;
                j4bVar.f3364h = C.TIME_UNSET;
                j4bVar.f = C.TIME_UNSET;
                j4bVar.d(1);
                j4bVar.f3365i = C.TIME_UNSET;
            }
            q4b q4bVar = jc2Var.c;
            dda ddaVar2 = q4bVar.d;
            pc0 pc0Var = q4bVar.f;
            pc0Var.a = 0;
            pc0Var.b = 0;
            q4bVar.g = C.TIME_UNSET;
            dda ddaVar3 = q4bVar.e;
            if (ddaVar3.h() > 0) {
                bxb.h(ddaVar3.h() > 0);
                while (ddaVar3.h() > 1) {
                    ddaVar3.e();
                }
                Object objE = ddaVar3.e();
                objE.getClass();
                ddaVar3.a(0L, (Long) objE);
            }
            if (ddaVar2.h() > 0) {
                bxb.h(ddaVar2.h() > 0);
                while (ddaVar2.h() > 1) {
                    ddaVar2.e();
                }
                Object objE2 = ddaVar2.e();
                objE2.getClass();
                ddaVar2.a(0L, (q5b) objE2);
            }
            jc2Var.d.clear();
            while (ddaVar.h() > 1) {
                ddaVar.e();
            }
            if (ddaVar.h() == 1) {
                Long l = (Long) ddaVar.e();
                l.getClass();
                jc2Var.a(l.longValue(), hu7Var.m);
            }
            hu7Var.l = C.TIME_UNSET;
            m5a m5aVar = hu7Var.f2962i;
            bxb.n(m5aVar);
            m5aVar.c(new s(hu7Var, 28));
        }
    }

    public boolean b(b bVar) throws VideoSink$VideoSinkException {
        hu7 hu7Var = (hu7) this.e;
        bxb.m(hu7Var.k == 0);
        pd1 pd1Var = bVar.B;
        if (pd1Var == null || !pd1Var.d()) {
            pd1Var = pd1.f3872h;
        }
        if (pd1Var.c != 7 || jya.a < 34) {
        }
        h5a h5aVar = hu7Var.g;
        Looper looperMyLooper = Looper.myLooper();
        bxb.n(looperMyLooper);
        hu7Var.f2962i = h5aVar.a(looperMyLooper, null);
        try {
            hu7Var.c.a();
            throw null;
        } catch (VideoFrameProcessingException e) {
            throw new VideoSink$VideoSinkException(e, bVar);
        }
    }

    public void c(int i2) {
        p4b p4bVar = ((hu7) this.e).f.a.b;
        if (p4bVar.f3855h == i2) {
            return;
        }
        p4bVar.f3855h = i2;
        p4bVar.d(true);
    }

    public void d(Surface surface, lm9 lm9Var) {
        hu7 hu7Var = (hu7) this.e;
        Pair pair = hu7Var.j;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((lm9) hu7Var.j.second).equals(lm9Var)) {
            return;
        }
        hu7Var.j = Pair.create(surface, lm9Var);
        int i2 = lm9Var.a;
    }

    public void e(float f) {
        ((hu7) this.e).f.a.g(f);
    }

    public void f(long j, long j2) {
        hu7 hu7Var = (hu7) this.e;
        dda ddaVar = hu7Var.b;
        long j3 = this.a;
        ddaVar.a(j3 == C.TIME_UNSET ? 0L : j3 + 1, Long.valueOf(j));
        hu7Var.m = j2;
        hu7Var.f.a(0L, j2);
    }

    public void g(List list) {
        if (((ImmutableList) this.b).equals(list)) {
            return;
        }
        hu7 hu7Var = (hu7) this.e;
        hu7Var.c.getClass();
        ev4 ev4Var = new ev4(4);
        ev4Var.f(list);
        ev4Var.f(hu7Var.e);
        this.b = ev4Var.b();
        b bVar = (b) this.c;
        if (bVar == null) {
            return;
        }
        mx3 mx3VarA = bVar.a();
        pd1 pd1Var = bVar.B;
        if (pd1Var == null || !pd1Var.d()) {
            pd1Var = pd1.f3872h;
        }
        mx3VarA.A = pd1Var;
        mx3VarA.a();
        bxb.n(null);
        throw null;
    }

    public void h(h4b h4bVar) {
        ((hu7) this.e).f.f3393i = h4bVar;
    }

    public void i() {
        hu7 hu7Var = (hu7) this.e;
        if (hu7Var.l >= this.a) {
            long j = hu7Var.f.c.g;
        }
    }

    public void j() {
        ydc ydcVar = (ydc) this.e;
        ydcVar.I();
        long jCurrentTimeMillis = ((oec) ydcVar.b).n.currentTimeMillis();
        SharedPreferences.Editor editorEdit = ydcVar.P().edit();
        editorEdit.remove((String) this.c);
        editorEdit.remove((String) this.d);
        editorEdit.putLong((String) this.b, jCurrentTimeMillis);
        editorEdit.apply();
    }

    public eu7(hu7 hu7Var, Context context) {
        this.e = hu7Var;
        jya.L(context);
        this.b = ImmutableList.of();
        this.a = C.TIME_UNSET;
        this.d = hu7.o;
    }
}
