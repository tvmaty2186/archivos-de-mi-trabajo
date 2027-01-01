package com.aliyun.player;

import com.aliyun.player.source.PlayAuthInfo;
import com.aliyun.player.source.StsInfo;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface AliListPlayer extends UrlListPlayer, AliPlayer {
    void addVid(String str, String str2);

    boolean moveTo(String str, PlayAuthInfo playAuthInfo);

    boolean moveTo(String str, StsInfo stsInfo);

    boolean moveToNext(PlayAuthInfo playAuthInfo);

    boolean moveToNext(StsInfo stsInfo);

    @Deprecated
    boolean moveToNextWithPrerendered(PlayAuthInfo playAuthInfo);

    @Deprecated
    boolean moveToNextWithPrerendered(StsInfo stsInfo);

    boolean moveToPrev(PlayAuthInfo playAuthInfo);

    boolean moveToPrev(StsInfo stsInfo);

    void setDefinition(String str);
}
