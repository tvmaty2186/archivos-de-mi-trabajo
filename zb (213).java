package com.bykv.vk.openvk.ycx.ycx.zb.ycx.zb;

import android.content.Context;
import com.bytedance.sdk.component.utils.ul;
import com.bytedance.sdk.component.zb.ycx.ea;
import com.bytedance.sdk.component.zb.ycx.ok;
import com.bytedance.sdk.component.zb.ycx.syc;
import com.bytedance.sdk.component.zb.ycx.xkz;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ij6;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb {
    private File dj;
    private File lud;
    private Context ycx;
    private com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya zb;
    private volatile boolean sya = false;
    private final List<com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx> lt = new ArrayList();
    private volatile boolean ul = false;

    public zb(Context context, com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar) {
        this.dj = null;
        this.lud = null;
        this.ycx = context;
        this.zb = syaVar;
        this.dj = com.bykv.vk.openvk.ycx.ycx.zb.dj.zb.zb(syaVar.lud(), syaVar.wie());
        this.lud = com.bykv.vk.openvk.ycx.ycx.zb.dj.zb.sya(syaVar.lud(), syaVar.wie());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dj() {
        try {
            this.lud.delete();
            this.dj.delete();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5O1kmNAq89Se0o2xOubMuPS9M=", "aessmQ+lX86ET9htnhSsJ1rq", "WOIolBGfaMSIT/FUgBQ=", Sdk.SDKError.Reason.AD_CLOSED_TEMPLATE_ERROR_VALUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lud() {
        try {
            if (this.dj.renameTo(this.lud)) {
                return;
            }
            throw new IOException("Error renaming file " + this.dj + " to " + this.lud + " for completion!");
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5O1kmNAq89Se0o2xOubMuPS9M=", "aessmQ+lX86ET9htnhSsJ1rq", "XvYoliCzZNeMT8NYiA==", 331);
            th.getMessage();
        }
    }

    private void sya() {
        ea.ycx ycxVarSya = com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya() != null ? com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya().sya() : new ea.ycx("v_preload");
        long jUh = this.zb.uh();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ycxVarSya.ycx(jUh, timeUnit).zb(this.zb.htf(), timeUnit).sya(this.zb.thx(), timeUnit);
        ea eaVarYcx = ycxVarSya.ycx();
        ok.ycx ycxVar = new ok.ycx();
        final long length = this.dj.length();
        int iLt = this.zb.lt();
        boolean zRy = this.zb.ry();
        int iDj = this.zb.dj();
        if (iDj > 0) {
            if (iDj >= this.zb.ok()) {
                zRy = true;
            } else {
                iLt = iDj;
            }
        }
        ycxVar.ycx("videoPreload").ycx(6);
        if (zRy) {
            ycxVar.ycx("RANGE", ij6.l(length, "bytes=", "-")).zb(this.zb.dy()).ycx().zb();
        } else {
            ycxVar.ycx("RANGE", "bytes=" + length + "-" + iLt).zb(this.zb.dy()).ycx().zb();
        }
        eaVarYcx.ycx(ycxVar.zb()).ycx(new com.bytedance.sdk.component.zb.ycx.sya() { // from class: com.bykv.vk.openvk.ycx.ycx.zb.ycx.zb.zb.2
            @Override // com.bytedance.sdk.component.zb.ycx.sya
            public void ycx(com.bytedance.sdk.component.zb.ycx.zb zbVar, xkz xkzVar) throws IOException {
                InputStream inputStreamSya;
                RandomAccessFile randomAccessFile;
                syc sycVarLt;
                long jYcx;
                long j = length;
                syc sycVar = null;
                sycVar = null;
                randomAccessFile = null;
                randomAccessFile = null;
                RandomAccessFile randomAccessFile2 = null;
                try {
                    if (xkzVar != null) {
                        boolean zDj = xkzVar.dj();
                        if (!zDj) {
                            zb zbVar2 = zb.this;
                            zbVar2.ycx(zbVar2.zb, xkzVar.sya(), xkzVar.lud());
                            zb.this.ycx((Closeable) null);
                            zb.this.ycx((Closeable) null);
                            zb.this.ycx(sycVar);
                        }
                        sycVarLt = xkzVar.lt();
                        try {
                            sycVarLt = xkzVar.lt();
                            if (!zDj || sycVarLt == null) {
                                inputStreamSya = null;
                                jYcx = 0;
                            } else {
                                jYcx = length + sycVarLt.ycx();
                                inputStreamSya = sycVarLt.sya();
                            }
                            try {
                                if (inputStreamSya == null) {
                                    zb zbVar3 = zb.this;
                                    zbVar3.ycx(zbVar3.zb, xkzVar.sya(), xkzVar.lud());
                                } else {
                                    randomAccessFile = new RandomAccessFile(zb.this.dj, "rw");
                                    try {
                                        int iUl = com.bykv.vk.openvk.ycx.ycx.zb.ycx.ul();
                                        byte[] bArr = new byte[iUl];
                                        int i2 = 0;
                                        long j2 = 0;
                                        while (true) {
                                            int i3 = inputStreamSya.read(bArr, i2, iUl - i2);
                                            zb zbVar4 = zb.this;
                                            if (i3 == -1) {
                                                if (zbVar4.zb.ry() && jYcx == zb.this.dj.length()) {
                                                    zb.this.lud();
                                                }
                                                zb zbVar5 = zb.this;
                                                zbVar5.ycx(zbVar5.zb, xkzVar.sya());
                                                randomAccessFile2 = randomAccessFile;
                                            } else if (zbVar4.sya) {
                                                zb zbVar6 = zb.this;
                                                zbVar6.zb(zbVar6.zb, xkzVar.sya());
                                                zb.this.ycx(randomAccessFile);
                                            } else {
                                                i2 += i3;
                                                j2 += (long) i3;
                                                if (j2 % ((long) iUl) == 0 || j2 == jYcx - length) {
                                                    com.bykv.vk.openvk.ycx.ycx.zb.dj.zb.ycx(randomAccessFile, bArr, Long.valueOf(j).intValue(), i2, zb.this.zb.wie());
                                                    j += (long) i2;
                                                    i2 = 0;
                                                }
                                            }
                                            zb.this.ycx(inputStreamSya);
                                            zb.this.ycx(sycVarLt);
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        sycVar = sycVarLt;
                                        try {
                                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5O1kmNAq89Se0o2xOubMuPS9M=", "aessmQ+lX86ET9htnhSsJ1rqacc=", "VOAfkBCsZsmTTw==", 244);
                                            zb.this.dj();
                                            zb zbVar7 = zb.this;
                                            zbVar7.ycx(zbVar7.zb, xkzVar != null ? xkzVar.sya() : 601, th.getMessage());
                                            zb.this.ycx(randomAccessFile);
                                            zb.this.ycx(inputStreamSya);
                                            zb.this.ycx(sycVar);
                                        } finally {
                                            zb.this.ycx(randomAccessFile);
                                            zb.this.ycx(inputStreamSya);
                                            zb.this.ycx(sycVar);
                                            zb.this.ycx(xkzVar);
                                            zb.this.zb.dy();
                                            zb.this.zb.lt();
                                            sya.ycx(zb.this.zb);
                                        }
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                randomAccessFile = randomAccessFile2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            inputStreamSya = null;
                            randomAccessFile = null;
                        }
                    } else {
                        zb zbVar8 = zb.this;
                        zbVar8.ycx(zbVar8.zb, 601, "Network link failed.");
                        sycVarLt = null;
                        inputStreamSya = null;
                    }
                    zb.this.ycx(randomAccessFile2);
                    zb.this.ycx(inputStreamSya);
                    zb.this.ycx(sycVarLt);
                } catch (Throwable th4) {
                    th = th4;
                    inputStreamSya = null;
                    randomAccessFile = null;
                }
            }

            @Override // com.bytedance.sdk.component.zb.ycx.sya
            public void ycx(com.bytedance.sdk.component.zb.ycx.zb zbVar, IOException iOException) {
                zb zbVar2 = zb.this;
                zbVar2.ycx(zbVar2.zb, 601, iOException.getMessage());
                sya.ycx(zb.this.zb);
            }
        });
    }

    private boolean zb() {
        if (this.lud.exists()) {
            return true;
        }
        if (!this.zb.ry()) {
            if (this.dj.length() >= this.zb.lt()) {
                return true;
            }
            if (this.zb.dj() > 0 && this.dj.length() >= this.zb.dj()) {
                return true;
            }
        }
        return false;
    }

    public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx interfaceC0043ycx) {
        File[] fileArrListFiles;
        if (this.ul) {
            synchronized (com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx.class) {
                this.lt.add(interfaceC0043ycx);
            }
            return;
        }
        this.lt.add(interfaceC0043ycx);
        if (com.bykv.vk.openvk.ycx.ycx.zb.ycx.jw() && !zb()) {
            try {
                File parentFile = new File(this.zb.lud()).getParentFile();
                if (parentFile != null && (fileArrListFiles = parentFile.listFiles(new FileFilter() { // from class: com.bykv.vk.openvk.ycx.ycx.zb.ycx.zb.zb.1
                    @Override // java.io.FileFilter
                    public boolean accept(File file) {
                        return file.isDirectory();
                    }
                })) != null) {
                    String strWie = this.zb.wie();
                    for (File file : fileArrListFiles) {
                        if (!file.getAbsolutePath().equals(this.zb.lud())) {
                            File file2 = new File(file, strWie);
                            if (file2.exists() && file2.length() > 0) {
                                File fileTru = this.zb.tru();
                                boolean zYcx = ul.ycx(file2, fileTru);
                                file2.getAbsolutePath();
                                fileTru.getAbsolutePath();
                                if (!zYcx) {
                                    break;
                                }
                                this.zb.dj(true);
                                break;
                            }
                        }
                    }
                }
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5O1kmNAq89Se0o2xOubMuPS9M=", "aessmQ+lX86ET9htnhSsJ1rq", "XvYolhaobPeST/tSjRWJLnXhObAbtXrT", 107);
                e.getMessage();
            }
        }
        if (zb()) {
            this.zb.fby(1);
            ycx(this.zb, 200);
            sya.ycx(this.zb);
        } else {
            this.ul = true;
            this.zb.fby(0);
            sya();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zb(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar, int i2) {
        synchronized (com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx.class) {
            try {
                for (com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx interfaceC0043ycx : this.lt) {
                    if (interfaceC0043ycx != null) {
                        interfaceC0043ycx.zb(syaVar, i2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5O1kmNAq89Se0o2xOubMuPS9M=", "aessmQ+lX86ET9htnhSsJ1rq", "WOIihgY=", 265);
            }
        }
    }

    public com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya ycx() {
        return this.zb;
    }

    public void ycx(boolean z) {
        this.sya = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar, int i2) {
        synchronized (com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx.class) {
            try {
                for (com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx interfaceC0043ycx : this.lt) {
                    if (interfaceC0043ycx != null) {
                        interfaceC0043ycx.ycx(syaVar, i2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar, int i2, String str) {
        synchronized (com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx.class) {
            try {
                for (com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx interfaceC0043ycx : this.lt) {
                    if (interfaceC0043ycx != null) {
                        interfaceC0043ycx.ycx(syaVar, i2, str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
