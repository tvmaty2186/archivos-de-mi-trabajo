package defpackage;

import com.aliyun.player.AliPlayer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class mi {
    public final /* synthetic */ wi a;

    public mi(wi wiVar) {
        this.a = wiVar;
    }

    public final void a(int i2) {
        wi wiVar = this.a;
        wiVar.C = true;
        AliPlayer aliPlayer = wiVar.G;
        rv.C("PlayerCore", "player Release " + (aliPlayer != null ? Integer.valueOf(aliPlayer.hashCode()) : null) + "=" + i2);
    }
}
