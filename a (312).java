package com.moloco.sdk.internal.services.events;

import android.net.Uri;
import android.os.Build;
import android.util.Base64;
import com.facebook.appevents.m;
import com.google.protobuf.GeneratedMessageLite;
import com.moloco.sdk.UserIntent$UserAdInteractionExt$Button$Type;
import com.moloco.sdk.UserIntent$UserAdInteractionExt$Device$OsType;
import com.moloco.sdk.UserIntent$UserAdInteractionExt$Network$ConnectionType;
import com.moloco.sdk.a6;
import com.moloco.sdk.a7;
import com.moloco.sdk.b6;
import com.moloco.sdk.c6;
import com.moloco.sdk.d6;
import com.moloco.sdk.e6;
import com.moloco.sdk.h6;
import com.moloco.sdk.i6;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.a0;
import com.moloco.sdk.internal.services.f;
import com.moloco.sdk.internal.services.l;
import com.moloco.sdk.internal.services.n;
import com.moloco.sdk.internal.services.o;
import com.moloco.sdk.internal.services.q;
import com.moloco.sdk.internal.services.r;
import com.moloco.sdk.internal.services.s;
import com.moloco.sdk.j6;
import com.moloco.sdk.k6;
import com.moloco.sdk.n6;
import com.moloco.sdk.p6;
import com.moloco.sdk.q6;
import com.moloco.sdk.r6;
import com.moloco.sdk.s6;
import com.moloco.sdk.v6;
import com.moloco.sdk.x5;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h1;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.g;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.h;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i;
import com.moloco.sdk.y5;
import com.moloco.sdk.y6;
import com.moloco.sdk.z6;
import defpackage.dd1;
import defpackage.j2b;
import defpackage.l2c;
import defpackage.m55;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a implements i {
    public final s a;
    public final com.moloco.sdk.internal.services.c b;
    public final q c;
    public final f d;
    public final com.moloco.sdk.internal.services.usertracker.b e;
    public final n f;
    public final com.moloco.sdk.internal.services.proto.a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f1698h;

    /* JADX INFO: renamed from: com.moloco.sdk.internal.services.events.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.services.events.CustomUserEventBuilderServiceImpl", f = "CustomUserEventBuilderServiceImpl.kt", i = {0, 0, 0, 0}, l = {67}, m = "userAdInteractionExt", n = {"this", "interaction", "$this$userAdInteractionExt_u24lambda_u240", "eventTimestamp"}, s = {"L$0", "L$1", "L$3", "J$0"})
    public final class C0326a extends ContinuationImpl {
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public long f;
        public /* synthetic */ Object g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f1700i;

        public C0326a(Continuation<? super C0326a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.g = obj;
            this.f1700i |= Integer.MIN_VALUE;
            return a.this.b(0L, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.services.events.CustomUserEventBuilderServiceImpl", f = "CustomUserEventBuilderServiceImpl.kt", i = {0}, l = {52}, m = "userAdInteractionExtAsQueryParameter", n = {"url"}, s = {"L$0"})
    public final class b extends ContinuationImpl {
        public Object a;
        public /* synthetic */ Object b;
        public int d;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return a.this.a(0L, null, null, this);
        }
    }

    public a(s sVar, com.moloco.sdk.internal.services.c cVar, q qVar, f fVar, com.moloco.sdk.internal.services.usertracker.b bVar, n nVar, com.moloco.sdk.internal.services.proto.a aVar, c cVar2) {
        sVar.getClass();
        cVar.getClass();
        qVar.getClass();
        fVar.getClass();
        bVar.getClass();
        nVar.getClass();
        aVar.getClass();
        cVar2.getClass();
        this.a = sVar;
        this.b = cVar;
        this.c = qVar;
        this.d = fVar;
        this.e = bVar;
        this.f = nVar;
        this.g = aVar;
        this.f1698h = cVar2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, h hVar, String str, ContinuationImpl continuationImpl) {
        b bVar;
        if (continuationImpl instanceof b) {
            bVar = (b) continuationImpl;
            int i2 = bVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bVar.d = i2 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuationImpl);
            }
        } else {
            bVar = new b(continuationImpl);
        }
        Object objB = bVar.b;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = bVar.d;
        if (i3 == 0) {
            kotlin.b.b(objB);
            if (!this.f1698h.a.a) {
                MolocoLogger.debug$default(MolocoLogger.INSTANCE, "CustomUserEventBuilderServiceImpl", "Event reporting config disabled, UserAdInteractionExt not reporting", false, 4, null);
                return str;
            }
            bVar.a = str;
            bVar.d = 1;
            objB = b(j, hVar, bVar);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = (String) bVar.a;
            kotlin.b.b(objB);
        }
        String string = Uri.parse(str).buildUpon().appendQueryParameter("user_ad_interaction_ext", (String) objB).build().toString();
        string.getClass();
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0088  */
    /* JADX WARN: Code duplicated, block: B:25:0x0090  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:37:0x0111  */
    /* JADX WARN: Code duplicated, block: B:41:0x012d  */
    /* JADX WARN: Code duplicated, block: B:45:0x014b  */
    /* JADX WARN: Code duplicated, block: B:46:0x014e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0151  */
    /* JADX WARN: Code duplicated, block: B:48:0x0154  */
    /* JADX WARN: Code duplicated, block: B:49:0x0157  */
    /* JADX WARN: Code duplicated, block: B:50:0x015a  */
    /* JADX WARN: Code duplicated, block: B:51:0x015d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0160  */
    /* JADX WARN: Code duplicated, block: B:53:0x0163  */
    /* JADX WARN: Code duplicated, block: B:56:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:58:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:59:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:61:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:64:0x0223  */
    /* JADX WARN: Code duplicated, block: B:65:0x0230  */
    /* JADX WARN: Code duplicated, block: B:67:0x0238  */
    /* JADX WARN: Code duplicated, block: B:68:0x023e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0246  */
    /* JADX WARN: Code duplicated, block: B:73:0x0291  */
    /* JADX WARN: Code duplicated, block: B:75:0x0295  */
    /* JADX WARN: Code duplicated, block: B:77:0x0299  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:80:0x0147 A[SYNTHETIC] */
    public final Object b(long j, h hVar, ContinuationImpl continuationImpl) throws Throwable {
        C0326a c0326a;
        d6 d6VarM;
        d6 d6Var;
        h hVar2;
        d6 d6Var2;
        a aVar;
        d6 d6Var3;
        c0 c0VarA;
        com.moloco.sdk.internal.services.e eVarA;
        i6 i6VarG;
        g gVar;
        com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f fVar;
        ArrayList arrayList;
        a$a$c$a a_a_c_a;
        UserIntent$UserAdInteractionExt$Button$Type userIntent$UserAdInteractionExt$Button$Type;
        m mVarA;
        s6 s6VarD;
        if (continuationImpl instanceof C0326a) {
            c0326a = (C0326a) continuationImpl;
            int i2 = c0326a.f1700i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0326a.f1700i = i2 - Integer.MIN_VALUE;
            } else {
                c0326a = new C0326a(continuationImpl);
            }
        } else {
            c0326a = new C0326a(continuationImpl);
        }
        Object obj = c0326a.g;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c0326a.f1700i;
        if (i3 == 0) {
            kotlin.b.b(obj);
            d6VarM = a7.m();
            if (this.f1698h.a.b) {
                c0326a.a = this;
                c0326a.b = hVar;
                c0326a.c = d6VarM;
                c0326a.d = d6VarM;
                c0326a.e = d6VarM;
                c0326a.f = j;
                c0326a.f1700i = 1;
                Object objA = this.e.a(c0326a);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                hVar2 = hVar;
                d6Var2 = d6VarM;
                d6Var = d6Var2;
                obj = objA;
                aVar = this;
                d6Var3 = d6Var;
            } else {
                d6Var = d6VarM;
            }
            c0VarA = ((o) this.f).a();
            if (c0VarA instanceof l) {
                d6VarM.a(((l) c0VarA).a);
            } else if (!(c0VarA instanceof com.moloco.sdk.internal.services.m)) {
                l2c.g();
                return null;
            }
            d6VarM.f(j);
            q6 q6VarC = r6.c();
            q6VarC.a();
            d6VarM.k((r6) q6VarC.build());
            eVarA = this.d.a();
            if (hVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.core.services.e) {
                d6VarM.h((p6) p6.b().build());
            } else if (hVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.core.services.d) {
                i6VarG = j6.g();
                com.moloco.sdk.xenoss.sdkdevkit.android.core.services.d dVar = (com.moloco.sdk.xenoss.sdkdevkit.android.core.services.d) hVar;
                i6VarG.b(h1.f(dVar.a));
                y6 y6VarD = z6.d();
                y6VarD.b(eVarA.b);
                y6VarD.a(eVarA.d);
                GeneratedMessageLite generatedMessageLiteBuild = y6VarD.build();
                generatedMessageLiteBuild.getClass();
                i6VarG.c((z6) generatedMessageLiteBuild);
                gVar = dVar.c;
                if (gVar != null) {
                    y6 y6VarD2 = z6.d();
                    y6VarD2.b(gVar.a);
                    y6VarD2.a(gVar.b);
                    GeneratedMessageLite generatedMessageLiteBuild2 = y6VarD2.build();
                    generatedMessageLiteBuild2.getClass();
                    i6VarG.e((z6) generatedMessageLiteBuild2);
                }
                fVar = dVar.b;
                if (fVar != null) {
                    i6VarG.d(h1.f(fVar));
                }
                List<com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c> list = dVar.d;
                arrayList = new ArrayList(dd1.o(list, 10));
                for (com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c cVar : list) {
                    e6 e6VarE = h6.e();
                    a_a_c_a = cVar.a;
                    a_a_c_a.getClass();
                    switch (com.moloco.sdk.internal.services.events.b.a[a_a_c_a.ordinal()]) {
                        case 1:
                            userIntent$UserAdInteractionExt$Button$Type = UserIntent$UserAdInteractionExt$Button$Type.NONE;
                            break;
                        case 2:
                            userIntent$UserAdInteractionExt$Button$Type = UserIntent$UserAdInteractionExt$Button$Type.CLOSE;
                            break;
                        case 3:
                            userIntent$UserAdInteractionExt$Button$Type = UserIntent$UserAdInteractionExt$Button$Type.SKIP;
                            break;
                        case 4:
                            userIntent$UserAdInteractionExt$Button$Type = UserIntent$UserAdInteractionExt$Button$Type.DEC_SKIP;
                            break;
                        case 5:
                            userIntent$UserAdInteractionExt$Button$Type = UserIntent$UserAdInteractionExt$Button$Type.MUTE;
                            break;
                        case 6:
                            userIntent$UserAdInteractionExt$Button$Type = UserIntent$UserAdInteractionExt$Button$Type.UNMUTE;
                            break;
                        case 7:
                            userIntent$UserAdInteractionExt$Button$Type = UserIntent$UserAdInteractionExt$Button$Type.CTA;
                            break;
                        case 8:
                            userIntent$UserAdInteractionExt$Button$Type = UserIntent$UserAdInteractionExt$Button$Type.REPLAY;
                            break;
                        case 9:
                            userIntent$UserAdInteractionExt$Button$Type = UserIntent$UserAdInteractionExt$Button$Type.AD_BADGE;
                            break;
                        default:
                            l2c.g();
                            return null;
                    }
                    e6VarE.c(userIntent$UserAdInteractionExt$Button$Type);
                    e6VarE.a(h1.f(cVar.b));
                    g gVar2 = cVar.c;
                    gVar2.getClass();
                    y6 y6VarD3 = z6.d();
                    y6VarD3.b(gVar2.a);
                    y6VarD3.a(gVar2.b);
                    GeneratedMessageLite generatedMessageLiteBuild3 = y6VarD3.build();
                    generatedMessageLiteBuild3.getClass();
                    e6VarE.b((z6) generatedMessageLiteBuild3);
                    arrayList.add((h6) e6VarE.build());
                }
                i6VarG.a(arrayList);
                d6VarM.e((j6) i6VarG.build());
            } else if (hVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.core.services.b) {
                b6 b6VarC = c6.c();
                b6VarC.a(((com.moloco.sdk.xenoss.sdkdevkit.android.core.services.b) hVar).a);
                d6VarM.d((c6) b6VarC.build());
            } else {
                if (hVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a) {
                    l2c.g();
                    return null;
                }
                d6VarM.c((a6) a6.b().build());
            }
            r rVarA = this.a.a();
            x5 x5VarD = y5.d();
            x5VarD.a(rVarA.a);
            x5VarD.b(rVarA.b);
            d6VarM.b((y5) x5VarD.build());
            a0 a0VarA = this.c.a();
            k6 k6VarF = n6.f();
            String str = Build.VERSION.RELEASE;
            k6VarF.c();
            k6VarF.a(a0VarA.b);
            k6VarF.b(UserIntent$UserAdInteractionExt$Device$OsType.ANDROID);
            k6VarF.d(a0VarA.f1685h);
            d6VarM.g((n6) k6VarF.build());
            mVarA = this.b.a();
            s6VarD = v6.d();
            if (mVarA instanceof com.moloco.sdk.internal.services.a) {
                s6VarD.b(UserIntent$UserAdInteractionExt$Network$ConnectionType.CELLULAR);
                s6VarD.a(((com.moloco.sdk.internal.services.a) mVarA).c);
            } else if (mVarA.equals(com.moloco.sdk.internal.services.b.c)) {
                s6VarD.b(UserIntent$UserAdInteractionExt$Network$ConnectionType.UNKNOWN);
            } else {
                if (mVarA.equals(com.moloco.sdk.internal.services.b.d)) {
                    l2c.g();
                    return null;
                }
                s6VarD.b(UserIntent$UserAdInteractionExt$Network$ConnectionType.WIFI);
            }
            d6VarM.j((v6) s6VarD.build());
            a7 a7Var = (a7) d6Var.build();
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.debug$default(molocoLogger, "CustomUserEventBuilderServiceImpl", "Encoding protobuf UserAdInteractionExt: " + a7Var, false, 4, null);
            com.moloco.sdk.internal.services.proto.a aVar2 = this.g;
            a7Var.getClass();
            aVar2.getClass();
            String strEncodeToString = Base64.encodeToString(a7Var.toByteArray(), 10);
            strEncodeToString.getClass();
            MolocoLogger.debug$default(molocoLogger, "CustomUserEventBuilderServiceImpl", "Successfully built userAdInteractionExt as base64 string: ".concat(strEncodeToString), false, 4, null);
            return strEncodeToString;
        }
        if (i3 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j = c0326a.f;
        d6Var3 = (d6) c0326a.e;
        d6Var2 = (d6) c0326a.d;
        d6Var = (d6) c0326a.c;
        hVar2 = (h) c0326a.b;
        aVar = (a) c0326a.a;
        kotlin.b.b(obj);
        d6Var3.i((String) obj);
        d6VarM = d6Var2;
        this = aVar;
        hVar = hVar2;
        c0VarA = ((o) this.f).a();
        if (c0VarA instanceof l) {
            d6VarM.a(((l) c0VarA).a);
        } else if (!(c0VarA instanceof com.moloco.sdk.internal.services.m)) {
            l2c.g();
            return null;
        }
        d6VarM.f(j);
        q6 q6VarC2 = r6.c();
        q6VarC2.a();
        d6VarM.k((r6) q6VarC2.build());
        eVarA = this.d.a();
        if (hVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.core.services.e) {
            d6VarM.h((p6) p6.b().build());
        } else if (hVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.core.services.d) {
            i6VarG = j6.g();
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.d dVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.core.services.d) hVar;
            i6VarG.b(h1.f(dVar2.a));
            y6 y6VarD4 = z6.d();
            y6VarD4.b(eVarA.b);
            y6VarD4.a(eVarA.d);
            GeneratedMessageLite generatedMessageLiteBuild4 = y6VarD4.build();
            generatedMessageLiteBuild4.getClass();
            i6VarG.c((z6) generatedMessageLiteBuild4);
            gVar = dVar2.c;
            if (gVar != null) {
                y6 y6VarD5 = z6.d();
                y6VarD5.b(gVar.a);
                y6VarD5.a(gVar.b);
                GeneratedMessageLite generatedMessageLiteBuild5 = y6VarD5.build();
                generatedMessageLiteBuild5.getClass();
                i6VarG.e((z6) generatedMessageLiteBuild5);
            }
            fVar = dVar2.b;
            if (fVar != null) {
                i6VarG.d(h1.f(fVar));
            }
            List<com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c> list2 = dVar2.d;
            arrayList = new ArrayList(dd1.o(list2, 10));
            while (r8.hasNext()) {
                e6 e6VarE2 = h6.e();
                a_a_c_a = cVar.a;
                a_a_c_a.getClass();
                switch (com.moloco.sdk.internal.services.events.b.a[a_a_c_a.ordinal()]) {
                    case 1:
                        userIntent$UserAdInteractionExt$Button$Type = UserIntent$UserAdInteractionExt$Button$Type.NONE;
                        break;
                    case 2:
                        userIntent$UserAdInteractionExt$Button$Type = UserIntent$UserAdInteractionExt$Button$Type.CLOSE;
                        break;
                    case 3:
                        userIntent$UserAdInteractionExt$Button$Type = UserIntent$UserAdInteractionExt$Button$Type.SKIP;
                        break;
                    case 4:
                        userIntent$UserAdInteractionExt$Button$Type = UserIntent$UserAdInteractionExt$Button$Type.DEC_SKIP;
                        break;
                    case 5:
                        userIntent$UserAdInteractionExt$Button$Type = UserIntent$UserAdInteractionExt$Button$Type.MUTE;
                        break;
                    case 6:
                        userIntent$UserAdInteractionExt$Button$Type = UserIntent$UserAdInteractionExt$Button$Type.UNMUTE;
                        break;
                    case 7:
                        userIntent$UserAdInteractionExt$Button$Type = UserIntent$UserAdInteractionExt$Button$Type.CTA;
                        break;
                    case 8:
                        userIntent$UserAdInteractionExt$Button$Type = UserIntent$UserAdInteractionExt$Button$Type.REPLAY;
                        break;
                    case 9:
                        userIntent$UserAdInteractionExt$Button$Type = UserIntent$UserAdInteractionExt$Button$Type.AD_BADGE;
                        break;
                    default:
                        l2c.g();
                        return null;
                }
                e6VarE2.c(userIntent$UserAdInteractionExt$Button$Type);
                e6VarE2.a(h1.f(cVar.b));
                g gVar3 = cVar.c;
                gVar3.getClass();
                y6 y6VarD6 = z6.d();
                y6VarD6.b(gVar3.a);
                y6VarD6.a(gVar3.b);
                GeneratedMessageLite generatedMessageLiteBuild6 = y6VarD6.build();
                generatedMessageLiteBuild6.getClass();
                e6VarE2.b((z6) generatedMessageLiteBuild6);
                arrayList.add((h6) e6VarE2.build());
            }
            i6VarG.a(arrayList);
            d6VarM.e((j6) i6VarG.build());
        } else if (hVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.core.services.b) {
            b6 b6VarC2 = c6.c();
            b6VarC2.a(((com.moloco.sdk.xenoss.sdkdevkit.android.core.services.b) hVar).a);
            d6VarM.d((c6) b6VarC2.build());
        } else {
            if (hVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a) {
                l2c.g();
                return null;
            }
            d6VarM.c((a6) a6.b().build());
        }
        r rVarA2 = this.a.a();
        x5 x5VarD2 = y5.d();
        x5VarD2.a(rVarA2.a);
        x5VarD2.b(rVarA2.b);
        d6VarM.b((y5) x5VarD2.build());
        a0 a0VarA2 = this.c.a();
        k6 k6VarF2 = n6.f();
        String str2 = Build.VERSION.RELEASE;
        k6VarF2.c();
        k6VarF2.a(a0VarA2.b);
        k6VarF2.b(UserIntent$UserAdInteractionExt$Device$OsType.ANDROID);
        k6VarF2.d(a0VarA2.f1685h);
        d6VarM.g((n6) k6VarF2.build());
        mVarA = this.b.a();
        s6VarD = v6.d();
        if (mVarA instanceof com.moloco.sdk.internal.services.a) {
            s6VarD.b(UserIntent$UserAdInteractionExt$Network$ConnectionType.CELLULAR);
            s6VarD.a(((com.moloco.sdk.internal.services.a) mVarA).c);
        } else if (mVarA.equals(com.moloco.sdk.internal.services.b.c)) {
            s6VarD.b(UserIntent$UserAdInteractionExt$Network$ConnectionType.UNKNOWN);
        } else {
            if (mVarA.equals(com.moloco.sdk.internal.services.b.d)) {
                l2c.g();
                return null;
            }
            s6VarD.b(UserIntent$UserAdInteractionExt$Network$ConnectionType.WIFI);
        }
        d6VarM.j((v6) s6VarD.build());
        a7 a7Var2 = (a7) d6Var.build();
        MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
        MolocoLogger.debug$default(molocoLogger2, "CustomUserEventBuilderServiceImpl", "Encoding protobuf UserAdInteractionExt: " + a7Var2, false, 4, null);
        com.moloco.sdk.internal.services.proto.a aVar3 = this.g;
        a7Var2.getClass();
        aVar3.getClass();
        String strEncodeToString2 = Base64.encodeToString(a7Var2.toByteArray(), 10);
        strEncodeToString2.getClass();
        MolocoLogger.debug$default(molocoLogger2, "CustomUserEventBuilderServiceImpl", "Successfully built userAdInteractionExt as base64 string: ".concat(strEncodeToString2), false, 4, null);
        return strEncodeToString2;
    }
}
