package defpackage;

import com.aliyun.player.AliPlayer;
import com.aliyun.player.IPlayer;
import kotlin.Pair;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class oi implements IPlayer.OnSubtitleDisplayListener {
    public final /* synthetic */ wi a;

    public oi(wi wiVar) {
        this.a = wiVar;
    }

    @Override // com.aliyun.player.IPlayer.OnSubtitleDisplayListener
    public final void onSubtitleHeader(int i2, String str) {
        wi wiVar = this.a;
        if (wiVar.v == null || !wiVar.D) {
            Integer numValueOf = Integer.valueOf(i2);
            if (str == null) {
                str = "";
            }
            wiVar.E = new Pair(numValueOf, str);
        } else {
            AliPlayer aliPlayer = wiVar.G;
            int iHashCode = aliPlayer != null ? aliPlayer.hashCode() : 0;
            String str2 = wiVar.e;
            StringBuilder sbM = jl5.m(i2, iHashCode, "send subtitleHeader callback index=", ",", ",");
            sbM.append(str2);
            rv.S("PlayerCore", sbM.toString());
            xp4 xp4Var = wiVar.v;
            if (xp4Var != null) {
                String str3 = (String) wiVar.T.get(Integer.valueOf(i2));
                if (str3 == null) {
                    str3 = wiVar.m.q;
                }
                xp4Var.E(i2, str, str3);
            }
            wiVar.E = null;
        }
        wiVar.S = true;
    }

    @Override // com.aliyun.player.IPlayer.OnSubtitleDisplayListener
    public final void onSubtitleHide(int i2, long j) {
        wi wiVar = this.a;
        if (!wiVar.R) {
            rv.S("PlayerCore", "onSubtitleHide hide OFF " + i2 + " " + wiVar.e);
            return;
        }
        wiVar.O = 0L;
        xp4 xp4Var = wiVar.v;
        if (xp4Var != null) {
            xp4Var.n(j);
        }
        if (wiVar.Q > 0 && System.currentTimeMillis() - wiVar.Q < 10) {
            wiVar.P--;
        }
        wiVar.Q = 0L;
    }

    @Override // com.aliyun.player.IPlayer.OnSubtitleDisplayListener
    public final void onSubtitleShow(int i2, long j, String str) {
        wi wiVar = this.a;
        if (!wiVar.R) {
            dv9.v("onSubtitleShow off OFF  ", wiVar.e, "PlayerCore");
            return;
        }
        if (wiVar.O != 0 && str != null && !StringsKt.M(str, "position:", false)) {
            wiVar.P++;
            wiVar.Q = System.currentTimeMillis();
        }
        wiVar.O = j;
        xp4 xp4Var = wiVar.v;
        if (xp4Var != null) {
            xp4Var.onSubtitleShow(i2, j, str);
        }
    }

    @Override // com.aliyun.player.IPlayer.OnSubtitleDisplayListener
    public final void onSubtitleExtAdded(int i2, String str) {
    }
}
