package com.facebook.internal;

import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class h0 {
    public final /* synthetic */ long a;
    public final /* synthetic */ i0 b;
    public final /* synthetic */ File c;
    public final /* synthetic */ String d;

    public h0(long j, i0 i0Var, File file, String str) {
        this.a = j;
        this.b = i0Var;
        this.c = file;
        this.d = str;
    }

    public final void a() {
        String string;
        i0 i0Var = this.b;
        long j = i0Var.f.get();
        long j2 = this.a;
        File file = this.c;
        if (j2 < j) {
            file.delete();
            return;
        }
        File file2 = i0Var.b;
        String str = this.d;
        str.getClass();
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            messageDigest.getClass();
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            bArrDigest.getClass();
            for (byte b : bArrDigest) {
                sb.append(Integer.toHexString((b >> 4) & 15));
                sb.append(Integer.toHexString(b & 15));
            }
            string = sb.toString();
        } catch (NoSuchAlgorithmException unused) {
            string = null;
        }
        if (!file.renameTo(new File(file2, string))) {
            file.delete();
        }
        ReentrantLock reentrantLock = i0Var.d;
        reentrantLock.lock();
        try {
            if (!i0Var.c) {
                i0Var.c = true;
                com.facebook.j0.d().execute(new com.appsflyer.a(i0Var, 6));
            }
            Unit unit = Unit.a;
        } finally {
            reentrantLock.unlock();
        }
    }
}
