package defpackage;

import com.alibaba.netspeed.network.Channel$ConnectionType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class i41 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[Channel$ConnectionType.values().length];
        a = iArr;
        try {
            iArr[Channel$ConnectionType.CONNECTION_2G.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[Channel$ConnectionType.CONNECTION_3G.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[Channel$ConnectionType.CONNECTION_4G.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[Channel$ConnectionType.CONNECTION_5G.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[Channel$ConnectionType.CONNECTION_WIFI.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[Channel$ConnectionType.CONNECTION_BLUETOOTH.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            a[Channel$ConnectionType.CONNECTION_ETHERNET.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            a[Channel$ConnectionType.CONNECTION_NONE.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            a[Channel$ConnectionType.CONNECTION_UNKNOWN.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            a[Channel$ConnectionType.CONNECTION_VPN.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            a[Channel$ConnectionType.CONNECTION_UNKNOWN_CELLULAR.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
    }
}
