package defpackage;

import com.newleaf.app.android.victor.hall.bean.KoreanRating;
import com.newleaf.app.android.victor.hall.bean.RankTag;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public interface sp4 {
    String getBookId();

    String getBookPic();

    String getBookTitle();

    int getBookType();

    int getCollectCount();

    BaseEpisodeEntity getCurBaseEpisodeEntity();

    List getICast();

    KoreanRating getKoreanRating();

    int getLatestEpisode();

    RankTag getRankTag();

    String getScheduleText();

    int getSerialStatus();

    String getSpecialDesc();

    String getTBookId();

    List getTagList();

    int isCollect();

    void setCollect(int i2);

    void setCollectCount(int i2);
}
