package defpackage;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.InitializationCompleteCallback;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class jk7 implements fk7 {
    public final /* synthetic */ InitializationCompleteCallback a;

    public jk7(InitializationCompleteCallback initializationCompleteCallback) {
        this.a = initializationCompleteCallback;
    }

    @Override // defpackage.fk7
    public final void a() {
        this.a.onInitializationSucceeded();
    }

    @Override // defpackage.fk7
    public final void b(AdError adError) {
        adError.toString();
        this.a.onInitializationFailed(adError.getMessage());
    }
}
