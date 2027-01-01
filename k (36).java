package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer;

import android.view.View;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p;
import defpackage.cv9;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public interface k extends p {
    void a(String str);

    cv9 b();

    void b(boolean z);

    View c();

    Object e(Continuation continuation);

    cv9 f();

    cv9 isPlaying();

    void pause();

    void play();

    void seekTo(long j);
}
