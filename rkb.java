package defpackage;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.InitializationCompleteCallback;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class rkb implements okb {
    public final /* synthetic */ InitializationCompleteCallback a;

    public rkb(InitializationCompleteCallback initializationCompleteCallback) {
        this.a = initializationCompleteCallback;
    }

    @Override // defpackage.okb
    public final void a() {
        this.a.onInitializationSucceeded();
    }

    @Override // defpackage.okb
    public final void b(AdError adError) {
        adError.toString();
        this.a.onInitializationFailed(adError.toString());
    }
}
