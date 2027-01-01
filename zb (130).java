package com.bytedance.sdk.component.ul;

import com.bytedance.sdk.component.zb.ycx.jc;
import java.io.File;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb {
    final String dj;
    private File fby = null;
    private byte[] jc = null;
    private final boolean jw;
    final long lt;
    final long lud;
    final Map<String, String> sya;
    jc ul;
    final int ycx;
    final String zb;

    public zb(boolean z, int i2, String str, Map<String, String> map, String str2, long j, long j2) {
        this.jw = z;
        this.ycx = i2;
        this.zb = str;
        this.sya = map;
        this.dj = str2;
        this.lud = j;
        this.lt = j2;
    }

    public String dj() {
        return this.dj;
    }

    public boolean lt() {
        return this.jw;
    }

    public File lud() {
        return this.fby;
    }

    public Map<String, String> sya() {
        return this.sya;
    }

    public jc ul() {
        return this.ul;
    }

    public int ycx() {
        return this.ycx;
    }

    public String zb() {
        return this.zb;
    }

    public void ycx(File file) {
        this.fby = file;
    }

    public void ycx(byte[] bArr) {
        this.jc = bArr;
    }

    public void ycx(jc jcVar) {
        this.ul = jcVar;
    }
}
