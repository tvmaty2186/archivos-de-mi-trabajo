package defpackage;

import android.media.MediaPlayer;
import com.google.ads.interactivemedia.v3.api.AdPodInfo;
import com.google.ads.interactivemedia.v3.api.player.AdMediaInfo;
import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer;
import com.newleaf.app.android.victor.ad.ima.IMAPlayerAdapterWithPreload$PlayerState;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class jo4 extends no4 {
    @Override // defpackage.no4, com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public final void loadAd(AdMediaInfo adMediaInfo, AdPodInfo adPodInfo) {
        String t_book_id;
        String chapter_id;
        String book_id;
        adMediaInfo.getClass();
        adPodInfo.getClass();
        adPodInfo.toString();
        this.q = adPodInfo;
        this.A = adPodInfo.getTimeOffset() == 0.0d;
        this.v = IMAPlayerAdapterWithPreload$PlayerState.LOADED;
        this.k.k(adMediaInfo, adPodInfo);
        this.p = adMediaInfo;
        c cVar = lt8.a;
        String strValueOf = String.valueOf(adPodInfo.getTimeOffset());
        int iX0 = x0();
        BaseEpisodeEntity baseEpisodeEntity = this.B;
        String str = (baseEpisodeEntity == null || (book_id = baseEpisodeEntity.getBook_id()) == null) ? "" : book_id;
        BaseEpisodeEntity baseEpisodeEntity2 = this.B;
        String str2 = (baseEpisodeEntity2 == null || (chapter_id = baseEpisodeEntity2.getChapter_id()) == null) ? "" : chapter_id;
        BaseEpisodeEntity baseEpisodeEntity3 = this.B;
        int serial_number = baseEpisodeEntity3 != null ? baseEpisodeEntity3.getSerial_number() : 0;
        BaseEpisodeEntity baseEpisodeEntity4 = this.B;
        c.n1(cVar, "load", null, 20005, strValueOf, null, null, str, str2, Integer.valueOf(serial_number), (baseEpisodeEntity4 == null || (t_book_id = baseEpisodeEntity4.getT_book_id()) == null) ? "" : t_book_id, null, null, "ima", null, iX0, this.C, null, null, null, null, null, null, null, null, null, null, 67054642);
    }

    @Override // defpackage.no4, com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public final void playAd(AdMediaInfo adMediaInfo) {
        adMediaInfo.getClass();
        IMAPlayerAdapterWithPreload$PlayerState iMAPlayerAdapterWithPreload$PlayerState = this.v;
        int i2 = iMAPlayerAdapterWithPreload$PlayerState == null ? -1 : io4.$EnumSwitchMapping$0[iMAPlayerAdapterWithPreload$PlayerState.ordinal()];
        if (i2 == 1) {
            A0();
        } else {
            if (i2 == 2) {
                AdMediaInfo adMediaInfo2 = this.r;
                if (adMediaInfo2 != null) {
                    ArrayList arrayList = this.m;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        ((VideoAdPlayer.VideoAdPlayerCallback) obj).onResume(adMediaInfo2);
                    }
                }
                C0(adMediaInfo);
                return;
            }
            if (i2 == 3 || i2 == 4) {
                return;
            }
        }
        String str = this.s;
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            MediaPlayer mediaPlayer = this.f3738h;
            if (mediaPlayer != null) {
                mediaPlayer.reset();
            }
            MediaPlayer mediaPlayer2 = this.f3738h;
            if (mediaPlayer2 != null) {
                mediaPlayer2.setDataSource(this.s);
            }
            MediaPlayer mediaPlayer3 = this.f3738h;
            if (mediaPlayer3 != null) {
                mediaPlayer3.prepareAsync();
            }
        } catch (Exception e) {
            e.printStackTrace();
            w0();
            this.k.skip();
        }
    }

    @Override // defpackage.no4
    public final void z0() {
        super.z0();
        MediaPlayer mediaPlayer = this.f3738h;
        if (mediaPlayer != null) {
            mediaPlayer.setOnPreparedListener(new ho4(this, 0));
        }
    }
}
