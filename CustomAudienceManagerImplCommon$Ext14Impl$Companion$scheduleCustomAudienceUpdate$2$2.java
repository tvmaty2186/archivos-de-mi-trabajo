package androidx.privacysandbox.ads.adservices.customaudience;

import android.adservices.common.AdServicesOutcomeReceiver;
import defpackage.px8;
import defpackage.xz0;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\n\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u00012\u00020\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\u00020\u00072\n\u0010\n\u001a\u00060\u0003j\u0002`\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"androidx/privacysandbox/ads/adservices/customaudience/CustomAudienceManagerImplCommon$Ext14Impl$Companion$scheduleCustomAudienceUpdate$2$2", "Landroid/adservices/common/AdServicesOutcomeReceiver;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "result", "", "onResult", "(Ljava/lang/Object;)V", "error", "onError", "(Ljava/lang/Exception;)V", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CustomAudienceManagerImplCommon$Ext14Impl$Companion$scheduleCustomAudienceUpdate$2$2 extends AtomicBoolean implements AdServicesOutcomeReceiver {
    final /* synthetic */ xz0 $continuation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomAudienceManagerImplCommon$Ext14Impl$Companion$scheduleCustomAudienceUpdate$2$2(xz0 xz0Var) {
        super(false);
        this.$continuation = xz0Var;
    }

    public void onError(Exception error) {
        error.getClass();
        if (compareAndSet(false, true)) {
            xz0 xz0Var = this.$continuation;
            px8 px8Var = Result.Companion;
            xz0Var.resumeWith(Result.m806constructorimpl(new Result.Failure(error)));
        }
    }

    public void onResult(Object result) {
        result.getClass();
        if (compareAndSet(false, true)) {
            this.$continuation.resumeWith(Result.m806constructorimpl(result));
        }
    }
}
