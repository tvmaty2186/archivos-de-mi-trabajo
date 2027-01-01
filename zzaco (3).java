package com.google.ads.interactivemedia.v3.internal;

import com.google.ads.interactivemedia.v3.internal.zzaco;
import com.google.ads.interactivemedia.v3.internal.zzacs;
import defpackage.x7c;
import defpackage.zg0;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class zzaco<MessageType extends zzacs<MessageType, BuilderType>, BuilderType extends zzaco<MessageType, BuilderType>> extends zzabf<MessageType, BuilderType> {
    protected zzacs zza;
    private final zzacs zzb;

    public zzaco(MessageType messagetype) {
        this.zzb = messagetype;
        if (messagetype.zzas()) {
            zg0.p("Default instance must be immutable.");
            throw null;
        }
        this.zza = messagetype.zzau();
    }

    private static void zza(Object obj, Object obj2) {
        zzaee.zza().zzb(obj.getClass()).zzd(obj, obj2);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzady
    public final boolean zzaP() {
        return zzacs.zzb(this.zza, false);
    }

    public final void zzag() {
        if (this.zza.zzas()) {
            return;
        }
        zzah();
    }

    public void zzah() {
        zzacs zzacsVarZzau = this.zzb.zzau();
        zza(zzacsVarZzau, this.zza);
        this.zza = zzacsVarZzau;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabf
    /* JADX INFO: renamed from: zzaj, reason: merged with bridge method [inline-methods] */
    public final zzaco clone() {
        zzaco zzacoVar = (zzaco) this.zzb.zzm(5, null, null);
        zzacoVar.zza = zzao();
        return zzacoVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzadw
    /* JADX INFO: renamed from: zzak, reason: merged with bridge method [inline-methods] */
    public MessageType zzao() {
        boolean zZzas = this.zza.zzas();
        MessageType messagetype = (MessageType) this.zza;
        if (!zZzas) {
            return messagetype;
        }
        messagetype.zzaw();
        return (MessageType) this.zza;
    }

    public final MessageType zzal() {
        MessageType messagetype = (MessageType) zzao();
        if (messagetype.zzaP()) {
            return messagetype;
        }
        throw new zzaew(messagetype);
    }

    public final zzaco zzam(zzacs zzacsVar) {
        if (!this.zzb.equals(zzacsVar)) {
            if (!this.zza.zzas()) {
                zzah();
            }
            zza(this.zza, zzacsVar);
        }
        return this;
    }

    public final zzaco zzan(byte[] bArr, int i2, int i3, zzace zzaceVar) throws zzadd {
        if (!this.zza.zzas()) {
            zzah();
        }
        try {
            zzaee.zza().zzb(this.zza.getClass()).zzj(this.zza, bArr, 0, i3, new zzabj(zzaceVar));
            return this;
        } catch (zzadd e) {
            throw e;
        } catch (IOException e2) {
            x7c.o("Reading from byte array should not throw IOException.", e2);
            return null;
        } catch (IndexOutOfBoundsException unused) {
            x7c.k("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return null;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzady
    public final /* synthetic */ zzadx zzap() {
        throw null;
    }
}
