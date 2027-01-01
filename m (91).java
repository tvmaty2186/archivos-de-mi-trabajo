package com.fingerprintjs.android.fingerprint.info_providers;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import defpackage.dd1;
import defpackage.gf8;
import defpackage.jb9;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class m {
    public final SensorManager a;

    public m(SensorManager sensorManager) {
        this.a = sensorManager;
    }

    public final List a() {
        Object objR = gf8.R(1000L, new Function0<List<? extends jb9>>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.SensorDataSourceImpl$sensors$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final List<jb9> invoke() {
                SensorManager sensorManager = this.this$0.a;
                sensorManager.getClass();
                List<Sensor> sensorList = sensorManager.getSensorList(-1);
                sensorList.getClass();
                List<Sensor> list = sensorList;
                ArrayList arrayList = new ArrayList(dd1.o(list, 10));
                for (Sensor sensor : list) {
                    sensor.getClass();
                    String name = sensor.getName();
                    name.getClass();
                    String vendor = sensor.getVendor();
                    vendor.getClass();
                    arrayList.add(new jb9(name, vendor));
                }
                return arrayList;
            }
        });
        EmptyList emptyList = EmptyList.INSTANCE;
        if (Result.m812isFailureimpl(objR)) {
            objR = emptyList;
        }
        return (List) objR;
    }
}
