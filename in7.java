package defpackage;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import android.util.AttributeSet;
import android.util.Property;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import androidx.compose.runtime.d;
import androidx.compose.ui.graphics.colorspace.b;
import androidx.compose.ui.graphics.painter.a;
import androidx.compose.ui.graphics.vector.c;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.a0;
import androidx.datastore.preferences.protobuf.n;
import androidx.datastore.preferences.protobuf.p;
import androidx.datastore.preferences.protobuf.x;
import androidx.fragment.app.FragmentActivity;
import androidx.transition.Visibility;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.google.android.exoplayer2.util.GlUtil$GlException;
import com.google.zxing.WriterException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.common.vote.VoteRetentionType;
import com.tapjoy.TJAdUnitConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLDecoder;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.internal.JsonDecodingException;
import kotlinx.serialization.json.internal.JsonEncodingException;
import org.json.JSONArray;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class in7 {
    public static final int[] a = {0, 0, 0, 0, 0, 0, 0, 0, 0, 4, 4, 0, 0, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8, 12, 16, 12, 12, 20, 12, 16, 24, 28, 12, 12, 32, 12, 36, 12, 44, 44, 44, 44, 44, 44, 44, 44, 44, 44, 32, 32, 24, 40, 28, 12, 12, 48, 52, 52, 52, 48, 52, 52, 52, 48, 52, 52, 52, 52, 52, 48, 52, 52, 52, 52, 52, 48, 52, 52, 52, 52, 52, 24, 12, 28, 12, 12, 12, 56, 60, 60, 60, 56, 60, 60, 60, 56, 60, 60, 60, 60, 60, 56, 60, 60, 60, 60, 60, 56, 60, 60, 60, 60, 60, 24, 12, 28, 12, 0, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1, 1, 1, 1, 1, 1, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 0, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 
    40, 40, 40, 40, 40, 40, 40, 40, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 56, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6, 6, 6, 7, 7, 7, 7, 8, 8, 8, 8, 9, 9, 9, 9, 10, 10, 10, 10, 11, 11, 11, 11, 12, 12, 12, 12, 13, 13, 13, 13, 14, 14, 14, 14, 15, 15, 15, 15, 16, 16, 16, 16, 17, 17, 17, 17, 18, 18, 18, 18, 19, 19, 19, 19, 20, 20, 20, 20, 21, 21, 21, 21, 22, 22, 22, 22, 23, 23, 23, 23, 24, 24, 24, 24, 25, 25, 25, 25, 26, 26, 26, 26, 27, 27, 27, 27, 28, 28, 28, 28, 29, 29, 29, 29, 30, 30, 30, 30, 31, 31, 31, 31, 32, 32, 32, 32, 33, 33, 33, 33, 34, 34, 34, 34, 35, 35, 35, 35, 36, 36, 36, 36, 37, 37, 37, 37, 38, 38, 38, 38, 39, 39, 39, 39, 40, 40, 40, 40, 41, 41, 41, 41, 42, 42, 42, 42, 43, 43, 43, 43, 44, 44, 44, 44, 45, 45, 45, 45, 46, 46, 46, 46, 47, 47, 47, 47, 48, 48, 48, 48, 49, 49, 49, 49, 50, 50, 50, 50, 51, 51, 51, 51, 52, 52, 52, 52, 53, 53, 53, 53, 54, 54, 54, 54, 55, 55, 55, 55, 56, 56, 56, 56, 57, 57, 57, 57, 58, 58, 58, 58, 59, 59, 59, 59, 60, 60, 60, 60, 61, 61, 61, 61, 62, 62, 62, 62, 63, 63, 63, 63, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    public static final int[] b = {1024, 1536, 1280, 1536, 0, 256, 768, 512};
    public static final int[][] c = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};
    public static final int[][] d = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};
    public static final int[][] e = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, -1, -1}, new int[]{6, 26, 50, 74, 98, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE, 158}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, 114, 142, 170}};
    public static final int[][] f = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};
    public static final vv9 g = new vv9();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f3035h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f3036i;

    public static int A(int i2, byte[] bArr, int i3, int i4, g45 g45Var, gy gyVar) {
        wz4 wz4Var = (wz4) g45Var;
        wz4Var.addInt(z(i3, bArr));
        int i5 = i3 + 4;
        while (i5 < i4) {
            int iA0 = a0(bArr, i5, gyVar);
            if (i2 != gyVar.a) {
                break;
            }
            wz4Var.addInt(z(iA0, bArr));
            i5 = iA0 + 4;
        }
        return i5;
    }

    public static final CharSequence A0(CharSequence charSequence, int i2) {
        charSequence.getClass();
        if (charSequence.length() >= 200) {
            if (i2 != -1) {
                int i3 = i2 - 30;
                int i4 = i2 + 30;
                String str = i3 <= 0 ? "" : ".....";
                String str2 = i4 >= charSequence.length() ? "" : ".....";
                StringBuilder sbN = js1.n(str);
                if (i3 < 0) {
                    i3 = 0;
                }
                int length = charSequence.length();
                if (i4 > length) {
                    i4 = length;
                }
                sbN.append(charSequence.subSequence(i3, i4).toString());
                sbN.append(str2);
                return sbN.toString();
            }
            int length2 = charSequence.length() - 60;
            if (length2 > 0) {
                return "....." + charSequence.subSequence(length2, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    public static long B(int i2, byte[] bArr) {
        return ((((long) bArr[i2 + 7]) & 255) << 56) | (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48);
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0339 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x033b  */
    /* JADX WARN: Code duplicated, block: B:115:0x033e  */
    /* JADX WARN: Code duplicated, block: B:116:0x0341  */
    /* JADX WARN: Code duplicated, block: B:122:0x0397 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x0399  */
    /* JADX WARN: Code duplicated, block: B:124:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:131:0x03bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:132:0x03be  */
    /* JADX WARN: Code duplicated, block: B:133:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:136:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:137:0x03db  */
    public static final a B0(al1 al1Var, int i2) throws XmlPullParserException, IOException {
        boolean z;
        a aVarD;
        long jB;
        int i3;
        XmlResourceParser xmlResourceParser;
        int i4;
        int i5;
        int i6;
        int i7;
        int iB;
        int i8;
        wj1 wj1VarU;
        int iB2;
        Shader shader;
        ss0 rp9Var;
        Shader shader2;
        ss0 rp9Var2;
        int i9;
        d dVar = (d) al1Var;
        dVar.O(473971343);
        Context context = (Context) dVar.j(AndroidCompositionLocals_androidKt.b);
        Resources resources = context.getResources();
        dVar.O(-492369756);
        Object objF = dVar.F();
        ck6 ck6Var = zk1.a;
        if (objF == ck6Var) {
            objF = new TypedValue();
            dVar.V(objF);
        }
        dVar.p(false);
        TypedValue typedValue = (TypedValue) objF;
        int i10 = 1;
        resources.getValue(i2, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null || !StringsKt.P(charSequence, ".xml")) {
            dVar.O(-738265196);
            Integer numValueOf = Integer.valueOf(i2);
            dVar.O(511388516);
            boolean zE = dVar.e(numValueOf) | dVar.e(charSequence);
            Object objF2 = dVar.F();
            if (zE || objF2 == ck6Var) {
                try {
                    Drawable drawable = resources.getDrawable(i2, null);
                    if (drawable == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
                    }
                    Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                    bitmap.getClass();
                    objF2 = new wl(bitmap);
                    dVar.V(objF2);
                } catch (Throwable unused) {
                    zg0.p("Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG");
                    return null;
                }
            }
            z = false;
            dVar.p(false);
            wl wlVar = (wl) objF2;
            kn0 kn0Var = new kn0(wlVar, c05.b, w34.a(wlVar.a.getWidth(), wlVar.a.getHeight()));
            dVar.p(false);
            aVarD = kn0Var;
        } else {
            dVar.O(-738265321);
            Resources.Theme theme = context.getTheme();
            theme.getClass();
            dVar.O(2112503116);
            mu4 mu4Var = (mu4) dVar.j(AndroidCompositionLocals_androidKt.c);
            lu4 lu4Var = new lu4(theme, i2);
            mu4Var.getClass();
            HashMap map = mu4Var.a;
            WeakReference weakReference = (WeakReference) map.get(lu4Var);
            ku4 ku4Var = weakReference != null ? (ku4) weakReference.get() : null;
            if (ku4Var == null) {
                XmlResourceParser xml = resources.getXml(i2);
                xml.getClass();
                int next = xml.next();
                while (next != 2 && next != 1) {
                    next = xml.next();
                }
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (!Intrinsics.b(xml.getName(), "vector")) {
                    zg0.p("Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG");
                    return null;
                }
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                nm nmVar = new nm(xml);
                attributeSetAsAttributeSet.getClass();
                TypedArray typedArrayC = nmVar.c(resources, theme, attributeSetAsAttributeSet, r34.c);
                boolean z2 = !f6c.x(xml, "autoMirrored") ? false : typedArrayC.getBoolean(5, false);
                nmVar.d(typedArrayC.getChangingConfigurations());
                float fA = nmVar.a(typedArrayC, "viewportWidth", 7, 0.0f);
                float fA2 = nmVar.a(typedArrayC, "viewportHeight", 8, 0.0f);
                if (fA <= 0.0f) {
                    throw new XmlPullParserException(typedArrayC.getPositionDescription() + "<VectorGraphic> tag requires viewportWidth > 0");
                }
                if (fA2 <= 0.0f) {
                    throw new XmlPullParserException(typedArrayC.getPositionDescription() + "<VectorGraphic> tag requires viewportHeight > 0");
                }
                int i11 = 3;
                float dimension = typedArrayC.getDimension(3, 0.0f);
                nmVar.d(typedArrayC.getChangingConfigurations());
                float dimension2 = typedArrayC.getDimension(2, 0.0f);
                nmVar.d(typedArrayC.getChangingConfigurations());
                if (typedArrayC.hasValue(1)) {
                    TypedValue typedValue2 = new TypedValue();
                    typedArrayC.getValue(1, typedValue2);
                    if (typedValue2.type == 2) {
                        jB = kd1.f3479i;
                    } else {
                        ColorStateList colorStateListT = f6c.t(typedArrayC, xml, theme);
                        nmVar.d(typedArrayC.getChangingConfigurations());
                        jB = colorStateListT != null ? b(colorStateListT.getDefaultColor()) : kd1.f3479i;
                    }
                } else {
                    jB = kd1.f3479i;
                }
                long j = jB;
                int i12 = typedArrayC.getInt(6, -1);
                nmVar.d(typedArrayC.getChangingConfigurations());
                if (i12 == -1) {
                    i3 = 5;
                } else if (i12 == 3) {
                    i3 = 3;
                } else if (i12 == 5) {
                    i3 = 5;
                } else if (i12 != 9) {
                    switch (i12) {
                        case 14:
                            i3 = 13;
                            break;
                        case 15:
                            i3 = 14;
                            break;
                        case 16:
                            i3 = 12;
                            break;
                        default:
                            i3 = 5;
                            break;
                    }
                } else {
                    i3 = 9;
                }
                float f2 = dimension / resources.getDisplayMetrics().density;
                float f3 = dimension2 / resources.getDisplayMetrics().density;
                typedArrayC.recycle();
                iu4 iu4Var = new iu4("", f2, f3, fA, fA2, j, i3, z2);
                int i13 = 0;
                while (xml.getEventType() != i10 && (xml.getDepth() >= i10 || xml.getEventType() != i11)) {
                    XmlResourceParser xmlResourceParser2 = nmVar.a;
                    int eventType = xmlResourceParser2.getEventType();
                    ArrayList arrayList = iu4Var.f3327i;
                    int i14 = i10;
                    if (eventType != 2) {
                        if (eventType != i11) {
                            xmlResourceParser = xml;
                            i4 = i13;
                            i6 = i11;
                            i5 = i14;
                        } else if ("group".equals(xmlResourceParser2.getName())) {
                            int i15 = i13 + 1;
                            int i16 = 0;
                            while (i16 < i15) {
                                iu4Var.b();
                                hu4 hu4Var = (hu4) arrayList.remove(arrayList.size() - 1);
                                ((hu4) yz0.e(i14, arrayList)).j.add(new z0b(hu4Var.a, hu4Var.b, hu4Var.c, hu4Var.d, hu4Var.e, hu4Var.f, hu4Var.g, hu4Var.f2959h, hu4Var.f2960i, hu4Var.j));
                                i16++;
                                xml = xml;
                                i11 = 3;
                                i14 = 1;
                            }
                            xmlResourceParser = xml;
                            i6 = i11;
                            i5 = 1;
                            i13 = 0;
                        } else {
                            xmlResourceParser = xml;
                            i4 = i13;
                            i6 = i11;
                            i5 = 1;
                        }
                        i13 = i4;
                    } else {
                        xmlResourceParser = xml;
                        String name = xmlResourceParser2.getName();
                        if (name != null) {
                            int iHashCode = name.hashCode();
                            if (iHashCode != -1649314686) {
                                i4 = i13;
                                if (iHashCode != 3433509) {
                                    if (iHashCode == 98629247 && name.equals("group")) {
                                        TypedArray typedArrayC2 = nmVar.c(resources, theme, attributeSetAsAttributeSet, r34.d);
                                        float fA3 = nmVar.a(typedArrayC2, TJAdUnitConstants.String.ROTATION, 5, 0.0f);
                                        float f4 = typedArrayC2.getFloat(1, 0.0f);
                                        nmVar.d(typedArrayC2.getChangingConfigurations());
                                        float f5 = typedArrayC2.getFloat(2, 0.0f);
                                        nmVar.d(typedArrayC2.getChangingConfigurations());
                                        float fA4 = nmVar.a(typedArrayC2, "scaleX", 3, 1.0f);
                                        float fA5 = nmVar.a(typedArrayC2, "scaleY", 4, 1.0f);
                                        float fA6 = nmVar.a(typedArrayC2, "translateX", 6, 0.0f);
                                        float fA7 = nmVar.a(typedArrayC2, "translateY", 7, 0.0f);
                                        String string = typedArrayC2.getString(0);
                                        nmVar.d(typedArrayC2.getChangingConfigurations());
                                        String str = string == null ? "" : string;
                                        typedArrayC2.recycle();
                                        EmptyList emptyList = a1b.a;
                                        emptyList.getClass();
                                        iu4Var.b();
                                        arrayList.add(new hu4(str, fA3, f4, f5, fA4, fA5, fA6, fA7, emptyList, 512));
                                        i13 = i4;
                                        i5 = 1;
                                        i6 = 3;
                                    }
                                } else if (name.equals(MBridgeConstans.DYNAMIC_VIEW_WX_PATH)) {
                                    TypedArray typedArrayC3 = nmVar.c(resources, theme, attributeSetAsAttributeSet, r34.e);
                                    if (xmlResourceParser2.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") == null) {
                                        zg0.p("No path data available");
                                        return null;
                                    }
                                    String string2 = typedArrayC3.getString(0);
                                    nmVar.d(typedArrayC3.getChangingConfigurations());
                                    String str2 = string2 == null ? "" : string2;
                                    String string3 = typedArrayC3.getString(2);
                                    nmVar.d(typedArrayC3.getChangingConfigurations());
                                    List listA = a1b.a(string3);
                                    wj1 wj1VarU2 = f6c.u(typedArrayC3, xmlResourceParser2, theme, "fillColor", 1);
                                    nmVar.d(typedArrayC3.getChangingConfigurations());
                                    float fA8 = nmVar.a(typedArrayC3, "fillAlpha", 12, 1.0f);
                                    int iB3 = nmVar.b(typedArrayC3, "strokeLineCap", 8, -1);
                                    if (iB3 != 0) {
                                        if (iB3 == 1) {
                                            i7 = 1;
                                        } else if (iB3 == 2) {
                                            i7 = 2;
                                        }
                                        iB = nmVar.b(typedArrayC3, "strokeLineJoin", 9, -1);
                                        if (iB != 0) {
                                            i8 = 0;
                                        } else if (iB != 1) {
                                            i8 = 2;
                                        } else {
                                            i8 = 1;
                                        }
                                        float fA9 = nmVar.a(typedArrayC3, "strokeMiterLimit", 10, 1.0f);
                                        wj1VarU = f6c.u(typedArrayC3, xmlResourceParser2, theme, "strokeColor", 3);
                                        nmVar.d(typedArrayC3.getChangingConfigurations());
                                        float fA10 = nmVar.a(typedArrayC3, "strokeAlpha", 11, 1.0f);
                                        float fA11 = nmVar.a(typedArrayC3, "strokeWidth", 4, 1.0f);
                                        float fA12 = nmVar.a(typedArrayC3, "trimPathEnd", 6, 1.0f);
                                        float fA13 = nmVar.a(typedArrayC3, "trimPathOffset", 7, 0.0f);
                                        float fA14 = nmVar.a(typedArrayC3, "trimPathStart", 5, 0.0f);
                                        iB2 = nmVar.b(typedArrayC3, "fillType", 13, 0);
                                        typedArrayC3.recycle();
                                        shader = (Shader) wj1VarU2.c;
                                        if (shader == null && wj1VarU2.b == 0) {
                                            rp9Var = null;
                                        } else if (shader != null) {
                                            rp9Var = new ts0(shader);
                                        } else {
                                            rp9Var = new rp9(b(wj1VarU2.b));
                                        }
                                        shader2 = (Shader) wj1VarU.c;
                                        if (shader2 == null && wj1VarU.b == 0) {
                                            rp9Var2 = null;
                                        } else if (shader2 != null) {
                                            rp9Var2 = new ts0(shader2);
                                        } else {
                                            rp9Var2 = new rp9(b(wj1VarU.b));
                                        }
                                        if (iB2 == 0) {
                                            i9 = 0;
                                        } else {
                                            i9 = 1;
                                        }
                                        listA.getClass();
                                        iu4Var.b();
                                        ((hu4) arrayList.get(arrayList.size() - 1)).j.add(new c1b(str2, listA, i9, rp9Var, fA8, rp9Var2, fA10, fA11, i7, i8, fA9, fA14, fA12, fA13));
                                        i13 = i4;
                                        i5 = 1;
                                        i6 = 3;
                                    }
                                    i7 = 0;
                                    iB = nmVar.b(typedArrayC3, "strokeLineJoin", 9, -1);
                                    if (iB != 0) {
                                        i8 = 0;
                                    } else if (iB != 1) {
                                        i8 = 2;
                                    } else {
                                        i8 = 1;
                                    }
                                    float fA15 = nmVar.a(typedArrayC3, "strokeMiterLimit", 10, 1.0f);
                                    wj1VarU = f6c.u(typedArrayC3, xmlResourceParser2, theme, "strokeColor", 3);
                                    nmVar.d(typedArrayC3.getChangingConfigurations());
                                    float fA16 = nmVar.a(typedArrayC3, "strokeAlpha", 11, 1.0f);
                                    float fA17 = nmVar.a(typedArrayC3, "strokeWidth", 4, 1.0f);
                                    float fA18 = nmVar.a(typedArrayC3, "trimPathEnd", 6, 1.0f);
                                    float fA19 = nmVar.a(typedArrayC3, "trimPathOffset", 7, 0.0f);
                                    float fA110 = nmVar.a(typedArrayC3, "trimPathStart", 5, 0.0f);
                                    iB2 = nmVar.b(typedArrayC3, "fillType", 13, 0);
                                    typedArrayC3.recycle();
                                    shader = (Shader) wj1VarU2.c;
                                    if (shader == null) {
                                        rp9Var = null;
                                    } else if (shader != null) {
                                        rp9Var = new ts0(shader);
                                    } else {
                                        rp9Var = new rp9(b(wj1VarU2.b));
                                    }
                                    shader2 = (Shader) wj1VarU.c;
                                    if (shader2 == null) {
                                        rp9Var2 = null;
                                    } else if (shader2 != null) {
                                        rp9Var2 = new ts0(shader2);
                                    } else {
                                        rp9Var2 = new rp9(b(wj1VarU.b));
                                    }
                                    if (iB2 == 0) {
                                        i9 = 0;
                                    } else {
                                        i9 = 1;
                                    }
                                    listA.getClass();
                                    iu4Var.b();
                                    ((hu4) arrayList.get(arrayList.size() - 1)).j.add(new c1b(str2, listA, i9, rp9Var, fA8, rp9Var2, fA16, fA17, i7, i8, fA15, fA110, fA18, fA19));
                                    i13 = i4;
                                    i5 = 1;
                                    i6 = 3;
                                }
                            } else {
                                i4 = i13;
                                i6 = 3;
                                if (name.equals("clip-path")) {
                                    TypedArray typedArrayC4 = nmVar.c(resources, theme, attributeSetAsAttributeSet, r34.f);
                                    String string4 = typedArrayC4.getString(0);
                                    nmVar.d(typedArrayC4.getChangingConfigurations());
                                    String str3 = string4 == null ? "" : string4;
                                    i5 = 1;
                                    String string5 = typedArrayC4.getString(1);
                                    nmVar.d(typedArrayC4.getChangingConfigurations());
                                    List listA2 = a1b.a(string5);
                                    typedArrayC4.recycle();
                                    listA2.getClass();
                                    iu4Var.b();
                                    arrayList.add(new hu4(str3, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, listA2, 512));
                                    i13 = i4 + 1;
                                } else {
                                    i5 = 1;
                                    i13 = i4;
                                }
                            }
                        } else {
                            i4 = i13;
                        }
                        i5 = 1;
                        i6 = 3;
                        i13 = i4;
                    }
                    xmlResourceParser.next();
                    i10 = i5;
                    i11 = i6;
                    xml = xmlResourceParser;
                }
                ku4 ku4Var2 = new ku4(iu4Var.a(), nmVar.b);
                map.put(lu4Var, new WeakReference(ku4Var2));
                ku4Var = ku4Var2;
            }
            ju4 ju4Var = ku4Var.a;
            z = false;
            dVar.p(false);
            aVarD = c.d(ju4Var, dVar);
            dVar.p(false);
        }
        dVar.p(z);
        return aVarD;
    }

    public static int C(int i2, byte[] bArr, int i3, int i4, g45 g45Var, gy gyVar) {
        j06 j06Var = (j06) g45Var;
        j06Var.addLong(B(i3, bArr));
        int i5 = i3 + 8;
        while (i5 < i4) {
            int iA0 = a0(bArr, i5, gyVar);
            if (i2 != gyVar.a) {
                break;
            }
            j06Var.addLong(B(iA0, bArr));
            i5 = iA0 + 8;
        }
        return i5;
    }

    public static void C0(yw1 yw1Var) {
        yw1Var.k = -3.4028235E38f;
        yw1Var.j = Integer.MIN_VALUE;
        CharSequence charSequence = yw1Var.a;
        if (charSequence instanceof Spanned) {
            if (!(charSequence instanceof Spannable)) {
                yw1Var.a = SpannableString.valueOf(charSequence);
            }
            CharSequence charSequence2 = yw1Var.a;
            charSequence2.getClass();
            Spannable spannable = (Spannable) charSequence2;
            for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                if ((obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan)) {
                    spannable.removeSpan(obj);
                }
            }
        }
    }

    public static float D(int i2, byte[] bArr) {
        return Float.intBitsToFloat(z(i2, bArr));
    }

    public static float D0(int i2, float f2, int i3, int i4) {
        float f3;
        if (f2 == -3.4028235E38f) {
            return -3.4028235E38f;
        }
        if (i2 == 0) {
            f3 = i4;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    return -3.4028235E38f;
                }
                return f2;
            }
            f3 = i3;
        }
        return f2 * f3;
    }

    public static int E(int i2, byte[] bArr, int i3, int i4, g45 g45Var, gy gyVar) {
        mq3 mq3Var = (mq3) g45Var;
        mq3Var.addFloat(D(i3, bArr));
        int i5 = i3 + 4;
        while (i5 < i4) {
            int iA0 = a0(bArr, i5, gyVar);
            if (i2 != gyVar.a) {
                break;
            }
            mq3Var.addFloat(Float.intBitsToFloat(z(iA0, bArr)));
            i5 = iA0 + 4;
        }
        return i5;
    }

    public static ckb E0(BaseVMActivity baseVMActivity, VoteRetentionType voteRetentionType, int i2, Function0 function0, Function0 function1, Function0 function2, Function0 function3) {
        Object objH;
        voteRetentionType.getClass();
        if (baseVMActivity.isFinishing() || baseVMActivity.isDestroyed()) {
            return null;
        }
        ckb ckbVar = new ckb(baseVMActivity, voteRetentionType, i2, function0, function1);
        ckbVar.setOnShowListener(new zc0(function2, 3));
        ckbVar.setOnDismissListener(new qc8(1, function3));
        try {
            px8 px8Var = Result.Companion;
            ckbVar.show();
            if (!ckbVar.isShowing()) {
                ckbVar = null;
            }
            objH = Result.m806constructorimpl(ckbVar);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        return (ckb) (Result.m812isFailureimpl(objH) ? null : objH);
    }

    public static int F(p69 p69Var, byte[] bArr, int i2, int i3, int i4, gy gyVar) throws InvalidProtocolBufferException {
        n nVarC = p69Var.c();
        int iY0 = y0(nVarC, p69Var, bArr, i2, i3, i4, gyVar);
        p69Var.b(nVarC);
        gyVar.c = nVarC;
        return iY0;
    }

    public static int F0(int i2, byte[] bArr, int i3, int i4, gy gyVar) throws InvalidProtocolBufferException {
        if ((i2 >>> 3) == 0) {
            throw InvalidProtocolBufferException.invalidTag();
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            return c0(bArr, i3, gyVar);
        }
        if (i5 == 1) {
            return i3 + 8;
        }
        if (i5 == 2) {
            return a0(bArr, i3, gyVar) + gyVar.a;
        }
        if (i5 != 3) {
            if (i5 == 5) {
                return i3 + 4;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }
        int i6 = (i2 & (-8)) | 4;
        int i7 = 0;
        while (i3 < i4) {
            i3 = a0(bArr, i3, gyVar);
            i7 = gyVar.a;
            if (i7 == i6) {
                break;
            }
            i3 = F0(i7, bArr, i3, i4, gyVar);
        }
        if (i3 > i4 || i7 != i6) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        return i3;
    }

    public static int G(p69 p69Var, int i2, byte[] bArr, int i3, int i4, g45 g45Var, gy gyVar) throws InvalidProtocolBufferException {
        int i5 = (i2 & (-8)) | 4;
        int iF = F(p69Var, bArr, i3, i4, i5, gyVar);
        g45Var.add(gyVar.c);
        while (iF < i4) {
            int iA0 = a0(bArr, iF, gyVar);
            if (i2 != gyVar.a) {
                break;
            }
            iF = F(p69Var, bArr, iA0, i4, i5, gyVar);
            g45Var.add(gyVar.c);
        }
        return iF;
    }

    public static final void G0(b1 b1Var, Number number) {
        b1.q(b1Var, "Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
        throw null;
    }

    public static int H(p69 p69Var, byte[] bArr, int i2, int i3, gy gyVar) throws InvalidProtocolBufferException {
        n nVarC = p69Var.c();
        int iZ0 = z0(nVarC, p69Var, bArr, i2, i3, gyVar);
        p69Var.b(nVarC);
        gyVar.c = nVarC;
        return iZ0;
    }

    public static final Rect H0(bp8 bp8Var) {
        return new Rect((int) bp8Var.a, (int) bp8Var.b, (int) bp8Var.c, (int) bp8Var.d);
    }

    public static int I(p69 p69Var, int i2, byte[] bArr, int i3, int i4, g45 g45Var, gy gyVar) throws InvalidProtocolBufferException {
        int iH = H(p69Var, bArr, i3, i4, gyVar);
        g45Var.add(gyVar.c);
        while (iH < i4) {
            int iA0 = a0(bArr, iH, gyVar);
            if (i2 != gyVar.a) {
                break;
            }
            iH = H(p69Var, bArr, iA0, i4, gyVar);
            g45Var.add(gyVar.c);
        }
        return iH;
    }

    public static final int I0(long j) {
        xd1 xd1VarE = kd1.e(j);
        if (xd1VarE.d()) {
            ipa ipaVar = jpa.b;
            return (int) (j >>> 32);
        }
        float[] fArr = {kd1.g(j), kd1.f(j), kd1.d(j), kd1.c(j)};
        mq5.q(xd1VarE, null, 3).S(fArr);
        return (((int) ((fArr[3] * 255.0f) + 0.5f)) << 24) | (((int) ((fArr[0] * 255.0f) + 0.5f)) << 16) | (((int) ((fArr[1] * 255.0f) + 0.5f)) << 8) | ((int) ((fArr[2] * 255.0f) + 0.5f));
    }

    public static int J(byte[] bArr, int i2, g45 g45Var, gy gyVar) throws InvalidProtocolBufferException {
        eq0 eq0Var = (eq0) g45Var;
        int iA0 = a0(bArr, i2, gyVar);
        int i3 = gyVar.a + iA0;
        while (iA0 < i3) {
            iA0 = c0(bArr, iA0, gyVar);
            eq0Var.addBoolean(gyVar.b != 0);
        }
        if (iA0 == i3) {
            return iA0;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static final String J0(Number number, String str, String str2) {
        return "Unexpected special floating-point value " + number + " with key " + str + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) A0(str2, -1));
    }

    public static int K(byte[] bArr, int i2, g45 g45Var, gy gyVar) throws InvalidProtocolBufferException {
        xx2 xx2Var = (xx2) g45Var;
        int iA0 = a0(bArr, i2, gyVar);
        int i3 = gyVar.a + iA0;
        while (iA0 < i3) {
            xx2Var.addDouble(Double.longBitsToDouble(B(iA0, bArr)));
            iA0 += 8;
        }
        if (iA0 == i3) {
            return iA0;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static void K0(File file, gm3 gm3Var) {
        gm3Var.h(file);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    K0(file2, gm3Var);
                } else {
                    gm3Var.c(file2);
                }
            }
        }
        gm3Var.g(file);
    }

    public static int L(byte[] bArr, int i2, g45 g45Var, gy gyVar) throws InvalidProtocolBufferException {
        wz4 wz4Var = (wz4) g45Var;
        int iA0 = a0(bArr, i2, gyVar);
        int i3 = gyVar.a + iA0;
        while (iA0 < i3) {
            wz4Var.addInt(z(iA0, bArr));
            iA0 += 4;
        }
        if (iA0 == i3) {
            return iA0;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int M(byte[] bArr, int i2, g45 g45Var, gy gyVar) throws InvalidProtocolBufferException {
        j06 j06Var = (j06) g45Var;
        int iA0 = a0(bArr, i2, gyVar);
        int i3 = gyVar.a + iA0;
        while (iA0 < i3) {
            j06Var.addLong(B(iA0, bArr));
            iA0 += 8;
        }
        if (iA0 == i3) {
            return iA0;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int N(byte[] bArr, int i2, g45 g45Var, gy gyVar) throws InvalidProtocolBufferException {
        mq3 mq3Var = (mq3) g45Var;
        int iA0 = a0(bArr, i2, gyVar);
        int i3 = gyVar.a + iA0;
        while (iA0 < i3) {
            mq3Var.addFloat(Float.intBitsToFloat(z(iA0, bArr)));
            iA0 += 4;
        }
        if (iA0 == i3) {
            return iA0;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int O(byte[] bArr, int i2, g45 g45Var, gy gyVar) throws InvalidProtocolBufferException {
        wz4 wz4Var = (wz4) g45Var;
        int iA0 = a0(bArr, i2, gyVar);
        int i3 = gyVar.a + iA0;
        while (iA0 < i3) {
            iA0 = a0(bArr, iA0, gyVar);
            wz4Var.addInt(yb1.b(gyVar.a));
        }
        if (iA0 == i3) {
            return iA0;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int P(byte[] bArr, int i2, g45 g45Var, gy gyVar) throws InvalidProtocolBufferException {
        j06 j06Var = (j06) g45Var;
        int iA0 = a0(bArr, i2, gyVar);
        int i3 = gyVar.a + iA0;
        while (iA0 < i3) {
            iA0 = c0(bArr, iA0, gyVar);
            j06Var.addLong(yb1.c(gyVar.b));
        }
        if (iA0 == i3) {
            return iA0;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int Q(byte[] bArr, int i2, g45 g45Var, gy gyVar) throws InvalidProtocolBufferException {
        wz4 wz4Var = (wz4) g45Var;
        int iA0 = a0(bArr, i2, gyVar);
        int i3 = gyVar.a + iA0;
        while (iA0 < i3) {
            iA0 = a0(bArr, iA0, gyVar);
            wz4Var.addInt(gyVar.a);
        }
        if (iA0 == i3) {
            return iA0;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int R(byte[] bArr, int i2, g45 g45Var, gy gyVar) throws InvalidProtocolBufferException {
        j06 j06Var = (j06) g45Var;
        int iA0 = a0(bArr, i2, gyVar);
        int i3 = gyVar.a + iA0;
        while (iA0 < i3) {
            iA0 = c0(bArr, iA0, gyVar);
            j06Var.addLong(gyVar.b);
        }
        if (iA0 == i3) {
            return iA0;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int S(int i2, byte[] bArr, int i3, int i4, g45 g45Var, gy gyVar) {
        wz4 wz4Var = (wz4) g45Var;
        int iA0 = a0(bArr, i3, gyVar);
        wz4Var.addInt(yb1.b(gyVar.a));
        while (iA0 < i4) {
            int iA1 = a0(bArr, iA0, gyVar);
            if (i2 != gyVar.a) {
                break;
            }
            iA0 = a0(bArr, iA1, gyVar);
            wz4Var.addInt(yb1.b(gyVar.a));
        }
        return iA0;
    }

    public static int T(int i2, byte[] bArr, int i3, int i4, g45 g45Var, gy gyVar) {
        j06 j06Var = (j06) g45Var;
        int iC0 = c0(bArr, i3, gyVar);
        j06Var.addLong(yb1.c(gyVar.b));
        while (iC0 < i4) {
            int iA0 = a0(bArr, iC0, gyVar);
            if (i2 != gyVar.a) {
                break;
            }
            iC0 = c0(bArr, iA0, gyVar);
            j06Var.addLong(yb1.c(gyVar.b));
        }
        return iC0;
    }

    public static int U(byte[] bArr, int i2, gy gyVar) throws InvalidProtocolBufferException {
        int iA0 = a0(bArr, i2, gyVar);
        int i3 = gyVar.a;
        if (i3 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i3 == 0) {
            gyVar.c = "";
            return iA0;
        }
        gyVar.c = new String(bArr, iA0, i3, h45.a);
        return iA0 + i3;
    }

    public static int V(int i2, byte[] bArr, int i3, int i4, g45 g45Var, gy gyVar) throws InvalidProtocolBufferException {
        int iA0 = a0(bArr, i3, gyVar);
        int i5 = gyVar.a;
        if (i5 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i5 == 0) {
            g45Var.add("");
        } else {
            g45Var.add(new String(bArr, iA0, i5, h45.a));
            iA0 += i5;
        }
        while (iA0 < i4) {
            int iA1 = a0(bArr, iA0, gyVar);
            if (i2 != gyVar.a) {
                break;
            }
            iA0 = a0(bArr, iA1, gyVar);
            int i6 = gyVar.a;
            if (i6 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i6 == 0) {
                g45Var.add("");
            } else {
                g45Var.add(new String(bArr, iA0, i6, h45.a));
                iA0 += i6;
            }
        }
        return iA0;
    }

    public static int W(int i2, byte[] bArr, int i3, int i4, g45 g45Var, gy gyVar) throws InvalidProtocolBufferException {
        int iA0 = a0(bArr, i3, gyVar);
        int i5 = gyVar.a;
        if (i5 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i5 == 0) {
            g45Var.add("");
        } else {
            int i6 = iA0 + i5;
            if (a0.a.b0(0, iA0, i6, bArr) != 0) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            g45Var.add(new String(bArr, iA0, i5, h45.a));
            iA0 = i6;
        }
        while (iA0 < i4) {
            int iA1 = a0(bArr, iA0, gyVar);
            if (i2 != gyVar.a) {
                break;
            }
            iA0 = a0(bArr, iA1, gyVar);
            int i7 = gyVar.a;
            if (i7 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i7 == 0) {
                g45Var.add("");
            } else {
                int i8 = iA0 + i7;
                if (a0.a.b0(0, iA0, i8, bArr) != 0) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
                g45Var.add(new String(bArr, iA0, i7, h45.a));
                iA0 = i8;
            }
        }
        return iA0;
    }

    public static int X(byte[] bArr, int i2, gy gyVar) throws InvalidProtocolBufferException {
        int iA0 = a0(bArr, i2, gyVar);
        int i3 = gyVar.a;
        if (i3 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i3 == 0) {
            gyVar.c = "";
            return iA0;
        }
        gyVar.c = a0.a.t(iA0, i3, bArr);
        return iA0 + i3;
    }

    public static int Y(int i2, byte[] bArr, int i3, int i4, x xVar, gy gyVar) throws InvalidProtocolBufferException {
        if ((i2 >>> 3) == 0) {
            throw InvalidProtocolBufferException.invalidTag();
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            int iC0 = c0(bArr, i3, gyVar);
            xVar.d(i2, Long.valueOf(gyVar.b));
            return iC0;
        }
        if (i5 == 1) {
            xVar.d(i2, Long.valueOf(B(i3, bArr)));
            return i3 + 8;
        }
        if (i5 == 2) {
            int iA0 = a0(bArr, i3, gyVar);
            int i6 = gyVar.a;
            if (i6 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i6 > bArr.length - iA0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i6 == 0) {
                xVar.d(i2, ByteString.EMPTY);
            } else {
                xVar.d(i2, ByteString.copyFrom(bArr, iA0, i6));
            }
            return iA0 + i6;
        }
        if (i5 != 3) {
            if (i5 != 5) {
                throw InvalidProtocolBufferException.invalidTag();
            }
            xVar.d(i2, Integer.valueOf(z(i3, bArr)));
            return i3 + 4;
        }
        x xVarC = x.c();
        int i7 = (i2 & (-8)) | 4;
        int i8 = gyVar.d + 1;
        gyVar.d = i8;
        if (i8 >= 100) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        int i9 = 0;
        while (i3 < i4) {
            int iA1 = a0(bArr, i3, gyVar);
            i9 = gyVar.a;
            if (i9 == i7) {
                i3 = iA1;
                break;
            }
            i3 = Y(i9, bArr, iA1, i4, xVarC, gyVar);
        }
        gyVar.d--;
        if (i3 > i4 || i9 != i7) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        xVar.d(i2, xVarC);
        return i3;
    }

    public static int Z(int i2, byte[] bArr, int i3, gy gyVar) {
        int i4 = i2 & 127;
        int i5 = i3 + 1;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            gyVar.a = i4 | (b2 << 7);
            return i5;
        }
        int i6 = i4 | ((b2 & 127) << 7);
        int i7 = i3 + 2;
        byte b3 = bArr[i5];
        if (b3 >= 0) {
            gyVar.a = i6 | (b3 << 14);
            return i7;
        }
        int i8 = i6 | ((b3 & 127) << 14);
        int i9 = i3 + 3;
        byte b4 = bArr[i7];
        if (b4 >= 0) {
            gyVar.a = i8 | (b4 << 21);
            return i9;
        }
        int i10 = i8 | ((b4 & 127) << 21);
        int i11 = i3 + 4;
        byte b5 = bArr[i9];
        if (b5 >= 0) {
            gyVar.a = i10 | (b5 << 28);
            return i11;
        }
        int i12 = i10 | ((b5 & 127) << 28);
        while (true) {
            int i13 = i11 + 1;
            if (bArr[i11] >= 0) {
                gyVar.a = i12;
                return i13;
            }
            i11 = i13;
        }
    }

    public static final long a(float f2, float f3, float f4, float f5, xd1 xd1Var) {
        xd1Var.getClass();
        float fC = xd1Var.c(0);
        if (f2 <= xd1Var.b(0) && fC <= f2) {
            float fC2 = xd1Var.c(1);
            if (f3 <= xd1Var.b(1) && fC2 <= f3) {
                float fC3 = xd1Var.c(2);
                if (f4 <= xd1Var.b(2) && fC3 <= f4 && 0.0f <= f5 && f5 <= 1.0f) {
                    if (xd1Var.d()) {
                        long j = (((int) ((f2 * 255.0f) + 0.5f)) << 16) | (((int) ((f5 * 255.0f) + 0.5f)) << 24) | (((int) ((f3 * 255.0f) + 0.5f)) << 8) | ((int) ((f4 * 255.0f) + 0.5f));
                        ipa ipaVar = jpa.b;
                        long j2 = (j & 4294967295L) << 32;
                        int i2 = kd1.j;
                        return j2;
                    }
                    if (((int) (xd1Var.b >> 32)) != 3) {
                        zg0.p("Color only works with ColorSpaces with 3 components");
                        return 0L;
                    }
                    int i3 = xd1Var.c;
                    if (i3 == -1) {
                        zg0.p("Unknown color space, please use a color space in ColorSpaces");
                        return 0L;
                    }
                    short sA = hq3.a(f2);
                    short sA2 = hq3.a(f3);
                    short sA3 = hq3.a(f4);
                    int iMax = (int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f);
                    long j3 = sA;
                    ipa ipaVar2 = jpa.b;
                    long j4 = ((((long) sA2) & 65535) << 32) | ((j3 & 65535) << 48) | ((((long) sA3) & 65535) << 16) | ((((long) iMax) & 1023) << 6) | (((long) i3) & 63);
                    int i4 = kd1.j;
                    return j4;
                }
            }
        }
        throw new IllegalArgumentException(("red = " + f2 + ", green = " + f3 + ", blue = " + f4 + ", alpha = " + f5 + " outside the range for " + xd1Var).toString());
    }

    public static int a0(byte[] bArr, int i2, gy gyVar) {
        int i3 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 < 0) {
            return Z(b2, bArr, i3, gyVar);
        }
        gyVar.a = b2;
        return i3;
    }

    public static final long b(int i2) {
        long j = i2;
        ipa ipaVar = jpa.b;
        long j2 = j << 32;
        int i3 = kd1.j;
        return j2;
    }

    public static int b0(int i2, byte[] bArr, int i3, int i4, g45 g45Var, gy gyVar) {
        wz4 wz4Var = (wz4) g45Var;
        int iA0 = a0(bArr, i3, gyVar);
        wz4Var.addInt(gyVar.a);
        while (iA0 < i4) {
            int iA1 = a0(bArr, iA0, gyVar);
            if (i2 != gyVar.a) {
                break;
            }
            iA0 = a0(bArr, iA1, gyVar);
            wz4Var.addInt(gyVar.a);
        }
        return iA0;
    }

    public static final long c(long j) {
        ipa ipaVar = jpa.b;
        long j2 = (j & 4294967295L) << 32;
        int i2 = kd1.j;
        return j2;
    }

    public static int c0(byte[] bArr, int i2, gy gyVar) {
        int i3 = i2 + 1;
        long j = bArr[i2];
        if (j >= 0) {
            gyVar.b = j;
            return i3;
        }
        int i4 = i2 + 2;
        byte b2 = bArr[i3];
        long j2 = (j & 127) | (((long) (b2 & 127)) << 7);
        int i5 = 7;
        while (b2 < 0) {
            int i6 = i4 + 1;
            byte b3 = bArr[i4];
            i5 += 7;
            j2 |= ((long) (b3 & 127)) << i5;
            b2 = b3;
            i4 = i6;
        }
        gyVar.b = j2;
        return i4;
    }

    public static final JsonEncodingException d(String str, Number number) {
        return new JsonEncodingException("Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) A0(str, -1)));
    }

    public static int d0(int i2, byte[] bArr, int i3, int i4, g45 g45Var, gy gyVar) {
        j06 j06Var = (j06) g45Var;
        int iC0 = c0(bArr, i3, gyVar);
        j06Var.addLong(gyVar.b);
        while (iC0 < i4) {
            int iA0 = a0(bArr, iC0, gyVar);
            if (i2 != gyVar.a) {
                break;
            }
            iC0 = c0(bArr, iA0, gyVar);
            j06Var.addLong(gyVar.b);
        }
        return iC0;
    }

    public static final JsonEncodingException e(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return new JsonEncodingException("Value of type '" + serialDescriptor.h() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + serialDescriptor.getKind() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    public static boolean e0(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                e0(file2);
            }
        }
        return file.delete();
    }

    public static final JsonDecodingException f(int i2, String str) {
        if (i2 >= 0) {
            str = jl5.f(i2, "Unexpected JSON token at offset ", ": ", str);
        }
        return new JsonDecodingException(str);
    }

    public static void f0(ep5 ep5Var, long j, float f2, long j2, int i2) {
        if ((i2 & 4) != 0) {
            j2 = ep5Var.a.s();
        }
        f01 f01Var = ep5Var.a;
        f01Var.getClass();
        wm3 wm3Var = wm3.a;
        wm3Var.getClass();
        f01Var.a.c.f(f2, j2, f01.a(f01Var, j, wm3Var, 1.0f, null, 3));
    }

    public static final JsonDecodingException g(String str, CharSequence charSequence, int i2) {
        charSequence.getClass();
        return f(i2, str + "\nJSON input: " + ((Object) A0(charSequence, i2)));
    }

    public static final void g0(g29 g29Var) {
        g29Var.getClass();
        ListBuilder listBuilderA = kotlin.collections.a.a();
        n29 n29VarO = g29Var.O("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (n29VarO.N()) {
            try {
                listBuilderA.add(n29VarO.t0(0));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    abc.t(n29VarO, th);
                    throw th2;
                }
            }
        }
        Unit unit = Unit.a;
        abc.t(n29VarO, null);
        for (String str : listBuilderA.build()) {
            if (kotlin.text.d.y(str, "room_fts_content_sync_", false)) {
                l8c.h("DROP TRIGGER IF EXISTS ".concat(str), g29Var);
            }
        }
    }

    public static final float h(float f2, float f3) {
        float fPow = (f3 * (f2 < Math.abs(f3) ? 1.0f + ((float) Math.pow((f2 / Math.abs(f3)) - 1.0f, 3.0d)) : 1.0f)) + f2;
        if (fPow < 0.0f) {
            return 0.0f;
        }
        return fPow;
    }

    public static void h0(int i2, int i3, ad7 ad7Var) throws WriterException {
        for (int i4 = 0; i4 < 8; i4++) {
            int i5 = i2 + i4;
            if (!v0(ad7Var.b(i5, i3))) {
                throw new WriterException();
            }
            ad7Var.c(i5, i3, 0);
        }
    }

    public static final String i(String str, Map map) {
        str.getClass();
        map.getClass();
        if (map.isEmpty()) {
            return str;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (Map.Entry entry : map.entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        String string = builderBuildUpon.build().toString();
        string.getClass();
        return string;
    }

    public static void i0(int i2, int i3, ad7 ad7Var) {
        for (int i4 = 0; i4 < 7; i4++) {
            int[] iArr = c[i4];
            for (int i5 = 0; i5 < 7; i5++) {
                ad7Var.c(i2 + i5, i3 + i4, iArr[i5]);
            }
        }
    }

    public static void j(int i2, int i3) throws GlUtil$GlException {
        GLES20.glBindTexture(i2, i3);
        n();
        GLES20.glTexParameteri(i2, 10240, 9729);
        n();
        GLES20.glTexParameteri(i2, 10241, 9729);
        n();
        GLES20.glTexParameteri(i2, 10242, 33071);
        n();
        GLES20.glTexParameteri(i2, 10243, 33071);
        n();
    }

    public static void j0(int i2, int i3, ad7 ad7Var) throws WriterException {
        for (int i4 = 0; i4 < 7; i4++) {
            int i5 = i3 + i4;
            if (!v0(ad7Var.b(i2, i5))) {
                throw new WriterException();
            }
            ad7Var.c(i2, i5, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x021f  */
    public static void k(tm0 tm0Var, ErrorCorrectionLevel errorCorrectionLevel, n1b n1bVar, int i2, ad7 ad7Var) {
        int i3;
        boolean zD;
        int i4;
        int i5;
        int i6;
        int i7;
        byte[][] bArr = (byte[][]) ad7Var.d;
        int i8 = ad7Var.b;
        int i9 = ad7Var.c;
        for (byte[] bArr2 : bArr) {
            Arrays.fill(bArr2, (byte) -1);
        }
        int length = c[0].length;
        i0(0, 0, ad7Var);
        int i10 = i8 - length;
        i0(i10, 0, ad7Var);
        i0(0, i10, ad7Var);
        h0(0, 7, ad7Var);
        int i11 = i8 - 8;
        h0(i11, 7, ad7Var);
        h0(0, i11, ad7Var);
        j0(7, 0, ad7Var);
        int i12 = i9 - 8;
        j0(i12, 0, ad7Var);
        int i13 = i9 - 7;
        j0(7, i13, ad7Var);
        if (ad7Var.b(8, i12) == 0) {
            throw new WriterException();
        }
        ad7Var.c(8, i12, 1);
        int i14 = n1bVar.a;
        int i15 = 5;
        if (i14 < 2) {
            i3 = 0;
        } else {
            int[] iArr = e[i14 - 1];
            i3 = 0;
            int length2 = iArr.length;
            int i16 = 0;
            while (i16 < length2) {
                int i17 = iArr[i16];
                if (i17 >= 0) {
                    int length3 = iArr.length;
                    int i18 = 0;
                    while (i18 < length3) {
                        int i19 = iArr[i18];
                        if (i19 >= 0 && v0(ad7Var.b(i19, i17))) {
                            int i20 = i19 - 2;
                            int i21 = i17 - 2;
                            int i22 = 0;
                            while (i22 < i15) {
                                int[] iArr2 = d[i22];
                                int i23 = i22;
                                int i24 = 0;
                                while (i24 < i15) {
                                    int i25 = i24;
                                    ad7Var.c(i20 + i24, i21 + i23, iArr2[i25]);
                                    i24 = i25 + 1;
                                    i8 = i8;
                                    i15 = 5;
                                }
                                i22 = i23 + 1;
                                i15 = 5;
                            }
                        }
                        i18++;
                        i8 = i8;
                        i15 = 5;
                    }
                }
                i16++;
                i8 = i8;
                i15 = 5;
            }
        }
        int i26 = i8;
        int i27 = 8;
        while (i27 < i11) {
            int i28 = i27 + 1;
            int i29 = i28 % 2;
            if (v0(ad7Var.b(i27, 6))) {
                ad7Var.c(i27, 6, i29);
            }
            if (v0(ad7Var.b(6, i27))) {
                ad7Var.c(6, i27, i29);
            }
            i27 = i28;
        }
        tm0 tm0Var2 = new tm0();
        if (i2 < 0 || i2 >= 8) {
            throw new WriterException("Invalid mask pattern");
        }
        int bits = (errorCorrectionLevel.getBits() << 3) | i2;
        tm0Var2.b(bits, 5);
        tm0Var2.b(l(bits, 1335), 10);
        tm0 tm0Var3 = new tm0();
        tm0Var3.b(21522, 15);
        if (tm0Var2.b != tm0Var3.b) {
            zg0.p("Sizes don't match");
            return;
        }
        int i30 = i3;
        while (true) {
            int[] iArr3 = tm0Var2.a;
            if (i30 >= iArr3.length) {
                break;
            }
            iArr3[i30] = iArr3[i30] ^ tm0Var3.a[i30];
            i30++;
        }
        if (tm0Var2.b != 15) {
            throw new WriterException("should not happen but we got: " + tm0Var2.b);
        }
        int i31 = i3;
        while (true) {
            int i32 = tm0Var2.b;
            if (i31 >= i32) {
                break;
            }
            boolean zD2 = tm0Var2.d((i32 - 1) - i31);
            int[] iArr4 = f[i31];
            ad7Var.d(iArr4[i3], iArr4[1], zD2);
            if (i31 < 8) {
                ad7Var.d((i26 - i31) - 1, 8, zD2);
            } else {
                ad7Var.d(8, (i31 - 8) + i13, zD2);
            }
            i31++;
        }
        if (i14 >= 7) {
            tm0 tm0Var4 = new tm0();
            tm0Var4.b(i14, 6);
            tm0Var4.b(l(i14, 7973), 12);
            if (tm0Var4.b != 18) {
                throw new WriterException("should not happen but we got: " + tm0Var4.b);
            }
            int i33 = 17;
            for (int i34 = i3; i34 < 6; i34++) {
                for (int i35 = i3; i35 < 3; i35++) {
                    boolean zD3 = tm0Var4.d(i33);
                    i33--;
                    int i36 = (i9 - 11) + i35;
                    ad7Var.d(i34, i36, zD3);
                    ad7Var.d(i36, i34, zD3);
                }
            }
        }
        int i37 = i26 - 1;
        int i38 = i9 - 1;
        int i39 = i3;
        int i40 = -1;
        while (i37 > 0) {
            if (i37 == 6) {
                i37--;
            }
            while (i38 >= 0 && i38 < i9) {
                for (int i41 = i3; i41 < 2; i41++) {
                    int i42 = i37 - i41;
                    if (v0(ad7Var.b(i42, i38))) {
                        if (i39 < tm0Var.b) {
                            zD = tm0Var.d(i39);
                            i39++;
                        } else {
                            zD = i3;
                        }
                        if (i2 != -1) {
                            switch (i2) {
                                case 0:
                                    i4 = i38 + i42;
                                    i5 = i4 & 1;
                                    if (i5 == 0) {
                                        zD = !zD;
                                    }
                                    break;
                                case 1:
                                    i5 = i38 & 1;
                                    if (i5 == 0) {
                                        zD = !zD;
                                    }
                                    break;
                                case 2:
                                    i5 = i42 % 3;
                                    if (i5 == 0) {
                                        zD = !zD;
                                    }
                                    break;
                                case 3:
                                    i5 = (i38 + i42) % 3;
                                    if (i5 == 0) {
                                        zD = !zD;
                                    }
                                    break;
                                case 4:
                                    i5 = ((i42 / 3) + (i38 / 2)) & 1;
                                    if (i5 == 0) {
                                        zD = !zD;
                                    }
                                    break;
                                case 5:
                                    int i43 = i38 * i42;
                                    i5 = (i43 % 3) + (i43 & 1);
                                    if (i5 == 0) {
                                        zD = !zD;
                                    }
                                    break;
                                case 6:
                                    int i44 = i38 * i42;
                                    i6 = i44 & 1;
                                    i7 = i44 % 3;
                                    i4 = i7 + i6;
                                    i5 = i4 & 1;
                                    if (i5 == 0) {
                                        zD = !zD;
                                    }
                                    break;
                                case 7:
                                    i7 = (i38 * i42) % 3;
                                    i6 = (i38 + i42) & 1;
                                    i4 = i7 + i6;
                                    i5 = i4 & 1;
                                    if (i5 == 0) {
                                        zD = !zD;
                                    }
                                    break;
                                default:
                                    zg0.p("Invalid mask pattern: ".concat(String.valueOf(i2)));
                                    return;
                            }
                        }
                        ad7Var.d(i42, i38, zD);
                    }
                }
                i38 += i40;
            }
            i40 = -i40;
            i38 += i40;
            i37 -= 2;
        }
        if (i39 == tm0Var.b) {
            return;
        }
        throw new WriterException("Not all bits consumed: " + i39 + '/' + tm0Var.b);
    }

    public static String k0(String str) {
        str.getClass();
        HttpURLConnection httpURLConnection = null;
        try {
            URL url = new URL(str);
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            uRLConnectionOpenConnection.getClass();
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection2.setInstanceFollowRedirects(false);
            httpURLConnection2.setConnectTimeout(500);
            httpURLConnection2.setReadTimeout(500);
            try {
                switch (httpURLConnection2.getResponseCode()) {
                    case MRAID_ERROR_VALUE:
                    case INVALID_IFA_STATUS_VALUE:
                    case 303:
                    case MRAID_BRIDGE_ERROR_VALUE:
                    case 307:
                    case 308:
                        String headerField = httpURLConnection2.getHeaderField(HttpHeaders.LOCATION);
                        if (headerField != null && headerField.length() != 0) {
                            if (x20.C(headerField)) {
                                gf8.s(httpURLConnection2);
                                String strK0 = k0(headerField);
                                gf8.s(httpURLConnection2);
                                return strK0;
                            }
                            if (new URI(headerField).getScheme() != null) {
                                gf8.s(httpURLConnection2);
                                return headerField;
                            }
                            try {
                                String string = new URL(url, headerField).toString();
                                string.getClass();
                                int length = string.length() - 1;
                                int i2 = 0;
                                boolean z = false;
                                while (i2 <= length) {
                                    boolean z2 = Intrinsics.c(string.charAt(!z ? i2 : length), 32) <= 0;
                                    if (z) {
                                        if (!z2) {
                                            break;
                                        }
                                        length--;
                                    } else if (z2) {
                                        i2++;
                                    } else {
                                        z = true;
                                    }
                                }
                                if (string.subSequence(i2, length + 1).toString().length() == 0) {
                                    gf8.s(httpURLConnection2);
                                    return headerField;
                                }
                                gf8.s(httpURLConnection2);
                                String strK1 = k0(string);
                                gf8.s(httpURLConnection2);
                                return strK1;
                            } catch (Exception unused) {
                                gf8.s(httpURLConnection2);
                                return headerField;
                            }
                        }
                        String string2 = url.toString();
                        string2.getClass();
                        gf8.s(httpURLConnection2);
                        return string2;
                    case AD_EXPIRED_VALUE:
                    case 306:
                    default:
                        String string3 = url.toString();
                        string3.getClass();
                        gf8.s(httpURLConnection2);
                        return string3;
                }
            } catch (Throwable unused2) {
                httpURLConnection = httpURLConnection2;
                gf8.s(httpURLConnection);
                return str;
            }
        } catch (Throwable unused3) {
        }
    }

    public static int l(int i2, int i3) {
        if (i3 == 0) {
            zg0.p("0 polynomial");
            return 0;
        }
        int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i3);
        int i4 = 32 - iNumberOfLeadingZeros;
        int iNumberOfLeadingZeros2 = i2 << (31 - iNumberOfLeadingZeros);
        while (32 - Integer.numberOfLeadingZeros(iNumberOfLeadingZeros2) >= i4) {
            iNumberOfLeadingZeros2 ^= i3 << ((32 - Integer.numberOfLeadingZeros(iNumberOfLeadingZeros2)) - i4);
        }
        return iNumberOfLeadingZeros2;
    }

    public static final Object l0(Object obj) {
        if (obj == null || obj.equals(JSONObject.NULL)) {
            return null;
        }
        if (obj instanceof JSONObject) {
            return x20.W((JSONObject) obj);
        }
        return obj instanceof JSONArray ? x20.U((JSONArray) obj) : obj;
    }

    public static void m(String str, boolean z) {
        if (z) {
            return;
        }
        zg0.p(str);
    }

    public static String m0(List list) {
        if (list.isEmpty()) {
            return "list is empty";
        }
        StringBuilder sb = new StringBuilder("\n{\n ");
        for (Object obj : list) {
            if (obj instanceof List) {
                sb.append(m0((List) obj));
            } else {
                sb.append(String.valueOf(obj));
                sb.append(" ,\n ");
            }
        }
        sb.append("}");
        return sb.toString();
    }

    public static void n() throws GlUtil$GlException {
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                break;
            }
            if (z) {
                sb.append('\n');
            }
            sb.append("glError: ");
            sb.append(GLU.gluErrorString(iGlGetError));
            z = true;
        }
        if (z) {
            throw new GlUtil$GlException(sb.toString());
        }
    }

    public static final Object n0(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof List) {
            return x20.S((List) obj);
        }
        return obj instanceof Map ? x20.T((Map) obj) : obj;
    }

    public static void o(String str, boolean z) throws GlUtil$GlException {
        if (!z) {
            throw new GlUtil$GlException(str);
        }
    }

    public static Activity o0(Context context) {
        if (context != null && (context instanceof ContextWrapper)) {
            return context instanceof Activity ? (Activity) context : o0(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static void p(Object obj) {
        q(obj, "Argument must not be null");
    }

    public static int p0(List list, InputStream inputStream, a36 a36Var) throws IOException {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new com.bumptech.glide.load.resource.bitmap.a(inputStream, a36Var);
        }
        inputStream.mark(5242880);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            try {
                int iA = ((ms4) list.get(i2)).a(inputStream, a36Var);
                inputStream.reset();
                if (iA != -1) {
                    return iA;
                }
            } catch (Throwable th) {
                inputStream.reset();
                throw th;
            }
        }
        return -1;
    }

    public static void q(Object obj, String str) {
        if (obj != null) {
            return;
        }
        j2b.o(str);
    }

    public static Context q0(Context context) {
        if ((context instanceof FragmentActivity) || (context instanceof Activity) || !(context instanceof ContextWrapper)) {
            return context;
        }
        ContextWrapper contextWrapper = (ContextWrapper) context;
        return contextWrapper.getBaseContext().getApplicationContext() != null ? q0(contextWrapper.getBaseContext()) : context;
    }

    public static final long r(long j, long j2) {
        xd1 xd1VarE = kd1.e(j2);
        xd1VarE.getClass();
        if (!xd1VarE.equals(kd1.e(j))) {
            mna mnaVarQ = mq5.q(kd1.e(j), xd1VarE, 2);
            float[] fArr = {kd1.g(j), kd1.f(j), kd1.d(j), kd1.c(j)};
            mnaVarQ.S(fArr);
            j = a(fArr[0], fArr[1], fArr[2], fArr[3], xd1VarE);
        }
        float fC = kd1.c(j2);
        float fC2 = kd1.c(j);
        float f2 = 1.0f - fC2;
        float f3 = (fC * f2) + fC2;
        return a(f3 == 0.0f ? 0.0f : (((kd1.g(j2) * fC) * f2) + (kd1.g(j) * fC2)) / f3, f3 == 0.0f ? 0.0f : (((kd1.f(j2) * fC) * f2) + (kd1.f(j) * fC2)) / f3, f3 != 0.0f ? (((kd1.d(j2) * fC) * f2) + (kd1.d(j) * fC2)) / f3 : 0.0f, f3, kd1.e(j2));
    }

    public static ImageHeaderParser$ImageType r0(List list, InputStream inputStream, a36 a36Var) throws IOException {
        if (inputStream == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new com.bumptech.glide.load.resource.bitmap.a(inputStream, a36Var);
        }
        inputStream.mark(5242880);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            try {
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeC = ((ms4) list.get(i2)).c(inputStream);
                inputStream.reset();
                if (imageHeaderParser$ImageTypeC != ImageHeaderParser$ImageType.UNKNOWN) {
                    return imageHeaderParser$ImageTypeC;
                }
            } catch (Throwable th) {
                inputStream.reset();
                throw th;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    public static ObjectAnimator s(View view, wja wjaVar, int i2, int i3, float f2, float f3, float f4, float f5, TimeInterpolator timeInterpolator, Visibility visibility) {
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) wjaVar.b.getTag(R.id.transition_position);
        if (iArr != null) {
            f2 = (iArr[0] - i2) + translationX;
            f3 = (iArr[1] - i3) + translationY;
        }
        view.setTranslationX(f2);
        view.setTranslationY(f3);
        if (f2 == f4 && f3 == f5) {
            return null;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f2, f4), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f3, f5));
        xja xjaVar = new xja(view, wjaVar.b, translationX, translationY);
        visibility.a(xjaVar);
        objectAnimatorOfPropertyValuesHolder.addListener(xjaVar);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(timeInterpolator);
        return objectAnimatorOfPropertyValuesHolder;
    }

    public static ImageHeaderParser$ImageType s0(List list, ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            try {
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeD = ((ms4) list.get(i2)).d(byteBuffer);
                AtomicReference atomicReference = hv0.a;
                if (imageHeaderParser$ImageTypeD != ImageHeaderParser$ImageType.UNKNOWN) {
                    return imageHeaderParser$ImageTypeD;
                }
            } catch (Throwable th) {
                AtomicReference atomicReference2 = hv0.a;
                throw th;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    public static FloatBuffer t(float[] fArr) {
        return (FloatBuffer) ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr).flip();
    }

    public static final String t0(String str) {
        boolean zB;
        Boolean bool = null;
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str.length() == 0) {
            zB = false;
        } else {
            try {
                new URL(str);
                bool = Boolean.TRUE;
            } catch (Throwable unused) {
            }
            zB = Intrinsics.b(bool, Boolean.TRUE);
        }
        if (zB) {
            return str;
        }
        try {
            return URLDecoder.decode(str, C.UTF8_NAME);
        } catch (UnsupportedEncodingException | IllegalArgumentException unused2) {
            return str;
        }
    }

    public static int u(int i2, byte[] bArr, int i3, int i4, g45 g45Var, gy gyVar) {
        eq0 eq0Var = (eq0) g45Var;
        int iC0 = c0(bArr, i3, gyVar);
        eq0Var.addBoolean(gyVar.b != 0);
        while (iC0 < i4) {
            int iA0 = a0(bArr, iC0, gyVar);
            if (i2 != gyVar.a) {
                break;
            }
            iC0 = c0(bArr, iA0, gyVar);
            eq0Var.addBoolean(gyVar.b != 0);
        }
        return iC0;
    }

    public static final void u0(b1 b1Var, String str) {
        b1Var.p(b1Var.b - 1, "Trailing comma before the end of JSON ".concat(str), "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingComma = true' in 'Json {}' builder to support them.");
        throw null;
    }

    public static int v(byte[] bArr, int i2, gy gyVar) throws InvalidProtocolBufferException {
        int iA0 = a0(bArr, i2, gyVar);
        int i3 = gyVar.a;
        if (i3 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i3 > bArr.length - iA0) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        if (i3 == 0) {
            gyVar.c = ByteString.EMPTY;
            return iA0;
        }
        gyVar.c = ByteString.copyFrom(bArr, iA0, i3);
        return iA0 + i3;
    }

    public static boolean v0(int i2) {
        return i2 == -1;
    }

    public static int w(int i2, byte[] bArr, int i3, int i4, g45 g45Var, gy gyVar) throws InvalidProtocolBufferException {
        int iA0 = a0(bArr, i3, gyVar);
        int i5 = gyVar.a;
        if (i5 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i5 > bArr.length - iA0) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        if (i5 == 0) {
            g45Var.add(ByteString.EMPTY);
        } else {
            g45Var.add(ByteString.copyFrom(bArr, iA0, i5));
            iA0 += i5;
        }
        while (iA0 < i4) {
            int iA1 = a0(bArr, iA0, gyVar);
            if (i2 != gyVar.a) {
                break;
            }
            iA0 = a0(bArr, iA1, gyVar);
            int i6 = gyVar.a;
            if (i6 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i6 > bArr.length - iA0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i6 == 0) {
                g45Var.add(ByteString.EMPTY);
            } else {
                g45Var.add(ByteString.copyFrom(bArr, iA0, i6));
                iA0 += i6;
            }
        }
        return iA0;
    }

    public static boolean w0(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    public static double x(int i2, byte[] bArr) {
        return Double.longBitsToDouble(B(i2, bArr));
    }

    public static final float x0(long j) {
        xd1 xd1VarE = kd1.e(j);
        if (!gf8.t(xd1VarE.b, 12884901888L)) {
            kd4.g(gf8.U(xd1VarE.b), "The specified color must be encoded in an RGB color space. The supplied color space is ");
            return 0.0f;
        }
        Function1 function1 = ((b) xd1VarE).n;
        double dDoubleValue = ((Number) function1.invoke(Double.valueOf(kd1.g(j)))).doubleValue();
        float fDoubleValue = (float) ((((Number) function1.invoke(Double.valueOf(kd1.d(j)))).doubleValue() * 0.0722d) + (((Number) function1.invoke(Double.valueOf(kd1.f(j)))).doubleValue() * 0.7152d) + (dDoubleValue * 0.2126d));
        if (fDoubleValue <= 0.0f) {
            return 0.0f;
        }
        if (fDoubleValue >= 1.0f) {
            return 1.0f;
        }
        return fDoubleValue;
    }

    public static int y(int i2, byte[] bArr, int i3, int i4, g45 g45Var, gy gyVar) {
        xx2 xx2Var = (xx2) g45Var;
        xx2Var.addDouble(x(i3, bArr));
        int i5 = i3 + 8;
        while (i5 < i4) {
            int iA0 = a0(bArr, i5, gyVar);
            if (i2 != gyVar.a) {
                break;
            }
            xx2Var.addDouble(Double.longBitsToDouble(B(iA0, bArr)));
            i5 = iA0 + 8;
        }
        return i5;
    }

    public static int y0(Object obj, p69 p69Var, byte[] bArr, int i2, int i3, int i4, gy gyVar) throws InvalidProtocolBufferException {
        p pVar = (p) p69Var;
        int i5 = gyVar.d + 1;
        gyVar.d = i5;
        if (i5 >= 100) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        int iG = pVar.G(obj, bArr, i2, i3, i4, gyVar);
        gyVar.d--;
        gyVar.c = obj;
        return iG;
    }

    public static int z(int i2, byte[] bArr) {
        return ((bArr[i2 + 3] & 255) << 24) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
    }

    public static int z0(Object obj, p69 p69Var, byte[] bArr, int i2, int i3, gy gyVar) throws InvalidProtocolBufferException {
        int iZ = i2 + 1;
        int i4 = bArr[i2];
        if (i4 < 0) {
            iZ = Z(i4, bArr, iZ, gyVar);
            i4 = gyVar.a;
        }
        int i5 = iZ;
        if (i4 < 0 || i4 > i3 - i5) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i6 = gyVar.d + 1;
        gyVar.d = i6;
        if (i6 >= 100) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        int i7 = i5 + i4;
        p69Var.g(obj, bArr, i5, i7, gyVar);
        gyVar.d--;
        gyVar.c = obj;
        return i7;
    }
}
