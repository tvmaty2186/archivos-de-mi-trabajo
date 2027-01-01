package com.applovin.impl;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import defpackage.a2c;
import defpackage.rf6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class h0 {
    private final SensorManager a = (SensorManager) com.applovin.impl.sdk.l.p().getSystemService("sensor");
    private Handler b;

    public h0() {
        HandlerThread handlerThread = new HandlerThread("AppLovinSdk:background_sensor_manager");
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(SensorEventListener sensorEventListener, Sensor sensor, int i2, com.applovin.impl.sdk.p pVar) {
        try {
            this.a.registerListener(sensorEventListener, sensor, i2, this.b);
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.p.a()) {
                pVar.a("BackgroundSensorManager", "Unable to register sensor listener", th);
            }
        }
    }

    public void b(SensorEventListener sensorEventListener, Sensor sensor, int i2, com.applovin.impl.sdk.p pVar) {
        this.b.post(new rf6(this, sensorEventListener, sensor, i2, pVar));
    }

    public void b(SensorEventListener sensorEventListener) {
        this.b.post(new a2c(27, this, sensorEventListener));
    }

    public Sensor a(int i2) {
        return this.a.getDefaultSensor(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(SensorEventListener sensorEventListener) {
        this.a.unregisterListener(sensorEventListener);
    }
}
