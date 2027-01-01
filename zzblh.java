package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzblh {
    public static final zzblb zza = zzblb.zzb("gads:app_permissions_caching_expiry_ms:expiry", ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
    public static final zzblb zzb = zzblb.zzb("gads:audio_caching_expiry_ms:expiry", DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    public static final zzblb zzc = zzblb.zzb("gads:battery_caching_expiry_ms:expiry", 10000);
    public static final zzblb zzd = zzblb.zzb("gads:device_info_caching_expiry_ms:expiry", 300000);
    public static final zzblb zze = zzblb.zzb("gads:hsdp_caching_expiry_ms:expiry", 600000);
    public static final zzblb zzf = zzblb.zzb("gads:memory_caching_expiry_ms:expiry", DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    public static final zzblb zzg = zzblb.zzb("gads:sdk_environment_caching_expiry_ms:expiry", 600000);
    public static final zzblb zzh = zzblb.zzb("gads:telephony_caching_expiry_ms:expiry", DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
}
