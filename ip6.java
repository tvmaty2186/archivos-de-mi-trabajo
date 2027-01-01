package defpackage;

import com.tapjoy.TJAdUnitConstants;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.EngagedClickTrackingObjectImpl;
import io.bidmachine.iab.CacheControl;
import io.bidmachine.iab.utils.IabElementStyle;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ip6 extends d12 {
    public final String A;
    public final int B;
    public final IabElementStyle C;
    public final IabElementStyle D;
    public final IabElementStyle E;
    public final Long F;
    public final ew1 G;
    public final String q;
    public final int r;
    public final int s;
    public final boolean t;
    public final boolean u;
    public final CacheControl v;
    public final float w;
    public final int x;
    public final boolean y;
    public final boolean z;

    /* JADX WARN: Code duplicated, block: B:26:0x00e4  */
    public ip6(ld ldVar) {
        Double dV;
        ldVar.getClass();
        fo4 fo4Var = (fo4) ldVar.b;
        this.q = ldVar.p("creativeAdm");
        this.r = ldVar.i(TJAdUnitConstants.String.WIDTH);
        this.s = ldVar.i(TJAdUnitConstants.String.HEIGHT);
        this.t = ldVar.g("useNativeClose", false);
        this.u = ldVar.g("omsdk_enabled", true) && t6c.b.get();
        CacheControl cacheControl = cr4.a;
        this.v = cr4.a(ldVar.k("cacheControl", null));
        Float fC = fo4Var.C(ldVar.k("placeholderTimeoutSec", Float.valueOf(0.0f)));
        this.w = fC != null ? fC.floatValue() : 0.0f;
        this.x = ldVar.i("skipOffset");
        this.y = ldVar.g("r1", false);
        this.z = ldVar.g("r2", false);
        this.A = ldVar.p("store_url");
        this.B = ldVar.i("progress_duration");
        this.C = cr4.b(ldVar.k("close_button_control_asset", null));
        this.D = cr4.b(ldVar.k("countdown_control_asset", null));
        this.E = cr4.b(ldVar.k("progress_control_asset", null));
        Object objK = ldVar.k("engaged_click_interaction_window_ms", null);
        p57 p57Var = (p57) fo4Var.a;
        if (objK != null) {
            dV = p57Var.v(objK);
            if (dV == null) {
                Integer numI = p57Var.i(objK);
                if (numI != null) {
                    dV = Double.valueOf(numI.doubleValue());
                } else {
                    String strD = fo4Var.D(objK);
                    if (strD != null) {
                        try {
                            dV = Double.valueOf(strD);
                        } catch (Exception e) {
                            az5.i(e);
                            dV = null;
                        }
                    } else {
                        dV = null;
                    }
                }
            }
        } else {
            dV = null;
        }
        this.F = dV != null ? Long.valueOf((long) dV.doubleValue()) : null;
        Object objK2 = ldVar.k("creativeProfileInfo", null);
        this.G = objK2 instanceof ew1 ? (ew1) objK2 : null;
    }

    public final f93 U(ora oraVar) {
        oraVar.getClass();
        Long l = this.F;
        if (l == null) {
            return null;
        }
        long jLongValue = l.longValue();
        ew1 ew1Var = this.G;
        if (ew1Var == null) {
            ew1 ew1Var2 = ew1.c;
            ew1Var = ew1.c;
        }
        return new f93(jLongValue, null, ew1Var, new EngagedClickTrackingObjectImpl(oraVar), false);
    }

    public final boolean V(ora oraVar) {
        oraVar.getClass();
        String str = this.q;
        if (str == null || str.length() == 0) {
            eb0 eb0VarD = eb0.d("creativeAdm");
            ve veVar = (ve) oraVar;
            veVar.getClass();
            ((AdProcessCallback) veVar.b).processLoadFail(eb0VarD);
            return false;
        }
        if (this.r == 0) {
            eb0 eb0VarD2 = eb0.d(TJAdUnitConstants.String.WIDTH);
            ve veVar2 = (ve) oraVar;
            veVar2.getClass();
            ((AdProcessCallback) veVar2.b).processLoadFail(eb0VarD2);
            return false;
        }
        if (this.s != 0) {
            return true;
        }
        eb0 eb0VarD3 = eb0.d(TJAdUnitConstants.String.HEIGHT);
        ve veVar3 = (ve) oraVar;
        veVar3.getClass();
        ((AdProcessCallback) veVar3.b).processLoadFail(eb0VarD3);
        return false;
    }
}
