package com.google.ads.interactivemedia.v3.api;

import androidx.annotation.NonNull;
import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.do3;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import io.bidmachine.protobuf.EventTypeExtended;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class AdError extends Exception {
    private final AdErrorCode zza;
    private final AdErrorType zzb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum AdErrorCode {
        INTERNAL_ERROR(-1),
        VAST_MALFORMED_RESPONSE(100),
        UNKNOWN_AD_RESPONSE(TTAdConstant.IMAGE_MODE_1010),
        VAST_TRAFFICKING_ERROR(200),
        VAST_LOAD_TIMEOUT(Sdk.SDKError.Reason.MRAID_ERROR_VALUE),
        VAST_TOO_MANY_REDIRECTS(Sdk.SDKError.Reason.INVALID_IFA_STATUS_VALUE),
        VAST_NO_ADS_AFTER_WRAPPER(303),
        VIDEO_PLAY_ERROR(400),
        VAST_MEDIA_LOAD_TIMEOUT(TTAdConstant.AD_ID_IS_NULL_CODE),
        VAST_LINEAR_ASSET_MISMATCH(TTAdConstant.DEEPLINK_UNAVAILABLE_CODE),
        OVERLAY_AD_PLAYING_FAILED(500),
        OVERLAY_AD_LOADING_FAILED(502),
        VAST_NONLINEAR_ASSET_MISMATCH(503),
        COMPANION_AD_LOADING_FAILED(EventTypeExtended.EVENT_TYPE_EXTENDED_THIRD_QUARTILE_VALUE),
        UNKNOWN_ERROR(DescriptorProtos$Edition.EDITION_LEGACY_VALUE),
        VAST_EMPTY_RESPONSE(1009),
        FAILED_TO_REQUEST_ADS(1005),
        VAST_ASSET_NOT_FOUND(1007),
        ADS_REQUEST_NETWORK_ERROR(TTAdConstant.IMAGE_MODE_1012),
        INVALID_ARGUMENTS(EventTypeExtended.EVENT_TYPE_CLICK_BY_SOURCE_VALUE),
        PLAYLIST_NO_CONTENT_TRACKING(1205),
        UNEXPECTED_ADS_LOADED_EVENT(1206),
        ADS_PLAYER_NOT_PROVIDED(1207),
        WEB_VIEW_ERROR(1208);

        private final int zza;

        AdErrorCode(int i2) {
            this.zza = i2;
        }

        @NonNull
        public static AdErrorCode getErrorCodeByNumber(int i2) {
            for (AdErrorCode adErrorCode : values()) {
                if (adErrorCode.getErrorNumber() == i2) {
                    return adErrorCode;
                }
            }
            return i2 == 1204 ? INTERNAL_ERROR : UNKNOWN_ERROR;
        }

        public int getErrorNumber() {
            return this.zza;
        }

        @Override // java.lang.Enum
        @NonNull
        public String toString() {
            String strName = name();
            int length = String.valueOf(strName).length();
            int i2 = this.zza;
            StringBuilder sb = new StringBuilder(length + 29 + String.valueOf(i2).length() + 1);
            do3.p(i2, "AdErrorCode [name: ", strName, ", number: ", sb);
            sb.append("]");
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum AdErrorType {
        LOAD,
        PLAY
    }

    public AdError(@NonNull AdErrorType adErrorType, int i2, @NonNull String str) {
        this(adErrorType, AdErrorCode.getErrorCodeByNumber(i2), str);
    }

    @NonNull
    public AdErrorCode getErrorCode() {
        return this.zza;
    }

    public int getErrorCodeNumber() {
        return this.zza.getErrorNumber();
    }

    @NonNull
    public AdErrorType getErrorType() {
        return this.zzb;
    }

    @Override // java.lang.Throwable
    @NonNull
    public String getMessage() {
        return super.getMessage();
    }

    @Override // java.lang.Throwable
    @NonNull
    @KeepForSdk
    public String toString() {
        AdErrorCode adErrorCode = this.zza;
        String strValueOf = String.valueOf(this.zzb);
        String strValueOf2 = String.valueOf(adErrorCode);
        String message = getMessage();
        StringBuilder sb = new StringBuilder(js1.c(strValueOf.length(), 33, strValueOf2.length(), 11, String.valueOf(message).length()) + 1);
        dv9.x(sb, "AdError [errorType: ", strValueOf, ", errorCode: ", strValueOf2);
        return ij6.q(sb, ", message: ", message, "]");
    }

    public AdError(@NonNull AdErrorType adErrorType, @NonNull AdErrorCode adErrorCode, @NonNull String str) {
        super(str);
        this.zzb = adErrorType;
        this.zza = adErrorCode;
    }
}
