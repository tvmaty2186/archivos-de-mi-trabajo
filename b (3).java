package coil;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import coil.request.NullRequestDataException;
import defpackage.abc;
import defpackage.an0;
import defpackage.at4;
import defpackage.b46;
import defpackage.c00;
import defpackage.d2a;
import defpackage.d94;
import defpackage.f5a;
import defpackage.g;
import defpackage.i;
import defpackage.j2a;
import defpackage.j2b;
import defpackage.jm9;
import defpackage.kc3;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ma2;
import defpackage.nl4;
import defpackage.ns1;
import defpackage.nwa;
import defpackage.oc3;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.pb3;
import defpackage.qr5;
import defpackage.qu4;
import defpackage.r7a;
import defpackage.rg6;
import defpackage.rl7;
import defpackage.rm9;
import defpackage.rv;
import defpackage.s62;
import defpackage.tk1;
import defpackage.tl3;
import defpackage.tm4;
import defpackage.tt4;
import defpackage.uq1;
import defpackage.vg0;
import defpackage.vm4;
import defpackage.vs4;
import defpackage.vt4;
import defpackage.wu0;
import defpackage.x72;
import defpackage.xh5;
import defpackage.xu3;
import defpackage.xw2;
import defpackage.zt4;
import defpackage.zu8;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.f;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements vs4 {
    public final Context a;
    public final ma2 b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final uq1 f;
    public final rl7 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f469h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f470i;
    public final tk1 j;
    public final ArrayList k;

    public b(Context context, ma2 ma2Var, Lazy lazy, Lazy lazy2, Lazy lazy3, tk1 tk1Var, at4 at4Var) {
        this.a = context;
        this.b = ma2Var;
        this.c = lazy;
        this.d = lazy2;
        this.e = lazy3;
        j2a j2aVarB = rv.b();
        pa2 pa2Var = ow2.a;
        this.f = abc.b(f.plus(j2aVarB, b46.a.e).plus(new xu3(this)));
        f5a f5aVar = new f5a(this, context, at4Var.b);
        rl7 rl7Var = new rl7(this, f5aVar);
        this.g = rl7Var;
        this.f469h = lazy;
        this.f470i = lazy2;
        x72 x72Var = new x72(tk1Var);
        x72Var.a(new wu0(2), vm4.class);
        int i2 = 5;
        x72Var.a(new wu0(i2), String.class);
        x72Var.a(new wu0(1), Uri.class);
        x72Var.a(new wu0(4), Uri.class);
        int i3 = 3;
        x72Var.a(new wu0(i3), Integer.class);
        int i4 = 0;
        x72Var.a(new wu0(i4), byte[].class);
        nwa nwaVar = new nwa();
        ArrayList arrayList = (ArrayList) x72Var.d;
        arrayList.add(new Pair(nwaVar, Uri.class));
        arrayList.add(new Pair(new tl3(at4Var.a), File.class));
        x72Var.b(new tm4(lazy3, lazy2, at4Var.c), Uri.class);
        x72Var.b(new c00(i2), File.class);
        x72Var.b(new c00(i4), Uri.class);
        x72Var.b(new c00(i3), Uri.class);
        x72Var.b(new c00(6), Uri.class);
        x72Var.b(new c00(4), Drawable.class);
        x72Var.b(new c00(1), Bitmap.class);
        x72Var.b(new c00(2), ByteBuffer.class);
        an0 an0Var = new an0(at4Var.d, at4Var.e);
        ArrayList arrayList2 = (ArrayList) x72Var.f;
        arrayList2.add(an0Var);
        List listS = d94.S((ArrayList) x72Var.b);
        this.j = new tk1(listS, d94.S((ArrayList) x72Var.c), d94.S(arrayList), d94.S((ArrayList) x72Var.e), d94.S(arrayList2));
        this.k = CollectionsKt.c0(listS, new coil.intercept.a(this, rl7Var));
        new AtomicBoolean(false);
        context.registerComponentCallbacks(f5aVar);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00ff A[Catch: all -> 0x00fc, PHI: r1 r2 r3 r4
      0x00ff: PHI (r1v17 coil.b) = (r1v4 coil.b), (r1v18 coil.b), (r1v19 coil.b) binds: [B:28:0x0093, B:38:0x00e7, B:40:0x00f9] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r2v17 oc3) = (r2v5 oc3), (r2v29 oc3), (r2v30 oc3) binds: [B:28:0x0093, B:38:0x00e7, B:40:0x00f9] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r3v13 vt4) = (r3v22 vt4), (r3v23 vt4), (r3v24 vt4) binds: [B:28:0x0093, B:38:0x00e7, B:40:0x00f9] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r4v13 zu8) = (r4v15 zu8), (r4v16 zu8), (r4v17 zu8) binds: [B:28:0x0093, B:38:0x00e7, B:40:0x00f9] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {all -> 0x00fc, blocks: (B:44:0x00ff, B:46:0x0109, B:47:0x010c, B:49:0x0117, B:50:0x011a, B:35:0x00da, B:37:0x00e4, B:39:0x00e9, B:81:0x01a9, B:82:0x01ae), top: B:101:0x00da }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0109 A[Catch: all -> 0x00fc, TryCatch #4 {all -> 0x00fc, blocks: (B:44:0x00ff, B:46:0x0109, B:47:0x010c, B:49:0x0117, B:50:0x011a, B:35:0x00da, B:37:0x00e4, B:39:0x00e9, B:81:0x01a9, B:82:0x01ae), top: B:101:0x00da }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0117 A[Catch: all -> 0x00fc, TryCatch #4 {all -> 0x00fc, blocks: (B:44:0x00ff, B:46:0x0109, B:47:0x010c, B:49:0x0117, B:50:0x011a, B:35:0x00da, B:37:0x00e4, B:39:0x00e9, B:81:0x01a9, B:82:0x01ae), top: B:101:0x00da }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0132  */
    /* JADX WARN: Code duplicated, block: B:59:0x015e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0167 A[Catch: all -> 0x018d, TryCatch #5 {all -> 0x018d, blocks: (B:60:0x0161, B:62:0x0167, B:65:0x0179, B:67:0x0183, B:66:0x017d, B:72:0x018f, B:74:0x0193), top: B:102:0x0161 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0177 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x017d A[Catch: all -> 0x018d, TryCatch #5 {all -> 0x018d, blocks: (B:60:0x0161, B:62:0x0167, B:65:0x0179, B:67:0x0183, B:66:0x017d, B:72:0x018f, B:74:0x0193), top: B:102:0x0161 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x018f A[Catch: all -> 0x018d, TryCatch #5 {all -> 0x018d, blocks: (B:60:0x0161, B:62:0x0167, B:65:0x0179, B:67:0x0183, B:66:0x017d, B:72:0x018f, B:74:0x0193), top: B:102:0x0161 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0193 A[Catch: all -> 0x018d, TRY_LEAVE, TryCatch #5 {all -> 0x018d, blocks: (B:60:0x0161, B:62:0x0167, B:65:0x0179, B:67:0x0183, B:66:0x017d, B:72:0x018f, B:74:0x0193), top: B:102:0x0161 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01b3 A[Catch: all -> 0x01c5, TRY_LEAVE, TryCatch #2 {all -> 0x01c5, blocks: (B:83:0x01af, B:85:0x01b3, B:90:0x01c7, B:91:0x01d0), top: B:98:0x01af }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c7 A[Catch: all -> 0x01c5, TRY_ENTER, TryCatch #2 {all -> 0x01c5, blocks: (B:83:0x01af, B:85:0x01b3, B:90:0x01c7, B:91:0x01d0), top: B:98:0x01af }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10, types: [coil.b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object, oc3] */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object, vt4] */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v9, types: [zu8] */
    public static final Object a(b bVar, vt4 vt4Var, int i2, ContinuationImpl continuationImpl) {
        RealImageLoader$executeMain$1 realImageLoader$executeMain$1;
        ?? r2;
        ?? r1;
        oc3 oc3Var;
        b bVar2;
        ?? r3;
        ?? r4;
        Bitmap bitmap;
        oc3 oc3Var2;
        vt4 vt4Var2;
        zu8 zu8Var;
        b bVar3;
        b bVar4;
        b bVar5;
        zu8 zu8Var2;
        vt4 vt4Var3;
        oc3 oc3Var3;
        zu8 zu8Var3;
        vt4 vt4Var4;
        oc3 oc3Var4;
        zt4 zt4Var;
        r7a r7aVar;
        vt4 vt4Var5;
        oc3 oc3Var5;
        Object objS;
        zu8 zu8Var4;
        vt4 vt4Var6;
        r7a r7aVar2;
        Object objC;
        zu8 aVar;
        vt4 vt4VarA;
        kc3 kc3Var;
        b bVar6 = bVar;
        vt4 vt4Var7 = vt4Var;
        bVar6.getClass();
        if (continuationImpl instanceof RealImageLoader$executeMain$1) {
            realImageLoader$executeMain$1 = (RealImageLoader$executeMain$1) continuationImpl;
            int i3 = realImageLoader$executeMain$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                realImageLoader$executeMain$1.label = i3 - Integer.MIN_VALUE;
            } else {
                realImageLoader$executeMain$1 = new RealImageLoader$executeMain$1(bVar6, continuationImpl);
            }
        } else {
            realImageLoader$executeMain$1 = new RealImageLoader$executeMain$1(bVar6, continuationImpl);
        }
        RealImageLoader$executeMain$1 realImageLoader$executeMain$2 = realImageLoader$executeMain$1;
        Object obj = realImageLoader$executeMain$2.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = realImageLoader$executeMain$2.label;
        if (i4 != 0) {
            try {
                if (i4 == 1) {
                    oc3 oc3Var6 = (oc3) realImageLoader$executeMain$2.L$3;
                    vt4 vt4Var8 = (vt4) realImageLoader$executeMain$2.L$2;
                    zu8 zu8Var5 = (zu8) realImageLoader$executeMain$2.L$1;
                    b bVar7 = (b) realImageLoader$executeMain$2.L$0;
                    kotlin.b.b(obj);
                    oc3Var = oc3Var6;
                    bVar2 = bVar7;
                    vt4Var6 = vt4Var8;
                    zu8Var4 = zu8Var5;
                    bVar2 = bVar6;
                    oc3Var = kc3Var;
                    vt4Var6 = vt4VarA;
                    zu8Var4 = aVar;
                    bVar2 = bVar6;
                    oc3Var = kc3Var;
                    vt4Var6 = vt4VarA;
                    zu8Var4 = aVar;
                    bVar2 = bVar6;
                    oc3Var = kc3Var;
                    vt4Var6 = vt4VarA;
                    zu8Var4 = aVar;
                    if (((rg6) bVar2.f469h.getValue()) != null) {
                        vt4Var6.getClass();
                    }
                    vt4Var6.z.getClass();
                    ma2 ma2Var = g.a;
                    r7aVar2 = vt4Var6.c;
                    if (r7aVar2 != null) {
                        r7aVar2.b(null);
                    }
                    oc3Var.getClass();
                    rm9 rm9Var = vt4Var6.v;
                    realImageLoader$executeMain$2.L$0 = bVar2;
                    realImageLoader$executeMain$2.L$1 = zu8Var4;
                    realImageLoader$executeMain$2.L$2 = vt4Var6;
                    realImageLoader$executeMain$2.L$3 = oc3Var;
                    realImageLoader$executeMain$2.L$4 = null;
                    realImageLoader$executeMain$2.label = 2;
                    objC = rm9Var.c(realImageLoader$executeMain$2);
                    if (objC != coroutine_suspended) {
                        bVar3 = bVar2;
                        oc3Var2 = oc3Var;
                        vt4Var2 = vt4Var6;
                        obj = objC;
                        bitmap = null;
                        zu8Var = zu8Var4;
                        oc3Var2.getClass();
                        ns1 ns1Var = vt4Var2.q;
                        RealImageLoader$executeMain$result$1 realImageLoader$executeMain$result$1 = new RealImageLoader$executeMain$result$1(vt4Var2, bVar3, (jm9) obj, oc3Var2, bitmap, null);
                        oc3Var5 = oc3Var2;
                        realImageLoader$executeMain$2.L$0 = bVar3;
                        realImageLoader$executeMain$2.L$1 = zu8Var;
                        realImageLoader$executeMain$2.L$2 = vt4Var2;
                        realImageLoader$executeMain$2.L$3 = oc3Var5;
                        realImageLoader$executeMain$2.L$4 = null;
                        realImageLoader$executeMain$2.label = 3;
                        objS = ki1.S(ns1Var, realImageLoader$executeMain$result$1, realImageLoader$executeMain$2);
                        if (objS != coroutine_suspended) {
                            oc3Var4 = oc3Var5;
                            vt4Var4 = vt4Var2;
                            obj = objS;
                            zu8Var3 = zu8Var;
                            bVar4 = bVar3;
                        }
                    }
                    return coroutine_suspended;
                }
                if (i4 == 2) {
                    Bitmap bitmap2 = (Bitmap) realImageLoader$executeMain$2.L$4;
                    oc3 oc3Var7 = (oc3) realImageLoader$executeMain$2.L$3;
                    vt4 vt4Var9 = (vt4) realImageLoader$executeMain$2.L$2;
                    zu8 zu8Var6 = (zu8) realImageLoader$executeMain$2.L$1;
                    b bVar8 = (b) realImageLoader$executeMain$2.L$0;
                    try {
                        kotlin.b.b(obj);
                        bitmap = bitmap2;
                        oc3Var2 = oc3Var7;
                        vt4Var2 = vt4Var9;
                        zu8Var = zu8Var6;
                        bVar3 = bVar8;
                        try {
                            oc3Var2.getClass();
                            ns1 ns1Var2 = vt4Var2.q;
                            RealImageLoader$executeMain$result$1 realImageLoader$executeMain$result$2 = new RealImageLoader$executeMain$result$1(vt4Var2, bVar3, (jm9) obj, oc3Var2, bitmap, null);
                            oc3Var5 = oc3Var2;
                            try {
                                realImageLoader$executeMain$2.L$0 = bVar3;
                                realImageLoader$executeMain$2.L$1 = zu8Var;
                                realImageLoader$executeMain$2.L$2 = vt4Var2;
                                realImageLoader$executeMain$2.L$3 = oc3Var5;
                                realImageLoader$executeMain$2.L$4 = null;
                                realImageLoader$executeMain$2.label = 3;
                                objS = ki1.S(ns1Var2, realImageLoader$executeMain$result$2, realImageLoader$executeMain$2);
                                if (objS != coroutine_suspended) {
                                    oc3Var4 = oc3Var5;
                                    vt4Var4 = vt4Var2;
                                    obj = objS;
                                    zu8Var3 = zu8Var;
                                    bVar4 = bVar3;
                                }
                                return coroutine_suspended;
                            } catch (Throwable th) {
                                th = th;
                                vt4Var3 = vt4Var2;
                                oc3Var3 = oc3Var5;
                                zu8Var2 = zu8Var;
                                bVar5 = bVar3;
                                r1 = bVar5;
                                r2 = oc3Var3;
                                r3 = vt4Var3;
                                r4 = zu8Var2;
                                if (th instanceof CancellationException) {
                                    r1.getClass();
                                    r2.getClass();
                                    r3.getClass();
                                    throw th;
                                }
                                r1.g.getClass();
                                pb3 pb3VarX = rl7.X(r3, th);
                                d(pb3VarX, r3.c, r2);
                                r4.b();
                                return pb3VarX;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            oc3Var5 = oc3Var2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        r2 = oc3Var7;
                        r3 = vt4Var9;
                        r4 = zu8Var6;
                        r1 = bVar8;
                    }
                } else {
                    if (i4 != 3) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    oc3 oc3Var8 = (oc3) realImageLoader$executeMain$2.L$3;
                    vt4 vt4Var10 = (vt4) realImageLoader$executeMain$2.L$2;
                    zu8 zu8Var7 = (zu8) realImageLoader$executeMain$2.L$1;
                    b bVar9 = (b) realImageLoader$executeMain$2.L$0;
                    kotlin.b.b(obj);
                    bVar4 = bVar9;
                    oc3Var4 = oc3Var8;
                    vt4Var4 = vt4Var10;
                    zu8Var3 = zu8Var7;
                }
                try {
                    zt4Var = (zt4) obj;
                    if (zt4Var instanceof d2a) {
                        d2a d2aVar = (d2a) zt4Var;
                        r7aVar = vt4Var4.c;
                        bVar4.getClass();
                        vt4Var5 = d2aVar.b;
                        Drawable drawable = d2aVar.a;
                        if (r7aVar instanceof qu4) {
                            vt4Var5.g.getClass();
                        } else {
                            if (r7aVar != null) {
                            }
                            oc3Var4.getClass();
                            vt4Var5.getClass();
                        }
                        r7aVar.a(drawable);
                        oc3Var4.getClass();
                        vt4Var5.getClass();
                    } else if (zt4Var instanceof pb3) {
                        r7a r7aVar3 = vt4Var4.c;
                        bVar4.getClass();
                        d((pb3) zt4Var, r7aVar3, oc3Var4);
                    }
                    zu8Var3.b();
                    return zt4Var;
                } catch (Throwable th4) {
                    th = th4;
                    oc3Var3 = oc3Var4;
                    vt4Var3 = vt4Var4;
                    zu8Var2 = zu8Var3;
                    bVar5 = bVar4;
                    r1 = bVar5;
                    r2 = oc3Var3;
                    r3 = vt4Var3;
                    r4 = zu8Var2;
                    if (th instanceof CancellationException) {
                        r1.getClass();
                        r2.getClass();
                        r3.getClass();
                        throw th;
                    }
                    r1.g.getClass();
                    pb3 pb3VarX2 = rl7.X(r3, th);
                    d(pb3VarX2, r3.c, r2);
                    r4.b();
                    return pb3VarX2;
                }
            } catch (Throwable th5) {
                th = th5;
                r2 = bVar6;
                r1 = -2147483648;
                r3 = i4;
                r4 = vt4Var7;
            }
        } else {
            kotlin.b.b(obj);
            rl7 rl7Var = bVar6.g;
            xh5 xh5VarF = c.f(realImageLoader$executeMain$2.getContext());
            rl7Var.getClass();
            qr5 qr5Var = vt4Var7.u;
            r7a r7aVar4 = vt4Var7.c;
            aVar = r7aVar4 instanceof qu4 ? new coil.request.a((b) rl7Var.b, vt4Var7, (qu4) r7aVar4, qr5Var, xh5VarF) : new vg0(qr5Var, xh5VarF);
            aVar.a();
            tt4 tt4VarA = vt4.a(vt4Var);
            tt4VarA.b = bVar6.b;
            tt4VarA.q = null;
            vt4VarA = tt4VarA.a();
            kc3Var = oc3.a;
            try {
                if (vt4VarA.b.equals(nl4.c)) {
                    throw new NullRequestDataException();
                }
                aVar.c();
                if (i2 == 0) {
                    qr5 qr5Var2 = vt4VarA.u;
                    realImageLoader$executeMain$2.L$0 = bVar6;
                    realImageLoader$executeMain$2.L$1 = aVar;
                    realImageLoader$executeMain$2.L$2 = vt4VarA;
                    realImageLoader$executeMain$2.L$3 = kc3Var;
                    realImageLoader$executeMain$2.label = 1;
                    if (coil.util.a.a(qr5Var2, realImageLoader$executeMain$2) == coroutine_suspended) {
                        bVar2 = bVar6;
                        oc3Var = kc3Var;
                        vt4Var6 = vt4VarA;
                        zu8Var4 = aVar;
                        bVar2 = bVar6;
                        oc3Var = kc3Var;
                        vt4Var6 = vt4VarA;
                        zu8Var4 = aVar;
                    } else {
                        bVar2 = bVar6;
                        oc3Var = kc3Var;
                        vt4Var6 = vt4VarA;
                        zu8Var4 = aVar;
                        bVar2 = bVar6;
                        oc3Var = kc3Var;
                        vt4Var6 = vt4VarA;
                        zu8Var4 = aVar;
                        bVar2 = bVar6;
                        oc3Var = kc3Var;
                        vt4Var6 = vt4VarA;
                        zu8Var4 = aVar;
                        if (((rg6) bVar2.f469h.getValue()) != null) {
                            vt4Var6.getClass();
                        }
                        vt4Var6.z.getClass();
                        ma2 ma2Var2 = g.a;
                        r7aVar2 = vt4Var6.c;
                        if (r7aVar2 != null) {
                            r7aVar2.b(null);
                        }
                        oc3Var.getClass();
                        rm9 rm9Var2 = vt4Var6.v;
                        realImageLoader$executeMain$2.L$0 = bVar2;
                        realImageLoader$executeMain$2.L$1 = zu8Var4;
                        realImageLoader$executeMain$2.L$2 = vt4Var6;
                        realImageLoader$executeMain$2.L$3 = oc3Var;
                        realImageLoader$executeMain$2.L$4 = null;
                        realImageLoader$executeMain$2.label = 2;
                        objC = rm9Var2.c(realImageLoader$executeMain$2);
                        if (objC != coroutine_suspended) {
                            bVar3 = bVar2;
                            oc3Var2 = oc3Var;
                            vt4Var2 = vt4Var6;
                            obj = objC;
                            bitmap = null;
                            zu8Var = zu8Var4;
                            oc3Var2.getClass();
                            ns1 ns1Var3 = vt4Var2.q;
                            RealImageLoader$executeMain$result$1 realImageLoader$executeMain$result$3 = new RealImageLoader$executeMain$result$1(vt4Var2, bVar3, (jm9) obj, oc3Var2, bitmap, null);
                            oc3Var5 = oc3Var2;
                            realImageLoader$executeMain$2.L$0 = bVar3;
                            realImageLoader$executeMain$2.L$1 = zu8Var;
                            realImageLoader$executeMain$2.L$2 = vt4Var2;
                            realImageLoader$executeMain$2.L$3 = oc3Var5;
                            realImageLoader$executeMain$2.L$4 = null;
                            realImageLoader$executeMain$2.label = 3;
                            objS = ki1.S(ns1Var3, realImageLoader$executeMain$result$3, realImageLoader$executeMain$2);
                            if (objS != coroutine_suspended) {
                                oc3Var4 = oc3Var5;
                                vt4Var4 = vt4Var2;
                                obj = objS;
                                zu8Var3 = zu8Var;
                                bVar4 = bVar3;
                                zt4Var = (zt4) obj;
                                if (zt4Var instanceof d2a) {
                                    d2a d2aVar2 = (d2a) zt4Var;
                                    r7aVar = vt4Var4.c;
                                    bVar4.getClass();
                                    vt4Var5 = d2aVar2.b;
                                    Drawable drawable2 = d2aVar2.a;
                                    if (r7aVar instanceof qu4) {
                                        if (r7aVar != null) {
                                        }
                                        oc3Var4.getClass();
                                        vt4Var5.getClass();
                                    } else {
                                        vt4Var5.g.getClass();
                                    }
                                    r7aVar.a(drawable2);
                                    oc3Var4.getClass();
                                    vt4Var5.getClass();
                                } else if (zt4Var instanceof pb3) {
                                    r7a r7aVar5 = vt4Var4.c;
                                    bVar4.getClass();
                                    d((pb3) zt4Var, r7aVar5, oc3Var4);
                                }
                                zu8Var3.b();
                                return zt4Var;
                            }
                        }
                    }
                } else {
                    bVar2 = bVar6;
                    oc3Var = kc3Var;
                    vt4Var6 = vt4VarA;
                    zu8Var4 = aVar;
                    bVar2 = bVar6;
                    oc3Var = kc3Var;
                    vt4Var6 = vt4VarA;
                    zu8Var4 = aVar;
                    bVar2 = bVar6;
                    oc3Var = kc3Var;
                    vt4Var6 = vt4VarA;
                    zu8Var4 = aVar;
                    if (((rg6) bVar2.f469h.getValue()) != null) {
                        vt4Var6.getClass();
                    }
                    vt4Var6.z.getClass();
                    ma2 ma2Var3 = g.a;
                    r7aVar2 = vt4Var6.c;
                    if (r7aVar2 != null) {
                        r7aVar2.b(null);
                    }
                    oc3Var.getClass();
                    rm9 rm9Var3 = vt4Var6.v;
                    realImageLoader$executeMain$2.L$0 = bVar2;
                    realImageLoader$executeMain$2.L$1 = zu8Var4;
                    realImageLoader$executeMain$2.L$2 = vt4Var6;
                    realImageLoader$executeMain$2.L$3 = oc3Var;
                    realImageLoader$executeMain$2.L$4 = null;
                    realImageLoader$executeMain$2.label = 2;
                    objC = rm9Var3.c(realImageLoader$executeMain$2);
                    if (objC != coroutine_suspended) {
                        bVar3 = bVar2;
                        oc3Var2 = oc3Var;
                        vt4Var2 = vt4Var6;
                        obj = objC;
                        bitmap = null;
                        zu8Var = zu8Var4;
                        oc3Var2.getClass();
                        ns1 ns1Var4 = vt4Var2.q;
                        RealImageLoader$executeMain$result$1 realImageLoader$executeMain$result$4 = new RealImageLoader$executeMain$result$1(vt4Var2, bVar3, (jm9) obj, oc3Var2, bitmap, null);
                        oc3Var5 = oc3Var2;
                        realImageLoader$executeMain$2.L$0 = bVar3;
                        realImageLoader$executeMain$2.L$1 = zu8Var;
                        realImageLoader$executeMain$2.L$2 = vt4Var2;
                        realImageLoader$executeMain$2.L$3 = oc3Var5;
                        realImageLoader$executeMain$2.L$4 = null;
                        realImageLoader$executeMain$2.label = 3;
                        objS = ki1.S(ns1Var4, realImageLoader$executeMain$result$4, realImageLoader$executeMain$2);
                        if (objS != coroutine_suspended) {
                            oc3Var4 = oc3Var5;
                            vt4Var4 = vt4Var2;
                            obj = objS;
                            zu8Var3 = zu8Var;
                            bVar4 = bVar3;
                            zt4Var = (zt4) obj;
                            if (zt4Var instanceof d2a) {
                                d2a d2aVar3 = (d2a) zt4Var;
                                r7aVar = vt4Var4.c;
                                bVar4.getClass();
                                vt4Var5 = d2aVar3.b;
                                Drawable drawable3 = d2aVar3.a;
                                if (r7aVar instanceof qu4) {
                                    if (r7aVar != null) {
                                    }
                                    oc3Var4.getClass();
                                    vt4Var5.getClass();
                                } else {
                                    vt4Var5.g.getClass();
                                }
                                r7aVar.a(drawable3);
                                oc3Var4.getClass();
                                vt4Var5.getClass();
                            } else if (zt4Var instanceof pb3) {
                                r7a r7aVar6 = vt4Var4.c;
                                bVar4.getClass();
                                d((pb3) zt4Var, r7aVar6, oc3Var4);
                            }
                            zu8Var3.b();
                            return zt4Var;
                        }
                    }
                }
                return coroutine_suspended;
            } catch (Throwable th6) {
                th = th6;
                r1 = bVar6;
                r2 = kc3Var;
                r3 = vt4VarA;
                r4 = aVar;
            }
        }
        try {
            if (th instanceof CancellationException) {
                r1.getClass();
                r2.getClass();
                r3.getClass();
                throw th;
            }
            r1.g.getClass();
            pb3 pb3VarX3 = rl7.X(r3, th);
            d(pb3VarX3, r3.c, r2);
            r4.b();
            return pb3VarX3;
        } catch (Throwable th7) {
            r4.b();
            throw th7;
        }
    }

    public static void d(pb3 pb3Var, r7a r7aVar, oc3 oc3Var) {
        vt4 vt4Var = pb3Var.b;
        Drawable drawable = pb3Var.a;
        if (!(r7aVar instanceof qu4)) {
            if (r7aVar != null) {
            }
            oc3Var.getClass();
            vt4Var.getClass();
        }
        vt4Var.g.getClass();
        r7aVar.d(drawable);
        oc3Var.getClass();
        vt4Var.getClass();
    }

    public final xw2 b(vt4 vt4Var) {
        ki1.g(this.f, null, null, new RealImageLoader$enqueue$job$1(this, vt4Var, null), 3);
        r7a r7aVar = vt4Var.c;
        return r7aVar instanceof qu4 ? i.c(((qu4) r7aVar).b).a() : new s62(14);
    }

    public final Object c(vt4 vt4Var, Continuation continuation) {
        return abc.v(new RealImageLoader$execute$2(vt4Var, this, null), continuation);
    }
}
