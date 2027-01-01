package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.measurement.internal.zzjm;
import com.tiktok.util.TTConst;
import io.bidmachine.TrackEventType;
import io.bidmachine.protobuf.InitResponse;
import io.bidmachine.rendering.internal.view.f;
import io.bidmachine.util.SystemComponent;
import io.bidmachine.v;
import java.io.File;
import kotlin.Result;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class y0c implements u4c, yz6, jhc {
    public final Object a;

    public /* synthetic */ y0c(Object obj) {
        this.a = obj;
    }

    public static y0c i(String str) {
        return new y0c((TextUtils.isEmpty(str) || str.length() > 1) ? zzjm.UNINITIALIZED : xec.b(str.charAt(0)));
    }

    @Override // defpackage.jhc
    public void a(String str, String str2, Bundle bundle) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        bfc bfcVar = (bfc) this.a;
        oec oecVar = (oec) bfcVar.b;
        if (zIsEmpty) {
            bfcVar.W(TTConst.TRACK_TYPE_AUTO, "_err", bundle, true, true, oecVar.n.currentTimeMillis());
        } else {
            oecVar.getClass();
            j2b.h("Unexpected call on client side");
        }
    }

    @Override // defpackage.u4c
    public void b() {
        ((f) this.a).c.b();
    }

    @Override // defpackage.u4c
    public void c(ao aoVar, Function0 function0) {
        function0.invoke();
    }

    @Override // defpackage.u4c
    public void d(ao aoVar, Function0 function0) {
        f fVar = (f) this.a;
        mq5.b(fVar.a, "notifyPlaceholderClosed", false, new Object[0]);
        gra.a(new shb(fVar, 16, aoVar, function0));
    }

    @Override // defpackage.u4c
    public void e(ao aoVar, Function0 function0) {
        f fVar = (f) this.a;
        mq5.b(fVar.a, "notifyPlaceholderClosed", false, new Object[0]);
        gra.a(new shb(fVar, 16, aoVar, function0));
    }

    @Override // defpackage.u4c
    public void f(ps0 ps0Var) {
        f fVar = (f) this.a;
        mq5.b(fVar.a, "notifyBrokenCreativeEvent", false, new Object[0]);
        gra.a(new a2c(24, fVar, ps0Var));
    }

    @Override // defpackage.yz6
    public void o(Object obj) {
        eb0 eb0Var = (eb0) obj;
        w6c w6cVar = ((v) this.a).a;
        long j = 0;
        if (w6cVar.f.isEmpty()) {
            long j2 = w6cVar.f4457h;
            if (j2 <= 0) {
                w6cVar.f4457h = 2000L;
            } else {
                long j3 = j2 * 2;
                w6cVar.f4457h = j3;
                if (j3 >= 128000) {
                    w6cVar.f4457h = 128000L;
                }
            }
            j = w6cVar.f4457h;
            az5.a(new j29(j));
            byb bybVar = w6cVar.g;
            if (bybVar != null) {
                bybVar.o(eb0Var);
            }
        }
        rya.b.postDelayed(w6cVar.d, j);
        w6cVar.c.eventFinish(TrackEventType.InitLoading, null, null, eb0Var);
    }

    @Override // defpackage.yz6
    public void onSuccess(Object obj) {
        InitResponse initResponse = (InitResponse) obj;
        w6c w6cVar = ((v) this.a).a;
        w6cVar.f4457h = 0L;
        rya.b.removeCallbacks(w6cVar.d);
        byb bybVar = w6cVar.g;
        if (bybVar != null) {
            bybVar.onSuccess(initResponse);
        }
        w6cVar.c.eventFinish(TrackEventType.InitLoading, null, null, null);
        fh5 fh5Var = w6cVar.f4458i;
        fh5Var.getClass();
        try {
            px8 px8Var = Result.Companion;
            File file = new File(fh5Var.a.getFilesDir(), "bm/quality/startup");
            file.mkdirs();
            Result.m806constructorimpl(Boolean.valueOf(ofa.i(file)));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }

    @Override // defpackage.u4c
    public void b(ao aoVar, Function0 function0) {
        function0.invoke();
    }

    @Override // defpackage.u4c
    public void h(h78 h78Var) {
    }

    @Override // defpackage.u4c
    public void d() {
        ((f) this.a).c.a();
    }

    @Override // defpackage.u4c
    public void e() {
    }

    @Override // defpackage.u4c
    public void a() {
    }

    @Override // defpackage.u4c
    public void g(SystemComponent systemComponent, a91 a91Var) {
    }
}
