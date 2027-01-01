package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.util.Base64;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.e;
import androidx.compose.ui.platform.i;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s;
import androidx.recyclerview.widget.v;
import androidx.transition.Transition;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.crazymaple.common.base.AppConfig;
import com.explorestack.protobuf.ListValue;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Timestamp;
import com.explorestack.protobuf.Value;
import com.explorestack.protobuf.adcom.Ad;
import com.explorestack.protobuf.adcom.EventType;
import com.facebook.drawee.components.DraweeEventTracker$Event;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.PictureInPictureConfig;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.hall.LandingPageActivity;
import com.newleaf.app.android.victor.hall.bean.LandingPageInfo;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.util.ValueAnimatorSet$PlayMode;
import com.newleaf.app.android.victor.util.p;
import io.bidmachine.AdContentType;
import io.bidmachine.BannerAdSize;
import io.bidmachine.MediaAssetType;
import io.bidmachine.TrackEventType;
import io.bidmachine.internal.l;
import io.bidmachine.protobuf.Waterfall;
import io.bidmachine.protobuf.sdk.AdFormat;
import io.bidmachine.util.gradient.GradientDrawable$Orientation;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import jp.wasabeef.glide.transformations.CropCircleWithBorderTransformation;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class lb0 implements a6b {
    public static ExecutorService a;
    public static final Continuation[] b = new Continuation[0];
    public static final int[] c = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};
    public static final ck6 d = new ck6(15);
    public static final String[] e = {"android:visibilityPropagation:visibility", "android:visibilityPropagation:center"};

    public static float A(int i2, String[] strArr) {
        float f = Float.parseFloat(strArr[i2]);
        if (f >= 0.0f && f <= 1.0f) {
            return f;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f);
    }

    public static int B(int i2, int i3) {
        for (int i4 = 1; i4 <= 2; i4++) {
            int i5 = (i2 + i4) % 3;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 != 2 || (i3 & 2) == 0) {
                    }
                } else if ((i3 & 1) == 0) {
                }
            }
            return i5;
        }
        return i2;
    }

    public static int D(wja wjaVar, int i2) {
        int[] iArr;
        if (wjaVar == null || (iArr = (int[]) wjaVar.a.get("android:visibilityPropagation:center")) == null) {
            return -1;
        }
        return iArr[i2];
    }

    public static boolean E() {
        boolean zEquals;
        PictureInPictureConfig pip_config;
        Lazy lazy = gx.a;
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            Method method = cls.getMethod("getOsBrand", null);
            method.getClass();
            zEquals = "harmony".equals(method.invoke(cls, null));
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            zEquals = false;
        }
        if (zEquals || Build.VERSION.SDK_INT < 31 || (pip_config = k.k.r().getPip_config()) == null || !pip_config.getEnable() || xxa.a.U()) {
            return false;
        }
        return AppConfig.INSTANCE.getApplication().getPackageManager().hasSystemFeature("android.software.picture_in_picture");
    }

    public static int F(Object... objArr) {
        return Objects.hash(objArr);
    }

    public static boolean G(int i2) {
        if (i2 == 0) {
            return false;
        }
        ThreadLocal threadLocal = ce1.a;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr == null) {
            dArr = new double[3];
            threadLocal.set(dArr);
        }
        int iRed = Color.red(i2);
        int iGreen = Color.green(i2);
        int iBlue = Color.blue(i2);
        if (dArr.length != 3) {
            zg0.p("outXyz must have a length of 3.");
            return false;
        }
        double d2 = ((double) iRed) / 255.0d;
        double dPow = d2 < 0.04045d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
        double d3 = ((double) iGreen) / 255.0d;
        double dPow2 = d3 < 0.04045d ? d3 / 12.92d : Math.pow((d3 + 0.055d) / 1.055d, 2.4d);
        double d4 = ((double) iBlue) / 255.0d;
        double dPow3 = d4 < 0.04045d ? d4 / 12.92d : Math.pow((d4 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.1805d * dPow3) + (0.3576d * dPow2) + (0.4124d * dPow)) * 100.0d;
        double d5 = ((0.0722d * dPow3) + (0.7152d * dPow2) + (0.2126d * dPow)) * 100.0d;
        dArr[1] = d5;
        dArr[2] = ((dPow3 * 0.9505d) + (dPow2 * 0.1192d) + (dPow * 0.0193d)) * 100.0d;
        return d5 / 100.0d > 0.5d;
    }

    public static boolean H(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    public static boolean I(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }

    public static void J(Activity activity, LandingPageInfo landingPageInfo) {
        activity.getClass();
        landingPageInfo.getClass();
        Intent intent = new Intent(activity, (Class<?>) LandingPageActivity.class);
        intent.putExtra("info", landingPageInfo);
        activity.startActivity(intent);
    }

    public static int K(float f, int i2, int i3) {
        return ce1.c(ce1.e(i3, Math.round(Color.alpha(i3) * f)), i2);
    }

    public static final void L(AppCompatTextView appCompatTextView, String str) {
        appCompatTextView.getClass();
        str.getClass();
        try {
            appCompatTextView.getLayoutParams().width = ((int) appCompatTextView.getPaint().measureText(str)) + appCompatTextView.getPaddingLeft() + appCompatTextView.getPaddingRight() + z69.a(0.25f);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static final Timestamp M(long j) {
        Timestamp timestampBuild = Timestamp.newBuilder().setSeconds(j / 1000).setNanos(((int) (j % 1000)) * 1000000).build();
        timestampBuild.getClass();
        return timestampBuild;
    }

    public static void N(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
        }
    }

    public static void Q(Spannable spannable, TextView textView) {
        spannable.getClass();
        Object[] spans = spannable.getSpans(0, spannable.length(), caa.class);
        spans.getClass();
        for (Object obj : spans) {
            caa caaVar = (caa) obj;
            pt ptVar = ((t34) caaVar).k;
            ((e13) ptVar.c).a(DraweeEventTracker$Event.ON_HOLDER_ATTACH);
            ptVar.e = true;
            ptVar.d();
            ((t34) caaVar).g = textView;
        }
    }

    public static final void R(EnumMap enumMap, List list) {
        enumMap.getClass();
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Ad.Event event = (Ad.Event) it.next();
            TrackEventType trackEventTypeFromNumber = event.getType() == EventType.EVENT_TYPE_IMPRESSION ? TrackEventType.Show : TrackEventType.fromNumber(event.getTypeValue());
            if (trackEventTypeFromNumber != null) {
                c(enumMap, trackEventTypeFromNumber, event.getUrl());
            }
        }
    }

    public static void S(Object obj, String str) {
        if (obj != null) {
            return;
        }
        j2b.o(str);
    }

    public static int T(Context context, int i2, int i3) {
        TypedValue typedValueZ = tv.Z(i2, context);
        return (typedValueZ == null || typedValueZ.type != 16) ? i3 : typedValueZ.data;
    }

    public static TimeInterpolator U(Context context, int i2, TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i2, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type != 3) {
            zg0.p("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
            return null;
        }
        String strValueOf = String.valueOf(typedValue.string);
        if (!I(strValueOf, "cubic-bezier") && !I(strValueOf, MBridgeConstans.DYNAMIC_VIEW_WX_PATH)) {
            return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
        }
        if (I(strValueOf, "cubic-bezier")) {
            String[] strArrSplit = strValueOf.substring(13, strValueOf.length() - 1).split(",");
            if (strArrSplit.length == 4) {
                return zl7.b(A(0, strArrSplit), A(1, strArrSplit), A(2, strArrSplit), A(3, strArrSplit));
            }
            ho3.f(strArrSplit.length, "Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: ");
            return null;
        }
        if (!I(strValueOf, MBridgeConstans.DYNAMIC_VIEW_WX_PATH)) {
            zg0.p("Invalid motion easing type: ".concat(strValueOf));
            return null;
        }
        String strD = jl5.d(1, 5, strValueOf);
        Path path = new Path();
        try {
            xm7.b(n39.h(strD), path);
            return zl7.c(path);
        } catch (RuntimeException e2) {
            x7c.o("Error in parsing ".concat(strD), e2);
            return null;
        }
    }

    public static final Timestamp V(long j) {
        Timestamp timestampBuild = Timestamp.newBuilder().setSeconds(j).setNanos(0).build();
        timestampBuild.getClass();
        return timestampBuild;
    }

    public static final void W(TextView textView, int i2) {
        textView.getClass();
        try {
            textView.setText((i2 == 3 || i2 == 4) ? pq1.getString(textView.getContext(), R.string.read) : pq1.getString(textView.getContext(), R.string.play));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static final void X(ImageView imageView, boolean z) {
        imageView.getClass();
        if (z) {
            imageView.setImageResource(R.drawable.icon_item_video_collect);
            imageView.setContentDescription(imageView.getContext().getString(R.string.description_un_collect));
        } else {
            imageView.setImageResource(R.drawable.icon_item_video_collect_empty);
            imageView.setContentDescription(imageView.getContext().getString(R.string.description_collect));
        }
    }

    public static final void Y(RecyclerView recyclerView, s sVar) {
        recyclerView.getClass();
        sVar.getClass();
        try {
            Object tag = recyclerView.getTag(R.id.key_tag_decoration);
            if (tag instanceof s) {
                recyclerView.removeItemDecoration((s) tag);
            }
            recyclerView.setTag(R.id.key_tag_decoration, sVar);
            recyclerView.addItemDecoration(sVar);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void Z(TextView textView, String str, int i2) {
        nu8 request;
        nu8 request2;
        textView.getClass();
        Object tag = textView.getTag(R.id.key_loading_image);
        if ((tag instanceof q7a) && (request2 = ((q7a) tag).getRequest()) != null) {
            request2.clear();
        }
        Object tag2 = textView.getTag(R.id.key_loading_image_def);
        if ((tag2 instanceof q7a) && (request = ((q7a) tag2).getRequest()) != null) {
            request.clear();
        }
        Context context = textView.getContext();
        context.getClass();
        Activity activityB = a.b(context);
        if (activityB == null || activityB.isDestroyed()) {
            return;
        }
        o94 o94VarY = ((o94) ((p94) com.bumptech.glide.a.e(textView)).w(Integer.valueOf(R.drawable.icon_default_head)).t(i2, i2)).Y(new t8b(textView, 0));
        q7a y58Var = new y58(o94VarY.t);
        Executor executor = lu0.g;
        o94VarY.L(y58Var, null, o94VarY, executor);
        textView.setTag(R.id.key_loading_image_def, y58Var);
        o94 o94VarY2 = ((o94) ((p94) com.bumptech.glide.a.e(textView)).x(str).V(new rv8().h(pv2.d)).t(i2, i2)).a0(new m31(), new CropCircleWithBorderTransformation(0, ji1.g(R.color.transparent))).Y(new t8b(textView, 1));
        q7a y58Var2 = new y58(o94VarY2.t);
        o94VarY2.L(y58Var2, null, o94VarY2, executor);
        textView.setTag(R.id.key_loading_image, y58Var2);
    }

    public static final cm a() {
        return new cm(new Path());
    }

    public static final void a0(TextView textView, int i2, long j, long j2) {
        textView.getClass();
        if (!xxa.a.m0()) {
            textView.setVisibility(0);
            w34.L(textView, (i2 == 3 || i2 == 4) ? R.drawable.icon_reading_count : R.drawable.icon_play_count, ji1.x() ? 3 : 1);
            textView.setText(mq5.R(j));
        } else {
            if (j2 <= 0) {
                textView.setVisibility(8);
                return;
            }
            textView.setVisibility(0);
            w34.L(textView, R.drawable.icon_white_hot, ji1.x() ? 3 : 1);
            textView.setText(mq5.R(j2));
        }
    }

    public static final l b(Context context, h5c h5cVar, RelativeLayout relativeLayout) {
        WeakReference weakReference;
        View view;
        context.getClass();
        h5cVar.getClass();
        relativeLayout.getClass();
        l lVar = new l(context.getApplicationContext());
        String str = h5cVar.a;
        Locale locale = Locale.getDefault();
        locale.getClass();
        String upperCase = str.toUpperCase(locale);
        upperCase.getClass();
        lVar.setText(upperCase);
        lVar.setPadding(0, 0, 0, 0);
        lVar.setBackground(new io.bidmachine.util.gradient.a(GradientDrawable$Orientation.TOP_BOTTOM, new int[]{0, Color.argb(150, 0, 0, 0)}));
        lVar.setTextColor(-1);
        lVar.setLetterSpacing(0.0f);
        lVar.setLineSpacing(0.0f, 1.0f);
        lVar.setIncludeFontPadding(false);
        try {
            lVar.setTypeface(Typeface.create("sans-serif-light", 0));
            Unit unit = Unit.a;
        } catch (Throwable unused) {
        }
        float f = h5cVar.b;
        n5c n5cVar = lVar.g;
        if (n5cVar != null && (weakReference = n5cVar.c) != null && (view = (View) weakReference.get()) != null) {
            view.removeOnLayoutChangeListener(n5cVar);
        }
        lVar.g = null;
        n5c n5cVar2 = new n5c(lVar, f);
        n5cVar2.c = new WeakReference(relativeLayout);
        relativeLayout.addOnLayoutChangeListener(n5cVar2);
        lVar.g = n5cVar2;
        return lVar;
    }

    public static final void b0(TextView textView, int i2, long j, long j2) {
        textView.getClass();
        if (!xxa.a.m0()) {
            textView.setVisibility(0);
            w34.L(textView, (i2 == 3 || i2 == 4) ? R.drawable.icon_reading_count : R.drawable.icon_play_count_v2, ji1.x() ? 3 : 1);
            eba.f(textView, null);
            textView.setText(mq5.R(j));
            return;
        }
        if (j2 <= 0) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        w34.L(textView, R.drawable.ic_hall_hot_v2, ji1.x() ? 3 : 1);
        eba.f(textView, ColorStateList.valueOf(pq1.getColor(textView.getContext(), R.color.rs_texticon_fixed_primary)));
        textView.setText(mq5.R(j2));
    }

    public static final void c(Map map, TrackEventType trackEventType, String str) {
        map.getClass();
        trackEventType.getClass();
        if (str == null || str.length() == 0) {
            return;
        }
        Object arrayList = map.get(trackEventType);
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            map.put(trackEventType, arrayList);
        }
        ((List) arrayList).add(str);
    }

    public static void c0(FragmentActivity fragmentActivity, String str, Function0 function0, Function0 function1) {
        fragmentActivity.getClass();
        lt8.a.A0("show", str);
        int i2 = str.equals("back") ? R.string.v_pip_dialog_permission_content : R.string.v_pip_dialog_permission_switch_content;
        wh1 wh1Var = new wh1(fragmentActivity);
        wh1Var.m = pq1.getString(fragmentActivity, R.string.v_pip_open);
        wh1Var.l = pq1.getString(fragmentActivity, i2);
        wh1Var.k = pq1.getString(fragmentActivity, R.string.v_pip_dialog_permission_btn_left);
        wh1Var.j = pq1.getString(fragmentActivity, R.string.v_pip_dialog_permission_btn_right);
        wh1Var.s = false;
        wh1Var.u = 20.0f;
        wh1Var.v = 14.0f;
        wh1Var.f4495h = new cd(str, fragmentActivity, function0);
        wh1Var.f4496i = new hf6(3, str, function1);
        wh1Var.setCancelable(false);
        wh1Var.setCanceledOnTouchOutside(false);
        wh1Var.show();
    }

    public static final void d(final AppCompatTextView appCompatTextView, float f, float f2, int i2) {
        appCompatTextView.getClass();
        if (appCompatTextView.getMaxLines() <= 0) {
            return;
        }
        final float fApplyDimension = TypedValue.applyDimension(i2, f2, appCompatTextView.getResources().getDisplayMetrics());
        final float fApplyDimension2 = TypedValue.applyDimension(i2, f, appCompatTextView.getResources().getDisplayMetrics());
        if (((int) fApplyDimension2) <= ((int) fApplyDimension)) {
            return;
        }
        CharSequence text = appCompatTextView.getText();
        final String string = text != null ? text.toString() : null;
        if (string == null) {
            string = "";
        }
        appCompatTextView.post(new Runnable() { // from class: p8b
            @Override // java.lang.Runnable
            public final void run() {
                Layout layout;
                int lineCount;
                AppCompatTextView appCompatTextView2 = appCompatTextView;
                CharSequence text2 = appCompatTextView2.getText();
                String string2 = text2 != null ? text2.toString() : null;
                if (string2 == null) {
                    string2 = "";
                }
                if (string2.equals(string) && (layout = appCompatTextView2.getLayout()) != null && (lineCount = layout.getLineCount() - 1) >= 0 && layout.getEllipsisCount(lineCount) > 0) {
                    r34.H(appCompatTextView2, (int) fApplyDimension, (int) fApplyDimension2);
                }
            }
        });
    }

    public static final Object d0(qr5 qr5Var, Lifecycle$State lifecycle$State, boolean z, yg4 yg4Var, Function0 function0, Continuation continuation) {
        int i2 = 1;
        zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        jq7 jq7Var = new jq7(lifecycle$State, qr5Var, zz0Var, function0, 1);
        if (z) {
            yg4Var.d(EmptyCoroutineContext.INSTANCE, new gub(qr5Var, jq7Var, 0));
        } else {
            qr5Var.a(jq7Var);
        }
        zz0Var.y(new ez2(yg4Var, i2, qr5Var, jq7Var));
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS;
    }

    public static final void e(AppCompatTextView appCompatTextView, int i2) {
        appCompatTextView.getClass();
        d(appCompatTextView, appCompatTextView.getResources().getDimension(i2), appCompatTextView.getResources().getDimension(R.dimen.rs_caption_regular_text_size), 0);
    }

    public static final HashMap e0(Struct struct) {
        Object objF0;
        if (struct == null || struct.getFieldsCount() <= 0) {
            return null;
        }
        HashMap map = new HashMap();
        Map<String, Value> fieldsMap = struct.getFieldsMap();
        fieldsMap.getClass();
        for (Map.Entry<String, Value> entry : fieldsMap.entrySet()) {
            String key = entry.getKey();
            Value value = entry.getValue();
            key.getClass();
            if (key.length() != 0 && (objF0 = f0(value)) != null) {
                map.put(key, objF0);
            }
        }
        return map;
    }

    public static final bm6 f(bm6 bm6Var, long j, zg9 zg9Var) {
        bm6Var.getClass();
        zg9Var.getClass();
        return bm6Var.w(new jb0(new kd1(j), null, zg9Var, i.a, 6));
    }

    public static final Object f0(Value value) {
        ListValue listValue;
        if (value == null) {
            return null;
        }
        Value.KindCase kindCase = value.getKindCase();
        int i2 = kindCase == null ? -1 : db8.$EnumSwitchMapping$0[kindCase.ordinal()];
        if (i2 == 1) {
            return Double.valueOf(value.getNumberValue());
        }
        if (i2 == 2) {
            return value.getStringValue();
        }
        if (i2 == 3) {
            return Boolean.valueOf(value.getBoolValue());
        }
        if (i2 == 4) {
            return e0(value.getStructValue());
        }
        if (i2 != 5 || (listValue = value.getListValue()) == null || listValue.getValuesCount() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        List<Value> valuesList = listValue.getValuesList();
        valuesList.getClass();
        Iterator<T> it = valuesList.iterator();
        while (it.hasNext()) {
            Object objF0 = f0((Value) it.next());
            if (objF0 != null) {
                arrayList.add(objF0);
            }
        }
        return arrayList;
    }

    public static void g(View view) {
        int i2 = R.id.tv_btn1;
        if (((AppCompatTextView) qhc.z(R.id.tv_btn1, view)) != null) {
            i2 = R.id.tv_btn2;
            if (((AppCompatTextView) qhc.z(R.id.tv_btn2, view)) != null) {
                return;
            }
        }
        j2b.o("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0063  */
    public static final yo7 g0(rb8[] rb8VarArr, yo7 yo7Var, yo7 yo7Var2) {
        Object obj;
        Object bw9Var;
        Object obj2;
        yo7 yo7Var3 = yo7.g;
        xo7 xo7Var = new xo7(yo7Var3);
        xo7Var.g = yo7Var3;
        for (rb8 rb8Var : rb8VarArr) {
            pb8 pb8Var = rb8Var.a;
            boolean z = rb8Var.b;
            Object obj3 = rb8Var.e;
            boolean z2 = rb8Var.d;
            if (rb8Var.f || !yo7Var.containsKey(pb8Var)) {
                lza lzaVar = (lza) yo7Var2.get(pb8Var);
                if (lzaVar instanceof n43) {
                    if (z2) {
                        n43 n43Var = (n43) lzaVar;
                        ParcelableSnapshotMutableState parcelableSnapshotMutableState = n43Var.a;
                        if (z) {
                            obj2 = null;
                        } else {
                            if (obj3 == null) {
                                iw6.p("Unexpected form of a provided value");
                                throw null;
                            }
                            obj2 = obj3;
                        }
                        parcelableSnapshotMutableState.setValue(obj2);
                        bw9Var = n43Var;
                    } else {
                        bw9Var = null;
                    }
                } else if (!(lzaVar instanceof bw9) || ((!z && obj3 == null) || z2)) {
                    bw9Var = null;
                } else {
                    if (z) {
                        obj = null;
                    } else {
                        if (obj3 == null) {
                            iw6.p("Unexpected form of a provided value");
                            throw null;
                        }
                        obj = obj3;
                    }
                    bw9 bw9Var2 = (bw9) lzaVar;
                    boolean zB = Intrinsics.b(obj, bw9Var2.a);
                    bw9Var = bw9Var2;
                    if (!zB) {
                        bw9Var = null;
                    }
                }
                if (bw9Var == null) {
                    if (z2) {
                        gp9 gp9Var = rb8Var.c;
                        if (gp9Var == null) {
                            gp9Var = ck6.e;
                        }
                        bw9Var = new n43(e.f(obj3, gp9Var));
                    } else {
                        if (z) {
                            obj3 = null;
                        } else if (obj3 == null) {
                            iw6.p("Unexpected form of a provided value");
                            throw null;
                        }
                        bw9Var = new bw9(obj3);
                    }
                }
                xo7Var.put(pb8Var, bw9Var);
            }
        }
        return xo7Var.i();
    }

    public static final void h(RecyclerView recyclerView) {
        recyclerView.getClass();
        int itemDecorationCount = recyclerView.getItemDecorationCount();
        while (true) {
            itemDecorationCount--;
            if (-1 >= itemDecorationCount) {
                return;
            } else {
                recyclerView.removeItemDecorationAt(itemDecorationCount);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x016c A[Catch: all -> 0x0169, TRY_ENTER, TryCatch #3 {all -> 0x0169, blocks: (B:94:0x0148, B:96:0x0154, B:107:0x016c, B:108:0x0171), top: B:257:0x0148 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x017b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x017d A[Catch: IllegalStateException -> 0x0163, IOException -> 0x0165, FileNotFoundException -> 0x0167, TRY_LEAVE, TryCatch #33 {FileNotFoundException -> 0x0167, IOException -> 0x0165, IllegalStateException -> 0x0163, blocks: (B:92:0x0140, B:97:0x015e, B:115:0x017d, B:113:0x017a, B:112:0x0177), top: B:299:0x0140 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0193  */
    /* JADX WARN: Code duplicated, block: B:132:0x01bd A[Catch: all -> 0x01cb, TRY_LEAVE, TryCatch #27 {all -> 0x01cb, blocks: (B:130:0x01b1, B:132:0x01bd, B:141:0x01ce), top: B:283:0x01b1 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x01ce A[Catch: all -> 0x01cb, TRY_ENTER, TRY_LEAVE, TryCatch #27 {all -> 0x01cb, blocks: (B:130:0x01b1, B:132:0x01bd, B:141:0x01ce), top: B:283:0x01b1 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:156:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:157:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:166:0x021b A[Catch: all -> 0x0259, TryCatch #35 {all -> 0x0259, blocks: (B:164:0x0215, B:166:0x021b, B:167:0x021f, B:169:0x0225), top: B:289:0x0215 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x0225 A[Catch: all -> 0x0259, TRY_LEAVE, TryCatch #35 {all -> 0x0259, blocks: (B:164:0x0215, B:166:0x021b, B:167:0x021f, B:169:0x0225), top: B:289:0x0215 }] */
    /* JADX WARN: Code duplicated, block: B:235:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:239:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:246:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:257:0x0148 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:0x0215 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:0x01fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:295:0x01ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:0x00e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:300:0x022a A[EDGE_INSN: B:300:0x022a->B:171:0x022a BREAK  A[LOOP:0: B:167:0x021f->B:301:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00eb A[Catch: all -> 0x0100, IllegalStateException -> 0x0103, IOException -> 0x0105, TRY_LEAVE, TryCatch #37 {IOException -> 0x0105, IllegalStateException -> 0x0103, blocks: (B:53:0x00e1, B:55:0x00eb, B:66:0x0107, B:67:0x010c), top: B:296:0x00e1, outer: #18 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0107 A[Catch: all -> 0x0100, IllegalStateException -> 0x0103, IOException -> 0x0105, TRY_ENTER, TryCatch #37 {IOException -> 0x0105, IllegalStateException -> 0x0103, blocks: (B:53:0x00e1, B:55:0x00eb, B:66:0x0107, B:67:0x010c), top: B:296:0x00e1, outer: #18 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0154 A[Catch: all -> 0x0169, TRY_LEAVE, TryCatch #3 {all -> 0x0169, blocks: (B:94:0x0148, B:96:0x0154, B:107:0x016c, B:108:0x0171), top: B:257:0x0148 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v23, types: [int] */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v48 */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v53 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v18 */
    public static void h0(Context context, Executor executor, p88 p88Var, boolean z) {
        boolean z2;
        ?? F;
        byte[] bArr;
        fi2[] fi2VarArrG;
        fi2[] fi2VarArr;
        p88 p88Var2;
        fi2[] fi2VarArr2;
        byte[] bArr2;
        ?? r7;
        byte[] bArr3;
        ?? r8;
        boolean z3;
        ByteArrayInputStream byteArrayInputStream;
        Throwable th;
        FileOutputStream fileOutputStream;
        Throwable th2;
        FileChannel channel;
        FileLock fileLockTryLock;
        byte[] bArr4;
        int i2;
        ?? r9;
        boolean z4;
        boolean z5;
        ?? r10;
        ByteArrayOutputStream byteArrayOutputStream;
        yh2 yh2Var;
        ?? r11;
        String str;
        FileInputStream fileInputStreamF;
        ?? r12;
        ?? r13;
        boolean z6;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long j = dataInputStream.readLong();
                            dataInputStream.close();
                            z6 = j == packageInfo.lastUpdateTime;
                            if (z6) {
                                p88Var.g(2, null);
                            }
                        } catch (Throwable th3) {
                            try {
                                dataInputStream.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (IOException unused) {
                        z6 = false;
                    }
                } else {
                    z6 = false;
                }
                if (z6) {
                    context.getPackageName();
                    z88.c(context, false);
                    return;
                }
            }
            context.getPackageName();
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            yh2 yh2Var2 = new yh2(assets, executor, p88Var, name, file2);
            byte[] bArr5 = (byte[]) yh2Var2.d;
            if (bArr5 != null) {
                if (!file2.exists()) {
                    try {
                        if (file2.createNewFile()) {
                            yh2Var2.a = true;
                            F = yh2Var2.f(assets, "dexopt/baseline.prof");
                            bArr = androidx.profileinstaller.a.a;
                            if (F != 0) {
                                if (Arrays.equals(bArr, tv.U(4, F))) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                fi2VarArrG = androidx.profileinstaller.a.g(F, tv.U(4, F), (String) yh2Var2.g);
                                F.close();
                                yh2Var2.f4631h = fi2VarArrG;
                            }
                            fi2VarArr = (fi2[]) yh2Var2.f4631h;
                            if (fi2VarArr != null) {
                                str = "dexopt/baseline.profm";
                                fileInputStreamF = yh2Var2.f(assets, "dexopt/baseline.profm");
                                r11 = str;
                                if (fileInputStreamF == null) {
                                    if (fileInputStreamF != null) {
                                        fileInputStreamF.close();
                                        r11 = str;
                                    }
                                    yh2Var = null;
                                    F = r11;
                                } else {
                                    if (Arrays.equals(androidx.profileinstaller.a.b, tv.U(4, fileInputStreamF))) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    byte[] bArrU = tv.U(4, fileInputStreamF);
                                    yh2Var2.f4631h = androidx.profileinstaller.a.d(fileInputStreamF, bArrU, bArr5, fi2VarArr);
                                    fileInputStreamF.close();
                                    yh2Var = yh2Var2;
                                    F = bArrU;
                                }
                                if (yh2Var != null) {
                                    yh2Var2 = yh2Var;
                                }
                            }
                            p88Var2 = (p88) yh2Var2.c;
                            fi2VarArr2 = (fi2[]) yh2Var2.f4631h;
                            bArr2 = (byte[]) yh2Var2.d;
                            r7 = F;
                            r7 = F;
                            if (fi2VarArr2 != null) {
                                z5 = yh2Var2.a;
                                if (z5) {
                                    j2b.h("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                    return;
                                }
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                byteArrayOutputStream.write(bArr);
                                byteArrayOutputStream.write(bArr2);
                                if (androidx.profileinstaller.a.i(byteArrayOutputStream, bArr2, fi2VarArr2)) {
                                    yh2Var2.e = byteArrayOutputStream.toByteArray();
                                    byteArrayOutputStream.close();
                                    r10 = byteArrayOutputStream;
                                    yh2Var2.f4631h = null;
                                    r7 = r10;
                                } else {
                                    p88Var2.g(5, null);
                                    yh2Var2.f4631h = null;
                                    byteArrayOutputStream.close();
                                    r7 = byteArrayOutputStream;
                                }
                            }
                            bArr3 = (byte[]) yh2Var2.e;
                            if (bArr3 != null) {
                                if (yh2Var2.a) {
                                    j2b.h("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                    return;
                                }
                                byteArrayInputStream = new ByteArrayInputStream(bArr3);
                                fileOutputStream = new FileOutputStream((File) yh2Var2.f);
                                channel = fileOutputStream.getChannel();
                                fileLockTryLock = channel.tryLock();
                                if (fileLockTryLock != null) {
                                    if (fileLockTryLock.isValid()) {
                                        bArr4 = new byte[512];
                                        while (true) {
                                            i2 = byteArrayInputStream.read(bArr4);
                                            if (i2 > 0) {
                                                break;
                                                break;
                                            }
                                            fileOutputStream.write(bArr4, 0, i2);
                                        }
                                        r9 = 1;
                                        yh2Var2.g(1, null);
                                        fileLockTryLock.close();
                                        channel.close();
                                        fileOutputStream.close();
                                        byteArrayInputStream.close();
                                        yh2Var2.e = null;
                                        yh2Var2.f4631h = null;
                                        z3 = true;
                                    }
                                }
                                throw new IOException("Unable to acquire a lock on the underlying file channel.");
                            }
                            z3 = false;
                            r9 = 1;
                            if (z3) {
                                N(packageInfo, filesDir);
                            }
                            z4 = z3;
                            r12 = r9;
                        } else {
                            yh2Var2.g(4, null);
                        }
                    } catch (IOException unused2) {
                        z2 = true;
                        yh2Var2.g(4, null);
                    }
                } else if (file2.canWrite()) {
                    yh2Var2.a = true;
                    try {
                        F = yh2Var2.f(assets, "dexopt/baseline.prof");
                    } catch (FileNotFoundException e2) {
                        p88Var.g(6, e2);
                        F = 0;
                    } catch (IOException e3) {
                        p88Var.g(7, e3);
                        F = 0;
                    }
                    bArr = androidx.profileinstaller.a.a;
                    try {
                        if (F != 0) {
                            try {
                                if (Arrays.equals(bArr, tv.U(4, F))) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                fi2VarArrG = androidx.profileinstaller.a.g(F, tv.U(4, F), (String) yh2Var2.g);
                                try {
                                    F.close();
                                } catch (IOException e4) {
                                    p88Var.g(7, e4);
                                }
                                yh2Var2.f4631h = fi2VarArrG;
                            } catch (IOException e5) {
                                p88Var.g(7, e5);
                                try {
                                    F.close();
                                } catch (IOException e6) {
                                    p88Var.g(7, e6);
                                }
                                fi2VarArrG = null;
                            } catch (IllegalStateException e7) {
                                p88Var.g(8, e7);
                                F.close();
                                fi2VarArrG = null;
                            }
                        }
                        fi2VarArr = (fi2[]) yh2Var2.f4631h;
                        if (fi2VarArr != null && ((F = Build.VERSION.SDK_INT) >= 31 || F == 24 || F == 25)) {
                            try {
                                str = "dexopt/baseline.profm";
                                fileInputStreamF = yh2Var2.f(assets, "dexopt/baseline.profm");
                                r11 = str;
                                if (fileInputStreamF == null) {
                                    try {
                                        if (Arrays.equals(androidx.profileinstaller.a.b, tv.U(4, fileInputStreamF))) {
                                            throw new IllegalStateException("Invalid magic");
                                        }
                                        byte[] bArrU2 = tv.U(4, fileInputStreamF);
                                        yh2Var2.f4631h = androidx.profileinstaller.a.d(fileInputStreamF, bArrU2, bArr5, fi2VarArr);
                                        fileInputStreamF.close();
                                        yh2Var = yh2Var2;
                                        F = bArrU2;
                                    } catch (Throwable th5) {
                                        try {
                                            fileInputStreamF.close();
                                            throw th5;
                                        } catch (Throwable th6) {
                                            th5.addSuppressed(th6);
                                            throw th5;
                                        }
                                    }
                                } else {
                                    if (fileInputStreamF != null) {
                                        fileInputStreamF.close();
                                        r11 = str;
                                    }
                                    yh2Var = null;
                                    F = r11;
                                }
                            } catch (FileNotFoundException e8) {
                                p88Var.g(9, e8);
                                r11 = F;
                            } catch (IOException e9) {
                                p88Var.g(7, e9);
                                r11 = F;
                            } catch (IllegalStateException e10) {
                                yh2Var2.f4631h = null;
                                p88Var.g(8, e10);
                                r11 = F;
                            }
                            if (yh2Var != null) {
                                yh2Var2 = yh2Var;
                            }
                        }
                        p88Var2 = (p88) yh2Var2.c;
                        fi2VarArr2 = (fi2[]) yh2Var2.f4631h;
                        bArr2 = (byte[]) yh2Var2.d;
                        r7 = F;
                        r7 = F;
                        if (fi2VarArr2 != null && bArr2 != null) {
                            z5 = yh2Var2.a;
                            if (z5) {
                                j2b.h("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                return;
                            }
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    byteArrayOutputStream.write(bArr);
                                    byteArrayOutputStream.write(bArr2);
                                    if (androidx.profileinstaller.a.i(byteArrayOutputStream, bArr2, fi2VarArr2)) {
                                        p88Var2.g(5, null);
                                        yh2Var2.f4631h = null;
                                        byteArrayOutputStream.close();
                                        r7 = byteArrayOutputStream;
                                    } else {
                                        yh2Var2.e = byteArrayOutputStream.toByteArray();
                                        byteArrayOutputStream.close();
                                        r10 = byteArrayOutputStream;
                                        yh2Var2.f4631h = null;
                                        r7 = r10;
                                    }
                                } catch (Throwable th7) {
                                    try {
                                        byteArrayOutputStream.close();
                                        throw th7;
                                    } catch (Throwable th8) {
                                        th7.addSuppressed(th8);
                                        throw th7;
                                    }
                                }
                            } catch (IOException e11) {
                                p88Var2.g(7, e11);
                                r10 = z5;
                            } catch (IllegalStateException e12) {
                                p88Var2.g(8, e12);
                                r10 = z5;
                            }
                        }
                        bArr3 = (byte[]) yh2Var2.e;
                        if (bArr3 != null) {
                            z3 = false;
                            r9 = 1;
                        } else {
                            try {
                                if (yh2Var2.a) {
                                    j2b.h("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                    return;
                                }
                                try {
                                    try {
                                        byteArrayInputStream = new ByteArrayInputStream(bArr3);
                                        try {
                                            try {
                                                fileOutputStream = new FileOutputStream((File) yh2Var2.f);
                                                try {
                                                    try {
                                                        channel = fileOutputStream.getChannel();
                                                        try {
                                                            fileLockTryLock = channel.tryLock();
                                                            try {
                                                                try {
                                                                    if (fileLockTryLock != null) {
                                                                        try {
                                                                            if (fileLockTryLock.isValid()) {
                                                                                bArr4 = new byte[512];
                                                                                while (true) {
                                                                                    i2 = byteArrayInputStream.read(bArr4);
                                                                                    if (i2 > 0) {
                                                                                        break;
                                                                                    } else {
                                                                                        fileOutputStream.write(bArr4, 0, i2);
                                                                                    }
                                                                                }
                                                                                r9 = 1;
                                                                                yh2Var2.g(1, null);
                                                                                fileLockTryLock.close();
                                                                                channel.close();
                                                                                fileOutputStream.close();
                                                                                byteArrayInputStream.close();
                                                                                yh2Var2.e = null;
                                                                                yh2Var2.f4631h = null;
                                                                                z3 = true;
                                                                            }
                                                                        } catch (Throwable th9) {
                                                                            th = th9;
                                                                            Throwable th10 = th;
                                                                            if (fileLockTryLock == null) {
                                                                                throw th10;
                                                                            }
                                                                            try {
                                                                                fileLockTryLock.close();
                                                                                throw th10;
                                                                            } catch (Throwable th11) {
                                                                                th10.addSuppressed(th11);
                                                                                throw th10;
                                                                            }
                                                                        }
                                                                    }
                                                                    throw new IOException("Unable to acquire a lock on the underlying file channel.");
                                                                } catch (Throwable th12) {
                                                                    th = th12;
                                                                    Throwable th13 = th;
                                                                    if (channel == null) {
                                                                        throw th13;
                                                                    }
                                                                    try {
                                                                        channel.close();
                                                                        throw th13;
                                                                    } catch (Throwable th14) {
                                                                        th13.addSuppressed(th14);
                                                                        throw th13;
                                                                    }
                                                                }
                                                            } catch (Throwable th15) {
                                                                th = th15;
                                                            }
                                                        } catch (Throwable th16) {
                                                            th = th16;
                                                        }
                                                    } catch (Throwable th17) {
                                                        th = th17;
                                                        th2 = th;
                                                        try {
                                                            fileOutputStream.close();
                                                            throw th2;
                                                        } catch (Throwable th18) {
                                                            th2.addSuppressed(th18);
                                                            throw th2;
                                                        }
                                                    }
                                                } catch (Throwable th19) {
                                                    th = th19;
                                                    th2 = th;
                                                    fileOutputStream.close();
                                                    throw th2;
                                                }
                                            } catch (Throwable th20) {
                                                th = th20;
                                                th = th;
                                                try {
                                                    byteArrayInputStream.close();
                                                    throw th;
                                                } catch (Throwable th21) {
                                                    th.addSuppressed(th21);
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th22) {
                                            th = th22;
                                            th = th;
                                            byteArrayInputStream.close();
                                            throw th;
                                        }
                                    } catch (FileNotFoundException e13) {
                                        e = e13;
                                        r7 = 1;
                                        yh2Var2.g(6, e);
                                        r8 = r7;
                                        yh2Var2.e = null;
                                        yh2Var2.f4631h = null;
                                        z3 = false;
                                        r9 = r8;
                                    } catch (IOException e14) {
                                        e = e14;
                                        r7 = 1;
                                        yh2Var2.g(7, e);
                                        r8 = r7;
                                        yh2Var2.e = null;
                                        yh2Var2.f4631h = null;
                                        z3 = false;
                                        r9 = r8;
                                    }
                                } catch (FileNotFoundException e15) {
                                    e = e15;
                                    yh2Var2.g(6, e);
                                    r8 = r7;
                                    yh2Var2.e = null;
                                    yh2Var2.f4631h = null;
                                    z3 = false;
                                    r9 = r8;
                                } catch (IOException e16) {
                                    e = e16;
                                    yh2Var2.g(7, e);
                                    r8 = r7;
                                    yh2Var2.e = null;
                                    yh2Var2.f4631h = null;
                                    z3 = false;
                                    r9 = r8;
                                }
                            } catch (Throwable th23) {
                                yh2Var2.e = null;
                                yh2Var2.f4631h = null;
                                throw th23;
                            }
                        }
                        if (z3) {
                            N(packageInfo, filesDir);
                        }
                        z4 = z3;
                        r12 = r9;
                    } catch (Throwable th24) {
                        try {
                            F.close();
                            throw th24;
                        } catch (IOException e17) {
                            p88Var.g(7, e17);
                            throw th24;
                        }
                    }
                } else {
                    yh2Var2.g(4, null);
                }
                if (z4 || !z) {
                    r13 = 0;
                } else {
                    r13 = r12;
                }
                z88.c(context, r13);
            }
            yh2Var2.g(3, Integer.valueOf(Build.VERSION.SDK_INT));
            z2 = true;
            z4 = false;
            r12 = z2;
            if (z4) {
                r13 = 0;
            } else {
                r13 = 0;
            }
            z88.c(context, r13);
        } catch (PackageManager.NameNotFoundException e18) {
            p88Var.g(7, e18);
            z88.c(context, false);
        }
    }

    public static zh4 i(zh4 zh4Var, zh4 zh4Var2) {
        yh4 yh4Var = new yh4();
        int size = zh4Var.size();
        for (int i2 = 0; i2 < size; i2++) {
            String strE = zh4Var.e(i2);
            String strL = zh4Var.l(i2);
            if ((!"Warning".equalsIgnoreCase(strE) || !d.y(strL, "1", false)) && (HttpHeaders.CONTENT_LENGTH.equalsIgnoreCase(strE) || HttpHeaders.CONTENT_ENCODING.equalsIgnoreCase(strE) || "Content-Type".equalsIgnoreCase(strE) || !H(strE) || zh4Var2.c(strE) == null)) {
                yh4Var.a(strE, strL);
            }
        }
        int size2 = zh4Var2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            String strE2 = zh4Var2.e(i3);
            if (!HttpHeaders.CONTENT_LENGTH.equalsIgnoreCase(strE2) && !HttpHeaders.CONTENT_ENCODING.equalsIgnoreCase(strE2) && !"Content-Type".equalsIgnoreCase(strE2) && H(strE2)) {
                yh4Var.a(strE2, zh4Var2.l(i3));
            }
        }
        return yh4Var.e();
    }

    public static int j(int i2, int i3) {
        return ce1.e(i2, (Color.alpha(i2) * i3) / 255);
    }

    public static int k(wp8 wp8Var, sh7 sh7Var, View view, View view2, v vVar, boolean z) {
        if (vVar.getChildCount() == 0 || wp8Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(vVar.getPosition(view) - vVar.getPosition(view2)) + 1;
        }
        return Math.min(sh7Var.l(), sh7Var.b(view2) - sh7Var.e(view));
    }

    public static int l(wp8 wp8Var, sh7 sh7Var, View view, View view2, v vVar, boolean z, boolean z2) {
        if (vVar.getChildCount() == 0 || wp8Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z2 ? Math.max(0, (wp8Var.b() - Math.max(vVar.getPosition(view), vVar.getPosition(view2))) - 1) : Math.max(0, Math.min(vVar.getPosition(view), vVar.getPosition(view2)));
        if (z) {
            return Math.round((iMax * (Math.abs(sh7Var.b(view2) - sh7Var.e(view)) / (Math.abs(vVar.getPosition(view) - vVar.getPosition(view2)) + 1))) + (sh7Var.k() - sh7Var.e(view)));
        }
        return iMax;
    }

    public static int m(wp8 wp8Var, sh7 sh7Var, View view, View view2, v vVar, boolean z) {
        if (vVar.getChildCount() == 0 || wp8Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return wp8Var.b();
        }
        return (int) (((sh7Var.b(view2) - sh7Var.e(view)) / (Math.abs(vVar.getPosition(view) - vVar.getPosition(view2)) + 1)) * wp8Var.b());
    }

    public static final AdFormat.Builder n(io.bidmachine.AdFormat adFormat) {
        adFormat.getClass();
        AdFormat.Builder builderNewBuilder = AdFormat.newBuilder();
        if (adFormat instanceof io.bidmachine.AdFormat.Banner) {
            BannerAdSize bannerAdSize = ((io.bidmachine.AdFormat.Banner) adFormat).getBannerAdSize();
            builderNewBuilder.setBanner(AdFormat.Banner.newBuilder().setWidth(bannerAdSize.getWidth()).setHeight(bannerAdSize.getHeight()).setIsAdaptive(bannerAdSize.getIsAdaptive()).build());
        } else {
            if (adFormat instanceof io.bidmachine.AdFormat.Interstitial) {
                AdContentType adContentType = ((io.bidmachine.AdFormat.Interstitial) adFormat).getAdContentType();
                boolean z = adContentType == AdContentType.All;
                builderNewBuilder.setInterstitial(AdFormat.Interstitial.newBuilder().setHasBanner(z || adContentType == AdContentType.Static).setHasVideo(z || adContentType == AdContentType.Video).build());
            } else if (adFormat instanceof io.bidmachine.AdFormat.Rewarded) {
                AdContentType adContentType2 = ((io.bidmachine.AdFormat.Rewarded) adFormat).getAdContentType();
                boolean z2 = adContentType2 == AdContentType.All;
                builderNewBuilder.setRewarded(AdFormat.Rewarded.newBuilder().setHasBanner(z2 || adContentType2 == AdContentType.Static).setHasVideo(z2 || adContentType2 == AdContentType.Video).build());
            } else if (adFormat instanceof io.bidmachine.AdFormat.Native) {
                List<MediaAssetType> mediaAssetTypes = ((io.bidmachine.AdFormat.Native) adFormat).getMediaAssetTypes();
                boolean zIsAll = MediaAssetType.isAll(mediaAssetTypes);
                builderNewBuilder.setNative(AdFormat.Native.newBuilder().setHasVideo(zIsAll || mediaAssetTypes.contains(MediaAssetType.Video)).setHasIcon(zIsAll || mediaAssetTypes.contains(MediaAssetType.Icon)).setHasImage(zIsAll || mediaAssetTypes.contains(MediaAssetType.Image)).build());
            }
        }
        builderNewBuilder.getClass();
        return builderNewBuilder;
    }

    public static float o(Context context, float f) {
        return f * context.getResources().getDisplayMetrics().density;
    }

    public static final void p(ImageView imageView) {
        imageView.getClass();
        Map map = y94.a;
        int i2 = 0;
        int i3 = 2;
        if (!y94.b()) {
            p pVar = new p();
            pVar.b(new l8b(imageView, pVar, i2));
            pVar.b(new m8b(imageView, i3));
            pVar.f(ValueAnimatorSet$PlayMode.BATCH_SEQUENTIALLY);
            pVar.g();
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSet animatorSet2 = new AnimatorSet();
        Property property = View.SCALE_X;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, 1.0f, 0.6f);
        Property property2 = View.SCALE_Y;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property2, 1.0f, 0.6f);
        Property property3 = View.ALPHA;
        animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property3, 1.0f, 0.0f));
        animatorSet2.setDuration(120L);
        animatorSet2.addListener(new q8b(imageView, i2));
        AnimatorSet animatorSet3 = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property3, 0.0f, 1.0f);
        objectAnimatorOfFloat3.setDuration(40L);
        Unit unit = Unit.a;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, 0.6f, 1.1f, 1.0f);
        objectAnimatorOfFloat4.setDuration(320L);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property2, 0.6f, 1.1f, 1.0f);
        objectAnimatorOfFloat5.setDuration(320L);
        animatorSet3.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5);
        animatorSet3.setInterpolator(zl7.b(0.26f, 0.0f, 0.34f, 1.0f));
        animatorSet.playSequentially(animatorSet2, animatorSet3);
        gf8.e(animatorSet, imageView, R.id.tag_view_animator);
    }

    public static final void q(ImageView imageView, int i2) {
        imageView.getClass();
        Map map = y94.a;
        int i3 = 1;
        if (!y94.b()) {
            p pVar = new p();
            pVar.b(new o8b(imageView, pVar, i2, i3));
            pVar.b(new m8b(imageView, 5));
            pVar.f(ValueAnimatorSet$PlayMode.BATCH_SEQUENTIALLY);
            pVar.g();
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSet animatorSet2 = new AnimatorSet();
        Property property = View.SCALE_X;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, 1.0f, 0.6f);
        Property property2 = View.SCALE_Y;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property2, 1.0f, 0.6f);
        Property property3 = View.ALPHA;
        animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property3, 1.0f, 0.0f));
        animatorSet2.setDuration(120L);
        animatorSet2.addListener(new r8b(imageView, i2, 0));
        AnimatorSet animatorSet3 = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property3, 0.0f, 1.0f);
        objectAnimatorOfFloat3.setDuration(40L);
        Unit unit = Unit.a;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, 0.6f, 1.1f, 1.0f);
        objectAnimatorOfFloat4.setDuration(320L);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property2, 0.6f, 1.1f, 1.0f);
        objectAnimatorOfFloat5.setDuration(320L);
        animatorSet3.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5);
        animatorSet3.setInterpolator(zl7.b(0.26f, 0.0f, 0.34f, 1.0f));
        animatorSet.playSequentially(animatorSet2, animatorSet3);
        gf8.e(animatorSet, imageView, R.id.tag_view_animator);
    }

    public static final void r(ImageView imageView) {
        imageView.getClass();
        Map map = y94.a;
        int i2 = 3;
        int i3 = 1;
        if (!y94.b()) {
            p pVar = new p();
            pVar.b(new l8b(imageView, pVar, i3));
            pVar.b(new m8b(imageView, i2));
            pVar.f(ValueAnimatorSet$PlayMode.BATCH_SEQUENTIALLY);
            pVar.g();
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSet animatorSet2 = new AnimatorSet();
        Property property = View.SCALE_X;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, 1.0f, 0.6f);
        Property property2 = View.SCALE_Y;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property2, 1.0f, 0.6f);
        Property property3 = View.ALPHA;
        animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property3, 1.0f, 0.0f));
        animatorSet2.setDuration(120L);
        animatorSet2.addListener(new q8b(imageView, i3));
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, 0.6f, 1.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property2, 0.6f, 1.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property3, 0.0f, 1.0f));
        animatorSet3.setDuration(120L);
        animatorSet.playSequentially(animatorSet2, animatorSet3);
        gf8.e(animatorSet, imageView, R.id.tag_view_animator);
    }

    public static final void s(ImageView imageView, int i2) {
        imageView.getClass();
        Map map = y94.a;
        int i3 = 0;
        if (!y94.b()) {
            p pVar = new p();
            pVar.b(new o8b(imageView, pVar, i2, i3));
            pVar.b(new m8b(imageView, 4));
            pVar.f(ValueAnimatorSet$PlayMode.BATCH_SEQUENTIALLY);
            pVar.g();
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSet animatorSet2 = new AnimatorSet();
        Property property = View.SCALE_X;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, 1.0f, 0.6f);
        Property property2 = View.SCALE_Y;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property2, 1.0f, 0.6f);
        Property property3 = View.ALPHA;
        animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property3, 1.0f, 0.0f));
        animatorSet2.setDuration(120L);
        animatorSet2.addListener(new r8b(imageView, i2, 1));
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, 0.6f, 1.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property2, 0.6f, 1.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property3, 0.0f, 1.0f));
        animatorSet3.setDuration(120L);
        animatorSet.playSequentially(animatorSet2, animatorSet3);
        gf8.e(animatorSet, imageView, R.id.tag_view_animator);
    }

    public static final String t(Waterfall.Result.EstimatedPrice estimatedPrice) {
        Object objH;
        if (estimatedPrice == null) {
            return null;
        }
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(Base64.encodeToString(estimatedPrice.toByteArray(), 2));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        return (String) (Result.m812isFailureimpl(objH) ? null : objH);
    }

    public static boolean u(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    public static final int v(int i2, Object obj) {
        return (i2 * 31) + (obj != null ? obj.hashCode() : 0);
    }

    public static synchronized Executor w() {
        try {
            if (a == null) {
                int i2 = jya.a;
                a = Executors.newSingleThreadExecutor(new gm1(3, "ExoPlayer:BackgroundExecutor"));
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }

    public static byte[] x(String str, String str2) {
        yk7.G(str, "Input");
        yk7.E(str2, "Charset");
        try {
            return str.getBytes(str2);
        } catch (UnsupportedEncodingException unused) {
            return str.getBytes();
        }
    }

    public static int y(int i2, View view) {
        Context context = view.getContext();
        TypedValue typedValueC0 = tv.c0(view.getContext(), i2, view.getClass().getCanonicalName());
        int i3 = typedValueC0.resourceId;
        return i3 != 0 ? pq1.getColor(context, i3) : typedValueC0.data;
    }

    public static int z(Context context, int i2, int i3) {
        Integer numValueOf;
        TypedValue typedValueZ = tv.Z(i2, context);
        if (typedValueZ != null) {
            int i4 = typedValueZ.resourceId;
            numValueOf = Integer.valueOf(i4 != 0 ? pq1.getColor(context, i4) : typedValueZ.data);
        } else {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : i3;
    }

    public abstract long C(ViewGroup viewGroup, Transition transition, wja wjaVar, wja wjaVar2);

    public void P() {
    }

    public void O(FloatingActionButton floatingActionButton) {
    }
}
