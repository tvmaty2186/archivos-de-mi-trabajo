package defpackage;

import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.view.Surface;
import android.view.TextureView;
import com.aliyun.player.AliPlayer;
import com.newleaf.app.android.victor.ad.mapleAd.MapleAdActivity;
import io.bidmachine.iab.vast.activity.VastView;
import io.bidmachine.rendering.internal.adform.video.player.media.a;
import io.bidmachine.rendering.internal.adform.video.player.media.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class si implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ si(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
        int i4 = this.a;
        Object obj = this.b;
        switch (i4) {
            case 0:
                surfaceTexture.getClass();
                wi wiVar = (wi) obj;
                Surface surface = new Surface(surfaceTexture);
                wiVar.L = surface;
                int iHashCode = surface.hashCode();
                AliPlayer aliPlayer = wiVar.G;
                int iHashCode2 = aliPlayer != null ? aliPlayer.hashCode() : 0;
                String str = wiVar.e;
                StringBuilder sbM = jl5.m(iHashCode, iHashCode2, "onSurfaceAvailable ", " ", " ");
                sbM.append(str);
                rv.S("PlayerCore", sbM.toString());
                wiVar.x(null);
                break;
            case 1:
                surfaceTexture.getClass();
                ((ej) obj).k().setSurface(new Surface(surfaceTexture));
                break;
            case 2:
                surfaceTexture.getClass();
                try {
                    ((MediaPlayer) obj).setSurface(new Surface(surfaceTexture));
                } catch (Exception e) {
                    yz0.n(e, "setSurface error ", "HallAutoPlayerHelper");
                    return;
                }
                break;
            case 3:
                surfaceTexture.getClass();
                ((go4) obj).f2878i.setSurface(new Surface(surfaceTexture));
                break;
            case 4:
                surfaceTexture.getClass();
                Surface surface2 = new Surface(surfaceTexture);
                MediaPlayer mediaPlayer = ((wo4) obj).f4507i;
                if (mediaPlayer != null) {
                    mediaPlayer.setSurface(surface2);
                }
                break;
            case 5:
                surfaceTexture.getClass();
                MapleAdActivity mapleAdActivity = (MapleAdActivity) obj;
                int i5 = MapleAdActivity.G;
                ((f76) mapleAdActivity.D()).j().setSurface(new Surface(surfaceTexture));
                ((f76) mapleAdActivity.D()).j().start();
                break;
            case 6:
                VastView vastView = (VastView) obj;
                uza.a(vastView.a, "onSurfaceTextureAvailable", new Object[0]);
                vastView.d = new Surface(surfaceTexture);
                vastView.G = true;
                if (vastView.H) {
                    vastView.H = false;
                    vastView.I("onSurfaceTextureAvailable");
                } else if (vastView.C()) {
                    vastView.n.setSurface(vastView.d);
                    vastView.H();
                }
                break;
            default:
                surfaceTexture.getClass();
                b bVar = (b) obj;
                Surface surface3 = new Surface(surfaceTexture);
                int i6 = b.e;
                bVar.a(surface3);
                bVar.d = surface3;
                break;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        boolean zIsPlaying;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                surfaceTexture.getClass();
                wi wiVar = (wi) obj;
                wiVar.L = null;
                AliPlayer aliPlayer = wiVar.G;
                int iHashCode = aliPlayer != null ? aliPlayer.hashCode() : 0;
                rv.S("PlayerCore", "onSurfaceDestroyed  destroy " + iHashCode + " " + wiVar.e);
                return true;
            case 1:
                surfaceTexture.getClass();
                ((ej) obj).k().setSurface(null);
                return true;
            case 2:
                surfaceTexture.getClass();
                try {
                    ((MediaPlayer) obj).setSurface(null);
                    break;
                } catch (Exception e) {
                    yz0.n(e, "onSurfaceTextureDestroyed error ", "HallAutoPlayerHelper");
                }
                return true;
            case 3:
                surfaceTexture.getClass();
                try {
                    ((go4) obj).f2878i.setSurface(null);
                    break;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                return false;
            case 4:
                surfaceTexture.getClass();
                try {
                    MediaPlayer mediaPlayer = ((wo4) obj).f4507i;
                    if (mediaPlayer != null) {
                        mediaPlayer.setSurface(null);
                    }
                    break;
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                return true;
            case 5:
                surfaceTexture.getClass();
                return true;
            case 6:
                VastView vastView = (VastView) obj;
                uza.a(vastView.a, "onSurfaceTextureDestroyed", new Object[0]);
                vastView.d = null;
                vastView.G = false;
                if (vastView.C()) {
                    vastView.n.setSurface(null);
                    vastView.G();
                }
                return false;
            default:
                surfaceTexture.getClass();
                c2c listener = ((b) obj).getListener();
                if (listener != null) {
                    a aVar = (a) ((ppb) listener).a;
                    try {
                        zIsPlaying = aVar.n.isPlaying();
                    } catch (Exception unused) {
                        zIsPlaying = false;
                    }
                    if (zIsPlaying) {
                        aVar.j(new eb3("Surface Destroyed"));
                    }
                    break;
                }
                return false;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
        int i4 = this.a;
        Object obj = this.b;
        switch (i4) {
            case 0:
                surfaceTexture.getClass();
                wi wiVar = (wi) obj;
                AliPlayer aliPlayer = wiVar.G;
                if (aliPlayer != null) {
                    aliPlayer.surfaceChanged();
                }
                AliPlayer aliPlayer2 = wiVar.G;
                int iHashCode = aliPlayer2 != null ? aliPlayer2.hashCode() : 0;
                String str = wiVar.e;
                StringBuilder sbM = jl5.m(i2, i3, "onSurfaceSizeChanged changed w=", ",h=", " ");
                sbM.append(iHashCode);
                sbM.append(" ");
                sbM.append(str);
                rv.S("PlayerCore", sbM.toString());
                aq4 aq4Var = wiVar.u;
                if (aq4Var != null) {
                    aq4Var.a(i2, i3);
                }
                break;
            case 1:
                surfaceTexture.getClass();
                ((ej) obj).k().surfaceChanged();
                break;
            case 2:
                surfaceTexture.getClass();
                try {
                    ((MediaPlayer) obj).setSurface(new Surface(surfaceTexture));
                } catch (Exception e) {
                    yz0.n(e, "setSurface error ", "HallAutoPlayerHelper");
                    return;
                }
                break;
            case 3:
                surfaceTexture.getClass();
                break;
            case 4:
                surfaceTexture.getClass();
                break;
            case 5:
                surfaceTexture.getClass();
                break;
            case 6:
                uza.a(((VastView) obj).a, "onSurfaceTextureSizeChanged: %d/%d", Integer.valueOf(i2), Integer.valueOf(i3));
                break;
            default:
                surfaceTexture.getClass();
                break;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.a) {
            case 0:
                surfaceTexture.getClass();
                break;
            case 1:
                surfaceTexture.getClass();
                break;
            case 2:
                surfaceTexture.getClass();
                break;
            case 3:
                surfaceTexture.getClass();
                break;
            case 4:
                surfaceTexture.getClass();
                break;
            case 5:
                surfaceTexture.getClass();
                break;
            case 6:
                break;
            default:
                surfaceTexture.getClass();
                break;
        }
    }

    private final void a(SurfaceTexture surfaceTexture) {
    }
}
