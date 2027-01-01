package com.bytedance.sdk.component.lud.zb.sya.ycx;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb implements com.bytedance.sdk.component.lud.zb, Cloneable {
    private static volatile com.bytedance.sdk.component.lud.zb jw;
    private int dj;
    private File fby;
    private boolean lt;
    private boolean lud;
    private int sya;
    private boolean ul;
    private long ycx;
    private int zb;

    public zb(int i2, int i3, int i4, long j, File file) {
        this(i2, i3, i4, j, i3 != 0, j != 0, file);
    }

    public static com.bytedance.sdk.component.lud.zb jw() {
        return jw;
    }

    public static com.bytedance.sdk.component.lud.zb ycx(File file) {
        long jYcx;
        int iSya;
        int iDj;
        file.mkdirs();
        if (jw == null) {
            iSya = 10;
            iDj = 14;
            jYcx = 20;
        } else {
            jYcx = jw.ycx();
            iSya = jw.sya();
            iDj = jw.dj();
        }
        return new zb(0, iSya, iDj, jYcx, file);
    }

    @Override // com.bytedance.sdk.component.lud.zb
    public int dj() {
        return this.dj;
    }

    @Override // com.bytedance.sdk.component.lud.zb
    public File fby() {
        return this.fby;
    }

    @Override // com.bytedance.sdk.component.lud.zb
    public boolean lt() {
        return this.ul;
    }

    @Override // com.bytedance.sdk.component.lud.zb
    public boolean lud() {
        return this.lud;
    }

    @Override // com.bytedance.sdk.component.lud.zb
    public int sya() {
        return this.sya;
    }

    @Override // com.bytedance.sdk.component.lud.zb
    public boolean ul() {
        return this.lt;
    }

    @Override // com.bytedance.sdk.component.lud.zb
    public int zb() {
        return this.zb;
    }

    public zb(int i2, int i3, int i4, long j, boolean z, boolean z2, File file) {
        this.ycx = j;
        this.zb = i2;
        this.sya = i3;
        this.dj = i4;
        this.lud = z;
        this.lt = z2;
        this.fby = file;
        this.ul = i4 != 0;
    }

    public static void ycx(Context context, com.bytedance.sdk.component.lud.zb zbVar) {
        if (zbVar != null) {
            jw = zbVar;
        } else {
            jw = ycx(new File(context.getCacheDir(), "image"));
        }
    }

    @Override // com.bytedance.sdk.component.lud.zb
    public long ycx() {
        return this.ycx;
    }
}
