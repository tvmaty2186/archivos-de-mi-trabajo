package defpackage;

import android.os.SystemClock;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.novel.read.fragment.NovelControlPanelFragment;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.ad.g;
import com.newleaf.app.android.victor.ad.mapleAd.a;
import com.newleaf.app.android.victor.manager.k;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class sg implements uc {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sg(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.uc
    public final void A(String str, double d, String str2, AdFormat adFormat) {
        int i2 = this.a;
        str2.getClass();
        adFormat.getClass();
        switch (i2) {
            case 0:
                g gVar = (g) this.b;
                xw5 xw5Var = gVar.s;
                if (xw5Var != null) {
                    xw5Var.dismiss();
                }
                gVar.s = null;
                uc ucVar = gVar.j;
                if (ucVar != null) {
                    ucVar.A(str, d, str2, adFormat);
                }
                break;
        }
    }

    @Override // defpackage.uc
    public final void d(String str, String str2, AdFormat adFormat) {
        switch (this.a) {
            case 0:
                ij6.v(str, str2, adFormat);
                uc ucVar = ((g) this.b).j;
                if (ucVar != null) {
                    ucVar.d(str, str2, adFormat);
                }
                break;
            default:
                ij6.v(str, str2, adFormat);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0026  */
    @Override // defpackage.uc
    public final void h(String str, String str2, AdFormat adFormat) {
        Integer numValueOf;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ij6.v(str, str2, adFormat);
                g gVar = (g) obj;
                xw5 xw5Var = gVar.s;
                if (xw5Var != null) {
                    xw5Var.dismiss();
                }
                gVar.s = null;
                uc ucVar = gVar.j;
                if (ucVar != null) {
                    ucVar.h(str, str2, adFormat);
                }
                break;
            default:
                NovelControlPanelFragment novelControlPanelFragment = (NovelControlPanelFragment) obj;
                ij6.v(str, str2, adFormat);
                if (adFormat == AdFormat.REWARDED) {
                    long j = novelControlPanelFragment.l;
                    boolean z = novelControlPanelFragment.m;
                    if (j <= 0 || z || !os6.a.h()) {
                        numValueOf = null;
                    } else {
                        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
                        if (jElapsedRealtime < 0) {
                            jElapsedRealtime = 0;
                        }
                        long j2 = jElapsedRealtime / 1000;
                        if (j2 > 2147483647L) {
                            j2 = 2147483647L;
                        }
                        int i3 = (int) j2;
                        numValueOf = Integer.valueOf(i3);
                        int ad_play_min_time = k.k.r().getAd_play_min_time();
                        if (ad_play_min_time <= 0) {
                            ad_play_min_time = 60;
                        }
                        if (i3 < ad_play_min_time) {
                            numValueOf = null;
                        }
                    }
                    if (novelControlPanelFragment.m) {
                        novelControlPanelFragment.A().i0(null, null);
                    } else if (numValueOf != null) {
                        novelControlPanelFragment.A().i0(numValueOf, 1);
                    }
                    novelControlPanelFragment.l = 0L;
                    novelControlPanelFragment.m = false;
                }
                Lazy lazy = g.u;
                n39.o().p();
                a aVar = a.a;
                a.n();
                break;
        }
    }

    @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
    public final void onUserEarnedReward(RewardItem rewardItem) {
        int i2 = this.a;
        Object obj = this.b;
        rewardItem.getClass();
        switch (i2) {
            case 0:
                uc ucVar = ((g) obj).j;
                if (ucVar != null) {
                    ucVar.onUserEarnedReward(rewardItem);
                }
                break;
            default:
                ((NovelControlPanelFragment) obj).m = true;
                break;
        }
    }

    @Override // defpackage.uc
    public final void s(LoadAdError loadAdError, String str, AdFormat adFormat) {
        int i2 = this.a;
        str.getClass();
        adFormat.getClass();
        switch (i2) {
            case 0:
                g gVar = (g) this.b;
                xw5 xw5Var = gVar.s;
                if (xw5Var != null) {
                    xw5Var.dismiss();
                }
                gVar.s = null;
                uc ucVar = gVar.j;
                if (ucVar != null) {
                    ucVar.s(loadAdError, str, adFormat);
                }
                break;
            default:
                rv.C("rs_novel", "onAdFailedToLoad: " + loadAdError);
                break;
        }
    }

    @Override // defpackage.uc
    public final void t(String str) {
        AdReportInfo adReportInfoConvertToAdReportInfo;
        int i2 = this.a;
        Object obj = this.b;
        str.getClass();
        switch (i2) {
            case 0:
                uc ucVar = ((g) obj).j;
                if (ucVar != null) {
                    ucVar.t(str);
                }
                break;
            default:
                NovelControlPanelFragment novelControlPanelFragment = (NovelControlPanelFragment) obj;
                Lazy lazy = novelControlPanelFragment.f823i;
                if (((xc) lazy.getValue()).a()) {
                    Lazy lazy2 = g.u;
                    g gVarO = n39.o();
                    BookChapterEntity bookChapterEntityK = novelControlPanelFragment.A().k();
                    if (bookChapterEntityK == null || (adReportInfoConvertToAdReportInfo = bookChapterEntityK.convertToAdReportInfo()) == null) {
                        adReportInfoConvertToAdReportInfo = null;
                    } else {
                        adReportInfoConvertToAdReportInfo.setLocation(20002);
                        adReportInfoConvertToAdReportInfo.setPlayTraceId(novelControlPanelFragment.A().l);
                    }
                    gVarO.r(adReportInfoConvertToAdReportInfo, true);
                }
                ((xc) lazy.getValue()).c();
                break;
        }
    }

    @Override // defpackage.uc
    public final void u(String str, String str2, AdFormat adFormat) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ij6.v(str, str2, adFormat);
                g gVar = (g) obj;
                xw5 xw5Var = gVar.s;
                if (xw5Var != null) {
                    xw5Var.dismiss();
                }
                gVar.s = null;
                uc ucVar = gVar.j;
                if (ucVar != null) {
                    ucVar.u(str, str2, adFormat);
                }
                break;
            default:
                ij6.v(str, str2, adFormat);
                if (adFormat == AdFormat.REWARDED) {
                    NovelControlPanelFragment novelControlPanelFragment = (NovelControlPanelFragment) obj;
                    novelControlPanelFragment.m = false;
                    novelControlPanelFragment.l = SystemClock.elapsedRealtime();
                }
                break;
        }
    }

    @Override // defpackage.uc
    public final void v(AdError adError, String str, String str2, AdFormat adFormat) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ij6.v(str, str2, adFormat);
                g gVar = (g) obj;
                xw5 xw5Var = gVar.s;
                if (xw5Var != null) {
                    xw5Var.dismiss();
                }
                gVar.s = null;
                uc ucVar = gVar.j;
                if (ucVar != null) {
                    ucVar.v(adError, str, str2, adFormat);
                }
                break;
            default:
                ij6.v(str, str2, adFormat);
                if (adFormat == AdFormat.REWARDED) {
                    NovelControlPanelFragment novelControlPanelFragment = (NovelControlPanelFragment) obj;
                    novelControlPanelFragment.l = 0L;
                    novelControlPanelFragment.m = false;
                }
                break;
        }
    }
}
