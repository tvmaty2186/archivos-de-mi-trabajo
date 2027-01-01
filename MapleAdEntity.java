package com.newleaf.app.android.victor.database;

import androidx.annotation.NonNull;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.newleaf.app.android.victor.base.BaseBean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class MapleAdEntity extends BaseBean implements RewardItem {
    private int adPositionType;
    private String chapterId;
    private String content;
    private int delayTime;
    private long expiredAt;

    @NonNull
    private String id;
    private int jumpType;
    private String jumpUrl;
    private String title;
    private String videoPath;
    private String videoPic;
    private String videoUrl;

    public MapleAdEntity(String str, String str2, String str3, long j, int i2, String str4, String str5, String str6, String str7, int i3, int i4, String str8) {
        this.id = str;
        this.videoUrl = str2;
        this.jumpUrl = str3;
        this.expiredAt = j;
        this.delayTime = i2;
        this.videoPath = str4;
        this.videoPic = str5;
        this.title = str6;
        this.content = str7;
        this.jumpType = i3;
        this.adPositionType = i4;
        this.chapterId = str8;
    }

    public int getAdPositionType() {
        return this.adPositionType;
    }

    @Override // com.google.android.gms.ads.rewarded.RewardItem
    public int getAmount() {
        return 0;
    }

    public String getChapterId() {
        return this.chapterId;
    }

    public String getContent() {
        return this.content;
    }

    public int getDelayTime() {
        return this.delayTime;
    }

    public long getExpiredAt() {
        return this.expiredAt;
    }

    public String getId() {
        return this.id;
    }

    public int getJumpType() {
        return this.jumpType;
    }

    public String getJumpUrl() {
        return this.jumpUrl;
    }

    public String getTitle() {
        return this.title;
    }

    @Override // com.google.android.gms.ads.rewarded.RewardItem
    @NonNull
    /* JADX INFO: renamed from: getType */
    public String mo484getType() {
        return null;
    }

    public String getVideoPath() {
        return this.videoPath;
    }

    public String getVideoPic() {
        return this.videoPic;
    }

    public String getVideoUrl() {
        return this.videoUrl;
    }

    public void setAdPositionType(int i2) {
        this.adPositionType = i2;
    }

    public void setChapterId(String str) {
        this.chapterId = str;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setDelayTime(int i2) {
        this.delayTime = i2;
    }

    public void setExpiredAt(long j) {
        this.expiredAt = j;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setJumpType(int i2) {
        this.jumpType = i2;
    }

    public void setJumpUrl(String str) {
        this.jumpUrl = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setVideoPath(String str) {
        this.videoPath = str;
    }

    public void setVideoPic(String str) {
        this.videoPic = str;
    }

    public void setVideoUrl(String str) {
        this.videoUrl = str;
    }

    public MapleAdEntity() {
    }
}
