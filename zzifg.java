package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zziff;
import com.google.android.gms.internal.ads.zzifg;
import defpackage.dv9;
import defpackage.x7c;
import defpackage.yz0;
import defpackage.zg0;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzifg<MessageType extends zzifg<MessageType, BuilderType>, BuilderType extends zziff<MessageType, BuilderType>> implements zziii {
    protected transient int zzq = 0;

    public static void zzaV(zzifx zzifxVar) throws IllegalArgumentException {
        if (zzifxVar.zzi()) {
            return;
        }
        zg0.p("Byte string is not UTF-8.");
    }

    public static <T> void zzaW(Iterable<T> iterable, List<? super T> list) {
        zziff.zzaT(iterable, list);
    }

    private String zzdY(String str) {
        String name = getClass().getName();
        StringBuilder sb = new StringBuilder(name.length() + 18 + String.valueOf(str).length() + 44);
        dv9.x(sb, "Serializing ", name, " to a ", str);
        sb.append(" threw an IOException (should never happen).");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zziii
    public zzifx zzaM() {
        try {
            int iZzbr = zzbr();
            zzifx zzifxVar = zzifx.zza;
            byte[] bArr = new byte[iZzbr];
            zzigd zzigdVar = new zzigd(bArr, 0, iZzbr, null);
            zzcY(zzigdVar);
            return zzift.zza(zzigdVar, bArr);
        } catch (IOException e) {
            x7c.o(zzdY("ByteString"), e);
            return null;
        }
    }

    public byte[] zzaN() {
        try {
            int iZzbr = zzbr();
            byte[] bArr = new byte[iZzbr];
            zzigd zzigdVar = new zzigd(bArr, 0, iZzbr, null);
            zzcY(zzigdVar);
            zzigdVar.zzG();
            return bArr;
        } catch (IOException e) {
            x7c.o(zzdY("byte array"), e);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zziii
    public void zzaO(OutputStream outputStream) throws IOException {
        zzigg zziggVar = new zzigg(outputStream, zzigh.zzE(zzbr()));
        zzcY(zziggVar);
        zziggVar.zzx();
    }

    public void zzaP(OutputStream outputStream) throws IOException {
        int iZzbr = zzbr();
        zzigg zziggVar = new zzigg(outputStream, zzigh.zzE((yz0.a(iZzbr, 9, 352) >>> 6) + iZzbr));
        zziggVar.zzr(iZzbr);
        zzcY(zziggVar);
        zziggVar.zzx();
    }

    public int zzaQ() {
        throw new UnsupportedOperationException();
    }

    public void zzaR(int i2) {
        throw new UnsupportedOperationException();
    }

    public zziin zzaS() {
        throw new UnsupportedOperationException("mutableCopy() is not implemented.");
    }

    public int zzaT(zziiz zziizVar) {
        return zzaQ();
    }

    public zzijj zzaU() {
        return new zzijj(this);
    }
}
