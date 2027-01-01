package io.bidmachine.media3.exoplayer.video.spherical;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.View;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import defpackage.dz0;
import defpackage.ega;
import defpackage.h4b;
import defpackage.h69;
import defpackage.nr9;
import defpackage.th7;
import defpackage.vh7;
import defpackage.yz7;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class SphericalGLSurfaceView extends GLSurfaceView {
    public static final /* synthetic */ int l = 0;
    public final CopyOnWriteArrayList a;
    public final SensorManager b;
    public final Sensor c;
    public final vh7 d;
    public final Handler e;
    public final h69 f;
    public SurfaceTexture g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Surface f3210h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3211i;
    public boolean j;
    public boolean k;

    public SphericalGLSurfaceView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new CopyOnWriteArrayList();
        this.e = new Handler(Looper.getMainLooper());
        Object systemService = context.getSystemService("sensor");
        systemService.getClass();
        SensorManager sensorManager = (SensorManager) systemService;
        this.b = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(15);
        this.c = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        h69 h69Var = new h69();
        this.f = h69Var;
        nr9 nr9Var = new nr9(this, h69Var);
        View.OnTouchListener egaVar = new ega(context, nr9Var);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        windowManager.getClass();
        this.d = new vh7(windowManager.getDefaultDisplay(), new th7[]{egaVar, nr9Var});
        this.f3211i = true;
        setEGLContextClientVersion(2);
        setRenderer(nr9Var);
        setOnTouchListener(egaVar);
    }

    public final void a() {
        boolean z = this.f3211i && this.j;
        Sensor sensor = this.c;
        if (sensor == null || z == this.k) {
            return;
        }
        vh7 vh7Var = this.d;
        SensorManager sensorManager = this.b;
        if (z) {
            sensorManager.registerListener(vh7Var, sensor, 0);
        } else {
            sensorManager.unregisterListener(vh7Var);
        }
        this.k = z;
    }

    public dz0 getCameraMotionListener() {
        return this.f;
    }

    public h4b getVideoFrameMetadataListener() {
        return this.f;
    }

    @Nullable
    public Surface getVideoSurface() {
        return this.f3210h;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e.post(new yz7(this, 23));
    }

    @Override // android.opengl.GLSurfaceView
    public final void onPause() {
        this.j = false;
        a();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public final void onResume() {
        super.onResume();
        this.j = true;
        a();
    }

    public void setDefaultStereoMode(int i2) {
        this.f.k = i2;
    }

    public void setUseSensorRotation(boolean z) {
        this.f3211i = z;
        a();
    }

    public SphericalGLSurfaceView(Context context) {
        this(context, null);
    }
}
