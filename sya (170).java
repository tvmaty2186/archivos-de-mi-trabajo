package com.bykv.vk.openvk.ycx.ycx.ycx.lt;

import android.content.Context;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class sya extends lud implements SurfaceHolder.Callback, zb {
    private static final ArrayList<lt> sya = new ArrayList<>();
    private zb.ycx dj;
    private WeakReference<ycx> ycx;
    private lt zb;

    public sya(Context context) {
        super(context);
        ycx();
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
    }

    public void setWindowVisibilityChangedListener(zb.ycx ycxVar) {
        this.dj = ycxVar;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
        WeakReference<ycx> weakReference = this.ycx;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.ycx.get().ycx(surfaceHolder, i2, i3, i4);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        WeakReference<ycx> weakReference = this.ycx;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.ycx.get().ycx(surfaceHolder);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        WeakReference<ycx> weakReference = this.ycx;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.ycx.get().zb(surfaceHolder);
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.lt.zb
    public void ycx(ycx ycxVar) {
        this.ycx = new WeakReference<>(ycxVar);
        SurfaceHolder holder = getHolder();
        holder.setFormat(-3);
        Iterator<lt> it = sya.iterator();
        while (it.hasNext()) {
            lt next = it.next();
            if (next != null && next.ycx() == null) {
                holder.removeCallback(next);
                it.remove();
            }
        }
        holder.addCallback(this.zb);
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.lt.zb
    public View getView() {
        return this;
    }

    private void ycx() {
        lt ltVar = new lt(this);
        this.zb = ltVar;
        sya.add(ltVar);
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.lt.zb
    public void ycx(int i2, int i3) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = i3;
        layoutParams.width = i2;
        setLayoutParams(layoutParams);
    }
}
