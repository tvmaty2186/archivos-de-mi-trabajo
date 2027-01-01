package com.mbridge.msdk.foundation.controller.authoritycontroller;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class a {
    protected int a;
    protected int b;
    protected int c;
    protected int d;

    public void a(int i2) {
        this.a = i2;
        this.b = i2;
        this.c = i2;
    }

    public void authDeviceIdStatus(int i2) {
        this.b = i2;
    }

    public void authGenDataStatus(int i2) {
        this.a = i2;
    }

    public void authOtherDataStatus(int i2) {
        this.d = i2;
    }

    public void authSerialIdStatus(int i2) {
        this.c = i2;
    }

    public int getAuthDeviceIdStatus() {
        return this.b;
    }

    public int getAuthGenDataStatus() {
        return this.a;
    }

    public int getAuthSerialIdStatus() {
        return this.c;
    }

    public int getOtherDataStatus() {
        return this.d;
    }

    public int getStatusByKey(String str) {
        if (!TextUtils.isEmpty(str)) {
            str.getClass();
            switch (str) {
                case "authority_serial_id":
                    return this.c;
                case "authority_device_id":
                    return this.b;
                case "authority_general_data":
                    return this.a;
                case "authority_other":
                    return this.d;
            }
        }
        return 1;
    }
}
