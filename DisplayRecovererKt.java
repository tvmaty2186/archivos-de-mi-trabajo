package com.unity3d.ads.adplayer;

import android.content.Context;
import com.unity3d.ads.adplayer.AndroidShowOptions;
import com.unity3d.ads.adplayer.DisplayRecoverer;
import com.unity3d.ads.adplayer.DisplayRecovererKt;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.FocusRepository;
import com.unity3d.ads.core.data.repository.OrientationRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import defpackage.ws1;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a0\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000¨\u0006\f"}, d2 = {"displayRecovererFactory", "Lcom/unity3d/ads/adplayer/DisplayRecovererFactory;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "focusRepository", "Lcom/unity3d/ads/core/data/repository/FocusRepository;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "context", "Landroid/content/Context;", "orientationRepository", "Lcom/unity3d/ads/core/data/repository/OrientationRepository;", "unity-ads_defaultRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DisplayRecovererKt {
    @NotNull
    public static final DisplayRecovererFactory displayRecovererFactory(@NotNull final SessionRepository sessionRepository, @NotNull final FocusRepository focusRepository, @NotNull final SendDiagnosticEvent sendDiagnosticEvent, @NotNull final Context context, @NotNull final OrientationRepository orientationRepository) {
        sessionRepository.getClass();
        focusRepository.getClass();
        sendDiagnosticEvent.getClass();
        context.getClass();
        orientationRepository.getClass();
        return new DisplayRecovererFactory() { // from class: uw2
            @Override // com.unity3d.ads.adplayer.DisplayRecovererFactory
            public final DisplayRecoverer create(String str, AdObject adObject, AndroidShowOptions androidShowOptions, ws1 ws1Var) {
                return DisplayRecovererKt.displayRecovererFactory$lambda$1(sessionRepository, focusRepository, sendDiagnosticEvent, context, orientationRepository, str, adObject, androidShowOptions, ws1Var);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisplayRecoverer displayRecovererFactory$lambda$1(SessionRepository sessionRepository, FocusRepository focusRepository, SendDiagnosticEvent sendDiagnosticEvent, Context context, OrientationRepository orientationRepository, String str, AdObject adObject, AndroidShowOptions androidShowOptions, ws1 ws1Var) {
        str.getClass();
        androidShowOptions.getClass();
        ws1Var.getClass();
        if (!sessionRepository.getFeatureFlags().getRecoverFullscreenDisplayEnabled()) {
            return null;
        }
        DisplayRecoverer displayRecoverer = new DisplayRecoverer(str, adObject, sessionRepository, focusRepository, sendDiagnosticEvent, context, orientationRepository, androidShowOptions);
        displayRecoverer.start(ws1Var);
        return displayRecoverer;
    }
}
