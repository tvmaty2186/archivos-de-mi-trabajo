package com.crazymaple.reelshort.common.base;

import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.common.bean.UnlockMethod;
import com.newleaf.app.android.victor.bean.DeeplinkRecommendJumpInfo;
import com.newleaf.app.android.victor.player.bean.RecommendBean;
import com.newleaf.app.android.victor.player.bean.UnlockModelBean;
import defpackage.cb;
import defpackage.m41;
import defpackage.mr6;
import defpackage.qr;
import defpackage.xc0;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends com.newleaf.app.android.victor.base.mvvm.a {
    public boolean A;
    public BookChapterEntity C;
    public BookChapterEntity F;
    public int G;
    public boolean I;
    public long P;
    public long Q;
    public Boolean R;
    public DeeplinkRecommendJumpInfo S;
    public RecommendBean T;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f808h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f809i;
    public int j;
    public String k;
    public String l;
    public String m;
    public boolean n;
    public boolean o;
    public boolean s;
    public boolean u;
    public String g = "";
    public int p = -1;
    public int q = -1;
    public String r = "";
    public final Lazy t = kotlin.a.b(new qr(19));
    public final Lazy v = kotlin.a.b(new xc0(0));
    public final Lazy w = kotlin.a.b(new xc0(1));
    public final Lazy x = kotlin.a.b(new xc0(2));
    public final Lazy y = kotlin.a.b(new xc0(3));
    public final Lazy z = kotlin.a.b(new qr(20));
    public final Lazy B = kotlin.a.b(new qr(21));
    public UnlockModelBean D = new UnlockModelBean(false, false, 0, 0, false, 0, 0, null, null, null, null, 0, null, null, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, null, null, null, null, 0, null, 0, 0, null, null, null, null, false, null, null, null, null, -1, 131071, null);
    public final Lazy E = kotlin.a.b(new qr(22));
    public final Lazy H = kotlin.a.b(new qr(23));
    public final Lazy J = kotlin.a.b(new qr(24));
    public final Lazy K = kotlin.a.b(new qr(25));
    public final Lazy L = kotlin.a.b(new qr(26));
    public final Lazy M = kotlin.a.b(new qr(27));
    public final Lazy N = kotlin.a.b(new qr(28));
    public final Lazy O = kotlin.a.b(new qr(29));

    public static /* synthetic */ void y(a aVar, String str, boolean z, Function1 function1, Function0 function0, int i2) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        boolean z2 = (i2 & 4) == 0;
        if ((i2 & 8) != 0) {
            function1 = null;
        }
        aVar.x(str, z, z2, function1, (i2 & 16) != 0 ? null : function0);
    }

    public final void A(UnlockModelBean unlockModelBean) {
        unlockModelBean.getClass();
        this.D = unlockModelBean;
    }

    public void B(String str, int i2, UnlockMethod unlockMethod) {
        str.getClass();
        unlockMethod.getClass();
    }

    public final mr6 j() {
        return (mr6) this.t.getValue();
    }

    public final BookChapterEntity k() {
        return (BookChapterEntity) l().getValue();
    }

    public final mr6 l() {
        return (mr6) this.E.getValue();
    }

    public final mr6 m() {
        return (mr6) this.y.getValue();
    }

    public final mr6 n() {
        return (mr6) this.x.getValue();
    }

    public final mr6 o() {
        return (mr6) this.B.getValue();
    }

    public final void p(String str) {
        str.getClass();
        h("api/ms/hall/getRecommendHallByType", new cb(27), new BaseBookViewModel$getRecommendHallByType$2(this, str, null));
    }

    public final mr6 q() {
        return (mr6) this.N.getValue();
    }

    public final mr6 r() {
        return (mr6) this.K.getValue();
    }

    public final mr6 s() {
        return (mr6) this.z.getValue();
    }

    public final mr6 t() {
        return (mr6) this.M.getValue();
    }

    public final mr6 u() {
        return (mr6) this.L.getValue();
    }

    public final mr6 v() {
        return (mr6) this.J.getValue();
    }

    public final m41 w() {
        return (m41) this.w.getValue();
    }

    public void x(String str, boolean z, boolean z2, Function1 function1, Function0 function0) {
        str.getClass();
    }

    public final mr6 z() {
        return (mr6) this.H.getValue();
    }
}
