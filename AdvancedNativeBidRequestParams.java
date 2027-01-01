package com.mbridge.msdk.mbbid.out;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class AdvancedNativeBidRequestParams extends CommonBidRequestParams {
    private int d;
    private int e;

    public AdvancedNativeBidRequestParams(String str, String str2, int i2, int i3) {
        super(str, str2);
        this.d = i3;
        this.e = i2;
    }

    public int getHeight() {
        return this.d;
    }

    public int getWidth() {
        return this.e;
    }

    public void setHeight(int i2) {
        this.d = i2;
    }

    public void setWidth(int i2) {
        this.e = i2;
    }

    public AdvancedNativeBidRequestParams(String str, String str2, String str3, int i2, int i3) {
        super(str, str2, str3);
        this.d = i3;
        this.e = i2;
    }
}
