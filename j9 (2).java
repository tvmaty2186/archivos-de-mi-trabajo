package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeInitialisationListener;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class j9 implements PlaytimeInitialisationListener {
    public final /* synthetic */ PlaytimeInitialisationListener a;

    public j9(PlaytimeInitialisationListener playtimeInitialisationListener) {
        this.a = playtimeInitialisationListener;
    }

    @Override // io.adjoe.sdk.PlaytimeInitialisationListener
    public final void onInitialisationError(Exception exc) {
        PlaytimeInitialisationListener playtimeInitialisationListener = this.a;
        if (playtimeInitialisationListener != null) {
            playtimeInitialisationListener.onInitialisationError(exc);
        }
        k9.a();
    }

    @Override // io.adjoe.sdk.PlaytimeInitialisationListener
    public final void onInitialisationFinished() {
        PlaytimeInitialisationListener playtimeInitialisationListener = this.a;
        if (playtimeInitialisationListener != null) {
            playtimeInitialisationListener.onInitialisationFinished();
        }
        k9.a();
    }
}
