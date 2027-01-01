package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.internal.m0;
import com.moloco.sdk.internal.n0;
import com.moloco.sdk.internal.services.y;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.a0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.d0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.e0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.i0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.j0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.u;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.w;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x;
import defpackage.a01;
import defpackage.b01;
import defpackage.d33;
import defpackage.dd1;
import defpackage.hd1;
import defpackage.j2b;
import defpackage.l2c;
import defpackage.m55;
import defpackage.qub;
import defpackage.ws1;
import io.ktor.client.HttpClient;
import io.ktor.client.plugins.HttpRequestTimeoutException;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HttpMethod;
import io.ktor.http.URLParserKt;
import io.ktor.util.AttributeKey;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class m {
    public final q a;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.j b;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i c;
    public final s d;
    public final y e;
    public final HttpClient f;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.r g;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastTrackerImpl$track$1", f = "VastTracker.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {})
    public final class a extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public Object f;
        public Object g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Object f1816h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f1817i;
        public final /* synthetic */ List<String> j;
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i k;
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f l;
        public final /* synthetic */ s m;
        public final /* synthetic */ List<com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c> n;
        public final /* synthetic */ x o;
        public final /* synthetic */ Integer p;
        public final /* synthetic */ String q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<String> list, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i iVar, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f fVar, s sVar, List<com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c> list2, x xVar, Integer num, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.j = list;
            this.k = iVar;
            this.l = fVar;
            this.m = sVar;
            this.n = list2;
            this.o = xVar;
            this.p = num;
            this.q = str;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0060  */
        /* JADX WARN: Code duplicated, block: B:13:0x0069 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:19:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:21:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:22:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:25:0x00d6  */
        /* JADX WARN: Code duplicated, block: B:27:0x00e2  */
        /* JADX WARN: Code duplicated, block: B:30:0x010a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0096 -> B:18:0x009d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x0060
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instruction units count: 304
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.m.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public m(q qVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.j jVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i iVar, s sVar, y yVar, HttpClient httpClient, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.r rVar) {
        qVar.getClass();
        jVar.getClass();
        iVar.getClass();
        sVar.getClass();
        yVar.getClass();
        httpClient.getClass();
        this.a = qVar;
        this.b = jVar;
        this.c = iVar;
        this.d = sVar;
        this.e = yVar;
        this.f = httpClient;
        this.g = rVar;
    }

    public static com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.b a(List list, com.moloco.sdk.common_adapter_internal.a aVar) {
        List list2;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.j jVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.j) obj;
            String str = jVar.c;
            if (str == null || StringsKt.V(str)) {
                if (!jVar.f.isEmpty()) {
                    arrayList.add(obj);
                }
            }
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.j jVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.j) CollectionsKt.firstOrNull(CollectionsKt.i0(arrayList, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.a(Integer.valueOf(aVar.a), Integer.valueOf(aVar.b))));
        if (jVar2 == null) {
            return null;
        }
        i0 i0Var = (i0) CollectionsKt.P(CollectionsKt.i0(jVar2.f, p.a));
        Integer num = jVar2.a;
        int iIntValue = num != null ? num.intValue() : 0;
        Integer num2 = jVar2.b;
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        com.facebook.soloader.r rVar = jVar2.d;
        String str2 = rVar != null ? rVar.a : null;
        if (rVar == null || (list2 = rVar.b) == null) {
            list2 = EmptyList.INSTANCE;
        }
        List list3 = list2;
        List list4 = jVar2.e;
        ArrayList arrayList2 = new ArrayList(dd1.o(list4, 10));
        Iterator it = list4.iterator();
        while (it.hasNext()) {
            arrayList2.add(((d0) it.next()).b);
        }
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.b(i0Var, iIntValue, iIntValue2, str2, list3, arrayList2);
    }

    public static com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.h b(List list) {
        List list2;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.q) obj).c;
            if (str == null || StringsKt.V(str)) {
                arrayList.add(obj);
            }
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.q qVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.q) CollectionsKt.firstOrNull(CollectionsKt.i0(arrayList, p.b));
        if (qVar == null) {
            return null;
        }
        i0 i0Var = qVar.f1818h;
        Integer num = qVar.a;
        int iIntValue = num != null ? num.intValue() : 0;
        Integer num2 = qVar.b;
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.r rVar = qVar.f;
        String str2 = rVar != null ? rVar.a : null;
        if (rVar == null || (list2 = rVar.b) == null) {
            list2 = EmptyList.INSTANCE;
        }
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.h(i0Var, iIntValue, iIntValue2, str2, list2, qVar.g, qVar.e, qVar.d);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    public static final Object c(m mVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.b bVar, g gVar, double d, com.moloco.sdk.common_adapter_internal.a aVar, boolean z, String str, ContinuationImpl continuationImpl) {
        e.l lVar;
        m mVar2;
        int i2;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.b bVar2;
        boolean z2;
        g gVar2;
        List list;
        String str2;
        double d2;
        com.moloco.sdk.common_adapter_internal.a aVar2;
        mVar.getClass();
        if (continuationImpl instanceof e.l) {
            lVar = (e.l) continuationImpl;
            int i3 = lVar.l;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                lVar.l = i3 - Integer.MIN_VALUE;
            } else {
                lVar = new e.l(mVar, continuationImpl);
            }
        } else {
            lVar = new e.l(mVar, continuationImpl);
        }
        Object obj = lVar.j;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = lVar.l;
        if (i4 == 0) {
            kotlin.b.b(obj);
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.info$default(molocoLogger, "VastAdLoaderImpl", "Loading wrapper vast ad: " + bVar.a, null, false, 12, null);
            int i5 = gVar != null ? gVar.a + 1 : 0;
            ArrayList arrayListC = com.facebook.l.c(gVar != null ? gVar.d.b : null, bVar.d);
            if (i5 > 4 || ((gVar != null && gVar.b.contains(bVar.a)) || !(gVar == null || gVar.c))) {
                p.g(mVar.d, arrayListC, x.WrapperLimit, 12);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k kVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_WRAPPER_LIMIT_ERROR;
                MolocoLogger.error$default(molocoLogger, "VastAdLoaderImpl", "Failed to load wrapper vast ad: " + kVar, null, false, 12, null);
                return new l0(kVar);
            }
            lVar.a = mVar;
            lVar.b = bVar;
            lVar.c = gVar;
            lVar.d = aVar;
            lVar.e = str;
            lVar.f = arrayListC;
            lVar.g = d;
            lVar.f1786h = z;
            lVar.f1787i = i5;
            lVar.l = 1;
            Object objE = mVar.e(bVar, arrayListC, lVar);
            if (objE != coroutine_suspended) {
                mVar2 = mVar;
                i2 = i5;
                obj = objE;
                bVar2 = bVar;
                z2 = z;
                gVar2 = gVar;
                list = arrayListC;
                str2 = str;
                d2 = d;
                aVar2 = aVar;
            }
        }
        if (i4 != 1) {
            if (i4 == 2) {
                kotlin.b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i2 = lVar.f1787i;
        z2 = lVar.f1786h;
        d2 = lVar.g;
        list = (List) lVar.f;
        str2 = (String) lVar.e;
        aVar2 = (com.moloco.sdk.common_adapter_internal.a) lVar.d;
        gVar2 = (g) lVar.c;
        bVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.b) lVar.b;
        mVar2 = (m) lVar.a;
        kotlin.b.b(obj);
        n0 n0Var = (n0) obj;
        if (n0Var instanceof l0) {
            MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
            mVar2.getClass();
            StringBuilder sb = new StringBuilder("Failed to load wrapper vast ad: ");
            Object obj2 = ((l0) n0Var).a;
            sb.append(obj2);
            MolocoLogger.error$default(molocoLogger2, "VastAdLoaderImpl", sb.toString(), null, false, 12, null);
            return new l0(obj2);
        }
        if (!(n0Var instanceof m0)) {
            l2c.g();
            return null;
        }
        e0 e0Var = (e0) ((m0) n0Var).a;
        ArrayList arrayListC2 = com.facebook.l.c(gVar2 != null ? gVar2.d.a : null, bVar2.c);
        ArrayList arrayListC3 = com.facebook.l.c(gVar2 != null ? gVar2.d.c : null, kotlin.collections.a.b(bVar2.e));
        Set set = gVar2 != null ? gVar2.b : null;
        String str3 = bVar2.a;
        boolean z3 = z2;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (set != null) {
            hd1.s(set, linkedHashSet);
        }
        if (str3 != null) {
            linkedHashSet.add(str3);
        }
        Boolean bool = bVar2.b;
        g gVar3 = new g(i2, linkedHashSet, bool != null ? bool.booleanValue() : true, new e(arrayListC2, list, arrayListC3));
        lVar.a = null;
        lVar.b = null;
        lVar.c = null;
        lVar.d = null;
        lVar.e = null;
        lVar.f = null;
        lVar.l = 2;
        Object objG = mVar2.g(e0Var, gVar3, d2, aVar2, z3, str2, lVar);
        return objG == coroutine_suspended ? coroutine_suspended : objG;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:27:0x0104 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:31:0x010f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0119  */
    /* JADX WARN: Code duplicated, block: B:38:0x011f A[LOOP:0: B:23:0x00f4->B:38:0x011f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x0127  */
    /* JADX WARN: Code duplicated, block: B:43:0x012b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0186 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x0187  */
    /* JADX WARN: Code duplicated, block: B:56:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:57:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:60:0x020f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0215  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0187 -> B:47:0x0192). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object d(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.m r29, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.t r30, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.e r31, double r32, com.moloco.sdk.common_adapter_internal.a r34, boolean r35, java.lang.String r36, kotlin.coroutines.jvm.internal.ContinuationImpl r37) {
        /*
            Method dump skipped, instruction units count: 846
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.m.d(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.m, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.t, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.e, double, com.moloco.sdk.common_adapter_internal.a, boolean, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:50:0x0118  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.m, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20, types: [com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.m] */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r3v13, types: [com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.m, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.m] */
    /* JADX WARN: Type inference failed for: r3v9, types: [com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.m] */
    public final Object e(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.b bVar, ArrayList arrayList, ContinuationImpl continuationImpl) {
        e.g gVar;
        ?? r2;
        Object objB;
        ?? r3;
        ?? r1;
        ?? r4;
        ?? r0;
        m0 m0Var;
        e0 e0Var;
        Object objB2;
        ?? r5 = this;
        if (continuationImpl instanceof e.g) {
            gVar = (e.g) continuationImpl;
            int i2 = gVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gVar.e = i2 - Integer.MIN_VALUE;
            } else {
                gVar = new e.g(r5, continuationImpl);
            }
        } else {
            gVar = new e.g(r5, continuationImpl);
        }
        Object objA = gVar.c;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = gVar.e;
        if (i3 == 0) {
            kotlin.b.b(objA);
            try {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "VastAdLoaderImpl", "Fetching wrapper vast tag url: " + bVar.a, null, false, 12, null);
                HttpClient httpClient = r5.f;
                String str = bVar.a;
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                AttributeKey attributeKey = HttpRequestKt.a;
                str.getClass();
                URLParserKt.b(httpRequestBuilder.a, str);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.n(httpRequestBuilder, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                HttpMethod.b.getClass();
                httpRequestBuilder.d(HttpMethod.c);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
                gVar.a = r5;
                r2 = arrayList;
                try {
                    gVar.b = r2;
                    gVar.e = 1;
                    objB = httpStatement.b(gVar);
                    r5 = r5;
                    r2 = r2;
                    if (objB != coroutine_suspended) {
                        gVar.a = r5;
                        gVar.b = r2;
                        gVar.e = 2;
                        objB2 = HttpResponseKt.b((HttpResponse) objB, Charsets.UTF_8, gVar);
                        if (objB2 != coroutine_suspended) {
                            r3 = r5;
                            r1 = r2;
                            objA = objB2;
                            String str2 = (String) objA;
                            q qVar = r3.a;
                            gVar.a = r3;
                            gVar.b = r1;
                            gVar.e = 3;
                            objA = qVar.a(str2, gVar);
                            if (objA != coroutine_suspended) {
                                r0 = r1;
                                r4 = r3;
                                if (objA instanceof m0) {
                                    m0Var = (m0) objA;
                                } else {
                                    m0Var = null;
                                }
                                if (m0Var != null) {
                                }
                                if (e0Var == null) {
                                    return new m0(e0Var);
                                }
                                r4.j(r0, x.XmlParsing);
                                MolocoLogger.error$default(MolocoLogger.INSTANCE, "VastAdLoaderImpl", "Failed to create VAST object from XML", null, false, 12, null);
                                return new l0(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_XML_PARSE_ERROR);
                            }
                        }
                    }
                    return coroutine_suspended;
                } catch (HttpRequestTimeoutException e) {
                    e = e;
                    r3 = r5;
                    r1 = r2;
                    HttpRequestTimeoutException httpRequestTimeoutException = e;
                    r3.j(r1, x.WrapperTimeout);
                    MolocoLogger.error$default(MolocoLogger.INSTANCE, "VastAdLoaderImpl", "Fetching wrapper vast tag url timed out", httpRequestTimeoutException, false, 8, null);
                    return new l0(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_WRAPPER_TIMEOUT_ERROR);
                } catch (Exception e2) {
                    e = e2;
                    r3 = r5;
                    r1 = r2;
                    Exception exc = e;
                    r3.j(r1, x.Wrapper);
                    MolocoLogger.error$default(MolocoLogger.INSTANCE, "VastAdLoaderImpl", "Fetching wrapper vast tag url fetch error", exc, false, 8, null);
                    return new l0(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_WRAPPER_FETCH_ERROR);
                }
            } catch (HttpRequestTimeoutException e3) {
                e = e3;
                r2 = arrayList;
                r3 = r5;
                r1 = r2;
                HttpRequestTimeoutException httpRequestTimeoutException2 = e;
                r3.j(r1, x.WrapperTimeout);
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "VastAdLoaderImpl", "Fetching wrapper vast tag url timed out", httpRequestTimeoutException2, false, 8, null);
                return new l0(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_WRAPPER_TIMEOUT_ERROR);
            } catch (Exception e4) {
                e = e4;
                r2 = arrayList;
                r3 = r5;
                r1 = r2;
                Exception exc2 = e;
                r3.j(r1, x.Wrapper);
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "VastAdLoaderImpl", "Fetching wrapper vast tag url fetch error", exc2, false, 8, null);
                return new l0(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_WRAPPER_FETCH_ERROR);
            }
        }
        try {
            if (i3 == 1) {
                List list = (List) gVar.b;
                m mVar = (m) gVar.a;
                kotlin.b.b(objA);
                objB = objA;
                r2 = list;
                r5 = mVar;
                gVar.a = r5;
                gVar.b = r2;
                gVar.e = 2;
                objB2 = HttpResponseKt.b((HttpResponse) objB, Charsets.UTF_8, gVar);
                if (objB2 != coroutine_suspended) {
                    r3 = r5;
                    r1 = r2;
                    objA = objB2;
                    String str3 = (String) objA;
                    q qVar2 = r3.a;
                    gVar.a = r3;
                    gVar.b = r1;
                    gVar.e = 3;
                    objA = qVar2.a(str3, gVar);
                    if (objA != coroutine_suspended) {
                        r0 = r1;
                        r4 = r3;
                    }
                }
                return coroutine_suspended;
            }
            if (i3 == 2) {
                List list2 = (List) gVar.b;
                m mVar2 = (m) gVar.a;
                kotlin.b.b(objA);
                r1 = list2;
                r3 = mVar2;
                try {
                    String str4 = (String) objA;
                    q qVar3 = r3.a;
                    gVar.a = r3;
                    gVar.b = r1;
                    gVar.e = 3;
                    objA = qVar3.a(str4, gVar);
                    if (objA != coroutine_suspended) {
                        r0 = r1;
                        r4 = r3;
                    }
                    return coroutine_suspended;
                } catch (HttpRequestTimeoutException e5) {
                    e = e5;
                    HttpRequestTimeoutException httpRequestTimeoutException3 = e;
                    r3.j(r1, x.WrapperTimeout);
                    MolocoLogger.error$default(MolocoLogger.INSTANCE, "VastAdLoaderImpl", "Fetching wrapper vast tag url timed out", httpRequestTimeoutException3, false, 8, null);
                    return new l0(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_WRAPPER_TIMEOUT_ERROR);
                } catch (Exception e6) {
                    e = e6;
                    Exception exc3 = e;
                    r3.j(r1, x.Wrapper);
                    MolocoLogger.error$default(MolocoLogger.INSTANCE, "VastAdLoaderImpl", "Fetching wrapper vast tag url fetch error", exc3, false, 8, null);
                    return new l0(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_WRAPPER_FETCH_ERROR);
                }
            }
            if (i3 != 3) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            List list3 = (List) gVar.b;
            m mVar3 = (m) gVar.a;
            kotlin.b.b(objA);
            r0 = list3;
            r4 = mVar3;
            if (objA instanceof m0) {
                m0Var = (m0) objA;
            } else {
                m0Var = null;
            }
            e0Var = m0Var != null ? (e0) m0Var.a : null;
            if (e0Var == null) {
                return new m0(e0Var);
            }
            r4.j(r0, x.XmlParsing);
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "VastAdLoaderImpl", "Failed to create VAST object from XML", null, false, 12, null);
            return new l0(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_XML_PARSE_ERROR);
        } catch (HttpRequestTimeoutException e7) {
            e = e7;
            r2 = r5;
            r5 = "Fetching wrapper vast tag url: ";
            r3 = r5;
            r1 = r2;
            HttpRequestTimeoutException httpRequestTimeoutException4 = e;
            r3.j(r1, x.WrapperTimeout);
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "VastAdLoaderImpl", "Fetching wrapper vast tag url timed out", httpRequestTimeoutException4, false, 8, null);
            return new l0(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_WRAPPER_TIMEOUT_ERROR);
        } catch (Exception e8) {
            e = e8;
            r2 = r5;
            r5 = "Fetching wrapper vast tag url: ";
            r3 = r5;
            r1 = r2;
            Exception exc4 = e;
            r3.j(r1, x.Wrapper);
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "VastAdLoaderImpl", "Fetching wrapper vast tag url fetch error", exc4, false, 8, null);
            return new l0(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_WRAPPER_FETCH_ERROR);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v7, types: [T, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k] */
    /* JADX WARN: Type inference failed for: r31v0, types: [java.util.List] */
    public final Object f(u uVar, ArrayList arrayList, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.a aVar, List list, double d, Long l, com.moloco.sdk.common_adapter_internal.a aVar2, boolean z, String str, ContinuationImpl continuationImpl) {
        e.n nVar;
        Object b01Var;
        List list2;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.a aVar3;
        Object obj;
        Ref$ObjectRef ref$ObjectRef;
        m mVar;
        u uVar2;
        ?? arrayList2;
        j0 j0Var;
        if (continuationImpl instanceof e.n) {
            nVar = (e.n) continuationImpl;
            int i2 = nVar.f1788h;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nVar.f1788h = i2 - Integer.MIN_VALUE;
            } else {
                nVar = new e.n(this, continuationImpl);
            }
        } else {
            nVar = new e.n(this, continuationImpl);
        }
        e.n nVar2 = nVar;
        Object obj2 = nVar2.f;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = nVar2.f1788h;
        if (i3 == 0) {
            kotlin.b.b(obj2);
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "VastAdLoaderImpl", "Preparing InLine RenderLinear with target linear size: " + d, null, false, 12, null);
            List list3 = uVar.c;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : list3) {
                w wVar = (w) obj3;
                String str2 = wVar.f1822i;
                if (str2 == null || StringsKt.V(str2)) {
                    if (wVar.b) {
                        String lowerCase = wVar.c.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        if (lowerCase.equals(MimeTypes.VIDEO_MP4) || lowerCase.equals(MimeTypes.VIDEO_H263) || lowerCase.equals("video/webm")) {
                            arrayList3.add(obj3);
                        }
                    }
                }
            }
            List listI0 = CollectionsKt.i0(arrayList3, new b(d, l, Boxing.boxInt(aVar2.a), Boxing.boxInt(aVar2.b)));
            if (listI0.isEmpty()) {
                j(list, x.LinearNotSupportedMedia);
                return new l0(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_LINEAR_NOT_SUPPORTED_MEDIA_ERROR);
            }
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            ref$ObjectRef2.element = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_MEDIA_FILE_UNKNOWN_ERROR;
            kotlinx.coroutines.flow.f fVar = new kotlinx.coroutines.flow.f(listI0);
            if (!(fVar instanceof a01)) {
                b01Var = fVar;
                b01Var = new b01(fVar);
            }
            b01Var = fVar;
            l lVar = new l((a01) b01Var, z, this, str, ref$ObjectRef2);
            nVar2.a = this;
            nVar2.b = uVar;
            list2 = arrayList;
            nVar2.c = list2;
            aVar3 = aVar;
            nVar2.d = aVar3;
            nVar2.e = ref$ObjectRef2;
            nVar2.f1788h = 1;
            Object objL = kotlinx.coroutines.flow.e.l(lVar, nVar2);
            if (objL == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objL;
            ref$ObjectRef = ref$ObjectRef2;
            mVar = this;
            uVar2 = uVar;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef = (Ref$ObjectRef) nVar2.e;
            aVar3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.a) nVar2.d;
            List list4 = (List) nVar2.c;
            uVar2 = (u) nVar2.b;
            mVar = (m) nVar2.a;
            kotlin.b.b(obj2);
            obj = obj2;
            list2 = list4;
        }
        Pair pair = (Pair) obj;
        if (pair == null) {
            l0 l0Var = new l0(ref$ObjectRef.element);
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            mVar.getClass();
            MolocoLogger.error$default(molocoLogger, "VastAdLoaderImpl", "Failed to load media file: " + ref$ObjectRef.element, null, false, 12, null);
            return l0Var;
        }
        w wVar2 = (w) pair.component1();
        File file = (File) pair.component2();
        MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
        mVar.getClass();
        MolocoLogger.info$default(molocoLogger2, "VastAdLoaderImpl", "Found a RenderLinear MediaFile: " + file.getAbsolutePath() + " for url: " + wVar2.a, null, false, 12, null);
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.a aVar4 = uVar2.e;
        String str3 = (aVar4 == null || (j0Var = aVar4.a) == null) ? null : j0Var.a;
        ArrayList arrayListC = com.facebook.l.c(uVar2.d, list2);
        ArrayList arrayListC2 = com.facebook.l.c(aVar4 != null ? aVar4.b : null, aVar3 != null ? aVar3.b : null);
        com.facebook.l.c(aVar4 != null ? aVar4.c : null, aVar3 != null ? aVar3.c : null);
        StringBuilder sb = new StringBuilder("Returning RenderLinear for url: ");
        sb.append(wVar2.a);
        sb.append(", with bitrate: ");
        MolocoLogger.info$default(molocoLogger2, "VastAdLoaderImpl", qub.i(sb, wVar2.f, ' '), null, false, 12, null);
        a0 a0Var = uVar2.a;
        Integer num = wVar2.f;
        String str4 = wVar2.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayListC.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj4 = arrayListC.get(i4);
            i4++;
            v vVar = ((d0) obj4).a;
            Object obj5 = linkedHashMap.get(vVar);
            if (obj5 == null) {
                ArrayList arrayList4 = new ArrayList();
                linkedHashMap.put(vVar, arrayList4);
                obj5 = arrayList4;
            }
            ((List) obj5).add(obj4);
        }
        ArrayList arrayList5 = new ArrayList(dd1.o(arrayListC2, 10));
        int size2 = arrayListC2.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj6 = arrayListC2.get(i5);
            i5++;
            arrayList5.add(((j0) obj6).a);
        }
        List listD = com.facebook.l.d(linkedHashMap, v.CreativeView);
        List listD2 = com.facebook.l.d(linkedHashMap, v.Start);
        List listD3 = com.facebook.l.d(linkedHashMap, v.FirstQuartile);
        List listD4 = com.facebook.l.d(linkedHashMap, v.Midpoint);
        List listD5 = com.facebook.l.d(linkedHashMap, v.ThirdQuartile);
        List listD6 = com.facebook.l.d(linkedHashMap, v.Complete);
        List listD7 = com.facebook.l.d(linkedHashMap, v.Mute);
        List listD8 = com.facebook.l.d(linkedHashMap, v.UnMute);
        List listD9 = com.facebook.l.d(linkedHashMap, v.Pause);
        List listD10 = com.facebook.l.d(linkedHashMap, v.Resume);
        List listD11 = com.facebook.l.d(linkedHashMap, v.Rewind);
        List listD12 = com.facebook.l.d(linkedHashMap, v.Skip);
        List listD13 = com.facebook.l.d(linkedHashMap, v.CloseLinear);
        List<d0> list5 = (List) linkedHashMap.get(v.Progress);
        if (list5 != null) {
            arrayList2 = new ArrayList();
            for (d0 d0Var : list5) {
                a0 a0Var2 = d0Var.c;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.j jVar = a0Var2 == null ? null : new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.j(d0Var.b, a0Var2);
                if (jVar != null) {
                    arrayList2.add(jVar);
                }
            }
        } else {
            arrayList2 = EmptyList.INSTANCE;
        }
        return new m0(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i(a0Var, file, num, str4, str3, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.k(arrayList5, listD, listD2, listD3, listD4, listD5, listD6, listD7, listD8, listD9, listD10, listD11, listD12, listD13, arrayList2), b(uVar2.f)));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k] */
    public final Object g(e0 e0Var, g gVar, double d, com.moloco.sdk.common_adapter_internal.a aVar, boolean z, String str, ContinuationImpl continuationImpl) {
        e.k kVar;
        int i2;
        m mVar;
        Ref$ObjectRef ref$ObjectRef;
        if (continuationImpl instanceof e.k) {
            kVar = (e.k) continuationImpl;
            int i3 = kVar.e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                kVar.e = i3 - Integer.MIN_VALUE;
            } else {
                kVar = new e.k(this, continuationImpl);
            }
        } else {
            kVar = new e.k(this, continuationImpl);
        }
        e.k kVar2 = kVar;
        Object objL = kVar2.c;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = kVar2.e;
        g gVar2 = null;
        if (i4 == 0) {
            kotlin.b.b(objL);
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "VastAdLoaderImpl", "Loading vast ad with wrapperChainParams: " + gVar, null, false, 12, null);
            List list = gVar != null ? gVar.d.b : null;
            String str2 = e0Var.b;
            List list2 = e0Var.a;
            if (str2 != null) {
                List listB = kotlin.collections.a.b(str2);
                ArrayList arrayList = new ArrayList();
                if (list != null) {
                    hd1.s(list, arrayList);
                }
                if (listB != null) {
                    hd1.s(listB, arrayList);
                }
                list = arrayList;
            } else if (list == null) {
                list = EmptyList.INSTANCE;
            }
            if (list2.isEmpty()) {
                j(list, gVar != null ? x.WrapperNoAds : null);
                return new l0(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_NO_ADS_ERROR);
            }
            if (gVar != null) {
                e eVar = gVar.d;
                List list3 = eVar.a;
                List list4 = eVar.c;
                list.getClass();
                gVar2 = new g(gVar.a, gVar.b, gVar.c, new e(list3, list, list4));
            }
            g gVar3 = gVar2;
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            ref$ObjectRef2.element = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_RENDER_AD_LOAD_ERROR;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list2.iterator();
            while (true) {
                i2 = 0;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.c cVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.c) next;
                if (cVar.a == null || new IntRange(0, 1, 1).h(cVar.a.intValue())) {
                    arrayList2.add(next);
                }
            }
            kotlinx.coroutines.flow.f fVar = new kotlinx.coroutines.flow.f(CollectionsKt.i0(arrayList2, new j(i2)));
            boolean z2 = fVar instanceof a01;
            Object b01Var = fVar;
            if (!z2) {
                b01Var = new b01(fVar);
            }
            i iVar = new i((a01) b01Var, this, gVar3, d, aVar, z, str, ref$ObjectRef2);
            kVar2.a = this;
            kVar2.b = ref$ObjectRef2;
            kVar2.e = 1;
            objL = kotlinx.coroutines.flow.e.l(iVar, kVar2);
            if (objL == coroutine_suspended) {
                return coroutine_suspended;
            }
            mVar = this;
            ref$ObjectRef = ref$ObjectRef2;
        } else {
            if (i4 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef = (Ref$ObjectRef) kVar2.b;
            mVar = (m) kVar2.a;
            kotlin.b.b(objL);
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a) objL;
        if (aVar2 != null) {
            return new m0(aVar2);
        }
        l0 l0Var = new l0(ref$ObjectRef.element);
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        mVar.getClass();
        MolocoLogger.error$default(molocoLogger, "VastAdLoaderImpl", "Failed to load linear: " + ref$ObjectRef.element, null, false, 12, null);
        return l0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object h(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar, long j, ContinuationImpl continuationImpl) {
        e.o oVar;
        m mVar = this;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar2 = aVar;
        if (continuationImpl instanceof e.o) {
            oVar = (e.o) continuationImpl;
            int i2 = oVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                oVar.e = i2 - Integer.MIN_VALUE;
            } else {
                oVar = new e.o(mVar, continuationImpl);
            }
        } else {
            oVar = new e.o(mVar, continuationImpl);
        }
        Object objL = oVar.c;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = oVar.e;
        if (i3 == 0) {
            kotlin.b.b(objL);
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "VastAdLoaderImpl", "Waiting for " + ((Object) d33.l(j)) + " to load the vast media file: " + mVar.c, null, false, 12, null);
            e.p pVar = new e.p(mVar, aVar2, null);
            oVar.a = mVar;
            oVar.b = aVar2;
            oVar.e = 1;
            objL = kotlinx.coroutines.c.l(j, pVar, oVar);
            if (objL == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a) oVar.b;
            m mVar2 = (m) oVar.a;
            kotlin.b.b(objL);
            aVar2 = aVar3;
            mVar = mVar2;
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.h hVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.h) objL;
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        mVar.getClass();
        MolocoLogger.info$default(molocoLogger, "VastAdLoaderImpl", "Either timeout occurred or media file streaming had terminal status", null, false, 12, null);
        MolocoLogger.info$default(molocoLogger, "VastAdLoaderImpl", "Stream status: " + hVar + " on timeout", null, false, 12, null);
        if (hVar == null) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i iVar = aVar2.a;
            Integer num = iVar.c;
            File file = iVar.b;
            if (!file.exists() || file.length() == 0) {
                MolocoLogger.error$default(molocoLogger, "VastAdLoaderImpl", file.getAbsolutePath() + " does not exist or is empty", null, false, 12, null);
                MolocoLogger.error$default(molocoLogger, "VastAdLoaderImpl", "Failed to start streaming media file, reporting timeout error", null, false, 12, null);
                return new l0(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_MEDIA_FILE_TIMEOUT_ERROR);
            }
            MolocoLogger.info$default(molocoLogger, "VastAdLoaderImpl", "Local vast media resource exists and has some content. Checking for bitrate information", null, false, 12, null);
            if (num == null) {
                MolocoLogger.info$default(molocoLogger, "VastAdLoaderImpl", "VAST ad playable duration cannot be determined due to no bitrate information", null, false, 12, null);
                return new l0(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_MEDIA_FILE_UNABLE_TO_DETERMINE_TIMEOUT_ERROR);
            }
            MolocoLogger.info$default(molocoLogger, "VastAdLoaderImpl", "Checking for playability of VAST ad with bitrate: " + num, null, false, 12, null);
            double length = ((double) (file.length() * 8)) / ((double) (num.intValue() * 1000));
            MolocoLogger.info$default(molocoLogger, "VastAdLoaderImpl", "VAST ad has playable duration: " + length + " seconds", null, false, 12, null);
            if (length < mVar.b.c) {
                MolocoLogger.error$default(molocoLogger, "VastAdLoaderImpl", "VAST does not have enough playable duration, so failing ", null, false, 12, null);
                return new l0(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_MEDIA_FILE_TIMEOUT_NOT_ENOUGH_PLAYABLE_ERROR);
            }
        } else {
            if (hVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.d) {
                MolocoLogger.info$default(molocoLogger, "VastAdLoaderImpl", "Streamed entire file successfully", null, false, 12, null);
                return new m0(aVar2);
            }
            if (hVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.e) {
                MolocoLogger.info$default(molocoLogger, "VastAdLoaderImpl", "Failed to stream file", null, false, 12, null);
                return new l0(p.a(((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.e) hVar).a));
            }
        }
        MolocoLogger.info$default(molocoLogger, "VastAdLoaderImpl", "Media file partially exists and ready for streaming", null, false, 12, null);
        return new m0(aVar2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b4, code lost:
    
        if (r1 == r3) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object i(java.lang.String r21, java.lang.String r22, boolean r23, kotlin.coroutines.jvm.internal.ContinuationImpl r24) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.m.i(java.lang.String, java.lang.String, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void j(List list, x xVar) {
        p.g(this.d, list, xVar, 12);
    }
}
