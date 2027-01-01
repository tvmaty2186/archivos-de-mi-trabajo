package com.facebook;

import androidx.activity.result.ActivityResult;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidActivity;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity;
import defpackage.y9;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b0 implements com.facebook.internal.r, y9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b0(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // com.facebook.internal.r
    public void c(boolean z) {
        FacebookException._init_$lambda$0((String) this.b, z);
    }

    @Override // defpackage.y9
    public void onActivityResult(Object obj) {
        int i2 = this.a;
        Object obj2 = this.b;
        switch (i2) {
            case 1:
                ActivityResult activityResult = (ActivityResult) obj;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.n nVar = ((MraidActivity) obj2).C;
                if (nVar == null) {
                    Intrinsics.h("storeInstallerImpl");
                    throw null;
                }
                activityResult.getResultCode();
                nVar.a();
                return;
            default:
                ActivityResult activityResult2 = (ActivityResult) obj;
                kotlinx.coroutines.flow.b0 b0Var = VastActivity.A;
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                MolocoLogger.info$default(molocoLogger, "VastActivity", "Activity result received: resultCode=" + activityResult2.getResultCode(), null, false, 12, null);
                MolocoLogger.info$default(molocoLogger, "VastActivity", "Activity result received: resultData=" + activityResult2.getData(), null, false, 12, null);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.n nVar2 = ((VastActivity) obj2).z;
                if (nVar2 == null) {
                    Intrinsics.h("storeInstallerImpl");
                    throw null;
                }
                activityResult2.getResultCode();
                nVar2.a();
                return;
        }
    }
}
