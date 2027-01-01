package defpackage;

import android.media.MediaPlayer;
import com.google.ads.interactivemedia.v3.api.player.AdMediaInfo;
import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer;
import com.vungle.ads.internal.ui.view.d;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class kj0 implements MediaPlayer.OnErrorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kj0(nj0 nj0Var, String str) {
        this.a = 0;
        this.b = str;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i2, int i3) {
        int i4 = this.a;
        int i5 = 0;
        Object obj = this.b;
        switch (i4) {
            case 0:
                rv.C("BgmPlayerManager", "bgmPlayer error what = " + i2);
                nj0.c(String.valueOf(i2), (String) obj, jl5.e(i2, i3, "what = ", " ,extra = "));
                return false;
            case 1:
                no4 no4Var = (no4) obj;
                no4Var.w0();
                ArrayList arrayList = no4Var.m;
                AdMediaInfo adMediaInfo = no4Var.r;
                if (adMediaInfo != null) {
                    int size = arrayList.size();
                    while (i5 < size) {
                        Object obj2 = arrayList.get(i5);
                        i5++;
                        ((VideoAdPlayer.VideoAdPlayerCallback) obj2).onError(adMediaInfo);
                    }
                    return true;
                }
                AdMediaInfo adMediaInfo2 = no4Var.p;
                if (adMediaInfo2 == null) {
                    return true;
                }
                int size2 = arrayList.size();
                while (i5 < size2) {
                    Object obj3 = arrayList.get(i5);
                    i5++;
                    ((VideoAdPlayer.VideoAdPlayerCallback) obj3).onError(adMediaInfo2);
                }
                return true;
            default:
                return d.b((d) obj, mediaPlayer, i2, i3);
        }
    }

    public /* synthetic */ kj0(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }
}
