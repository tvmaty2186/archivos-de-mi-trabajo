package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzaat extends zzvp {
    static final zzvq zza = new zzaas();
    private final DateFormat zzb = new SimpleDateFormat("hh:mm:ss a");

    private zzaat() {
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final /* bridge */ /* synthetic */ void write(zzabd zzabdVar, Object obj) throws IOException {
        String str;
        Time time = (Time) obj;
        if (time == null) {
            zzabdVar.zzm();
            return;
        }
        synchronized (this) {
            str = this.zzb.format((Date) time);
        }
        zzabdVar.zzg(str);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final Time read(zzabb zzabbVar) throws IOException {
        Time time;
        if (zzabbVar.zzr() == 9) {
            zzabbVar.zzi();
            return null;
        }
        String strZzg = zzabbVar.zzg();
        synchronized (this) {
            DateFormat dateFormat = this.zzb;
            TimeZone timeZone = dateFormat.getTimeZone();
            try {
                try {
                    time = new Time(dateFormat.parse(strZzg).getTime());
                    this.zzb.setTimeZone(timeZone);
                } catch (ParseException e) {
                    String strZzq = zzabbVar.zzq();
                    StringBuilder sb = new StringBuilder(String.valueOf(strZzg).length() + 39 + strZzq.length());
                    sb.append("Failed parsing '");
                    sb.append(strZzg);
                    sb.append("' as SQL Time; at path ");
                    sb.append(strZzq);
                    throw new zzvk(sb.toString(), e);
                }
            } catch (Throwable th) {
                this.zzb.setTimeZone(timeZone);
                throw th;
            }
        }
        return time;
    }

    public /* synthetic */ zzaat(byte[] bArr) {
    }
}
