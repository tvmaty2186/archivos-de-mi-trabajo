package com.bykv.vk.openvk.ycx.ycx.zb.ycx.ycx;

import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.zb.ycx.ea;
import com.bytedance.sdk.component.zb.ycx.ok;
import com.bytedance.sdk.component.zb.ycx.syc;
import com.bytedance.sdk.component.zb.ycx.xkz;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.jl5;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.SocketTimeoutException;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb implements sya {
    private File dj;
    private RandomAccessFile ea;
    private long lt;
    private File lud;
    private final com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya ok;
    private volatile long ry;
    private boolean ycx;
    private volatile long zb = -2147483648L;
    private final Object sya = new Object();
    private volatile long ul = -1;
    private volatile int fby = -100;
    private volatile boolean jw = false;
    private volatile boolean jc = false;

    public zb(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar) {
        this.lt = 0L;
        this.ea = null;
        this.ok = syaVar;
        try {
            String strLud = syaVar.lud();
            String strWie = syaVar.wie();
            this.dj = com.bykv.vk.openvk.ycx.ycx.zb.dj.zb.zb(strLud, strWie);
            this.lud = com.bykv.vk.openvk.ycx.ycx.zb.dj.zb.sya(strLud, strWie);
            if (dj()) {
                this.ea = new RandomAccessFile(this.lud, "r");
            } else {
                this.ea = new RandomAccessFile(this.dj, "rw");
            }
            if (!dj()) {
                this.lt = this.dj.length();
                ycx();
            }
            this.ycx = com.bykv.vk.openvk.ycx.ycx.zb.ycx.lt() == 2;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5O1kmNAq89Se0o2wC9as+F", "duspnAKYZtCORthciCGsKULNLJYLuUDKkEY=", "B+cjnBfi", 94);
            syaVar.dy();
        }
    }

    private boolean dj() {
        return this.lud.exists();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lt() throws IOException {
        synchronized (this.sya) {
            if (dj()) {
                this.ok.dy();
                this.ok.wie();
                return;
            }
            try {
                if (!this.dj.renameTo(this.lud)) {
                    throw new IOException("Error renaming file " + this.dj + " to " + this.lud + " for completion!");
                }
                RandomAccessFile randomAccessFile = this.ea;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.ea = new RandomAccessFile(this.lud, "rw");
                this.ok.wie();
                this.ok.dy();
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5O1kmNAq89Se0o2wC9as+F", "duspnAKYZtCORthciCGsKULNLJYLuUDKkEY=", "WOEghQ+5fcI=", 333);
                th.getMessage();
            }
        }
    }

    private long lud() {
        return dj() ? this.lud.length() : this.dj.length();
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.ycx.ycx.sya
    public long sya() throws IOException {
        if (dj()) {
            this.zb = this.lud.length();
        } else {
            synchronized (this.sya) {
                int i2 = 0;
                while (true) {
                    try {
                        if (this.zb != -2147483648L || this.jw) {
                            break;
                        }
                        i2 += 15;
                        try {
                            this.sya.wait(5L);
                            if (i2 > 20000) {
                                return -1L;
                            }
                        } catch (InterruptedException e) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5O1kmNAq89Se0o2wC9as+F", "duspnAKYZtCORthciCGsKULNLJYLuUDKkEY=", "V+sjkhe0", 354);
                            throw new IOException("total length InterruptException");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        return this.zb;
    }

    public void ycx() {
        ea.ycx ycxVarSya = com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya() != null ? com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya().sya() : new ea.ycx("v_cache");
        long jUh = this.ok.uh();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ycxVarSya.ycx(jUh, timeUnit).zb(this.ok.htf(), timeUnit).sya(this.ok.thx(), timeUnit);
        ea eaVarYcx = ycxVarSya.ycx();
        this.ok.wie();
        eaVarYcx.ycx(new ok.ycx().ycx("RANGE", jl5.g(this.lt, "-", new StringBuilder("bytes="))).zb(this.ok.dy()).ycx().ycx("videoLoadWhenPlaying").ycx(9).zb()).ycx(new com.bytedance.sdk.component.zb.ycx.sya() { // from class: com.bykv.vk.openvk.ycx.ycx.zb.ycx.ycx.zb.1
            @Override // com.bytedance.sdk.component.zb.ycx.sya
            public void ycx(com.bytedance.sdk.component.zb.ycx.zb zbVar, xkz xkzVar) throws IOException {
                syc sycVarLt;
                long length;
                long j;
                zb zbVar2 = zb.this;
                if (xkzVar == null) {
                    zbVar2.ycx(Sdk.SDKError.Reason.AD_INTERNAL_INTEGRATION_ERROR_VALUE, "response is empty");
                    return;
                }
                InputStream inputStreamSya = null;
                try {
                    zbVar2.jc = xkzVar.dj();
                    if (zb.this.jc) {
                        sycVarLt = xkzVar.lt();
                        try {
                            if (zb.this.jc && sycVarLt != null) {
                                zb.this.zb = sycVarLt.ycx() + zb.this.lt;
                                inputStreamSya = sycVarLt.sya();
                            }
                            if (inputStreamSya == null) {
                                zb.this.ycx(Sdk.SDKError.Reason.CONFIG_NOT_FOUND_ERROR_VALUE, "input_stream is empty");
                                if (inputStreamSya != null) {
                                    try {
                                        inputStreamSya.close();
                                    } catch (Throwable th) {
                                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5O1kmNAq89Se0o2wC9as+F", "duspnAKYZtCORthciCGsKULNLJYLuUDKkEaTDA==", "VOAfkBCsZsmTTw==", 203);
                                        return;
                                    }
                                }
                                if (sycVarLt != null) {
                                    sycVarLt.close();
                                }
                                xkzVar.close();
                                if (zb.this.jc && zb.this.dj.length() == zb.this.zb) {
                                    zb.this.lt();
                                    return;
                                }
                                return;
                            }
                            int iUl = com.bykv.vk.openvk.ycx.ycx.zb.ycx.ul();
                            byte[] bArr = new byte[iUl];
                            long j2 = zb.this.lt;
                            long unused = zb.this.zb;
                            long unused2 = zb.this.lt;
                            zb.this.ok.dy();
                            long j3 = 0;
                            long j4 = 0;
                            int i2 = 0;
                            while (true) {
                                int i3 = inputStreamSya.read(bArr, i2, iUl - i2);
                                if (i3 == -1) {
                                    break;
                                }
                                i2 += i3;
                                j4 += (long) i3;
                                if (zb.this.jw) {
                                    break;
                                }
                                boolean z = j4 % ((long) iUl) == j3 || j4 == zb.this.zb - zb.this.lt;
                                long unused3 = zb.this.zb;
                                StringBuilder sb = new StringBuilder();
                                sb.append(j4);
                                sb.append(", waitingAtPost=");
                                long unused4 = zb.this.ry;
                                if (z) {
                                    synchronized (zb.this.sya) {
                                        try {
                                            com.bykv.vk.openvk.ycx.ycx.zb.dj.zb.ycx(zb.this.ea, bArr, Long.valueOf(j2).intValue(), i2, zb.this.ok.wie());
                                            if (zb.this.ycx && zb.this.ry > -1 && zb.this.lt + j4 >= zb.this.ry) {
                                                zb.this.sya.notify();
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                    j2 += (long) i2;
                                    i2 = 0;
                                }
                                j3 = 0;
                            }
                            long unused5 = zb.this.lt;
                            long unused6 = zb.this.zb;
                            long unused7 = zb.this.zb;
                            long unused8 = zb.this.lt;
                        } catch (Throwable th3) {
                            th = th3;
                            try {
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5O1kmNAq89Se0o2wC9as+F", "duspnAKYZtCORthciCGsKULNLJYLuUDKkEaTDA==", "VOAfkBCsZsmTTw==", 184);
                                zb.this.ycx(Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE, th.getMessage());
                                if (inputStreamSya != null) {
                                    try {
                                        inputStreamSya.close();
                                    } catch (Throwable th4) {
                                        return;
                                    }
                                }
                                if (sycVarLt != null) {
                                    sycVarLt.close();
                                }
                                xkzVar.close();
                                if (zb.this.jc) {
                                    if (length == j) {
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            } finally {
                                if (inputStreamSya != null) {
                                    try {
                                        inputStreamSya.close();
                                    } catch (Throwable th5) {
                                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th5, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5O1kmNAq89Se0o2wC9as+F", "duspnAKYZtCORthciCGsKULNLJYLuUDKkEaTDA==", "VOAfkBCsZsmTTw==", 203);
                                    }
                                }
                                if (sycVarLt != null) {
                                    sycVarLt.close();
                                }
                                xkzVar.close();
                                if (zb.this.jc && zb.this.dj.length() == zb.this.zb) {
                                    zb.this.lt();
                                }
                            }
                        }
                    } else {
                        zb.this.ycx(xkzVar.sya(), xkzVar.lud());
                        sycVarLt = null;
                    }
                    if (inputStreamSya != null) {
                        try {
                            inputStreamSya.close();
                        } catch (Throwable th6) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th6, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5O1kmNAq89Se0o2wC9as+F", "duspnAKYZtCORthciCGsKULNLJYLuUDKkEaTDA==", "VOAfkBCsZsmTTw==", 203);
                            return;
                        }
                    }
                    if (sycVarLt != null) {
                        sycVarLt.close();
                    }
                    xkzVar.close();
                    if (zb.this.jc && zb.this.dj.length() == zb.this.zb) {
                        zb.this.lt();
                    }
                } catch (Throwable th7) {
                    th = th7;
                    sycVarLt = null;
                }
            }

            @Override // com.bytedance.sdk.component.zb.ycx.sya
            public void ycx(com.bytedance.sdk.component.zb.ycx.zb zbVar, IOException iOException) {
                zb.this.ycx(30000, iOException.getMessage());
            }
        });
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.ycx.ycx.sya
    public void zb() {
        try {
            if (!this.jw) {
                this.ea.close();
            }
            File file = this.dj;
            if (file != null) {
                file.setLastModified(System.currentTimeMillis());
            }
            File file2 = this.lud;
            if (file2 != null) {
                file2.setLastModified(System.currentTimeMillis());
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5O1kmNAq89Se0o2wC9as+F", "duspnAKYZtCORthciCGsKULNLJYLuUDKkEY=", "WOIihgY=", 296);
        }
        this.jw = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(int i2, String str) {
        JSONObject jSONObjectSya;
        this.jc = false;
        this.fby = i2;
        this.zb = this.ul;
        htf.zb("CSJ_MediaDLPlay", "handleFailResponse: ", Integer.valueOf(i2), " ", str);
        com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar = this.ok;
        if (syaVar == null || !syaVar.ycx() || (jSONObjectSya = this.ok.sya()) == null) {
            return;
        }
        try {
            jSONObjectSya.put("error_real_code", i2);
            jSONObjectSya.put("error_real_msg", str);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5O1kmNAq89Se0o2wC9as+F", "duspnAKYZtCORthciCGsKULNLJYLuUDKkEY=", "U+8jkQ+5T8aJRuVYnwGvJkjr", Sdk.SDKError.Reason.INVALID_CSB_DATA_VALUE);
            htf.ycx("CSJ_MediaDLPlay", "handleFailResponse: ", th);
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.ycx.ycx.sya
    public int ycx(long j, byte[] bArr, int i2, int i3) throws IOException {
        try {
            if (j == this.zb) {
                return -1;
            }
            int i4 = 0;
            int i5 = 0;
            while (!this.jw) {
                synchronized (this.sya) {
                    try {
                        if (j < lud()) {
                            this.ea.seek(j);
                            i5 = this.ea.read(bArr, i2, i3);
                        } else {
                            i4 += 33;
                            this.ry = j;
                            this.sya.wait(33L);
                            this.ry = -1L;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i5 > 0) {
                    return i5;
                }
                com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar = this.ok;
                if (syaVar != null && syaVar.ycx() && this.fby != -100 && (!this.jc || this.zb == this.ul)) {
                    throw new IOException();
                }
                if (i4 >= 20000) {
                    throw new SocketTimeoutException();
                }
            }
            return -1;
        } catch (Throwable th2) {
            if (th2 instanceof IOException) {
                throw th2;
            }
            throw new IOException();
        }
    }
}
