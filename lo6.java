package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class lo6 {
    public final pga a;
    public final fha b;
    public final dha c;
    public final zka d;
    public int e;

    public lo6(pga pgaVar, fha fhaVar, dha dhaVar) {
        this.a = pgaVar;
        this.b = fhaVar;
        this.c = dhaVar;
        this.d = MimeTypes.AUDIO_TRUEHD.equals(pgaVar.f.l) ? new zka(1) : null;
    }
}
