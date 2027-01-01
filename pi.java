package defpackage;

import com.aliyun.player.IPlayer;
import com.aliyun.player.bean.ErrorInfo;
import com.aliyun.player.nativeclass.TrackInfo;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class pi implements IPlayer.OnTrackChangedListener {
    public final /* synthetic */ wi a;

    public pi(wi wiVar) {
        this.a = wiVar;
    }

    @Override // com.aliyun.player.IPlayer.OnTrackChangedListener
    public final void onChangedFail(TrackInfo trackInfo, ErrorInfo errorInfo) {
        TrackInfo.Type type = trackInfo != null ? trackInfo.mType : null;
        String msg = errorInfo != null ? errorInfo.getMsg() : null;
        rv.C("PlayerCore", type + " " + msg + " onTrackChangedListener change fail " + this.a.e);
    }

    @Override // com.aliyun.player.IPlayer.OnTrackChangedListener
    public final void onChangedSuccess(TrackInfo trackInfo) {
        int i2;
        wi wiVar = this.a;
        oq8 oq8Var = wiVar.m;
        if ((trackInfo != null ? trackInfo.mType : null) == TrackInfo.Type.TYPE_VIDEO) {
            try {
                int i3 = trackInfo.videoHeight;
                if (i3 != 0 && (i2 = trackInfo.videoWidth) != 0) {
                    oq8Var.c = i2;
                    oq8Var.d = i3;
                    cq4 cq4Var = wiVar.q;
                    if (cq4Var != null) {
                        cq4Var.l(i2, i3, wiVar.d);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            rv.S("PlayerCore", "OnTrackChangedListener change typeVideo su");
            return;
        }
        if ((trackInfo != null ? trackInfo.mType : null) == TrackInfo.Type.TYPE_SUBTITLE) {
            ij6.x("OnTrackChangedListener change subtitle su ", trackInfo.subtitleLang, " , ", wiVar.e, "PlayerCore");
            String str = trackInfo.vodDefinition;
            str.getClass();
            String string = StringsKt.x0(StringsKt.p0(str, " ")).toString();
            oq8Var.getClass();
            string.getClass();
            oq8Var.q = string;
            cq4 cq4Var2 = wiVar.q;
            if (cq4Var2 != null) {
                cq4Var2.x(oq8Var.q, wiVar.d);
            }
        }
    }
}
