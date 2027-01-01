package com.aliyun.player;

import com.aliyun.player.nativeclass.PreloadConfig;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface UrlListPlayer extends IListPlayer, UrlPlayer {
    void addUrl(String str, String str2);

    void addUrl(String str, String str2, PreloadConfig preloadConfig);

    @Deprecated
    IPlayer getPreRenderPlayer();

    boolean moveTo(String str);

    boolean moveToNext();

    @Deprecated
    boolean moveToNextWithPrerendered();

    boolean moveToPrev();

    void updatePreloadConfig(PreloadConfig preloadConfig);

    void updatePreloadConfig(String str, PreloadConfig preloadConfig);
}
