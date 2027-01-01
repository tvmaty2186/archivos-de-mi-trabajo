package defpackage;

import com.newleaf.app.android.victor.download.a;
import com.newleaf.app.android.victor.download.c;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class dz2 implements oy2 {
    public final /* synthetic */ c a;

    public dz2(c cVar) {
        this.a = cVar;
    }

    @Override // defpackage.oy2
    public final void a(gz2 gz2Var, long j, long j2) {
        gz2Var.getClass();
        a aVar = (a) this.a.b.get(gz2Var.b());
        if (aVar == null) {
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = aVar.b;
        int i2 = 0;
        for (Object obj : copyOnWriteArrayList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                cd1.n();
                throw null;
            }
            try {
                ((oy2) obj).a(gz2Var, j, j2);
            } catch (Throwable th) {
                c.h(gz2Var, "transfer", "controller_progress_callback_exception", th, i2, copyOnWriteArrayList.size(), Long.valueOf(j), Long.valueOf(j2));
            }
            i2 = i3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oy2
    public final void b(gz2 gz2Var, nl3 nl3Var) {
        int i2;
        c cVar;
        c cVar2;
        String message;
        gz2Var.getClass();
        c cVar3 = this.a;
        final a aVar = (a) cVar3.b.get(gz2Var.b());
        if (aVar == null) {
            zy5.a.f("CMSRN-DownloadController", do3.j("handleEngineResult ignored noTask ", c.e(gz2Var), " result=", c.f(nl3Var)));
            return;
        }
        zy5 zy5Var = zy5.a;
        zy5Var.f("CMSRN-DownloadController", "handleEngineResult " + c.e(gz2Var) + " mode=" + aVar.c + " retries=" + aVar.d + " result=" + c.f(nl3Var));
        if (nl3Var instanceof ll3) {
            ll3 ll3Var = (ll3) nl3Var;
            String str = ll3Var.a;
            if (Intrinsics.b(str, "DOWNLOAD_FAILED") && cVar3.d(gz2Var) && (i2 = aVar.d) > 0) {
                int i3 = 2 - i2;
                String strE = c.e(gz2Var);
                int i4 = aVar.d - 1;
                StringBuilder sbL = v10.l(i3, "reportRetry ", strE, " retryCount=", " retryRemaining=");
                sbL.append(i4);
                zy5Var.f("CMSRN-DownloadController", sbL.toString());
                String str2 = str;
                String str3 = ll3Var.a;
                Throwable th = ll3Var.b;
                if (th != null && (message = th.getMessage()) != null) {
                    str2 = message;
                }
                Throwable th2 = ll3Var.b;
                Integer numValueOf = Integer.valueOf(i3);
                Integer numValueOf2 = Integer.valueOf(aVar.d - 1);
                Pair pair = new Pair("android_stage", "controller_retry");
                String lowerCase = aVar.c.name().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                LinkedHashMap linkedHashMapG = b.g(pair, new Pair("dispatch_mode", lowerCase), new Pair("auto_retry", Boolean.valueOf(cVar3.d(gz2Var))));
                final int i5 = 1;
                s62.D(gz2Var, "retry", "retry", "retry", str3, str2, th2, numValueOf, numValueOf2, null, null, linkedHashMapG, 15362);
                aVar.d--;
                zy5Var.f("CMSRN-DownloadController", "restartTransport mode=" + aVar.c + " " + c.e(aVar.a));
                try {
                    int i6 = com.newleaf.app.android.victor.download.b.$EnumSwitchMapping$0[aVar.c.ordinal()];
                    try {
                        if (i6 == 1) {
                            final c cVar4 = cVar3;
                            final int i7 = 0;
                            c.k(aVar.a, "retry", "enqueue", new Function0() { // from class: cz2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() throws Throwable {
                                    int i8 = i7;
                                    a aVar2 = aVar;
                                    c cVar5 = cVar4;
                                    switch (i8) {
                                        case 0:
                                            cVar5.a.E(aVar2.a, new dz2(cVar5));
                                            break;
                                        default:
                                            cVar5.a.R(aVar2.a, new dz2(cVar5));
                                            break;
                                    }
                                    return Unit.a;
                                }
                            });
                            cVar2 = cVar4;
                        } else {
                            if (i6 != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            final c cVar5 = cVar3;
                            c.k(aVar.a, "retry", "start_now", new Function0() { // from class: cz2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() throws Throwable {
                                    int i8 = i5;
                                    a aVar2 = aVar;
                                    c cVar6 = cVar5;
                                    switch (i8) {
                                        case 0:
                                            cVar6.a.E(aVar2.a, new dz2(cVar6));
                                            break;
                                        default:
                                            cVar6.a.R(aVar2.a, new dz2(cVar6));
                                            break;
                                    }
                                    return Unit.a;
                                }
                            });
                            cVar2 = cVar5;
                        }
                        th = null;
                        cVar = cVar2;
                    } catch (Throwable th3) {
                        th = th3;
                        cVar = str3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    cVar = cVar3;
                }
                if (th != null) {
                    zy5.a.f("CMSRN-DownloadController", "handleEngineResult retrySubmitFailed " + c.e(aVar.a) + " error=" + th);
                    cVar.c(aVar.a, new ll3("DOWNLOAD_FAILED", th), aVar);
                    return;
                }
                return;
            }
        }
        cVar3.c(gz2Var, nl3Var, aVar);
    }
}
