package defpackage;

import android.content.Context;
import android.net.Uri;
import android.view.Surface;
import android.view.View;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.IllegalSeekPositionException;
import io.bidmachine.media3.ui.PlayerView;
import io.bidmachine.util.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class wyb extends vyb {
    public final rf3 m;
    public final PlayerView n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wyb(Context context) {
        super(context);
        context.getClass();
        af3 af3Var = new af3(context);
        d20 d20Var = new d20(3);
        bxb.m(!af3Var.t);
        af3Var.f59i = d20Var;
        bxb.m(!af3Var.t);
        af3Var.t = true;
        rf3 rf3Var = new rf3(af3Var);
        rf3Var.m.a(new rxb(this));
        this.m = rf3Var;
        PlayerView playerView = new PlayerView(context, null);
        playerView.setPlayer(rf3Var);
        playerView.setUseController(false);
        this.n = playerView;
    }

    @Override // defpackage.vyb
    public final long c() {
        return this.m.i();
    }

    @Override // defpackage.vyb
    public final void e(float f) {
        rf3 rf3Var = this.m;
        rf3Var.S();
        float fG = jya.g(f, 0.0f, 1.0f);
        if (rf3Var.Z == fG) {
            return;
        }
        rf3Var.Z = fG;
        rf3Var.l.f3206h.a(32, Float.valueOf(fG)).b();
        rf3Var.m.e(22, new ff3(fG, 1));
    }

    @Override // defpackage.vyb
    public final void f(long j) {
        rf3 rf3Var = this.m;
        rf3Var.D(rf3Var.h(), j, false);
    }

    @Override // defpackage.vyb
    public final long h() {
        return this.m.n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.vyb
    public final void k(Uri uri) {
        uri.getClass();
        sp3 sp3Var = new sp3();
        ImmutableMap.of();
        ImmutableList.of();
        ud6 ud6Var = new ud6("", new id6(sp3Var), new nd6(uri, null, null, Collections.EMPTY_LIST, null, ImmutableList.of(), C.TIME_UNSET), new ld6(new kd6()), ce6.B, pd6.a);
        rf3 rf3Var = this.m;
        rf3Var.getClass();
        ImmutableList immutableListOf = ImmutableList.of(ud6Var);
        rf3Var.S();
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (int i2 = 0; i2 < immutableListOf.size(); i2++) {
            arrayList.add(rf3Var.r.b((ud6) immutableListOf.get(i2)));
        }
        rf3Var.S();
        rf3Var.m(rf3Var.h0);
        rf3Var.i();
        rf3Var.I++;
        ArrayList arrayList2 = rf3Var.p;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i3 = size - 1; i3 >= 0; i3--) {
                arrayList2.remove(i3);
            }
            ok9 ok9Var = rf3Var.M;
            int[] iArr = ok9Var.b;
            int[] iArr2 = new int[iArr.length - size];
            int i4 = 0;
            for (int i5 = 0; i5 < iArr.length; i5++) {
                int i6 = iArr[i5];
                if (i6 < 0 || i6 >= size) {
                    int i7 = i5 - i4;
                    if (i6 >= 0) {
                        i6 -= size;
                    }
                    iArr2[i7] = i6;
                } else {
                    i4++;
                }
            }
            rf3Var.M = new ok9(iArr2, new Random(ok9Var.a.nextLong()));
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            wf6 wf6Var = new wf6((af0) arrayList.get(i8), rf3Var.q);
            arrayList3.add(wf6Var);
            arrayList2.add(i8, new pf3(wf6Var.b, wf6Var.a));
        }
        rf3Var.M = rf3Var.M.a(arrayList3.size());
        g18 g18Var = new g18(arrayList2, rf3Var.M);
        boolean zP = g18Var.p();
        int i9 = g18Var.d;
        if (!zP && -1 >= i9) {
            throw new IllegalSeekPositionException(g18Var, -1, C.TIME_UNSET);
        }
        int iA = g18Var.a(rf3Var.H);
        xt7 xt7VarX = rf3Var.x(rf3Var.h0, g18Var, rf3Var.y(g18Var, iA, C.TIME_UNSET));
        int i10 = xt7VarX.e;
        if (iA != -1 && i10 != 1) {
            i10 = (g18Var.p() || iA >= i9) ? 4 : 2;
        }
        xt7 xt7VarW = rf3.w(xt7VarX, i10);
        rf3Var.l.f3206h.a(17, new wf3(arrayList3, rf3Var.M, iA, jya.O(C.TIME_UNSET))).b();
        if (!rf3Var.h0.b.a.equals(xt7VarW.b.a) && !rf3Var.h0.a.p()) {
            z = true;
        }
        rf3Var.Q(xt7VarW, 0, z, 4, rf3Var.j(xt7VarW), -1, false);
    }

    @Override // defpackage.vyb
    public final float m() {
        rf3 rf3Var = this.m;
        rf3Var.S();
        return rf3Var.Z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.vyb
    public final void o() {
        String str;
        boolean z;
        this.f4429h = null;
        a aVar = this.b;
        aVar.c.set(false);
        aVar.b();
        vxb vxbVar = this.a;
        ((AtomicBoolean) vxbVar.b).set(false);
        gra.a.getClass();
        try {
            if (vxbVar instanceof qz0) {
                ((qz0) vxbVar).a(true);
            }
        } catch (Throwable unused) {
        }
        foa.a.removeCallbacks(vxbVar);
        rf3 rf3Var = this.m;
        rf3Var.getClass();
        StringBuilder sb = new StringBuilder("Release ");
        sb.append(Integer.toHexString(System.identityHashCode(rf3Var)));
        sb.append(" [AndroidXMedia3/1.7.1] [");
        sb.append(jya.b);
        sb.append("] [");
        HashSet hashSet = wd6.a;
        synchronized (wd6.class) {
            str = wd6.b;
        }
        sb.append(str);
        sb.append("]");
        te6.k0("ExoPlayerImpl", sb.toString());
        rf3Var.S();
        rf3Var.B.i();
        rf3Var.C.d(false);
        rf3Var.D.d(false);
        io.bidmachine.media3.exoplayer.a aVar2 = rf3Var.l;
        synchronized (aVar2) {
            if (aVar2.D || !aVar2.j.getThread().isAlive()) {
                z = true;
            } else {
                aVar2.f3206h.e(7);
                aVar2.w0(new tf3(aVar2, 2), aVar2.u);
                z = aVar2.D;
            }
        }
        if (!z) {
            rf3Var.m.e(10, new m53(13));
        }
        rf3Var.m.d();
        rf3Var.j.a.removeCallbacksAndMessages(null);
        m62 m62Var = rf3Var.u;
        q52 q52Var = rf3Var.s;
        CopyOnWriteArrayList<cc0> copyOnWriteArrayList = (CopyOnWriteArrayList) m62Var.c.b;
        for (cc0 cc0Var : copyOnWriteArrayList) {
            if (cc0Var.b == q52Var) {
                cc0Var.c = true;
                copyOnWriteArrayList.remove(cc0Var);
            }
        }
        xt7 xt7Var = rf3Var.h0;
        if (xt7Var.p) {
            rf3Var.h0 = xt7Var.a();
        }
        xt7 xt7VarW = rf3.w(rf3Var.h0, 1);
        rf3Var.h0 = xt7VarW;
        xt7 xt7VarC = xt7VarW.c(xt7VarW.b);
        rf3Var.h0 = xt7VarC;
        xt7VarC.q = xt7VarC.s;
        rf3Var.h0.r = 0L;
        q52 q52Var2 = rf3Var.s;
        m5a m5aVar = q52Var2.f3939h;
        bxb.n(m5aVar);
        m5aVar.c(new u81(q52Var2, 17));
        rf3Var.C();
        Surface surface = rf3Var.R;
        if (surface != null) {
            surface.release();
            rf3Var.R = null;
        }
        rf3Var.b0 = dx1.b;
        this.n.setPlayer(null);
    }

    @Override // defpackage.vyb
    public final boolean p() {
        return this.m.u();
    }

    @Override // defpackage.vyb
    public final void q() {
        this.m.I(false);
    }

    @Override // defpackage.vyb
    public final void r() {
        this.m.I(true);
    }

    @Override // defpackage.vyb
    public final void s() {
        this.m.A();
    }

    @Override // defpackage.vyb
    public final void t() {
        rf3 rf3Var = this.m;
        rf3Var.S();
        rf3Var.N(null);
        ImmutableList immutableListOf = ImmutableList.of();
        long j = rf3Var.h0.s;
        rf3Var.b0 = new dx1(immutableListOf);
    }

    @Override // defpackage.vyb
    public final View u() {
        return this.n;
    }
}
