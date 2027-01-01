package com.moloco.sdk.internal.publisher;

import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Trace;
import androidx.compose.ui.graphics.painter.a;
import androidx.compose.ui.unit.LayoutDirection;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.facebook.internal.g1;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.internal.n0;
import com.moloco.sdk.internal.ortb.model.c1;
import com.moloco.sdk.internal.ortb.model.k1;
import com.moloco.sdk.internal.ortb.model.m0;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.AdShowListener;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.A$b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.A$c;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.H$b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.K$c;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.P$b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidActivity;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.o0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.p0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.q0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.s0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.a.d;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.fullscreen.FullscreenWebviewActivity;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a;
import com.newleaf.app.android.victor.R;
import defpackage.abc;
import defpackage.al1;
import defpackage.b03;
import defpackage.b46;
import defpackage.bm6;
import defpackage.bs3;
import defpackage.cg9;
import defpackage.d94;
import defpackage.de1;
import defpackage.dv9;
import defpackage.e62;
import defpackage.gga;
import defpackage.hw6;
import defpackage.ij6;
import defpackage.in7;
import defpackage.j2b;
import defpackage.j7b;
import defpackage.js1;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.la6;
import defpackage.m55;
import defpackage.mk3;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.pq1;
import defpackage.rv;
import defpackage.st1;
import defpackage.to8;
import defpackage.uj0;
import defpackage.uq1;
import defpackage.v09;
import defpackage.v10;
import defpackage.ws1;
import defpackage.xe2;
import defpackage.xi7;
import defpackage.xk1;
import defpackage.xq1;
import defpackage.yt9;
import defpackage.yz0;
import defpackage.yz2;
import defpackage.zg9;
import defpackage.zl6;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class w {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<com.moloco.sdk.internal.ortb.model.z, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h> {
        public b(Object obj) {
            super(1, obj, i0.class, "recreateXenossAd", "recreateXenossAd(Lcom/moloco/sdk/internal/ortb/model/Bid;)Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/AdLoad;", 0);
        }

        /* JADX WARN: Code duplicated, block: B:40:0x0099  */
        /* JADX WARN: Code duplicated, block: B:51:0x00b8  */
        /* JADX WARN: Code duplicated, block: B:53:0x00c1  */
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h invoke(com.moloco.sdk.internal.ortb.model.z zVar) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.a aVar;
            m0 m0Var;
            float fFloatValue;
            long jLongValue;
            Long l;
            Float f;
            c1 c1Var;
            Boolean bool;
            zVar.getClass();
            i0 i0Var = (i0) this.receiver;
            com.facebook.react.d dVar = i0Var.f1666h;
            com.moloco.sdk.acm.recorder.b bVar = i0Var.l;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar2 = i0Var.j;
            com.moloco.sdk.internal.services.events.a aVar2 = i0Var.c;
            p0 p0Var = i0Var.f;
            Context context = i0Var.a;
            i0Var.b(null);
            com.moloco.sdk.internal.ortb.model.b0 b0Var = zVar.d;
            String str = zVar.c;
            String str2 = zVar.a;
            k1 k1Var = b0Var.c;
            com.moloco.sdk.internal.ortb.model.d dVar2 = b0Var.a;
            com.moloco.sdk.internal.ortb.model.i iVar = b0Var.d;
            if (!(k1Var != null ? Intrinsics.b(k1Var.a, Boolean.TRUE) : false)) {
                i0Var.q = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.n) i0Var.g.invoke(dVar2);
                i0Var.r = dVar2 != null ? dVar2.g : null;
                bVar.getClass();
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.c0 c0Var = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.c0(context, aVar2, zVar, p0Var, bVar2, bVar);
                dVar.a = c0Var;
                dVar.b = iVar;
                dVar.c = str != null ? new s(str) : null;
                return c0Var;
            }
            k1 k1Var2 = b0Var.c;
            boolean zBooleanValue = (k1Var2 == null || (c1Var = k1Var2.b) == null || (bool = c1Var.a) == null) ? true : bool.booleanValue();
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j jVarA = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.g0.a(str2);
            com.moloco.sdk.internal.services.x xVar = new com.moloco.sdk.internal.services.x(p0Var, aVar2);
            jVarA.getClass();
            if (iVar == null || (m0Var = iVar.k) == null) {
                aVar = null;
            } else {
                com.moloco.sdk.internal.ortb.model.k0 k0Var = m0Var.b;
                String str3 = m0Var.a;
                if (str3 == null) {
                    aVar = null;
                } else {
                    String str4 = !StringsKt.V(str3) ? str3 : null;
                    if (str4 == null) {
                        aVar = null;
                    } else {
                        String lowerCase = jVarA.name().toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        if (k0Var == null || (f = k0Var.a) == null) {
                            fFloatValue = 0.9f;
                        } else {
                            if (f.floatValue() <= 0.0f) {
                                f = null;
                            }
                            if (f != null) {
                                fFloatValue = f.floatValue();
                            } else {
                                fFloatValue = 0.9f;
                            }
                        }
                        float f2 = fFloatValue;
                        if (k0Var == null || (l = k0Var.b) == null) {
                            jLongValue = 1500;
                        } else {
                            if (l.longValue() <= 0) {
                                l = null;
                            }
                            if (l != null) {
                                jLongValue = l.longValue();
                            } else {
                                jLongValue = 1500;
                            }
                        }
                        aVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.a(str4, lowerCase, f2, jLongValue);
                    }
                }
            }
            bVar.getClass();
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.m mVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.m(context, str2, xVar, bVar2, com.moloco.sdk.service_locator.h.a(), com.moloco.sdk.service_locator.j.b(), bVar, zBooleanValue, aVar);
            dVar.a = mVar;
            dVar.b = iVar;
            dVar.c = str != null ? new s(str) : null;
            return mVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.FullscreenAdImpl$listenToAdDisplayState$1$1", f = "FullscreenAdImpl.kt", i = {}, l = {280, 282}, m = "invokeSuspend", n = {}, s = {})
    public final class c extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f b;
        public final /* synthetic */ com.moloco.sdk.internal.publisher.a c;
        public final /* synthetic */ i0 d;

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @DebugMetadata(c = "com.moloco.sdk.internal.publisher.FullscreenAdImpl$listenToAdDisplayState$1$1$1", f = "FullscreenAdImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
            public int a;
            public /* synthetic */ boolean b;

            public a(Continuation<? super a> continuation) {
                super(2, continuation);
            }

            public final Object a(boolean z, Continuation<? super Boolean> continuation) {
                return ((a) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(continuation);
                aVar.b = ((Boolean) obj).booleanValue();
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a(((Boolean) obj).booleanValue(), (Continuation) obj2);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                m55.getCOROUTINE_SUSPENDED();
                if (this.a == 0) {
                    kotlin.b.b(obj);
                    return Boxing.boxBoolean(this.b);
                }
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @DebugMetadata(c = "com.moloco.sdk.internal.publisher.FullscreenAdImpl$listenToAdDisplayState$1$1$2", f = "FullscreenAdImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
            public int a;
            public /* synthetic */ boolean b;

            public b(Continuation<? super b> continuation) {
                super(2, continuation);
            }

            public final Object a(boolean z, Continuation<? super Boolean> continuation) {
                return ((b) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(continuation);
                bVar.b = ((Boolean) obj).booleanValue();
                return bVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a(((Boolean) obj).booleanValue(), (Continuation) obj2);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                m55.getCOROUTINE_SUSPENDED();
                if (this.a == 0) {
                    kotlin.b.b(obj);
                    return Boxing.boxBoolean(!this.b);
                }
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f fVar, com.moloco.sdk.internal.publisher.a aVar, i0 i0Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.b = fVar;
            this.c = aVar;
            this.d = i0Var;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((c) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.b, this.c, this.d, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0055, code lost:
        
            if (kotlinx.coroutines.flow.e.k(r7, r1, r6) == r0) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
                int r1 = r6.a
                r2 = 6
                r3 = 1
                r4 = 2
                r5 = 0
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r4) goto L14
                kotlin.b.b(r7)
                goto L58
            L14:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j2b.h(r6)
                return r5
            L1a:
                kotlin.b.b(r7)
                goto L35
            L1e:
                kotlin.b.b(r7)
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f r7 = r6.b
                cv9 r7 = r7.l()
                com.moloco.sdk.internal.publisher.w$c$a r1 = new com.moloco.sdk.internal.publisher.w$c$a
                r1.<init>(r5)
                r6.a = r3
                java.lang.Object r7 = kotlinx.coroutines.flow.e.k(r7, r1, r6)
                if (r7 != r0) goto L35
                goto L57
            L35:
                com.moloco.sdk.internal.publisher.a r7 = r6.c
                if (r7 == 0) goto L44
                com.moloco.sdk.internal.publisher.i0 r1 = r6.d
                java.lang.String r1 = r1.d
                com.moloco.sdk.publisher.MolocoAd r1 = com.moloco.sdk.publisher.MolocoAdKt.createAdInfo$default(r1, r5, r5, r2, r5)
                r7.e(r1, r5)
            L44:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f r7 = r6.b
                cv9 r7 = r7.l()
                com.moloco.sdk.internal.publisher.w$c$b r1 = new com.moloco.sdk.internal.publisher.w$c$b
                r1.<init>(r5)
                r6.a = r4
                java.lang.Object r7 = kotlinx.coroutines.flow.e.k(r7, r1, r6)
                if (r7 != r0) goto L58
            L57:
                return r0
            L58:
                com.moloco.sdk.internal.publisher.a r7 = r6.c
                if (r7 == 0) goto L67
                com.moloco.sdk.internal.publisher.i0 r6 = r6.d
                java.lang.String r6 = r6.d
                com.moloco.sdk.publisher.MolocoAd r6 = com.moloco.sdk.publisher.MolocoAdKt.createAdInfo$default(r6, r5, r5, r2, r5)
                r7.onAdHidden(r6)
            L67:
                kotlin.Unit r6 = kotlin.Unit.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.w.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.FullscreenAdImpl$load$1", f = "FullscreenAdImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class d extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ i0 b;
        public final /* synthetic */ String c;
        public final /* synthetic */ AdLoad.Listener d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(i0 i0Var, String str, AdLoad.Listener listener, Continuation<? super d> continuation) {
            super(2, continuation);
            this.b = i0Var;
            this.c = str;
            this.d = listener;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((d) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.b, this.c, this.d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            this.b.p.load(this.c, this.d);
            return Unit.a;
        }
    }

    public static final int a(Context context) {
        context.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.mlcColorPrimary});
        typedArrayObtainStyledAttributes.getClass();
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(0);
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (zHasValue) {
            return color;
        }
        TypedArray typedArrayObtainStyledAttributes2 = new xq1(context, R.style.Theme_Moloco).obtainStyledAttributes(new int[]{R.attr.mlcColorPrimary});
        typedArrayObtainStyledAttributes2.getClass();
        boolean zHasValue2 = typedArrayObtainStyledAttributes2.hasValue(0);
        int color2 = typedArrayObtainStyledAttributes2.getColor(0, 0);
        typedArrayObtainStyledAttributes2.recycle();
        return zHasValue2 ? color2 : pq1.getColor(context, R.color.moloco_primary);
    }

    public static final Context b(Context context) {
        if (context != null) {
            com.facebook.appevents.m.b = context.getApplicationContext();
        }
        Context context2 = com.facebook.appevents.m.b;
        if (context2 != null) {
            return context2;
        }
        Intrinsics.h("value");
        throw null;
    }

    public static final androidx.compose.runtime.internal.a c(uj0 uj0Var, xi7 xi7Var, long j, long j2, long j3, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.x xVar, com.moloco.sdk.internal.ortb.model.i0 i0Var, al1 al1Var, int i2) throws XmlPullParserException, IOException {
        xi7 xi7Var2;
        androidx.compose.runtime.d dVar;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.x xVarE;
        androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var;
        dVar2.O(1043664790);
        uj0 uj0Var2 = (i2 & 1) != 0 ? mk3.j : uj0Var;
        if ((i2 & 2) != 0) {
            v09 v09Var = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.d;
            xi7Var2 = new xi7(4.0f, 4.0f, 4.0f, 4.0f);
        } else {
            xi7Var2 = xi7Var;
        }
        long jB = (i2 & 4) != 0 ? ((de1) dVar2.j(androidx.compose.material.b.a)).b() : j;
        long j4 = (i2 & 8) != 0 ? com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.b : j2;
        long j5 = (i2 & 16) != 0 ? com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.a : j3;
        if ((i2 & 32) != 0) {
            xVarE = e(null, 0L, 0L, dVar2, 15);
            dVar = dVar2;
        } else {
            dVar = dVar2;
            xVarE = xVar;
        }
        androidx.compose.runtime.internal.a aVarC = com.facebook.appevents.i.c(uj0Var2, xi7Var2, jB, j4, j5, xVarE, a$a$c$a.SKIP, (i2 & 128) != 0 ? null : i0Var, dVar);
        dVar.p(false);
        return aVarC;
    }

    public static final n d(Context context, com.moloco.sdk.internal.services.p pVar, com.moloco.sdk.internal.services.events.a aVar, String str, boolean z, p0 p0Var, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar, e62 e62Var, com.moloco.sdk.internal.b bVar2, com.moloco.sdk.internal.z zVar, com.moloco.sdk.internal.services.x xVar, com.moloco.sdk.acm.recorder.b bVar3, s0 s0Var, AdFormatType adFormatType) {
        str.getClass();
        bVar3.getClass();
        adFormatType.getClass();
        return new n(context, pVar, aVar, str, z, p0Var, m.a.a, m.b.a, bVar, e62Var, bVar2, zVar, xVar, bVar3, s0Var, adFormatType);
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.v e(androidx.compose.ui.graphics.painter.a aVar, long j, long j2, al1 al1Var, int i2) throws XmlPullParserException, IOException {
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.O(-571269297);
        if ((i2 & 1) != 0) {
            aVar = in7.B0(dVar, R.drawable.ic_round_skip_next_24);
        }
        androidx.compose.ui.graphics.painter.a aVar2 = aVar;
        if ((i2 & 2) != 0) {
            j = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.b;
        }
        long j3 = j;
        v09 v09Var = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.d;
        if ((i2 & 8) != 0) {
            j2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.c;
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.v vVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.v(aVar2, "Skip", j3, v09Var, j2);
        dVar.p(false);
        return vVar;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0093  */
    /* JADX WARN: Code duplicated, block: B:65:0x0231  */
    /* JADX WARN: Code duplicated, block: B:66:0x0239  */
    /* JADX WARN: Code duplicated, block: B:68:0x023f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0253  */
    /* JADX WARN: Code duplicated, block: B:72:0x025b  */
    /* JADX WARN: Code duplicated, block: B:73:0x026a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.n] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v4, types: [T, android.webkit.WebView, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.a] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v5, types: [T, uq1, ws1] */
    public static final Object f(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.i0 i0Var, Context context, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i iVar, o0 o0Var, int i2, int i3, Function0 function0, Function1 function1, boolean z, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.l lVar, ContinuationImpl continuationImpl) {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.l.a aVar;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.r rVar;
        Ref$ObjectRef ref$ObjectRef;
        Context context2;
        com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i iVar2;
        o0 o0Var2;
        Function0 function2;
        Function1 function3;
        boolean z2;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.l lVar2;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.i0 i0Var2;
        Ref$ObjectRef ref$ObjectRef2;
        Ref$ObjectRef ref$ObjectRef3;
        Ref$ObjectRef ref$ObjectRef4;
        Integer num;
        Ref$ObjectRef ref$ObjectRef5;
        Ref$ObjectRef ref$ObjectRef6;
        Ref$ObjectRef ref$ObjectRef7;
        String strL;
        ?? r2;
        String str;
        String str2;
        ?? r3;
        Integer numBoxInt;
        if (continuationImpl instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.l.a) {
            aVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.l.a) continuationImpl;
            int i4 = aVar.k;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                aVar.k = i4 - Integer.MIN_VALUE;
            } else {
                aVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.l.a(continuationImpl);
            }
        } else {
            aVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.l.a(continuationImpl);
        }
        Object obj = aVar.j;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i5 = aVar.k;
        if (i5 == 0) {
            kotlin.b.b(obj);
            i0Var.getClass();
            if (i0Var instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.h0) {
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.c0 c0Var = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.h0) i0Var).a;
                if (c0Var.b == com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.i.Image) {
                    rVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.r(c0Var.a, i2, i3);
                } else {
                    rVar = null;
                }
            } else {
                rVar = null;
            }
            if (rVar != null) {
                return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.t(rVar, null);
            }
            ref$ObjectRef = new Ref$ObjectRef();
            pa2 pa2Var = ow2.a;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.l.b bVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.l.b(ref$ObjectRef, i0Var, null);
            aVar.a = i0Var;
            context2 = context;
            aVar.b = context2;
            iVar2 = iVar;
            aVar.c = iVar2;
            o0Var2 = o0Var;
            aVar.d = o0Var2;
            function2 = function0;
            aVar.e = function2;
            function3 = function1;
            aVar.f = function3;
            aVar.g = lVar;
            aVar.f1866h = ref$ObjectRef;
            z2 = z;
            aVar.f1867i = z2;
            aVar.k = 1;
            if (ki1.S(pa2Var, bVar, aVar) != coroutine_suspended) {
                lVar2 = lVar;
                i0Var2 = i0Var;
            }
            return coroutine_suspended;
        }
        if (i5 == 1) {
            boolean z3 = aVar.f1867i;
            ref$ObjectRef = (Ref$ObjectRef) aVar.f1866h;
            lVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.l) aVar.g;
            Function1 function4 = (Function1) aVar.f;
            Function0 function5 = (Function0) aVar.e;
            o0Var2 = (o0) aVar.d;
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i iVar3 = (com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i) aVar.c;
            Context context3 = (Context) aVar.b;
            i0Var2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.i0) aVar.a;
            kotlin.b.b(obj);
            function3 = function4;
            context2 = context3;
            function2 = function5;
            iVar2 = iVar3;
            z2 = z3;
        } else {
            if (i5 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef7 = (Ref$ObjectRef) aVar.c;
            ref$ObjectRef6 = (Ref$ObjectRef) aVar.b;
            ref$ObjectRef5 = (Ref$ObjectRef) aVar.a;
            kotlin.b.b(obj);
            num = null;
        }
        if (obj instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d) {
            Ref$ObjectRef ref$ObjectRef8 = ref$ObjectRef5;
            r3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d) obj;
            ref$ObjectRef2 = ref$ObjectRef8;
            ref$ObjectRef4 = ref$ObjectRef7;
            ref$ObjectRef3 = ref$ObjectRef6;
        } else {
            ref$ObjectRef4 = ref$ObjectRef7;
            ref$ObjectRef2 = ref$ObjectRef5;
            ref$ObjectRef3 = ref$ObjectRef6;
            r3 = num;
        }
        if (r3 != 0) {
            LinkedHashMap linkedHashMap = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.v.a;
            int iHashCode = r3.hashCode();
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.v.a.put(Integer.valueOf(iHashCode), r3);
            numBoxInt = Boxing.boxInt(iHashCode);
        } else {
            numBoxInt = num;
        }
        return numBoxInt != null ? new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.t(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.q(numBoxInt.intValue()), new com.moloco.sdk.internal.publisher.nativead.e(numBoxInt, ref$ObjectRef2, ref$ObjectRef3, ref$ObjectRef4)) : num;
        ref$ObjectRef2 = new Ref$ObjectRef();
        ref$ObjectRef3 = new Ref$ObjectRef();
        ref$ObjectRef4 = new Ref$ObjectRef();
        String str3 = (String) ref$ObjectRef.element;
        if (str3 != null) {
            com.moloco.sdk.service_locator.i iVar4 = new com.moloco.sdk.service_locator.i(20);
            com.moloco.sdk.service_locator.i iVar5 = new com.moloco.sdk.service_locator.i(21);
            pa2 pa2Var2 = ow2.a;
            uq1 uq1VarB = abc.b(b46.a);
            context2.getClass();
            ?? nVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.n(context2, str3, iVar4, iVar5, function2, function3, o0Var2, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.i(context2, uq1VarB, z2), lVar2);
            ref$ObjectRef2.element = nVar;
            aVar.a = ref$ObjectRef2;
            aVar.b = ref$ObjectRef3;
            aVar.c = ref$ObjectRef4;
            num = null;
            aVar.d = null;
            aVar.e = null;
            aVar.f = null;
            aVar.g = null;
            aVar.f1866h = null;
            aVar.k = 2;
            Object objH = nVar.h(aVar);
            if (objH != coroutine_suspended) {
                ref$ObjectRef5 = ref$ObjectRef2;
                ref$ObjectRef6 = ref$ObjectRef3;
                obj = objH;
                ref$ObjectRef7 = ref$ObjectRef4;
                if (obj instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d) {
                    Ref$ObjectRef ref$ObjectRef9 = ref$ObjectRef5;
                    r3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d) obj;
                    ref$ObjectRef2 = ref$ObjectRef9;
                    ref$ObjectRef4 = ref$ObjectRef7;
                    ref$ObjectRef3 = ref$ObjectRef6;
                } else {
                    ref$ObjectRef4 = ref$ObjectRef7;
                    ref$ObjectRef2 = ref$ObjectRef5;
                    ref$ObjectRef3 = ref$ObjectRef6;
                    r3 = num;
                }
            }
            return coroutine_suspended;
        }
        Context applicationContext = context2.getApplicationContext();
        applicationContext.getClass();
        ?? aVar2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.a(applicationContext, new com.moloco.sdk.internal.services.x(o0Var2, iVar2), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.q(), false, 50);
        ref$ObjectRef3.element = aVar2;
        pa2 pa2Var3 = ow2.a;
        ?? B = abc.b(b46.a);
        ref$ObjectRef4.element = B;
        kotlinx.coroutines.flow.e.o(new bs3(aVar2.getClickthroughEvent(), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.l.d(function2, null), 1), B);
        ki1.C(B, null, null, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.l.e(aVar2, function3, null), 3);
        i0Var2.getClass();
        if (i0Var2 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.h0) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.c0 c0Var2 = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.h0) i0Var2).a;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.i iVar6 = c0Var2.b;
            String str4 = c0Var2.a;
            int i6 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.x.a[iVar6.ordinal()];
            if (i6 == 1) {
                str = "<html><head></head><body style=\"margin:0;padding:0\"><img src=\"";
                str2 = "\" width=\"100%\" style=\"max-width:100%;max-height:100%;\" /></body></html>";
            } else {
                if (i6 != 2) {
                    l2c.g();
                    return null;
                }
                str = "<script src=\"";
                str2 = "\"></script>";
            }
            strL = yz0.h(str, str4, str2);
        } else if (i0Var2 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.f0) {
            strL = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.f0) i0Var2).a.a;
        } else {
            if (!(i0Var2 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.g0)) {
                l2c.g();
                return null;
            }
            strL = dv9.l(new StringBuilder("<iframe frameborder=\"0\" scrolling=\"no\" marginheight=\"0\" marginwidth=\"0\" style=\"border: 0px; margin: 0px;\" width=100% height=100% src=\""), ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.g0) i0Var2).a.a, "\"></iframe>");
        }
        try {
            aVar2.getHtmlCssFixer().getClass();
            try {
                aVar2.loadDataWithBaseURL("https://appassets.androidplatform.net", "\n        <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0, user-scalable=no\"> \n        <style> body { margin:0; padding:0; overflow:hidden; } </style>\n        ".concat(strL), "text/html", "utf-8", null);
                r2 = aVar2;
            } catch (Exception e) {
                e = e;
                aVar2 = aVar2;
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "BaseWebView", e.toString(), e, false, 8, null);
                r2 = aVar2;
            }
        } catch (Exception e2) {
            e = e2;
        }
        num = null;
        r3 = r2;
        if (r3 != 0) {
            LinkedHashMap linkedHashMap2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.v.a;
            int iHashCode2 = r3.hashCode();
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.v.a.put(Integer.valueOf(iHashCode2), r3);
            numBoxInt = Boxing.boxInt(iHashCode2);
        } else {
            numBoxInt = num;
        }
        if (numBoxInt != null) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:94:0x0191  */
    public static final void g(final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.x xVar, final bm6 bm6Var, final Function0 function0, final boolean z, final long j, final long j2, final long j3, final com.moloco.sdk.internal.ortb.model.i0 i0Var, final Function0 function1, al1 al1Var, final int i2) {
        int i3;
        androidx.compose.runtime.d dVar;
        xVar.getClass();
        function0.getClass();
        function1.getClass();
        androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var;
        dVar2.P(1730954989);
        if ((i2 & 6) == 0) {
            i3 = (dVar2.e(xVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= dVar2.e(bm6Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= dVar2.e(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= dVar2.f(z) ? VttCssStyle.STYLE_HAS_SHADOW_WIDTH : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= dVar2.d(j) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= dVar2.d(j2) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= dVar2.d(j3) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= dVar2.e(i0Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= dVar2.e(function1) ? 67108864 : 33554432;
        }
        int i4 = i3;
        if ((i4 & 38347923) == 38347922 && dVar2.x()) {
            dVar2.J();
            dVar = dVar2;
        } else {
            dVar2.L();
            if ((i2 & 1) != 0 && !dVar2.w()) {
                dVar2.J();
            }
            dVar2.q();
            androidx.compose.foundation.layout.f fVar = androidx.compose.foundation.layout.m.b;
            zl6.a.w(fVar);
            bm6 bm6VarD = androidx.compose.foundation.layout.m.d(fVar, j2);
            uj0 uj0Var = mk3.j;
            dVar2.O(733328855);
            la6 la6VarC = androidx.compose.foundation.layout.d.c(uj0Var, false, dVar2);
            dVar2.O(-1323940314);
            xe2 xe2Var = (xe2) dVar2.j(androidx.compose.ui.platform.h.e);
            LayoutDirection layoutDirection = (LayoutDirection) dVar2.j(androidx.compose.ui.platform.h.k);
            j7b j7bVar = (j7b) dVar2.j(androidx.compose.ui.platform.h.o);
            xk1.Y8.getClass();
            Function0 function2 = androidx.compose.ui.node.a.b;
            androidx.compose.runtime.internal.a aVarA = androidx.compose.ui.layout.c.a(bm6VarD);
            dVar2.Q();
            if (dVar2.O) {
                dVar2.k(function2);
            } else {
                dVar2.Y();
            }
            dVar2.x = false;
            d94.O(dVar2, la6VarC, androidx.compose.ui.node.a.e);
            d94.O(dVar2, xe2Var, androidx.compose.ui.node.a.d);
            d94.O(dVar2, layoutDirection, androidx.compose.ui.node.a.f);
            v10.q(0, aVarA, js1.e(dVar2, j7bVar, androidx.compose.ui.node.a.g, dVar2), dVar2, 2058660585);
            dVar2.O(-2137368960);
            dVar2.O(523924163);
            if (!(xVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.u) || i0Var == null) {
                dVar = dVar2;
            } else {
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.u uVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.u) xVar;
                if (uVar.a) {
                    dVar = dVar2;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0.n(i0Var, uVar.b, uVar.c, function1, dVar, ((i4 >> 21) & 14) | ((i4 >> 15) & 7168));
                } else {
                    dVar = dVar2;
                }
            }
            dVar.p(false);
            androidx.compose.animation.b.d(xVar, bm6Var, null, hw6.S(dVar, 2052010049, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.t(function0, z, j, j2, j3)), dVar, (i4 & 14) | 3072 | (i4 & 112), 4);
            yz0.m(dVar, false, false, true, false);
            dVar.p(false);
        }
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int i5 = i2 | 1;
                    com.moloco.sdk.internal.publisher.w.g(xVar, bm6Var, function0, z, j, j2, j3, i0Var, function1, (al1) obj, i5);
                    return Unit.a;
                }
            };
        }
    }

    public static final void h(final String str, final androidx.compose.ui.graphics.painter.a aVar, final String str2, final long j, final zg9 zg9Var, final long j2, final long j3, final long j4, final boolean z, final boolean z2, final long j5, final Function0 function0, al1 al1Var, final int i2) {
        zg9Var.getClass();
        function0.getClass();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(-2051575724);
        int i3 = i2 | (dVar.e(str) ? 4 : 2) | (dVar.e(aVar) ? 32 : 16) | (dVar.e(str2) ? 256 : 128) | (dVar.d(j) ? VttCssStyle.STYLE_HAS_SHADOW_WIDTH : 1024) | (dVar.e(zg9Var) ? 16384 : 8192) | (dVar.d(j2) ? 131072 : 65536) | (dVar.d(j4) ? 8388608 : 4194304) | (dVar.f(z) ? 67108864 : 33554432) | (dVar.f(z2) ? 536870912 : 268435456);
        int i4 = (dVar.d(j5) ? (char) 4 : (char) 2) | (dVar.e(function0) ? ' ' : (char) 16);
        if ((306783379 & i3) == 306783378 && (i4 & 19) == 18 && dVar.x()) {
            dVar.J();
        } else {
            dVar.L();
            if ((i2 & 1) != 0 && !dVar.w()) {
                dVar.J();
            }
            dVar.q();
            yz2 yz2Var = new yz2(b03.a(j3));
            yz2 yz2Var2 = new yz2(b03.a(j));
            if (yz2Var.compareTo(yz2Var2) < 0) {
                yz2Var = yz2Var2;
            }
            int i5 = i3 >> 9;
            androidx.compose.material.a.d(null, zg9Var, j2, 0L, null, 0.0f, hw6.S(dVar, -1541935208, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.j0(yz2Var.a, str2, function0, z, z2, str, j4, j5, j, aVar)), dVar, (i5 & 112) | 1572864 | (i5 & 896), 57);
        }
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new Function2(str, aVar, str2, j, zg9Var, j2, j3, j4, z, z2, j5, function0, i2) { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.g0
                public final /* synthetic */ String a;
                public final /* synthetic */ a b;
                public final /* synthetic */ String c;
                public final /* synthetic */ long d;
                public final /* synthetic */ zg9 e;
                public final /* synthetic */ long f;
                public final /* synthetic */ long g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ long f1762h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ boolean f1763i;
                public final /* synthetic */ boolean j;
                public final /* synthetic */ long k;
                public final /* synthetic */ Function0 l;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    com.moloco.sdk.internal.publisher.w.h(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.f1762h, this.f1763i, this.j, this.k, this.l, (al1) obj, 1572865);
                    return Unit.a;
                }
            };
        }
    }

    public static final boolean i(com.moloco.sdk.internal.bidtoken.a aVar, long j) {
        aVar.getClass();
        long millis = TimeUnit.SECONDS.toMillis(aVar.a);
        boolean z = j >= millis - 120000;
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        StringBuilder sbR = ij6.r(j, "[sbt] currentTimeInMillis: ", ", expirationTimeMillis: ");
        sbR.append(millis);
        sbR.append(", expiredThresholdMillis: 120000, expired: ");
        sbR.append(z);
        MolocoLogger.debugBuildLog$default(molocoLogger, "ServerBidTokenCache", sbR.toString(), false, 4, null);
        return z;
    }

    public static final boolean j(com.moloco.sdk.internal.ortb.model.z zVar) {
        c1 c1Var;
        zVar.getClass();
        k1 k1Var = zVar.d.c;
        if (k1Var == null || (c1Var = k1Var.b) == null) {
            return false;
        }
        return Intrinsics.b(c1Var.b, Boolean.TRUE);
    }

    public static int k(Context context, float f) {
        context.getClass();
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static void l() {
        synchronized (com.facebook.appevents.k.c()) {
            st1.a.contains(com.facebook.appevents.k.class);
        }
    }

    public static void m(HashMap map) {
        String[] strArr;
        List<String> listSplit;
        ConcurrentHashMap concurrentHashMap = com.facebook.appevents.t.e;
        com.facebook.appevents.t tVar = com.facebook.appevents.t.a;
        if (st1.a.contains(com.facebook.appevents.t.class)) {
            return;
        }
        try {
            if (!com.facebook.appevents.t.c.get()) {
                tVar.b();
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                int length = str2.length() - 1;
                int i2 = 0;
                boolean z = false;
                while (i2 <= length) {
                    boolean z2 = Intrinsics.c(str2.charAt(!z ? i2 : length), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z2) {
                        i2++;
                    } else {
                        z = true;
                    }
                }
                String strL = g1.L(tVar.c(str, str2.subSequence(i2, length + 1).toString()));
                if (concurrentHashMap.containsKey(str)) {
                    String str3 = (String) concurrentHashMap.get(str);
                    if (str3 == null || (listSplit = new Regex(",").split(str3, 0)) == null || (strArr = (String[]) listSplit.toArray(new String[0])) == null) {
                        strArr = new String[0];
                    }
                    Set setC = cg9.c(Arrays.copyOf(strArr, strArr.length));
                    if (setC.contains(strL)) {
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    if (strArr.length == 0) {
                        sb.append(strL);
                    } else if (strArr.length < 5) {
                        sb.append(str3);
                        sb.append(",");
                        sb.append(strL);
                    } else {
                        for (int i3 = 1; i3 < 5; i3++) {
                            sb.append(strArr[i3]);
                            sb.append(",");
                        }
                        sb.append(strL);
                        setC.remove(strArr[0]);
                    }
                    concurrentHashMap.put(str, sb.toString());
                } else {
                    concurrentHashMap.put(str, strL);
                }
            }
            String strC = g1.C(concurrentHashMap);
            if (st1.a.contains(tVar)) {
                return;
            }
            try {
                com.facebook.j0.d().execute(new com.appsflyer.a(strC, 3));
            } catch (Throwable th) {
                st1.a(tVar, th);
            }
        } catch (Throwable th2) {
            st1.a(com.facebook.appevents.t.class, th2);
        }
    }

    public static final void n(int i2, String str) {
        str.getClass();
        if (Build.VERSION.SDK_INT >= 29) {
            gga.d(i2, rv.r0(str));
            return;
        }
        String strR0 = rv.r0(str);
        try {
            if (rv.f4077h == null) {
                rv.f4077h = Trace.class.getMethod("traceCounter", Long.TYPE, String.class, Integer.TYPE);
            }
            rv.f4077h.invoke(null, Long.valueOf(rv.d), strR0, Integer.valueOf(i2));
        } catch (Exception e) {
            rv.Q(e);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.FullscreenAdImpl$show$2", f = "FullscreenAdImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class g extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ AdShowListener b;
        public final /* synthetic */ i0 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(AdShowListener adShowListener, i0 i0Var, Continuation<? super g> continuation) {
            super(2, continuation);
            this.b = adShowListener;
            this.c = i0Var;
        }

        public static final s b(i0 i0Var) {
            return (s) i0Var.f1666h.c;
        }

        public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j c(i0 i0Var) {
            return i0Var.c();
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((g) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f fVar;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.b bVar;
            m55.getCOROUTINE_SUSPENDED();
            Unit unit = null;
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            AdShowListener adShowListener = this.b;
            i0 i0Var = this.c;
            char c = 1;
            char c2 = 1;
            int i2 = 3;
            if (adShowListener != null) {
                i0Var.f1666h.e = new com.facebook.d(adShowListener, i0Var.b, i0Var.c, new f0(i0Var, c2 == true ? 1 : 0), new f0(i0Var, 2), i0Var.f1667i, i0Var.l, new f0(i0Var, i2));
            } else {
                i0Var.f1666h.e = null;
            }
            i0 i0Var2 = this.c;
            com.facebook.react.d dVar = i0Var2.f1666h;
            com.facebook.d dVar2 = (com.facebook.d) dVar.e;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q qVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q) dVar.a;
            if (qVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.m) {
                fVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.m) qVar;
            } else {
                fVar = qVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.c0 ? (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.c0) qVar : null;
            }
            if (fVar == null || !i0Var2.p.k) {
                if (dVar2 != null) {
                    ((com.moloco.sdk.internal.publisher.b) dVar2.b).b(com.moloco.sdk.internal.f0.b(i0Var2.d, MolocoAdError.ErrorType.AD_SHOW_ERROR_NOT_LOADED, com.moloco.sdk.internal.o.AD_SHOW_ERROR_NOT_LOADED, kotlin.collections.b.d()));
                }
                return Unit.a;
            }
            if (((Boolean) fVar.l().getValue()).booleanValue()) {
                if (dVar2 != null) {
                    ((com.moloco.sdk.internal.publisher.b) dVar2.b).b(com.moloco.sdk.internal.f0.b(this.c.d, MolocoAdError.ErrorType.AD_SHOW_ERROR_ALREADY_DISPLAYING, com.moloco.sdk.internal.o.AD_SHOW_ERROR_ALREADY_DISPLAYING, kotlin.collections.b.d()));
                }
                return Unit.a;
            }
            i0 i0Var3 = this.c;
            com.facebook.react.d dVar3 = i0Var3.f1666h;
            yt9 yt9Var = (yt9) dVar3.d;
            if (yt9Var != null) {
                yt9Var.h(null);
            }
            dVar3.d = ki1.C(i0Var3.m, null, null, new c(fVar, dVar2, i0Var3, null), 3);
            if (fVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.m) {
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.m mVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.m) fVar;
                i0 i0Var4 = this.c;
                i0Var4.getClass();
                h0 h0Var = new h0(i0Var4, dVar2);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateFullscreenAd", "fullscreen ad show called", null, false, 12, null);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l lVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l(h0Var, mVar);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar2 = mVar.b;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.a aVar = mVar.j;
                bVar2.a(aVar.d);
                ki1.C(aVar.b, null, null, aVar.new d(lVar, null), 3);
                try {
                    WeakReference weakReference = FullscreenWebviewActivity.y;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0.j(mVar.a, mVar.l, aVar, mVar.c, mVar.n);
                    ki1.C(mVar.d, null, null, new K$c(mVar, lVar, null), 3);
                } catch (Exception e) {
                    if (Build.VERSION.SDK_INT < 36 || !(e instanceof UndeclaredThrowableException)) {
                        MolocoLogger.error$default(MolocoLogger.INSTANCE, "TemplateFullscreenAd", "Failed to start fullscreen activity", e, false, 8, null);
                        throw e;
                    }
                    MolocoLogger.error$default(MolocoLogger.INSTANCE, "TemplateFullscreenAd", "Android16BetaFix - Prevented system-level NPE during startActivity", e, false, 8, null);
                    lVar.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.l.WEBVIEW_FULLSCREEN_ACTIVITY_START_FAILED);
                }
            } else if (fVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.c0) {
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.c0 c0Var = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.c0) fVar;
                i0 i0Var5 = this.c;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.n nVar = i0Var5.q;
                final g0 g0Var = new g0(i0Var5, dVar2);
                nVar.getClass();
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.p pVar = c0Var.f1713i;
                if (pVar != null) {
                    ki1.C(pVar.f, null, null, new P$b(pVar, g0Var, nVar.a, null), 3);
                    Unit unit2 = Unit.a;
                } else {
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.e eVar = c0Var.j;
                    if (eVar != null) {
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.k kVar = nVar.b;
                        q0 q0Var = eVar.d;
                        final int i3 = 0;
                        q0Var.c = new Function0() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.a
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i4 = i3;
                                com.moloco.sdk.internal.publisher.g0 g0Var2 = g0Var;
                                switch (i4) {
                                    case 0:
                                        g0Var2.c();
                                        break;
                                    default:
                                        g0Var2.b();
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        q0Var.d = new com.moloco.sdk.acm.db.b(eVar, 5);
                        eVar.k = g0Var;
                        eVar.l = true;
                        n0 n0Var = eVar.c.g;
                        if (n0Var instanceof l0) {
                            g0Var.a((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d) ((l0) n0Var).a);
                        } else {
                            if (!(n0Var instanceof com.moloco.sdk.internal.m0)) {
                                l2c.g();
                                return null;
                            }
                            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.f fVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.f) ((com.moloco.sdk.internal.m0) n0Var).a;
                            kotlinx.coroutines.flow.b0 b0Var = MraidActivity.D;
                            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.m mVar2 = eVar.e;
                            Context context = eVar.a;
                            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar3 = eVar.b;
                            A$b a$b = new A$b(eVar);
                            A$c a$c = new A$c(eVar);
                            Function0 function0 = q0Var.c;
                            final char c3 = c == true ? 1 : 0;
                            Function0 function1 = new Function0() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.a
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    int i4 = c3;
                                    com.moloco.sdk.internal.publisher.g0 g0Var2 = g0Var;
                                    switch (i4) {
                                        case 0:
                                            g0Var2.c();
                                            break;
                                        default:
                                            g0Var2.b();
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            com.moloco.sdk.acm.db.b bVar4 = new com.moloco.sdk.acm.db.b(g0Var, 6);
                            String str = eVar.f;
                            com.moloco.sdk.acm.recorder.b bVar5 = eVar.g;
                            fVar2.getClass();
                            function0.getClass();
                            bVar5.getClass();
                            if (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.a.a(mVar2)) {
                                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e.f = fVar2;
                                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e.g = bVar3;
                                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e.c = kVar.b;
                                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e.d = kVar.d;
                                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e.e = a$b;
                                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e.a = new WeakReference(mVar2);
                                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e.f1738h = a$c;
                                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e.f1739i = function0;
                                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e.j = function1;
                                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e.k = bVar4;
                                com.moloco.sdk.internal.ortb.model.q qVar2 = kVar.e;
                                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e.l = qVar2 != null ? new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.c(qVar2.a, qVar2.b) : null;
                                com.moloco.sdk.internal.ortb.model.s sVar = kVar.f;
                                if (sVar != null) {
                                    boolean z = sVar.a;
                                    String str2 = sVar.b;
                                    String str3 = sVar.c;
                                    Boolean bool = sVar.d;
                                    bVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.b(true, z, str2, str3, bool != null ? bool.booleanValue() : true);
                                } else {
                                    bVar = null;
                                }
                                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e.m = bVar;
                                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e.n = bVar5;
                                Intent intent = new Intent(context, (Class<?>) MraidActivity.class);
                                intent.putExtra("CLOSE_DELAY_SECONDS", kVar.a);
                                intent.putExtra("DEC_DELAY_SECONDS", kVar.c);
                                if (str != null) {
                                    intent.putExtra("BUNDLE_ID", str);
                                }
                                intent.setFlags(268435456);
                                context.startActivity(intent);
                                kotlinx.coroutines.flow.f0 f0Var = eVar.m;
                                Boolean bool2 = Boolean.TRUE;
                                f0Var.getClass();
                                f0Var.k(null, bool2);
                            } else {
                                g0Var.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d.MRAID_FULLSCREEN_AD_ACTIVITY_SHOW_FAILED_ERROR);
                            }
                        }
                        Unit unit3 = Unit.a;
                    } else {
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.j jVar = c0Var.k;
                        if (jVar != null) {
                            ki1.C(jVar.e, null, null, new H$b(jVar, nVar.c, g0Var, null), 3);
                            unit = Unit.a;
                        }
                        if (unit == null) {
                            g0Var.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.b.FULLSCREEN_AD_SHOW_FAILED_NO_SUPPORTED_TYPE);
                            Unit unit4 = Unit.a;
                        }
                    }
                }
            }
            return Unit.a;
        }

        public static final com.moloco.sdk.internal.ortb.model.i a(i0 i0Var) {
            return (com.moloco.sdk.internal.ortb.model.i) i0Var.f1666h.b;
        }
    }
}
