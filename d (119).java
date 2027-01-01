package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.internal.m0;
import com.moloco.sdk.internal.n0;
import com.moloco.sdk.internal.o0;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.AdShowListener;
import com.moloco.sdk.publisher.InterstitialAdShowListener;
import com.moloco.sdk.publisher.MolocoAd;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.MolocoAdErrorKt;
import com.moloco.sdk.publisher.MolocoAdKt;
import defpackage.abc;
import defpackage.d33;
import defpackage.dv9;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qub;
import defpackage.t76;
import defpackage.u82;
import defpackage.ws1;
import defpackage.yt9;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d implements InterstitialAdShowListener, AdShowListener {
    public final /* synthetic */ r a;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.AdLoadImpl$load$2", f = "AdLoad.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {})
    public final class b extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ o b;
        public final /* synthetic */ String c;
        public final /* synthetic */ AdLoad.Listener d;
        public final /* synthetic */ long e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(o oVar, String str, AdLoad.Listener listener, long j, Continuation<? super b> continuation) {
            super(2, continuation);
            this.b = oVar;
            this.c = str;
            this.d = listener;
            this.e = j;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.b, this.c, this.d, this.e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            com.moloco.sdk.internal.ortb.model.b0 b0Var;
            com.moloco.sdk.internal.ortb.model.b0 b0Var2;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            com.moloco.sdk.internal.ortb.model.i iVar = null;
            if (i2 == 0) {
                kotlin.b.b(obj);
                o oVar = this.b;
                String str = this.c;
                this.a = 1;
                obj = o.b(oVar, str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            String str2 = (String) obj;
            if (str2 == null) {
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, "AdLoadImpl", "Could not pre-process the bid response. Failing the load() call.", null, false, 12, null);
                AdLoad.Listener listener = this.d;
                if (listener != null) {
                    listener.onAdLoadFailed(MolocoAdErrorKt.createAdErrorInfo(this.b.b, MolocoAdError.ErrorType.AD_BID_PARSE_ERROR));
                }
                o oVar2 = this.b;
                com.moloco.sdk.acm.recorder.b bVar = oVar2.f1677h;
                com.moloco.sdk.acm.i iVar2 = oVar2.n;
                iVar2.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "failure");
                com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.Reason;
                String strC = dVar.c();
                MolocoAdError.ErrorType errorType = MolocoAdError.ErrorType.AD_BID_PARSE_ERROR;
                iVar2.a(strC, String.valueOf(errorType.getErrorCode()));
                com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.AdType;
                String strC2 = dVar2.c();
                String strName = this.b.f.name();
                Locale locale = Locale.ROOT;
                String lowerCase = strName.toLowerCase(locale);
                lowerCase.getClass();
                iVar2.a(strC2, lowerCase);
                ((com.moloco.sdk.acm.recorder.c) bVar).b(iVar2);
                com.moloco.sdk.acm.recorder.b bVar2 = this.b.f1677h;
                com.moloco.sdk.acm.d dVar3 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.LoadAdFailed.c());
                dVar3.a(dVar.c(), String.valueOf(errorType.getErrorCode()));
                String strC3 = dVar2.c();
                String lowerCase2 = this.b.f.name().toLowerCase(locale);
                lowerCase2.getClass();
                dVar3.a(strC3, lowerCase2);
                ((com.moloco.sdk.acm.recorder.c) bVar2).a(dVar3);
                return Unit.a;
            }
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.info$default(molocoLogger, "AdLoad", "Processed the bidResponse, proceeding with the load() call.", null, false, 12, null);
            AdLoad.Listener listener2 = this.d;
            o oVar3 = this.b;
            com.moloco.sdk.acm.i iVar3 = oVar3.n;
            AdFormatType adFormatType = oVar3.f;
            com.moloco.sdk.acm.recorder.b bVar3 = oVar3.f1677h;
            Function0 function0 = oVar3.f1678i;
            iVar3.getClass();
            adFormatType.getClass();
            bVar3.getClass();
            q qVar = new q(listener2, (o0) com.moloco.sdk.internal.a.a.getValue(), iVar3, adFormatType, bVar3, function0);
            if (Intrinsics.b(this.b.l, str2)) {
                o oVar4 = this.b;
                if (oVar4.k) {
                    MolocoAd molocoAdCreateAdInfo$default = MolocoAdKt.createAdInfo$default(oVar4.b, null, null, 6, null);
                    long j = this.e;
                    o oVar5 = this.b;
                    com.moloco.sdk.internal.ortb.model.z zVarA = o.a(oVar5, oVar5.m);
                    qVar.b(molocoAdCreateAdInfo$default, j, (zVarA == null || (b0Var2 = zVarA.d) == null) ? null : b0Var2.d);
                    o oVar6 = this.b;
                    com.moloco.sdk.internal.ortb.model.z zVarA2 = o.a(oVar6, oVar6.m);
                    if (zVarA2 != null && (b0Var = zVarA2.d) != null) {
                        iVar = b0Var.d;
                    }
                    qVar.c(molocoAdCreateAdInfo$default, iVar);
                    return Unit.a;
                }
                yt9 yt9Var = oVar4.o;
                if (yt9Var != null && yt9Var.isActive()) {
                    StringBuilder sb = new StringBuilder("Already loading ad ");
                    sb.append(this.b.f);
                    sb.append(' ');
                    MolocoLogger.info$default(molocoLogger, "AdLoad", dv9.l(sb, this.b.b, ". Returning"), null, false, 12, null);
                    return Unit.a;
                }
            }
            o oVar7 = this.b;
            long j2 = this.e;
            yt9 yt9Var2 = oVar7.o;
            if (yt9Var2 != null) {
                yt9Var2.h(null);
            }
            oVar7.o = ki1.C(oVar7.j, null, null, new C0323d(oVar7, str2, qVar, j2, null), 3);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.AdLoadImpl", f = "AdLoad.kt", i = {0}, l = {169}, m = "processBidResponse", n = {"bidResponseJson"}, s = {"L$0"})
    public final class c extends ContinuationImpl {
        public Object a;
        public /* synthetic */ Object b;
        public final /* synthetic */ o c;
        public int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(o oVar, Continuation<? super c> continuation) {
            super(continuation);
            this.c = oVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return o.b(this.c, null, this);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.AdLoadImpl$startLoadJob$1", f = "AdLoad.kt", i = {}, l = {194}, m = "invokeSuspend", n = {}, s = {})
    public final class C0323d extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public Object a;
        public long b;
        public int c;
        public /* synthetic */ Object d;
        public final /* synthetic */ o e;
        public final /* synthetic */ String f;
        public final /* synthetic */ k0 g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ long f1664h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0323d(o oVar, String str, k0 k0Var, long j, Continuation<? super C0323d> continuation) {
            super(2, continuation);
            this.e = oVar;
            this.f = str;
            this.g = k0Var;
            this.f1664h = j;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C0323d) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0323d c0323d = new C0323d(this.e, this.f, this.g, this.f1664h, continuation);
            c0323d.d = obj;
            return c0323d;
        }

        /* JADX WARN: Code duplicated, block: B:101:0x01d0  */
        /* JADX WARN: Code duplicated, block: B:108:0x0207  */
        /* JADX WARN: Code duplicated, block: B:55:0x00f3  */
        /* JADX WARN: Code duplicated, block: B:66:0x0130  */
        /* JADX WARN: Code duplicated, block: B:74:0x014e  */
        /* JADX WARN: Code duplicated, block: B:75:0x0155  */
        /* JADX WARN: Code duplicated, block: B:77:0x0158  */
        /* JADX WARN: Code duplicated, block: B:84:0x017c  */
        /* JADX WARN: Code duplicated, block: B:89:0x0193  */
        /* JADX WARN: Code duplicated, block: B:90:0x0195  */
        /* JADX WARN: Code duplicated, block: B:92:0x0199 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:96:0x01a2  */
        /* JADX WARN: Code duplicated, block: B:98:0x01a9  */
        /* JADX WARN: Instruction removed from duplicated block: B:101:0x01d0, please report this as an issue */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            o oVar;
            com.moloco.sdk.internal.ortb.model.d0 d0Var;
            long j;
            Object objS;
            k0 k0Var;
            com.moloco.sdk.internal.ortb.model.z zVarA;
            Integer num;
            AdFormatType adFormatType;
            String str;
            Integer num2;
            ListBuilder listBuilderA;
            com.moloco.sdk.internal.e0 e0VarB;
            com.moloco.sdk.internal.ortb.model.z zVarA2;
            com.moloco.sdk.internal.ortb.model.b0 b0Var;
            com.moloco.sdk.internal.ortb.model.z zVarA3;
            com.moloco.sdk.internal.ortb.model.b0 b0Var2;
            com.moloco.sdk.internal.o oVar2;
            String strU;
            Map mapD;
            com.moloco.sdk.internal.ortb.model.b0 b0Var3;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.c;
            com.moloco.sdk.internal.ortb.model.i iVar = null;
            if (i2 == 0) {
                kotlin.b.b(obj);
                ws1 ws1Var = (ws1) this.d;
                o oVar3 = this.e;
                oVar3.k = false;
                if (!Intrinsics.b(oVar3.l, this.f)) {
                    o oVar4 = this.e;
                    oVar4.l = this.f;
                    oVar4.m = null;
                }
                oVar = this.e;
                d0Var = oVar.m;
                if (d0Var == null) {
                    String str2 = this.f;
                    k0 k0Var2 = this.g;
                    j = this.f1664h;
                    abc.x(ws1Var);
                    com.moloco.sdk.internal.ortb.d dVar = oVar.d;
                    this.d = oVar;
                    this.a = k0Var2;
                    this.b = j;
                    this.c = 1;
                    dVar.getClass();
                    pa2 pa2Var = ow2.a;
                    objS = ki1.S(u82.b, new com.moloco.sdk.internal.ortb.c.a(dVar, str2, null), this);
                    if (objS == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    k0Var = k0Var2;
                }
                if (d0Var != null) {
                    zVarA = o.a(this.e, d0Var);
                } else {
                    zVarA = null;
                }
                if (zVarA == null) {
                    k0 k0Var3 = this.g;
                    o oVar5 = this.e;
                    com.moloco.sdk.internal.e0 e0VarB2 = com.moloco.sdk.internal.f0.b(oVar5.b, MolocoAdError.ErrorType.AD_BID_PARSE_ERROR, com.moloco.sdk.internal.o.BID_LOAD_ERROR_CANNOT_PARSE_BID_RESPONSE, kotlin.collections.b.d());
                    zVarA3 = o.a(oVar5, oVar5.m);
                    if (zVarA3 != null && (b0Var2 = zVarA3.d) != null) {
                        iVar = b0Var2.d;
                    }
                    ((q) k0Var3).a(e0VarB2, iVar);
                    return Unit.a;
                }
                num = zVarA.g;
                o oVar6 = this.e;
                adFormatType = oVar6.f;
                str = oVar6.b;
                adFormatType.getClass();
                str.getClass();
                if (adFormatType != AdFormatType.INLINE_ADAPTIVE_BANNER || adFormatType == AdFormatType.ANCHORED_ADAPTIVE_BANNER) {
                    num2 = zVarA.f1645h;
                    if (num != null || num2 == null) {
                        listBuilderA = kotlin.collections.a.a();
                        if (num == null) {
                            listBuilderA.add("w");
                        }
                        if (num2 == null) {
                            listBuilderA.add("h");
                        }
                        e0VarB = com.moloco.sdk.internal.f0.b(str, MolocoAdError.ErrorType.AD_BID_PARSE_ERROR, com.moloco.sdk.internal.o.BID_LOAD_ERROR_PARSE_MISSING_REQUIRED_FIELD, t76.c(new Pair("missing_fields", CollectionsKt.U(listBuilderA.build(), ",", null, null, null, 62))));
                    } else {
                        e0VarB = null;
                    }
                } else {
                    e0VarB = null;
                }
                if (e0VarB != null) {
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h hVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h) this.e.c.invoke(zVarA);
                    long j2 = ((d33) this.e.a.invoke(Boxing.boxLong(this.f1664h))).a;
                    o oVar7 = this.e;
                    k0 k0Var4 = this.g;
                    com.facebook.login.j jVar = new com.facebook.login.j();
                    jVar.a = oVar7;
                    jVar.b = k0Var4;
                    jVar.c = zVarA;
                    hVar.a(j2, jVar);
                    return Unit.a;
                }
                MolocoLogger.INSTANCE.error("AdLoad", "Adaptive banner bid response missing required dimension fields: " + ((String) e0VarB.c.get("missing_fields")), null, true);
                k0 k0Var5 = this.g;
                o oVar8 = this.e;
                zVarA2 = o.a(oVar8, oVar8.m);
                if (zVarA2 != null && (b0Var = zVarA2.d) != null) {
                    iVar = b0Var.d;
                }
                ((q) k0Var5).a(e0VarB, iVar);
                return Unit.a;
            }
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j3 = this.b;
            k0Var = (k0) this.a;
            oVar = (o) this.d;
            kotlin.b.b(obj);
            j = j3;
            objS = obj;
            n0 n0Var = (n0) objS;
            if (!(n0Var instanceof m0)) {
                if (!(n0Var instanceof l0)) {
                    l2c.g();
                    return null;
                }
                Object obj2 = ((l0) n0Var).a;
                com.moloco.sdk.internal.ortb.c cVar = (com.moloco.sdk.internal.ortb.c) obj2;
                oVar.getClass();
                if (cVar instanceof com.moloco.sdk.internal.ortb.a) {
                    oVar2 = com.moloco.sdk.internal.o.BID_LOAD_ERROR_PARSE_INVALID_JSON;
                } else {
                    if (!(cVar instanceof com.moloco.sdk.internal.ortb.b)) {
                        l2c.g();
                        return null;
                    }
                    oVar2 = com.moloco.sdk.internal.o.BID_LOAD_ERROR_PARSE_MISSING_REQUIRED_FIELD;
                }
                com.moloco.sdk.internal.ortb.a aVar = obj2 instanceof com.moloco.sdk.internal.ortb.a ? (com.moloco.sdk.internal.ortb.a) obj2 : null;
                Exception exc = aVar != null ? aVar.a : null;
                com.moloco.sdk.internal.ortb.b bVar = obj2 instanceof com.moloco.sdk.internal.ortb.b ? (com.moloco.sdk.internal.ortb.b) obj2 : null;
                List list = bVar != null ? bVar.a : null;
                if (list == null) {
                    strU = "";
                } else {
                    List list2 = !list.isEmpty() ? list : null;
                    if (list2 != null) {
                        strU = CollectionsKt.U(list2, ",", " missingFields=", null, null, 60);
                    } else {
                        strU = "";
                    }
                }
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "AdLoad", "startLoadJob failed to parse BID json string. subType=" + oVar2 + strU, exc, false, 8, null);
                if (list == null) {
                    mapD = kotlin.collections.b.d();
                } else {
                    List list3 = !list.isEmpty() ? list : null;
                    if (list3 == null || (mapD = qub.n("missing_fields", CollectionsKt.U(list3, ",", null, null, null, 62))) == null) {
                        mapD = kotlin.collections.b.d();
                    }
                }
                ((q) k0Var).a(com.moloco.sdk.internal.f0.b(oVar.b, MolocoAdError.ErrorType.AD_BID_PARSE_ERROR, oVar2, mapD), null);
                return Unit.a;
            }
            com.moloco.sdk.internal.ortb.model.d0 d0Var2 = (com.moloco.sdk.internal.ortb.model.d0) ((m0) n0Var).a;
            oVar.m = d0Var2;
            MolocoAd molocoAdCreateAdInfo$default = MolocoAdKt.createAdInfo$default(oVar.b, null, null, 6, null);
            com.moloco.sdk.internal.ortb.model.z zVarA4 = o.a(oVar, oVar.m);
            ((q) k0Var).b(molocoAdCreateAdInfo$default, j, (zVarA4 == null || (b0Var3 = zVarA4.d) == null) ? null : b0Var3.d);
            d0Var = d0Var2;
            if (d0Var != null) {
                zVarA = o.a(this.e, d0Var);
            } else {
                zVarA = null;
            }
            if (zVarA == null) {
                k0 k0Var6 = this.g;
                o oVar9 = this.e;
                com.moloco.sdk.internal.e0 e0VarB3 = com.moloco.sdk.internal.f0.b(oVar9.b, MolocoAdError.ErrorType.AD_BID_PARSE_ERROR, com.moloco.sdk.internal.o.BID_LOAD_ERROR_CANNOT_PARSE_BID_RESPONSE, kotlin.collections.b.d());
                zVarA3 = o.a(oVar9, oVar9.m);
                if (zVarA3 != null) {
                    iVar = b0Var2.d;
                }
                ((q) k0Var6).a(e0VarB3, iVar);
                return Unit.a;
            }
            num = zVarA.g;
            o oVar10 = this.e;
            adFormatType = oVar10.f;
            str = oVar10.b;
            adFormatType.getClass();
            str.getClass();
            if (adFormatType != AdFormatType.INLINE_ADAPTIVE_BANNER) {
                num2 = zVarA.f1645h;
                if (num != null) {
                }
                listBuilderA = kotlin.collections.a.a();
                if (num == null) {
                    listBuilderA.add("w");
                }
                if (num2 == null) {
                    listBuilderA.add("h");
                }
                e0VarB = com.moloco.sdk.internal.f0.b(str, MolocoAdError.ErrorType.AD_BID_PARSE_ERROR, com.moloco.sdk.internal.o.BID_LOAD_ERROR_PARSE_MISSING_REQUIRED_FIELD, t76.c(new Pair("missing_fields", CollectionsKt.U(listBuilderA.build(), ",", null, null, null, 62))));
            } else {
                num2 = zVarA.f1645h;
                if (num != null) {
                }
                listBuilderA = kotlin.collections.a.a();
                if (num == null) {
                    listBuilderA.add("w");
                }
                if (num2 == null) {
                    listBuilderA.add("h");
                }
                e0VarB = com.moloco.sdk.internal.f0.b(str, MolocoAdError.ErrorType.AD_BID_PARSE_ERROR, com.moloco.sdk.internal.o.BID_LOAD_ERROR_PARSE_MISSING_REQUIRED_FIELD, t76.c(new Pair("missing_fields", CollectionsKt.U(listBuilderA.build(), ",", null, null, null, 62))));
            }
            if (e0VarB != null) {
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h hVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h) this.e.c.invoke(zVarA);
                long j4 = ((d33) this.e.a.invoke(Boxing.boxLong(this.f1664h))).a;
                o oVar11 = this.e;
                k0 k0Var7 = this.g;
                com.facebook.login.j jVar2 = new com.facebook.login.j();
                jVar2.a = oVar11;
                jVar2.b = k0Var7;
                jVar2.c = zVarA;
                hVar2.a(j4, jVar2);
                return Unit.a;
            }
            MolocoLogger.INSTANCE.error("AdLoad", "Adaptive banner bid response missing required dimension fields: " + ((String) e0VarB.c.get("missing_fields")), null, true);
            k0 k0Var8 = this.g;
            o oVar12 = this.e;
            zVarA2 = o.a(oVar12, oVar12.m);
            if (zVarA2 != null) {
                iVar = b0Var.d;
            }
            ((q) k0Var8).a(e0VarB, iVar);
            return Unit.a;
        }
    }

    public d(InterstitialAdShowListener interstitialAdShowListener) {
        this.a = new r(interstitialAdShowListener);
    }

    @Override // com.moloco.sdk.publisher.AdShowListener
    public final void onAdClicked(MolocoAd molocoAd) {
        molocoAd.getClass();
        this.a.onAdClicked(molocoAd);
    }

    @Override // com.moloco.sdk.publisher.AdShowListener
    public final void onAdHidden(MolocoAd molocoAd) {
        molocoAd.getClass();
        this.a.onAdHidden(molocoAd);
    }

    @Override // com.moloco.sdk.publisher.AdShowListener
    public final void onAdShowFailed(MolocoAdError molocoAdError) {
        molocoAdError.getClass();
        this.a.onAdShowFailed(molocoAdError);
    }

    @Override // com.moloco.sdk.publisher.AdShowListener
    public final void onAdShowSuccess(MolocoAd molocoAd) {
        molocoAd.getClass();
        this.a.onAdShowSuccess(molocoAd);
    }
}
