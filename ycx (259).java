package com.bykv.vk.openvk.ycx.ycx.zb.ycx;

import android.content.Context;
import android.media.MediaDataSource;
import android.text.TextUtils;
import com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya;
import com.bykv.vk.openvk.ycx.ycx.zb.ycx.ycx.zb;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx extends MediaDataSource {
    public static final ConcurrentHashMap<String, ycx> ycx = new ConcurrentHashMap<>();
    private final Context dj;
    private final sya lud;
    private long sya = -2147483648L;
    private final com.bykv.vk.openvk.ycx.ycx.zb.ycx.ycx.sya zb;

    public ycx(Context context, sya syaVar) {
        this.dj = context;
        this.lud = syaVar;
        this.zb = new zb(syaVar);
    }

    public static ycx ycx(Context context, sya syaVar) {
        ycx ycxVar = new ycx(context, syaVar);
        ycx.put(syaVar.wie(), ycxVar);
        return ycxVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.lud.dy();
        com.bykv.vk.openvk.ycx.ycx.zb.ycx.ycx.sya syaVar = this.zb;
        if (syaVar != null) {
            syaVar.zb();
        }
        ycx.remove(this.lud.wie());
    }

    @Override // android.media.MediaDataSource
    public long getSize() throws IOException {
        if (this.sya == -2147483648L) {
            if (this.dj == null || TextUtils.isEmpty(this.lud.dy())) {
                return -1L;
            }
            this.sya = this.zb.sya();
        }
        return this.sya;
    }

    @Override // android.media.MediaDataSource
    public int readAt(long j, byte[] bArr, int i2, int i3) throws IOException {
        int iYcx = this.zb.ycx(j, bArr, i2, i3);
        int length = bArr.length;
        return iYcx;
    }

    public sya ycx() {
        return this.lud;
    }
}
