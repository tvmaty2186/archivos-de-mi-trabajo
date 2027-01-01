package com.google.android.gms.internal.ads;

import com.google.android.gms.appset.AppSetIdInfo;
import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final /* synthetic */ class zzffd implements zzhdo {
    static final /* synthetic */ zzffd zza = new zzffd();

    private /* synthetic */ zzffd() {
    }

    @Override // com.google.android.gms.internal.ads.zzhdo
    public final /* synthetic */ zu5 zza(Object obj) {
        AppSetIdInfo appSetIdInfo = (AppSetIdInfo) obj;
        return appSetIdInfo == null ? zzheh.zza(new zzfff(null, -1)) : zzheh.zza(new zzfff(appSetIdInfo.getId(), appSetIdInfo.getScope()));
    }
}
