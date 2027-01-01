package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.Build;
import com.facebook.imagepipeline.core.DownsampleMode;
import com.facebook.imagepipeline.request.ImageRequest$RequestLevel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.a;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function0;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class g88 {
    public final Lazy A;
    public final Lazy B;
    public final ContentResolver a;
    public final c88 b;
    public final sa2 c;
    public final boolean d;
    public final ee6 e;
    public final DownsampleMode f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final gu4 f2838h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Set f2839i;
    public final LinkedHashMap j;
    public final Lazy k;
    public final Lazy l;
    public final Lazy m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;
    public final Lazy t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    public g88(ContentResolver contentResolver, c88 c88Var, sa2 sa2Var, boolean z, ee6 ee6Var, DownsampleMode downsampleMode, boolean z2, yp6 yp6Var, EmptySet emptySet) {
        contentResolver.getClass();
        c88Var.getClass();
        sa2Var.getClass();
        ee6Var.getClass();
        downsampleMode.getClass();
        yp6Var.getClass();
        this.a = contentResolver;
        this.b = c88Var;
        this.c = sa2Var;
        this.d = z;
        this.e = ee6Var;
        this.f = downsampleMode;
        this.g = z2;
        this.f2838h = yp6Var;
        this.f2839i = emptySet;
        this.j = new LinkedHashMap();
        new LinkedHashMap();
        new LinkedHashMap();
        final int i2 = 0;
        this.k = a.b(new Function0(this) { // from class: f88
            public final /* synthetic */ g88 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws Throwable {
                cw8 cw8Var;
                switch (i2) {
                    case 0:
                        g88 g88Var = this.b;
                        w34.y();
                        Object value = g88Var.o.getValue();
                        value.getClass();
                        return new eg((a88) value);
                    case 1:
                        g88 g88Var2 = this.b;
                        w34.y();
                        Object value2 = g88Var2.t.getValue();
                        value2.getClass();
                        return new eg((a88) value2);
                    case 2:
                        g88 g88Var3 = this.b;
                        w34.y();
                        a88 a88Var = (a88) g88Var3.q.getValue();
                        a88Var.getClass();
                        w34.y();
                        c88 c88Var2 = g88Var3.b;
                        return g88Var3.d(new c42(c88Var2.d, (ExecutorService) c88Var2.f417i.c, c88Var2.e, c88Var2.f, c88Var2.g, c88Var2.f416h, a88Var, c88Var2.q, c88Var2.p));
                    case 3:
                        g88 g88Var4 = this.b;
                        w34.y();
                        c88 c88Var3 = g88Var4.b;
                        a88 a88Var2 = (a88) g88Var4.q.getValue();
                        ee6 ee6Var2 = g88Var4.e;
                        c88Var3.getClass();
                        return new uba(a88Var2, ee6Var2);
                    case 4:
                        g88 g88Var5 = this.b;
                        w34.y();
                        c88 c88Var4 = g88Var5.b;
                        Object value3 = g88Var5.o.getValue();
                        value3.getClass();
                        c88Var4.getClass();
                        return new eg((a88) value3, 2);
                    case 5:
                        g88 g88Var6 = this.b;
                        w34.y();
                        sa2 sa2Var2 = g88Var6.c;
                        synchronized (g88Var6) {
                            try {
                                sa2Var2.getClass();
                                w34.y();
                                c88 c88Var5 = g88Var6.b;
                                eg egVar = new eg(g88Var6.f(new ov2(c88Var5.j, 2, c88Var5.d, sa2Var2)), 0);
                                c88 c88Var6 = g88Var6.b;
                                cw8Var = new cw8((ExecutorService) c88Var6.f417i.d, c88Var6.j, egVar, g88Var6.d && g88Var6.f != DownsampleMode.NEVER, g88Var6.f2838h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return cw8Var;
                    case 6:
                        g88 g88Var7 = this.b;
                        w34.y();
                        c88 c88Var7 = g88Var7.b;
                        Object value4 = g88Var7.s.getValue();
                        value4.getClass();
                        c88Var7.getClass();
                        return new eg((a88) value4, 2);
                    case 7:
                        g88 g88Var8 = this.b;
                        w34.y();
                        c88 c88Var8 = g88Var8.b;
                        ExecutorService executorService = (ExecutorService) c88Var8.f417i.b;
                        ah6 ah6Var = c88Var8.j;
                        executorService.getClass();
                        ah6Var.getClass();
                        return new uba(g88Var8.f(new g12(executorService, ah6Var, 1)), g88Var8.e);
                    case 8:
                        g88 g88Var9 = this.b;
                        w34.y();
                        c88 c88Var9 = g88Var9.b;
                        return new uba(g88Var9.f(new dx5((ExecutorService) c88Var9.f417i.b, c88Var9.j, c88Var9.a, 0)), g88Var9.e);
                    case 9:
                        g88 g88Var10 = this.b;
                        c88 c88Var10 = g88Var10.b;
                        ExecutorService executorService2 = (ExecutorService) c88Var10.f417i.b;
                        ah6 ah6Var2 = c88Var10.j;
                        executorService2.getClass();
                        ah6Var2.getClass();
                        return g88Var10.e(new g12(executorService2, ah6Var2, 1), new kca[]{new gx5((ExecutorService) c88Var10.f417i.b, c88Var10.j, c88Var10.a)});
                    case 10:
                        g88 g88Var11 = this.b;
                        c88 c88Var11 = g88Var11.b;
                        return g88Var11.d(new nx5((ExecutorService) c88Var11.f417i.b, c88Var11.a, 1));
                    case 11:
                        g88 g88Var12 = this.b;
                        c88 c88Var12 = g88Var12.b;
                        ExecutorService executorService3 = (ExecutorService) c88Var12.f417i.b;
                        ah6 ah6Var3 = c88Var12.j;
                        ContentResolver contentResolver2 = c88Var12.a;
                        dx5 dx5Var = new dx5(executorService3, ah6Var3, contentResolver2, 0);
                        ExecutorService executorService4 = (ExecutorService) c88Var12.f417i.b;
                        return g88Var12.e(dx5Var, new kca[]{new ex5(executorService4, ah6Var3, contentResolver2), new gx5(executorService4, ah6Var3, contentResolver2)});
                    case 12:
                        g88 g88Var13 = this.b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        c88 c88Var13 = g88Var13.b;
                        return g88Var13.d(new nx5((ExecutorService) c88Var13.f417i.d, c88Var13.a, 0));
                    case 13:
                        g88 g88Var14 = this.b;
                        c88 c88Var14 = g88Var14.b;
                        return g88Var14.e(new dx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a, 1), new kca[]{new gx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a)});
                    case 14:
                        g88 g88Var15 = this.b;
                        c88 c88Var15 = g88Var15.b;
                        return g88Var15.e(new ax5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.b), new kca[]{new gx5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.a)});
                    case 15:
                        g88 g88Var16 = this.b;
                        c88 c88Var16 = g88Var16.b;
                        return g88Var16.e(new ax5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.c), new kca[]{new gx5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.a)});
                    case 16:
                        g88 g88Var17 = this.b;
                        c88 c88Var17 = g88Var17.b;
                        ah6 ah6Var4 = c88Var17.j;
                        cw8 cw8Var2 = new cw8((ExecutorService) c88Var17.f417i.d, ah6Var4, new eg(new g12(ty0.a, ah6Var4, 0), 0), true, g88Var17.f2838h);
                        w34.y();
                        return g88Var17.d(new c42(c88Var17.d, (ExecutorService) c88Var17.f417i.c, c88Var17.e, c88Var17.f, c88Var17.g, c88Var17.f416h, cw8Var2, c88Var17.q, c88Var17.p));
                    default:
                        g88 g88Var18 = this.b;
                        w34.y();
                        Object value5 = g88Var18.s.getValue();
                        value5.getClass();
                        return new eg((a88) value5);
                }
            }
        });
        final int i3 = 17;
        this.l = a.b(new Function0(this) { // from class: f88
            public final /* synthetic */ g88 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws Throwable {
                cw8 cw8Var;
                switch (i3) {
                    case 0:
                        g88 g88Var = this.b;
                        w34.y();
                        Object value = g88Var.o.getValue();
                        value.getClass();
                        return new eg((a88) value);
                    case 1:
                        g88 g88Var2 = this.b;
                        w34.y();
                        Object value2 = g88Var2.t.getValue();
                        value2.getClass();
                        return new eg((a88) value2);
                    case 2:
                        g88 g88Var3 = this.b;
                        w34.y();
                        a88 a88Var = (a88) g88Var3.q.getValue();
                        a88Var.getClass();
                        w34.y();
                        c88 c88Var2 = g88Var3.b;
                        return g88Var3.d(new c42(c88Var2.d, (ExecutorService) c88Var2.f417i.c, c88Var2.e, c88Var2.f, c88Var2.g, c88Var2.f416h, a88Var, c88Var2.q, c88Var2.p));
                    case 3:
                        g88 g88Var4 = this.b;
                        w34.y();
                        c88 c88Var3 = g88Var4.b;
                        a88 a88Var2 = (a88) g88Var4.q.getValue();
                        ee6 ee6Var2 = g88Var4.e;
                        c88Var3.getClass();
                        return new uba(a88Var2, ee6Var2);
                    case 4:
                        g88 g88Var5 = this.b;
                        w34.y();
                        c88 c88Var4 = g88Var5.b;
                        Object value3 = g88Var5.o.getValue();
                        value3.getClass();
                        c88Var4.getClass();
                        return new eg((a88) value3, 2);
                    case 5:
                        g88 g88Var6 = this.b;
                        w34.y();
                        sa2 sa2Var2 = g88Var6.c;
                        synchronized (g88Var6) {
                            try {
                                sa2Var2.getClass();
                                w34.y();
                                c88 c88Var5 = g88Var6.b;
                                eg egVar = new eg(g88Var6.f(new ov2(c88Var5.j, 2, c88Var5.d, sa2Var2)), 0);
                                c88 c88Var6 = g88Var6.b;
                                cw8Var = new cw8((ExecutorService) c88Var6.f417i.d, c88Var6.j, egVar, g88Var6.d && g88Var6.f != DownsampleMode.NEVER, g88Var6.f2838h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return cw8Var;
                    case 6:
                        g88 g88Var7 = this.b;
                        w34.y();
                        c88 c88Var7 = g88Var7.b;
                        Object value4 = g88Var7.s.getValue();
                        value4.getClass();
                        c88Var7.getClass();
                        return new eg((a88) value4, 2);
                    case 7:
                        g88 g88Var8 = this.b;
                        w34.y();
                        c88 c88Var8 = g88Var8.b;
                        ExecutorService executorService = (ExecutorService) c88Var8.f417i.b;
                        ah6 ah6Var = c88Var8.j;
                        executorService.getClass();
                        ah6Var.getClass();
                        return new uba(g88Var8.f(new g12(executorService, ah6Var, 1)), g88Var8.e);
                    case 8:
                        g88 g88Var9 = this.b;
                        w34.y();
                        c88 c88Var9 = g88Var9.b;
                        return new uba(g88Var9.f(new dx5((ExecutorService) c88Var9.f417i.b, c88Var9.j, c88Var9.a, 0)), g88Var9.e);
                    case 9:
                        g88 g88Var10 = this.b;
                        c88 c88Var10 = g88Var10.b;
                        ExecutorService executorService2 = (ExecutorService) c88Var10.f417i.b;
                        ah6 ah6Var2 = c88Var10.j;
                        executorService2.getClass();
                        ah6Var2.getClass();
                        return g88Var10.e(new g12(executorService2, ah6Var2, 1), new kca[]{new gx5((ExecutorService) c88Var10.f417i.b, c88Var10.j, c88Var10.a)});
                    case 10:
                        g88 g88Var11 = this.b;
                        c88 c88Var11 = g88Var11.b;
                        return g88Var11.d(new nx5((ExecutorService) c88Var11.f417i.b, c88Var11.a, 1));
                    case 11:
                        g88 g88Var12 = this.b;
                        c88 c88Var12 = g88Var12.b;
                        ExecutorService executorService3 = (ExecutorService) c88Var12.f417i.b;
                        ah6 ah6Var3 = c88Var12.j;
                        ContentResolver contentResolver2 = c88Var12.a;
                        dx5 dx5Var = new dx5(executorService3, ah6Var3, contentResolver2, 0);
                        ExecutorService executorService4 = (ExecutorService) c88Var12.f417i.b;
                        return g88Var12.e(dx5Var, new kca[]{new ex5(executorService4, ah6Var3, contentResolver2), new gx5(executorService4, ah6Var3, contentResolver2)});
                    case 12:
                        g88 g88Var13 = this.b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        c88 c88Var13 = g88Var13.b;
                        return g88Var13.d(new nx5((ExecutorService) c88Var13.f417i.d, c88Var13.a, 0));
                    case 13:
                        g88 g88Var14 = this.b;
                        c88 c88Var14 = g88Var14.b;
                        return g88Var14.e(new dx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a, 1), new kca[]{new gx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a)});
                    case 14:
                        g88 g88Var15 = this.b;
                        c88 c88Var15 = g88Var15.b;
                        return g88Var15.e(new ax5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.b), new kca[]{new gx5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.a)});
                    case 15:
                        g88 g88Var16 = this.b;
                        c88 c88Var16 = g88Var16.b;
                        return g88Var16.e(new ax5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.c), new kca[]{new gx5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.a)});
                    case 16:
                        g88 g88Var17 = this.b;
                        c88 c88Var17 = g88Var17.b;
                        ah6 ah6Var4 = c88Var17.j;
                        cw8 cw8Var2 = new cw8((ExecutorService) c88Var17.f417i.d, ah6Var4, new eg(new g12(ty0.a, ah6Var4, 0), 0), true, g88Var17.f2838h);
                        w34.y();
                        return g88Var17.d(new c42(c88Var17.d, (ExecutorService) c88Var17.f417i.c, c88Var17.e, c88Var17.f, c88Var17.g, c88Var17.f416h, cw8Var2, c88Var17.q, c88Var17.p));
                    default:
                        g88 g88Var18 = this.b;
                        w34.y();
                        Object value5 = g88Var18.s.getValue();
                        value5.getClass();
                        return new eg((a88) value5);
                }
            }
        });
        final int i4 = 1;
        this.m = a.b(new Function0(this) { // from class: f88
            public final /* synthetic */ g88 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws Throwable {
                cw8 cw8Var;
                switch (i4) {
                    case 0:
                        g88 g88Var = this.b;
                        w34.y();
                        Object value = g88Var.o.getValue();
                        value.getClass();
                        return new eg((a88) value);
                    case 1:
                        g88 g88Var2 = this.b;
                        w34.y();
                        Object value2 = g88Var2.t.getValue();
                        value2.getClass();
                        return new eg((a88) value2);
                    case 2:
                        g88 g88Var3 = this.b;
                        w34.y();
                        a88 a88Var = (a88) g88Var3.q.getValue();
                        a88Var.getClass();
                        w34.y();
                        c88 c88Var2 = g88Var3.b;
                        return g88Var3.d(new c42(c88Var2.d, (ExecutorService) c88Var2.f417i.c, c88Var2.e, c88Var2.f, c88Var2.g, c88Var2.f416h, a88Var, c88Var2.q, c88Var2.p));
                    case 3:
                        g88 g88Var4 = this.b;
                        w34.y();
                        c88 c88Var3 = g88Var4.b;
                        a88 a88Var2 = (a88) g88Var4.q.getValue();
                        ee6 ee6Var2 = g88Var4.e;
                        c88Var3.getClass();
                        return new uba(a88Var2, ee6Var2);
                    case 4:
                        g88 g88Var5 = this.b;
                        w34.y();
                        c88 c88Var4 = g88Var5.b;
                        Object value3 = g88Var5.o.getValue();
                        value3.getClass();
                        c88Var4.getClass();
                        return new eg((a88) value3, 2);
                    case 5:
                        g88 g88Var6 = this.b;
                        w34.y();
                        sa2 sa2Var2 = g88Var6.c;
                        synchronized (g88Var6) {
                            try {
                                sa2Var2.getClass();
                                w34.y();
                                c88 c88Var5 = g88Var6.b;
                                eg egVar = new eg(g88Var6.f(new ov2(c88Var5.j, 2, c88Var5.d, sa2Var2)), 0);
                                c88 c88Var6 = g88Var6.b;
                                cw8Var = new cw8((ExecutorService) c88Var6.f417i.d, c88Var6.j, egVar, g88Var6.d && g88Var6.f != DownsampleMode.NEVER, g88Var6.f2838h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return cw8Var;
                    case 6:
                        g88 g88Var7 = this.b;
                        w34.y();
                        c88 c88Var7 = g88Var7.b;
                        Object value4 = g88Var7.s.getValue();
                        value4.getClass();
                        c88Var7.getClass();
                        return new eg((a88) value4, 2);
                    case 7:
                        g88 g88Var8 = this.b;
                        w34.y();
                        c88 c88Var8 = g88Var8.b;
                        ExecutorService executorService = (ExecutorService) c88Var8.f417i.b;
                        ah6 ah6Var = c88Var8.j;
                        executorService.getClass();
                        ah6Var.getClass();
                        return new uba(g88Var8.f(new g12(executorService, ah6Var, 1)), g88Var8.e);
                    case 8:
                        g88 g88Var9 = this.b;
                        w34.y();
                        c88 c88Var9 = g88Var9.b;
                        return new uba(g88Var9.f(new dx5((ExecutorService) c88Var9.f417i.b, c88Var9.j, c88Var9.a, 0)), g88Var9.e);
                    case 9:
                        g88 g88Var10 = this.b;
                        c88 c88Var10 = g88Var10.b;
                        ExecutorService executorService2 = (ExecutorService) c88Var10.f417i.b;
                        ah6 ah6Var2 = c88Var10.j;
                        executorService2.getClass();
                        ah6Var2.getClass();
                        return g88Var10.e(new g12(executorService2, ah6Var2, 1), new kca[]{new gx5((ExecutorService) c88Var10.f417i.b, c88Var10.j, c88Var10.a)});
                    case 10:
                        g88 g88Var11 = this.b;
                        c88 c88Var11 = g88Var11.b;
                        return g88Var11.d(new nx5((ExecutorService) c88Var11.f417i.b, c88Var11.a, 1));
                    case 11:
                        g88 g88Var12 = this.b;
                        c88 c88Var12 = g88Var12.b;
                        ExecutorService executorService3 = (ExecutorService) c88Var12.f417i.b;
                        ah6 ah6Var3 = c88Var12.j;
                        ContentResolver contentResolver2 = c88Var12.a;
                        dx5 dx5Var = new dx5(executorService3, ah6Var3, contentResolver2, 0);
                        ExecutorService executorService4 = (ExecutorService) c88Var12.f417i.b;
                        return g88Var12.e(dx5Var, new kca[]{new ex5(executorService4, ah6Var3, contentResolver2), new gx5(executorService4, ah6Var3, contentResolver2)});
                    case 12:
                        g88 g88Var13 = this.b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        c88 c88Var13 = g88Var13.b;
                        return g88Var13.d(new nx5((ExecutorService) c88Var13.f417i.d, c88Var13.a, 0));
                    case 13:
                        g88 g88Var14 = this.b;
                        c88 c88Var14 = g88Var14.b;
                        return g88Var14.e(new dx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a, 1), new kca[]{new gx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a)});
                    case 14:
                        g88 g88Var15 = this.b;
                        c88 c88Var15 = g88Var15.b;
                        return g88Var15.e(new ax5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.b), new kca[]{new gx5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.a)});
                    case 15:
                        g88 g88Var16 = this.b;
                        c88 c88Var16 = g88Var16.b;
                        return g88Var16.e(new ax5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.c), new kca[]{new gx5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.a)});
                    case 16:
                        g88 g88Var17 = this.b;
                        c88 c88Var17 = g88Var17.b;
                        ah6 ah6Var4 = c88Var17.j;
                        cw8 cw8Var2 = new cw8((ExecutorService) c88Var17.f417i.d, ah6Var4, new eg(new g12(ty0.a, ah6Var4, 0), 0), true, g88Var17.f2838h);
                        w34.y();
                        return g88Var17.d(new c42(c88Var17.d, (ExecutorService) c88Var17.f417i.c, c88Var17.e, c88Var17.f, c88Var17.g, c88Var17.f416h, cw8Var2, c88Var17.q, c88Var17.p));
                    default:
                        g88 g88Var18 = this.b;
                        w34.y();
                        Object value5 = g88Var18.s.getValue();
                        value5.getClass();
                        return new eg((a88) value5);
                }
            }
        });
        final int i5 = 2;
        this.n = a.b(new Function0(this) { // from class: f88
            public final /* synthetic */ g88 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws Throwable {
                cw8 cw8Var;
                switch (i5) {
                    case 0:
                        g88 g88Var = this.b;
                        w34.y();
                        Object value = g88Var.o.getValue();
                        value.getClass();
                        return new eg((a88) value);
                    case 1:
                        g88 g88Var2 = this.b;
                        w34.y();
                        Object value2 = g88Var2.t.getValue();
                        value2.getClass();
                        return new eg((a88) value2);
                    case 2:
                        g88 g88Var3 = this.b;
                        w34.y();
                        a88 a88Var = (a88) g88Var3.q.getValue();
                        a88Var.getClass();
                        w34.y();
                        c88 c88Var2 = g88Var3.b;
                        return g88Var3.d(new c42(c88Var2.d, (ExecutorService) c88Var2.f417i.c, c88Var2.e, c88Var2.f, c88Var2.g, c88Var2.f416h, a88Var, c88Var2.q, c88Var2.p));
                    case 3:
                        g88 g88Var4 = this.b;
                        w34.y();
                        c88 c88Var3 = g88Var4.b;
                        a88 a88Var2 = (a88) g88Var4.q.getValue();
                        ee6 ee6Var2 = g88Var4.e;
                        c88Var3.getClass();
                        return new uba(a88Var2, ee6Var2);
                    case 4:
                        g88 g88Var5 = this.b;
                        w34.y();
                        c88 c88Var4 = g88Var5.b;
                        Object value3 = g88Var5.o.getValue();
                        value3.getClass();
                        c88Var4.getClass();
                        return new eg((a88) value3, 2);
                    case 5:
                        g88 g88Var6 = this.b;
                        w34.y();
                        sa2 sa2Var2 = g88Var6.c;
                        synchronized (g88Var6) {
                            try {
                                sa2Var2.getClass();
                                w34.y();
                                c88 c88Var5 = g88Var6.b;
                                eg egVar = new eg(g88Var6.f(new ov2(c88Var5.j, 2, c88Var5.d, sa2Var2)), 0);
                                c88 c88Var6 = g88Var6.b;
                                cw8Var = new cw8((ExecutorService) c88Var6.f417i.d, c88Var6.j, egVar, g88Var6.d && g88Var6.f != DownsampleMode.NEVER, g88Var6.f2838h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return cw8Var;
                    case 6:
                        g88 g88Var7 = this.b;
                        w34.y();
                        c88 c88Var7 = g88Var7.b;
                        Object value4 = g88Var7.s.getValue();
                        value4.getClass();
                        c88Var7.getClass();
                        return new eg((a88) value4, 2);
                    case 7:
                        g88 g88Var8 = this.b;
                        w34.y();
                        c88 c88Var8 = g88Var8.b;
                        ExecutorService executorService = (ExecutorService) c88Var8.f417i.b;
                        ah6 ah6Var = c88Var8.j;
                        executorService.getClass();
                        ah6Var.getClass();
                        return new uba(g88Var8.f(new g12(executorService, ah6Var, 1)), g88Var8.e);
                    case 8:
                        g88 g88Var9 = this.b;
                        w34.y();
                        c88 c88Var9 = g88Var9.b;
                        return new uba(g88Var9.f(new dx5((ExecutorService) c88Var9.f417i.b, c88Var9.j, c88Var9.a, 0)), g88Var9.e);
                    case 9:
                        g88 g88Var10 = this.b;
                        c88 c88Var10 = g88Var10.b;
                        ExecutorService executorService2 = (ExecutorService) c88Var10.f417i.b;
                        ah6 ah6Var2 = c88Var10.j;
                        executorService2.getClass();
                        ah6Var2.getClass();
                        return g88Var10.e(new g12(executorService2, ah6Var2, 1), new kca[]{new gx5((ExecutorService) c88Var10.f417i.b, c88Var10.j, c88Var10.a)});
                    case 10:
                        g88 g88Var11 = this.b;
                        c88 c88Var11 = g88Var11.b;
                        return g88Var11.d(new nx5((ExecutorService) c88Var11.f417i.b, c88Var11.a, 1));
                    case 11:
                        g88 g88Var12 = this.b;
                        c88 c88Var12 = g88Var12.b;
                        ExecutorService executorService3 = (ExecutorService) c88Var12.f417i.b;
                        ah6 ah6Var3 = c88Var12.j;
                        ContentResolver contentResolver2 = c88Var12.a;
                        dx5 dx5Var = new dx5(executorService3, ah6Var3, contentResolver2, 0);
                        ExecutorService executorService4 = (ExecutorService) c88Var12.f417i.b;
                        return g88Var12.e(dx5Var, new kca[]{new ex5(executorService4, ah6Var3, contentResolver2), new gx5(executorService4, ah6Var3, contentResolver2)});
                    case 12:
                        g88 g88Var13 = this.b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        c88 c88Var13 = g88Var13.b;
                        return g88Var13.d(new nx5((ExecutorService) c88Var13.f417i.d, c88Var13.a, 0));
                    case 13:
                        g88 g88Var14 = this.b;
                        c88 c88Var14 = g88Var14.b;
                        return g88Var14.e(new dx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a, 1), new kca[]{new gx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a)});
                    case 14:
                        g88 g88Var15 = this.b;
                        c88 c88Var15 = g88Var15.b;
                        return g88Var15.e(new ax5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.b), new kca[]{new gx5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.a)});
                    case 15:
                        g88 g88Var16 = this.b;
                        c88 c88Var16 = g88Var16.b;
                        return g88Var16.e(new ax5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.c), new kca[]{new gx5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.a)});
                    case 16:
                        g88 g88Var17 = this.b;
                        c88 c88Var17 = g88Var17.b;
                        ah6 ah6Var4 = c88Var17.j;
                        cw8 cw8Var2 = new cw8((ExecutorService) c88Var17.f417i.d, ah6Var4, new eg(new g12(ty0.a, ah6Var4, 0), 0), true, g88Var17.f2838h);
                        w34.y();
                        return g88Var17.d(new c42(c88Var17.d, (ExecutorService) c88Var17.f417i.c, c88Var17.e, c88Var17.f, c88Var17.g, c88Var17.f416h, cw8Var2, c88Var17.q, c88Var17.p));
                    default:
                        g88 g88Var18 = this.b;
                        w34.y();
                        Object value5 = g88Var18.s.getValue();
                        value5.getClass();
                        return new eg((a88) value5);
                }
            }
        });
        final int i6 = 3;
        this.o = a.b(new Function0(this) { // from class: f88
            public final /* synthetic */ g88 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws Throwable {
                cw8 cw8Var;
                switch (i6) {
                    case 0:
                        g88 g88Var = this.b;
                        w34.y();
                        Object value = g88Var.o.getValue();
                        value.getClass();
                        return new eg((a88) value);
                    case 1:
                        g88 g88Var2 = this.b;
                        w34.y();
                        Object value2 = g88Var2.t.getValue();
                        value2.getClass();
                        return new eg((a88) value2);
                    case 2:
                        g88 g88Var3 = this.b;
                        w34.y();
                        a88 a88Var = (a88) g88Var3.q.getValue();
                        a88Var.getClass();
                        w34.y();
                        c88 c88Var2 = g88Var3.b;
                        return g88Var3.d(new c42(c88Var2.d, (ExecutorService) c88Var2.f417i.c, c88Var2.e, c88Var2.f, c88Var2.g, c88Var2.f416h, a88Var, c88Var2.q, c88Var2.p));
                    case 3:
                        g88 g88Var4 = this.b;
                        w34.y();
                        c88 c88Var3 = g88Var4.b;
                        a88 a88Var2 = (a88) g88Var4.q.getValue();
                        ee6 ee6Var2 = g88Var4.e;
                        c88Var3.getClass();
                        return new uba(a88Var2, ee6Var2);
                    case 4:
                        g88 g88Var5 = this.b;
                        w34.y();
                        c88 c88Var4 = g88Var5.b;
                        Object value3 = g88Var5.o.getValue();
                        value3.getClass();
                        c88Var4.getClass();
                        return new eg((a88) value3, 2);
                    case 5:
                        g88 g88Var6 = this.b;
                        w34.y();
                        sa2 sa2Var2 = g88Var6.c;
                        synchronized (g88Var6) {
                            try {
                                sa2Var2.getClass();
                                w34.y();
                                c88 c88Var5 = g88Var6.b;
                                eg egVar = new eg(g88Var6.f(new ov2(c88Var5.j, 2, c88Var5.d, sa2Var2)), 0);
                                c88 c88Var6 = g88Var6.b;
                                cw8Var = new cw8((ExecutorService) c88Var6.f417i.d, c88Var6.j, egVar, g88Var6.d && g88Var6.f != DownsampleMode.NEVER, g88Var6.f2838h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return cw8Var;
                    case 6:
                        g88 g88Var7 = this.b;
                        w34.y();
                        c88 c88Var7 = g88Var7.b;
                        Object value4 = g88Var7.s.getValue();
                        value4.getClass();
                        c88Var7.getClass();
                        return new eg((a88) value4, 2);
                    case 7:
                        g88 g88Var8 = this.b;
                        w34.y();
                        c88 c88Var8 = g88Var8.b;
                        ExecutorService executorService = (ExecutorService) c88Var8.f417i.b;
                        ah6 ah6Var = c88Var8.j;
                        executorService.getClass();
                        ah6Var.getClass();
                        return new uba(g88Var8.f(new g12(executorService, ah6Var, 1)), g88Var8.e);
                    case 8:
                        g88 g88Var9 = this.b;
                        w34.y();
                        c88 c88Var9 = g88Var9.b;
                        return new uba(g88Var9.f(new dx5((ExecutorService) c88Var9.f417i.b, c88Var9.j, c88Var9.a, 0)), g88Var9.e);
                    case 9:
                        g88 g88Var10 = this.b;
                        c88 c88Var10 = g88Var10.b;
                        ExecutorService executorService2 = (ExecutorService) c88Var10.f417i.b;
                        ah6 ah6Var2 = c88Var10.j;
                        executorService2.getClass();
                        ah6Var2.getClass();
                        return g88Var10.e(new g12(executorService2, ah6Var2, 1), new kca[]{new gx5((ExecutorService) c88Var10.f417i.b, c88Var10.j, c88Var10.a)});
                    case 10:
                        g88 g88Var11 = this.b;
                        c88 c88Var11 = g88Var11.b;
                        return g88Var11.d(new nx5((ExecutorService) c88Var11.f417i.b, c88Var11.a, 1));
                    case 11:
                        g88 g88Var12 = this.b;
                        c88 c88Var12 = g88Var12.b;
                        ExecutorService executorService3 = (ExecutorService) c88Var12.f417i.b;
                        ah6 ah6Var3 = c88Var12.j;
                        ContentResolver contentResolver2 = c88Var12.a;
                        dx5 dx5Var = new dx5(executorService3, ah6Var3, contentResolver2, 0);
                        ExecutorService executorService4 = (ExecutorService) c88Var12.f417i.b;
                        return g88Var12.e(dx5Var, new kca[]{new ex5(executorService4, ah6Var3, contentResolver2), new gx5(executorService4, ah6Var3, contentResolver2)});
                    case 12:
                        g88 g88Var13 = this.b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        c88 c88Var13 = g88Var13.b;
                        return g88Var13.d(new nx5((ExecutorService) c88Var13.f417i.d, c88Var13.a, 0));
                    case 13:
                        g88 g88Var14 = this.b;
                        c88 c88Var14 = g88Var14.b;
                        return g88Var14.e(new dx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a, 1), new kca[]{new gx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a)});
                    case 14:
                        g88 g88Var15 = this.b;
                        c88 c88Var15 = g88Var15.b;
                        return g88Var15.e(new ax5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.b), new kca[]{new gx5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.a)});
                    case 15:
                        g88 g88Var16 = this.b;
                        c88 c88Var16 = g88Var16.b;
                        return g88Var16.e(new ax5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.c), new kca[]{new gx5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.a)});
                    case 16:
                        g88 g88Var17 = this.b;
                        c88 c88Var17 = g88Var17.b;
                        ah6 ah6Var4 = c88Var17.j;
                        cw8 cw8Var2 = new cw8((ExecutorService) c88Var17.f417i.d, ah6Var4, new eg(new g12(ty0.a, ah6Var4, 0), 0), true, g88Var17.f2838h);
                        w34.y();
                        return g88Var17.d(new c42(c88Var17.d, (ExecutorService) c88Var17.f417i.c, c88Var17.e, c88Var17.f, c88Var17.g, c88Var17.f416h, cw8Var2, c88Var17.q, c88Var17.p));
                    default:
                        g88 g88Var18 = this.b;
                        w34.y();
                        Object value5 = g88Var18.s.getValue();
                        value5.getClass();
                        return new eg((a88) value5);
                }
            }
        });
        final int i7 = 4;
        this.p = a.b(new Function0(this) { // from class: f88
            public final /* synthetic */ g88 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws Throwable {
                cw8 cw8Var;
                switch (i7) {
                    case 0:
                        g88 g88Var = this.b;
                        w34.y();
                        Object value = g88Var.o.getValue();
                        value.getClass();
                        return new eg((a88) value);
                    case 1:
                        g88 g88Var2 = this.b;
                        w34.y();
                        Object value2 = g88Var2.t.getValue();
                        value2.getClass();
                        return new eg((a88) value2);
                    case 2:
                        g88 g88Var3 = this.b;
                        w34.y();
                        a88 a88Var = (a88) g88Var3.q.getValue();
                        a88Var.getClass();
                        w34.y();
                        c88 c88Var2 = g88Var3.b;
                        return g88Var3.d(new c42(c88Var2.d, (ExecutorService) c88Var2.f417i.c, c88Var2.e, c88Var2.f, c88Var2.g, c88Var2.f416h, a88Var, c88Var2.q, c88Var2.p));
                    case 3:
                        g88 g88Var4 = this.b;
                        w34.y();
                        c88 c88Var3 = g88Var4.b;
                        a88 a88Var2 = (a88) g88Var4.q.getValue();
                        ee6 ee6Var2 = g88Var4.e;
                        c88Var3.getClass();
                        return new uba(a88Var2, ee6Var2);
                    case 4:
                        g88 g88Var5 = this.b;
                        w34.y();
                        c88 c88Var4 = g88Var5.b;
                        Object value3 = g88Var5.o.getValue();
                        value3.getClass();
                        c88Var4.getClass();
                        return new eg((a88) value3, 2);
                    case 5:
                        g88 g88Var6 = this.b;
                        w34.y();
                        sa2 sa2Var2 = g88Var6.c;
                        synchronized (g88Var6) {
                            try {
                                sa2Var2.getClass();
                                w34.y();
                                c88 c88Var5 = g88Var6.b;
                                eg egVar = new eg(g88Var6.f(new ov2(c88Var5.j, 2, c88Var5.d, sa2Var2)), 0);
                                c88 c88Var6 = g88Var6.b;
                                cw8Var = new cw8((ExecutorService) c88Var6.f417i.d, c88Var6.j, egVar, g88Var6.d && g88Var6.f != DownsampleMode.NEVER, g88Var6.f2838h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return cw8Var;
                    case 6:
                        g88 g88Var7 = this.b;
                        w34.y();
                        c88 c88Var7 = g88Var7.b;
                        Object value4 = g88Var7.s.getValue();
                        value4.getClass();
                        c88Var7.getClass();
                        return new eg((a88) value4, 2);
                    case 7:
                        g88 g88Var8 = this.b;
                        w34.y();
                        c88 c88Var8 = g88Var8.b;
                        ExecutorService executorService = (ExecutorService) c88Var8.f417i.b;
                        ah6 ah6Var = c88Var8.j;
                        executorService.getClass();
                        ah6Var.getClass();
                        return new uba(g88Var8.f(new g12(executorService, ah6Var, 1)), g88Var8.e);
                    case 8:
                        g88 g88Var9 = this.b;
                        w34.y();
                        c88 c88Var9 = g88Var9.b;
                        return new uba(g88Var9.f(new dx5((ExecutorService) c88Var9.f417i.b, c88Var9.j, c88Var9.a, 0)), g88Var9.e);
                    case 9:
                        g88 g88Var10 = this.b;
                        c88 c88Var10 = g88Var10.b;
                        ExecutorService executorService2 = (ExecutorService) c88Var10.f417i.b;
                        ah6 ah6Var2 = c88Var10.j;
                        executorService2.getClass();
                        ah6Var2.getClass();
                        return g88Var10.e(new g12(executorService2, ah6Var2, 1), new kca[]{new gx5((ExecutorService) c88Var10.f417i.b, c88Var10.j, c88Var10.a)});
                    case 10:
                        g88 g88Var11 = this.b;
                        c88 c88Var11 = g88Var11.b;
                        return g88Var11.d(new nx5((ExecutorService) c88Var11.f417i.b, c88Var11.a, 1));
                    case 11:
                        g88 g88Var12 = this.b;
                        c88 c88Var12 = g88Var12.b;
                        ExecutorService executorService3 = (ExecutorService) c88Var12.f417i.b;
                        ah6 ah6Var3 = c88Var12.j;
                        ContentResolver contentResolver2 = c88Var12.a;
                        dx5 dx5Var = new dx5(executorService3, ah6Var3, contentResolver2, 0);
                        ExecutorService executorService4 = (ExecutorService) c88Var12.f417i.b;
                        return g88Var12.e(dx5Var, new kca[]{new ex5(executorService4, ah6Var3, contentResolver2), new gx5(executorService4, ah6Var3, contentResolver2)});
                    case 12:
                        g88 g88Var13 = this.b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        c88 c88Var13 = g88Var13.b;
                        return g88Var13.d(new nx5((ExecutorService) c88Var13.f417i.d, c88Var13.a, 0));
                    case 13:
                        g88 g88Var14 = this.b;
                        c88 c88Var14 = g88Var14.b;
                        return g88Var14.e(new dx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a, 1), new kca[]{new gx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a)});
                    case 14:
                        g88 g88Var15 = this.b;
                        c88 c88Var15 = g88Var15.b;
                        return g88Var15.e(new ax5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.b), new kca[]{new gx5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.a)});
                    case 15:
                        g88 g88Var16 = this.b;
                        c88 c88Var16 = g88Var16.b;
                        return g88Var16.e(new ax5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.c), new kca[]{new gx5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.a)});
                    case 16:
                        g88 g88Var17 = this.b;
                        c88 c88Var17 = g88Var17.b;
                        ah6 ah6Var4 = c88Var17.j;
                        cw8 cw8Var2 = new cw8((ExecutorService) c88Var17.f417i.d, ah6Var4, new eg(new g12(ty0.a, ah6Var4, 0), 0), true, g88Var17.f2838h);
                        w34.y();
                        return g88Var17.d(new c42(c88Var17.d, (ExecutorService) c88Var17.f417i.c, c88Var17.e, c88Var17.f, c88Var17.g, c88Var17.f416h, cw8Var2, c88Var17.q, c88Var17.p));
                    default:
                        g88 g88Var18 = this.b;
                        w34.y();
                        Object value5 = g88Var18.s.getValue();
                        value5.getClass();
                        return new eg((a88) value5);
                }
            }
        });
        final int i8 = 5;
        this.q = a.b(new Function0(this) { // from class: f88
            public final /* synthetic */ g88 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws Throwable {
                cw8 cw8Var;
                switch (i8) {
                    case 0:
                        g88 g88Var = this.b;
                        w34.y();
                        Object value = g88Var.o.getValue();
                        value.getClass();
                        return new eg((a88) value);
                    case 1:
                        g88 g88Var2 = this.b;
                        w34.y();
                        Object value2 = g88Var2.t.getValue();
                        value2.getClass();
                        return new eg((a88) value2);
                    case 2:
                        g88 g88Var3 = this.b;
                        w34.y();
                        a88 a88Var = (a88) g88Var3.q.getValue();
                        a88Var.getClass();
                        w34.y();
                        c88 c88Var2 = g88Var3.b;
                        return g88Var3.d(new c42(c88Var2.d, (ExecutorService) c88Var2.f417i.c, c88Var2.e, c88Var2.f, c88Var2.g, c88Var2.f416h, a88Var, c88Var2.q, c88Var2.p));
                    case 3:
                        g88 g88Var4 = this.b;
                        w34.y();
                        c88 c88Var3 = g88Var4.b;
                        a88 a88Var2 = (a88) g88Var4.q.getValue();
                        ee6 ee6Var2 = g88Var4.e;
                        c88Var3.getClass();
                        return new uba(a88Var2, ee6Var2);
                    case 4:
                        g88 g88Var5 = this.b;
                        w34.y();
                        c88 c88Var4 = g88Var5.b;
                        Object value3 = g88Var5.o.getValue();
                        value3.getClass();
                        c88Var4.getClass();
                        return new eg((a88) value3, 2);
                    case 5:
                        g88 g88Var6 = this.b;
                        w34.y();
                        sa2 sa2Var2 = g88Var6.c;
                        synchronized (g88Var6) {
                            try {
                                sa2Var2.getClass();
                                w34.y();
                                c88 c88Var5 = g88Var6.b;
                                eg egVar = new eg(g88Var6.f(new ov2(c88Var5.j, 2, c88Var5.d, sa2Var2)), 0);
                                c88 c88Var6 = g88Var6.b;
                                cw8Var = new cw8((ExecutorService) c88Var6.f417i.d, c88Var6.j, egVar, g88Var6.d && g88Var6.f != DownsampleMode.NEVER, g88Var6.f2838h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return cw8Var;
                    case 6:
                        g88 g88Var7 = this.b;
                        w34.y();
                        c88 c88Var7 = g88Var7.b;
                        Object value4 = g88Var7.s.getValue();
                        value4.getClass();
                        c88Var7.getClass();
                        return new eg((a88) value4, 2);
                    case 7:
                        g88 g88Var8 = this.b;
                        w34.y();
                        c88 c88Var8 = g88Var8.b;
                        ExecutorService executorService = (ExecutorService) c88Var8.f417i.b;
                        ah6 ah6Var = c88Var8.j;
                        executorService.getClass();
                        ah6Var.getClass();
                        return new uba(g88Var8.f(new g12(executorService, ah6Var, 1)), g88Var8.e);
                    case 8:
                        g88 g88Var9 = this.b;
                        w34.y();
                        c88 c88Var9 = g88Var9.b;
                        return new uba(g88Var9.f(new dx5((ExecutorService) c88Var9.f417i.b, c88Var9.j, c88Var9.a, 0)), g88Var9.e);
                    case 9:
                        g88 g88Var10 = this.b;
                        c88 c88Var10 = g88Var10.b;
                        ExecutorService executorService2 = (ExecutorService) c88Var10.f417i.b;
                        ah6 ah6Var2 = c88Var10.j;
                        executorService2.getClass();
                        ah6Var2.getClass();
                        return g88Var10.e(new g12(executorService2, ah6Var2, 1), new kca[]{new gx5((ExecutorService) c88Var10.f417i.b, c88Var10.j, c88Var10.a)});
                    case 10:
                        g88 g88Var11 = this.b;
                        c88 c88Var11 = g88Var11.b;
                        return g88Var11.d(new nx5((ExecutorService) c88Var11.f417i.b, c88Var11.a, 1));
                    case 11:
                        g88 g88Var12 = this.b;
                        c88 c88Var12 = g88Var12.b;
                        ExecutorService executorService3 = (ExecutorService) c88Var12.f417i.b;
                        ah6 ah6Var3 = c88Var12.j;
                        ContentResolver contentResolver2 = c88Var12.a;
                        dx5 dx5Var = new dx5(executorService3, ah6Var3, contentResolver2, 0);
                        ExecutorService executorService4 = (ExecutorService) c88Var12.f417i.b;
                        return g88Var12.e(dx5Var, new kca[]{new ex5(executorService4, ah6Var3, contentResolver2), new gx5(executorService4, ah6Var3, contentResolver2)});
                    case 12:
                        g88 g88Var13 = this.b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        c88 c88Var13 = g88Var13.b;
                        return g88Var13.d(new nx5((ExecutorService) c88Var13.f417i.d, c88Var13.a, 0));
                    case 13:
                        g88 g88Var14 = this.b;
                        c88 c88Var14 = g88Var14.b;
                        return g88Var14.e(new dx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a, 1), new kca[]{new gx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a)});
                    case 14:
                        g88 g88Var15 = this.b;
                        c88 c88Var15 = g88Var15.b;
                        return g88Var15.e(new ax5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.b), new kca[]{new gx5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.a)});
                    case 15:
                        g88 g88Var16 = this.b;
                        c88 c88Var16 = g88Var16.b;
                        return g88Var16.e(new ax5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.c), new kca[]{new gx5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.a)});
                    case 16:
                        g88 g88Var17 = this.b;
                        c88 c88Var17 = g88Var17.b;
                        ah6 ah6Var4 = c88Var17.j;
                        cw8 cw8Var2 = new cw8((ExecutorService) c88Var17.f417i.d, ah6Var4, new eg(new g12(ty0.a, ah6Var4, 0), 0), true, g88Var17.f2838h);
                        w34.y();
                        return g88Var17.d(new c42(c88Var17.d, (ExecutorService) c88Var17.f417i.c, c88Var17.e, c88Var17.f, c88Var17.g, c88Var17.f416h, cw8Var2, c88Var17.q, c88Var17.p));
                    default:
                        g88 g88Var18 = this.b;
                        w34.y();
                        Object value5 = g88Var18.s.getValue();
                        value5.getClass();
                        return new eg((a88) value5);
                }
            }
        });
        final int i9 = 6;
        this.r = a.b(new Function0(this) { // from class: f88
            public final /* synthetic */ g88 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws Throwable {
                cw8 cw8Var;
                switch (i9) {
                    case 0:
                        g88 g88Var = this.b;
                        w34.y();
                        Object value = g88Var.o.getValue();
                        value.getClass();
                        return new eg((a88) value);
                    case 1:
                        g88 g88Var2 = this.b;
                        w34.y();
                        Object value2 = g88Var2.t.getValue();
                        value2.getClass();
                        return new eg((a88) value2);
                    case 2:
                        g88 g88Var3 = this.b;
                        w34.y();
                        a88 a88Var = (a88) g88Var3.q.getValue();
                        a88Var.getClass();
                        w34.y();
                        c88 c88Var2 = g88Var3.b;
                        return g88Var3.d(new c42(c88Var2.d, (ExecutorService) c88Var2.f417i.c, c88Var2.e, c88Var2.f, c88Var2.g, c88Var2.f416h, a88Var, c88Var2.q, c88Var2.p));
                    case 3:
                        g88 g88Var4 = this.b;
                        w34.y();
                        c88 c88Var3 = g88Var4.b;
                        a88 a88Var2 = (a88) g88Var4.q.getValue();
                        ee6 ee6Var2 = g88Var4.e;
                        c88Var3.getClass();
                        return new uba(a88Var2, ee6Var2);
                    case 4:
                        g88 g88Var5 = this.b;
                        w34.y();
                        c88 c88Var4 = g88Var5.b;
                        Object value3 = g88Var5.o.getValue();
                        value3.getClass();
                        c88Var4.getClass();
                        return new eg((a88) value3, 2);
                    case 5:
                        g88 g88Var6 = this.b;
                        w34.y();
                        sa2 sa2Var2 = g88Var6.c;
                        synchronized (g88Var6) {
                            try {
                                sa2Var2.getClass();
                                w34.y();
                                c88 c88Var5 = g88Var6.b;
                                eg egVar = new eg(g88Var6.f(new ov2(c88Var5.j, 2, c88Var5.d, sa2Var2)), 0);
                                c88 c88Var6 = g88Var6.b;
                                cw8Var = new cw8((ExecutorService) c88Var6.f417i.d, c88Var6.j, egVar, g88Var6.d && g88Var6.f != DownsampleMode.NEVER, g88Var6.f2838h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return cw8Var;
                    case 6:
                        g88 g88Var7 = this.b;
                        w34.y();
                        c88 c88Var7 = g88Var7.b;
                        Object value4 = g88Var7.s.getValue();
                        value4.getClass();
                        c88Var7.getClass();
                        return new eg((a88) value4, 2);
                    case 7:
                        g88 g88Var8 = this.b;
                        w34.y();
                        c88 c88Var8 = g88Var8.b;
                        ExecutorService executorService = (ExecutorService) c88Var8.f417i.b;
                        ah6 ah6Var = c88Var8.j;
                        executorService.getClass();
                        ah6Var.getClass();
                        return new uba(g88Var8.f(new g12(executorService, ah6Var, 1)), g88Var8.e);
                    case 8:
                        g88 g88Var9 = this.b;
                        w34.y();
                        c88 c88Var9 = g88Var9.b;
                        return new uba(g88Var9.f(new dx5((ExecutorService) c88Var9.f417i.b, c88Var9.j, c88Var9.a, 0)), g88Var9.e);
                    case 9:
                        g88 g88Var10 = this.b;
                        c88 c88Var10 = g88Var10.b;
                        ExecutorService executorService2 = (ExecutorService) c88Var10.f417i.b;
                        ah6 ah6Var2 = c88Var10.j;
                        executorService2.getClass();
                        ah6Var2.getClass();
                        return g88Var10.e(new g12(executorService2, ah6Var2, 1), new kca[]{new gx5((ExecutorService) c88Var10.f417i.b, c88Var10.j, c88Var10.a)});
                    case 10:
                        g88 g88Var11 = this.b;
                        c88 c88Var11 = g88Var11.b;
                        return g88Var11.d(new nx5((ExecutorService) c88Var11.f417i.b, c88Var11.a, 1));
                    case 11:
                        g88 g88Var12 = this.b;
                        c88 c88Var12 = g88Var12.b;
                        ExecutorService executorService3 = (ExecutorService) c88Var12.f417i.b;
                        ah6 ah6Var3 = c88Var12.j;
                        ContentResolver contentResolver2 = c88Var12.a;
                        dx5 dx5Var = new dx5(executorService3, ah6Var3, contentResolver2, 0);
                        ExecutorService executorService4 = (ExecutorService) c88Var12.f417i.b;
                        return g88Var12.e(dx5Var, new kca[]{new ex5(executorService4, ah6Var3, contentResolver2), new gx5(executorService4, ah6Var3, contentResolver2)});
                    case 12:
                        g88 g88Var13 = this.b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        c88 c88Var13 = g88Var13.b;
                        return g88Var13.d(new nx5((ExecutorService) c88Var13.f417i.d, c88Var13.a, 0));
                    case 13:
                        g88 g88Var14 = this.b;
                        c88 c88Var14 = g88Var14.b;
                        return g88Var14.e(new dx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a, 1), new kca[]{new gx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a)});
                    case 14:
                        g88 g88Var15 = this.b;
                        c88 c88Var15 = g88Var15.b;
                        return g88Var15.e(new ax5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.b), new kca[]{new gx5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.a)});
                    case 15:
                        g88 g88Var16 = this.b;
                        c88 c88Var16 = g88Var16.b;
                        return g88Var16.e(new ax5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.c), new kca[]{new gx5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.a)});
                    case 16:
                        g88 g88Var17 = this.b;
                        c88 c88Var17 = g88Var17.b;
                        ah6 ah6Var4 = c88Var17.j;
                        cw8 cw8Var2 = new cw8((ExecutorService) c88Var17.f417i.d, ah6Var4, new eg(new g12(ty0.a, ah6Var4, 0), 0), true, g88Var17.f2838h);
                        w34.y();
                        return g88Var17.d(new c42(c88Var17.d, (ExecutorService) c88Var17.f417i.c, c88Var17.e, c88Var17.f, c88Var17.g, c88Var17.f416h, cw8Var2, c88Var17.q, c88Var17.p));
                    default:
                        g88 g88Var18 = this.b;
                        w34.y();
                        Object value5 = g88Var18.s.getValue();
                        value5.getClass();
                        return new eg((a88) value5);
                }
            }
        });
        final int i10 = 7;
        this.s = a.b(new Function0(this) { // from class: f88
            public final /* synthetic */ g88 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws Throwable {
                cw8 cw8Var;
                switch (i10) {
                    case 0:
                        g88 g88Var = this.b;
                        w34.y();
                        Object value = g88Var.o.getValue();
                        value.getClass();
                        return new eg((a88) value);
                    case 1:
                        g88 g88Var2 = this.b;
                        w34.y();
                        Object value2 = g88Var2.t.getValue();
                        value2.getClass();
                        return new eg((a88) value2);
                    case 2:
                        g88 g88Var3 = this.b;
                        w34.y();
                        a88 a88Var = (a88) g88Var3.q.getValue();
                        a88Var.getClass();
                        w34.y();
                        c88 c88Var2 = g88Var3.b;
                        return g88Var3.d(new c42(c88Var2.d, (ExecutorService) c88Var2.f417i.c, c88Var2.e, c88Var2.f, c88Var2.g, c88Var2.f416h, a88Var, c88Var2.q, c88Var2.p));
                    case 3:
                        g88 g88Var4 = this.b;
                        w34.y();
                        c88 c88Var3 = g88Var4.b;
                        a88 a88Var2 = (a88) g88Var4.q.getValue();
                        ee6 ee6Var2 = g88Var4.e;
                        c88Var3.getClass();
                        return new uba(a88Var2, ee6Var2);
                    case 4:
                        g88 g88Var5 = this.b;
                        w34.y();
                        c88 c88Var4 = g88Var5.b;
                        Object value3 = g88Var5.o.getValue();
                        value3.getClass();
                        c88Var4.getClass();
                        return new eg((a88) value3, 2);
                    case 5:
                        g88 g88Var6 = this.b;
                        w34.y();
                        sa2 sa2Var2 = g88Var6.c;
                        synchronized (g88Var6) {
                            try {
                                sa2Var2.getClass();
                                w34.y();
                                c88 c88Var5 = g88Var6.b;
                                eg egVar = new eg(g88Var6.f(new ov2(c88Var5.j, 2, c88Var5.d, sa2Var2)), 0);
                                c88 c88Var6 = g88Var6.b;
                                cw8Var = new cw8((ExecutorService) c88Var6.f417i.d, c88Var6.j, egVar, g88Var6.d && g88Var6.f != DownsampleMode.NEVER, g88Var6.f2838h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return cw8Var;
                    case 6:
                        g88 g88Var7 = this.b;
                        w34.y();
                        c88 c88Var7 = g88Var7.b;
                        Object value4 = g88Var7.s.getValue();
                        value4.getClass();
                        c88Var7.getClass();
                        return new eg((a88) value4, 2);
                    case 7:
                        g88 g88Var8 = this.b;
                        w34.y();
                        c88 c88Var8 = g88Var8.b;
                        ExecutorService executorService = (ExecutorService) c88Var8.f417i.b;
                        ah6 ah6Var = c88Var8.j;
                        executorService.getClass();
                        ah6Var.getClass();
                        return new uba(g88Var8.f(new g12(executorService, ah6Var, 1)), g88Var8.e);
                    case 8:
                        g88 g88Var9 = this.b;
                        w34.y();
                        c88 c88Var9 = g88Var9.b;
                        return new uba(g88Var9.f(new dx5((ExecutorService) c88Var9.f417i.b, c88Var9.j, c88Var9.a, 0)), g88Var9.e);
                    case 9:
                        g88 g88Var10 = this.b;
                        c88 c88Var10 = g88Var10.b;
                        ExecutorService executorService2 = (ExecutorService) c88Var10.f417i.b;
                        ah6 ah6Var2 = c88Var10.j;
                        executorService2.getClass();
                        ah6Var2.getClass();
                        return g88Var10.e(new g12(executorService2, ah6Var2, 1), new kca[]{new gx5((ExecutorService) c88Var10.f417i.b, c88Var10.j, c88Var10.a)});
                    case 10:
                        g88 g88Var11 = this.b;
                        c88 c88Var11 = g88Var11.b;
                        return g88Var11.d(new nx5((ExecutorService) c88Var11.f417i.b, c88Var11.a, 1));
                    case 11:
                        g88 g88Var12 = this.b;
                        c88 c88Var12 = g88Var12.b;
                        ExecutorService executorService3 = (ExecutorService) c88Var12.f417i.b;
                        ah6 ah6Var3 = c88Var12.j;
                        ContentResolver contentResolver2 = c88Var12.a;
                        dx5 dx5Var = new dx5(executorService3, ah6Var3, contentResolver2, 0);
                        ExecutorService executorService4 = (ExecutorService) c88Var12.f417i.b;
                        return g88Var12.e(dx5Var, new kca[]{new ex5(executorService4, ah6Var3, contentResolver2), new gx5(executorService4, ah6Var3, contentResolver2)});
                    case 12:
                        g88 g88Var13 = this.b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        c88 c88Var13 = g88Var13.b;
                        return g88Var13.d(new nx5((ExecutorService) c88Var13.f417i.d, c88Var13.a, 0));
                    case 13:
                        g88 g88Var14 = this.b;
                        c88 c88Var14 = g88Var14.b;
                        return g88Var14.e(new dx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a, 1), new kca[]{new gx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a)});
                    case 14:
                        g88 g88Var15 = this.b;
                        c88 c88Var15 = g88Var15.b;
                        return g88Var15.e(new ax5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.b), new kca[]{new gx5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.a)});
                    case 15:
                        g88 g88Var16 = this.b;
                        c88 c88Var16 = g88Var16.b;
                        return g88Var16.e(new ax5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.c), new kca[]{new gx5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.a)});
                    case 16:
                        g88 g88Var17 = this.b;
                        c88 c88Var17 = g88Var17.b;
                        ah6 ah6Var4 = c88Var17.j;
                        cw8 cw8Var2 = new cw8((ExecutorService) c88Var17.f417i.d, ah6Var4, new eg(new g12(ty0.a, ah6Var4, 0), 0), true, g88Var17.f2838h);
                        w34.y();
                        return g88Var17.d(new c42(c88Var17.d, (ExecutorService) c88Var17.f417i.c, c88Var17.e, c88Var17.f, c88Var17.g, c88Var17.f416h, cw8Var2, c88Var17.q, c88Var17.p));
                    default:
                        g88 g88Var18 = this.b;
                        w34.y();
                        Object value5 = g88Var18.s.getValue();
                        value5.getClass();
                        return new eg((a88) value5);
                }
            }
        });
        final int i11 = 8;
        this.t = a.b(new Function0(this) { // from class: f88
            public final /* synthetic */ g88 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws Throwable {
                cw8 cw8Var;
                switch (i11) {
                    case 0:
                        g88 g88Var = this.b;
                        w34.y();
                        Object value = g88Var.o.getValue();
                        value.getClass();
                        return new eg((a88) value);
                    case 1:
                        g88 g88Var2 = this.b;
                        w34.y();
                        Object value2 = g88Var2.t.getValue();
                        value2.getClass();
                        return new eg((a88) value2);
                    case 2:
                        g88 g88Var3 = this.b;
                        w34.y();
                        a88 a88Var = (a88) g88Var3.q.getValue();
                        a88Var.getClass();
                        w34.y();
                        c88 c88Var2 = g88Var3.b;
                        return g88Var3.d(new c42(c88Var2.d, (ExecutorService) c88Var2.f417i.c, c88Var2.e, c88Var2.f, c88Var2.g, c88Var2.f416h, a88Var, c88Var2.q, c88Var2.p));
                    case 3:
                        g88 g88Var4 = this.b;
                        w34.y();
                        c88 c88Var3 = g88Var4.b;
                        a88 a88Var2 = (a88) g88Var4.q.getValue();
                        ee6 ee6Var2 = g88Var4.e;
                        c88Var3.getClass();
                        return new uba(a88Var2, ee6Var2);
                    case 4:
                        g88 g88Var5 = this.b;
                        w34.y();
                        c88 c88Var4 = g88Var5.b;
                        Object value3 = g88Var5.o.getValue();
                        value3.getClass();
                        c88Var4.getClass();
                        return new eg((a88) value3, 2);
                    case 5:
                        g88 g88Var6 = this.b;
                        w34.y();
                        sa2 sa2Var2 = g88Var6.c;
                        synchronized (g88Var6) {
                            try {
                                sa2Var2.getClass();
                                w34.y();
                                c88 c88Var5 = g88Var6.b;
                                eg egVar = new eg(g88Var6.f(new ov2(c88Var5.j, 2, c88Var5.d, sa2Var2)), 0);
                                c88 c88Var6 = g88Var6.b;
                                cw8Var = new cw8((ExecutorService) c88Var6.f417i.d, c88Var6.j, egVar, g88Var6.d && g88Var6.f != DownsampleMode.NEVER, g88Var6.f2838h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return cw8Var;
                    case 6:
                        g88 g88Var7 = this.b;
                        w34.y();
                        c88 c88Var7 = g88Var7.b;
                        Object value4 = g88Var7.s.getValue();
                        value4.getClass();
                        c88Var7.getClass();
                        return new eg((a88) value4, 2);
                    case 7:
                        g88 g88Var8 = this.b;
                        w34.y();
                        c88 c88Var8 = g88Var8.b;
                        ExecutorService executorService = (ExecutorService) c88Var8.f417i.b;
                        ah6 ah6Var = c88Var8.j;
                        executorService.getClass();
                        ah6Var.getClass();
                        return new uba(g88Var8.f(new g12(executorService, ah6Var, 1)), g88Var8.e);
                    case 8:
                        g88 g88Var9 = this.b;
                        w34.y();
                        c88 c88Var9 = g88Var9.b;
                        return new uba(g88Var9.f(new dx5((ExecutorService) c88Var9.f417i.b, c88Var9.j, c88Var9.a, 0)), g88Var9.e);
                    case 9:
                        g88 g88Var10 = this.b;
                        c88 c88Var10 = g88Var10.b;
                        ExecutorService executorService2 = (ExecutorService) c88Var10.f417i.b;
                        ah6 ah6Var2 = c88Var10.j;
                        executorService2.getClass();
                        ah6Var2.getClass();
                        return g88Var10.e(new g12(executorService2, ah6Var2, 1), new kca[]{new gx5((ExecutorService) c88Var10.f417i.b, c88Var10.j, c88Var10.a)});
                    case 10:
                        g88 g88Var11 = this.b;
                        c88 c88Var11 = g88Var11.b;
                        return g88Var11.d(new nx5((ExecutorService) c88Var11.f417i.b, c88Var11.a, 1));
                    case 11:
                        g88 g88Var12 = this.b;
                        c88 c88Var12 = g88Var12.b;
                        ExecutorService executorService3 = (ExecutorService) c88Var12.f417i.b;
                        ah6 ah6Var3 = c88Var12.j;
                        ContentResolver contentResolver2 = c88Var12.a;
                        dx5 dx5Var = new dx5(executorService3, ah6Var3, contentResolver2, 0);
                        ExecutorService executorService4 = (ExecutorService) c88Var12.f417i.b;
                        return g88Var12.e(dx5Var, new kca[]{new ex5(executorService4, ah6Var3, contentResolver2), new gx5(executorService4, ah6Var3, contentResolver2)});
                    case 12:
                        g88 g88Var13 = this.b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        c88 c88Var13 = g88Var13.b;
                        return g88Var13.d(new nx5((ExecutorService) c88Var13.f417i.d, c88Var13.a, 0));
                    case 13:
                        g88 g88Var14 = this.b;
                        c88 c88Var14 = g88Var14.b;
                        return g88Var14.e(new dx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a, 1), new kca[]{new gx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a)});
                    case 14:
                        g88 g88Var15 = this.b;
                        c88 c88Var15 = g88Var15.b;
                        return g88Var15.e(new ax5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.b), new kca[]{new gx5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.a)});
                    case 15:
                        g88 g88Var16 = this.b;
                        c88 c88Var16 = g88Var16.b;
                        return g88Var16.e(new ax5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.c), new kca[]{new gx5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.a)});
                    case 16:
                        g88 g88Var17 = this.b;
                        c88 c88Var17 = g88Var17.b;
                        ah6 ah6Var4 = c88Var17.j;
                        cw8 cw8Var2 = new cw8((ExecutorService) c88Var17.f417i.d, ah6Var4, new eg(new g12(ty0.a, ah6Var4, 0), 0), true, g88Var17.f2838h);
                        w34.y();
                        return g88Var17.d(new c42(c88Var17.d, (ExecutorService) c88Var17.f417i.c, c88Var17.e, c88Var17.f, c88Var17.g, c88Var17.f416h, cw8Var2, c88Var17.q, c88Var17.p));
                    default:
                        g88 g88Var18 = this.b;
                        w34.y();
                        Object value5 = g88Var18.s.getValue();
                        value5.getClass();
                        return new eg((a88) value5);
                }
            }
        });
        final int i12 = 9;
        this.u = a.b(new Function0(this) { // from class: f88
            public final /* synthetic */ g88 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws Throwable {
                cw8 cw8Var;
                switch (i12) {
                    case 0:
                        g88 g88Var = this.b;
                        w34.y();
                        Object value = g88Var.o.getValue();
                        value.getClass();
                        return new eg((a88) value);
                    case 1:
                        g88 g88Var2 = this.b;
                        w34.y();
                        Object value2 = g88Var2.t.getValue();
                        value2.getClass();
                        return new eg((a88) value2);
                    case 2:
                        g88 g88Var3 = this.b;
                        w34.y();
                        a88 a88Var = (a88) g88Var3.q.getValue();
                        a88Var.getClass();
                        w34.y();
                        c88 c88Var2 = g88Var3.b;
                        return g88Var3.d(new c42(c88Var2.d, (ExecutorService) c88Var2.f417i.c, c88Var2.e, c88Var2.f, c88Var2.g, c88Var2.f416h, a88Var, c88Var2.q, c88Var2.p));
                    case 3:
                        g88 g88Var4 = this.b;
                        w34.y();
                        c88 c88Var3 = g88Var4.b;
                        a88 a88Var2 = (a88) g88Var4.q.getValue();
                        ee6 ee6Var2 = g88Var4.e;
                        c88Var3.getClass();
                        return new uba(a88Var2, ee6Var2);
                    case 4:
                        g88 g88Var5 = this.b;
                        w34.y();
                        c88 c88Var4 = g88Var5.b;
                        Object value3 = g88Var5.o.getValue();
                        value3.getClass();
                        c88Var4.getClass();
                        return new eg((a88) value3, 2);
                    case 5:
                        g88 g88Var6 = this.b;
                        w34.y();
                        sa2 sa2Var2 = g88Var6.c;
                        synchronized (g88Var6) {
                            try {
                                sa2Var2.getClass();
                                w34.y();
                                c88 c88Var5 = g88Var6.b;
                                eg egVar = new eg(g88Var6.f(new ov2(c88Var5.j, 2, c88Var5.d, sa2Var2)), 0);
                                c88 c88Var6 = g88Var6.b;
                                cw8Var = new cw8((ExecutorService) c88Var6.f417i.d, c88Var6.j, egVar, g88Var6.d && g88Var6.f != DownsampleMode.NEVER, g88Var6.f2838h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return cw8Var;
                    case 6:
                        g88 g88Var7 = this.b;
                        w34.y();
                        c88 c88Var7 = g88Var7.b;
                        Object value4 = g88Var7.s.getValue();
                        value4.getClass();
                        c88Var7.getClass();
                        return new eg((a88) value4, 2);
                    case 7:
                        g88 g88Var8 = this.b;
                        w34.y();
                        c88 c88Var8 = g88Var8.b;
                        ExecutorService executorService = (ExecutorService) c88Var8.f417i.b;
                        ah6 ah6Var = c88Var8.j;
                        executorService.getClass();
                        ah6Var.getClass();
                        return new uba(g88Var8.f(new g12(executorService, ah6Var, 1)), g88Var8.e);
                    case 8:
                        g88 g88Var9 = this.b;
                        w34.y();
                        c88 c88Var9 = g88Var9.b;
                        return new uba(g88Var9.f(new dx5((ExecutorService) c88Var9.f417i.b, c88Var9.j, c88Var9.a, 0)), g88Var9.e);
                    case 9:
                        g88 g88Var10 = this.b;
                        c88 c88Var10 = g88Var10.b;
                        ExecutorService executorService2 = (ExecutorService) c88Var10.f417i.b;
                        ah6 ah6Var2 = c88Var10.j;
                        executorService2.getClass();
                        ah6Var2.getClass();
                        return g88Var10.e(new g12(executorService2, ah6Var2, 1), new kca[]{new gx5((ExecutorService) c88Var10.f417i.b, c88Var10.j, c88Var10.a)});
                    case 10:
                        g88 g88Var11 = this.b;
                        c88 c88Var11 = g88Var11.b;
                        return g88Var11.d(new nx5((ExecutorService) c88Var11.f417i.b, c88Var11.a, 1));
                    case 11:
                        g88 g88Var12 = this.b;
                        c88 c88Var12 = g88Var12.b;
                        ExecutorService executorService3 = (ExecutorService) c88Var12.f417i.b;
                        ah6 ah6Var3 = c88Var12.j;
                        ContentResolver contentResolver2 = c88Var12.a;
                        dx5 dx5Var = new dx5(executorService3, ah6Var3, contentResolver2, 0);
                        ExecutorService executorService4 = (ExecutorService) c88Var12.f417i.b;
                        return g88Var12.e(dx5Var, new kca[]{new ex5(executorService4, ah6Var3, contentResolver2), new gx5(executorService4, ah6Var3, contentResolver2)});
                    case 12:
                        g88 g88Var13 = this.b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        c88 c88Var13 = g88Var13.b;
                        return g88Var13.d(new nx5((ExecutorService) c88Var13.f417i.d, c88Var13.a, 0));
                    case 13:
                        g88 g88Var14 = this.b;
                        c88 c88Var14 = g88Var14.b;
                        return g88Var14.e(new dx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a, 1), new kca[]{new gx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a)});
                    case 14:
                        g88 g88Var15 = this.b;
                        c88 c88Var15 = g88Var15.b;
                        return g88Var15.e(new ax5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.b), new kca[]{new gx5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.a)});
                    case 15:
                        g88 g88Var16 = this.b;
                        c88 c88Var16 = g88Var16.b;
                        return g88Var16.e(new ax5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.c), new kca[]{new gx5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.a)});
                    case 16:
                        g88 g88Var17 = this.b;
                        c88 c88Var17 = g88Var17.b;
                        ah6 ah6Var4 = c88Var17.j;
                        cw8 cw8Var2 = new cw8((ExecutorService) c88Var17.f417i.d, ah6Var4, new eg(new g12(ty0.a, ah6Var4, 0), 0), true, g88Var17.f2838h);
                        w34.y();
                        return g88Var17.d(new c42(c88Var17.d, (ExecutorService) c88Var17.f417i.c, c88Var17.e, c88Var17.f, c88Var17.g, c88Var17.f416h, cw8Var2, c88Var17.q, c88Var17.p));
                    default:
                        g88 g88Var18 = this.b;
                        w34.y();
                        Object value5 = g88Var18.s.getValue();
                        value5.getClass();
                        return new eg((a88) value5);
                }
            }
        });
        final int i13 = 10;
        this.v = a.b(new Function0(this) { // from class: f88
            public final /* synthetic */ g88 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws Throwable {
                cw8 cw8Var;
                switch (i13) {
                    case 0:
                        g88 g88Var = this.b;
                        w34.y();
                        Object value = g88Var.o.getValue();
                        value.getClass();
                        return new eg((a88) value);
                    case 1:
                        g88 g88Var2 = this.b;
                        w34.y();
                        Object value2 = g88Var2.t.getValue();
                        value2.getClass();
                        return new eg((a88) value2);
                    case 2:
                        g88 g88Var3 = this.b;
                        w34.y();
                        a88 a88Var = (a88) g88Var3.q.getValue();
                        a88Var.getClass();
                        w34.y();
                        c88 c88Var2 = g88Var3.b;
                        return g88Var3.d(new c42(c88Var2.d, (ExecutorService) c88Var2.f417i.c, c88Var2.e, c88Var2.f, c88Var2.g, c88Var2.f416h, a88Var, c88Var2.q, c88Var2.p));
                    case 3:
                        g88 g88Var4 = this.b;
                        w34.y();
                        c88 c88Var3 = g88Var4.b;
                        a88 a88Var2 = (a88) g88Var4.q.getValue();
                        ee6 ee6Var2 = g88Var4.e;
                        c88Var3.getClass();
                        return new uba(a88Var2, ee6Var2);
                    case 4:
                        g88 g88Var5 = this.b;
                        w34.y();
                        c88 c88Var4 = g88Var5.b;
                        Object value3 = g88Var5.o.getValue();
                        value3.getClass();
                        c88Var4.getClass();
                        return new eg((a88) value3, 2);
                    case 5:
                        g88 g88Var6 = this.b;
                        w34.y();
                        sa2 sa2Var2 = g88Var6.c;
                        synchronized (g88Var6) {
                            try {
                                sa2Var2.getClass();
                                w34.y();
                                c88 c88Var5 = g88Var6.b;
                                eg egVar = new eg(g88Var6.f(new ov2(c88Var5.j, 2, c88Var5.d, sa2Var2)), 0);
                                c88 c88Var6 = g88Var6.b;
                                cw8Var = new cw8((ExecutorService) c88Var6.f417i.d, c88Var6.j, egVar, g88Var6.d && g88Var6.f != DownsampleMode.NEVER, g88Var6.f2838h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return cw8Var;
                    case 6:
                        g88 g88Var7 = this.b;
                        w34.y();
                        c88 c88Var7 = g88Var7.b;
                        Object value4 = g88Var7.s.getValue();
                        value4.getClass();
                        c88Var7.getClass();
                        return new eg((a88) value4, 2);
                    case 7:
                        g88 g88Var8 = this.b;
                        w34.y();
                        c88 c88Var8 = g88Var8.b;
                        ExecutorService executorService = (ExecutorService) c88Var8.f417i.b;
                        ah6 ah6Var = c88Var8.j;
                        executorService.getClass();
                        ah6Var.getClass();
                        return new uba(g88Var8.f(new g12(executorService, ah6Var, 1)), g88Var8.e);
                    case 8:
                        g88 g88Var9 = this.b;
                        w34.y();
                        c88 c88Var9 = g88Var9.b;
                        return new uba(g88Var9.f(new dx5((ExecutorService) c88Var9.f417i.b, c88Var9.j, c88Var9.a, 0)), g88Var9.e);
                    case 9:
                        g88 g88Var10 = this.b;
                        c88 c88Var10 = g88Var10.b;
                        ExecutorService executorService2 = (ExecutorService) c88Var10.f417i.b;
                        ah6 ah6Var2 = c88Var10.j;
                        executorService2.getClass();
                        ah6Var2.getClass();
                        return g88Var10.e(new g12(executorService2, ah6Var2, 1), new kca[]{new gx5((ExecutorService) c88Var10.f417i.b, c88Var10.j, c88Var10.a)});
                    case 10:
                        g88 g88Var11 = this.b;
                        c88 c88Var11 = g88Var11.b;
                        return g88Var11.d(new nx5((ExecutorService) c88Var11.f417i.b, c88Var11.a, 1));
                    case 11:
                        g88 g88Var12 = this.b;
                        c88 c88Var12 = g88Var12.b;
                        ExecutorService executorService3 = (ExecutorService) c88Var12.f417i.b;
                        ah6 ah6Var3 = c88Var12.j;
                        ContentResolver contentResolver2 = c88Var12.a;
                        dx5 dx5Var = new dx5(executorService3, ah6Var3, contentResolver2, 0);
                        ExecutorService executorService4 = (ExecutorService) c88Var12.f417i.b;
                        return g88Var12.e(dx5Var, new kca[]{new ex5(executorService4, ah6Var3, contentResolver2), new gx5(executorService4, ah6Var3, contentResolver2)});
                    case 12:
                        g88 g88Var13 = this.b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        c88 c88Var13 = g88Var13.b;
                        return g88Var13.d(new nx5((ExecutorService) c88Var13.f417i.d, c88Var13.a, 0));
                    case 13:
                        g88 g88Var14 = this.b;
                        c88 c88Var14 = g88Var14.b;
                        return g88Var14.e(new dx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a, 1), new kca[]{new gx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a)});
                    case 14:
                        g88 g88Var15 = this.b;
                        c88 c88Var15 = g88Var15.b;
                        return g88Var15.e(new ax5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.b), new kca[]{new gx5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.a)});
                    case 15:
                        g88 g88Var16 = this.b;
                        c88 c88Var16 = g88Var16.b;
                        return g88Var16.e(new ax5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.c), new kca[]{new gx5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.a)});
                    case 16:
                        g88 g88Var17 = this.b;
                        c88 c88Var17 = g88Var17.b;
                        ah6 ah6Var4 = c88Var17.j;
                        cw8 cw8Var2 = new cw8((ExecutorService) c88Var17.f417i.d, ah6Var4, new eg(new g12(ty0.a, ah6Var4, 0), 0), true, g88Var17.f2838h);
                        w34.y();
                        return g88Var17.d(new c42(c88Var17.d, (ExecutorService) c88Var17.f417i.c, c88Var17.e, c88Var17.f, c88Var17.g, c88Var17.f416h, cw8Var2, c88Var17.q, c88Var17.p));
                    default:
                        g88 g88Var18 = this.b;
                        w34.y();
                        Object value5 = g88Var18.s.getValue();
                        value5.getClass();
                        return new eg((a88) value5);
                }
            }
        });
        final int i14 = 11;
        this.w = a.b(new Function0(this) { // from class: f88
            public final /* synthetic */ g88 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws Throwable {
                cw8 cw8Var;
                switch (i14) {
                    case 0:
                        g88 g88Var = this.b;
                        w34.y();
                        Object value = g88Var.o.getValue();
                        value.getClass();
                        return new eg((a88) value);
                    case 1:
                        g88 g88Var2 = this.b;
                        w34.y();
                        Object value2 = g88Var2.t.getValue();
                        value2.getClass();
                        return new eg((a88) value2);
                    case 2:
                        g88 g88Var3 = this.b;
                        w34.y();
                        a88 a88Var = (a88) g88Var3.q.getValue();
                        a88Var.getClass();
                        w34.y();
                        c88 c88Var2 = g88Var3.b;
                        return g88Var3.d(new c42(c88Var2.d, (ExecutorService) c88Var2.f417i.c, c88Var2.e, c88Var2.f, c88Var2.g, c88Var2.f416h, a88Var, c88Var2.q, c88Var2.p));
                    case 3:
                        g88 g88Var4 = this.b;
                        w34.y();
                        c88 c88Var3 = g88Var4.b;
                        a88 a88Var2 = (a88) g88Var4.q.getValue();
                        ee6 ee6Var2 = g88Var4.e;
                        c88Var3.getClass();
                        return new uba(a88Var2, ee6Var2);
                    case 4:
                        g88 g88Var5 = this.b;
                        w34.y();
                        c88 c88Var4 = g88Var5.b;
                        Object value3 = g88Var5.o.getValue();
                        value3.getClass();
                        c88Var4.getClass();
                        return new eg((a88) value3, 2);
                    case 5:
                        g88 g88Var6 = this.b;
                        w34.y();
                        sa2 sa2Var2 = g88Var6.c;
                        synchronized (g88Var6) {
                            try {
                                sa2Var2.getClass();
                                w34.y();
                                c88 c88Var5 = g88Var6.b;
                                eg egVar = new eg(g88Var6.f(new ov2(c88Var5.j, 2, c88Var5.d, sa2Var2)), 0);
                                c88 c88Var6 = g88Var6.b;
                                cw8Var = new cw8((ExecutorService) c88Var6.f417i.d, c88Var6.j, egVar, g88Var6.d && g88Var6.f != DownsampleMode.NEVER, g88Var6.f2838h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return cw8Var;
                    case 6:
                        g88 g88Var7 = this.b;
                        w34.y();
                        c88 c88Var7 = g88Var7.b;
                        Object value4 = g88Var7.s.getValue();
                        value4.getClass();
                        c88Var7.getClass();
                        return new eg((a88) value4, 2);
                    case 7:
                        g88 g88Var8 = this.b;
                        w34.y();
                        c88 c88Var8 = g88Var8.b;
                        ExecutorService executorService = (ExecutorService) c88Var8.f417i.b;
                        ah6 ah6Var = c88Var8.j;
                        executorService.getClass();
                        ah6Var.getClass();
                        return new uba(g88Var8.f(new g12(executorService, ah6Var, 1)), g88Var8.e);
                    case 8:
                        g88 g88Var9 = this.b;
                        w34.y();
                        c88 c88Var9 = g88Var9.b;
                        return new uba(g88Var9.f(new dx5((ExecutorService) c88Var9.f417i.b, c88Var9.j, c88Var9.a, 0)), g88Var9.e);
                    case 9:
                        g88 g88Var10 = this.b;
                        c88 c88Var10 = g88Var10.b;
                        ExecutorService executorService2 = (ExecutorService) c88Var10.f417i.b;
                        ah6 ah6Var2 = c88Var10.j;
                        executorService2.getClass();
                        ah6Var2.getClass();
                        return g88Var10.e(new g12(executorService2, ah6Var2, 1), new kca[]{new gx5((ExecutorService) c88Var10.f417i.b, c88Var10.j, c88Var10.a)});
                    case 10:
                        g88 g88Var11 = this.b;
                        c88 c88Var11 = g88Var11.b;
                        return g88Var11.d(new nx5((ExecutorService) c88Var11.f417i.b, c88Var11.a, 1));
                    case 11:
                        g88 g88Var12 = this.b;
                        c88 c88Var12 = g88Var12.b;
                        ExecutorService executorService3 = (ExecutorService) c88Var12.f417i.b;
                        ah6 ah6Var3 = c88Var12.j;
                        ContentResolver contentResolver2 = c88Var12.a;
                        dx5 dx5Var = new dx5(executorService3, ah6Var3, contentResolver2, 0);
                        ExecutorService executorService4 = (ExecutorService) c88Var12.f417i.b;
                        return g88Var12.e(dx5Var, new kca[]{new ex5(executorService4, ah6Var3, contentResolver2), new gx5(executorService4, ah6Var3, contentResolver2)});
                    case 12:
                        g88 g88Var13 = this.b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        c88 c88Var13 = g88Var13.b;
                        return g88Var13.d(new nx5((ExecutorService) c88Var13.f417i.d, c88Var13.a, 0));
                    case 13:
                        g88 g88Var14 = this.b;
                        c88 c88Var14 = g88Var14.b;
                        return g88Var14.e(new dx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a, 1), new kca[]{new gx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a)});
                    case 14:
                        g88 g88Var15 = this.b;
                        c88 c88Var15 = g88Var15.b;
                        return g88Var15.e(new ax5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.b), new kca[]{new gx5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.a)});
                    case 15:
                        g88 g88Var16 = this.b;
                        c88 c88Var16 = g88Var16.b;
                        return g88Var16.e(new ax5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.c), new kca[]{new gx5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.a)});
                    case 16:
                        g88 g88Var17 = this.b;
                        c88 c88Var17 = g88Var17.b;
                        ah6 ah6Var4 = c88Var17.j;
                        cw8 cw8Var2 = new cw8((ExecutorService) c88Var17.f417i.d, ah6Var4, new eg(new g12(ty0.a, ah6Var4, 0), 0), true, g88Var17.f2838h);
                        w34.y();
                        return g88Var17.d(new c42(c88Var17.d, (ExecutorService) c88Var17.f417i.c, c88Var17.e, c88Var17.f, c88Var17.g, c88Var17.f416h, cw8Var2, c88Var17.q, c88Var17.p));
                    default:
                        g88 g88Var18 = this.b;
                        w34.y();
                        Object value5 = g88Var18.s.getValue();
                        value5.getClass();
                        return new eg((a88) value5);
                }
            }
        });
        final int i15 = 12;
        this.x = a.b(new Function0(this) { // from class: f88
            public final /* synthetic */ g88 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws Throwable {
                cw8 cw8Var;
                switch (i15) {
                    case 0:
                        g88 g88Var = this.b;
                        w34.y();
                        Object value = g88Var.o.getValue();
                        value.getClass();
                        return new eg((a88) value);
                    case 1:
                        g88 g88Var2 = this.b;
                        w34.y();
                        Object value2 = g88Var2.t.getValue();
                        value2.getClass();
                        return new eg((a88) value2);
                    case 2:
                        g88 g88Var3 = this.b;
                        w34.y();
                        a88 a88Var = (a88) g88Var3.q.getValue();
                        a88Var.getClass();
                        w34.y();
                        c88 c88Var2 = g88Var3.b;
                        return g88Var3.d(new c42(c88Var2.d, (ExecutorService) c88Var2.f417i.c, c88Var2.e, c88Var2.f, c88Var2.g, c88Var2.f416h, a88Var, c88Var2.q, c88Var2.p));
                    case 3:
                        g88 g88Var4 = this.b;
                        w34.y();
                        c88 c88Var3 = g88Var4.b;
                        a88 a88Var2 = (a88) g88Var4.q.getValue();
                        ee6 ee6Var2 = g88Var4.e;
                        c88Var3.getClass();
                        return new uba(a88Var2, ee6Var2);
                    case 4:
                        g88 g88Var5 = this.b;
                        w34.y();
                        c88 c88Var4 = g88Var5.b;
                        Object value3 = g88Var5.o.getValue();
                        value3.getClass();
                        c88Var4.getClass();
                        return new eg((a88) value3, 2);
                    case 5:
                        g88 g88Var6 = this.b;
                        w34.y();
                        sa2 sa2Var2 = g88Var6.c;
                        synchronized (g88Var6) {
                            try {
                                sa2Var2.getClass();
                                w34.y();
                                c88 c88Var5 = g88Var6.b;
                                eg egVar = new eg(g88Var6.f(new ov2(c88Var5.j, 2, c88Var5.d, sa2Var2)), 0);
                                c88 c88Var6 = g88Var6.b;
                                cw8Var = new cw8((ExecutorService) c88Var6.f417i.d, c88Var6.j, egVar, g88Var6.d && g88Var6.f != DownsampleMode.NEVER, g88Var6.f2838h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return cw8Var;
                    case 6:
                        g88 g88Var7 = this.b;
                        w34.y();
                        c88 c88Var7 = g88Var7.b;
                        Object value4 = g88Var7.s.getValue();
                        value4.getClass();
                        c88Var7.getClass();
                        return new eg((a88) value4, 2);
                    case 7:
                        g88 g88Var8 = this.b;
                        w34.y();
                        c88 c88Var8 = g88Var8.b;
                        ExecutorService executorService = (ExecutorService) c88Var8.f417i.b;
                        ah6 ah6Var = c88Var8.j;
                        executorService.getClass();
                        ah6Var.getClass();
                        return new uba(g88Var8.f(new g12(executorService, ah6Var, 1)), g88Var8.e);
                    case 8:
                        g88 g88Var9 = this.b;
                        w34.y();
                        c88 c88Var9 = g88Var9.b;
                        return new uba(g88Var9.f(new dx5((ExecutorService) c88Var9.f417i.b, c88Var9.j, c88Var9.a, 0)), g88Var9.e);
                    case 9:
                        g88 g88Var10 = this.b;
                        c88 c88Var10 = g88Var10.b;
                        ExecutorService executorService2 = (ExecutorService) c88Var10.f417i.b;
                        ah6 ah6Var2 = c88Var10.j;
                        executorService2.getClass();
                        ah6Var2.getClass();
                        return g88Var10.e(new g12(executorService2, ah6Var2, 1), new kca[]{new gx5((ExecutorService) c88Var10.f417i.b, c88Var10.j, c88Var10.a)});
                    case 10:
                        g88 g88Var11 = this.b;
                        c88 c88Var11 = g88Var11.b;
                        return g88Var11.d(new nx5((ExecutorService) c88Var11.f417i.b, c88Var11.a, 1));
                    case 11:
                        g88 g88Var12 = this.b;
                        c88 c88Var12 = g88Var12.b;
                        ExecutorService executorService3 = (ExecutorService) c88Var12.f417i.b;
                        ah6 ah6Var3 = c88Var12.j;
                        ContentResolver contentResolver2 = c88Var12.a;
                        dx5 dx5Var = new dx5(executorService3, ah6Var3, contentResolver2, 0);
                        ExecutorService executorService4 = (ExecutorService) c88Var12.f417i.b;
                        return g88Var12.e(dx5Var, new kca[]{new ex5(executorService4, ah6Var3, contentResolver2), new gx5(executorService4, ah6Var3, contentResolver2)});
                    case 12:
                        g88 g88Var13 = this.b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        c88 c88Var13 = g88Var13.b;
                        return g88Var13.d(new nx5((ExecutorService) c88Var13.f417i.d, c88Var13.a, 0));
                    case 13:
                        g88 g88Var14 = this.b;
                        c88 c88Var14 = g88Var14.b;
                        return g88Var14.e(new dx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a, 1), new kca[]{new gx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a)});
                    case 14:
                        g88 g88Var15 = this.b;
                        c88 c88Var15 = g88Var15.b;
                        return g88Var15.e(new ax5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.b), new kca[]{new gx5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.a)});
                    case 15:
                        g88 g88Var16 = this.b;
                        c88 c88Var16 = g88Var16.b;
                        return g88Var16.e(new ax5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.c), new kca[]{new gx5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.a)});
                    case 16:
                        g88 g88Var17 = this.b;
                        c88 c88Var17 = g88Var17.b;
                        ah6 ah6Var4 = c88Var17.j;
                        cw8 cw8Var2 = new cw8((ExecutorService) c88Var17.f417i.d, ah6Var4, new eg(new g12(ty0.a, ah6Var4, 0), 0), true, g88Var17.f2838h);
                        w34.y();
                        return g88Var17.d(new c42(c88Var17.d, (ExecutorService) c88Var17.f417i.c, c88Var17.e, c88Var17.f, c88Var17.g, c88Var17.f416h, cw8Var2, c88Var17.q, c88Var17.p));
                    default:
                        g88 g88Var18 = this.b;
                        w34.y();
                        Object value5 = g88Var18.s.getValue();
                        value5.getClass();
                        return new eg((a88) value5);
                }
            }
        });
        final int i16 = 13;
        this.y = a.b(new Function0(this) { // from class: f88
            public final /* synthetic */ g88 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws Throwable {
                cw8 cw8Var;
                switch (i16) {
                    case 0:
                        g88 g88Var = this.b;
                        w34.y();
                        Object value = g88Var.o.getValue();
                        value.getClass();
                        return new eg((a88) value);
                    case 1:
                        g88 g88Var2 = this.b;
                        w34.y();
                        Object value2 = g88Var2.t.getValue();
                        value2.getClass();
                        return new eg((a88) value2);
                    case 2:
                        g88 g88Var3 = this.b;
                        w34.y();
                        a88 a88Var = (a88) g88Var3.q.getValue();
                        a88Var.getClass();
                        w34.y();
                        c88 c88Var2 = g88Var3.b;
                        return g88Var3.d(new c42(c88Var2.d, (ExecutorService) c88Var2.f417i.c, c88Var2.e, c88Var2.f, c88Var2.g, c88Var2.f416h, a88Var, c88Var2.q, c88Var2.p));
                    case 3:
                        g88 g88Var4 = this.b;
                        w34.y();
                        c88 c88Var3 = g88Var4.b;
                        a88 a88Var2 = (a88) g88Var4.q.getValue();
                        ee6 ee6Var2 = g88Var4.e;
                        c88Var3.getClass();
                        return new uba(a88Var2, ee6Var2);
                    case 4:
                        g88 g88Var5 = this.b;
                        w34.y();
                        c88 c88Var4 = g88Var5.b;
                        Object value3 = g88Var5.o.getValue();
                        value3.getClass();
                        c88Var4.getClass();
                        return new eg((a88) value3, 2);
                    case 5:
                        g88 g88Var6 = this.b;
                        w34.y();
                        sa2 sa2Var2 = g88Var6.c;
                        synchronized (g88Var6) {
                            try {
                                sa2Var2.getClass();
                                w34.y();
                                c88 c88Var5 = g88Var6.b;
                                eg egVar = new eg(g88Var6.f(new ov2(c88Var5.j, 2, c88Var5.d, sa2Var2)), 0);
                                c88 c88Var6 = g88Var6.b;
                                cw8Var = new cw8((ExecutorService) c88Var6.f417i.d, c88Var6.j, egVar, g88Var6.d && g88Var6.f != DownsampleMode.NEVER, g88Var6.f2838h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return cw8Var;
                    case 6:
                        g88 g88Var7 = this.b;
                        w34.y();
                        c88 c88Var7 = g88Var7.b;
                        Object value4 = g88Var7.s.getValue();
                        value4.getClass();
                        c88Var7.getClass();
                        return new eg((a88) value4, 2);
                    case 7:
                        g88 g88Var8 = this.b;
                        w34.y();
                        c88 c88Var8 = g88Var8.b;
                        ExecutorService executorService = (ExecutorService) c88Var8.f417i.b;
                        ah6 ah6Var = c88Var8.j;
                        executorService.getClass();
                        ah6Var.getClass();
                        return new uba(g88Var8.f(new g12(executorService, ah6Var, 1)), g88Var8.e);
                    case 8:
                        g88 g88Var9 = this.b;
                        w34.y();
                        c88 c88Var9 = g88Var9.b;
                        return new uba(g88Var9.f(new dx5((ExecutorService) c88Var9.f417i.b, c88Var9.j, c88Var9.a, 0)), g88Var9.e);
                    case 9:
                        g88 g88Var10 = this.b;
                        c88 c88Var10 = g88Var10.b;
                        ExecutorService executorService2 = (ExecutorService) c88Var10.f417i.b;
                        ah6 ah6Var2 = c88Var10.j;
                        executorService2.getClass();
                        ah6Var2.getClass();
                        return g88Var10.e(new g12(executorService2, ah6Var2, 1), new kca[]{new gx5((ExecutorService) c88Var10.f417i.b, c88Var10.j, c88Var10.a)});
                    case 10:
                        g88 g88Var11 = this.b;
                        c88 c88Var11 = g88Var11.b;
                        return g88Var11.d(new nx5((ExecutorService) c88Var11.f417i.b, c88Var11.a, 1));
                    case 11:
                        g88 g88Var12 = this.b;
                        c88 c88Var12 = g88Var12.b;
                        ExecutorService executorService3 = (ExecutorService) c88Var12.f417i.b;
                        ah6 ah6Var3 = c88Var12.j;
                        ContentResolver contentResolver2 = c88Var12.a;
                        dx5 dx5Var = new dx5(executorService3, ah6Var3, contentResolver2, 0);
                        ExecutorService executorService4 = (ExecutorService) c88Var12.f417i.b;
                        return g88Var12.e(dx5Var, new kca[]{new ex5(executorService4, ah6Var3, contentResolver2), new gx5(executorService4, ah6Var3, contentResolver2)});
                    case 12:
                        g88 g88Var13 = this.b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        c88 c88Var13 = g88Var13.b;
                        return g88Var13.d(new nx5((ExecutorService) c88Var13.f417i.d, c88Var13.a, 0));
                    case 13:
                        g88 g88Var14 = this.b;
                        c88 c88Var14 = g88Var14.b;
                        return g88Var14.e(new dx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a, 1), new kca[]{new gx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a)});
                    case 14:
                        g88 g88Var15 = this.b;
                        c88 c88Var15 = g88Var15.b;
                        return g88Var15.e(new ax5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.b), new kca[]{new gx5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.a)});
                    case 15:
                        g88 g88Var16 = this.b;
                        c88 c88Var16 = g88Var16.b;
                        return g88Var16.e(new ax5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.c), new kca[]{new gx5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.a)});
                    case 16:
                        g88 g88Var17 = this.b;
                        c88 c88Var17 = g88Var17.b;
                        ah6 ah6Var4 = c88Var17.j;
                        cw8 cw8Var2 = new cw8((ExecutorService) c88Var17.f417i.d, ah6Var4, new eg(new g12(ty0.a, ah6Var4, 0), 0), true, g88Var17.f2838h);
                        w34.y();
                        return g88Var17.d(new c42(c88Var17.d, (ExecutorService) c88Var17.f417i.c, c88Var17.e, c88Var17.f, c88Var17.g, c88Var17.f416h, cw8Var2, c88Var17.q, c88Var17.p));
                    default:
                        g88 g88Var18 = this.b;
                        w34.y();
                        Object value5 = g88Var18.s.getValue();
                        value5.getClass();
                        return new eg((a88) value5);
                }
            }
        });
        final int i17 = 14;
        this.z = a.b(new Function0(this) { // from class: f88
            public final /* synthetic */ g88 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws Throwable {
                cw8 cw8Var;
                switch (i17) {
                    case 0:
                        g88 g88Var = this.b;
                        w34.y();
                        Object value = g88Var.o.getValue();
                        value.getClass();
                        return new eg((a88) value);
                    case 1:
                        g88 g88Var2 = this.b;
                        w34.y();
                        Object value2 = g88Var2.t.getValue();
                        value2.getClass();
                        return new eg((a88) value2);
                    case 2:
                        g88 g88Var3 = this.b;
                        w34.y();
                        a88 a88Var = (a88) g88Var3.q.getValue();
                        a88Var.getClass();
                        w34.y();
                        c88 c88Var2 = g88Var3.b;
                        return g88Var3.d(new c42(c88Var2.d, (ExecutorService) c88Var2.f417i.c, c88Var2.e, c88Var2.f, c88Var2.g, c88Var2.f416h, a88Var, c88Var2.q, c88Var2.p));
                    case 3:
                        g88 g88Var4 = this.b;
                        w34.y();
                        c88 c88Var3 = g88Var4.b;
                        a88 a88Var2 = (a88) g88Var4.q.getValue();
                        ee6 ee6Var2 = g88Var4.e;
                        c88Var3.getClass();
                        return new uba(a88Var2, ee6Var2);
                    case 4:
                        g88 g88Var5 = this.b;
                        w34.y();
                        c88 c88Var4 = g88Var5.b;
                        Object value3 = g88Var5.o.getValue();
                        value3.getClass();
                        c88Var4.getClass();
                        return new eg((a88) value3, 2);
                    case 5:
                        g88 g88Var6 = this.b;
                        w34.y();
                        sa2 sa2Var2 = g88Var6.c;
                        synchronized (g88Var6) {
                            try {
                                sa2Var2.getClass();
                                w34.y();
                                c88 c88Var5 = g88Var6.b;
                                eg egVar = new eg(g88Var6.f(new ov2(c88Var5.j, 2, c88Var5.d, sa2Var2)), 0);
                                c88 c88Var6 = g88Var6.b;
                                cw8Var = new cw8((ExecutorService) c88Var6.f417i.d, c88Var6.j, egVar, g88Var6.d && g88Var6.f != DownsampleMode.NEVER, g88Var6.f2838h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return cw8Var;
                    case 6:
                        g88 g88Var7 = this.b;
                        w34.y();
                        c88 c88Var7 = g88Var7.b;
                        Object value4 = g88Var7.s.getValue();
                        value4.getClass();
                        c88Var7.getClass();
                        return new eg((a88) value4, 2);
                    case 7:
                        g88 g88Var8 = this.b;
                        w34.y();
                        c88 c88Var8 = g88Var8.b;
                        ExecutorService executorService = (ExecutorService) c88Var8.f417i.b;
                        ah6 ah6Var = c88Var8.j;
                        executorService.getClass();
                        ah6Var.getClass();
                        return new uba(g88Var8.f(new g12(executorService, ah6Var, 1)), g88Var8.e);
                    case 8:
                        g88 g88Var9 = this.b;
                        w34.y();
                        c88 c88Var9 = g88Var9.b;
                        return new uba(g88Var9.f(new dx5((ExecutorService) c88Var9.f417i.b, c88Var9.j, c88Var9.a, 0)), g88Var9.e);
                    case 9:
                        g88 g88Var10 = this.b;
                        c88 c88Var10 = g88Var10.b;
                        ExecutorService executorService2 = (ExecutorService) c88Var10.f417i.b;
                        ah6 ah6Var2 = c88Var10.j;
                        executorService2.getClass();
                        ah6Var2.getClass();
                        return g88Var10.e(new g12(executorService2, ah6Var2, 1), new kca[]{new gx5((ExecutorService) c88Var10.f417i.b, c88Var10.j, c88Var10.a)});
                    case 10:
                        g88 g88Var11 = this.b;
                        c88 c88Var11 = g88Var11.b;
                        return g88Var11.d(new nx5((ExecutorService) c88Var11.f417i.b, c88Var11.a, 1));
                    case 11:
                        g88 g88Var12 = this.b;
                        c88 c88Var12 = g88Var12.b;
                        ExecutorService executorService3 = (ExecutorService) c88Var12.f417i.b;
                        ah6 ah6Var3 = c88Var12.j;
                        ContentResolver contentResolver2 = c88Var12.a;
                        dx5 dx5Var = new dx5(executorService3, ah6Var3, contentResolver2, 0);
                        ExecutorService executorService4 = (ExecutorService) c88Var12.f417i.b;
                        return g88Var12.e(dx5Var, new kca[]{new ex5(executorService4, ah6Var3, contentResolver2), new gx5(executorService4, ah6Var3, contentResolver2)});
                    case 12:
                        g88 g88Var13 = this.b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        c88 c88Var13 = g88Var13.b;
                        return g88Var13.d(new nx5((ExecutorService) c88Var13.f417i.d, c88Var13.a, 0));
                    case 13:
                        g88 g88Var14 = this.b;
                        c88 c88Var14 = g88Var14.b;
                        return g88Var14.e(new dx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a, 1), new kca[]{new gx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a)});
                    case 14:
                        g88 g88Var15 = this.b;
                        c88 c88Var15 = g88Var15.b;
                        return g88Var15.e(new ax5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.b), new kca[]{new gx5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.a)});
                    case 15:
                        g88 g88Var16 = this.b;
                        c88 c88Var16 = g88Var16.b;
                        return g88Var16.e(new ax5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.c), new kca[]{new gx5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.a)});
                    case 16:
                        g88 g88Var17 = this.b;
                        c88 c88Var17 = g88Var17.b;
                        ah6 ah6Var4 = c88Var17.j;
                        cw8 cw8Var2 = new cw8((ExecutorService) c88Var17.f417i.d, ah6Var4, new eg(new g12(ty0.a, ah6Var4, 0), 0), true, g88Var17.f2838h);
                        w34.y();
                        return g88Var17.d(new c42(c88Var17.d, (ExecutorService) c88Var17.f417i.c, c88Var17.e, c88Var17.f, c88Var17.g, c88Var17.f416h, cw8Var2, c88Var17.q, c88Var17.p));
                    default:
                        g88 g88Var18 = this.b;
                        w34.y();
                        Object value5 = g88Var18.s.getValue();
                        value5.getClass();
                        return new eg((a88) value5);
                }
            }
        });
        final int i18 = 15;
        this.A = a.b(new Function0(this) { // from class: f88
            public final /* synthetic */ g88 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws Throwable {
                cw8 cw8Var;
                switch (i18) {
                    case 0:
                        g88 g88Var = this.b;
                        w34.y();
                        Object value = g88Var.o.getValue();
                        value.getClass();
                        return new eg((a88) value);
                    case 1:
                        g88 g88Var2 = this.b;
                        w34.y();
                        Object value2 = g88Var2.t.getValue();
                        value2.getClass();
                        return new eg((a88) value2);
                    case 2:
                        g88 g88Var3 = this.b;
                        w34.y();
                        a88 a88Var = (a88) g88Var3.q.getValue();
                        a88Var.getClass();
                        w34.y();
                        c88 c88Var2 = g88Var3.b;
                        return g88Var3.d(new c42(c88Var2.d, (ExecutorService) c88Var2.f417i.c, c88Var2.e, c88Var2.f, c88Var2.g, c88Var2.f416h, a88Var, c88Var2.q, c88Var2.p));
                    case 3:
                        g88 g88Var4 = this.b;
                        w34.y();
                        c88 c88Var3 = g88Var4.b;
                        a88 a88Var2 = (a88) g88Var4.q.getValue();
                        ee6 ee6Var2 = g88Var4.e;
                        c88Var3.getClass();
                        return new uba(a88Var2, ee6Var2);
                    case 4:
                        g88 g88Var5 = this.b;
                        w34.y();
                        c88 c88Var4 = g88Var5.b;
                        Object value3 = g88Var5.o.getValue();
                        value3.getClass();
                        c88Var4.getClass();
                        return new eg((a88) value3, 2);
                    case 5:
                        g88 g88Var6 = this.b;
                        w34.y();
                        sa2 sa2Var2 = g88Var6.c;
                        synchronized (g88Var6) {
                            try {
                                sa2Var2.getClass();
                                w34.y();
                                c88 c88Var5 = g88Var6.b;
                                eg egVar = new eg(g88Var6.f(new ov2(c88Var5.j, 2, c88Var5.d, sa2Var2)), 0);
                                c88 c88Var6 = g88Var6.b;
                                cw8Var = new cw8((ExecutorService) c88Var6.f417i.d, c88Var6.j, egVar, g88Var6.d && g88Var6.f != DownsampleMode.NEVER, g88Var6.f2838h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return cw8Var;
                    case 6:
                        g88 g88Var7 = this.b;
                        w34.y();
                        c88 c88Var7 = g88Var7.b;
                        Object value4 = g88Var7.s.getValue();
                        value4.getClass();
                        c88Var7.getClass();
                        return new eg((a88) value4, 2);
                    case 7:
                        g88 g88Var8 = this.b;
                        w34.y();
                        c88 c88Var8 = g88Var8.b;
                        ExecutorService executorService = (ExecutorService) c88Var8.f417i.b;
                        ah6 ah6Var = c88Var8.j;
                        executorService.getClass();
                        ah6Var.getClass();
                        return new uba(g88Var8.f(new g12(executorService, ah6Var, 1)), g88Var8.e);
                    case 8:
                        g88 g88Var9 = this.b;
                        w34.y();
                        c88 c88Var9 = g88Var9.b;
                        return new uba(g88Var9.f(new dx5((ExecutorService) c88Var9.f417i.b, c88Var9.j, c88Var9.a, 0)), g88Var9.e);
                    case 9:
                        g88 g88Var10 = this.b;
                        c88 c88Var10 = g88Var10.b;
                        ExecutorService executorService2 = (ExecutorService) c88Var10.f417i.b;
                        ah6 ah6Var2 = c88Var10.j;
                        executorService2.getClass();
                        ah6Var2.getClass();
                        return g88Var10.e(new g12(executorService2, ah6Var2, 1), new kca[]{new gx5((ExecutorService) c88Var10.f417i.b, c88Var10.j, c88Var10.a)});
                    case 10:
                        g88 g88Var11 = this.b;
                        c88 c88Var11 = g88Var11.b;
                        return g88Var11.d(new nx5((ExecutorService) c88Var11.f417i.b, c88Var11.a, 1));
                    case 11:
                        g88 g88Var12 = this.b;
                        c88 c88Var12 = g88Var12.b;
                        ExecutorService executorService3 = (ExecutorService) c88Var12.f417i.b;
                        ah6 ah6Var3 = c88Var12.j;
                        ContentResolver contentResolver2 = c88Var12.a;
                        dx5 dx5Var = new dx5(executorService3, ah6Var3, contentResolver2, 0);
                        ExecutorService executorService4 = (ExecutorService) c88Var12.f417i.b;
                        return g88Var12.e(dx5Var, new kca[]{new ex5(executorService4, ah6Var3, contentResolver2), new gx5(executorService4, ah6Var3, contentResolver2)});
                    case 12:
                        g88 g88Var13 = this.b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        c88 c88Var13 = g88Var13.b;
                        return g88Var13.d(new nx5((ExecutorService) c88Var13.f417i.d, c88Var13.a, 0));
                    case 13:
                        g88 g88Var14 = this.b;
                        c88 c88Var14 = g88Var14.b;
                        return g88Var14.e(new dx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a, 1), new kca[]{new gx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a)});
                    case 14:
                        g88 g88Var15 = this.b;
                        c88 c88Var15 = g88Var15.b;
                        return g88Var15.e(new ax5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.b), new kca[]{new gx5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.a)});
                    case 15:
                        g88 g88Var16 = this.b;
                        c88 c88Var16 = g88Var16.b;
                        return g88Var16.e(new ax5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.c), new kca[]{new gx5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.a)});
                    case 16:
                        g88 g88Var17 = this.b;
                        c88 c88Var17 = g88Var17.b;
                        ah6 ah6Var4 = c88Var17.j;
                        cw8 cw8Var2 = new cw8((ExecutorService) c88Var17.f417i.d, ah6Var4, new eg(new g12(ty0.a, ah6Var4, 0), 0), true, g88Var17.f2838h);
                        w34.y();
                        return g88Var17.d(new c42(c88Var17.d, (ExecutorService) c88Var17.f417i.c, c88Var17.e, c88Var17.f, c88Var17.g, c88Var17.f416h, cw8Var2, c88Var17.q, c88Var17.p));
                    default:
                        g88 g88Var18 = this.b;
                        w34.y();
                        Object value5 = g88Var18.s.getValue();
                        value5.getClass();
                        return new eg((a88) value5);
                }
            }
        });
        final int i19 = 16;
        this.B = a.b(new Function0(this) { // from class: f88
            public final /* synthetic */ g88 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws Throwable {
                cw8 cw8Var;
                switch (i19) {
                    case 0:
                        g88 g88Var = this.b;
                        w34.y();
                        Object value = g88Var.o.getValue();
                        value.getClass();
                        return new eg((a88) value);
                    case 1:
                        g88 g88Var2 = this.b;
                        w34.y();
                        Object value2 = g88Var2.t.getValue();
                        value2.getClass();
                        return new eg((a88) value2);
                    case 2:
                        g88 g88Var3 = this.b;
                        w34.y();
                        a88 a88Var = (a88) g88Var3.q.getValue();
                        a88Var.getClass();
                        w34.y();
                        c88 c88Var2 = g88Var3.b;
                        return g88Var3.d(new c42(c88Var2.d, (ExecutorService) c88Var2.f417i.c, c88Var2.e, c88Var2.f, c88Var2.g, c88Var2.f416h, a88Var, c88Var2.q, c88Var2.p));
                    case 3:
                        g88 g88Var4 = this.b;
                        w34.y();
                        c88 c88Var3 = g88Var4.b;
                        a88 a88Var2 = (a88) g88Var4.q.getValue();
                        ee6 ee6Var2 = g88Var4.e;
                        c88Var3.getClass();
                        return new uba(a88Var2, ee6Var2);
                    case 4:
                        g88 g88Var5 = this.b;
                        w34.y();
                        c88 c88Var4 = g88Var5.b;
                        Object value3 = g88Var5.o.getValue();
                        value3.getClass();
                        c88Var4.getClass();
                        return new eg((a88) value3, 2);
                    case 5:
                        g88 g88Var6 = this.b;
                        w34.y();
                        sa2 sa2Var2 = g88Var6.c;
                        synchronized (g88Var6) {
                            try {
                                sa2Var2.getClass();
                                w34.y();
                                c88 c88Var5 = g88Var6.b;
                                eg egVar = new eg(g88Var6.f(new ov2(c88Var5.j, 2, c88Var5.d, sa2Var2)), 0);
                                c88 c88Var6 = g88Var6.b;
                                cw8Var = new cw8((ExecutorService) c88Var6.f417i.d, c88Var6.j, egVar, g88Var6.d && g88Var6.f != DownsampleMode.NEVER, g88Var6.f2838h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return cw8Var;
                    case 6:
                        g88 g88Var7 = this.b;
                        w34.y();
                        c88 c88Var7 = g88Var7.b;
                        Object value4 = g88Var7.s.getValue();
                        value4.getClass();
                        c88Var7.getClass();
                        return new eg((a88) value4, 2);
                    case 7:
                        g88 g88Var8 = this.b;
                        w34.y();
                        c88 c88Var8 = g88Var8.b;
                        ExecutorService executorService = (ExecutorService) c88Var8.f417i.b;
                        ah6 ah6Var = c88Var8.j;
                        executorService.getClass();
                        ah6Var.getClass();
                        return new uba(g88Var8.f(new g12(executorService, ah6Var, 1)), g88Var8.e);
                    case 8:
                        g88 g88Var9 = this.b;
                        w34.y();
                        c88 c88Var9 = g88Var9.b;
                        return new uba(g88Var9.f(new dx5((ExecutorService) c88Var9.f417i.b, c88Var9.j, c88Var9.a, 0)), g88Var9.e);
                    case 9:
                        g88 g88Var10 = this.b;
                        c88 c88Var10 = g88Var10.b;
                        ExecutorService executorService2 = (ExecutorService) c88Var10.f417i.b;
                        ah6 ah6Var2 = c88Var10.j;
                        executorService2.getClass();
                        ah6Var2.getClass();
                        return g88Var10.e(new g12(executorService2, ah6Var2, 1), new kca[]{new gx5((ExecutorService) c88Var10.f417i.b, c88Var10.j, c88Var10.a)});
                    case 10:
                        g88 g88Var11 = this.b;
                        c88 c88Var11 = g88Var11.b;
                        return g88Var11.d(new nx5((ExecutorService) c88Var11.f417i.b, c88Var11.a, 1));
                    case 11:
                        g88 g88Var12 = this.b;
                        c88 c88Var12 = g88Var12.b;
                        ExecutorService executorService3 = (ExecutorService) c88Var12.f417i.b;
                        ah6 ah6Var3 = c88Var12.j;
                        ContentResolver contentResolver2 = c88Var12.a;
                        dx5 dx5Var = new dx5(executorService3, ah6Var3, contentResolver2, 0);
                        ExecutorService executorService4 = (ExecutorService) c88Var12.f417i.b;
                        return g88Var12.e(dx5Var, new kca[]{new ex5(executorService4, ah6Var3, contentResolver2), new gx5(executorService4, ah6Var3, contentResolver2)});
                    case 12:
                        g88 g88Var13 = this.b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        c88 c88Var13 = g88Var13.b;
                        return g88Var13.d(new nx5((ExecutorService) c88Var13.f417i.d, c88Var13.a, 0));
                    case 13:
                        g88 g88Var14 = this.b;
                        c88 c88Var14 = g88Var14.b;
                        return g88Var14.e(new dx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a, 1), new kca[]{new gx5((ExecutorService) c88Var14.f417i.b, c88Var14.j, c88Var14.a)});
                    case 14:
                        g88 g88Var15 = this.b;
                        c88 c88Var15 = g88Var15.b;
                        return g88Var15.e(new ax5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.b), new kca[]{new gx5((ExecutorService) c88Var15.f417i.b, c88Var15.j, c88Var15.a)});
                    case 15:
                        g88 g88Var16 = this.b;
                        c88 c88Var16 = g88Var16.b;
                        return g88Var16.e(new ax5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.c), new kca[]{new gx5((ExecutorService) c88Var16.f417i.b, c88Var16.j, c88Var16.a)});
                    case 16:
                        g88 g88Var17 = this.b;
                        c88 c88Var17 = g88Var17.b;
                        ah6 ah6Var4 = c88Var17.j;
                        cw8 cw8Var2 = new cw8((ExecutorService) c88Var17.f417i.d, ah6Var4, new eg(new g12(ty0.a, ah6Var4, 0), 0), true, g88Var17.f2838h);
                        w34.y();
                        return g88Var17.d(new c42(c88Var17.d, (ExecutorService) c88Var17.f417i.c, c88Var17.e, c88Var17.f, c88Var17.g, c88Var17.f416h, cw8Var2, c88Var17.q, c88Var17.p));
                    default:
                        g88 g88Var18 = this.b;
                        w34.y();
                        Object value5 = g88Var18.s.getValue();
                        value5.getClass();
                        return new eg((a88) value5);
                }
            }
        });
    }

    public final a88 a(ut4 ut4Var) {
        w34.y();
        Uri uri = ut4Var.b;
        uri.getClass();
        int i2 = ut4Var.c;
        if (i2 == 0) {
            return (a88) this.n.getValue();
        }
        Lazy lazy = this.v;
        Lazy lazy2 = this.x;
        switch (i2) {
            case 2:
                return ut4Var.a() ? (a88) lazy2.getValue() : (a88) lazy.getValue();
            case 3:
                return ut4Var.a() ? (a88) lazy2.getValue() : (a88) this.u.getValue();
            case 4:
                if (ut4Var.a()) {
                    return (a88) lazy2.getValue();
                }
                String type = this.a.getType(uri);
                Map map = dg6.a;
                return type != null ? d.y(type, "video/", false) : false ? (a88) lazy.getValue() : (a88) this.w.getValue();
            case 5:
                return (a88) this.A.getValue();
            case 6:
                return (a88) this.z.getValue();
            case 7:
                return (a88) this.B.getValue();
            case 8:
                return (a88) this.y.getValue();
            default:
                Set set = this.f2839i;
                if (set != null) {
                    Iterator it = set.iterator();
                    if (it.hasNext()) {
                        throw dv9.e(it);
                    }
                }
                String string = uri.toString();
                string.getClass();
                if (string.length() > 30) {
                    string = string.substring(0, 30).concat("...");
                }
                throw new IllegalArgumentException("Unsupported uri scheme! Uri is: ".concat(string));
        }
    }

    public final a88 b(ut4 ut4Var) {
        gf8.h(Boolean.valueOf(ut4Var.l.getValue() <= ImageRequest$RequestLevel.ENCODED_MEMORY_CACHE.getValue()));
        int i2 = ut4Var.c;
        if (i2 == 0) {
            Object value = this.p.getValue();
            value.getClass();
            return (a88) value;
        }
        if (i2 == 2 || i2 == 3) {
            Object value2 = this.r.getValue();
            value2.getClass();
            return (a88) value2;
        }
        Uri uri = ut4Var.b;
        uri.getClass();
        String string = uri.toString();
        string.getClass();
        if (string.length() > 30) {
            string = string.substring(0, 30).concat("...");
        }
        throw new IllegalArgumentException("Unsupported uri scheme for encoded image fetch! Uri is: ".concat(string));
    }

    public final synchronized a88 c(a88 a88Var) {
        a88 a88Var2;
        a88Var2 = (a88) this.j.get(a88Var);
        if (a88Var2 == null) {
            c88 c88Var = this.b;
            ov2 ov2Var = new ov2(a88Var, c88Var.o, (ExecutorService) c88Var.f417i.d);
            c88 c88Var2 = this.b;
            ov2 ov2Var2 = new ov2(c88Var2.m, 3, c88Var2.n, ov2Var);
            this.j.put(a88Var, ov2Var2);
            a88Var2 = ov2Var2;
        }
        return a88Var2;
    }

    public final a88 d(a88 a88Var) {
        c88 c88Var = this.b;
        b72 b72Var = c88Var.m;
        s62 s62Var = c88Var.n;
        uba ubaVar = new uba(new hn0(s62Var, new jn0(b72Var, s62Var, a88Var, 0)), this.e);
        b72 b72Var2 = c88Var.m;
        b72Var2.getClass();
        s62Var.getClass();
        return new fn0(b72Var2, s62Var, ubaVar, 0);
    }

    public final a88 e(ix5 ix5Var, kca[] kcaVarArr) {
        eg egVar = new eg(f(ix5Var), 0);
        c88 c88Var = this.b;
        ExecutorService executorService = (ExecutorService) c88Var.f417i.d;
        ah6 ah6Var = c88Var.j;
        gu4 gu4Var = this.f2838h;
        cw8 cw8Var = new cw8(executorService, ah6Var, egVar, true, gu4Var);
        x72 x72Var = c88Var.f417i;
        uba ubaVar = new uba(new cw8((ExecutorService) x72Var.d, c88Var.j, new eg(kcaVarArr), true, gu4Var), new fca((ExecutorService) x72Var.e, cw8Var));
        w34.y();
        return d(new c42(c88Var.d, (ExecutorService) c88Var.f417i.c, c88Var.e, c88Var.f, c88Var.g, c88Var.f416h, ubaVar, c88Var.q, c88Var.p));
    }

    public final hn0 f(a88 a88Var) {
        boolean z = this.g;
        int i2 = 1;
        c88 c88Var = this.b;
        if (z) {
            w34.y();
            l2a l2aVar = c88Var.k;
            s62 s62Var = c88Var.n;
            a88Var = new ov2(l2aVar, 0, s62Var, new ov2(l2aVar, i2, s62Var, a88Var));
        }
        b72 b72Var = c88Var.l;
        s62 s62Var2 = c88Var.n;
        return new hn0(s62Var2, (a88) new jn0(b72Var, s62Var2, a88Var, 1));
    }
}
