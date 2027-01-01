package com.moloco.sdk.internal.services.init;

import android.content.SharedPreferences;
import android.util.Base64;
import com.moloco.sdk.c5;
import com.moloco.sdk.internal.MolocoLogger;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class h extends i {
    public final int a;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.services.init.InitCacheImpl$clearAll$2", f = "InitCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class b extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ f b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(f fVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.b = fVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            this.b.a.edit().clear().commit();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.services.init.InitCacheImpl$clearCache$2", f = "InitCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class c extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ com.moloco.sdk.acm.recorder.b b;
        public final /* synthetic */ a c;
        public final /* synthetic */ f d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(com.moloco.sdk.acm.recorder.b bVar, a aVar, f fVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.b = bVar;
            this.c = aVar;
            this.d = fVar;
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            com.moloco.sdk.acm.i iVarC = ((com.moloco.sdk.acm.recorder.c) this.b).c("SDKInitCacheClear");
            try {
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                MolocoLogger.info$default(molocoLogger, "InitCacheImpl", "Clearing cache for cacheKey: ".concat(this.c.a()), null, false, 12, null);
                SharedPreferences.Editor editorEdit = this.d.a.edit();
                f fVar = this.d;
                a aVar = this.c;
                editorEdit.getClass();
                fVar.getClass();
                aVar.getClass();
                Iterator it = EmptyList.INSTANCE.iterator();
                while (it.hasNext()) {
                    editorEdit.remove((String) it.next());
                }
                editorEdit.remove(this.c.a());
                if (editorEdit.commit()) {
                    MolocoLogger.info$default(molocoLogger, "InitCacheImpl", "Successfully cleared cache for cacheKey: " + this.c.a(), null, false, 12, null);
                    com.moloco.sdk.acm.recorder.b bVar = this.b;
                    com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d("SDKInitCacheClear");
                    dVar.a("Result", "success");
                    ((com.moloco.sdk.acm.recorder.c) bVar).a(dVar);
                    com.moloco.sdk.acm.recorder.b bVar2 = this.b;
                    iVarC.a("Result", "success");
                    ((com.moloco.sdk.acm.recorder.c) bVar2).b(iVarC);
                } else {
                    MolocoLogger.warn$default(molocoLogger, "InitCacheImpl", "Failed to clear cache for cacheKey: " + this.c.a(), null, false, 12, null);
                    com.moloco.sdk.acm.recorder.b bVar3 = this.b;
                    com.moloco.sdk.acm.d dVar2 = new com.moloco.sdk.acm.d("SDKInitCacheClear");
                    dVar2.a("Result", "failure");
                    dVar2.a("Reason", "commit_failure");
                    ((com.moloco.sdk.acm.recorder.c) bVar3).a(dVar2);
                    com.moloco.sdk.acm.recorder.b bVar4 = this.b;
                    iVarC.a("Result", "failure");
                    iVarC.a("Reason", "commit_failure");
                    ((com.moloco.sdk.acm.recorder.c) bVar4).b(iVarC);
                }
            } catch (Exception e) {
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, "InitCacheImpl", "Failed to clear cache for cacheKey: " + this.c.a() + " with exception", e, false, 8, null);
                com.moloco.sdk.acm.recorder.b bVar5 = this.b;
                com.moloco.sdk.acm.d dVar3 = new com.moloco.sdk.acm.d("SDKInitCacheClear");
                dVar3.a("Result", "failure");
                dVar3.a("Reason", e.getClass().getSimpleName());
                ((com.moloco.sdk.acm.recorder.c) bVar5).a(dVar3);
                com.moloco.sdk.acm.recorder.b bVar6 = this.b;
                iVarC.a("Result", "failure");
                iVarC.a("Reason", e.getClass().getSimpleName());
                ((com.moloco.sdk.acm.recorder.c) bVar6).b(iVarC);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.services.init.InitCacheImpl$get$2", f = "InitCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class d extends SuspendLambda implements Function2<ws1, Continuation<? super c5>, Object> {
        public int a;
        public final /* synthetic */ com.moloco.sdk.acm.recorder.b b;
        public final /* synthetic */ a c;
        public final /* synthetic */ f d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(com.moloco.sdk.acm.recorder.b bVar, a aVar, f fVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.b = bVar;
            this.c = aVar;
            this.d = fVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super c5> continuation) {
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
            com.moloco.sdk.acm.i iVarC = ((com.moloco.sdk.acm.recorder.c) this.b).c("SDKInitCacheRead");
            try {
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                MolocoLogger.info$default(molocoLogger, "InitCacheImpl", "Reading cache for cacheKey: ".concat(this.c.a()), null, false, 12, null);
                f fVar = this.d;
                f.a(fVar, this.c, fVar.a);
                String string = this.d.a.getString(this.c.a(), null);
                c5 c5VarN = string != null ? c5.n(Base64.decode(string, 0)) : null;
                if (c5VarN != null) {
                    MolocoLogger.info$default(molocoLogger, "InitCacheImpl", "Successfully read cache for cacheKey: ".concat(this.c.a()), null, false, 12, null);
                    com.moloco.sdk.acm.recorder.b bVar = this.b;
                    iVarC.a("Result", "success");
                    ((com.moloco.sdk.acm.recorder.c) bVar).b(iVarC);
                    com.moloco.sdk.acm.recorder.b bVar2 = this.b;
                    com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d("SDKInitCacheRead");
                    dVar.a("Result", "success");
                    ((com.moloco.sdk.acm.recorder.c) bVar2).a(dVar);
                    return c5VarN;
                }
                MolocoLogger.info$default(molocoLogger, "InitCacheImpl", "Failed to read from cache (cache_miss) for cacheKey: ".concat(this.c.a()), null, false, 12, null);
                com.moloco.sdk.acm.recorder.b bVar3 = this.b;
                iVarC.a("Result", "failure");
                iVarC.a("Reason", "cache_miss");
                ((com.moloco.sdk.acm.recorder.c) bVar3).b(iVarC);
                com.moloco.sdk.acm.recorder.b bVar4 = this.b;
                com.moloco.sdk.acm.d dVar2 = new com.moloco.sdk.acm.d("SDKInitCacheRead");
                dVar2.a("Result", "failure");
                dVar2.a("Reason", "cache_miss");
                ((com.moloco.sdk.acm.recorder.c) bVar4).a(dVar2);
                return c5VarN;
            } catch (Exception e) {
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, "InitCacheImpl", "Failed to read cache for cacheKey: " + this.c.a() + " with exception", e, false, 8, null);
                com.moloco.sdk.acm.recorder.b bVar5 = this.b;
                iVarC.a("Result", "failure");
                iVarC.a("Reason", e.getClass().getSimpleName());
                ((com.moloco.sdk.acm.recorder.c) bVar5).b(iVarC);
                com.moloco.sdk.acm.recorder.b bVar6 = this.b;
                com.moloco.sdk.acm.d dVar3 = new com.moloco.sdk.acm.d("SDKInitCacheRead");
                dVar3.a("Result", "failure");
                dVar3.a("Reason", e.getClass().getSimpleName());
                ((com.moloco.sdk.acm.recorder.c) bVar6).a(dVar3);
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.services.init.InitCacheImpl$updateCache$2", f = "InitCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class e extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ com.moloco.sdk.acm.recorder.b b;
        public final /* synthetic */ a c;
        public final /* synthetic */ c5 d;
        public final /* synthetic */ f e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(com.moloco.sdk.acm.recorder.b bVar, a aVar, c5 c5Var, f fVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.b = bVar;
            this.c = aVar;
            this.d = c5Var;
            this.e = fVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((e) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.b, this.c, this.d, this.e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean zCommit;
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            com.moloco.sdk.acm.i iVarC = ((com.moloco.sdk.acm.recorder.c) this.b).c("SDKInitCacheWrite");
            try {
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                MolocoLogger.info$default(molocoLogger, "InitCacheImpl", "Updating cache for cacheKey: ".concat(this.c.a()), null, false, 12, null);
                boolean z = false;
                String strEncodeToString = Base64.encodeToString(this.d.toByteArray(), 0);
                if (strEncodeToString == null || strEncodeToString.length() == 0) {
                    zCommit = false;
                    MolocoLogger.warn$default(molocoLogger, "InitCacheImpl", "Failed to encode SDKInitResponse for cacheKey: ".concat(this.c.a()), null, false, 12, null);
                    z = true;
                } else {
                    zCommit = false;
                }
                if (!z) {
                    zCommit = this.e.a.edit().putString(this.c.a(), strEncodeToString).commit();
                }
                if (zCommit) {
                    MolocoLogger.info$default(molocoLogger, "InitCacheImpl", "Successfully updated cache for cacheKey: ".concat(this.c.a()), null, false, 12, null);
                    com.moloco.sdk.acm.recorder.b bVar = this.b;
                    iVarC.a("Result", "success");
                    ((com.moloco.sdk.acm.recorder.c) bVar).b(iVarC);
                    com.moloco.sdk.acm.recorder.b bVar2 = this.b;
                    com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d("SDKInitCacheWrite");
                    dVar.a("Result", "success");
                    ((com.moloco.sdk.acm.recorder.c) bVar2).a(dVar);
                } else {
                    String str = z ? "encoding_failure" : "commit_failure";
                    MolocoLogger.warn$default(molocoLogger, "InitCacheImpl", "Failed to update cache for cacheKey: " + this.c.a() + " with error: " + str, null, false, 12, null);
                    com.moloco.sdk.acm.recorder.b bVar3 = this.b;
                    iVarC.a("Result", "failure");
                    iVarC.a("Reason", str);
                    ((com.moloco.sdk.acm.recorder.c) bVar3).b(iVarC);
                    com.moloco.sdk.acm.recorder.b bVar4 = this.b;
                    com.moloco.sdk.acm.d dVar2 = new com.moloco.sdk.acm.d("SDKInitCacheWrite");
                    dVar2.a("Result", "failure");
                    dVar2.a("Reason", str);
                    ((com.moloco.sdk.acm.recorder.c) bVar4).a(dVar2);
                }
            } catch (Exception e) {
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, "InitCacheImpl", "Failed to update cache for cacheKey: " + this.c.a() + " with exception", e, false, 8, null);
                com.moloco.sdk.acm.recorder.b bVar5 = this.b;
                iVarC.a("Result", "failure");
                iVarC.a("Reason", e.getClass().getSimpleName());
                ((com.moloco.sdk.acm.recorder.c) bVar5).b(iVarC);
                com.moloco.sdk.acm.recorder.b bVar6 = this.b;
                com.moloco.sdk.acm.d dVar3 = new com.moloco.sdk.acm.d("SDKInitCacheWrite");
                dVar3.a("Result", "failure");
                dVar3.a("Reason", e.getClass().getSimpleName());
                ((com.moloco.sdk.acm.recorder.c) bVar6).a(dVar3);
            }
            return Unit.a;
        }
    }

    public h(int i2) {
        this.a = i2;
    }
}
