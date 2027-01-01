package com.newleaf.app.android.victor.deeplink;

import android.os.SystemClock;
import com.newleaf.app.android.victor.bean.AppLinkDetail;
import com.newleaf.app.android.victor.bean.SimpleBookInfo;
import com.newleaf.app.android.victor.manager.k;
import defpackage.dv9;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rv;
import defpackage.s42;
import defpackage.wd0;
import defpackage.ws1;
import defpackage.y42;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.deeplink.DeeplinkManager$jumpActionV2$2", f = "DeeplinkManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class DeeplinkManager$jumpActionV2$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeeplinkManager$jumpActionV2$2(b bVar, Continuation<? super DeeplinkManager$jumpActionV2$2> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DeeplinkManager$jumpActionV2$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DeeplinkManager$jumpActionV2$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:234:0x03b7  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Pair pair;
        Integer pushType;
        Integer pushType2;
        Integer pushType3;
        Integer pushType4;
        SimpleBookInfo simpleBookInfo;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        dv9.v("--jumpActionV2 start  ", Thread.currentThread().getName(), this.this$0.a);
        b bVar = this.this$0;
        if (!bVar.A) {
            rv.S(bVar.a, "--jumpActionV2 Splash is not finished");
            return Unit.a;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        b bVar2 = this.this$0;
        int i2 = (int) ((jElapsedRealtime - bVar2.y) / 1000);
        rv.S(bVar2.a, "--jumpActionV2   startUpInterval=" + i2 + "   defineHotStartTime=" + ((Number) bVar2.x.getValue()).intValue());
        int iIntValue = ((Number) this.this$0.x.getValue()).intValue();
        b bVar3 = this.this$0;
        if (i2 > iIntValue) {
            rv.S(bVar3.a, "--jumpActionV2 deeplink hot startup jump");
            Boxing.boxBoolean(this.this$0.d());
        } else {
            boolean z = bVar3.r;
            String str = bVar3.a;
            if (z) {
                rv.S(str, "--jumpActionV2-> The jump has been processed in the first stage");
                this.this$0.e(-2);
                b bVar4 = this.this$0;
                bVar4.e = null;
                bVar4.f = null;
                bVar4.g = null;
                bVar4.b = null;
                bVar4.d = null;
                bVar4.c = null;
                bVar4.f1946h = null;
                bVar4.f1947i = null;
                bVar4.j = null;
            } else {
                rv.S(str, "--pullDramaProcess20 start");
                if (bVar3.D) {
                    rv.S(str, "--jumpActionV2 is not first jump");
                    bVar3.e(16);
                } else if (com.newleaf.app.android.victor.paylib.a.l.e) {
                    rv.S(str, "--jumpActionV2 currently buying scene");
                    bVar3.e(19);
                } else if (bVar3.E) {
                    rv.S(str, "--jumpActionV2 is request deep link book info");
                    bVar3.e(16);
                } else {
                    int i3 = 1;
                    if (bVar3.m()) {
                        s42 s42Var = bVar3.b;
                        if (Intrinsics.b(s42Var != null ? s42Var.a : null, "1001")) {
                            Boolean bool = Boolean.TRUE;
                            s42 s42Var2 = bVar3.b;
                            pair = new Pair(bool, s42Var2 != null ? s42Var2.c : null);
                        } else {
                            s42 s42Var3 = bVar3.d;
                            if (Intrinsics.b(s42Var3 != null ? s42Var3.a : null, "1001")) {
                                Boolean bool2 = Boolean.TRUE;
                                s42 s42Var4 = bVar3.d;
                                pair = new Pair(bool2, s42Var4 != null ? s42Var4.c : null);
                            } else {
                                AppLinkDetail appLinkDetail = bVar3.e;
                                if (((appLinkDetail == null || (pushType4 = appLinkDetail.getPushType()) == null) ? 1 : pushType4.intValue()) == 2) {
                                    Boolean bool3 = Boolean.TRUE;
                                    AppLinkDetail appLinkDetail2 = bVar3.e;
                                    pair = new Pair(bool3, appLinkDetail2 != null ? appLinkDetail2.getBookId() : null);
                                } else {
                                    AppLinkDetail appLinkDetail3 = bVar3.f1946h;
                                    if (((appLinkDetail3 == null || (pushType3 = appLinkDetail3.getPushType()) == null) ? 1 : pushType3.intValue()) == 2) {
                                        Boolean bool4 = Boolean.TRUE;
                                        AppLinkDetail appLinkDetail4 = bVar3.f1946h;
                                        pair = new Pair(bool4, appLinkDetail4 != null ? appLinkDetail4.getBookId() : null);
                                    } else {
                                        s42 s42Var5 = bVar3.c;
                                        if (Intrinsics.b(s42Var5 != null ? s42Var5.a : null, "1001")) {
                                            Boolean bool5 = Boolean.TRUE;
                                            s42 s42Var6 = bVar3.c;
                                            pair = new Pair(bool5, s42Var6 != null ? s42Var6.c : null);
                                        } else {
                                            s42 s42Var7 = bVar3.f1947i;
                                            if (Intrinsics.b(s42Var7 != null ? s42Var7.a : null, "1001")) {
                                                Boolean bool6 = Boolean.TRUE;
                                                s42 s42Var8 = bVar3.f1947i;
                                                pair = new Pair(bool6, s42Var8 != null ? s42Var8.c : null);
                                            } else {
                                                AppLinkDetail appLinkDetail5 = bVar3.g;
                                                if (((appLinkDetail5 == null || (pushType2 = appLinkDetail5.getPushType()) == null) ? 1 : pushType2.intValue()) == 2) {
                                                    Boolean bool7 = Boolean.TRUE;
                                                    AppLinkDetail appLinkDetail6 = bVar3.g;
                                                    pair = new Pair(bool7, appLinkDetail6 != null ? appLinkDetail6.getBookId() : null);
                                                } else {
                                                    AppLinkDetail appLinkDetail7 = bVar3.f;
                                                    if (((appLinkDetail7 == null || (pushType = appLinkDetail7.getPushType()) == null) ? 1 : pushType.intValue()) == 2) {
                                                        Boolean bool8 = Boolean.TRUE;
                                                        AppLinkDetail appLinkDetail8 = bVar3.f;
                                                        pair = new Pair(bool8, appLinkDetail8 != null ? appLinkDetail8.getBookId() : null);
                                                    } else {
                                                        s42 s42Var9 = bVar3.j;
                                                        if (Intrinsics.b(s42Var9 != null ? s42Var9.a : null, "1001")) {
                                                            Boolean bool9 = Boolean.TRUE;
                                                            s42 s42Var10 = bVar3.j;
                                                            pair = new Pair(bool9, s42Var10 != null ? s42Var10.c : null);
                                                        } else {
                                                            pair = new Pair(Boolean.FALSE, null);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
                        String str2 = (String) pair.getSecond();
                        rv.S(str, "--pullDramaProcess20  findBookIdOfJumpPlayer  isPlayerType=" + zBooleanValue + "  bookId=" + str2);
                        if (!zBooleanValue) {
                            rv.S(str, "--jumpActionV2 is not jump to player");
                            bVar3.e(18);
                        } else if (str2 == null || str2.length() == 0) {
                            rv.S(str, "--jumpActionV2 jump bookId is null");
                            bVar3.e(20);
                        } else if (str2.equals(bVar3.C)) {
                            rv.S(str, "--jumpActionV2 current is playing same book");
                            bVar3.e(8);
                        } else {
                            bVar3.E = true;
                            if (bVar3.b != null) {
                                simpleBookInfo = new SimpleBookInfo();
                                s42 s42Var11 = bVar3.b;
                                simpleBookInfo.setBook_id(s42Var11 != null ? s42Var11.c : null);
                                s42 s42Var12 = bVar3.b;
                                simpleBookInfo.setChapter_id(s42Var12 != null ? s42Var12.e : null);
                                s42 s42Var13 = bVar3.b;
                                simpleBookInfo.setBook_type(s42Var13 != null ? Integer.valueOf(s42Var13.d) : null);
                                simpleBookInfo.setDeepLinkParams(bVar3.b);
                            } else if (bVar3.d != null) {
                                simpleBookInfo = new SimpleBookInfo();
                                s42 s42Var14 = bVar3.d;
                                simpleBookInfo.setBook_id(s42Var14 != null ? s42Var14.c : null);
                                s42 s42Var15 = bVar3.d;
                                simpleBookInfo.setChapter_id(s42Var15 != null ? s42Var15.e : null);
                                s42 s42Var16 = bVar3.d;
                                simpleBookInfo.setBook_type(s42Var16 != null ? Integer.valueOf(s42Var16.d) : null);
                                simpleBookInfo.setDeepLinkParams(bVar3.d);
                            } else if (bVar3.e != null) {
                                simpleBookInfo = new SimpleBookInfo();
                                AppLinkDetail appLinkDetail9 = bVar3.e;
                                simpleBookInfo.setBook_id(appLinkDetail9 != null ? appLinkDetail9.getBookId() : null);
                                AppLinkDetail appLinkDetail10 = bVar3.e;
                                simpleBookInfo.setChapter_id(appLinkDetail10 != null ? appLinkDetail10.getChapterId() : null);
                                AppLinkDetail appLinkDetail11 = bVar3.e;
                                simpleBookInfo.setBook_type(appLinkDetail11 != null ? Integer.valueOf(appLinkDetail11.getBook_type()) : null);
                                simpleBookInfo.setClipboardLinkParams(bVar3.e);
                            } else if (bVar3.f1946h != null) {
                                simpleBookInfo = new SimpleBookInfo();
                                AppLinkDetail appLinkDetail12 = bVar3.f1946h;
                                simpleBookInfo.setBook_id(appLinkDetail12 != null ? appLinkDetail12.getBookId() : null);
                                AppLinkDetail appLinkDetail13 = bVar3.f1946h;
                                simpleBookInfo.setChapter_id(appLinkDetail13 != null ? appLinkDetail13.getChapterId() : null);
                                AppLinkDetail appLinkDetail14 = bVar3.f1946h;
                                simpleBookInfo.setBook_type(appLinkDetail14 != null ? Integer.valueOf(appLinkDetail14.getBook_type()) : null);
                                simpleBookInfo.setGoogleRefferrerParam(bVar3.f1946h);
                            } else if (bVar3.c != null) {
                                simpleBookInfo = new SimpleBookInfo();
                                s42 s42Var17 = bVar3.c;
                                simpleBookInfo.setBook_id(s42Var17 != null ? s42Var17.c : null);
                                s42 s42Var18 = bVar3.c;
                                simpleBookInfo.setChapter_id(s42Var18 != null ? s42Var18.e : null);
                                s42 s42Var19 = bVar3.c;
                                simpleBookInfo.setBook_type(s42Var19 != null ? Integer.valueOf(s42Var19.d) : null);
                                simpleBookInfo.setDeepLinkParams(bVar3.c);
                            } else if (bVar3.f1947i != null) {
                                k.k.getClass();
                                if (k.k()) {
                                    simpleBookInfo = new SimpleBookInfo();
                                    s42 s42Var20 = bVar3.f1947i;
                                    simpleBookInfo.setBook_id(s42Var20 != null ? s42Var20.c : null);
                                    s42 s42Var21 = bVar3.f1947i;
                                    simpleBookInfo.setChapter_id(s42Var21 != null ? s42Var21.e : null);
                                    s42 s42Var22 = bVar3.f1947i;
                                    simpleBookInfo.setBook_type(s42Var22 != null ? Integer.valueOf(s42Var22.d) : null);
                                    simpleBookInfo.setApplovinParams(bVar3.f1947i);
                                } else {
                                    simpleBookInfo = null;
                                }
                            } else if (bVar3.f != null) {
                                simpleBookInfo = new SimpleBookInfo();
                                AppLinkDetail appLinkDetail15 = bVar3.f;
                                simpleBookInfo.setBook_id(appLinkDetail15 != null ? appLinkDetail15.getBookId() : null);
                                AppLinkDetail appLinkDetail16 = bVar3.f;
                                simpleBookInfo.setChapter_id(appLinkDetail16 != null ? appLinkDetail16.getChapterId() : null);
                                AppLinkDetail appLinkDetail17 = bVar3.f;
                                simpleBookInfo.setBook_type(appLinkDetail17 != null ? Integer.valueOf(appLinkDetail17.getBook_type()) : null);
                                simpleBookInfo.setCustomLinkParams(bVar3.f);
                            } else if (bVar3.g != null) {
                                simpleBookInfo = new SimpleBookInfo();
                                AppLinkDetail appLinkDetail18 = bVar3.g;
                                simpleBookInfo.setBook_id(appLinkDetail18 != null ? appLinkDetail18.getBookId() : null);
                                AppLinkDetail appLinkDetail19 = bVar3.g;
                                simpleBookInfo.setChapter_id(appLinkDetail19 != null ? appLinkDetail19.getChapterId() : null);
                                AppLinkDetail appLinkDetail20 = bVar3.g;
                                simpleBookInfo.setBook_type(appLinkDetail20 != null ? Integer.valueOf(appLinkDetail20.getBook_type()) : null);
                                simpleBookInfo.setGoogleUacLinkParams(bVar3.g);
                            } else if (bVar3.j != null) {
                                simpleBookInfo = new SimpleBookInfo();
                                s42 s42Var23 = bVar3.j;
                                simpleBookInfo.setBook_id(s42Var23 != null ? s42Var23.c : null);
                                s42 s42Var24 = bVar3.j;
                                simpleBookInfo.setChapter_id(s42Var24 != null ? s42Var24.e : null);
                                s42 s42Var25 = bVar3.j;
                                simpleBookInfo.setBook_type(s42Var25 != null ? Integer.valueOf(s42Var25.d) : null);
                                simpleBookInfo.setAppLinkParams(bVar3.j);
                            } else {
                                simpleBookInfo = null;
                            }
                            y42 y42Var = new y42(bVar3, i3);
                            wd0 wd0Var = new wd0(bVar3, 5, str2, simpleBookInfo);
                            Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                            com.newleaf.app.android.victor.util.c.c(null, "api/video/book/simpleInfo", new DeeplinkManager$getSimpleBookInfo$1(y42Var, null), new DeeplinkManager$getSimpleBookInfo$2(str2, wd0Var, y42Var, null));
                        }
                    } else {
                        rv.S(str, "--jumpActionV2 not play scene , jump to drama");
                        if (bVar3.d()) {
                            bVar3.D = true;
                        }
                    }
                }
            }
        }
        return Unit.a;
    }
}
