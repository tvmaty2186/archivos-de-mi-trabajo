package defpackage;

import android.app.Activity;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.newleaf.app.android.victor.ad.g;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rg implements OnInitializationCompleteListener {
    public final /* synthetic */ AtomicBoolean a;
    public final /* synthetic */ g b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ zz0 d;

    public rg(AtomicBoolean atomicBoolean, g gVar, Activity activity, zz0 zz0Var) {
        this.a = atomicBoolean;
        this.b = gVar;
        this.c = activity;
        this.d = zz0Var;
    }

    @Override // com.google.android.gms.ads.initialization.OnInitializationCompleteListener
    public final void onInitializationComplete(InitializationStatus initializationStatus) {
        initializationStatus.getClass();
        this.a.set(true);
        g.a(this.b, this.c, initializationStatus);
        zz0 zz0Var = this.d;
        if (zz0Var.t() instanceof g67) {
            px8 px8Var = Result.Companion;
            zz0Var.resumeWith(Result.m806constructorimpl(Unit.a));
        }
    }
}
