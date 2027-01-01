package com.aliyun.player.videoview.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import com.aliyun.player.IPlayer;
import com.cicada.player.utils.Logger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class b extends com.aliyun.player.videoview.a.a {
    private static final String l = "AliDisplayView_b";
    private SurfaceView m;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a implements SurfaceHolder.Callback2 {
        public a() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
            Logger.i(b.l, "surfaceChanged ");
            com.aliyun.player.videoview.a.a.h hVar = b.this.c;
            if (hVar != null) {
                hVar.onSurfaceSizeChanged();
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            Surface surface = surfaceHolder.getSurface();
            Logger.i(b.l, "onSurfaceCreated  " + surface);
            com.aliyun.player.videoview.a.a.h hVar = b.this.c;
            if (hVar != null) {
                hVar.onSurfaceCreated(surface);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            Logger.i(b.l, "surfaceDestroyed ");
            com.aliyun.player.videoview.a.a.h hVar = b.this.c;
            if (hVar != null) {
                hVar.onSurfaceDestroy();
            }
        }

        @Override // android.view.SurfaceHolder.Callback2
        public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
            Logger.i(b.l, "surfaceRedrawNeeded ");
        }
    }

    public b(ViewGroup viewGroup) {
        super(viewGroup);
        this.m = null;
    }

    @Override // com.aliyun.player.videoview.a.a
    public View a(Context context) {
        SurfaceView surfaceView = new SurfaceView(context);
        this.m = surfaceView;
        surfaceView.getHolder().addCallback(new a());
        return this.m;
    }

    @Override // com.aliyun.player.videoview.a.a
    public Bitmap f() {
        return null;
    }

    @Override // com.aliyun.player.videoview.a.a
    public boolean a(IPlayer.MirrorMode mirrorMode) {
        return false;
    }

    @Override // com.aliyun.player.videoview.a.a
    public boolean a(IPlayer.RotateMode rotateMode) {
        return false;
    }

    @Override // com.aliyun.player.videoview.a.a
    public void b(boolean z) {
    }
}
