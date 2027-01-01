package com.fingerprintjs.android.fingerprint.info_providers;

import android.hardware.input.InputManager;
import android.view.InputDevice;
import defpackage.gf8;
import defpackage.jy4;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class i {
    public final InputManager a;

    public i(InputManager inputManager) {
        this.a = inputManager;
    }

    public final List a() {
        Object objR = gf8.R(1000L, new Function0<List<? extends jy4>>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.InputDevicesDataSourceImpl$getInputDeviceData$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final List<jy4> invoke() {
                InputManager inputManager = this.this$0.a;
                inputManager.getClass();
                int[] inputDeviceIds = inputManager.getInputDeviceIds();
                inputDeviceIds.getClass();
                i iVar = this.this$0;
                ArrayList arrayList = new ArrayList(inputDeviceIds.length);
                for (int i2 : inputDeviceIds) {
                    InputDevice inputDevice = iVar.a.getInputDevice(i2);
                    inputDevice.getClass();
                    String strValueOf = String.valueOf(inputDevice.getVendorId());
                    String name = inputDevice.getName();
                    name.getClass();
                    arrayList.add(new jy4(name, strValueOf));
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
