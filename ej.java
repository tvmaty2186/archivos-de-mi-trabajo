package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.app.AppCompatActivity;
import com.aliyun.player.AliListPlayer;
import com.aliyun.player.IPlayer;
import com.aliyun.player.nativeclass.TrackInfo;
import com.newleaf.app.android.victor.player.realPlayer.ReelScaleMode;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ej extends fy7 {
    public AliListPlayer y;

    @Override // defpackage.fy7
    public final void a() {
        k().clear();
        this.c.clear();
        this.d.clear();
        this.m.clear();
    }

    @Override // defpackage.fy7
    public final void b() {
        rv.C("PlayerCore", jl5.i("**********destroy b,u=", this.n, ",p=", this.o, "******"));
        this.v = false;
        k();
        k().stop();
        k().release();
        rv.S("PlayerCore", jl5.i("**********destroye,u=", this.n, ",p=", this.o, "******"));
    }

    @Override // defpackage.fy7
    public final int c() {
        TrackInfo trackInfoCurrentTrack = k().currentTrack(TrackInfo.Type.TYPE_VIDEO);
        int i2 = trackInfoCurrentTrack != null ? trackInfoCurrentTrack.videoWidth : 0;
        return i2 == 0 ? k().getVideoWidth() : i2;
    }

    @Override // defpackage.fy7
    public final void e() {
        ij6.x("pausePlay,u=", this.n, ",p=", this.o, "PlayerCore");
        this.v = true;
        k().pause();
    }

    @Override // defpackage.fy7
    public final void g() {
        ij6.x("resumePlay,u=", this.n, ",p=", this.o, "PlayerCore");
        this.v = false;
        k().start();
        Context context = this.a;
        x20.M(context, ((AppCompatActivity) context).getLifecycle());
    }

    @Override // defpackage.fy7
    public final void h(long j) {
        this.t = true;
        k().seekTo(j, IPlayer.SeekMode.Accurate);
        long j2 = this.f;
        StringBuilder sbR = ij6.r(j, "start seekTo dest=", ",cur=");
        sbR.append(j2);
        rv.S("PlayerCore", sbR.toString());
    }

    @Override // defpackage.fy7
    public final void i(ReelScaleMode reelScaleMode) {
        reelScaleMode.getClass();
        IPlayer.ScaleMode scaleMode = reelScaleMode == ReelScaleMode.SCALE_ASPECT_FILL ? IPlayer.ScaleMode.SCALE_ASPECT_FILL : IPlayer.ScaleMode.SCALE_ASPECT_FIT;
        if (k().getScaleMode() != scaleMode) {
            k().setScaleMode(scaleMode);
        }
    }

    @Override // defpackage.fy7
    public final void j() {
        yz0.q("stopPlay be,u=", this.n, ",p=", this.o, "PlayerCore");
        this.w = true;
        if (d().getParent() != null) {
            ViewParent parent = d().getParent();
            parent.getClass();
            ((ViewGroup) parent).removeView(d());
        }
        this.v = false;
        k().stop();
        k().setSurface(null);
        rv.S("PlayerCore", "clear resetInternalPlayParam");
        this.q = 5;
        t4b t4bVar = this.x;
        if (t4bVar != null) {
            t4bVar.j(5);
        }
        yz0.q("stopPlay end,u=", this.n, ",p=", this.o, "PlayerCore");
    }

    public final AliListPlayer k() {
        AliListPlayer aliListPlayer = this.y;
        if (aliListPlayer != null) {
            return aliListPlayer;
        }
        Intrinsics.h("videoPlayer");
        throw null;
    }
}
