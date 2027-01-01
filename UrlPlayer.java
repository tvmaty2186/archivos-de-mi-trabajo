package com.aliyun.player;

import com.aliyun.player.nativeclass.PlayerConfig;
import com.aliyun.player.source.BitStreamSource;
import com.aliyun.player.source.SourceBase;
import com.aliyun.player.source.UrlSource;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface UrlPlayer extends IPlayer {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface OnURLSourceExpiredListener {
        void onUrlSourceExpired(UrlSource urlSource, SourceRefreshCallback<UrlSource> sourceRefreshCallback);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface SourceRefreshCallback<T extends SourceBase> {
        void onError(String str);

        void onSuccess(T t);
    }

    void enableDowngrade(UrlSource urlSource, PlayerConfig playerConfig);

    void setDataSource(BitStreamSource bitStreamSource);

    void setDataSource(UrlSource urlSource);

    void setOnURLSourceExpiredListener(OnURLSourceExpiredListener onURLSourceExpiredListener);
}
