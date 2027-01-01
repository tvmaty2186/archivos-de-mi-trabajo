package com.cicada.player.utils.media;

import android.graphics.SurfaceTexture;
import android.media.ImageReader;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.text.TextUtils;
import android.view.Surface;
import com.cicada.player.utils.Logger;
import com.cicada.player.utils.NativeUsed;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.tapjoy.TJAdUnitConstants;
import defpackage.dv9;
import defpackage.h43;
import defpackage.ij6;
import defpackage.v10;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@NativeUsed
public class MediaCodecDecoder {
    private static int CODEC_CATEGORY_AUDIO = 1;
    private static int CODEC_CATEGORY_VIDEO = 0;
    private static final int ERROR = -1;
    private static final int ERROR_DRM_LEVEL_NOT_SUPPORT = -95;
    private static final String TAG = "MediaCodecDecoder";
    private static final int TRY_AGAIN = -11;
    private String mDecoderName;
    private String mMime;
    private ImageReader mPlaceholderImageReader;
    private Surface mSurface;
    private SurfaceTexture mSurfaceTexture;
    private static final Object queLock = new Object();
    static List<String> blackCodecPrefix = new ArrayList();
    static List<String> blackCodecSuffix = new ArrayList();
    private Map<String, byte[]> mCodecSpecificDataMap = new LinkedHashMap();
    private int mCodecCateGory = CODEC_CATEGORY_VIDEO;
    private MediaCodec mMediaCodec = null;
    private MediaCrypto mediaCrypto = null;
    private boolean forceInsecureDecoder = false;
    private ByteBuffer[] mInputBuffers = null;
    private ByteBuffer[] mOutputBuffers = null;
    private MediaCodec.BufferInfo mBufferInfo = null;
    private boolean started = false;

    private String GetLogTag() {
        return TAG + "-" + this.mMime;
    }

    private MediaCodec.CryptoInfo createCryptoInfo(EncryptionInfo encryptionInfo) {
        int i2;
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        cryptoInfo.key = encryptionInfo.key_id;
        cryptoInfo.iv = encryptionInfo.iv;
        List<SubsampleEncryptionInfo> list = encryptionInfo.subsamples;
        if (list != null) {
            int size = list.size();
            cryptoInfo.numSubSamples = size;
            cryptoInfo.numBytesOfClearData = new int[size];
            cryptoInfo.numBytesOfEncryptedData = new int[size];
            for (int i3 = 0; i3 < encryptionInfo.subsamples.size(); i3++) {
                SubsampleEncryptionInfo subsampleEncryptionInfo = encryptionInfo.subsamples.get(i3);
                cryptoInfo.numBytesOfClearData[i3] = subsampleEncryptionInfo.bytes_of_clear_data;
                cryptoInfo.numBytesOfEncryptedData[i3] = subsampleEncryptionInfo.bytes_of_protected_data;
            }
        }
        if (!C.CENC_TYPE_cenc.equals(encryptionInfo.scheme) && !C.CENC_TYPE_cens.equals(encryptionInfo.scheme)) {
            i2 = (C.CENC_TYPE_cbc1.equals(encryptionInfo.scheme) || C.CENC_TYPE_cbcs.equals(encryptionInfo.scheme)) ? 2 : 1;
            if (C.CENC_TYPE_cens.equals(encryptionInfo.scheme) && !C.CENC_TYPE_cbcs.equals(encryptionInfo.scheme)) {
                return cryptoInfo;
            }
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(encryptionInfo.crypt_byte_block, encryptionInfo.skip_byte_block));
            return cryptoInfo;
        }
        cryptoInfo.mode = i2;
        if (C.CENC_TYPE_cens.equals(encryptionInfo.scheme)) {
        }
        cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(encryptionInfo.crypt_byte_block, encryptionInfo.skip_byte_block));
        return cryptoInfo;
    }

    private OutputBufferInfo fillDecodeBufferInfo(int i2) {
        OutputBufferInfo outputBufferInfo = new OutputBufferInfo();
        outputBufferInfo.type = 0;
        outputBufferInfo.index = i2;
        MediaCodec.BufferInfo bufferInfo = this.mBufferInfo;
        outputBufferInfo.pts = bufferInfo.presentationTimeUs;
        outputBufferInfo.eos = (bufferInfo.flags & 4) != 0;
        outputBufferInfo.bufferSize = bufferInfo.size;
        outputBufferInfo.bufferOffset = bufferInfo.offset;
        return outputBufferInfo;
    }

    private OutputBufferInfo fillFormatOutputBufferInfo() {
        try {
            MediaFormat outputFormat = this.mMediaCodec.getOutputFormat();
            OutputBufferInfo outputBufferInfo = new OutputBufferInfo();
            outputBufferInfo.type = 1;
            outputBufferInfo.eos = false;
            if (this.mCodecCateGory != CODEC_CATEGORY_VIDEO) {
                outputBufferInfo.audioChannelCount = getFormatInteger(outputFormat, "channel-count");
                outputBufferInfo.audioChannelMask = getFormatInteger(outputFormat, "channel-mask");
                outputBufferInfo.audioSampleRate = getFormatInteger(outputFormat, "sample-rate");
                outputBufferInfo.audioFormat = getFormatInteger(outputFormat, "pcm-encoding");
                return outputBufferInfo;
            }
            outputBufferInfo.videoCropBottom = getFormatInteger(outputFormat, "crop-bottom");
            outputBufferInfo.videoCropLeft = getFormatInteger(outputFormat, "crop-left");
            outputBufferInfo.videoCropRight = getFormatInteger(outputFormat, "crop-right");
            outputBufferInfo.videoCropTop = getFormatInteger(outputFormat, "crop-top");
            outputBufferInfo.videoHeight = getFormatInteger(outputFormat, TJAdUnitConstants.String.WIDTH);
            outputBufferInfo.videoWidth = getFormatInteger(outputFormat, TJAdUnitConstants.String.HEIGHT);
            outputBufferInfo.videoPixelFormat = getFormatInteger(outputFormat, "color-format");
            outputBufferInfo.videoSliceHeight = getFormatInteger(outputFormat, "slice-height");
            outputBufferInfo.videoStride = getFormatInteger(outputFormat, "stride");
            return outputBufferInfo;
        } catch (Exception unused) {
            return null;
        }
    }

    private String findDecoderName(MediaFormat mediaFormat) {
        MediaCrypto mediaCrypto = this.mediaCrypto;
        boolean z = false;
        if (mediaCrypto != null && !this.forceInsecureDecoder && mediaCrypto.requiresSecureDecoderComponent(this.mMime)) {
            z = true;
        }
        String decoderName = getDecoderName(mediaFormat, z);
        Logger.i(GetLogTag(), "findDecoderName : " + decoderName + " , secure = " + z);
        return decoderName;
    }

    private String getDecoderName(MediaFormat mediaFormat, boolean z) {
        List<MediaCodecInfo> codecInfos = MediaCodecUtils.getCodecInfos(this.mMime, z, mediaFormat);
        String notBlackCodecName = getNotBlackCodecName(codecInfos);
        return (this.mediaCrypto == null || !TextUtils.isEmpty(notBlackCodecName) || codecInfos.isEmpty()) ? notBlackCodecName : codecInfos.get(0).getName();
    }

    private static int getFormatInteger(MediaFormat mediaFormat, String str) {
        if (mediaFormat.containsKey(str)) {
            return mediaFormat.getInteger(str);
        }
        return -1;
    }

    private ByteBuffer getInputBuffer(int i2) {
        try {
            return this.mMediaCodec.getInputBuffer(i2);
        } catch (Exception e) {
            Logger.e(GetLogTag(), "getInputBuffer fail " + e.getMessage());
            return null;
        }
    }

    private String getNotBlackCodecName(List<MediaCodecInfo> list) {
        if (list.isEmpty()) {
            return null;
        }
        for (MediaCodecInfo mediaCodecInfo : list) {
            if (!isBlackCodec(mediaCodecInfo)) {
                return mediaCodecInfo.getName();
            }
        }
        return null;
    }

    private Surface getPlaceholderSurface() {
        Surface surface = this.mSurface;
        if (surface != null) {
            return surface;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                this.mSurfaceTexture = h43.c();
                this.mSurface = new Surface(this.mSurfaceTexture);
                Logger.d(GetLogTag(), "Lazy-created placeholder Surface using API 26+ constructor.");
            } catch (Exception e) {
                Logger.e(GetLogTag(), "Failed to create placeholder SurfaceTexture: " + e.getMessage());
                this.mSurfaceTexture = null;
                this.mSurface = null;
            }
        } else {
            try {
                ImageReader imageReaderNewInstance = ImageReader.newInstance(1, 1, 34, 2);
                this.mPlaceholderImageReader = imageReaderNewInstance;
                this.mSurface = imageReaderNewInstance.getSurface();
                Logger.d(GetLogTag(), "Lazy-created placeholder Surface using ImageReader for API 23-25");
            } catch (Exception e2) {
                Logger.e(GetLogTag(), "Failed to create ImageReader as placeholder: " + e2.getMessage());
            }
        }
        return this.mSurface;
    }

    private static boolean isBlackCodec(MediaCodecInfo mediaCodecInfo) {
        if (blackCodecPrefix.isEmpty()) {
            blackCodecPrefix.add("OMX.PV.");
            blackCodecPrefix.add("OMX.google.");
            blackCodecPrefix.add("OMX.ARICENT.");
            blackCodecPrefix.add("OMX.SEC.WMV.Decoder");
            blackCodecPrefix.add("OMX.SEC.MP3.Decoder");
            blackCodecPrefix.add("OMX.MTK.VIDEO.DECODER.VC1");
            blackCodecPrefix.add("OMX.SEC.vp8.dec");
        }
        if (blackCodecSuffix.isEmpty()) {
            blackCodecSuffix.add(".sw.dec");
            blackCodecSuffix.add(".hevcswvdec");
        }
        String name = mediaCodecInfo.getName();
        Iterator<String> it = blackCodecPrefix.iterator();
        while (it.hasNext()) {
            if (name.startsWith(it.next())) {
                return true;
            }
        }
        Iterator<String> it2 = blackCodecSuffix.iterator();
        while (it2.hasNext()) {
            if (name.endsWith(it2.next())) {
                return true;
            }
        }
        return false;
    }

    private int queueInputBufferInner(int i2, byte[] bArr, long j, boolean z, boolean z2, Object obj) {
        ByteBuffer inputBuffer;
        String strGetLogTag;
        String string;
        int i3 = -1;
        if (this.mMediaCodec == null || (inputBuffer = getInputBuffer(i2)) == null) {
            return -1;
        }
        inputBuffer.clear();
        int errorCode = 0;
        if (bArr != null) {
            inputBuffer.put(bArr, 0, bArr.length);
            inputBuffer.flip();
        }
        int i4 = z ? 2 : 0;
        if (bArr == null) {
            i4 |= 4;
        }
        int i5 = i4;
        boolean z3 = z2 && bArr != null;
        try {
            if (z3) {
                MediaCodec.CryptoInfo cryptoInfoCreateCryptoInfo = createCryptoInfo((EncryptionInfo) obj);
                synchronized (queLock) {
                    this.mMediaCodec.queueSecureInputBuffer(i2, 0, cryptoInfoCreateCryptoInfo, j, i5);
                }
            } else {
                int i6 = i5 & 4;
                MediaCodec mediaCodec = this.mMediaCodec;
                if (i6 == 4) {
                    mediaCodec.queueInputBuffer(i2, 0, 0, 0L, i5);
                } else {
                    mediaCodec.queueInputBuffer(i2, 0, inputBuffer.limit(), j, i5);
                }
            }
            return 0;
        } catch (MediaCodec.CryptoException e) {
            int errorCode2 = e.getErrorCode();
            String str = z3 ? "queueSecureInputBuffer" : "queueInputBuffer";
            Logger.e(GetLogTag(), str + " fail, code=" + errorCode2 + " msg=" + e.getMessage());
            if (z3 && (errorCode2 == 4 || errorCode2 == 6 || errorCode2 == 7)) {
                return ERROR_DRM_LEVEL_NOT_SUPPORT;
            }
            return -1;
        } catch (IllegalStateException e2) {
            if (e2 instanceof MediaCodec.CodecException) {
                errorCode = ((MediaCodec.CodecException) e2).getErrorCode();
                if (z3 && errorCode == Integer.MIN_VALUE) {
                    i3 = ERROR_DRM_LEVEL_NOT_SUPPORT;
                }
            }
            String str2 = z3 ? "queueSecureInputBuffer" : "queueInputBuffer";
            strGetLogTag = GetLogTag();
            string = str2 + " fail, code=" + errorCode + " msg=" + e2.getMessage();
            Logger.e(strGetLogTag, string);
            return i3;
        } catch (Exception e3) {
            String str3 = z3 ? "queueSecureInputBuffer" : "queueInputBuffer";
            strGetLogTag = GetLogTag();
            StringBuilder sbS = ij6.s(str3, " fail, msg=");
            sbS.append(e3.getLocalizedMessage());
            string = sbS.toString();
            Logger.e(strGetLogTag, string);
            return i3;
        }
    }

    @NativeUsed
    public int configureAudio(String str, int i2, int i3, int i4) {
        Logger.i(GetLogTag(), "--> configureAudio start " + str + i2 + " , " + i3);
        this.mCodecCateGory = CODEC_CATEGORY_AUDIO;
        this.mMime = str;
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(str, i2, i3);
        mediaFormatCreateAudioFormat.setInteger("is-adts", i4);
        String strFindDecoderName = findDecoderName(mediaFormatCreateAudioFormat);
        if (TextUtils.isEmpty(strFindDecoderName)) {
            Logger.e(GetLogTag(), "not found codec : " + str);
            return -12;
        }
        try {
            this.mMediaCodec = MediaCodec.createByCodecName(strFindDecoderName);
        } catch (IOException unused) {
        } catch (Throwable th) {
            Logger.e(GetLogTag(), "createByCodecName fail" + th.getMessage());
        }
        MediaCodec mediaCodec = this.mMediaCodec;
        if (mediaCodec == null) {
            Logger.e(GetLogTag(), "createByCodecName fail : " + strFindDecoderName);
            return -13;
        }
        try {
            mediaCodec.configure(mediaFormatCreateAudioFormat, (Surface) null, this.mediaCrypto, 0);
            return 0;
        } catch (Exception e) {
            Logger.e(GetLogTag(), "configure fail : " + e.getMessage());
            return -14;
        }
    }

    @NativeUsed
    public int configureVideo(String str, int i2, int i3, int i4, boolean z, Object obj) {
        String strGetLogTag;
        StringBuilder sb;
        MediaCrypto mediaCrypto;
        Surface surface;
        this.mCodecCateGory = CODEC_CATEGORY_VIDEO;
        this.mMime = str;
        String strGetLogTag2 = GetLogTag();
        StringBuilder sbL = v10.l(i2, "--> configureVideo start ", str, ", ", ", ");
        dv9.r(i3, i4, ", ", ", ", sbL);
        sbL.append(z);
        sbL.append(", ");
        sbL.append(obj);
        Logger.i(strGetLogTag2, sbL.toString());
        int i5 = z ? 2 : 1;
        while (true) {
            int i6 = i5 - 1;
            if (i5 <= 0) {
                return 0;
            }
            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str, i2, i3);
            if (i4 != 0) {
                mediaFormatCreateVideoFormat.setInteger("rotation-degrees", i4);
            }
            String strFindDecoderName = findDecoderName(mediaFormatCreateVideoFormat);
            this.mDecoderName = strFindDecoderName;
            if (TextUtils.isEmpty(strFindDecoderName)) {
                Logger.e(GetLogTag(), "not found video codec : " + str);
                return -12;
            }
            if (z) {
                if (strFindDecoderName.toLowerCase().startsWith("omx.hisi")) {
                    if (Build.VERSION.SDK_INT >= 29) {
                        mediaFormatCreateVideoFormat.setInteger("vendor.hisi-ext-low-latency-video-dec.video-scene-for-low-latency-req", 1);
                        mediaFormatCreateVideoFormat.setInteger("vendor.hisi-ext-low-latency-video-dec.video-scene-for-low-latency-rdy", -1);
                    }
                } else if (Build.VERSION.SDK_INT >= 30) {
                    mediaFormatCreateVideoFormat.setInteger("low-latency", 1);
                }
            }
            try {
                this.mMediaCodec = MediaCodec.createByCodecName(strFindDecoderName);
            } catch (IOException e) {
                e = e;
                strGetLogTag = GetLogTag();
                sb = new StringBuilder("MediaCodec.createByCodecName fail (IOException):");
                sb.append(e.getMessage());
                Logger.e(strGetLogTag, sb.toString());
            } catch (IllegalArgumentException e2) {
                e = e2;
                strGetLogTag = GetLogTag();
                sb = new StringBuilder("MediaCodec.createByCodecName fail (IllegalArgumentException):");
                sb.append(e.getMessage());
                Logger.e(strGetLogTag, sb.toString());
            } catch (OutOfMemoryError e3) {
                e = e3;
                strGetLogTag = GetLogTag();
                sb = new StringBuilder("MediaCodec.createByCodecName fail (OutOfMemoryError):");
                sb.append(e.getMessage());
                Logger.e(strGetLogTag, sb.toString());
            } catch (Throwable th) {
                e = th;
                strGetLogTag = GetLogTag();
                sb = new StringBuilder("MediaCodec.createByCodecName fail");
                sb.append(e.getMessage());
                Logger.e(strGetLogTag, sb.toString());
            }
            MediaCodec mediaCodec = this.mMediaCodec;
            if (mediaCodec == null) {
                Logger.e(GetLogTag(), "createByCodecName fail : " + strFindDecoderName);
                return -13;
            }
            try {
                if (obj instanceof Surface) {
                    surface = (Surface) obj;
                    mediaCrypto = this.mediaCrypto;
                } else {
                    mediaCrypto = this.mediaCrypto;
                    surface = null;
                }
                mediaCodec.configure(mediaFormatCreateVideoFormat, surface, mediaCrypto, 0);
                return 0;
            } catch (Exception e4) {
                Logger.e(GetLogTag(), "configure fail : " + e4.getMessage());
                if (!z) {
                    return -14;
                }
                Logger.e(GetLogTag(), "try configure again with lowLatency=false");
                i5 = i6;
                z = false;
            }
        }
    }

    @NativeUsed
    public int dequeueInputBufferIndex(long j) {
        ByteBuffer inputBuffer;
        if (this.mMediaCodec == null) {
            return -1;
        }
        try {
            if (!this.mCodecSpecificDataMap.isEmpty()) {
                for (String str : this.mCodecSpecificDataMap.keySet()) {
                    int iDequeueInputBuffer = this.mMediaCodec.dequeueInputBuffer(j);
                    if (iDequeueInputBuffer < 0 || (inputBuffer = getInputBuffer(iDequeueInputBuffer)) == null) {
                        return TRY_AGAIN;
                    }
                    byte[] bArr = this.mCodecSpecificDataMap.get(str);
                    if (bArr != null) {
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length);
                        byteBufferAllocate.put(bArr);
                        byteBufferAllocate.flip();
                        inputBuffer.put(byteBufferAllocate);
                        this.mMediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, byteBufferAllocate.limit(), 0L, 2);
                    }
                }
                this.mCodecSpecificDataMap.clear();
            }
            int iDequeueInputBuffer2 = this.mMediaCodec.dequeueInputBuffer(j);
            return iDequeueInputBuffer2 >= 0 ? iDequeueInputBuffer2 : TRY_AGAIN;
        } catch (Exception e) {
            Logger.e(GetLogTag(), "dequeueInputBufferIndex fail " + e.getMessage());
            return -1;
        }
    }

    @NativeUsed
    public int dequeueOutputBufferIndex(long j) {
        MediaCodec mediaCodec = this.mMediaCodec;
        if (mediaCodec == null) {
            return -1;
        }
        try {
            int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(this.mBufferInfo, j);
            if (iDequeueOutputBuffer < 0) {
                if (iDequeueOutputBuffer == -1) {
                    return TRY_AGAIN;
                }
                if (iDequeueOutputBuffer != -2 && iDequeueOutputBuffer != -3) {
                    return -1;
                }
            }
            return iDequeueOutputBuffer;
        } catch (Exception e) {
            Logger.e(GetLogTag(), "dequeueOutputBufferIndex fail " + e.getMessage());
            return -1;
        }
    }

    @NativeUsed
    public int flush() {
        Logger.i(GetLogTag(), "--> flush start");
        MediaCodec mediaCodec = this.mMediaCodec;
        if (mediaCodec == null) {
            Logger.e(GetLogTag(), "mMediaCodec  null ");
            return -1;
        }
        try {
            mediaCodec.flush();
            return 0;
        } catch (Exception e) {
            Logger.e(GetLogTag(), "flush  fail " + e.getMessage());
            return 0;
        }
    }

    @NativeUsed
    public Object getOutBuffer(int i2) {
        if (i2 >= 0) {
            try {
                return this.mMediaCodec.getOutputBuffer(i2);
            } catch (Exception e) {
                Logger.e(GetLogTag(), "getOutBuffer fail " + e.getMessage());
            }
        }
        return null;
    }

    @NativeUsed
    public Object getOutputBufferInfo(int i2) {
        if (i2 == -2) {
            return fillFormatOutputBufferInfo();
        }
        if (i2 >= 0) {
            return fillDecodeBufferInfo(i2);
        }
        return null;
    }

    @NativeUsed
    public int queueInputBuffer(int i2, byte[] bArr, long j, boolean z) {
        return queueInputBufferInner(i2, bArr, j, z, false, null);
    }

    @NativeUsed
    public int queueSecureInputBuffer(int i2, byte[] bArr, Object obj, long j, boolean z) {
        return queueInputBufferInner(i2, bArr, j, z, true, obj);
    }

    @NativeUsed
    public int release() {
        Logger.i(GetLogTag(), "--> release ");
        MediaCodec mediaCodec = this.mMediaCodec;
        if (mediaCodec == null) {
            return -1;
        }
        mediaCodec.release();
        this.mMediaCodec = null;
        MediaCrypto mediaCrypto = this.mediaCrypto;
        if (mediaCrypto != null) {
            mediaCrypto.release();
        }
        ImageReader imageReader = this.mPlaceholderImageReader;
        if (imageReader != null) {
            imageReader.close();
            this.mPlaceholderImageReader = null;
        }
        Surface surface = this.mSurface;
        if (surface != null) {
            surface.release();
            this.mSurface = null;
        }
        SurfaceTexture surfaceTexture = this.mSurfaceTexture;
        if (surfaceTexture == null) {
            return 0;
        }
        surfaceTexture.release();
        this.mSurfaceTexture = null;
        return 0;
    }

    @NativeUsed
    public int releaseOutputBuffer(int i2, boolean z) {
        MediaCodec mediaCodec = this.mMediaCodec;
        if (mediaCodec == null) {
            return -1;
        }
        try {
            mediaCodec.releaseOutputBuffer(i2, z);
            return 0;
        } catch (Exception e) {
            Logger.e(GetLogTag(), "releaseOutputBuffer fail index=" + i2 + " render=" + z + " " + e.getMessage());
            return -1;
        }
    }

    @NativeUsed
    public void setCodecSpecificData(Object obj) {
        Logger.d(GetLogTag(), "--> setCodecSpecificData datas " + obj);
        this.mCodecSpecificDataMap.clear();
        if (obj == null) {
            return;
        }
        this.mCodecSpecificDataMap.putAll((LinkedHashMap) obj);
    }

    @NativeUsed
    public boolean setDrmInfo(String str, byte[] bArr) {
        Logger.d(GetLogTag(), "--> setDrmInfo uuid " + str);
        try {
            this.mediaCrypto = new MediaCrypto(UUID.fromString(str), bArr);
            return true;
        } catch (Exception e) {
            Logger.e(GetLogTag(), "createMediaCrypto failed: " + e.getMessage());
            return false;
        }
    }

    @NativeUsed
    public void setForceInsecureDecoder(boolean z) {
        Logger.d(GetLogTag(), "--> setForceInsecureDecoder  " + z);
        this.forceInsecureDecoder = z;
    }

    public int setOutputSurface(Object obj) {
        String strGetLogTag;
        String strConcat;
        Surface placeholderSurface;
        if (this.mMediaCodec == null || !this.started) {
            return -1;
        }
        if (!(obj instanceof Surface)) {
            if (obj == null) {
                Logger.d(GetLogTag(), "setOutputSurface with a placeholder");
                placeholderSurface = getPlaceholderSurface();
            } else {
                strGetLogTag = GetLogTag();
                strConcat = "setOutputSurface called with an invalid object type: ".concat(obj.getClass().getName());
            }
            Logger.e(strGetLogTag, strConcat);
            return -1;
        }
        Logger.d(GetLogTag(), "setOutputSurface from user");
        placeholderSurface = (Surface) obj;
        if (placeholderSurface == null) {
            Logger.w(GetLogTag(), "Target surface is null, cannot set it to MediaCodec.");
            return 0;
        }
        try {
            this.mMediaCodec.setOutputSurface(placeholderSurface);
            return 0;
        } catch (Exception e) {
            strGetLogTag = GetLogTag();
            strConcat = "setOutputSurface failed: " + e.getMessage();
        }
    }

    @NativeUsed
    public int start() {
        Logger.i(GetLogTag(), "--> start ");
        MediaCodec mediaCodec = this.mMediaCodec;
        if (mediaCodec == null) {
            Logger.e(GetLogTag(), "mMediaCodec  null ");
            return -1;
        }
        try {
            mediaCodec.start();
            this.started = true;
            this.mBufferInfo = new MediaCodec.BufferInfo();
            return 0;
        } catch (Exception e) {
            Logger.e(GetLogTag(), this.mMediaCodec.getName() + " start fail : " + e.getMessage());
            return -1;
        }
    }

    public int stop() {
        Logger.i(GetLogTag(), "--> stop start");
        MediaCodec mediaCodec = this.mMediaCodec;
        if (mediaCodec == null) {
            return -1;
        }
        if (!this.started) {
            return 0;
        }
        try {
            mediaCodec.stop();
            return 0;
        } catch (Exception e) {
            Logger.e(GetLogTag(), "stop fail " + e.getMessage());
            return -1;
        }
    }

    @NativeUsed
    public Object getDecoderName() {
        return this.mDecoderName;
    }
}
