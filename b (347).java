package com.vungle.ads.internal.session;

import android.content.Context;
import com.iab.omid.library.vungle.internal.l;
import com.vungle.ads.internal.executor.d;
import com.vungle.ads.internal.model.s3;
import com.vungle.ads.internal.util.PathProvider;
import com.vungle.ads.internal.util.n;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import defpackage.f94;
import defpackage.fj5;
import defpackage.ht0;
import defpackage.mq5;
import defpackage.px8;
import defpackage.wq8;
import defpackage.xs;
import defpackage.y02;
import defpackage.yrb;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b {
    public static final fj5 f = mq5.a(a.a);
    public final String a;
    public final com.vungle.ads.internal.executor.a b;
    public File c;
    public final CopyOnWriteArrayList d;
    public boolean e;

    public b(Context context, String str, com.vungle.ads.internal.executor.a aVar, PathProvider pathProvider) {
        Object objH;
        boolean zM813isSuccessimpl;
        context.getClass();
        str.getClass();
        aVar.getClass();
        pathProvider.getClass();
        this.a = str;
        this.b = aVar;
        this.c = pathProvider.b();
        this.d = new CopyOnWriteArrayList();
        if (this.c.exists()) {
            zM813isSuccessimpl = true;
        } else {
            try {
                px8 px8Var = Result.Companion;
                objH = Result.m806constructorimpl(Boolean.valueOf(this.c.createNewFile()));
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
            if (thM809exceptionOrNullimpl != null) {
                boolean z = u.a;
                StringBuilder sbA = l.a("Fail to create unclosed ad file: ");
                sbA.append(thM809exceptionOrNullimpl.getMessage());
                t.b("UnclosedAdDetector", sbA.toString());
            }
            zM813isSuccessimpl = Result.m813isSuccessimpl(objH);
        }
        this.e = zM813isSuccessimpl;
    }

    public static final List a(File file) {
        file.getClass();
        try {
            String strD = n.d(file);
            if (strD != null && strD.length() != 0) {
                fj5 fj5Var = f;
                return (List) fj5Var.a(strD, f94.H(fj5Var.b, wq8.d(List.class, KTypeProjection.INSTANCE.invariant(wq8.c(s3.class)))));
            }
            return new ArrayList();
        } catch (Exception e) {
            boolean z = u.a;
            StringBuilder sbA = l.a("Fail to read unclosed ad file ");
            sbA.append(e.getMessage());
            t.b("UnclosedAdDetector", sbA.toString());
            return new ArrayList();
        }
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList();
        if (!this.e) {
            return arrayList;
        }
        List listA = a();
        if (listA != null) {
            arrayList.addAll(listA);
        }
        ((d) this.b).a.execute(new xs(this.c, 1));
        return arrayList;
    }

    public final void b(s3 s3Var) {
        s3Var.getClass();
        if (this.e && this.d.contains(s3Var)) {
            this.d.remove(s3Var);
            a(this.d);
        }
    }

    public static final void b(File file) {
        file.getClass();
        try {
            n.b(file);
        } catch (Exception e) {
            boolean z = u.a;
            StringBuilder sbA = l.a("Fail to delete file ");
            sbA.append(e.getMessage());
            t.b("UnclosedAdDetector", sbA.toString());
        }
    }

    public final List a() {
        if (!this.e) {
            return EmptyList.INSTANCE;
        }
        return (List) new com.vungle.ads.internal.executor.b(((d) this.b).c().submit(new ht0(this.c, 5))).get(1000L, TimeUnit.MILLISECONDS);
    }

    public final void a(s3 s3Var) {
        s3Var.getClass();
        if (this.e) {
            s3Var.a(this.a);
            this.d.add(s3Var);
            a(this.d);
        }
    }

    public final void a(CopyOnWriteArrayList copyOnWriteArrayList) {
        if (this.e) {
            try {
                fj5 fj5Var = f;
                String strB = fj5Var.b(f94.H(fj5Var.b, wq8.d(List.class, KTypeProjection.INSTANCE.invariant(wq8.c(s3.class)))), copyOnWriteArrayList);
                ((d) this.b).c().execute(new yrb(13, this.c, strB));
            } catch (Throwable th) {
                boolean z = u.a;
                StringBuilder sbA = l.a("Fail to write unclosed ad file ");
                sbA.append(th.getMessage());
                t.b("UnclosedAdDetector", sbA.toString());
            }
        }
    }

    public static final void a(File file, String str) {
        file.getClass();
        str.getClass();
        n.a(file, str);
    }
}
