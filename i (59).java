package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.a0;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.internal.m0;
import com.moloco.sdk.internal.n0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0;
import defpackage.abc;
import defpackage.cja;
import defpackage.l2c;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.u82;
import defpackage.um3;
import defpackage.uq1;
import defpackage.vm3;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.io.FileWalkDirection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i {
    public final j a;
    public final d b;
    public final c c;
    public final e d;
    public final uq1 e;
    public final ConcurrentHashMap f;
    public final HashSet g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ConcurrentHashMap f1734h;

    public i(j jVar, d dVar, c cVar, e eVar) {
        jVar.getClass();
        this.a = jVar;
        this.b = dVar;
        this.c = cVar;
        this.d = eVar;
        pa2 pa2Var = ow2.a;
        u82 u82Var = u82.b;
        this.e = abc.b(u82Var);
        this.f = new ConcurrentHashMap();
        this.g = new HashSet();
        this.f1734h = new ConcurrentHashMap();
        abc.b(u82Var);
    }

    public static final void b(i iVar, File file) {
        iVar.getClass();
        try {
            file.getClass();
            cja cjaVarJ = kotlin.sequences.a.j(um3.j(file, FileWalkDirection.TOP_DOWN), new com.moloco.sdk.acm.http.b(6));
            Iterator it = cjaVarJ.a.iterator();
            long jLongValue = 0;
            while (it.hasNext()) {
                jLongValue += ((Number) cjaVarJ.b.invoke(it.next())).longValue();
            }
            iVar.a.getClass();
            if (jLongValue < 209715200) {
                return;
            }
            try {
                vm3.k(file);
            } catch (Exception e) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "MediaCacheRepository", e.toString(), e, false, 8, null);
            }
        } catch (Exception e2) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "MediaCacheRepository", e2.toString(), e2, false, 8, null);
        }
    }

    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.h a(String str) {
        str.getClass();
        n0 n0VarC = c();
        if (n0VarC instanceof l0) {
            return (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.h) ((l0) n0VarC).a;
        }
        if (!(n0VarC instanceof m0)) {
            l2c.g();
            return null;
        }
        File file = new File((File) ((m0) n0VarC).a, d0.e(str));
        if (file.exists() && this.c.g(file)) {
            return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.d(file);
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c cVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c) this.f1734h.get(str);
        return cVar != null ? cVar.a : new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.f(file, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.i.a);
    }

    public final n0 c() {
        e eVar = this.d;
        n0 n0VarA = eVar.a();
        if (n0VarA instanceof l0) {
            n0VarA = eVar.c();
        } else if (!(n0VarA instanceof m0)) {
            l2c.g();
            return null;
        }
        if (!(n0VarA instanceof l0)) {
            if (n0VarA instanceof m0) {
                return new m0(((m0) n0VarA).a);
            }
            l2c.g();
            return null;
        }
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        StringBuilder sb = new StringBuilder("Failed to retrieve storageDir with error code: ");
        a0 a0Var = (a0) ((l0) n0VarA).a;
        sb.append(a0Var.b);
        MolocoLogger.warn$default(molocoLogger, "MediaCacheRepository", sb.toString(), null, false, 12, null);
        switch (a0Var.b) {
            case 100:
                return new l0(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.e(f.c));
            case 101:
                return new l0(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.e(f.b));
            case 102:
                return new l0(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.e(f.a));
            default:
                return new l0(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.e(f.d));
        }
    }
}
