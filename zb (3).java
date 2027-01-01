package com.bytedance.ycx;

import com.bytedance.ycx.ycx;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zb<T extends ycx<?>> {
    public abstract String dj();

    public abstract int fby();

    public abstract long jc();

    public abstract int jw();

    public abstract boolean lt();

    public abstract long lud();

    public final String sya() {
        return "CREATE TABLE IF NOT EXISTS " + dj() + " (_id INTEGER PRIMARY KEY AUTOINCREMENT, data_id TEXT UNIQUE, data BLOB, priority INTEGER DEFAULT 0, upload_retry_count INTEGER DEFAULT 0, create_time INTEGER);";
    }

    public abstract sya.InterfaceC0154sya ul();

    public abstract long ycx();

    public abstract T ycx(String str, byte[] bArr, int i2, int i3);

    public abstract void ycx(ArrayList<T> arrayList, sya.zb<T> zbVar);

    public abstract int zb();
}
