package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad;

import android.view.View;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.C;
import defpackage.cv9;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.l2c;
import defpackage.l57;
import defpackage.m55;
import defpackage.u44;
import defpackage.ws1;
import defpackage.y02;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.b0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f implements ir3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p c;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.AdPlaylistControllerImpl$1", f = "AdPlaylistControllerImpl.kt", i = {}, l = {216}, m = "invokeSuspend", n = {}, s = {})
    public final class a extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ m b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(m mVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.b = mVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                Ref$ObjectRef ref$ObjectRefO = y02.o(obj);
                cv9 cv9VarL = this.b.g.l();
                f fVar = new f(ref$ObjectRefO, this.b, 0);
                this.a = 1;
                if (cv9VarL.collect(fVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            l57.j();
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.AdPlaylistControllerImpl$2", f = "AdPlaylistControllerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class b extends SuspendLambda implements Function2<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.e, Continuation<? super Unit>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ m c;
        public final /* synthetic */ y d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(m mVar, y yVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.c = mVar;
            this.d = yVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.e eVar, Continuation<? super Unit> continuation) {
            return ((b) create(eVar, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.c, this.d, continuation);
            bVar.b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.e eVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.e) this.b;
            if (eVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.d) {
                com.moloco.sdk.internal.publisher.nativead.e eVar2 = this.c.b;
                if (eVar2 != null) {
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x xVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x.Companion;
                    List list = (List) eVar2.c;
                    if (list != null) {
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.p.g((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.s) eVar2.d, list, xVar, 12);
                    }
                }
                this.c.i(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.d(((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.d) eVar).a));
            } else if (eVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.a) {
                this.c.i(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b.a);
            } else if (eVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.c) {
                com.moloco.sdk.internal.publisher.nativead.e eVar3 = this.c.b;
                if (eVar3 != null) {
                    Boxing.boxBoolean(eVar3.a());
                }
                this.c.i(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.c.a);
            } else {
                if (!(eVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.b)) {
                    l2c.g();
                    return null;
                }
                ((u) this.d).a.destroy();
                Unit unit = Unit.a;
            }
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.AdPlaylistControllerImpl$3", f = "AdPlaylistControllerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class c extends SuspendLambda implements Function2<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.d, Continuation<? super Unit>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ m c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(m mVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.c = mVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.d dVar, Continuation<? super Unit> continuation) {
            return ((c) create(dVar, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.c, continuation);
            cVar.b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.d dVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.d) this.b;
            if (dVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.c) {
                com.moloco.sdk.internal.publisher.nativead.e eVar = this.c.b;
                if (eVar != null) {
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x xVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x.Linear;
                    List list = (List) eVar.c;
                    if (list != null) {
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.p.g((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.s) eVar.d, list, xVar, 12);
                    }
                }
                this.c.i(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.d(((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.c) dVar).a));
            } else if (Intrinsics.b(dVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.b.a)) {
                this.c.i(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b.a);
            } else if (Intrinsics.b(dVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.b.d)) {
                this.c.i(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.c.g);
                this.c.h();
                Unit unit = Unit.a;
            } else if (Intrinsics.b(dVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.b.b)) {
                this.c.i(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.c.b);
                m mVar = this.c;
                ArrayList arrayList = mVar.a;
                boolean z = true;
                y yVar = (y) CollectionsKt.R(arrayList.indexOf(mVar.d.getValue()) + 1, arrayList);
                if (yVar == null) {
                    z = false;
                } else {
                    mVar.j(yVar);
                }
                Boxing.boxBoolean(z);
            } else {
                if (!Intrinsics.b(dVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.b.c)) {
                    l2c.g();
                    return null;
                }
                com.moloco.sdk.internal.publisher.nativead.e eVar2 = this.c.b;
                if (eVar2 != null) {
                    Boxing.boxBoolean(eVar2.a());
                }
                this.c.i(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.c.e);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.AdPlaylistControllerImpl$4", f = "AdPlaylistControllerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class d extends SuspendLambda implements Function2<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.b, Continuation<? super Unit>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ m c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(m mVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.c = mVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.b bVar, Continuation<? super Unit> continuation) {
            return ((d) create(bVar, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.c, continuation);
            dVar.b = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            int i2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.g.a[((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.b) this.b).ordinal()];
            if (i2 == 1) {
                this.c.i(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b.a);
            } else {
                if (i2 != 2) {
                    l2c.g();
                    return null;
                }
                com.moloco.sdk.internal.publisher.nativead.e eVar = this.c.b;
                if (eVar != null) {
                    Boxing.boxBoolean(eVar.a());
                }
                this.c.i(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.c.c);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.AdPlaylistControllerImpl$5", f = "AdPlaylistControllerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class e extends SuspendLambda implements Function2<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.l, Continuation<? super Unit>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ m c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(m mVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.c = mVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.l lVar, Continuation<? super Unit> continuation) {
            return ((e) create(lVar, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.c, continuation);
            eVar.b = obj;
            return eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            int i2 = h.a[((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.l) this.b).ordinal()];
            if (i2 == 1) {
                this.c.i(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.c.g);
                this.c.h();
            } else {
                if (i2 != 2) {
                    l2c.g();
                    return null;
                }
                this.c.i(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b.a);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.AdPlaylistControllerImpl$canReplay$1", f = "AdPlaylistControllerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class C0354f extends SuspendLambda implements u44 {
        public int a;
        public /* synthetic */ Object b;
        public /* synthetic */ Object c;
        public final /* synthetic */ m d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0354f(m mVar, Continuation<? super C0354f> continuation) {
            super(3, continuation);
            this.d = mVar;
        }

        @Override // defpackage.u44
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(y yVar, Boolean bool, Continuation<? super Boolean> continuation) {
            C0354f c0354f = new C0354f(this.d, continuation);
            c0354f.b = yVar;
            c0354f.c = bool;
            return c0354f.invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x002e  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            y yVar = (y) this.b;
            Boolean bool = (Boolean) this.c;
            if (yVar != null && yVar.equals(CollectionsKt.V(this.d.a))) {
                z = Intrinsics.b(bool, Boxing.boxBoolean(true)) ? false : true;
            }
            return Boxing.boxBoolean(z);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.AdPlaylistControllerImpl$onEvent$1", f = "AdPlaylistControllerImpl.kt", i = {}, l = {264}, m = "invokeSuspend", n = {}, s = {})
    public final class g extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.e b;
        public final /* synthetic */ m c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.e eVar, m mVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.b = eVar;
            this.c = mVar;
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
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdController", "Emitting event: " + this.b, null, false, 12, null);
                b0 b0Var = this.c.f1826h;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.e eVar = this.b;
                this.a = 1;
                if (b0Var.emit(eVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            return Unit.a;
        }
    }

    public /* synthetic */ f(Object obj, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p pVar, int i2) {
        this.a = i2;
        this.b = obj;
        this.c = pVar;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.f] */
    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        int i2 = this.a;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p pVar = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ?? r3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.f) obj;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj2;
                if ((ref$ObjectRef.element instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.d) && (r3 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.c)) {
                    ((m) pVar).i(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.c.f1825h);
                }
                ref$ObjectRef.element = r3;
                break;
            case 1:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.e eVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.e) obj;
                C c2 = (C) obj2;
                Function1<Boolean, Unit> onIsPlaying = c2.getOnIsPlaying();
                if (onIsPlaying != null) {
                    onIsPlaying.invoke(Boxing.boxBoolean(eVar.a));
                }
                Function1<Boolean, Unit> onIsVisible = c2.getOnIsVisible();
                if (onIsVisible != null) {
                    onIsVisible.invoke(Boxing.boxBoolean(eVar.b));
                }
                View viewC = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k) pVar).c();
                if (viewC != null) {
                    viewC.setKeepScreenOn(eVar.c);
                }
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.blur.b bVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.blur.b) obj2;
                bVar.q = Boxing.boxBoolean(zBooleanValue);
                if (zBooleanValue) {
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k kVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k) pVar;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.v vVar = bVar.f;
                    if (vVar != null) {
                        kVar.seekTo(((Number) vVar.invoke()).longValue());
                    }
                }
                bVar.a();
                break;
        }
        return Unit.a;
    }
}
