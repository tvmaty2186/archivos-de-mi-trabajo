package com.aliyun.loader;

import com.aliyun.player.nativeclass.PreloadConfig;
import com.aliyun.player.source.SourceBase;
import com.aliyun.player.source.UrlSource;
import com.aliyun.player.source.VidAuth;
import com.aliyun.player.source.VidSts;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class PreloadTask {
    private final PreloadConfig preloadConfig;
    private final SourceBase source;

    public PreloadTask(UrlSource urlSource, PreloadConfig preloadConfig) {
        this.source = urlSource;
        this.preloadConfig = preloadConfig;
    }

    public PreloadConfig getPreloadConfig() {
        return this.preloadConfig;
    }

    public SourceBase getSource() {
        return this.source;
    }

    public PreloadTask(VidAuth vidAuth, PreloadConfig preloadConfig) {
        this.source = vidAuth;
        this.preloadConfig = preloadConfig;
    }

    public PreloadTask(VidSts vidSts, PreloadConfig preloadConfig) {
        this.source = vidSts;
        this.preloadConfig = preloadConfig;
    }
}
