package com.aliyun.player.bean;

import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public enum InfoCode {
    Unknown(-1),
    LoopingStart(0),
    BufferedPosition(1),
    CurrentPosition(2),
    AutoPlayStart(3),
    CurrentDownloadSpeed(4),
    UtcTime(5),
    LocalCacheLoaded(6),
    SwitchToSoftwareVideoDecoder(100),
    AudioCodecNotSupport(101),
    AudioDecoderDeviceError(102),
    VideoCodecNotSupport(103),
    VideoDecoderDeviceError(104),
    VideoRenderInitError(105),
    DemuxerTraceID(106),
    NetworkRetry(108),
    CacheSuccess(109),
    CacheError(110),
    LowMemory(111),
    NetworkRetrySuccess(113),
    SubtitleSelectError(114),
    DirectComponentMSG(Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE),
    OpenAudioDeviceFailed(Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE),
    NetworkH3Downgrade(Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE),
    DemuxerSegmentOpenFailed(Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE),
    LongLoadingStopMsg(120),
    DegradeAsH265Adaptive(Sdk.SDKError.Reason.TPAT_ERROR_VALUE),
    VideoPlayerSessionId(Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE),
    TrafficStatistics(Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE),
    RTSServerMaybeDisconnect(805371905),
    RTSServerRecover(805371906);

    private int value;

    InfoCode(int i2) {
        this.value = i2;
    }

    public int getValue() {
        return this.value;
    }
}
