package defpackage;

import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.OsConstants;
import android.util.Log;
import com.facebook.imageutils.TiffUtil;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.EventTypeExtended;
import j$.util.DesugarTimeZone;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class je3 {
    public static final String[] D;
    public static final int[] E;
    public static final byte[] F;
    public static final ge3 G;
    public static final ge3[][] H;
    public static final ge3[] I;
    public static final HashMap[] J;
    public static final HashMap[] K;
    public static final HashSet L;
    public static final HashMap M;
    public static final Charset N;
    public static final byte[] O;
    public static final byte[] P;
    public final FileDescriptor a;
    public final AssetManager.AssetInputStream b;
    public int c;
    public final HashMap[] d;
    public final HashSet e;
    public ByteOrder f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3404h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3405i;
    public int j;
    public int k;
    public static final boolean l = Log.isLoggable("ExifInterface", 3);
    public static final List m = Arrays.asList(1, 6, 3, 8);
    public static final List n = Arrays.asList(2, 7, 4, 5);
    public static final int[] o = {8, 8, 8};
    public static final int[] p = {8};
    public static final byte[] q = {-1, -40, -1};
    public static final byte[] r = {102, 116, 121, 112};
    public static final byte[] s = {109, 105, 102, 49};
    public static final byte[] t = {104, 101, 105, 99};
    public static final byte[] u = {79, 76, 89, 77, 80, 0};
    public static final byte[] v = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    public static final byte[] w = {-119, 80, 78, 71, 13, 10, 26, 10};
    public static final byte[] x = {101, 88, 73, 102};
    public static final byte[] y = {73, 72, 68, 82};
    public static final byte[] z = {73, 69, 78, 68};
    public static final byte[] A = {82, 73, 70, 70};
    public static final byte[] B = {87, 69, 66, 80};
    public static final byte[] C = {69, 88, 73, 70};

    static {
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        D = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        E = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        F = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        ge3[] ge3VarArr = {new ge3("NewSubfileType", 254, 4), new ge3("SubfileType", 255, 4), new ge3("ImageWidth", 256, 3, 4), new ge3("ImageLength", 257, 3, 4), new ge3("BitsPerSample", 258, 3), new ge3("Compression", 259, 3), new ge3("PhotometricInterpretation", 262, 3), new ge3("ImageDescription", 270, 2), new ge3("Make", 271, 2), new ge3("Model", 272, 2), new ge3("StripOffsets", 273, 3, 4), new ge3("Orientation", TiffUtil.TIFF_TAG_ORIENTATION, 3), new ge3("SamplesPerPixel", 277, 3), new ge3("RowsPerStrip", 278, 3, 4), new ge3("StripByteCounts", 279, 3, 4), new ge3("XResolution", 282, 5), new ge3("YResolution", 283, 5), new ge3("PlanarConfiguration", 284, 3), new ge3("ResolutionUnit", 296, 3), new ge3("TransferFunction", Sdk.SDKError.Reason.MRAID_ERROR_VALUE, 3), new ge3("Software", Sdk.SDKError.Reason.MRAID_BRIDGE_ERROR_VALUE, 2), new ge3("DateTime", 306, 2), new ge3("Artist", Sdk.SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE, 2), new ge3("WhitePoint", Sdk.SDKError.Reason.AD_CLOSED_MISSING_HEARTBEAT_VALUE, 5), new ge3("PrimaryChromaticities", Sdk.SDKError.Reason.SILENT_MODE_MONITOR_ERROR_VALUE, 5), new ge3("SubIFDPointer", 330, 4), new ge3("JPEGInterchangeFormat", EventTypeExtended.EVENT_TYPE_EXTENDED_TOKEN_GENERATED_VALUE, 4), new ge3("JPEGInterchangeFormatLength", EventTypeExtended.EVENT_TYPE_EXTENDED_IMPRESSION_OPPORTUNITY_VALUE, 4), new ge3("YCbCrCoefficients", 529, 5), new ge3("YCbCrSubSampling", 530, 3), new ge3("YCbCrPositioning", 531, 3), new ge3("ReferenceBlackWhite", 532, 5), new ge3("Copyright", 33432, 2), new ge3("ExifIFDPointer", 34665, 4), new ge3("GPSInfoIFDPointer", 34853, 4), new ge3("SensorTopBorder", 4, 4), new ge3("SensorLeftBorder", 5, 4), new ge3("SensorBottomBorder", 6, 4), new ge3("SensorRightBorder", 7, 4), new ge3("ISO", 23, 3), new ge3("JpgFromRaw", 46, 7), new ge3("Xmp", Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE, 1)};
        ge3[] ge3VarArr2 = {new ge3("ExposureTime", 33434, 5), new ge3("FNumber", 33437, 5), new ge3("ExposureProgram", 34850, 3), new ge3("SpectralSensitivity", 34852, 2), new ge3("PhotographicSensitivity", 34855, 3), new ge3("OECF", 34856, 7), new ge3("SensitivityType", 34864, 3), new ge3("StandardOutputSensitivity", 34865, 4), new ge3("RecommendedExposureIndex", 34866, 4), new ge3("ISOSpeed", 34867, 4), new ge3("ISOSpeedLatitudeyyy", 34868, 4), new ge3("ISOSpeedLatitudezzz", 34869, 4), new ge3("ExifVersion", 36864, 2), new ge3("DateTimeOriginal", 36867, 2), new ge3("DateTimeDigitized", 36868, 2), new ge3("OffsetTime", 36880, 2), new ge3("OffsetTimeOriginal", 36881, 2), new ge3("OffsetTimeDigitized", 36882, 2), new ge3("ComponentsConfiguration", 37121, 7), new ge3("CompressedBitsPerPixel", 37122, 5), new ge3("ShutterSpeedValue", 37377, 10), new ge3("ApertureValue", 37378, 5), new ge3("BrightnessValue", 37379, 10), new ge3("ExposureBiasValue", 37380, 10), new ge3("MaxApertureValue", 37381, 5), new ge3("SubjectDistance", 37382, 5), new ge3("MeteringMode", 37383, 3), new ge3("LightSource", 37384, 3), new ge3("Flash", 37385, 3), new ge3("FocalLength", 37386, 5), new ge3("SubjectArea", 37396, 3), new ge3("MakerNote", 37500, 7), new ge3("UserComment", 37510, 7), new ge3("SubSecTime", 37520, 2), new ge3("SubSecTimeOriginal", 37521, 2), new ge3("SubSecTimeDigitized", 37522, 2), new ge3("FlashpixVersion", 40960, 7), new ge3("ColorSpace", 40961, 3), new ge3("PixelXDimension", 40962, 3, 4), new ge3("PixelYDimension", 40963, 3, 4), new ge3("RelatedSoundFile", 40964, 2), new ge3("InteroperabilityIFDPointer", 40965, 4), new ge3("FlashEnergy", 41483, 5), new ge3("SpatialFrequencyResponse", 41484, 7), new ge3("FocalPlaneXResolution", 41486, 5), new ge3("FocalPlaneYResolution", 41487, 5), new ge3("FocalPlaneResolutionUnit", 41488, 3), new ge3("SubjectLocation", 41492, 3), new ge3("ExposureIndex", 41493, 5), new ge3("SensingMethod", 41495, 3), new ge3("FileSource", 41728, 7), new ge3("SceneType", 41729, 7), new ge3("CFAPattern", 41730, 7), new ge3("CustomRendered", 41985, 3), new ge3("ExposureMode", 41986, 3), new ge3("WhiteBalance", 41987, 3), new ge3("DigitalZoomRatio", 41988, 5), new ge3("FocalLengthIn35mmFilm", 41989, 3), new ge3("SceneCaptureType", 41990, 3), new ge3("GainControl", 41991, 3), new ge3("Contrast", 41992, 3), new ge3("Saturation", 41993, 3), new ge3("Sharpness", 41994, 3), new ge3("DeviceSettingDescription", 41995, 7), new ge3("SubjectDistanceRange", 41996, 3), new ge3("ImageUniqueID", 42016, 2), new ge3("CameraOwnerName", 42032, 2), new ge3("BodySerialNumber", 42033, 2), new ge3("LensSpecification", 42034, 5), new ge3("LensMake", 42035, 2), new ge3("LensModel", 42036, 2), new ge3("Gamma", 42240, 5), new ge3("DNGVersion", 50706, 1), new ge3("DefaultCropSize", 50720, 3, 4)};
        ge3[] ge3VarArr3 = {new ge3("GPSVersionID", 0, 1), new ge3("GPSLatitudeRef", 1, 2), new ge3("GPSLatitude", 2, 5, 10), new ge3("GPSLongitudeRef", 3, 2), new ge3("GPSLongitude", 4, 5, 10), new ge3("GPSAltitudeRef", 5, 1), new ge3("GPSAltitude", 6, 5), new ge3("GPSTimeStamp", 7, 5), new ge3("GPSSatellites", 8, 2), new ge3("GPSStatus", 9, 2), new ge3("GPSMeasureMode", 10, 2), new ge3("GPSDOP", 11, 5), new ge3("GPSSpeedRef", 12, 2), new ge3("GPSSpeed", 13, 5), new ge3("GPSTrackRef", 14, 2), new ge3("GPSTrack", 15, 5), new ge3("GPSImgDirectionRef", 16, 2), new ge3("GPSImgDirection", 17, 5), new ge3("GPSMapDatum", 18, 2), new ge3("GPSDestLatitudeRef", 19, 2), new ge3("GPSDestLatitude", 20, 5), new ge3("GPSDestLongitudeRef", 21, 2), new ge3("GPSDestLongitude", 22, 5), new ge3("GPSDestBearingRef", 23, 2), new ge3("GPSDestBearing", 24, 5), new ge3("GPSDestDistanceRef", 25, 2), new ge3("GPSDestDistance", 26, 5), new ge3("GPSProcessingMethod", 27, 7), new ge3("GPSAreaInformation", 28, 7), new ge3("GPSDateStamp", 29, 2), new ge3("GPSDifferential", 30, 3), new ge3("GPSHPositioningError", 31, 5)};
        ge3[] ge3VarArr4 = {new ge3("InteroperabilityIndex", 1, 2)};
        ge3[] ge3VarArr5 = {new ge3("NewSubfileType", 254, 4), new ge3("SubfileType", 255, 4), new ge3("ThumbnailImageWidth", 256, 3, 4), new ge3("ThumbnailImageLength", 257, 3, 4), new ge3("BitsPerSample", 258, 3), new ge3("Compression", 259, 3), new ge3("PhotometricInterpretation", 262, 3), new ge3("ImageDescription", 270, 2), new ge3("Make", 271, 2), new ge3("Model", 272, 2), new ge3("StripOffsets", 273, 3, 4), new ge3("ThumbnailOrientation", TiffUtil.TIFF_TAG_ORIENTATION, 3), new ge3("SamplesPerPixel", 277, 3), new ge3("RowsPerStrip", 278, 3, 4), new ge3("StripByteCounts", 279, 3, 4), new ge3("XResolution", 282, 5), new ge3("YResolution", 283, 5), new ge3("PlanarConfiguration", 284, 3), new ge3("ResolutionUnit", 296, 3), new ge3("TransferFunction", Sdk.SDKError.Reason.MRAID_ERROR_VALUE, 3), new ge3("Software", Sdk.SDKError.Reason.MRAID_BRIDGE_ERROR_VALUE, 2), new ge3("DateTime", 306, 2), new ge3("Artist", Sdk.SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE, 2), new ge3("WhitePoint", Sdk.SDKError.Reason.AD_CLOSED_MISSING_HEARTBEAT_VALUE, 5), new ge3("PrimaryChromaticities", Sdk.SDKError.Reason.SILENT_MODE_MONITOR_ERROR_VALUE, 5), new ge3("SubIFDPointer", 330, 4), new ge3("JPEGInterchangeFormat", EventTypeExtended.EVENT_TYPE_EXTENDED_TOKEN_GENERATED_VALUE, 4), new ge3("JPEGInterchangeFormatLength", EventTypeExtended.EVENT_TYPE_EXTENDED_IMPRESSION_OPPORTUNITY_VALUE, 4), new ge3("YCbCrCoefficients", 529, 5), new ge3("YCbCrSubSampling", 530, 3), new ge3("YCbCrPositioning", 531, 3), new ge3("ReferenceBlackWhite", 532, 5), new ge3("Copyright", 33432, 2), new ge3("ExifIFDPointer", 34665, 4), new ge3("GPSInfoIFDPointer", 34853, 4), new ge3("DNGVersion", 50706, 1), new ge3("DefaultCropSize", 50720, 3, 4)};
        G = new ge3("StripOffsets", 273, 3);
        H = new ge3[][]{ge3VarArr, ge3VarArr2, ge3VarArr3, ge3VarArr4, ge3VarArr5, ge3VarArr, new ge3[]{new ge3("ThumbnailImage", 256, 7), new ge3("CameraSettingsIFDPointer", 8224, 4), new ge3("ImageProcessingIFDPointer", 8256, 4)}, new ge3[]{new ge3("PreviewImageStart", 257, 4), new ge3("PreviewImageLength", 258, 4)}, new ge3[]{new ge3("AspectFrame", 4371, 3)}, new ge3[]{new ge3("ColorSpace", 55, 3)}};
        I = new ge3[]{new ge3("SubIFDPointer", 330, 4), new ge3("ExifIFDPointer", 34665, 4), new ge3("GPSInfoIFDPointer", 34853, 4), new ge3("InteroperabilityIFDPointer", 40965, 4), new ge3("CameraSettingsIFDPointer", 8224, 1), new ge3("ImageProcessingIFDPointer", 8256, 1)};
        J = new HashMap[10];
        K = new HashMap[10];
        L = new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        M = new HashMap();
        Charset charsetForName = Charset.forName(C.ASCII_NAME);
        N = charsetForName;
        O = "Exif\u0000\u0000".getBytes(charsetForName);
        P = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        int i2 = 0;
        while (true) {
            ge3[][] ge3VarArr6 = H;
            if (i2 >= ge3VarArr6.length) {
                HashMap map = M;
                ge3[] ge3VarArr7 = I;
                map.put(Integer.valueOf(ge3VarArr7[0].a), 5);
                map.put(Integer.valueOf(ge3VarArr7[1].a), 1);
                map.put(Integer.valueOf(ge3VarArr7[2].a), 2);
                map.put(Integer.valueOf(ge3VarArr7[3].a), 3);
                map.put(Integer.valueOf(ge3VarArr7[4].a), 7);
                map.put(Integer.valueOf(ge3VarArr7[5].a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            J[i2] = new HashMap();
            K[i2] = new HashMap();
            for (ge3 ge3Var : ge3VarArr6[i2]) {
                J[i2].put(Integer.valueOf(ge3Var.a), ge3Var);
                K[i2].put(ge3Var.b, ge3Var);
            }
            i2++;
        }
    }

    public je3(InputStream inputStream) throws Throwable {
        ge3[][] ge3VarArr = H;
        this.d = new HashMap[ge3VarArr.length];
        this.e = new HashSet(ge3VarArr.length);
        this.f = ByteOrder.BIG_ENDIAN;
        if (inputStream instanceof AssetManager.AssetInputStream) {
            this.b = (AssetManager.AssetInputStream) inputStream;
            this.a = null;
        } else if (inputStream instanceof FileInputStream) {
            FileInputStream fileInputStream = (FileInputStream) inputStream;
            try {
                le3.c(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                this.b = null;
                this.a = fileInputStream.getFD();
            } catch (Exception unused) {
                this.b = null;
                this.a = null;
            }
        } else {
            this.b = null;
            this.a = null;
        }
        boolean z2 = l;
        for (int i2 = 0; i2 < ge3VarArr.length; i2++) {
            try {
                this.d[i2] = new HashMap();
            } catch (IOException | UnsupportedOperationException unused2) {
                a();
                if (!z2) {
                    return;
                }
            } catch (Throwable th) {
                a();
                if (z2) {
                    q();
                }
                throw th;
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
        int iG = g(bufferedInputStream);
        this.c = iG;
        if (iG == 4 || iG == 9 || iG == 13 || iG == 14) {
            ee3 ee3Var = new ee3(bufferedInputStream);
            int i3 = this.c;
            if (i3 == 4) {
                f(ee3Var, 0, 0);
            } else if (i3 == 13) {
                i(ee3Var);
            } else if (i3 == 9) {
                j(ee3Var);
            } else if (i3 == 14) {
                m(ee3Var);
            }
        } else {
            ie3 ie3Var = new ie3(bufferedInputStream);
            int i4 = this.c;
            if (i4 == 12) {
                e(ie3Var);
            } else if (i4 == 7) {
                h(ie3Var);
            } else if (i4 == 10) {
                l(ie3Var);
            } else {
                k(ie3Var);
            }
            ie3Var.h(this.f3404h);
            v(ie3Var);
        }
        a();
        if (!z2) {
            return;
        }
        q();
    }

    public static ByteOrder r(ee3 ee3Var) throws IOException {
        short s2 = ee3Var.readShort();
        if (s2 == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s2 == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        ed6.e(Integer.toHexString(s2), "Invalid byte order: ");
        return null;
    }

    public final void a() {
        String strB = b("DateTimeOriginal");
        HashMap[] mapArr = this.d;
        if (strB != null && b("DateTime") == null) {
            HashMap map = mapArr[0];
            byte[] bytes = strB.concat("\u0000").getBytes(N);
            map.put("DateTime", new fe3(2, bytes.length, bytes));
        }
        if (b("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", fe3.a(0L, this.f));
        }
        if (b("ImageLength") == null) {
            mapArr[0].put("ImageLength", fe3.a(0L, this.f));
        }
        if (b("Orientation") == null) {
            mapArr[0].put("Orientation", fe3.a(0L, this.f));
        }
        if (b("LightSource") == null) {
            mapArr[1].put("LightSource", fe3.a(0L, this.f));
        }
    }

    public final String b(String str) {
        fe3 fe3VarD = d(str);
        if (fe3VarD != null) {
            if (!L.contains(str)) {
                return fe3VarD.f(this.f);
            }
            if (str.equals("GPSTimeStamp")) {
                int i2 = fe3VarD.a;
                if (i2 == 5 || i2 == 10) {
                    he3[] he3VarArr = (he3[]) fe3VarD.g(this.f);
                    if (he3VarArr == null || he3VarArr.length != 3) {
                        Arrays.toString(he3VarArr);
                        return null;
                    }
                    he3 he3Var = he3VarArr[0];
                    Integer numValueOf = Integer.valueOf((int) (he3Var.a / he3Var.b));
                    he3 he3Var2 = he3VarArr[1];
                    Integer numValueOf2 = Integer.valueOf((int) (he3Var2.a / he3Var2.b));
                    he3 he3Var3 = he3VarArr[2];
                    return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (he3Var3.a / he3Var3.b)));
                }
            } else {
                try {
                    return Double.toString(fe3VarD.d(this.f));
                } catch (NumberFormatException unused) {
                }
            }
        }
        return null;
    }

    public final int c() {
        fe3 fe3VarD = d("Orientation");
        if (fe3VarD == null) {
            return 1;
        }
        try {
            return fe3VarD.e(this.f);
        } catch (NumberFormatException unused) {
            return 1;
        }
    }

    public final fe3 d(String str) {
        if ("ISOSpeedRatings".equals(str)) {
            str = "PhotographicSensitivity";
        }
        for (int i2 = 0; i2 < H.length; i2++) {
            fe3 fe3Var = (fe3) this.d[i2].get(str);
            if (fe3Var != null) {
                return fe3Var;
            }
        }
        return null;
    }

    public final void e(ie3 ie3Var) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i2;
        if (Build.VERSION.SDK_INT < 28) {
            zg0.v("Reading EXIF from HEIF files is supported from SDK 28 and above");
            return;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                me3.a(mediaMetadataRetriever, new de3(ie3Var));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                HashMap[] mapArr = this.d;
                if (strExtractMetadata != null) {
                    mapArr[0].put("ImageWidth", fe3.c(Integer.parseInt(strExtractMetadata), this.f));
                }
                if (strExtractMetadata2 != null) {
                    mapArr[0].put("ImageLength", fe3.c(Integer.parseInt(strExtractMetadata2), this.f));
                }
                if (strExtractMetadata3 != null) {
                    int i3 = Integer.parseInt(strExtractMetadata3);
                    if (i3 == 90) {
                        i2 = 6;
                    } else if (i3 != 180) {
                        i2 = i3 != 270 ? 1 : 8;
                    } else {
                        i2 = 3;
                    }
                    mapArr[0].put("Orientation", fe3.c(i2, this.f));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i4 = Integer.parseInt(strExtractMetadata4);
                    int i5 = Integer.parseInt(strExtractMetadata5);
                    if (i5 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    ie3Var.h(i4);
                    byte[] bArr = new byte[6];
                    if (ie3Var.read(bArr) != 6) {
                        throw new IOException("Can't read identifier");
                    }
                    int i6 = i4 + 6;
                    int i7 = i5 - 6;
                    if (!Arrays.equals(bArr, O)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i7];
                    if (ie3Var.read(bArr2) != i7) {
                        throw new IOException("Can't read exif");
                    }
                    this.f3404h = i6;
                    s(0, bArr2);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0106 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x0146 A[EDGE_INSN: B:104:0x0146->B:80:0x0146 BREAK  A[LOOP:2: B:69:0x00f9->B:74:0x0103], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x006b A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:36:0x0072  */
    /* JADX WARN: Code duplicated, block: B:37:0x0075  */
    /* JADX WARN: Code duplicated, block: B:40:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x008c  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:74:0x0103 A[LOOP:2: B:69:0x00f9->B:74:0x0103, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x0115 A[EDGE_INSN: B:77:0x0115->B:80:0x0146 BREAK  A[LOOP:2: B:69:0x00f9->B:74:0x0103]] */
    /* JADX WARN: Code duplicated, block: B:82:0x014a A[LOOP:0: B:10:0x0024->B:82:0x014a, LOOP_END] */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1091)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public final void f(defpackage.ee3 r23, int r24, int r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.je3.f(ee3, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0137 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:107:0x013a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0141  */
    /* JADX WARN: Code duplicated, block: B:115:0x014e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0155 A[LOOP:3: B:113:0x0149->B:118:0x0155, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:122:0x015f  */
    /* JADX WARN: Code duplicated, block: B:125:0x0169 A[LOOP:4: B:120:0x015a->B:125:0x0169, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:128:0x016f A[LOOP:2: B:108:0x013c->B:128:0x016f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:145:0x0106 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x0172 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x0147 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x0158 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x0168 A[EDGE_INSN: B:160:0x0168->B:124:0x0168 BREAK  A[LOOP:3: B:113:0x0149->B:118:0x0155], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x016c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x0168 A[EDGE_INSN: B:162:0x0168->B:124:0x0168 BREAK  A[LOOP:3: B:113:0x0149->B:118:0x0155], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:85:0x0104 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:92:0x011c  */
    public final int g(BufferedInputStream bufferedInputStream) throws Throwable {
        int i2;
        ee3 ee3Var;
        ee3 ee3Var2;
        int i3;
        int i4;
        int i5;
        byte[] bArr;
        int i6;
        byte[] bArr2;
        int i7;
        byte[] bArr3;
        ee3 ee3Var3;
        short s2;
        long j;
        bufferedInputStream.mark(5000);
        byte[] bArr4 = new byte[5000];
        bufferedInputStream.read(bArr4);
        bufferedInputStream.reset();
        int i8 = 0;
        while (true) {
            byte[] bArr5 = q;
            if (i8 >= bArr5.length) {
                return 4;
            }
            if (bArr4[i8] != bArr5[i8]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                int i9 = 0;
                while (true) {
                    if (i9 >= bytes.length) {
                        return 9;
                    }
                    if (bArr4[i9] != bytes[i9]) {
                        ee3 ee3Var4 = null;
                        try {
                            try {
                                try {
                                    ee3Var = new ee3(bArr4);
                                    try {
                                        try {
                                            long j2 = ee3Var.readInt();
                                            byte[] bArr6 = new byte[4];
                                            ee3Var.read(bArr6);
                                            if (Arrays.equals(bArr6, r)) {
                                                if (j2 == 1) {
                                                    j2 = ee3Var.readLong();
                                                    j = 16;
                                                    if (j2 < 16) {
                                                    }
                                                } else {
                                                    j = 8;
                                                }
                                                if (j2 > DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
                                                    j2 = 5000;
                                                }
                                                long j3 = j2 - j;
                                                if (j3 >= 8) {
                                                    byte[] bArr7 = new byte[4];
                                                    long j4 = 0;
                                                    boolean z2 = false;
                                                    boolean z3 = false;
                                                    while (true) {
                                                        if (j4 >= j3 / 4) {
                                                            i2 = 0;
                                                            break;
                                                        }
                                                        i2 = 0;
                                                        try {
                                                            if (ee3Var.read(bArr7) != 4) {
                                                                break;
                                                            }
                                                            if (j4 != 1) {
                                                                if (Arrays.equals(bArr7, s)) {
                                                                    z2 = true;
                                                                } else if (Arrays.equals(bArr7, t)) {
                                                                    z3 = true;
                                                                }
                                                                if (z2 && z3) {
                                                                    ee3Var.close();
                                                                    return 12;
                                                                }
                                                            }
                                                            j4++;
                                                        } catch (Exception unused) {
                                                            if (ee3Var != null) {
                                                                break;
                                                            }
                                                            ee3Var2 = new ee3(bArr4);
                                                            ByteOrder byteOrderR = r(ee3Var2);
                                                            this.f = byteOrderR;
                                                            ee3Var2.b = byteOrderR;
                                                            s2 = ee3Var2.readShort();
                                                            if (s2 != 20306) {
                                                                i3 = 1;
                                                            } else {
                                                                i3 = 1;
                                                            }
                                                            ee3Var2.close();
                                                            if (i3 != 0) {
                                                                return 7;
                                                            }
                                                            try {
                                                                ee3Var3 = new ee3(bArr4);
                                                                try {
                                                                    ByteOrder byteOrderR2 = r(ee3Var3);
                                                                    this.f = byteOrderR2;
                                                                    ee3Var3.b = byteOrderR2;
                                                                    i4 = ee3Var3.readShort() != 85 ? i2 : 1;
                                                                    ee3Var3.close();
                                                                } catch (Exception unused2) {
                                                                    ee3Var4 = ee3Var3;
                                                                    if (ee3Var4 != null) {
                                                                        ee3Var4.close();
                                                                    }
                                                                    i4 = i2;
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    ee3Var4 = ee3Var3;
                                                                    if (ee3Var4 != null) {
                                                                        ee3Var4.close();
                                                                    }
                                                                    throw th;
                                                                }
                                                            } catch (Exception unused3) {
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                            }
                                                            if (i4 != 0) {
                                                                return 10;
                                                            }
                                                            i5 = i2;
                                                            while (true) {
                                                                bArr = w;
                                                                if (i5 >= bArr.length) {
                                                                    return 13;
                                                                }
                                                                if (bArr4[i5] != bArr[i5]) {
                                                                    i6 = i2;
                                                                    while (true) {
                                                                        bArr2 = A;
                                                                        if (i6 >= bArr2.length) {
                                                                            i7 = i2;
                                                                            while (true) {
                                                                                bArr3 = B;
                                                                                if (i7 >= bArr3.length) {
                                                                                    return 14;
                                                                                }
                                                                                if (bArr4[bArr2.length + i7 + 4] != bArr3[i7]) {
                                                                                    break;
                                                                                }
                                                                                i7++;
                                                                            }
                                                                        } else {
                                                                            if (bArr4[i6] != bArr2[i6]) {
                                                                                break;
                                                                            }
                                                                            i6++;
                                                                        }
                                                                    }
                                                                    return i2;
                                                                }
                                                                i5++;
                                                            }
                                                        }
                                                    }
                                                    ee3Var.close();
                                                    ee3Var2 = new ee3(bArr4);
                                                    ByteOrder byteOrderR3 = r(ee3Var2);
                                                    this.f = byteOrderR3;
                                                    ee3Var2.b = byteOrderR3;
                                                    s2 = ee3Var2.readShort();
                                                    if (s2 != 20306 || s2 == 21330) {
                                                        i3 = 1;
                                                    } else {
                                                        i3 = i2;
                                                    }
                                                    ee3Var2.close();
                                                    if (i3 != 0) {
                                                        return 7;
                                                    }
                                                    ee3Var3 = new ee3(bArr4);
                                                    ByteOrder byteOrderR4 = r(ee3Var3);
                                                    this.f = byteOrderR4;
                                                    ee3Var3.b = byteOrderR4;
                                                    if (ee3Var3.readShort() != 85) {
                                                    }
                                                    ee3Var3.close();
                                                    if (i4 != 0) {
                                                        return 10;
                                                    }
                                                    i5 = i2;
                                                    while (true) {
                                                        bArr = w;
                                                        if (i5 >= bArr.length) {
                                                            return 13;
                                                        }
                                                        if (bArr4[i5] != bArr[i5]) {
                                                            i6 = i2;
                                                            while (true) {
                                                                bArr2 = A;
                                                                if (i6 >= bArr2.length) {
                                                                    i7 = i2;
                                                                    while (true) {
                                                                        bArr3 = B;
                                                                        if (i7 >= bArr3.length) {
                                                                            return 14;
                                                                        }
                                                                        if (bArr4[bArr2.length + i7 + 4] != bArr3[i7]) {
                                                                            break;
                                                                            break;
                                                                        }
                                                                        i7++;
                                                                    }
                                                                } else {
                                                                    if (bArr4[i6] != bArr2[i6]) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    i6++;
                                                                }
                                                            }
                                                            return i2;
                                                        }
                                                        i5++;
                                                    }
                                                }
                                            }
                                            ee3Var.close();
                                            i2 = 0;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            ee3Var4 = ee3Var;
                                            if (ee3Var4 != null) {
                                                ee3Var4.close();
                                            }
                                            throw th;
                                        }
                                    } catch (Exception unused4) {
                                        i2 = 0;
                                    }
                                } catch (Exception unused5) {
                                    i2 = 0;
                                    ee3Var = null;
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                                ByteOrder byteOrderR5 = r(ee3Var2);
                                this.f = byteOrderR5;
                                ee3Var2.b = byteOrderR5;
                                s2 = ee3Var2.readShort();
                                if (s2 != 20306) {
                                    i3 = 1;
                                } else {
                                    i3 = 1;
                                }
                                ee3Var2.close();
                            } catch (Exception unused6) {
                                if (ee3Var2 != null) {
                                    ee3Var2.close();
                                }
                                i3 = i2;
                            } catch (Throwable th5) {
                                th = th5;
                                ee3Var4 = ee3Var2;
                                if (ee3Var4 != null) {
                                    ee3Var4.close();
                                }
                                throw th;
                            }
                            ee3Var2 = new ee3(bArr4);
                        } catch (Exception unused7) {
                            ee3Var2 = null;
                        } catch (Throwable th6) {
                            th = th6;
                        }
                        if (i3 != 0) {
                            return 7;
                        }
                        ee3Var3 = new ee3(bArr4);
                        ByteOrder byteOrderR6 = r(ee3Var3);
                        this.f = byteOrderR6;
                        ee3Var3.b = byteOrderR6;
                        if (ee3Var3.readShort() != 85) {
                        }
                        ee3Var3.close();
                        if (i4 != 0) {
                            return 10;
                        }
                        i5 = i2;
                        while (true) {
                            bArr = w;
                            if (i5 >= bArr.length) {
                                return 13;
                            }
                            if (bArr4[i5] != bArr[i5]) {
                                i6 = i2;
                                while (true) {
                                    bArr2 = A;
                                    if (i6 >= bArr2.length) {
                                        i7 = i2;
                                        while (true) {
                                            bArr3 = B;
                                            if (i7 >= bArr3.length) {
                                                return 14;
                                            }
                                            if (bArr4[bArr2.length + i7 + 4] != bArr3[i7]) {
                                                break;
                                                break;
                                            }
                                            i7++;
                                        }
                                    } else {
                                        if (bArr4[i6] != bArr2[i6]) {
                                            break;
                                            break;
                                        }
                                        i6++;
                                    }
                                }
                                return i2;
                            }
                            i5++;
                        }
                    } else {
                        i9++;
                    }
                }
            } else {
                i8++;
            }
        }
    }

    public final void h(ie3 ie3Var) throws Throwable {
        int i2;
        int i3;
        k(ie3Var);
        HashMap[] mapArr = this.d;
        fe3 fe3Var = (fe3) mapArr[1].get("MakerNote");
        if (fe3Var != null) {
            ie3 ie3Var2 = new ie3(fe3Var.d);
            ie3Var2.b = this.f;
            byte[] bArr = u;
            byte[] bArr2 = new byte[bArr.length];
            ie3Var2.readFully(bArr2);
            ie3Var2.h(0L);
            byte[] bArr3 = v;
            byte[] bArr4 = new byte[bArr3.length];
            ie3Var2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                ie3Var2.h(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                ie3Var2.h(12L);
            }
            t(ie3Var2, 6);
            fe3 fe3Var2 = (fe3) mapArr[7].get("PreviewImageStart");
            fe3 fe3Var3 = (fe3) mapArr[7].get("PreviewImageLength");
            if (fe3Var2 != null && fe3Var3 != null) {
                mapArr[5].put("JPEGInterchangeFormat", fe3Var2);
                mapArr[5].put("JPEGInterchangeFormatLength", fe3Var3);
            }
            fe3 fe3Var4 = (fe3) mapArr[8].get("AspectFrame");
            if (fe3Var4 != null) {
                int[] iArr = (int[]) fe3Var4.g(this.f);
                if (iArr == null || iArr.length != 4) {
                    Arrays.toString(iArr);
                    return;
                }
                int i4 = iArr[2];
                int i5 = iArr[0];
                if (i4 <= i5 || (i2 = iArr[3]) <= (i3 = iArr[1])) {
                    return;
                }
                int i6 = (i4 - i5) + 1;
                int i7 = (i2 - i3) + 1;
                if (i6 < i7) {
                    int i8 = i6 + i7;
                    i7 = i8 - i7;
                    i6 = i8 - i7;
                }
                fe3 fe3VarC = fe3.c(i6, this.f);
                fe3 fe3VarC2 = fe3.c(i7, this.f);
                mapArr[0].put("ImageWidth", fe3VarC);
                mapArr[0].put("ImageLength", fe3VarC2);
            }
        }
    }

    public final void i(ee3 ee3Var) throws Throwable {
        if (l) {
            Objects.toString(ee3Var);
        }
        ee3Var.b = ByteOrder.BIG_ENDIAN;
        byte[] bArr = w;
        ee3Var.a(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i2 = ee3Var.readInt();
                byte[] bArr2 = new byte[4];
                if (ee3Var.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
                int i3 = length + 8;
                if (i3 == 16 && !Arrays.equals(bArr2, y)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, z)) {
                    return;
                }
                if (Arrays.equals(bArr2, x)) {
                    byte[] bArr3 = new byte[i2];
                    if (ee3Var.read(bArr3) != i2) {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + l55.p(bArr2));
                    }
                    int i4 = ee3Var.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i4) {
                        this.f3404h = i3;
                        s(0, bArr3);
                        y();
                        v(new ee3(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i4 + ", calculated CRC value: " + crc32.getValue());
                }
                int i5 = i2 + 4;
                ee3Var.a(i5);
                length = i3 + i5;
            } catch (EOFException unused) {
                ho3.h("Encountered corrupt PNG file.");
                return;
            }
        }
    }

    public final void j(ee3 ee3Var) throws Throwable {
        if (l) {
            Objects.toString(ee3Var);
        }
        ee3Var.a(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        ee3Var.read(bArr);
        ee3Var.read(bArr2);
        ee3Var.read(bArr3);
        int i2 = ByteBuffer.wrap(bArr).getInt();
        int i3 = ByteBuffer.wrap(bArr2).getInt();
        int i4 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i3];
        ee3Var.a(i2 - ee3Var.c);
        ee3Var.read(bArr4);
        f(new ee3(bArr4), i2, 5);
        ee3Var.a(i4 - ee3Var.c);
        ee3Var.b = ByteOrder.BIG_ENDIAN;
        int i5 = ee3Var.readInt();
        for (int i6 = 0; i6 < i5; i6++) {
            int unsignedShort = ee3Var.readUnsignedShort();
            int unsignedShort2 = ee3Var.readUnsignedShort();
            if (unsignedShort == G.a) {
                short s2 = ee3Var.readShort();
                short s3 = ee3Var.readShort();
                fe3 fe3VarC = fe3.c(s2, this.f);
                fe3 fe3VarC2 = fe3.c(s3, this.f);
                HashMap[] mapArr = this.d;
                mapArr[0].put("ImageLength", fe3VarC);
                mapArr[0].put("ImageWidth", fe3VarC2);
                return;
            }
            ee3Var.a(unsignedShort2);
        }
    }

    public final void k(ie3 ie3Var) throws Throwable {
        p(ie3Var);
        t(ie3Var, 0);
        x(ie3Var, 0);
        x(ie3Var, 5);
        x(ie3Var, 4);
        y();
        if (this.c == 8) {
            HashMap[] mapArr = this.d;
            fe3 fe3Var = (fe3) mapArr[1].get("MakerNote");
            if (fe3Var != null) {
                ie3 ie3Var2 = new ie3(fe3Var.d);
                ie3Var2.b = this.f;
                ie3Var2.a(6);
                t(ie3Var2, 9);
                fe3 fe3Var2 = (fe3) mapArr[9].get("ColorSpace");
                if (fe3Var2 != null) {
                    mapArr[1].put("ColorSpace", fe3Var2);
                }
            }
        }
    }

    public final void l(ie3 ie3Var) throws Throwable {
        if (l) {
            Objects.toString(ie3Var);
        }
        k(ie3Var);
        HashMap[] mapArr = this.d;
        fe3 fe3Var = (fe3) mapArr[0].get("JpgFromRaw");
        if (fe3Var != null) {
            f(new ee3(fe3Var.d), (int) fe3Var.c, 5);
        }
        fe3 fe3Var2 = (fe3) mapArr[0].get("ISO");
        fe3 fe3Var3 = (fe3) mapArr[1].get("PhotographicSensitivity");
        if (fe3Var2 == null || fe3Var3 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", fe3Var2);
    }

    public final void m(ee3 ee3Var) throws Throwable {
        if (l) {
            Objects.toString(ee3Var);
        }
        ee3Var.b = ByteOrder.LITTLE_ENDIAN;
        ee3Var.a(A.length);
        int i2 = ee3Var.readInt() + 8;
        byte[] bArr = B;
        ee3Var.a(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                if (ee3Var.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
                int i3 = ee3Var.readInt();
                int i4 = length + 8;
                if (Arrays.equals(C, bArr2)) {
                    byte[] bArr3 = new byte[i3];
                    if (ee3Var.read(bArr3) == i3) {
                        this.f3404h = i4;
                        s(0, bArr3);
                        v(new ee3(bArr3));
                        return;
                    } else {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + l55.p(bArr2));
                    }
                }
                if (i3 % 2 == 1) {
                    i3++;
                }
                length = i4 + i3;
                if (length == i2) {
                    return;
                }
                if (length > i2) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                ee3Var.a(i3);
            } catch (EOFException unused) {
                ho3.h("Encountered corrupt WebP file.");
                return;
            }
        }
    }

    public final void n(ee3 ee3Var, HashMap map) throws Throwable {
        fe3 fe3Var = (fe3) map.get("JPEGInterchangeFormat");
        fe3 fe3Var2 = (fe3) map.get("JPEGInterchangeFormatLength");
        if (fe3Var == null || fe3Var2 == null) {
            return;
        }
        int iE = fe3Var.e(this.f);
        int iE2 = fe3Var2.e(this.f);
        if (this.c == 7) {
            iE += this.f3405i;
        }
        if (iE <= 0 || iE2 <= 0 || this.b != null || this.a != null) {
            return;
        }
        ee3Var.skip(iE);
        ee3Var.read(new byte[iE2]);
    }

    public final boolean o(HashMap map) {
        fe3 fe3Var = (fe3) map.get("ImageLength");
        fe3 fe3Var2 = (fe3) map.get("ImageWidth");
        if (fe3Var == null || fe3Var2 == null) {
            return false;
        }
        return fe3Var.e(this.f) <= 512 && fe3Var2.e(this.f) <= 512;
    }

    public final void p(ie3 ie3Var) throws IOException {
        ByteOrder byteOrderR = r(ie3Var);
        this.f = byteOrderR;
        ie3Var.b = byteOrderR;
        int unsignedShort = ie3Var.readUnsignedShort();
        int i2 = this.c;
        if (i2 != 7 && i2 != 10 && unsignedShort != 42) {
            ed6.e(Integer.toHexString(unsignedShort), "Invalid start code: ");
            return;
        }
        int i3 = ie3Var.readInt();
        if (i3 < 8) {
            ho3.h(dv9.h("Invalid first Ifd offset: ", i3));
            return;
        }
        int i4 = i3 - 8;
        if (i4 > 0) {
            ie3Var.a(i4);
        }
    }

    public final void q() throws Throwable {
        int i2 = 0;
        while (true) {
            HashMap[] mapArr = this.d;
            if (i2 >= mapArr.length) {
                return;
            }
            mapArr[i2].size();
            for (Map.Entry entry : mapArr[i2].entrySet()) {
                fe3 fe3Var = (fe3) entry.getValue();
                fe3Var.toString();
                fe3Var.f(this.f);
            }
            i2++;
        }
    }

    public final void s(int i2, byte[] bArr) throws IOException {
        ie3 ie3Var = new ie3(bArr);
        p(ie3Var);
        t(ie3Var, i2);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x019c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0077  */
    public final void t(ie3 ie3Var, int i2) throws IOException {
        boolean z2;
        HashMap[] mapArr;
        HashMap[] mapArr2;
        ge3 ge3Var;
        long j;
        int i3;
        boolean z3;
        HashMap[] mapArr3;
        ge3 ge3Var2;
        int unsignedShort;
        long j2;
        Integer numValueOf = Integer.valueOf(ie3Var.c);
        HashSet hashSet = this.e;
        hashSet.add(numValueOf);
        short s2 = ie3Var.readShort();
        if (s2 <= 0) {
            return;
        }
        short s3 = 0;
        while (true) {
            z2 = l;
            mapArr = this.d;
            if (s3 >= s2) {
                break;
            }
            int unsignedShort2 = ie3Var.readUnsignedShort();
            int unsignedShort3 = ie3Var.readUnsignedShort();
            int i4 = ie3Var.readInt();
            short s4 = s3;
            long j3 = ((long) ie3Var.c) + 4;
            ge3 ge3Var3 = (ge3) J[i2].get(Integer.valueOf(unsignedShort2));
            if (z2) {
                String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i2), Integer.valueOf(unsignedShort2), ge3Var3 != null ? ge3Var3.b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i4));
            }
            if (ge3Var3 != null && unsignedShort3 > 0) {
                int[] iArr = E;
                if (unsignedShort3 < iArr.length) {
                    int i5 = ge3Var3.c;
                    if (i5 == 7 || unsignedShort3 == 7 || i5 == unsignedShort3 || (i3 = ge3Var3.d) == unsignedShort3 || (((i5 == 4 || i3 == 4) && unsignedShort3 == 3) || (((i5 == 9 || i3 == 9) && unsignedShort3 == 8) || ((i5 == 12 || i3 == 12) && unsignedShort3 == 11)))) {
                        if (unsignedShort3 == 7) {
                            unsignedShort3 = i5;
                        }
                        mapArr2 = mapArr;
                        ge3Var = ge3Var3;
                        j = ((long) i4) * ((long) iArr[unsignedShort3]);
                        z3 = j >= 0 && j <= 2147483647L;
                    } else {
                        if (z2) {
                            String str = D[unsignedShort3];
                        }
                        ge3Var = ge3Var3;
                        mapArr2 = mapArr;
                        j = 0;
                    }
                } else {
                    ge3Var = ge3Var3;
                    mapArr2 = mapArr;
                    j = 0;
                }
            } else {
                ge3Var = ge3Var3;
                mapArr2 = mapArr;
                j = 0;
            }
            if (z3) {
                if (j > 4) {
                    int i6 = ie3Var.readInt();
                    if (this.c == 7) {
                        mapArr3 = mapArr2;
                        ge3Var2 = ge3Var;
                        if ("MakerNote".equals(ge3Var2.b)) {
                            this.f3405i = i6;
                        } else {
                            if (i2 == 6 && "ThumbnailImage".equals(ge3Var2.b)) {
                                this.j = i6;
                                this.k = i4;
                                fe3 fe3VarC = fe3.c(6, this.f);
                                unsignedShort2 = unsignedShort2;
                                fe3 fe3VarA = fe3.a(this.j, this.f);
                                fe3 fe3VarA2 = fe3.a(this.k, this.f);
                                mapArr3[4].put("Compression", fe3VarC);
                                mapArr3[4].put("JPEGInterchangeFormat", fe3VarA);
                                mapArr3[4].put("JPEGInterchangeFormatLength", fe3VarA2);
                            }
                            ie3Var.h(i6);
                        }
                    } else {
                        mapArr3 = mapArr2;
                        ge3Var2 = ge3Var;
                    }
                    ie3Var.h(i6);
                } else {
                    mapArr3 = mapArr2;
                    unsignedShort2 = unsignedShort2;
                    ge3Var2 = ge3Var;
                    i4 = i4;
                }
                Integer num = (Integer) M.get(Integer.valueOf(unsignedShort2));
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == 4) {
                            j2 = ((long) ie3Var.readInt()) & 4294967295L;
                        } else if (unsignedShort3 == 8) {
                            unsignedShort = ie3Var.readShort();
                        } else if (unsignedShort3 == 9 || unsignedShort3 == 13) {
                            unsignedShort = ie3Var.readInt();
                        } else {
                            j2 = -1;
                        }
                        if (z2) {
                            String.format("Offset: %d, tagName: %s", Long.valueOf(j2), ge3Var2.b);
                        }
                        if (j2 > 0 && !hashSet.contains(Integer.valueOf((int) j2))) {
                            ie3Var.h(j2);
                            t(ie3Var, num.intValue());
                        }
                        ie3Var.h(j3);
                    } else {
                        unsignedShort = ie3Var.readUnsignedShort();
                    }
                    j2 = unsignedShort;
                    if (z2) {
                        String.format("Offset: %d, tagName: %s", Long.valueOf(j2), ge3Var2.b);
                    }
                    if (j2 > 0) {
                        ie3Var.h(j2);
                        t(ie3Var, num.intValue());
                    }
                    ie3Var.h(j3);
                } else {
                    int i7 = ie3Var.c + this.f3404h;
                    byte[] bArr = new byte[(int) j];
                    ie3Var.readFully(bArr);
                    fe3 fe3Var = new fe3(i7, unsignedShort3, i4, bArr);
                    HashMap map = mapArr3[i2];
                    String str2 = ge3Var2.b;
                    map.put(str2, fe3Var);
                    if ("DNGVersion".equals(str2)) {
                        this.c = 3;
                    }
                    if ((("Make".equals(str2) || "Model".equals(str2)) && fe3Var.f(this.f).contains("PENTAX")) || ("Compression".equals(str2) && fe3Var.e(this.f) == 65535)) {
                        this.c = 8;
                    }
                    if (ie3Var.c != j3) {
                        ie3Var.h(j3);
                    }
                }
            } else {
                ie3Var.h(j3);
            }
            s3 = (short) (s4 + 1);
            s2 = s2;
        }
        int i8 = ie3Var.readInt();
        if (z2) {
            String.format("nextIfdOffset: %d", Integer.valueOf(i8));
        }
        long j4 = i8;
        if (j4 <= 0 || hashSet.contains(Integer.valueOf(i8))) {
            return;
        }
        ie3Var.h(j4);
        if (mapArr[4].isEmpty()) {
            t(ie3Var, 4);
        } else if (mapArr[5].isEmpty()) {
            t(ie3Var, 5);
        }
    }

    public final void u(int i2, String str, String str2) {
        HashMap[] mapArr = this.d;
        if (mapArr[i2].isEmpty() || mapArr[i2].get(str) == null) {
            return;
        }
        HashMap map = mapArr[i2];
        map.put(str2, map.get(str));
        mapArr[i2].remove(str);
    }

    public final void v(ee3 ee3Var) throws Throwable {
        fe3 fe3Var;
        HashMap map = this.d[4];
        fe3 fe3Var2 = (fe3) map.get("Compression");
        if (fe3Var2 == null) {
            n(ee3Var, map);
            return;
        }
        int iE = fe3Var2.e(this.f);
        if (iE != 1) {
            if (iE == 6) {
                n(ee3Var, map);
                return;
            } else if (iE != 7) {
                return;
            }
        }
        fe3 fe3Var3 = (fe3) map.get("BitsPerSample");
        if (fe3Var3 != null) {
            int[] iArr = (int[]) fe3Var3.g(this.f);
            int[] iArr2 = o;
            if (!Arrays.equals(iArr2, iArr)) {
                if (this.c != 3 || (fe3Var = (fe3) map.get("PhotometricInterpretation")) == null) {
                    return;
                }
                int iE2 = fe3Var.e(this.f);
                if ((iE2 != 1 || !Arrays.equals(iArr, p)) && (iE2 != 6 || !Arrays.equals(iArr, iArr2))) {
                    return;
                }
            }
            fe3 fe3Var4 = (fe3) map.get("StripOffsets");
            fe3 fe3Var5 = (fe3) map.get("StripByteCounts");
            if (fe3Var4 == null || fe3Var5 == null) {
                return;
            }
            long[] jArrV = l55.v(fe3Var4.g(this.f));
            long[] jArrV2 = l55.v(fe3Var5.g(this.f));
            if (jArrV == null || jArrV.length == 0 || jArrV2 == null || jArrV2.length == 0 || jArrV.length != jArrV2.length) {
                return;
            }
            long j = 0;
            for (long j2 : jArrV2) {
                j += j2;
            }
            byte[] bArr = new byte[(int) j];
            this.g = true;
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < jArrV.length; i4++) {
                int i5 = (int) jArrV[i4];
                int i6 = (int) jArrV2[i4];
                if (i4 < jArrV.length - 1 && i5 + i6 != jArrV[i4 + 1]) {
                    this.g = false;
                }
                int i7 = i5 - i2;
                if (i7 < 0) {
                    return;
                }
                long j3 = i7;
                if (ee3Var.skip(j3) != j3) {
                    return;
                }
                int i8 = i2 + i7;
                byte[] bArr2 = new byte[i6];
                if (ee3Var.read(bArr2) != i6) {
                    return;
                }
                i2 = i8 + i6;
                System.arraycopy(bArr2, 0, bArr, i3, i6);
                i3 += i6;
            }
            if (this.g) {
                long j4 = jArrV[0];
            }
        }
    }

    public final void w(int i2, int i3) throws Throwable {
        HashMap[] mapArr = this.d;
        if (mapArr[i2].isEmpty() || mapArr[i3].isEmpty()) {
            return;
        }
        fe3 fe3Var = (fe3) mapArr[i2].get("ImageLength");
        fe3 fe3Var2 = (fe3) mapArr[i2].get("ImageWidth");
        fe3 fe3Var3 = (fe3) mapArr[i3].get("ImageLength");
        fe3 fe3Var4 = (fe3) mapArr[i3].get("ImageWidth");
        if (fe3Var == null || fe3Var2 == null || fe3Var3 == null || fe3Var4 == null) {
            return;
        }
        int iE = fe3Var.e(this.f);
        int iE2 = fe3Var2.e(this.f);
        int iE3 = fe3Var3.e(this.f);
        int iE4 = fe3Var4.e(this.f);
        if (iE >= iE3 || iE2 >= iE4) {
            return;
        }
        HashMap map = mapArr[i2];
        mapArr[i2] = mapArr[i3];
        mapArr[i3] = map;
    }

    public final void x(ie3 ie3Var, int i2) throws Throwable {
        fe3 fe3VarC;
        fe3 fe3VarC2;
        HashMap[] mapArr = this.d;
        fe3 fe3Var = (fe3) mapArr[i2].get("DefaultCropSize");
        fe3 fe3Var2 = (fe3) mapArr[i2].get("SensorTopBorder");
        fe3 fe3Var3 = (fe3) mapArr[i2].get("SensorLeftBorder");
        fe3 fe3Var4 = (fe3) mapArr[i2].get("SensorBottomBorder");
        fe3 fe3Var5 = (fe3) mapArr[i2].get("SensorRightBorder");
        if (fe3Var != null) {
            int i3 = fe3Var.a;
            ByteOrder byteOrder = this.f;
            if (i3 == 5) {
                he3[] he3VarArr = (he3[]) fe3Var.g(byteOrder);
                if (he3VarArr == null || he3VarArr.length != 2) {
                    Arrays.toString(he3VarArr);
                    return;
                } else {
                    fe3VarC = fe3.b(he3VarArr[0], this.f);
                    fe3VarC2 = fe3.b(he3VarArr[1], this.f);
                }
            } else {
                int[] iArr = (int[]) fe3Var.g(byteOrder);
                if (iArr == null || iArr.length != 2) {
                    Arrays.toString(iArr);
                    return;
                } else {
                    fe3VarC = fe3.c(iArr[0], this.f);
                    fe3VarC2 = fe3.c(iArr[1], this.f);
                }
            }
            mapArr[i2].put("ImageWidth", fe3VarC);
            mapArr[i2].put("ImageLength", fe3VarC2);
            return;
        }
        if (fe3Var2 != null && fe3Var3 != null && fe3Var4 != null && fe3Var5 != null) {
            int iE = fe3Var2.e(this.f);
            int iE2 = fe3Var4.e(this.f);
            int iE3 = fe3Var5.e(this.f);
            int iE4 = fe3Var3.e(this.f);
            if (iE2 <= iE || iE3 <= iE4) {
                return;
            }
            fe3 fe3VarC3 = fe3.c(iE2 - iE, this.f);
            fe3 fe3VarC4 = fe3.c(iE3 - iE4, this.f);
            mapArr[i2].put("ImageLength", fe3VarC3);
            mapArr[i2].put("ImageWidth", fe3VarC4);
            return;
        }
        fe3 fe3Var6 = (fe3) mapArr[i2].get("ImageLength");
        fe3 fe3Var7 = (fe3) mapArr[i2].get("ImageWidth");
        if (fe3Var6 == null || fe3Var7 == null) {
            fe3 fe3Var8 = (fe3) mapArr[i2].get("JPEGInterchangeFormat");
            fe3 fe3Var9 = (fe3) mapArr[i2].get("JPEGInterchangeFormatLength");
            if (fe3Var8 == null || fe3Var9 == null) {
                return;
            }
            int iE5 = fe3Var8.e(this.f);
            int iE6 = fe3Var8.e(this.f);
            ie3Var.h(iE5);
            byte[] bArr = new byte[iE6];
            ie3Var.read(bArr);
            f(new ee3(bArr), iE5, i2);
        }
    }

    public final void y() throws Throwable {
        w(0, 5);
        w(0, 4);
        w(5, 4);
        HashMap[] mapArr = this.d;
        fe3 fe3Var = (fe3) mapArr[1].get("PixelXDimension");
        fe3 fe3Var2 = (fe3) mapArr[1].get("PixelYDimension");
        if (fe3Var != null && fe3Var2 != null) {
            mapArr[0].put("ImageWidth", fe3Var);
            mapArr[0].put("ImageLength", fe3Var2);
        }
        if (mapArr[4].isEmpty() && o(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        o(mapArr[4]);
        u(0, "ThumbnailOrientation", "Orientation");
        u(0, "ThumbnailImageLength", "ImageLength");
        u(0, "ThumbnailImageWidth", "ImageWidth");
        u(5, "ThumbnailOrientation", "Orientation");
        u(5, "ThumbnailImageLength", "ImageLength");
        u(5, "ThumbnailImageWidth", "ImageWidth");
        u(4, "Orientation", "ThumbnailOrientation");
        u(4, "ImageLength", "ThumbnailImageLength");
        u(4, "ImageWidth", "ThumbnailImageWidth");
    }
}
