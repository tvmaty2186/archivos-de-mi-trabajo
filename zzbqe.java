package com.google.android.gms.internal.ads;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbqe implements zzbqs {
    @Override // com.google.android.gms.internal.ads.zzbqs
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcly zzclyVar = (zzcly) obj;
        String str = (String) map.get(HandleInvocationsFromAdViewer.KEY_ACTION);
        if (CampaignEx.JSON_NATIVE_VIDEO_PAUSE.equals(str)) {
            zzclyVar.zzdl();
        } else if (CampaignEx.JSON_NATIVE_VIDEO_RESUME.equals(str)) {
            zzclyVar.zzdm();
        }
    }
}
