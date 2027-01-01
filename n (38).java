package com.moloco.sdk.internal.services.bidtoken.providers;

import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.H;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class n implements j {
    public final com.moloco.sdk.internal.services.q a;
    public final com.moloco.sdk.internal.services.f b;
    public m c;

    public n(com.moloco.sdk.internal.services.q qVar, com.moloco.sdk.internal.services.f fVar) {
        qVar.getClass();
        fVar.getClass();
        this.a = qVar;
        this.b = fVar;
        this.c = d();
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    public final void a() {
        this.c = d();
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    public final boolean b() {
        m mVarD = d();
        boolean z = !mVarD.equals(this.c);
        MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, "DSignalProvider", "[CBT] DSP needsRefresh: " + z + ", with current: " + mVarD + ", cached: " + this.c, false, 4, null);
        return z;
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    public final String c() {
        return "DSignalProvider";
    }

    public final m d() {
        H h2;
        com.moloco.sdk.internal.services.q qVar = this.a;
        try {
            int i2 = this.b.a.getResources().getConfiguration().orientation;
            if (i2 != 1) {
                h2 = i2 != 2 ? H.UNKNOWN : H.LANDSCAPE;
            } else {
                h2 = H.PORTRAIT;
            }
            qVar.getClass();
            String language = Locale.getDefault().getLanguage();
            language.getClass();
            Object systemService = qVar.a.getSystemService("input_method");
            systemService.getClass();
            InputMethodSubtype currentInputMethodSubtype = ((InputMethodManager) systemService).getCurrentInputMethodSubtype();
            return new m(h2, language, currentInputMethodSubtype != null ? currentInputMethodSubtype.getLocale() : null);
        } catch (Exception e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "DSignalProvider", "[CBT] DSP Error", e, false, 8, null);
            return new m(null, null, null);
        }
    }
}
