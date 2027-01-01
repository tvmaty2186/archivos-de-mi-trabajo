package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ko6 {
    public final oga a;
    public final eha b;
    public final cha c;
    public final zka d;
    public int e;

    public ko6(oga ogaVar, eha ehaVar, cha chaVar) {
        this.a = ogaVar;
        this.b = ehaVar;
        this.c = chaVar;
        this.d = MimeTypes.AUDIO_TRUEHD.equals(ogaVar.g.n) ? new zka(0) : null;
    }
}
