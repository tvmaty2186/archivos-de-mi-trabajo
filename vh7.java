package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;
import com.facebook.g0;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class vh7 implements SensorEventListener {
    public final /* synthetic */ int a;
    public final float[] b;
    public final float[] c;
    public final float[] d;
    public final float[] e;
    public final Display f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object[] f4385h;

    public vh7(Display display, th7[] th7VarArr) {
        this.a = 0;
        this.b = new float[16];
        this.c = new float[16];
        this.d = new float[16];
        this.e = new float[3];
        this.f = display;
        this.f4385h = th7VarArr;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i2) {
        int i3 = this.a;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        int i2 = this.a;
        Object[] objArr = this.f4385h;
        float[] fArr = this.e;
        int i3 = 130;
        int i4 = 129;
        int i5 = 0;
        Display display = this.f;
        switch (i2) {
            case 0:
                float[] fArr2 = sensorEvent.values;
                float[] fArr3 = this.b;
                SensorManager.getRotationMatrixFromVector(fArr3, fArr2);
                int rotation = display.getRotation();
                float[] fArr4 = this.c;
                if (rotation != 0) {
                    if (rotation == 1) {
                        i3 = 2;
                    } else if (rotation == 2) {
                        i4 = 130;
                        i3 = 129;
                    } else if (rotation != 3) {
                        g0.e();
                    } else {
                        i4 = 1;
                    }
                    System.arraycopy(fArr3, 0, fArr4, 0, fArr4.length);
                    SensorManager.remapCoordinateSystem(fArr4, i3, i4, fArr3);
                }
                SensorManager.remapCoordinateSystem(fArr3, 1, Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, fArr4);
                SensorManager.getOrientation(fArr4, fArr);
                float f = fArr[2];
                Matrix.rotateM(fArr3, 0, 90.0f, 1.0f, 0.0f, 0.0f);
                boolean z = this.g;
                float[] fArr5 = this.d;
                if (!z) {
                    h20.d(fArr5, fArr3);
                    this.g = true;
                }
                System.arraycopy(fArr3, 0, fArr4, 0, fArr4.length);
                Matrix.multiplyMM(fArr3, 0, fArr4, 0, fArr5, 0);
                th7[] th7VarArr = (th7[]) objArr;
                while (i5 < 2) {
                    th7VarArr[i5].a(fArr3, f);
                    i5++;
                }
                break;
            default:
                float[] fArr6 = sensorEvent.values;
                float[] fArr7 = this.b;
                SensorManager.getRotationMatrixFromVector(fArr7, fArr6);
                int rotation2 = display.getRotation();
                float[] fArr8 = this.c;
                if (rotation2 != 0) {
                    if (rotation2 == 1) {
                        i3 = 2;
                    } else if (rotation2 == 2) {
                        i4 = 130;
                        i3 = 129;
                    } else if (rotation2 != 3) {
                        g0.e();
                    } else {
                        i4 = 1;
                    }
                    System.arraycopy(fArr7, 0, fArr8, 0, fArr8.length);
                    SensorManager.remapCoordinateSystem(fArr8, i3, i4, fArr7);
                }
                SensorManager.remapCoordinateSystem(fArr7, 1, Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, fArr8);
                SensorManager.getOrientation(fArr8, fArr);
                float f2 = fArr[2];
                Matrix.rotateM(fArr7, 0, 90.0f, 1.0f, 0.0f, 0.0f);
                boolean z2 = this.g;
                float[] fArr9 = this.d;
                if (!z2) {
                    h20.e(fArr9, fArr7);
                    this.g = true;
                }
                System.arraycopy(fArr7, 0, fArr8, 0, fArr8.length);
                Matrix.multiplyMM(fArr7, 0, fArr8, 0, fArr9, 0);
                uh7[] uh7VarArr = (uh7[]) objArr;
                while (i5 < 2) {
                    uh7VarArr[i5].a(fArr7, f2);
                    i5++;
                }
                break;
        }
    }

    public vh7(Display display, uh7[] uh7VarArr) {
        this.a = 1;
        this.b = new float[16];
        this.c = new float[16];
        this.d = new float[16];
        this.e = new float[3];
        this.f = display;
        this.f4385h = uh7VarArr;
    }

    private final void a(Sensor sensor, int i2) {
    }

    private final void b(Sensor sensor, int i2) {
    }
}
