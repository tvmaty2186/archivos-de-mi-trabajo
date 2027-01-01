package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import androidx.compose.foundation.layout.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.LayoutDirection;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.internal.n0;
import com.moloco.sdk.internal.ortb.model.e1;
import com.moloco.sdk.internal.ortb.model.o0;
import com.moloco.sdk.internal.ortb.model.q0;
import com.moloco.sdk.internal.ortb.model.s0;
import com.moloco.sdk.internal.ortb.model.u0;
import com.moloco.sdk.internal.ortb.model.w0;
import com.moloco.sdk.internal.ortb.model.y0;
import com.moloco.sdk.internal.publisher.nativead.model.c;
import com.moloco.sdk.internal.publisher.nativead.model.d;
import com.moloco.sdk.internal.publisher.nativead.model.e;
import com.moloco.sdk.internal.publisher.nativead.model.h;
import com.moloco.sdk.internal.publisher.nativead.model.i;
import com.moloco.sdk.internal.publisher.nativead.model.k;
import com.moloco.sdk.internal.publisher.nativead.model.l;
import com.moloco.sdk.internal.publisher.nativead.model.m;
import com.moloco.sdk.internal.publisher.nativead.parser.c$a;
import com.moloco.sdk.internal.publisher.nativead.parser.c$b;
import com.moloco.sdk.internal.publisher.nativead.parser.c$c;
import com.moloco.sdk.internal.publisher.nativead.parser.c$d;
import com.moloco.sdk.service_locator.g;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.h0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.i0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.j0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.k0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.m0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.q;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.B$d;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.B$e;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.B$f;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.B$g;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.C;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h1;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.v;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.j;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.u;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a;
import com.newleaf.app.android.victor.R;
import defpackage.abc;
import defpackage.al1;
import defpackage.arb;
import defpackage.bm6;
import defpackage.bs3;
import defpackage.bx2;
import defpackage.bxb;
import defpackage.cd1;
import defpackage.ck6;
import defpackage.cv9;
import defpackage.d94;
import defpackage.dd1;
import defpackage.dpa;
import defpackage.ds5;
import defpackage.ee1;
import defpackage.gz9;
import defpackage.h03;
import defpackage.h98;
import defpackage.hw6;
import defpackage.hya;
import defpackage.i28;
import defpackage.in7;
import defpackage.j2b;
import defpackage.j7b;
import defpackage.jna;
import defpackage.js1;
import defpackage.jx6;
import defpackage.kd1;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.la6;
import defpackage.lb0;
import defpackage.lsb;
import defpackage.lu0;
import defpackage.m00;
import defpackage.m55;
import defpackage.mk3;
import defpackage.mm9;
import defpackage.msb;
import defpackage.ona;
import defpackage.ota;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.px8;
import defpackage.qr5;
import defpackage.to8;
import defpackage.u82;
import defpackage.uj0;
import defpackage.uq1;
import defpackage.v10;
import defpackage.w09;
import defpackage.ws1;
import defpackage.xaa;
import defpackage.xe2;
import defpackage.xk1;
import defpackage.yz0;
import defpackage.z8a;
import defpackage.zk1;
import defpackage.zl6;
import defpackage.zr6;
import io.ktor.client.engine.HttpClientEngineCapability;
import io.ktor.client.plugins.HttpTimeoutCapability;
import io.ktor.client.plugins.HttpTimeoutConfig;
import io.ktor.client.request.HttpRequestBuilder;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.DefaultVideoFrameExtractor$extractFrame$2", f = "VideoFrameExtractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class b extends SuspendLambda implements Function2<ws1, Continuation<? super Bitmap>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ String c;
        public final /* synthetic */ long d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, long j, Continuation<? super b> continuation) {
            super(2, continuation);
            this.c = str;
            this.d = j;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Bitmap> continuation) {
            return ((b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.c, this.d, continuation);
            bVar.b = obj;
            return bVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            Bitmap frameAtTime = null;
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                mediaMetadataRetriever.setDataSource(this.c);
                frameAtTime = mediaMetadataRetriever.getFrameAtTime(this.d * 1000, Build.VERSION.SDK_INT >= 27 ? 3 : 2);
            } catch (Exception e) {
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, "VideoFrameExtractor", "Failed to extract freeze frame at " + this.d + "ms", e, false, 8, null);
            } finally {
                try {
                    px8 px8Var = Result.Companion;
                    mediaMetadataRetriever.release();
                    Result.m806constructorimpl(Unit.a);
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    js1.u(th);
                }
            }
            return frameAtTime;
        }
    }

    public static final h0 a(o0 o0Var) {
        k0 k0Var;
        i0 i0Var;
        m0 m0Var;
        o0Var.getClass();
        s0 s0Var = o0Var.f1643i;
        String str = s0Var != null ? s0Var.a : null;
        String str2 = o0Var.b;
        String str3 = o0Var.c;
        String str4 = str;
        String str5 = o0Var.a;
        String str6 = o0Var.d;
        Integer num = s0Var != null ? s0Var.b : null;
        w0 w0Var = o0Var.f;
        if (w0Var != null) {
            Integer num2 = w0Var.a;
            String str7 = w0Var.b;
            Integer num3 = w0Var.c;
            Integer num4 = w0Var.d;
            u0 u0Var = w0Var.e;
            k0Var = new k0(num2, str7, num3, num4, u0Var != null ? b(u0Var) : null, w0Var.f, w0Var.g);
        } else {
            k0Var = null;
        }
        q0 q0Var = o0Var.g;
        if (q0Var != null) {
            Integer num5 = q0Var.a;
            String str8 = q0Var.b;
            u0 u0Var2 = q0Var.c;
            i0Var = new i0(num5, str8, u0Var2 != null ? b(u0Var2) : null);
        } else {
            i0Var = null;
        }
        y0 y0Var = o0Var.f1642h;
        if (y0Var != null) {
            Float f = y0Var.a;
            String str9 = y0Var.b;
            if (str9 == null) {
                str9 = "#FFFFFF00";
            }
            String str10 = str9;
            String str11 = y0Var.c;
            if (str11 == null) {
                str11 = "#FF888888";
            }
            String str12 = str11;
            Integer num6 = y0Var.d;
            int iIntValue = num6 != null ? num6.intValue() : 12;
            Integer num7 = y0Var.e;
            m0Var = new m0(f, str10, str12, iIntValue, num7 != null ? num7.intValue() : 9);
        } else {
            m0Var = null;
        }
        return new h0(str4, str2, str3, str5, str6, num, k0Var, i0Var, m0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList] */
    public static final j0 b(u0 u0Var) {
        ?? arrayList;
        u0Var.getClass();
        List list = u0Var.b;
        if (list != null) {
            arrayList = new ArrayList(dd1.o(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((e1) it.next()).a);
            }
        } else {
            arrayList = 0;
        }
        if (arrayList == 0) {
            arrayList = EmptyList.INSTANCE;
        }
        return new j0(u0Var.a, arrayList);
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.b c(Context context, j jVar) {
        context.getClass();
        jVar.getClass();
        f fVar = (f) jVar;
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.b(context, fVar.v, new v(jVar, 1), fVar.r);
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f d(float f, float f2) {
        return new com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f(((int) f) / Resources.getSystem().getDisplayMetrics().density, ((int) f2) / Resources.getSystem().getDisplayMetrics().density);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0071  */
    /* JADX WARN: Code duplicated, block: B:28:0x007d  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bf A[LOOP:1: B:21:0x005c->B:41:0x00bf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x006a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00bb A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00a1 -> B:35:0x00a4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object e(defpackage.za0 r13, kotlin.coroutines.jvm.internal.BaseContinuationImpl r14) {
        /*
            boolean r0 = r14 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.b.c
            if (r0 == 0) goto L13
            r0 = r14
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.b$c r0 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.b.c) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.b$c r0 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.b$c
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.b
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.c
            r3 = 0
            r4 = 2
            r5 = 0
            r6 = 1
            if (r2 == 0) goto L41
            if (r2 == r6) goto L39
            if (r2 != r4) goto L33
            java.lang.Object r13 = r0.a
            za0 r13 = (defpackage.za0) r13
            kotlin.b.b(r14)
            goto La4
        L33:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r13)
            return r3
        L39:
            java.lang.Object r13 = r0.a
            za0 r13 = (defpackage.za0) r13
            kotlin.b.b(r14)
            goto L53
        L41:
            kotlin.b.b(r14)
        L44:
            androidx.compose.ui.input.pointer.PointerEventPass r14 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
            r0.a = r13
            r0.c = r6
            i3a r13 = (defpackage.i3a) r13
            java.lang.Object r14 = r13.b(r14, r0)
            if (r14 != r1) goto L53
            goto La3
        L53:
            v18 r14 = (defpackage.v18) r14
            java.util.List r14 = r14.a
            int r2 = r14.size()
            r7 = r5
        L5c:
            if (r7 >= r2) goto Lc2
            java.lang.Object r8 = r14.get(r7)
            c28 r8 = (defpackage.c28) r8
            boolean r8 = defpackage.l55.t(r8)
            if (r8 != 0) goto Lbf
            int r2 = r14.size()
            r7 = r5
        L6f:
            if (r7 >= r2) goto L95
            java.lang.Object r8 = r14.get(r7)
            c28 r8 = (defpackage.c28) r8
            boolean r9 = r8.b()
            if (r9 != 0) goto Lbb
            r9 = r13
            i3a r9 = (defpackage.i3a) r9
            androidx.compose.ui.input.pointer.c r9 = r9.f
            long r9 = r9.f142i
            r11 = r13
            i3a r11 = (defpackage.i3a) r11
            long r11 = r11.d()
            boolean r8 = defpackage.l55.Q(r8, r9, r11)
            if (r8 == 0) goto L92
            goto Lbb
        L92:
            int r7 = r7 + 1
            goto L6f
        L95:
            androidx.compose.ui.input.pointer.PointerEventPass r14 = androidx.compose.ui.input.pointer.PointerEventPass.Final
            r0.a = r13
            r0.c = r4
            i3a r13 = (defpackage.i3a) r13
            java.lang.Object r14 = r13.b(r14, r0)
            if (r14 != r1) goto La4
        La3:
            return r1
        La4:
            v18 r14 = (defpackage.v18) r14
            java.util.List r14 = r14.a
            int r2 = r14.size()
            r7 = r5
        Lad:
            if (r7 >= r2) goto L44
            java.lang.Object r8 = r14.get(r7)
            c28 r8 = (defpackage.c28) r8
            boolean r8 = r8.b()
            if (r8 == 0) goto Lbc
        Lbb:
            return r3
        Lbc:
            int r7 = r7 + 1
            goto Lad
        Lbf:
            int r7 = r7 + 1
            goto L5c
        Lc2:
            java.lang.Object r13 = r14.get(r5)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.e(za0, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }

    public static final Object f(i28 i28Var, Function2 function2, SuspendLambda suspendLambda) {
        Object objB = androidx.compose.foundation.gestures.a.b(i28Var, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.b.C0363b(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.a(i28Var), function2, null), suspendLambda);
        return objB == m55.getCOROUTINE_SUSPENDED() ? objB : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0105  */
    /* JADX WARN: Code duplicated, block: B:49:0x012e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0190  */
    /* JADX WARN: Code duplicated, block: B:73:0x012a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x01ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x011d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x016e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code duplicated, block: B:80:0x018c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0172 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x01aa A[SYNTHETIC] */
    public static final Object g(Context context, List list, long j, ContinuationImpl continuationImpl) {
        c$b c_b;
        List list2;
        Lazy lazy;
        long j2;
        List list3;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        LinkedHashMap linkedHashMap3;
        LinkedHashMap linkedHashMap4;
        ArrayList arrayList;
        ArrayList arrayListB0;
        int size;
        e eVar;
        n0 n0Var;
        l lVar;
        if (continuationImpl instanceof c$b) {
            c_b = (c$b) continuationImpl;
            int i2 = c_b.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c_b.e = i2 - Integer.MIN_VALUE;
            } else {
                c_b = new c$b(continuationImpl);
            }
        } else {
            c_b = new c$b(continuationImpl);
        }
        Object objV = c_b.d;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c_b.e;
        int i4 = 0;
        try {
            if (i3 == 0) {
                kotlin.b.b(objV);
                Lazy lazyB = kotlin.a.b(new com.moloco.sdk.internal.publisher.nativead.parser.a(context, i4));
                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                for (Object obj : list) {
                    Boolean boolBoxBoolean = Boxing.boxBoolean(((e) obj).b);
                    Object arrayList2 = linkedHashMap5.get(boolBoxBoolean);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap5.put(boolBoxBoolean, arrayList2);
                    }
                    ((List) arrayList2).add(obj);
                }
                List list4 = (List) linkedHashMap5.get(Boxing.boxBoolean(true));
                if (list4 == null) {
                    list4 = EmptyList.INSTANCE;
                }
                List list5 = list4;
                List list6 = (List) linkedHashMap5.get(Boxing.boxBoolean(false));
                if (list6 == null) {
                    list6 = EmptyList.INSTANCE;
                }
                list2 = list6;
                c$d c_d = new c$d(list5, lazyB, j, null);
                c_b.b = lazyB;
                c_b.c = list2;
                c_b.a = j;
                c_b.e = 1;
                objV = abc.v(c_d, c_b);
                if (objV != coroutine_suspended) {
                    lazy = lazyB;
                    j2 = j;
                }
                return coroutine_suspended;
            }
            if (i3 == 1) {
                long j3 = c_b.a;
                list2 = (List) c_b.c;
                Lazy lazy2 = (Lazy) c_b.b;
                kotlin.b.b(objV);
                j2 = j3;
                lazy = lazy2;
            } else {
                if (i3 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                list3 = (List) c_b.b;
                kotlin.b.b(objV);
            }
            linkedHashMap = new LinkedHashMap();
            linkedHashMap2 = new LinkedHashMap();
            linkedHashMap3 = new LinkedHashMap();
            linkedHashMap4 = new LinkedHashMap();
            arrayList = new ArrayList();
            arrayListB0 = CollectionsKt.b0((List) objV, list3);
            size = arrayListB0.size();
            while (i4 < size) {
                Object obj2 = arrayListB0.get(i4);
                i4++;
                Pair pair = (Pair) obj2;
                eVar = (e) pair.component1();
                n0Var = (n0) pair.component2();
                if (n0Var instanceof l0) {
                    arrayList.add(new Pair(eVar, ((l0) n0Var).a));
                } else {
                    if (n0Var instanceof com.moloco.sdk.internal.m0) {
                        l2c.g();
                        return null;
                    }
                    lVar = (l) ((com.moloco.sdk.internal.m0) n0Var).a;
                    if (lVar instanceof h) {
                        Pair pair2 = new Pair(Boxing.boxInt(lVar.a.a), lVar);
                        linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
                    } else if (lVar instanceof i) {
                        Pair pair3 = new Pair(Boxing.boxInt(lVar.a.a), lVar);
                        linkedHashMap2.put(pair3.getFirst(), pair3.getSecond());
                    } else if (lVar instanceof com.moloco.sdk.internal.publisher.nativead.model.j) {
                        Pair pair4 = new Pair(Boxing.boxInt(lVar.a.a), lVar);
                        linkedHashMap3.put(pair4.getFirst(), pair4.getSecond());
                    } else {
                        if (lVar instanceof k) {
                            l2c.g();
                            return null;
                        }
                        Pair pair5 = new Pair(Boxing.boxInt(lVar.a.a), lVar);
                        linkedHashMap4.put(pair5.getFirst(), pair5.getSecond());
                    }
                }
            }
            return new com.moloco.sdk.internal.m0(new m(linkedHashMap, linkedHashMap2, linkedHashMap3, linkedHashMap4, arrayList));
            List list7 = (List) objV;
            c$c c_c = new c$c(list2, lazy, j2, null);
            c_b.b = list7;
            c_b.c = null;
            c_b.e = 2;
            Object objV2 = abc.v(c_c, c_b);
            if (objV2 != coroutine_suspended) {
                list3 = list7;
                objV = objV2;
                linkedHashMap = new LinkedHashMap();
                linkedHashMap2 = new LinkedHashMap();
                linkedHashMap3 = new LinkedHashMap();
                linkedHashMap4 = new LinkedHashMap();
                arrayList = new ArrayList();
                arrayListB0 = CollectionsKt.b0((List) objV, list3);
                size = arrayListB0.size();
                while (i4 < size) {
                    Object obj3 = arrayListB0.get(i4);
                    i4++;
                    Pair pair6 = (Pair) obj3;
                    eVar = (e) pair6.component1();
                    n0Var = (n0) pair6.component2();
                    if (n0Var instanceof l0) {
                        arrayList.add(new Pair(eVar, ((l0) n0Var).a));
                    } else {
                        if (n0Var instanceof com.moloco.sdk.internal.m0) {
                            l2c.g();
                            return null;
                        }
                        lVar = (l) ((com.moloco.sdk.internal.m0) n0Var).a;
                        if (lVar instanceof h) {
                            Pair pair7 = new Pair(Boxing.boxInt(lVar.a.a), lVar);
                            linkedHashMap.put(pair7.getFirst(), pair7.getSecond());
                        } else if (lVar instanceof i) {
                            Pair pair8 = new Pair(Boxing.boxInt(lVar.a.a), lVar);
                            linkedHashMap2.put(pair8.getFirst(), pair8.getSecond());
                        } else if (lVar instanceof com.moloco.sdk.internal.publisher.nativead.model.j) {
                            Pair pair9 = new Pair(Boxing.boxInt(lVar.a.a), lVar);
                            linkedHashMap3.put(pair9.getFirst(), pair9.getSecond());
                        } else {
                            if (lVar instanceof k) {
                                l2c.g();
                                return null;
                            }
                            Pair pair10 = new Pair(Boxing.boxInt(lVar.a.a), lVar);
                            linkedHashMap4.put(pair10.getFirst(), pair10.getSecond());
                        }
                    }
                }
                return new com.moloco.sdk.internal.m0(new m(linkedHashMap, linkedHashMap2, linkedHashMap3, linkedHashMap4, arrayList));
            }
            return coroutine_suspended;
        } catch (com.moloco.sdk.internal.publisher.nativead.parser.b e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "PrepareNativeAssets", "Failed to prepare required assets", e, false, 8, null);
            return new l0(e);
        }
    }

    public static final Object h(e eVar, Lazy lazy, long j, SuspendLambda suspendLambda) {
        if (eVar instanceof com.moloco.sdk.internal.publisher.nativead.model.a) {
            return new com.moloco.sdk.internal.m0(new h((com.moloco.sdk.internal.publisher.nativead.model.a) eVar));
        }
        if (eVar instanceof com.moloco.sdk.internal.publisher.nativead.model.b) {
            return q((com.moloco.sdk.internal.publisher.nativead.model.b) eVar, g.a(), suspendLambda);
        }
        if (eVar instanceof c) {
            return new com.moloco.sdk.internal.m0(new com.moloco.sdk.internal.publisher.nativead.model.j((c) eVar));
        }
        if (eVar instanceof d) {
            return r((d) eVar, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.m) lazy.getValue(), j, suspendLambda);
        }
        l2c.g();
        return null;
    }

    public static final Object i(Mutex mutex, Function1 function1, ContinuationImpl continuationImpl) {
        com.moloco.sdk.internal.utils.b bVar = new com.moloco.sdk.internal.utils.b(mutex);
        return continuationImpl.getContext().get(bVar) != null ? function1.invoke(continuationImpl) : ki1.S(new com.moloco.sdk.internal.utils.a(bVar), new com.moloco.sdk.internal.utils.a.C0327a(mutex, function1, null), continuationImpl);
    }

    public static final String j(com.moloco.sdk.acm.e eVar) {
        eVar.getClass();
        return eVar.a + ':' + eVar.b;
    }

    public static final void k(final long j, final long j2, final bm6 bm6Var, float f, final float f2, final Function0 function0, ds5 ds5Var, final int i2, final int i3, al1 al1Var, final int i4) {
        int i5;
        ds5 ds5Var2;
        int i6;
        float f3;
        Object aVar;
        androidx.compose.runtime.d dVar;
        dpa dpaVar;
        int i7;
        androidx.compose.animation.core.a aVar2;
        boolean z;
        androidx.compose.runtime.d dVar2;
        float f4;
        androidx.compose.runtime.d dVar3;
        final ds5 ds5Var3;
        final float f5;
        function0.getClass();
        androidx.compose.runtime.d dVar4 = (androidx.compose.runtime.d) al1Var;
        dVar4.P(-562864551);
        if ((i4 & 6) == 0) {
            i5 = (dVar4.d(j) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= dVar4.d(j2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= dVar4.e(bm6Var) ? 256 : 128;
        }
        int i8 = i5 | 3072;
        if ((i4 & 24576) == 0) {
            i8 |= dVar4.b(f2) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i8 |= dVar4.e(function0) ? 131072 : 65536;
        }
        if ((1572864 & i4) == 0) {
            i8 |= 524288;
        }
        if ((12582912 & i4) == 0) {
            i8 |= dVar4.c(i2) ? 8388608 : 4194304;
        }
        if ((100663296 & i4) == 0) {
            i8 |= dVar4.c(i3) ? 67108864 : 33554432;
        }
        if ((38347923 & i8) == 38347922 && dVar4.x()) {
            dVar4.J();
            f5 = f;
            ds5Var3 = ds5Var;
            dVar3 = dVar4;
        } else {
            dVar4.L();
            if ((i4 & 1) == 0 || dVar4.w()) {
                ds5Var2 = (ds5) dVar4.j(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
                i6 = i8 & (-3670017);
                f3 = 7.0f;
            } else {
                dVar4.J();
                ds5Var2 = ds5Var;
                i6 = i8 & (-3670017);
                f3 = f;
            }
            dVar4.q();
            dVar4.O(1215960328);
            boolean zE = dVar4.e(ds5Var2);
            Object objF = dVar4.F();
            ck6 ck6Var = zk1.a;
            if (zE || objF == ck6Var) {
                objF = androidx.compose.runtime.e.f(Boolean.TRUE, ck6.e);
                dVar4.V(objF);
            }
            zr6 zr6Var = (zr6) objF;
            dVar4.p(false);
            Object[] objArr = new Object[0];
            dVar4.O(1215963943);
            boolean zC = dVar4.c(i3);
            Object objF2 = dVar4.F();
            if (zC || objF2 == ck6Var) {
                objF2 = new h98(i3, 2);
                dVar4.V(objF2);
            }
            dVar4.p(false);
            zr6 zr6Var2 = (zr6) androidx.compose.runtime.saveable.a.b(objArr, null, (Function0) objF2, dVar4, 0, 6);
            dVar4.O(1215966697);
            Object objF3 = dVar4.F();
            if (objF3 == ck6Var) {
                objF3 = lu0.a(c0.a(i3, i2));
                dVar4.V(objF3);
            }
            androidx.compose.animation.core.a aVar3 = (androidx.compose.animation.core.a) objF3;
            dVar4.p(false);
            dpa dpaVar2 = new dpa(i3);
            dVar4.O(1215977122);
            boolean zE2 = dVar4.e(zr6Var2) | dVar4.c(i3) | dVar4.c(i2) | dVar4.e(aVar3) | dVar4.e(function0);
            Object objF4 = dVar4.F();
            if (zE2 || objF4 == ck6Var) {
                dVar = dVar4;
                dpaVar = dpaVar2;
                i7 = i3;
                aVar2 = aVar3;
                aVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.c.a(i7, i2, aVar2, function0, zr6Var2, null);
                dVar.V(aVar);
            } else {
                dpaVar = dpaVar2;
                aVar = objF4;
                i7 = i3;
                dVar = dVar4;
                aVar2 = aVar3;
            }
            dVar.p(false);
            hya.c(dVar, dpaVar, (Function2) aVar);
            Boolean bool = (Boolean) zr6Var.getValue();
            bool.getClass();
            dVar.O(1216010844);
            boolean zE3 = dVar.e(zr6Var) | dVar.e(aVar2);
            Object objF5 = dVar.F();
            if (zE3 || objF5 == ck6Var) {
                objF5 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.c.b(aVar2, zr6Var, null);
                dVar.V(objF5);
            }
            dVar.p(false);
            hya.c(dVar, bool, (Function2) objF5);
            dVar.O(1216015257);
            boolean zE4 = dVar.e(zr6Var) | dVar.e(aVar2) | dVar.e(ds5Var2);
            Object objF6 = dVar.F();
            int i9 = 1;
            if (zE4 || objF6 == ck6Var) {
                objF6 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.b(ds5Var2, aVar2, zr6Var, i9);
                dVar.V(objF6);
            }
            dVar.p(false);
            hya.b(ds5Var2, (Function1) objF6, dVar);
            uj0 uj0Var = mk3.l;
            bm6 bm6VarF = lb0.f(jx6.i(androidx.compose.foundation.layout.m.c(bm6Var, f2), w09.a(20.0f)), kd1.a(kd1.d, 0.9f), w09.a);
            dVar.O(1216045352);
            boolean zE5 = dVar.e("timer_container");
            Object objF7 = dVar.F();
            if (zE5 || objF7 == ck6Var) {
                objF7 = new com.moloco.sdk.acm.http.b(16);
                dVar.V(objF7);
            }
            dVar.p(false);
            bm6 bm6VarB = androidx.compose.ui.semantics.b.b(bm6VarF, false, (Function1) objF7);
            dVar.O(733328855);
            la6 la6VarC = androidx.compose.foundation.layout.d.c(uj0Var, false, dVar);
            dVar.O(-1323940314);
            xe2 xe2Var = (xe2) dVar.j(androidx.compose.ui.platform.h.e);
            LayoutDirection layoutDirection = (LayoutDirection) dVar.j(androidx.compose.ui.platform.h.k);
            j7b j7bVar = (j7b) dVar.j(androidx.compose.ui.platform.h.o);
            xk1.Y8.getClass();
            Function0 function1 = androidx.compose.ui.node.a.b;
            androidx.compose.runtime.internal.a aVarA = androidx.compose.ui.layout.c.a(bm6VarB);
            dVar.Q();
            if (dVar.O) {
                dVar.k(function1);
            } else {
                dVar.Y();
            }
            dVar.x = false;
            d94.O(dVar, la6VarC, androidx.compose.ui.node.a.e);
            d94.O(dVar, xe2Var, androidx.compose.ui.node.a.d);
            d94.O(dVar, layoutDirection, androidx.compose.ui.node.a.f);
            v10.q(0, aVarA, js1.e(dVar, j7bVar, androidx.compose.ui.node.a.g, dVar), dVar, 2058660585);
            dVar.O(-2137368960);
            androidx.compose.foundation.layout.f fVar = androidx.compose.foundation.layout.m.b;
            zl6 zl6Var = zl6.a;
            zl6Var.w(fVar);
            dVar.O(1205651458);
            final float f6 = f3;
            final androidx.compose.animation.core.a aVar4 = aVar2;
            boolean zD = dVar.d(j) | dVar.b(f6) | dVar.e(aVar2) | dVar.d(j2);
            Object objF8 = dVar.F();
            if (zD || objF8 == ck6Var) {
                z = false;
                dVar2 = dVar;
                Function1 function2 = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        h03 h03Var = (h03) obj;
                        h03Var.getClass();
                        long jB = bxb.b(mm9.d(h03Var.c()), mm9.b(h03Var.c()));
                        float f7 = f6;
                        h03.p(h03Var, j, 360.0f, 360.0f, jB, new gz9(1, 0, h03Var.G(f7), 0.0f, 26));
                        androidx.compose.animation.core.a aVar5 = aVar4;
                        if (((Number) aVar5.d()).floatValue() > 0.0f) {
                            float fFloatValue = ((Number) aVar5.d()).floatValue();
                            float f8 = fFloatValue >= 0.0f ? fFloatValue : 0.0f;
                            h03.p(h03Var, j2, 270.0f, f8 * (-360.0f), bxb.b(mm9.d(h03Var.c()), mm9.b(h03Var.c())), new gz9(1, 0, h03Var.G(f7), 0.0f, 26));
                        }
                        return Unit.a;
                    }
                };
                f4 = f6;
                dVar2.V(function2);
                objF8 = function2;
            } else {
                f4 = f6;
                z = false;
                dVar2 = dVar;
            }
            dVar2.p(z);
            androidx.compose.foundation.a.a(fVar, (Function1) objF8, dVar2, 6);
            String string = Long.toString(((long) i7) & 4294967295L, 10);
            xaa xaaVar = ((ona) dVar2.j(androidx.compose.material.k.a)).k;
            long j3 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.a;
            dVar2.O(1205686792);
            boolean zE6 = dVar2.e("countdown_timer_text");
            Object objF9 = dVar2.F();
            if (zE6 || objF9 == ck6Var) {
                objF9 = new com.moloco.sdk.acm.http.b(17);
                dVar2.V(objF9);
            }
            dVar2.p(z);
            int i10 = ((i6 << 3) & 896) | 3072;
            androidx.compose.runtime.d dVar5 = dVar2;
            androidx.compose.material.i.b(string, androidx.compose.ui.semantics.b.b(zl6Var, z, (Function1) objF9), j2, j3, null, null, null, 0L, null, new z8a(3), 0L, 0, false, 1, null, xaaVar, dVar5, i10, 3072, 24048);
            dVar3 = dVar5;
            yz0.m(dVar3, false, false, true, false);
            dVar3.p(false);
            ds5Var3 = ds5Var2;
            f5 = f4;
        }
        to8 to8VarR = dVar3.r();
        if (to8VarR != null) {
            to8VarR.d = new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.k(j, j2, bm6Var, f5, f2, function0, ds5Var3, i2, i3, (al1) obj, i4 | 1);
                    return Unit.a;
                }
            };
        }
    }

    public static final void l(bm6 bm6Var, Function1 function1, al1 al1Var, int i2) {
        function1.getClass();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(1037954372);
        int i3 = 16;
        if ((((dVar.e(bm6Var) ? 4 : 2) | i2 | (dVar.e("https://cdn-f.adsmoloco.com/moloco-cdn/advertising-policy.html") ? 32 : 16) | (dVar.e(function1) ? 256 : 128)) & 147) == 146 && dVar.x()) {
            dVar.J();
        } else {
            dVar.O(-363689346);
            boolean zE = dVar.e("Ad Badge");
            Object objF = dVar.F();
            ck6 ck6Var = zk1.a;
            if (zE || objF == ck6Var) {
                objF = new com.moloco.sdk.acm.http.b(11);
                dVar.V(objF);
            }
            dVar.p(false);
            bm6 bm6VarB = androidx.compose.ui.semantics.b.b(bm6Var, false, (Function1) objF);
            androidx.compose.foundation.layout.f fVar = androidx.compose.foundation.layout.m.a;
            bm6VarB.getClass();
            bm6 bm6VarW = bm6VarB.w(new n(12.0f, 12.0f, 12.0f, 12.0f, false, androidx.compose.ui.platform.i.a));
            dVar.O(-363682510);
            boolean zE2 = dVar.e("https://cdn-f.adsmoloco.com/moloco-cdn/advertising-policy.html") | dVar.e(function1);
            Object objF2 = dVar.F();
            if (zE2 || objF2 == ck6Var) {
                objF2 = new com.moloco.sdk.acm.services.d(function1, i3);
                dVar.V(objF2);
            }
            dVar.p(false);
            androidx.compose.material.f.b(in7.B0(dVar, R.drawable.info_badge), "Ad Badge", androidx.compose.foundation.a.f(bm6VarW, null, (Function0) objF2, 7), kd1.f3479i, dVar, 3120, 0);
        }
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new ee1(bm6Var, function1, i2, 20);
        }
    }

    public static final void m(Activity activity, al1 al1Var, int i2) {
        int i3;
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(-726701488);
        if ((i2 & 6) == 0) {
            i3 = (dVar.e(activity) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && dVar.x()) {
            dVar.J();
        } else {
            Boolean bool = (Boolean) ((msb) ((lsb) dVar.j(androidx.compose.ui.platform.h.p))).a.getValue();
            boolean zBooleanValue = bool.booleanValue();
            dVar.O(-1598620045);
            boolean zF = dVar.f(zBooleanValue) | dVar.e(activity);
            Object objF = dVar.F();
            if (zF || objF == zk1.a) {
                objF = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.v.a(zBooleanValue, activity, null);
                dVar.V(objF);
            }
            dVar.p(false);
            hya.c(dVar, bool, (Function2) objF);
        }
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new ota(activity, i2, 1);
        }
    }

    public static final void n(HttpRequestBuilder httpRequestBuilder, long j) {
        HttpClientEngineCapability httpClientEngineCapability = HttpTimeoutCapability.a;
        HttpTimeoutConfig httpTimeoutConfig = new HttpTimeoutConfig();
        httpTimeoutConfig.b(Long.valueOf(j));
        Unit unit = Unit.a;
        httpRequestBuilder.c(httpClientEngineCapability, httpTimeoutConfig);
    }

    public static final void o(String str, final boolean z, final u uVar, final u uVar2, final boolean z2, final Function1 function1, final Function1 function2, final q qVar, final Function1 function3, final Function1 function4, final bm6 bm6Var, al1 al1Var, final int i2) {
        int i3;
        androidx.compose.runtime.d dVar;
        String str2;
        u uVar3;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.l lVar;
        u uVar4;
        androidx.compose.runtime.d dVar2;
        str.getClass();
        uVar.getClass();
        uVar2.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        androidx.compose.runtime.d dVar3 = (androidx.compose.runtime.d) al1Var;
        dVar3.P(32444032);
        if ((i2 & 6) == 0) {
            i3 = (dVar3.e(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= dVar3.f(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= dVar3.e(uVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= dVar3.e(uVar2) ? VttCssStyle.STYLE_HAS_SHADOW_WIDTH : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= dVar3.f(z2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= dVar3.e(function1) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= dVar3.e(function2) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= dVar3.e(qVar) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= dVar3.e(function3) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i3 |= dVar3.e(function4) ? 536870912 : 268435456;
        }
        int i4 = dVar3.e(bm6Var) ? 4 : 2;
        if ((i3 & 306783379) == 306783378 && (i4 & 3) == 2 && dVar3.x()) {
            dVar3.J();
            str2 = str;
            dVar2 = dVar3;
        } else {
            Context context = (Context) dVar3.j(AndroidCompositionLocals_androidKt.b);
            qr5 lifecycle = ((ds5) dVar3.j(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle();
            dVar3.O(-794093536);
            boolean zE = dVar3.e(context) | dVar3.f(z) | dVar3.e(lifecycle);
            Object objF = dVar3.F();
            ck6 ck6Var = zk1.a;
            if (zE || objF == ck6Var) {
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i iVarA = g.a();
                com.moloco.sdk.acm.recorder.b.Companion.getClass();
                dVar = dVar3;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.l lVar2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.l(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.i(context, z, iVarA, lifecycle, com.moloco.sdk.acm.recorder.a.b()), qVar);
                dVar.V(lVar2);
                objF = lVar2;
            } else {
                dVar = dVar3;
            }
            final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.l lVar3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.l) objF;
            dVar.p(false);
            dVar.O(773894976);
            dVar.O(-492369756);
            Object objF2 = dVar.F();
            if (objF2 == ck6Var) {
                objF2 = new androidx.compose.runtime.f(hya.x(C.m, dVar));
                dVar.V(objF2);
            }
            dVar.p(false);
            final uq1 uq1Var = ((androidx.compose.runtime.f) objF2).a;
            dVar.p(false);
            final zr6 zr6VarH = androidx.compose.runtime.e.h(function1, dVar);
            final zr6 zr6VarH2 = androidx.compose.runtime.e.h(function2, dVar);
            Object[] objArr = new Object[0];
            dVar.O(-794060876);
            Object objF3 = dVar.F();
            if (objF3 == ck6Var) {
                objF3 = new com.moloco.sdk.service_locator.i(15);
                dVar.V(objF3);
            }
            Function0 function0 = (Function0) objF3;
            dVar.p(false);
            androidx.compose.runtime.d dVar4 = dVar;
            final zr6 zr6Var = (zr6) androidx.compose.runtime.saveable.a.b(objArr, null, function0, dVar4, 3072, 6);
            Object[] objArr2 = new Object[0];
            dVar4.O(-794057964);
            Object objF4 = dVar4.F();
            if (objF4 == ck6Var) {
                objF4 = new com.moloco.sdk.service_locator.i(16);
                dVar4.V(objF4);
            }
            dVar4.p(false);
            final zr6 zr6Var2 = (zr6) androidx.compose.runtime.saveable.a.b(objArr2, null, (Function0) objF4, dVar4, 3072, 6);
            final zr6 zr6VarH3 = androidx.compose.runtime.e.h(function3, dVar4);
            final zr6 zr6VarH4 = androidx.compose.runtime.e.h(function4, dVar4);
            dVar4.O(-794050318);
            boolean zE2 = dVar4.e(lVar3) | dVar4.e(zr6VarH) | dVar4.e(zr6Var2) | dVar4.e(zr6Var) | dVar4.e(zr6VarH2) | dVar4.e(uq1Var) | dVar4.e(zr6VarH3) | dVar4.e(zr6VarH4);
            Object objF5 = dVar4.F();
            if (zE2 || objF5 == ck6Var) {
                objF5 = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        ((bx2) obj).getClass();
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k kVar = lVar3;
                        cv9 cv9VarIsPlaying = kVar.isPlaying();
                        zr6 zr6Var3 = zr6Var2;
                        zr6 zr6Var4 = zr6Var;
                        zr6 zr6Var5 = zr6VarH;
                        bs3 bs3Var = new bs3(cv9VarIsPlaying, new B$a(zr6Var3, zr6Var4, kVar, zr6Var5, zr6VarH2, null), 1);
                        uq1 uq1Var2 = uq1Var;
                        return new f(cd1.i(kotlinx.coroutines.flow.e.o(bs3Var, uq1Var2), kotlinx.coroutines.flow.e.o(new bs3(kVar.b(), new B$b(zr6VarH3, null), 1), uq1Var2), kotlinx.coroutines.flow.e.o(new bs3(new m00(kVar.f(), 3), new B$c(zr6VarH4, null), 1), uq1Var2)), kVar, zr6Var5);
                    }
                };
                dVar4.V(objF5);
            }
            dVar4.p(false);
            hya.b(lVar3, (Function1) objF5, dVar4);
            Unit unit = Unit.a;
            dVar4.O(-794013548);
            boolean zE3 = dVar4.e(lVar3);
            Object objF6 = dVar4.F();
            if (zE3 || objF6 == ck6Var) {
                objF6 = new B$d(lVar3, null);
                dVar4.V(objF6);
            }
            dVar4.p(false);
            hya.c(dVar4, unit, (Function2) objF6);
            dVar4.O(-794002009);
            boolean zE4 = dVar4.e(lVar3) | dVar4.e(str) | dVar4.e(uVar2) | dVar4.e(uVar);
            Object objF7 = dVar4.F();
            if (zE4 || objF7 == ck6Var) {
                B$e b$e = new B$e(lVar3, str, uVar2, uVar, null);
                str2 = str;
                uVar3 = uVar2;
                lVar = lVar3;
                uVar4 = uVar;
                dVar4.V(b$e);
                objF7 = b$e;
            } else {
                str2 = str;
                uVar4 = uVar;
                lVar = lVar3;
                uVar3 = uVar2;
            }
            dVar4.p(false);
            hya.d(lVar, str2, uVar3, (Function2) objF7, dVar4);
            dVar4.O(-793984702);
            boolean zE5 = dVar4.e(lVar) | dVar4.e(uVar4);
            Object objF8 = dVar4.F();
            if (zE5 || objF8 == ck6Var) {
                objF8 = new B$f(lVar, uVar4, null);
                dVar4.V(objF8);
            }
            dVar4.p(false);
            hya.e(lVar, uVar4, (Function2) objF8, dVar4);
            Boolean boolValueOf = Boolean.valueOf(z2);
            dVar4.O(-793978438);
            boolean zE6 = dVar4.e(lVar) | dVar4.f(z2);
            Object objF9 = dVar4.F();
            if (zE6 || objF9 == ck6Var) {
                objF9 = new B$g(lVar, z2, null);
                dVar4.V(objF9);
            }
            dVar4.p(false);
            hya.e(lVar, boolValueOf, (Function2) objF9, dVar4);
            View viewC = lVar.a.c();
            if (viewC == null) {
                dVar2 = dVar4;
            } else {
                dVar4.O(-1928417913);
                boolean zE7 = dVar4.e(viewC);
                Object objF10 = dVar4.F();
                if (zE7 || objF10 == ck6Var) {
                    objF10 = new com.moloco.sdk.acm.db.b(viewC, 12);
                    dVar4.V(objF10);
                }
                dVar4.p(false);
                androidx.compose.ui.viewinterop.b.a((Function1) objF10, bm6Var, null, dVar4, (i4 << 3) & 112, 4);
                dVar2 = dVar4;
            }
        }
        to8 to8VarR = dVar2.r();
        if (to8VarR != null) {
            final String str3 = str2;
            to8VarR.d = new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.o(str3, z, uVar, uVar2, z2, function1, function2, qVar, function3, function4, bm6Var, (al1) obj, i2 | 1);
                    return Unit.a;
                }
            };
        }
    }

    public static final void p(Function1 function1, bm6 bm6Var, Function1 function2, al1 al1Var, int i2) {
        int i3;
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(-459026854);
        if ((i2 & 6) == 0) {
            i3 = (dVar.e(function1) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= dVar.e(bm6Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= dVar.e("https://cdn-f.adsmoloco.com/moloco-cdn/advertising-policy.html") ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= dVar.e(function2) ? VttCssStyle.STYLE_HAS_SHADOW_WIDTH : 1024;
        }
        if ((i3 & 1171) == 1170 && dVar.x()) {
            dVar.J();
        } else {
            h1.l(null, a$a$c$a.AD_BADGE, function1, hw6.S(dVar, -1810395910, new com.moloco.sdk.internal.publisher.nativead.ui.a(1, bm6Var, function2)), dVar, ((i3 << 6) & 896) | 3120, 1);
        }
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.e(function1, bm6Var, function2, i2, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object q(com.moloco.sdk.internal.publisher.nativead.model.b bVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i iVar, ContinuationImpl continuationImpl) throws Throwable {
        c$a c_a;
        if (continuationImpl instanceof c$a) {
            c_a = (c$a) continuationImpl;
            int i2 = c_a.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c_a.c = i2 - Integer.MIN_VALUE;
            } else {
                c_a = new c$a(continuationImpl);
            }
        } else {
            c_a = new c$a(continuationImpl);
        }
        Object objS = c_a.b;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c_a.c;
        if (i3 == 0) {
            kotlin.b.b(objS);
            String str = bVar.c;
            c_a.a = bVar;
            c_a.c = 1;
            iVar.getClass();
            pa2 pa2Var = ow2.a;
            objS = ki1.S(u82.b, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.j.b(str, iVar, null), c_a);
            if (objS == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bVar = (com.moloco.sdk.internal.publisher.nativead.model.b) c_a.a;
            kotlin.b.b(objS);
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.h hVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.h) objS;
        if (!(hVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.g)) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "PrepareNativeAssets", "Failed to fetch image asset media", null, false, 12, null);
            return new l0(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.f.NATIVE_AD_IMAGE_ASSET_MEDIA_FETCH_ERROR);
        }
        try {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "PrepareNativeAssets", "Successfully loaded image asset media", null, false, 12, null);
            String absolutePath = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.g) hVar).a.getAbsolutePath();
            absolutePath.getClass();
            Uri uri = Uri.parse(absolutePath);
            uri.getClass();
            return new com.moloco.sdk.internal.m0(new i(bVar, uri));
        } catch (Exception e) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "PrepareNativeAssets", "Failed to prepare image asset", e, false, 8, null);
            return new l0(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.f.NATIVE_AD_IMAGE_PREPARE_ASSET_UNKNOWN_ERROR);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x008e, code lost:
    
        if (r1 == r3) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object r(com.moloco.sdk.internal.publisher.nativead.model.d r15, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.m r16, long r17, kotlin.coroutines.jvm.internal.ContinuationImpl r19) {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.r(com.moloco.sdk.internal.publisher.nativead.model.d, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.m, long, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0178  */
    /* JADX WARN: Code duplicated, block: B:114:0x017c  */
    /* JADX WARN: Code duplicated, block: B:119:0x018f  */
    /* JADX WARN: Code duplicated, block: B:128:0x01a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:129:0x01a7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:90:0x013a  */
    public static com.facebook.imageformat.c s(InputStream inputStream) {
        int iX;
        boolean zV;
        com.facebook.imageformat.c cVar;
        com.facebook.imageformat.c cVar2;
        inputStream.getClass();
        com.facebook.imageformat.e eVar = (com.facebook.imageformat.e) com.facebook.imageformat.e.d.getValue();
        eVar.getClass();
        int i2 = eVar.a;
        byte[] bArr = new byte[i2];
        if (inputStream.markSupported()) {
            try {
                inputStream.mark(i2);
                iX = jna.X(inputStream, i2, bArr);
                inputStream.reset();
            } catch (Throwable th) {
                inputStream.reset();
                throw th;
            }
        } else {
            iX = jna.X(inputStream, i2, bArr);
        }
        eVar.b.getClass();
        int i3 = 0;
        if (iX >= 20) {
            byte[] bArr2 = arb.b;
            if (arb.b(0, bArr, bArr2)) {
                byte[] bArr3 = arb.c;
                if (arb.b(8, bArr, bArr3)) {
                    if (iX < 20 || !arb.b(0, bArr, bArr2) || !arb.b(8, bArr, bArr3)) {
                        j2b.h("Check failed.");
                        cVar = null;
                    } else if (arb.b(12, bArr, arb.d)) {
                        cVar = com.facebook.imageformat.b.f;
                    } else if (arb.b(12, bArr, arb.e)) {
                        cVar = com.facebook.imageformat.b.g;
                    } else if (iX >= 21) {
                        byte[] bArr4 = arb.f;
                        if (arb.b(12, bArr, bArr4)) {
                            boolean zB = arb.b(12, bArr, bArr4);
                            boolean z = (bArr[20] & 2) == 2;
                            if (zB && z) {
                                cVar = com.facebook.imageformat.b.j;
                            } else {
                                cVar = (arb.b(12, bArr, bArr4) && ((bArr[20] & 16) == 16)) ? com.facebook.imageformat.b.f908i : com.facebook.imageformat.b.f907h;
                            }
                        } else {
                            cVar = com.facebook.imageformat.c.c;
                        }
                    } else {
                        cVar = com.facebook.imageformat.c.c;
                    }
                }
            }
            if (Intrinsics.b(cVar, com.facebook.imageformat.b.m) && !eVar.c) {
                cVar = com.facebook.imageformat.c.c;
            }
            cVar2 = com.facebook.imageformat.c.c;
            if (cVar != cVar2) {
                return cVar;
            }
            return cVar2;
        }
        boolean z2 = arb.a;
        byte[] bArr5 = com.facebook.imageformat.a.b;
        if (iX < 3 || !com.facebook.appevents.i.v(0, bArr, bArr5)) {
            byte[] bArr6 = com.facebook.imageformat.a.d;
            if (iX >= 8 && com.facebook.appevents.i.v(0, bArr, bArr6)) {
                cVar = com.facebook.imageformat.b.b;
            } else if (iX >= 6 && (com.facebook.appevents.i.y(bArr, com.facebook.imageformat.a.f) || com.facebook.appevents.i.y(bArr, com.facebook.imageformat.a.g))) {
                cVar = com.facebook.imageformat.b.c;
            } else {
                byte[] bArr7 = com.facebook.imageformat.a.f905h;
                if (iX < bArr7.length ? false : com.facebook.appevents.i.v(0, bArr, bArr7)) {
                    cVar = com.facebook.imageformat.b.d;
                } else {
                    byte[] bArr8 = com.facebook.imageformat.a.j;
                    if (iX < bArr8.length ? false : com.facebook.appevents.i.v(0, bArr, bArr8)) {
                        cVar = com.facebook.imageformat.b.e;
                    } else {
                        if (iX >= 12) {
                            if ((bArr.length < 4 ? -1 : ((bArr[1] & 255) << 16) | ((bArr[0] & 255) << 24) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) >= 8 && com.facebook.appevents.i.v(4, bArr, com.facebook.imageformat.a.r)) {
                                zV = com.facebook.appevents.i.v(8, bArr, com.facebook.imageformat.a.s);
                            } else {
                                zV = false;
                            }
                        } else {
                            zV = false;
                        }
                        if (zV) {
                            cVar = com.facebook.imageformat.b.n;
                        } else if (iX >= 12 && bArr[3] >= 8 && com.facebook.appevents.i.v(4, bArr, com.facebook.imageformat.a.l)) {
                            byte[][] bArr9 = com.facebook.imageformat.a.m;
                            int length = bArr9.length;
                            while (true) {
                                if (i3 < length) {
                                    if (com.facebook.appevents.i.v(8, bArr, bArr9[i3])) {
                                        cVar = com.facebook.imageformat.b.k;
                                    } else {
                                        i3++;
                                    }
                                } else if (iX < 4 && com.facebook.appevents.i.y(bArr, com.facebook.imageformat.a.q)) {
                                    cVar = com.facebook.imageformat.b.m;
                                } else if (iX >= com.facebook.imageformat.a.p || !(com.facebook.appevents.i.y(bArr, com.facebook.imageformat.a.n) || com.facebook.appevents.i.y(bArr, com.facebook.imageformat.a.o))) {
                                    cVar = com.facebook.imageformat.c.c;
                                } else {
                                    cVar = com.facebook.imageformat.b.l;
                                }
                            }
                        } else if (iX < 4) {
                            if (iX >= com.facebook.imageformat.a.p) {
                                cVar = com.facebook.imageformat.c.c;
                            } else {
                                cVar = com.facebook.imageformat.c.c;
                            }
                        } else if (iX >= com.facebook.imageformat.a.p) {
                            cVar = com.facebook.imageformat.c.c;
                        } else {
                            cVar = com.facebook.imageformat.c.c;
                        }
                    }
                }
            }
        } else {
            cVar = com.facebook.imageformat.b.a;
        }
        if (Intrinsics.b(cVar, com.facebook.imageformat.b.m)) {
            cVar = com.facebook.imageformat.c.c;
        }
        cVar2 = com.facebook.imageformat.c.c;
        if (cVar != cVar2) {
            return cVar;
        }
        return cVar2;
    }
}
