package defpackage;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.newleaf.app.android.victor.player.bean.InsertAdStrategy;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rv7 implements uc {
    public final /* synthetic */ uc a;
    public boolean b;
    public final /* synthetic */ uc c;
    public final /* synthetic */ ki d;
    public final /* synthetic */ Integer e;
    public final /* synthetic */ String f;
    public final /* synthetic */ int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f4078h;

    public rv7(uc ucVar, ki kiVar, Integer num, String str, String str2, String str3, int i2, String str4) {
        this.c = ucVar;
        this.d = kiVar;
        this.e = num;
        this.f = str;
        this.g = i2;
        this.f4078h = str4;
        this.a = ucVar;
    }

    @Override // defpackage.uc
    public final void A(String str, double d, String str2, AdFormat adFormat) {
        str2.getClass();
        adFormat.getClass();
        this.a.A(str, d, str2, adFormat);
    }

    @Override // defpackage.uc
    public final void d(String str, String str2, AdFormat adFormat) {
        ij6.v(str, str2, adFormat);
        this.a.d(str, str2, adFormat);
    }

    @Override // defpackage.uc
    public final void h(String str, String str2, AdFormat adFormat) {
        ij6.v(str, str2, adFormat);
        if (this.b) {
            return;
        }
        this.b = true;
        int iIntValue = this.e.intValue();
        ki kiVar = this.d;
        if (kiVar.b(iIntValue) == null) {
            if (!kiVar.a(this.g, this.f4078h, this.f)) {
                return;
            }
        } else {
            kiVar.l = null;
        }
        this.c.h(str, str2, adFormat);
    }

    @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
    public final void onUserEarnedReward(RewardItem rewardItem) {
        rewardItem.getClass();
        this.a.onUserEarnedReward(rewardItem);
    }

    @Override // defpackage.uc
    public final void s(LoadAdError loadAdError, String str, AdFormat adFormat) {
        str.getClass();
        adFormat.getClass();
        this.a.s(loadAdError, str, adFormat);
    }

    @Override // defpackage.uc
    public final void t(String str) {
        str.getClass();
        this.a.t(str);
    }

    @Override // defpackage.uc
    public final void u(String str, String str2, AdFormat adFormat) {
        ij6.v(str, str2, adFormat);
        int iIntValue = this.e.intValue();
        ki kiVar = this.d;
        ji jiVarB = kiVar.b(iIntValue);
        if (jiVarB == null || jiVarB.f) {
            return;
        }
        jiVarB.f = true;
        if (kiVar.e()) {
            hi hiVar = jiVarB.d;
            int i2 = hiVar.b;
            int i3 = jiVarB.e;
            if (i2 == i3) {
                int i4 = i3 + 1;
                List<InsertAdStrategy> list = hiVar.a.getList();
                if (list == null) {
                    list = EmptyList.INSTANCE;
                }
                hiVar.b = i4 % list.size();
                kiVar.g = 0;
                kiVar.i();
            }
        }
        this.c.u(str, str2, adFormat);
    }

    @Override // defpackage.uc
    public final void v(AdError adError, String str, String str2, AdFormat adFormat) {
        ij6.v(str, str2, adFormat);
        if (this.b) {
            return;
        }
        this.b = true;
        int iIntValue = this.e.intValue();
        ki kiVar = this.d;
        if (kiVar.b(iIntValue) == null) {
            if (!kiVar.a(this.g, this.f4078h, this.f)) {
                return;
            }
        } else {
            kiVar.l = null;
        }
        this.c.v(adError, str, str2, adFormat);
    }
}
