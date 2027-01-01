package com.aliyun.player.videoview.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import com.aliyun.player.IPlayer;
import com.cicada.player.utils.Logger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.aliyun.player.videoview.a.a {
    private static final String l = "AliDisplayView_c";
    private TextureView m;
    private SurfaceTexture n;
    private Surface o;
    private boolean p;
    private boolean q;

    public c(ViewGroup viewGroup) {
        super(viewGroup);
        this.m = null;
        this.n = null;
        this.o = null;
        this.p = false;
        this.q = true;
    }

    private Bitmap a(Bitmap bitmap) {
        Matrix matrix = new Matrix();
        matrix.preRotate(this.m.getRotation());
        matrix.preScale(this.m.getScaleX(), this.m.getScaleY());
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    @Override // com.aliyun.player.videoview.a.a
    public Bitmap f() {
        Bitmap bitmap = this.m.getBitmap();
        Bitmap bitmapA = a(bitmap);
        bitmap.recycle();
        return bitmapA;
    }

    @Override // com.aliyun.player.videoview.a.a
    public void b(boolean z) {
        this.q = z;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a implements TextureView.SurfaceTextureListener {
        public a() {
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0069  */
        /* JADX WARN: Code duplicated, block: B:20:0x0087  */
        /* JADX WARN: Code duplicated, block: B:23:? A[RETURN, SYNTHETIC] */
        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
            c cVar;
            Surface surface;
            c cVar2;
            SurfaceTexture surfaceTexture2 = c.this.n;
            c cVar3 = c.this;
            if (surfaceTexture2 != null) {
                boolean z = cVar3.q;
                c cVar4 = c.this;
                if (z) {
                    cVar4.m.setSurfaceTexture(c.this.n);
                } else {
                    cVar4.o.release();
                    c.this.n = surfaceTexture;
                    cVar = c.this;
                    surface = new Surface(surfaceTexture);
                }
                Logger.i(c.l, c.this.m + " onSurfaceTextureAvailable  " + surfaceTexture);
                cVar2 = c.this;
                if (cVar2.c != null) {
                    if (cVar2.p || c.this.o == null || !c.this.d()) {
                        if (c.this.o != null) {
                            c.this.p = true;
                        }
                        c cVar5 = c.this;
                        cVar5.c.onSurfaceCreated(cVar5.o);
                    }
                    return;
                }
            }
            cVar3.n = surfaceTexture;
            cVar = c.this;
            surface = new Surface(surfaceTexture);
            cVar.o = surface;
            Logger.i(c.l, c.this.m + " onSurfaceTextureAvailable  " + surfaceTexture);
            cVar2 = c.this;
            if (cVar2.c != null) {
                if (cVar2.p) {
                }
                if (c.this.o != null) {
                    c.this.p = true;
                }
                c cVar6 = c.this;
                cVar6.c.onSurfaceCreated(cVar6.o);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            Logger.i(c.l, c.this.m + " onSurfaceTextureDestroyed  ");
            com.aliyun.player.videoview.a.a.h hVar = c.this.c;
            if (hVar == null) {
                return false;
            }
            hVar.onSurfaceDestroy();
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
            Logger.i(c.l, c.this.m + " onSurfaceTextureSizeChanged  ");
            com.aliyun.player.videoview.a.a.h hVar = c.this.c;
            if (hVar != null) {
                hVar.onSurfaceSizeChanged();
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    @Override // com.aliyun.player.videoview.a.a
    public View a(Context context) {
        TextureView textureView = new TextureView(context);
        this.m = textureView;
        this.p = false;
        textureView.setSurfaceTextureListener(new a());
        return this.m;
    }

    @Override // com.aliyun.player.videoview.a.a
    public boolean a(IPlayer.MirrorMode mirrorMode) {
        if (mirrorMode == IPlayer.MirrorMode.MIRROR_MODE_HORIZONTAL) {
            this.m.setScaleX(-1.0f);
            this.m.setScaleY(1.0f);
            return true;
        }
        IPlayer.MirrorMode mirrorMode2 = IPlayer.MirrorMode.MIRROR_MODE_VERTICAL;
        TextureView textureView = this.m;
        if (mirrorMode == mirrorMode2) {
            textureView.setScaleY(-1.0f);
        } else {
            textureView.setScaleY(1.0f);
        }
        this.m.setScaleX(1.0f);
        return true;
    }

    @Override // com.aliyun.player.videoview.a.a
    public boolean a(IPlayer.RotateMode rotateMode) {
        TextureView textureView;
        float f;
        if (rotateMode == IPlayer.RotateMode.ROTATE_90) {
            textureView = this.m;
            f = 90.0f;
        } else if (rotateMode == IPlayer.RotateMode.ROTATE_180) {
            textureView = this.m;
            f = 180.0f;
        } else {
            IPlayer.RotateMode rotateMode2 = IPlayer.RotateMode.ROTATE_270;
            textureView = this.m;
            f = rotateMode == rotateMode2 ? 270.0f : 0.0f;
        }
        textureView.setRotation(f);
        return true;
    }
}
