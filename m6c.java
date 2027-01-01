package defpackage;

import com.iab.omid.library.appodeal.adsession.media.InteractionType;
import io.bidmachine.internal.r;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class m6c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ r b;

    public /* synthetic */ m6c(r rVar, int i2) {
        this.a = i2;
        this.b = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        r rVar = this.b;
        switch (i2) {
            case 0:
                try {
                    if (rVar.f != null) {
                        rVar.f.resume();
                        rVar.b("onMediaResumed");
                    }
                } catch (Throwable th) {
                    az5.i(th);
                    return;
                }
                break;
            case 1:
                try {
                    if (rVar.f != null) {
                        rVar.f.skipped();
                        rVar.b("onMediaSkipped");
                    }
                } catch (Throwable th2) {
                    az5.i(th2);
                    return;
                }
                break;
            case 2:
                try {
                    rVar.f = null;
                    rVar.e = null;
                    if (rVar.d != null) {
                        rVar.d.finish();
                    }
                    rVar.b("destroy");
                } catch (Throwable th3) {
                    az5.i(th3);
                }
                break;
            case 3:
                try {
                    if (rVar.e != null) {
                        rVar.e.impressionOccurred();
                        rVar.b("onAdShown");
                    }
                } catch (Throwable th4) {
                    az5.i(th4);
                    return;
                }
                break;
            case 4:
                try {
                    if (rVar.f != null) {
                        rVar.f.adUserInteraction(InteractionType.CLICK);
                        rVar.b("onAdClicked");
                    }
                } catch (Throwable th5) {
                    az5.i(th5);
                    return;
                }
                break;
            case 5:
                try {
                    if (rVar.f != null) {
                        rVar.f.firstQuartile();
                        rVar.b("onMediaFirstQuartile");
                    }
                } catch (Throwable th6) {
                    az5.i(th6);
                    return;
                }
                break;
            case 6:
                try {
                    if (rVar.f != null) {
                        rVar.f.midpoint();
                        rVar.b("onMediaMidpoint");
                    }
                } catch (Throwable th7) {
                    az5.i(th7);
                    return;
                }
                break;
            case 7:
                try {
                    if (rVar.f != null) {
                        rVar.f.thirdQuartile();
                        rVar.b("onMediaThirdQuartile");
                    }
                } catch (Throwable th8) {
                    az5.i(th8);
                    return;
                }
                break;
            case 8:
                try {
                    rVar.onMediaSkipped();
                    if (rVar.f != null) {
                        rVar.f.complete();
                        rVar.b("onMediaCompleted");
                    }
                } catch (Throwable th9) {
                    az5.i(th9);
                    return;
                }
                break;
            default:
                try {
                    if (rVar.f != null) {
                        rVar.f.pause();
                        rVar.b("onMediaPaused");
                    }
                } catch (Throwable th10) {
                    az5.i(th10);
                    return;
                }
                break;
        }
    }
}
