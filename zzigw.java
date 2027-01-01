package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzigw;
import com.google.android.gms.internal.ads.zzihc;
import defpackage.x7c;
import defpackage.zg0;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class zzigw<MessageT extends zzihc<MessageT, BuilderT>, BuilderT extends zzigw<MessageT, BuilderT>> extends zziff<MessageT, BuilderT> {
    protected MessageT zza;
    private final MessageT zzb;

    public zzigw(MessageT messaget) {
        this.zzb = messaget;
        if (messaget.zzaX()) {
            zg0.p("Default instance must be immutable.");
            throw null;
        }
        this.zza = (MessageT) zza();
    }

    private MessageT zza() {
        return (MessageT) this.zzb.zzbg();
    }

    private static <MessageT extends zzihc<?, ?>> void zzb(MessageT messaget, MessageT messaget2) {
        zziis.zza().zzb(messaget.getClass()).zzd(messaget, messaget2);
    }

    @Override // com.google.android.gms.internal.ads.zziff
    /* JADX INFO: renamed from: zzaE */
    public /* bridge */ /* synthetic */ zziff zzbd(zzigb zzigbVar, zzigm zzigmVar) throws IOException {
        zzbr(zzigbVar, zzigmVar);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zziff
    /* JADX INFO: renamed from: zzaI */
    public /* bridge */ /* synthetic */ zziff zzaZ(byte[] bArr, int i2, int i3) throws zzihu {
        zzbq(bArr, i2, i3);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zziff
    /* JADX INFO: renamed from: zzaK */
    public /* bridge */ /* synthetic */ zziff zzaX(byte[] bArr, int i2, int i3, zzigm zzigmVar) throws zzihu {
        zzbp(bArr, i2, i3, zzigmVar);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zziff
    public /* bridge */ /* synthetic */ zziff zzaQ(zzifg zzifgVar) {
        zzbn((zzihc) zzifgVar);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zziff
    public /* bridge */ /* synthetic */ zziih zzaX(byte[] bArr, int i2, int i3, zzigm zzigmVar) throws zzihu {
        zzbp(bArr, i2, i3, zzigmVar);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zziff
    public /* bridge */ /* synthetic */ zziih zzaZ(byte[] bArr, int i2, int i3) throws zzihu {
        zzbq(bArr, i2, i3);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zziff
    public /* bridge */ /* synthetic */ zziih zzbd(zzigb zzigbVar, zzigm zzigmVar) throws IOException {
        zzbr(zzigbVar, zzigmVar);
        return this;
    }

    public final void zzbg() {
        if (this.zza.zzaX()) {
            return;
        }
        zzbh();
    }

    public void zzbh() {
        MessageT messaget = (MessageT) zza();
        zzb(messaget, this.zza);
        this.zza = messaget;
    }

    @Override // com.google.android.gms.internal.ads.zziij
    public final boolean zzbi() {
        return zzihc.zzg(this.zza, false);
    }

    public final BuilderT zzbj() {
        if (this.zzb.zzaX()) {
            zg0.p("Default instance must be immutable.");
            return null;
        }
        this.zza = (MessageT) zza();
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zziff
    /* JADX INFO: renamed from: zzbk, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public BuilderT zzbf() {
        BuilderT buildert = (BuilderT) zzbw().zzcZ();
        buildert.zza = (MessageT) zzbt();
        return buildert;
    }

    @Override // com.google.android.gms.internal.ads.zziih
    /* JADX INFO: renamed from: zzbl, reason: merged with bridge method [inline-methods] */
    public MessageT zzbt() {
        boolean zZzaX = this.zza.zzaX();
        MessageT messaget = this.zza;
        if (!zZzaX) {
            return messaget;
        }
        messaget.zzbm();
        return this.zza;
    }

    /* JADX INFO: renamed from: zzbm, reason: merged with bridge method [inline-methods] */
    public final MessageT zzbu() {
        MessageT messaget = (MessageT) zzbt();
        if (messaget.zzbi()) {
            return messaget;
        }
        throw zziff.zzaR(messaget);
    }

    public BuilderT zzbn(MessageT messaget) {
        zzbo(messaget);
        return this;
    }

    public BuilderT zzbo(MessageT messaget) {
        if (messaget != null && !zzbw().getClass().isInstance(messaget)) {
            zg0.p("mergeFrom(MessageLite) can only merge messages of the same type.");
            return null;
        }
        if (zzbw().equals(messaget)) {
            return this;
        }
        zzbg();
        zzb(this.zza, messaget);
        return this;
    }

    public BuilderT zzbp(byte[] bArr, int i2, int i3, zzigm zzigmVar) throws zzihu {
        zzbg();
        try {
            zziis.zza().zzb(this.zza.getClass()).zzj(this.zza, bArr, i2, i2 + i3, new zzifl(zzigmVar));
            return this;
        } catch (zzihu e) {
            throw e;
        } catch (IOException e2) {
            x7c.o("Reading from byte array should not throw IOException.", e2);
            return null;
        } catch (IndexOutOfBoundsException unused) {
            x7c.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return null;
        }
    }

    public BuilderT zzbq(byte[] bArr, int i2, int i3) throws zzihu {
        int i4 = zzigm.zzb;
        int i5 = zzifk.zza;
        zzbp(bArr, i2, i3, zzigm.zza);
        return this;
    }

    public BuilderT zzbr(zzigb zzigbVar, zzigm zzigmVar) throws IOException {
        zzbg();
        try {
            zziis.zza().zzb(this.zza.getClass()).zzg(this.zza, zzigc.zza(zzigbVar), zzigmVar);
            return this;
        } catch (RuntimeException e) {
            if (e.getCause() instanceof IOException) {
                throw ((IOException) e.getCause());
            }
            throw e;
        }
    }

    @Override // com.google.android.gms.internal.ads.zziij
    /* JADX INFO: renamed from: zzbs, reason: merged with bridge method [inline-methods] */
    public MessageT zzbw() {
        return this.zzb;
    }

    public /* bridge */ /* synthetic */ zziih zzbv() {
        zzbj();
        return this;
    }

    public final /* synthetic */ zzihc zzbx() {
        return this.zzb;
    }
}
