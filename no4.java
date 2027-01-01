package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.view.ViewGroup;
import com.google.ads.interactivemedia.v3.api.AdPodInfo;
import com.google.ads.interactivemedia.v3.api.player.AdMediaInfo;
import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.newleaf.app.android.victor.ad.ima.IMAPlayerAdapterWithPreload$PlayerState;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.ArrayList;
import java.util.Timer;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class no4 extends hw6 {
    public BaseEpisodeEntity B;
    public xw5 D;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MediaPlayer f3738h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AudioManager f3739i;
    public ViewGroup j;
    public final bo4 k;
    public final ro4 l;
    public Timer n;
    public int o;
    public AdMediaInfo p;
    public AdPodInfo q;
    public AdMediaInfo r;
    public String s;
    public boolean t;
    public IMAPlayerAdapterWithPreload$PlayerState v;
    public boolean x;
    public boolean z;
    public final ArrayList m = new ArrayList();
    public final ArrayList u = new ArrayList();
    public double w = -100.0d;
    public final kc y = new kc(lc.f3552h, "ima_ad");
    public boolean A = true;
    public String C = "";

    public no4(MediaPlayer mediaPlayer, AudioManager audioManager, ViewGroup viewGroup, bo4 bo4Var, ro4 ro4Var) {
        this.f3738h = mediaPlayer;
        this.f3739i = audioManager;
        this.j = viewGroup;
        this.k = bo4Var;
        this.l = ro4Var;
        z0();
    }

    public final void A0() {
        AdMediaInfo adMediaInfo = this.r;
        if (adMediaInfo != null) {
            ArrayList arrayList = this.m;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((VideoAdPlayer.VideoAdPlayerCallback) obj).onPlay(adMediaInfo);
            }
        }
    }

    public final void B0(boolean z) {
        this.z = z;
        kc kcVar = this.y;
        if (z) {
            kcVar.c();
        } else {
            kcVar.b();
        }
    }

    public final void C0(AdMediaInfo adMediaInfo) {
        String t_book_id;
        String chapter_id;
        String book_id;
        adMediaInfo.getClass();
        MediaPlayer mediaPlayer = this.f3738h;
        bo4 bo4Var = this.k;
        if (mediaPlayer == null || !bo4Var.l()) {
            w0();
            bo4Var.skip();
            return;
        }
        try {
            mediaPlayer.start();
            this.v = IMAPlayerAdapterWithPreload$PlayerState.PLAYING;
            this.r = adMediaInfo;
            this.x = false;
            int i2 = 1;
            B0(true);
            bo4Var.r();
            if (this.n == null) {
                this.n = new Timer();
                at1 at1Var = new at1(this, i2);
                Timer timer = this.n;
                if (timer != null) {
                    timer.schedule(at1Var, 250L, 250L);
                }
            }
            int i3 = this instanceof jo4 ? 20005 : 20004;
            c cVar = lt8.a;
            Integer numValueOf = Integer.valueOf(i3);
            String strValueOf = String.valueOf(this.w);
            BaseEpisodeEntity baseEpisodeEntity = this.B;
            String str = (baseEpisodeEntity == null || (book_id = baseEpisodeEntity.getBook_id()) == null) ? "" : book_id;
            BaseEpisodeEntity baseEpisodeEntity2 = this.B;
            String str2 = (baseEpisodeEntity2 == null || (chapter_id = baseEpisodeEntity2.getChapter_id()) == null) ? "" : chapter_id;
            BaseEpisodeEntity baseEpisodeEntity3 = this.B;
            Integer numValueOf2 = Integer.valueOf(baseEpisodeEntity3 != null ? baseEpisodeEntity3.getSerial_number() : 0);
            BaseEpisodeEntity baseEpisodeEntity4 = this.B;
            c.n1(cVar, "start", 0, numValueOf, strValueOf, "", "", str, str2, numValueOf2, (baseEpisodeEntity4 == null || (t_book_id = baseEpisodeEntity4.getT_book_id()) == null) ? "" : t_book_id, null, null, "ima", null, x0(), this.C, null, null, null, null, null, null, null, null, null, null, 67054592);
        } catch (Exception e) {
            e.printStackTrace();
            w0();
            bo4Var.skip();
        }
    }

    public final void D0() {
        Timer timer = this.n;
        if (timer != null) {
            timer.getClass();
            timer.cancel();
            this.n = null;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public final void addCallback(VideoAdPlayer.VideoAdPlayerCallback videoAdPlayerCallback) {
        videoAdPlayerCallback.getClass();
        this.m.add(videoAdPlayerCallback);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.AdProgressProvider
    public final VideoProgressUpdate getAdProgress() {
        MediaPlayer mediaPlayer;
        long currentPosition = 0;
        try {
            MediaPlayer mediaPlayer2 = this.f3738h;
            if (mediaPlayer2 != null && mediaPlayer2.isPlaying() && (mediaPlayer = this.f3738h) != null) {
                currentPosition = mediaPlayer.getCurrentPosition();
            }
        } catch (Exception unused) {
        }
        return new VideoProgressUpdate(currentPosition, this.o);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VolumeProvider
    public final int getVolume() {
        AudioManager audioManager = this.f3739i;
        double streamVolume = audioManager.getStreamVolume(3);
        double streamMaxVolume = audioManager.getStreamMaxVolume(3);
        if (streamMaxVolume <= 0.0d) {
            return 1;
        }
        return (int) ((streamVolume / streamMaxVolume) * 100.0d);
    }

    public void loadAd(AdMediaInfo adMediaInfo, AdPodInfo adPodInfo) {
        String t_book_id;
        String chapter_id;
        String book_id;
        adMediaInfo.getClass();
        adPodInfo.getClass();
        adPodInfo.toString();
        this.q = adPodInfo;
        this.A = adPodInfo.getTimeOffset() == 0.0d;
        double d = this.w;
        double timeOffset = adPodInfo.getTimeOffset();
        ArrayList arrayList = this.u;
        bo4 bo4Var = this.k;
        if (d == timeOffset) {
            rp6 rp6Var = new rp6();
            rp6Var.a = "";
            rp6Var.b = adMediaInfo;
            arrayList.add(rp6Var);
            bo4Var.f(adMediaInfo, adPodInfo);
            return;
        }
        this.v = IMAPlayerAdapterWithPreload$PlayerState.LOADED;
        arrayList.clear();
        bo4Var.k(adMediaInfo, adPodInfo);
        this.t = false;
        try {
            MediaPlayer mediaPlayer = this.f3738h;
            if (mediaPlayer != null) {
                mediaPlayer.reset();
            }
            MediaPlayer mediaPlayer2 = this.f3738h;
            if (mediaPlayer2 != null) {
                mediaPlayer2.setDataSource(adMediaInfo.getUrl());
            }
            MediaPlayer mediaPlayer3 = this.f3738h;
            if (mediaPlayer3 != null) {
                mediaPlayer3.prepareAsync();
            }
        } catch (Exception e) {
            e.printStackTrace();
            w0();
            bo4Var.skip();
        }
        this.p = adMediaInfo;
        this.w = adPodInfo.getTimeOffset();
        c cVar = lt8.a;
        BaseEpisodeEntity baseEpisodeEntity = this.B;
        String str = (baseEpisodeEntity == null || (book_id = baseEpisodeEntity.getBook_id()) == null) ? "" : book_id;
        BaseEpisodeEntity baseEpisodeEntity2 = this.B;
        String str2 = (baseEpisodeEntity2 == null || (chapter_id = baseEpisodeEntity2.getChapter_id()) == null) ? "" : chapter_id;
        BaseEpisodeEntity baseEpisodeEntity3 = this.B;
        int serial_number = baseEpisodeEntity3 != null ? baseEpisodeEntity3.getSerial_number() : 0;
        BaseEpisodeEntity baseEpisodeEntity4 = this.B;
        c.n1(cVar, "load", null, 20004, String.valueOf(this.w), null, null, str, str2, Integer.valueOf(serial_number), (baseEpisodeEntity4 == null || (t_book_id = baseEpisodeEntity4.getT_book_id()) == null) ? "" : t_book_id, null, null, "ima", null, x0(), this.C, null, null, null, null, null, null, null, null, null, null, 67054642);
    }

    public void playAd(AdMediaInfo adMediaInfo) {
        adMediaInfo.getClass();
        adMediaInfo.getUrl();
        IMAPlayerAdapterWithPreload$PlayerState iMAPlayerAdapterWithPreload$PlayerState = this.v;
        int i2 = iMAPlayerAdapterWithPreload$PlayerState == null ? -1 : mo4.$EnumSwitchMapping$0[iMAPlayerAdapterWithPreload$PlayerState.ordinal()];
        int i3 = 0;
        if (i2 == 1) {
            A0();
        } else {
            if (i2 == 2) {
                AdMediaInfo adMediaInfo2 = this.r;
                if (adMediaInfo2 != null) {
                    ArrayList arrayList = this.m;
                    int size = arrayList.size();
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
        this.t = false;
        String str = this.s;
        bo4 bo4Var = this.k;
        if (str == null || str.length() == 0) {
            IMAPlayerAdapterWithPreload$PlayerState iMAPlayerAdapterWithPreload$PlayerState2 = this.v;
            if (iMAPlayerAdapterWithPreload$PlayerState2 != IMAPlayerAdapterWithPreload$PlayerState.PREPARED && iMAPlayerAdapterWithPreload$PlayerState2 != IMAPlayerAdapterWithPreload$PlayerState.PAUSED) {
                AdPodInfo adPodInfo = this.q;
                bo4Var.h(adPodInfo != null ? adPodInfo.getAdPosition() : 1);
                this.t = true;
                return;
            } else {
                C0(adMediaInfo);
                if (this.z) {
                    A0();
                    return;
                }
                return;
            }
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
            this.t = true;
        } catch (Exception e) {
            e.printStackTrace();
            w0();
            bo4Var.skip();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public final void release() {
        D0();
        this.A = true;
        B0(false);
        this.w = -100.0d;
        this.v = IMAPlayerAdapterWithPreload$PlayerState.IDLE;
        this.t = false;
        try {
            MediaPlayer mediaPlayer = this.f3738h;
            if (mediaPlayer != null) {
                mediaPlayer.reset();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.r = null;
        this.p = null;
        this.q = null;
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public final void removeCallback(VideoAdPlayer.VideoAdPlayerCallback videoAdPlayerCallback) {
        videoAdPlayerCallback.getClass();
        this.m.remove(videoAdPlayerCallback);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public final void stopAd(AdMediaInfo adMediaInfo) {
        adMediaInfo.getClass();
        this.s = null;
        if (!y0()) {
            this.w = -100.0d;
            B0(false);
            this.v = IMAPlayerAdapterWithPreload$PlayerState.IDLE;
            this.t = false;
            try {
                MediaPlayer mediaPlayer = this.f3738h;
                if (mediaPlayer != null) {
                    mediaPlayer.reset();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            D0();
            this.r = null;
            return;
        }
        Object objRemove = this.u.remove(0);
        objRemove.getClass();
        rp6 rp6Var = (rp6) objRemove;
        this.t = false;
        this.r = null;
        try {
            MediaPlayer mediaPlayer2 = this.f3738h;
            if (mediaPlayer2 != null) {
                mediaPlayer2.reset();
            }
            MediaPlayer mediaPlayer3 = this.f3738h;
            if (mediaPlayer3 != null) {
                mediaPlayer3.setDataSource(rp6Var.a);
            }
            MediaPlayer mediaPlayer4 = this.f3738h;
            if (mediaPlayer4 != null) {
                mediaPlayer4.prepareAsync();
            }
            this.v = IMAPlayerAdapterWithPreload$PlayerState.LOADED;
            this.p = rp6Var.b;
        } catch (Exception e2) {
            e2.printStackTrace();
            w0();
            this.k.skip();
        }
    }

    public final void w0() {
        B0(false);
        this.t = false;
        D0();
    }

    public final int x0() {
        AdPodInfo adPodInfo = this.q;
        if (adPodInfo != null) {
            return (int) adPodInfo.getTimeOffset();
        }
        return -2;
    }

    public final boolean y0() {
        ArrayList arrayList = this.u;
        if (!arrayList.isEmpty()) {
            rp6 rp6Var = (rp6) CollectionsKt.R(0, arrayList);
            String str = rp6Var != null ? rp6Var.a : null;
            if (str != null && str.length() != 0) {
                return true;
            }
        }
        return false;
    }

    public void z0() {
        MediaPlayer mediaPlayer = this.f3738h;
        int i2 = 1;
        if (mediaPlayer != null) {
            mediaPlayer.setOnPreparedListener(new ho4(this, 1));
        }
        MediaPlayer mediaPlayer2 = this.f3738h;
        if (mediaPlayer2 != null) {
            mediaPlayer2.setOnErrorListener(new kj0(this, i2));
        }
        MediaPlayer mediaPlayer3 = this.f3738h;
        if (mediaPlayer3 != null) {
            mediaPlayer3.setOnCompletionListener(new ko4(this, 0));
        }
        MediaPlayer mediaPlayer4 = this.f3738h;
        if (mediaPlayer4 != null) {
            mediaPlayer4.setOnInfoListener(new MediaPlayer.OnInfoListener() { // from class: lo4
                @Override // android.media.MediaPlayer.OnInfoListener
                public final boolean onInfo(MediaPlayer mediaPlayer5, int i3, int i4) {
                    ViewGroup viewGroup;
                    Context context;
                    xw5 xw5Var;
                    no4 no4Var = this.a;
                    if (!no4Var.z || (viewGroup = no4Var.j) == null || (context = viewGroup.getContext()) == null) {
                        return false;
                    }
                    if (i3 != 701) {
                        if (i3 != 702 || (xw5Var = no4Var.D) == null) {
                            return false;
                        }
                        xw5Var.dismiss();
                        return false;
                    }
                    if (no4Var.D == null) {
                        no4Var.D = new xw5(context);
                    }
                    xw5 xw5Var2 = no4Var.D;
                    if (xw5Var2 == null) {
                        return false;
                    }
                    xw5Var2.show();
                    return false;
                }
            });
        }
    }
}
