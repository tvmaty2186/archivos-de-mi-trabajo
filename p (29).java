package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import android.app.Activity;
import android.content.Context;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.moloco.sdk.internal.services.y;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.f0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.g0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.h0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.i0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.w;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v;
import defpackage.al1;
import defpackage.ck6;
import defpackage.hw6;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.le1;
import defpackage.t3b;
import defpackage.to8;
import defpackage.zk1;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class p {
    public static final n a;
    public static final n b;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.n] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.n] */
    static {
        final int i2 = 0;
        a = new Comparator() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.n
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                switch (i2) {
                    case 0:
                        i0 i0Var = (i0) obj;
                        i0 i0Var2 = (i0) obj2;
                        i0Var2.getClass();
                        int i3 = p.i(i0Var2);
                        i0Var.getClass();
                        return Intrinsics.c(i3, p.i(i0Var));
                    default:
                        i0 i0Var3 = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.q) obj).f1818h;
                        i0 i0Var4 = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.q) obj2).f1818h;
                        i0Var4.getClass();
                        int i4 = p.i(i0Var4);
                        i0Var3.getClass();
                        return Intrinsics.c(i4, p.i(i0Var3));
                }
            }
        };
        final int i3 = 1;
        b = new Comparator() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.n
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                switch (i3) {
                    case 0:
                        i0 i0Var = (i0) obj;
                        i0 i0Var2 = (i0) obj2;
                        i0Var2.getClass();
                        int i4 = p.i(i0Var2);
                        i0Var.getClass();
                        return Intrinsics.c(i4, p.i(i0Var));
                    default:
                        i0 i0Var3 = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.q) obj).f1818h;
                        i0 i0Var4 = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.q) obj2).f1818h;
                        i0Var4.getClass();
                        int i5 = p.i(i0Var4);
                        i0Var3.getClass();
                        return Intrinsics.c(i5, p.i(i0Var3));
                }
            }
        };
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f fVar) {
        if (fVar.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f.p)) {
            return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_MEDIA_TMP_FILE_NOT_RENAMED_DISK_ERROR;
        }
        if (fVar.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f.a)) {
            return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_MEDIA_FILE_NOT_CREATED_DISK_ERROR;
        }
        if (fVar.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f.b)) {
            return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_MEDIA_FILE_NOT_CREATED_IO_DISK_ERROR;
        }
        if (fVar.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f.c)) {
            return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_MEDIA_FILE_NOT_CREATED_SECURITY_DISK_ERROR;
        }
        if (fVar.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f.d)) {
            return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_MEDIA_FILE_NOT_CREATED_UNKNOWN_DISK_ERROR;
        }
        if (fVar.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f.f)) {
            return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_MEDIA_FILE_HTTP_DISK_IO_ERROR;
        }
        if (fVar.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f.g)) {
            return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_MEDIA_FILE_HTTP_DISK_SECURITY_ERROR;
        }
        if (fVar.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f.r)) {
            return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_MEDIA_FILE_UNKNOWN_MEDIA_FETCH_ERROR;
        }
        if (fVar.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f.e)) {
            return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_MEDIA_FILE_CLIENT_HTTP_ERROR;
        }
        if (fVar.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f.f1732h)) {
            return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_MEDIA_FILE_SERVER_HTTP_ERROR;
        }
        if (fVar.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f.n)) {
            return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_MEDIA_FILE_NO_NETWORK_HTTP_ERROR;
        }
        if (fVar.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f.k)) {
            return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_MEDIA_FILE_INVALID_URL_ERROR;
        }
        if (fVar.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f.o)) {
            return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_MEDIA_FILE_NOT_FOUND_ERROR;
        }
        if (fVar.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f.q)) {
            return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_MEDIA_FILE_UNKNOWN_HOST_HTTP_ERROR;
        }
        if (fVar.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f.f1733i)) {
            return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_MEDIA_FILE_SOCKET_HTTP_ERROR;
        }
        if (fVar.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f.j)) {
            return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_MEDIA_FILE_HTTP_SSL_ERROR;
        }
        if (fVar.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f.m)) {
            return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_MEDIA_FILE_TIMEOUT_ERROR;
        }
        if (fVar.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f.l)) {
            return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_MEDIA_NUMBER_PARSE_ERROR;
        }
        l2c.g();
        return null;
    }

    public static final m b(Context context) {
        context.getClass();
        return new m((q) r.a.getValue(), com.moloco.sdk.service_locator.g.b(), com.moloco.sdk.service_locator.g.a(), t.a(), (y) com.moloco.sdk.service_locator.e.e.getValue(), com.moloco.sdk.service_locator.j.a(), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.r(context));
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003  */
    public static final Double c(w wVar, double d, Long l) {
        Double dValueOf;
        Double dValueOf2;
        if (l == null) {
            dValueOf2 = null;
        } else {
            Integer num = wVar.f;
            Integer num2 = wVar.g;
            if (num != null) {
                dValueOf = Double.valueOf(num.intValue());
            } else {
                Integer num3 = wVar.f1821h;
                dValueOf = (num3 == null || num2 == null) ? null : Double.valueOf(((double) (num3.intValue() - num2.intValue())) / 2.0d);
            }
            if (dValueOf != null) {
                dValueOf2 = Double.valueOf((dValueOf.doubleValue() / 8192.0d) * (l.longValue() / 1000.0d));
            } else {
                dValueOf2 = null;
            }
        }
        if (dValueOf2 != null) {
            return Double.valueOf(dValueOf2.doubleValue() - d);
        }
        return null;
    }

    public static final Double d(Integer num, Integer num2, Integer num3, Integer num4) {
        if (num == null || num.intValue() == 0 || num2 == null || num2.intValue() == 0 || num3 == null || num3.intValue() == 0 || num4 == null || num4.intValue() == 0) {
            return null;
        }
        return Double.valueOf((((double) num.intValue()) * ((double) num2.intValue())) - (((double) num3.intValue()) * ((double) num4.intValue())));
    }

    public static final Pair e(Double d, Double d2) {
        if (d == null || d2 == null) {
            return new Pair(Boolean.valueOf(d != null), Boolean.valueOf(d2 != null));
        }
        if (d.doubleValue() == d2.doubleValue()) {
            Boolean bool = Boolean.TRUE;
            return new Pair(bool, bool);
        }
        if (Math.abs(d.doubleValue()) == Math.abs(d2.doubleValue())) {
            return new Pair(Boolean.valueOf(d.doubleValue() < 0.0d), Boolean.valueOf(d2.doubleValue() < 0.0d));
        }
        return Double.compare(Math.abs(d.doubleValue()), Math.abs(d2.doubleValue())) < 0 ? new Pair(Boolean.TRUE, Boolean.FALSE) : new Pair(Boolean.FALSE, Boolean.TRUE);
    }

    public static final void f(Activity activity, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m mVar, Function2 function2, v vVar, al1 al1Var, int i2) {
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(1851234025);
        int i3 = (dVar.e(activity) ? 4 : 2) | i2 | (dVar.e(mVar) ? 32 : 16) | (dVar.e(function2) ? 256 : 128) | (dVar.e(vVar) ? VttCssStyle.STYLE_HAS_SHADOW_WIDTH : 1024);
        if ((i3 & 1171) == 1170 && dVar.x()) {
            dVar.J();
        } else {
            dVar.L();
            if ((i2 & 1) != 0 && !dVar.w()) {
                dVar.J();
            }
            dVar.q();
            dVar.O(1546094614);
            dVar.O(1546093340);
            boolean zE = dVar.e(function2) | dVar.e(mVar);
            Object objF = dVar.F();
            ck6 ck6Var = zk1.a;
            if (zE || objF == ck6Var) {
                objF = new t3b(12, function2, mVar);
                dVar.V(objF);
            }
            int i4 = 0;
            dVar.p(false);
            androidx.compose.ui.viewinterop.b.a((Function1) objF, null, null, dVar, 0, 6);
            Unit unit = Unit.a;
            dVar.O(1546095379);
            if (vVar != null) {
                ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b) vVar).b(hw6.S(dVar, 1040652088, new c(i4)), dVar, ((i3 >> 6) & 112) | 6);
            }
            dVar.p(false);
            dVar.p(false);
            dVar.O(1546097303);
            boolean zE2 = dVar.e(mVar);
            Object objF2 = dVar.F();
            if (zE2 || objF2 == ck6Var) {
                objF2 = new c.b(mVar);
                dVar.V(objF2);
            }
            dVar.p(false);
            androidx.activity.compose.a.a(false, (Function0) ((KFunction) objF2), dVar, 0, 1);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.m(activity, dVar, i3 & 14);
        }
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new le1(activity, mVar, function2, vVar, i2, 7);
        }
    }

    public static /* synthetic */ void g(s sVar, List list, x xVar, int i2) {
        if ((i2 & 2) != 0) {
            xVar = null;
        }
        sVar.a(list, xVar, null, null);
    }

    public static void h(s sVar, List list, ArrayList arrayList, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i iVar, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f fVar) {
        sVar.getClass();
        list.getClass();
        iVar.getClass();
        fVar.getClass();
        if (list.isEmpty()) {
            return;
        }
        ki1.C(sVar.b, null, null, new m.a(list, iVar, fVar, sVar, arrayList, null, null, null, null), 3);
    }

    public static final int i(i0 i0Var) {
        if (i0Var instanceof f0) {
            return 4;
        }
        if (i0Var instanceof h0) {
            return ((h0) i0Var).a.b == com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.i.JS ? 3 : 2;
        }
        if (i0Var instanceof g0) {
            return 1;
        }
        l2c.g();
        return 0;
    }

    public static final Double j(Integer num, Integer num2, Integer num3, Integer num4) {
        if (num == null || num.intValue() == 0 || num2 == null || num2.intValue() == 0 || num3 == null || num3.intValue() == 0 || num4 == null || num4.intValue() == 0) {
            return null;
        }
        return Double.valueOf((((double) num.intValue()) / ((double) num2.intValue())) - (((double) num3.intValue()) / ((double) num4.intValue())));
    }
}
