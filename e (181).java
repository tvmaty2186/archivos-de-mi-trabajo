package com.unity3d.coherence;

import defpackage.jl5;
import defpackage.lc1;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class e implements lc1 {
    public final long a;
    public final ReentrantReadWriteLock b = new ReentrantReadWriteLock();
    public final AtomicInteger c = new AtomicInteger();
    public byte[] d;
    public long[] e;
    public boolean f;

    public e(long j, byte[] bArr) throws CoherenceException {
        if (bArr.length == 0) {
            throw new CoherenceException(5, "wasmBytes is null or empty");
        }
        this.a = j;
        this.d = (byte[]) bArr.clone();
        this.e = new long[1];
        try {
            long j2 = this.a;
            for (int i2 = 0; i2 < this.e.length; i2++) {
                long jVmCreate = CoherenceBridge.vmCreate(j2, this.d);
                if (jVmCreate == 0) {
                    throw new CoherenceException(2, jl5.f(i2, "create_vm failed on slot ", ": ", CoherenceBridge.vmLastError(j2)));
                }
                this.e[i2] = jVmCreate;
            }
        } catch (CoherenceException e) {
            long[] jArr = this.e;
            if (jArr != null) {
                for (int i3 = 0; i3 < jArr.length; i3++) {
                    long j3 = jArr[i3];
                    if (j3 != 0) {
                        CoherenceBridge.vmDrop(this.a, j3);
                        jArr[i3] = 0;
                    }
                }
            }
            throw e;
        }
    }

    public final byte[] a(byte[] bArr) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.b;
        reentrantReadWriteLock.readLock().lock();
        try {
            if (this.f) {
                throw new CoherenceException(3, "pipeline closed");
            }
            if (this.e.length == 0) {
                throw new CoherenceException(3, "no VMs");
            }
            int iFloorMod = Math.floorMod(this.c.getAndIncrement(), this.e.length);
            long j = this.e[iFloorMod];
            if (j == 0) {
                throw new CoherenceException(3, "slot " + iFloorMod + " has no VM");
            }
            try {
                VmInvokeResult vmInvokeResultVmInvokeMain = CoherenceBridge.vmInvokeMain(this.a, j, bArr);
                if (vmInvokeResultVmInvokeMain.status == 0) {
                    byte[] bArr2 = vmInvokeResultVmInvokeMain.bytes;
                    if (bArr2 == null) {
                        bArr2 = new byte[0];
                    }
                    reentrantReadWriteLock.readLock().unlock();
                    return bArr2;
                }
                int i2 = vmInvokeResultVmInvokeMain.status;
                String str = vmInvokeResultVmInvokeMain.errorMessage;
                if (str == null) {
                    str = "";
                }
                throw new CoherenceException(i2, str);
            } catch (Throwable th) {
                throw new CoherenceException(6, th.toString());
            }
        } catch (Throwable th2) {
            reentrantReadWriteLock.readLock().unlock();
            throw th2;
        }
    }

    public final void b(byte[] bArr) throws CoherenceException {
        if (bArr.length == 0) {
            throw new CoherenceException(5, "wasmBytes is null or empty");
        }
        ReentrantReadWriteLock reentrantReadWriteLock = this.b;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (this.f) {
                throw new CoherenceException(3, "pipeline closed");
            }
            this.d = (byte[]) bArr.clone();
            String strVmLastError = null;
            int i2 = -1;
            int i3 = 0;
            while (true) {
                long[] jArr = this.e;
                if (i3 >= jArr.length) {
                    break;
                }
                long j = jArr[i3];
                long j2 = this.a;
                if (j != 0) {
                    CoherenceBridge.vmDrop(j2, j);
                    this.e[i3] = 0;
                }
                long jVmCreate = CoherenceBridge.vmCreate(j2, this.d);
                if (jVmCreate == 0 && strVmLastError == null) {
                    strVmLastError = CoherenceBridge.vmLastError(j2);
                    i2 = i3;
                }
                this.e[i3] = jVmCreate;
                i3++;
            }
            if (strVmLastError == null) {
                reentrantReadWriteLock.writeLock().unlock();
                return;
            }
            throw new CoherenceException(2, "create_vm failed on slot " + i2 + ": " + strVmLastError);
        } catch (Throwable th) {
            reentrantReadWriteLock.writeLock().unlock();
            throw th;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.b;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (!this.f) {
                this.f = true;
                long[] jArr = this.e;
                if (jArr != null) {
                    for (int i2 = 0; i2 < jArr.length; i2++) {
                        long j = jArr[i2];
                        if (j != 0) {
                            CoherenceBridge.vmDrop(this.a, j);
                            jArr[i2] = 0;
                        }
                    }
                }
                this.e = new long[0];
            }
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
    }
}
