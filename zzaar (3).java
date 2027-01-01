package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzaar extends zzvp {
    static final zzvq zza = new zzaaq();
    private final DateFormat zzb = new SimpleDateFormat("MMM d, yyyy");

    private zzaar() {
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final /* bridge */ /* synthetic */ void write(zzabd zzabdVar, Object obj) throws IOException {
        String str;
        Date date = (Date) obj;
        if (date == null) {
            zzabdVar.zzm();
            return;
        }
        synchronized (this) {
            str = this.zzb.format((java.util.Date) date);
        }
        zzabdVar.zzg(str);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final Date read(zzabb zzabbVar) throws IOException {
        Date date;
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
                    date = new Date(dateFormat.parse(strZzg).getTime());
                    this.zzb.setTimeZone(timeZone);
                } catch (ParseException e) {
                    String strZzq = zzabbVar.zzq();
                    StringBuilder sb = new StringBuilder(String.valueOf(strZzg).length() + 39 + strZzq.length());
                    sb.append("Failed parsing '");
                    sb.append(strZzg);
                    sb.append("' as SQL Date; at path ");
                    sb.append(strZzq);
                    throw new zzvk(sb.toString(), e);
                }
            } catch (Throwable th) {
                this.zzb.setTimeZone(timeZone);
                throw th;
            }
        }
        return date;
    }

    public /* synthetic */ zzaar(byte[] bArr) {
    }
}
