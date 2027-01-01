package io.adjoe.core.net;

import android.content.Context;
import io.adjoe.internal.InitType;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.sdk.PlaytimeGender;
import io.adjoe.sdk.PlaytimeOptions;
import io.adjoe.sdk.PlaytimeUserProfile;
import io.adjoe.sdk.internal.StartupInitializer;
import java.util.Date;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class df extends Lambda implements Function0 {
    public final /* synthetic */ Context a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public df(StartupInitializer startupInitializer, Context context) {
        super(0);
        this.a = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (!d6.b.get()) {
            Context context = this.a;
            LogTag logTag = StartupInitializer.a;
            PlaytimeOptions playtimeOptions = new PlaytimeOptions();
            cf cfVar = (cf) z3.Z.getValue();
            cfVar.getClass();
            String str = cfVar.a.get("g", "");
            if (str != null) {
                playtimeOptions.setUserId(str);
            }
            String str2 = cfVar.a.get("bb", "");
            String str3 = cfVar.a.get("bc", "");
            if (str2 == null || str2.length() <= 0) {
                str2 = null;
            }
            PlaytimeGender genderFromBackendResponse = str2 != null ? PlaytimeUserProfile.INSTANCE.getGenderFromBackendResponse(str2) : null;
            if (str3 == null || str3.length() <= 0) {
                str3 = null;
            }
            Date dateG = str3 != null ? io.adjoe.sdk.internal.o.g(str3) : null;
            playtimeOptions.userProfile = (genderFromBackendResponse == null && dateG == null) ? null : new PlaytimeUserProfile(genderFromBackendResponse, dateG);
            playtimeOptions.wrapper = ((r6) z3.f.getValue()).a.a();
            JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Wrapper");
            logDebug.withTag(StartupInitializer.a);
            logDebug.withData("wrapper", playtimeOptions.wrapper);
            logDebug.log();
            LogTag logTag2 = k9.a;
            k9.a(context, (String) null, playtimeOptions, InitType.AUTO, new ef(), 32);
        }
        return Unit.a;
    }
}
