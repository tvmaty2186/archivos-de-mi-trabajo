package defpackage;

import io.bidmachine.NetworkAdUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class w54 implements kq5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NetworkAdUnit b;

    public /* synthetic */ w54(NetworkAdUnit networkAdUnit, int i2) {
        this.a = i2;
        this.b = networkAdUnit;
    }

    @Override // defpackage.kq5
    public final Object get() {
        String id;
        String str;
        String str2;
        int i2 = this.a;
        NetworkAdUnit networkAdUnit = this.b;
        switch (i2) {
            case 0:
                id = networkAdUnit.getId();
                str = "unReserveGAMAd (networkAdUnitId - ";
                str2 = ")";
                break;
            case 1:
                id = networkAdUnit.getId();
                str = "Fail to load rewarded (Can't find reserved GAMAd by network ad unit id - ";
                str2 = ")";
                break;
            case 2:
                id = networkAdUnit.getId();
                str = "Fail to load interstitial (Can't find reserved GAMAd by network ad unit id - ";
                str2 = ")";
                break;
            case 3:
                id = networkAdUnit.getId();
                str = "Fail to load banner (Can't find reserved GAMAd by network ad unit id - ";
                str2 = ")";
                break;
            case 4:
                id = networkAdUnit.getId();
                str = "Fail to load interstitial (Can't find reserved ad by network ad unit id - ";
                str2 = ")";
                break;
            case 5:
                id = networkAdUnit.getId();
                str = "Fail to load banner (Can't find reserved ad by network ad unit id - ";
                str2 = ")";
                break;
            default:
                id = networkAdUnit.getId();
                str = "Fail to load rewarded (Can't find reserved ad by network ad unit id - ";
                str2 = ")";
                break;
        }
        return yz0.h(str, id, str2);
    }
}
