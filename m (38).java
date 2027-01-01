package com.moloco.sdk.internal.publisher;

import android.content.Context;
import com.moloco.sdk.internal.ortb.model.c1;
import com.moloco.sdk.internal.ortb.model.k1;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.o0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h1;
import defpackage.abc;
import defpackage.b46;
import defpackage.b54;
import defpackage.c33;
import defpackage.d33;
import defpackage.l2c;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.rv;
import defpackage.t76;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class m {
    public final Map a;
    public final long b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final /* synthetic */ class a extends FunctionReferenceImpl implements b54 {
        public static final a a = new a();

        public a() {
            super(8, w.class, "createXenossAggregatedBanner", "createXenossAggregatedBanner(Landroid/content/Context;Lcom/moloco/sdk/xenoss/sdkdevkit/android/core/services/CustomUserEventBuilderService;Lcom/moloco/sdk/internal/ortb/model/Bid;Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/ExternalLinkHandler;Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/Watermark;Lcom/moloco/sdk/internal/ViewLifecycleOwner;Lcom/moloco/sdk/internal/services/ClickthroughService;Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/ui/ButtonTracker;)Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/XenossBannerView;", 1);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0057  */
        @Override // defpackage.b54
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m> invoke(Context context, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i iVar, com.moloco.sdk.internal.ortb.model.z zVar, o0 o0Var, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v vVar, com.moloco.sdk.internal.b bVar, com.moloco.sdk.internal.services.w wVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.p pVar) {
            float fFloatValue;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.n nVar;
            c1 c1Var;
            Float f;
            c1 c1Var2;
            context.getClass();
            iVar.getClass();
            zVar.getClass();
            o0Var.getClass();
            vVar.getClass();
            bVar.getClass();
            wVar.getClass();
            pVar.getClass();
            com.moloco.sdk.internal.ortb.model.b0 b0Var = zVar.d;
            com.moloco.sdk.internal.ortb.model.d dVar = b0Var.a;
            k1 k1Var = b0Var.c;
            boolean zB = (k1Var == null || (c1Var2 = k1Var.b) == null) ? false : Intrinsics.b(c1Var2.c, Boolean.TRUE);
            k1 k1Var2 = b0Var.c;
            if (k1Var2 == null || (c1Var = k1Var2.b) == null || (f = c1Var.d) == null) {
                fFloatValue = 0.1f;
            } else {
                float fFloatValue2 = f.floatValue();
                if (0.0f > fFloatValue2 || fFloatValue2 > 1.0f) {
                    f = null;
                }
                if (f != null) {
                    fFloatValue = f.floatValue();
                } else {
                    fFloatValue = 0.1f;
                }
            }
            Integer num = zVar.g;
            int iB = num != null ? h1.b(num.intValue()) : 0;
            Integer num2 = zVar.f1645h;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.l lVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.l(zB, iB, fFloatValue, num2 != null ? h1.b(num2.intValue()) : 0);
            if (w.j(zVar)) {
                nVar = dVar != null ? com.moloco.sdk.internal.r.g(dVar, lVar) : com.moloco.sdk.internal.r.g((com.moloco.sdk.internal.ortb.model.d) com.moloco.sdk.internal.r.a.getValue(), lVar);
            } else if (dVar != null) {
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.k kVarB = com.moloco.sdk.internal.r.b(dVar, true);
                nVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.n(com.moloco.sdk.internal.r.e(dVar, true, lVar), kVarB, kVarB);
            } else {
                com.moloco.sdk.internal.ortb.model.d dVar2 = (com.moloco.sdk.internal.ortb.model.d) com.moloco.sdk.internal.r.a.getValue();
                dVar2.getClass();
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.k kVarB2 = com.moloco.sdk.internal.r.b(dVar2, true);
                nVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.n(com.moloco.sdk.internal.r.e(dVar2, true, lVar), kVarB2, kVarB2);
            }
            pa2 pa2Var = ow2.a;
            return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b(context, iVar, zVar, nVar, o0Var, vVar, bVar, abc.b(b46.a.plus(rv.b())), wVar, pVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t, v> {
        public static final b a = new b();

        public b() {
            super(1, w.class, "createXenossAggregatedAdShowListener", "createXenossAggregatedAdShowListener(Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/VastAdShowListener;)Lcom/moloco/sdk/internal/publisher/BannerKt$createXenossAggregatedAdShowListener$1;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final v invoke(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t tVar) {
            tVar.getClass();
            return new v(tVar);
        }
    }

    public m() {
        long jP0;
        t[] tVarArrValues = t.values();
        int iB = t76.b(tVarArrValues.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB < 16 ? 16 : iB);
        for (t tVar : tVarArrValues) {
            switch (l.a[tVar.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                    jP0 = rv.p0(5, DurationUnit.SECONDS);
                    break;
                case 6:
                case 7:
                case 8:
                case 9:
                    jP0 = rv.p0(15, DurationUnit.SECONDS);
                    break;
                default:
                    l2c.g();
                    throw null;
            }
            linkedHashMap.put(tVar, new d33(jP0));
        }
        long jP1 = rv.p0(5, DurationUnit.SECONDS);
        this.a = linkedHashMap;
        this.b = jP1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.b(this.a, mVar.a) && d33.e(this.b, mVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        c33 c33Var = d33.b;
        return Long.hashCode(this.b) + iHashCode;
    }

    public final String toString() {
        return "AdCreatorConfiguration(adTimeouts=" + this.a + ", defaultTimeoutDuration=" + ((Object) d33.l(this.b)) + ')';
    }
}
