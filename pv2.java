package defpackage;

import com.bumptech.glide.load.DataSource;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class pv2 {
    public static final pv2 b = new pv2(0);
    public static final pv2 c = new pv2(1);
    public static final pv2 d = new pv2(2);
    public static final pv2 e = new pv2(3);
    public final /* synthetic */ int a;

    public /* synthetic */ pv2(int i2) {
        this.a = i2;
    }

    public final boolean a(DataSource dataSource) {
        switch (this.a) {
            case 0:
                return false;
            case 1:
                return (dataSource == DataSource.DATA_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
            case 2:
                return false;
            default:
                return dataSource == DataSource.REMOTE;
        }
    }
}
