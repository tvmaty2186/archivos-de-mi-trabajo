package defpackage;

import android.animation.ObjectAnimator;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.CancellationSignal;
import android.provider.CalendarContract;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.compose.ui.focus.f;
import androidx.compose.ui.node.e;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.crazymaple.eventtracking.internal.db.DynamicRoomEventStore;
import com.explorestack.protobuf.BoolValue;
import com.explorestack.protobuf.ListValue;
import com.explorestack.protobuf.StringValue;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Value;
import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.style.BackgroundRepeatKeyword;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.search.SearchActivity;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.sdk.GeometryMetric;
import io.bidmachine.protobuf.sdk.LifecycleMetric;
import io.bidmachine.protobuf.sdk.Measurement;
import io.bidmachine.protobuf.sdk.MetricRequirement;
import io.bidmachine.protobuf.sdk.OverlapMetric;
import io.bidmachine.protobuf.sdk.ViewabilityConfiguration;
import io.bidmachine.protobuf.sdk.ViewabilityRule;
import io.bidmachine.protobuf.sdk.VisibilityMetric;
import io.bidmachine.util.viewabilitytracker.metric.ViewabilityLifecycleMetric$State;
import io.bidmachine.util.viewabilitytracker.metric.ViewabilityOverlapMetric$Scope;
import io.bidmachine.util.viewabilitytracker.metric.ViewabilityVisibilityMetric$Scope;
import io.bidmachine.util.viewabilitytracker.metric.a;
import io.bidmachine.util.viewabilitytracker.metric.b;
import io.bidmachine.util.viewabilitytracker.metric.c;
import io.bidmachine.util.viewabilitytracker.metric.d;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import okio.ByteString;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class jr0 implements a6b {
    public static final int[] a = {1, 2, 3, 6};
    public static final int[] b = {48000, 44100, 32000};
    public static final int[] c = {24000, 22050, 16000};
    public static final int[] d = {2, 1, 2, 3, 3, 4, 4, 5};
    public static final int[] e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 384, 448, 512, 576, 640};
    public static final int[] f = {69, 87, 104, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 139, 174, 208, 243, 278, 348, TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME, 487, 557, 696, 835, 975, 1114, 1253, 1393};
    public static final pcc g = new pcc(6);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final pcc f3418h = new pcc(5);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f3419i = {48, 49, 53, 0};
    public static final byte[] j = {48, 49, 48, 0};
    public static final byte[] k = {48, 48, 57, 0};
    public static final byte[] l = {48, 48, 53, 0};
    public static final byte[] m = {48, 48, 49, 0};
    public static final byte[] n = {48, 48, 49, 0};
    public static final byte[] o = {48, 48, 50, 0};
    public static final Object p = new Object();
    public static glb q;

    public static final boolean A(wq9 wq9Var) {
        wq9Var.getClass();
        return (wq9Var.f == null && wq9Var.d == null && wq9Var.c == null) ? false : true;
    }

    public static int B(int i2, Object obj) {
        return (i2 * 37) + (obj != null ? obj.hashCode() : 0);
    }

    public static boolean C(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    public static void D(Context context, String str, String str2) {
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) SearchActivity.class);
        intent.putExtra("page_from", str);
        intent.putExtra("specify_key", str2);
        context.startActivity(intent);
    }

    public static final void E(View view, int i2, int i3, int i4, int i5) {
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(i2, i3, i4, i5);
        view.setLayoutParams(layoutParams);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static BackgroundRepeatKeyword F(ReadableMap readableMap, String str) {
        String string;
        if (!readableMap.hasKey(str) || readableMap.getType(str) != ReadableType.String || (string = readableMap.getString(str)) == null) {
            return null;
        }
        switch (string.hashCode()) {
            case -934531685:
                if (string.equals("repeat")) {
                    return BackgroundRepeatKeyword.Repeat;
                }
                return null;
            case -724648153:
                if (string.equals("no-repeat")) {
                    return BackgroundRepeatKeyword.NoRepeat;
                }
                return null;
            case 108704142:
                if (string.equals("round")) {
                    return BackgroundRepeatKeyword.Round;
                }
                return null;
            case 109637894:
                if (string.equals("space")) {
                    return BackgroundRepeatKeyword.Space;
                }
                return null;
            default:
                return null;
        }
    }

    public static final void G(Struct.Builder builder, String str, Number number) {
        builder.getClass();
        Value valueBuild = Z(number).build();
        valueBuild.getClass();
        builder.putFields(str, valueBuild);
    }

    public static final void H(Struct.Builder builder, String str, String str2) {
        builder.getClass();
        str2.getClass();
        Value.Builder stringValue = Value.newBuilder().setStringValue(str2);
        stringValue.getClass();
        Value valueBuild = stringValue.build();
        valueBuild.getClass();
        builder.putFields(str, valueBuild);
    }

    public static ArrayList I(String str, String str2, String str3, ContentResolver contentResolver) {
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0 || str3 == null || str3.length() == 0) {
            StringBuilder sbO = dv9.o("CalendarWrapper.queryCalendar: accountName=", str, " accountType=", str2, " ownerAccount=");
            sbO.append(str3);
            sbO.append(" is invalid");
            rv.B(sbO.toString());
            return new ArrayList();
        }
        Cursor cursorQuery = contentResolver.query(CalendarContract.Calendars.CONTENT_URI, null, "((account_name = ?) AND (account_type = ?) AND (ownerAccount = ?))", new String[]{str, str2, str3}, null);
        try {
            Cursor cursor = cursorQuery;
            ArrayList arrayList = new ArrayList();
            if (cursor == null) {
                l8c.b(cursorQuery, null);
                return arrayList;
            }
            if (!cursor.moveToFirst()) {
                cursor.close();
                l8c.b(cursorQuery, null);
                return arrayList;
            }
            do {
                ay0 ay0Var = new ay0(null, null, null, null, 65535);
                int columnIndex = cursor.getColumnIndex(DynamicRoomEventStore.ID_COLUMN);
                if (columnIndex != -1) {
                    ay0Var.a = Long.valueOf(cursor.getLong(columnIndex));
                }
                int columnIndex2 = cursor.getColumnIndex("ownerAccount");
                if (columnIndex2 != -1) {
                    ay0Var.l = cursor.getString(columnIndex2);
                }
                int columnIndex3 = cursor.getColumnIndex("account_type");
                if (columnIndex3 != -1) {
                    ay0Var.c = cursor.getString(columnIndex3);
                }
                int columnIndex4 = cursor.getColumnIndex("mutators");
                if (columnIndex4 != -1) {
                    ay0Var.f = cursor.getString(columnIndex4);
                }
                int columnIndex5 = cursor.getColumnIndex("calendar_displayName");
                if (columnIndex5 != -1) {
                    ay0Var.g = cursor.getString(columnIndex5);
                }
                int columnIndex6 = cursor.getColumnIndex("calendar_location");
                if (columnIndex6 != -1) {
                    ay0Var.j = cursor.getString(columnIndex6);
                }
                int columnIndex7 = cursor.getColumnIndex("calendar_timezone");
                if (columnIndex7 != -1) {
                    ay0Var.k = cursor.getString(columnIndex7);
                }
                int columnIndex8 = cursor.getColumnIndex("account_name");
                if (columnIndex8 != -1) {
                    ay0Var.b = cursor.getString(columnIndex8);
                }
                int columnIndex9 = cursor.getColumnIndex("allowedReminders");
                if (columnIndex9 != -1) {
                    ay0Var.n = cursor.getString(columnIndex9);
                }
                int columnIndex10 = cursor.getColumnIndex("allowedAvailability");
                if (columnIndex10 != -1) {
                    ay0Var.o = cursor.getString(columnIndex10);
                }
                int columnIndex11 = cursor.getColumnIndex("allowedAttendeeTypes");
                if (columnIndex11 != -1) {
                    ay0Var.p = cursor.getString(columnIndex11);
                }
                int columnIndex12 = cursor.getColumnIndex("dirty");
                if (columnIndex12 != -1) {
                    ay0Var.e = Integer.valueOf(cursor.getInt(columnIndex12));
                }
                int columnIndex13 = cursor.getColumnIndex("calendar_color");
                if (columnIndex13 != -1) {
                    ay0Var.f309h = Integer.valueOf(cursor.getInt(columnIndex13));
                }
                int columnIndex14 = cursor.getColumnIndex("maxReminders");
                if (columnIndex14 != -1) {
                    ay0Var.m = Integer.valueOf(cursor.getInt(columnIndex14));
                }
                arrayList.add(ay0Var);
            } while (cursor.moveToNext());
            cursor.close();
            l8c.b(cursorQuery, null);
            return arrayList;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                l8c.b(cursorQuery, th);
                throw th2;
            }
        }
    }

    public static int J(b31 b31Var, int i2, int i3, int i4) {
        bxb.h(Math.max(Math.max(i2, i3), i4) <= 31);
        int i5 = (1 << i2) - 1;
        int i6 = (1 << i3) - 1;
        sa2.f(sa2.f(i5, i6), 1 << i4);
        if (b31Var.b() < i2) {
            return -1;
        }
        int i7 = b31Var.i(i2);
        if (i7 == i5) {
            if (b31Var.b() < i3) {
                return -1;
            }
            int i8 = b31Var.i(i3);
            i7 += i8;
            if (i8 == i6) {
                if (b31Var.b() < i4) {
                    return -1;
                }
                return b31Var.i(i4) + i7;
            }
        }
        return i7;
    }

    public static final void K(int i2, View view, Function0 function0) {
        view.getClass();
        view.setOnClickListener(new vw7(i2, function0));
    }

    public static final void L(Function0 function0, View view) {
        view.getClass();
        view.setOnClickListener(new ig(1, function0));
    }

    public static final void M(int i2, View view) {
        view.getClass();
        if (view.getLayoutDirection() != i2) {
            view.setLayoutDirection(i2);
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = viewGroup.getChildAt(i3);
                    childAt.getClass();
                    M(i2, childAt);
                }
            }
        }
    }

    public static void N(Configuration configuration, tx5 tx5Var) {
        um1.b(configuration, tx5Var);
    }

    public static final void O(View view, float f2) {
        view.getClass();
        view.setOutlineProvider(new n09(f2, 3));
        view.setClipToOutline(true);
    }

    public static void P(b31 b31Var) {
        b31Var.t(3);
        b31Var.t(8);
        boolean zH = b31Var.h();
        boolean zH2 = b31Var.h();
        if (zH) {
            b31Var.t(5);
        }
        if (zH2) {
            b31Var.t(6);
        }
    }

    public static void Q(b31 b31Var) {
        int i2;
        int i3 = b31Var.i(2);
        if (i3 == 0) {
            b31Var.t(6);
            return;
        }
        int iJ = J(b31Var, 5, 8, 16) + 1;
        if (i3 == 1) {
            b31Var.t(iJ * 7);
            return;
        }
        if (i3 == 2) {
            boolean zH = b31Var.h();
            int i4 = zH ? 1 : 5;
            int i5 = zH ? 7 : 5;
            int i6 = zH ? 8 : 6;
            int i7 = 0;
            while (i7 < iJ) {
                if (b31Var.h()) {
                    b31Var.t(7);
                    i2 = 0;
                } else {
                    if (b31Var.i(2) == 3 && b31Var.i(i5) * i4 != 0) {
                        b31Var.s();
                    }
                    i2 = b31Var.i(i6) * i4;
                    if (i2 != 0 && i2 != 180) {
                        b31Var.s();
                    }
                    b31Var.s();
                }
                if (i2 != 0 && i2 != 180 && b31Var.h()) {
                    i7++;
                }
                i7++;
            }
        }
    }

    public static ComponentName R(Context context, Intent intent) {
        synchronized (p) {
            try {
                f(context);
                boolean booleanExtra = intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
                ComponentName componentNameStartService = context.startService(intent);
                if (componentNameStartService == null) {
                    return null;
                }
                if (!booleanExtra) {
                    q.a();
                }
                return componentNameStartService;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final float S(float f2) {
        if (Float.isNaN(f2)) {
            return Float.NaN;
        }
        return f2 / d94.v().density;
    }

    public static final Rect T(int i2, Rect rect) {
        if (!ji1.x()) {
            return rect;
        }
        Matrix matrix = new Matrix();
        matrix.setScale(-1.0f, 1.0f);
        matrix.postTranslate(i2, 0.0f);
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        Rect rect2 = new Rect();
        rectF.roundOut(rect2);
        return rect2;
    }

    public static final float U(float f2) {
        if (Float.isNaN(f2)) {
            return Float.NaN;
        }
        return TypedValue.applyDimension(1, f2, d94.v());
    }

    public static final float V(double d2) {
        return W((float) d2, Float.NaN);
    }

    public static final float W(float f2, float f3) {
        if (Float.isNaN(f2)) {
            return Float.NaN;
        }
        DisplayMetrics displayMetricsV = d94.v();
        float fApplyDimension = TypedValue.applyDimension(2, f2, displayMetricsV);
        return f3 >= 1.0f ? Math.min(fApplyDimension, f2 * displayMetricsV.density * f3) : fApplyDimension;
    }

    public static final BoolValue X(boolean z) {
        BoolValue.Builder value = BoolValue.newBuilder().setValue(z);
        value.getClass();
        BoolValue boolValueBuild = value.build();
        boolValueBuild.getClass();
        return boolValueBuild;
    }

    public static final StringValue Y(String str) {
        str.getClass();
        str.getClass();
        StringValue.Builder value = StringValue.newBuilder().setValue(str);
        value.getClass();
        StringValue stringValueBuild = value.build();
        stringValueBuild.getClass();
        return stringValueBuild;
    }

    public static final Value.Builder Z(Number number) {
        number.getClass();
        Value.Builder builderNewBuilder = Value.newBuilder();
        Double d2 = (Double) x20.f.Y(number, null);
        Value.Builder numberValue = builderNewBuilder.setNumberValue(d2 != null ? d2.doubleValue() : number.doubleValue());
        numberValue.getClass();
        return numberValue;
    }

    public static final void a(View view, e eVar) {
        long jL0 = lu0.l0(eVar.B);
        int iC = m96.c(vc7.b(jL0));
        int iC2 = m96.c(vc7.c(jL0));
        view.layout(iC, iC2, view.getMeasuredWidth() + iC, view.getMeasuredHeight() + iC2);
    }

    public static final Struct.Builder a0(Map map) {
        Value.Builder builderB0;
        if (map == null || map.isEmpty()) {
            return null;
        }
        Struct.Builder builderNewBuilder = Struct.newBuilder();
        builderNewBuilder.getClass();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            if (key != null) {
                String string = key.toString();
                if (string.length() != 0 && (builderB0 = b0(entry.getValue())) != null) {
                    builderNewBuilder.putFields(string, builderB0.build());
                }
            }
        }
        return builderNewBuilder;
    }

    public static ObjectAnimator b(View view) {
        view.getClass();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.addListener(new j57(3, view));
        objectAnimatorOfFloat.start();
        return objectAnimatorOfFloat;
    }

    public static final Value.Builder b0(Object obj) {
        Struct.Builder builderA0;
        ListValue.Builder builderNewBuilder;
        if (obj != null) {
            if (obj instanceof Value) {
                return ((Value) obj).toBuilder();
            }
            if (obj instanceof Value.Builder) {
                return (Value.Builder) obj;
            }
            if (obj instanceof String) {
                Value.Builder stringValue = Value.newBuilder().setStringValue((String) obj);
                stringValue.getClass();
                return stringValue;
            }
            if (obj instanceof Number) {
                return Z((Number) obj);
            }
            if (obj instanceof Boolean) {
                Value.Builder boolValue = Value.newBuilder().setBoolValue(((Boolean) obj).booleanValue());
                boolValue.getClass();
                return boolValue;
            }
            if (obj instanceof List) {
                List list = (List) obj;
                if (list.isEmpty()) {
                    builderNewBuilder = null;
                } else {
                    builderNewBuilder = ListValue.newBuilder();
                    builderNewBuilder.getClass();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        Value.Builder builderB0 = b0(it.next());
                        if (builderB0 != null) {
                            builderNewBuilder.addValues(builderB0);
                        }
                    }
                }
                if (builderNewBuilder != null) {
                    Value.Builder listValue = Value.newBuilder().setListValue(builderNewBuilder);
                    listValue.getClass();
                    return listValue;
                }
            } else if ((obj instanceof Map) && (builderA0 = a0((Map) obj)) != null) {
                Value.Builder structValue = Value.newBuilder().setStructValue(builderA0);
                structValue.getClass();
                return structValue;
            }
        }
        return null;
    }

    public static final int c(int i2, int[] iArr) {
        int length = iArr.length - 1;
        int i3 = 0;
        while (i3 <= length) {
            int i4 = (i3 + length) >>> 1;
            int i5 = iArr[i4];
            if (i2 > i5) {
                i3 = i4 + 1;
            } else {
                if (i2 >= i5) {
                    return i4;
                }
                length = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    public static final Value c0(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Value) {
            return (Value) obj;
        }
        if (obj instanceof Value.Builder) {
            return ((Value.Builder) obj).build();
        }
        Value.Builder builderB0 = b0(obj);
        if (builderB0 != null) {
            return builderB0.build();
        }
        return null;
    }

    public static void d(View view) {
        int i2 = R.id.tv_btn1;
        if (((AppCompatTextView) qhc.z(R.id.tv_btn1, view)) != null) {
            i2 = R.id.tv_btn2;
            if (((AppCompatTextView) qhc.z(R.id.tv_btn2, view)) != null) {
                return;
            }
        }
        j2b.o("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public static final fq d0(ViewabilityConfiguration viewabilityConfiguration) {
        ViewabilityOverlapMetric$Scope viewabilityOverlapMetric$Scope;
        mk6 cVar;
        ArrayList arrayList;
        mk6 bVar;
        ViewabilityLifecycleMetric$State viewabilityLifecycleMetric$State;
        ViewabilityVisibilityMetric$Scope viewabilityVisibilityMetric$Scope;
        viewabilityConfiguration.getClass();
        if (viewabilityConfiguration == ViewabilityConfiguration.getDefaultInstance()) {
            return null;
        }
        List<ViewabilityRule> rulesList = viewabilityConfiguration.getRulesList();
        rulesList.getClass();
        ArrayList arrayList2 = new ArrayList(dd1.o(rulesList, 10));
        for (ViewabilityRule viewabilityRule : rulesList) {
            m5 m5Var = new m5(viewabilityRule.getEvent(), viewabilityRule.getBillable());
            Measurement measurement = viewabilityRule.getMeasurement();
            measurement.getClass();
            int count = measurement.getCount();
            long intervalMs = measurement.getIntervalMs();
            Long lValueOf = measurement.hasFailureTimeoutMs() ? Long.valueOf(measurement.getFailureTimeoutMs()) : null;
            n21 n21Var = new n21();
            n21Var.a = count;
            n21Var.b = intervalMs;
            n21Var.c = lValueOf;
            List<MetricRequirement> requiredMetricsList = viewabilityRule.getRequiredMetricsList();
            requiredMetricsList.getClass();
            List<MetricRequirement> listI0 = CollectionsKt.i0(requiredMetricsList, new se7(26));
            ArrayList arrayList3 = new ArrayList();
            for (MetricRequirement metricRequirement : listI0) {
                metricRequirement.getClass();
                if (metricRequirement.hasGeometry()) {
                    GeometryMetric geometry = metricRequirement.getGeometry();
                    geometry.getClass();
                    bVar = new a(geometry.getVisible(), geometry.hasMinAlpha() ? Float.valueOf((float) geometry.getMinAlpha()) : null, geometry.hasMinWidth() ? Float.valueOf(geometry.getMinWidth()) : null, geometry.hasMinHeight() ? Float.valueOf(geometry.getMinHeight()) : null);
                } else {
                    int i2 = 2;
                    int i3 = 3;
                    if (metricRequirement.hasVisibility()) {
                        VisibilityMetric visibility = metricRequirement.getVisibility();
                        visibility.getClass();
                        VisibilityMetric.VisibilityScope scope = visibility.getScope();
                        scope.getClass();
                        int i4 = eb8.$EnumSwitchMapping$0[scope.ordinal()];
                        if (i4 == 1) {
                            viewabilityVisibilityMetric$Scope = ViewabilityVisibilityMetric$Scope.PARENT_VIEW;
                        } else if (i4 == 2) {
                            viewabilityVisibilityMetric$Scope = ViewabilityVisibilityMetric$Scope.SCREEN;
                        } else if (i4 != 3) {
                            az5.e(new da8(scope, i3));
                            bVar = null;
                        } else {
                            viewabilityVisibilityMetric$Scope = ViewabilityVisibilityMetric$Scope.SAFE_AREA;
                        }
                        cVar = new d(viewabilityVisibilityMetric$Scope, (float) visibility.getMinVisiblePercentage());
                        bVar = cVar;
                    } else {
                        if (metricRequirement.hasLifecycle()) {
                            LifecycleMetric lifecycle = metricRequirement.getLifecycle();
                            lifecycle.getClass();
                            List<LifecycleMetric.LifecycleState> requiredStatesList = lifecycle.getRequiredStatesList();
                            if (requiredStatesList != null) {
                                arrayList = new ArrayList();
                                for (LifecycleMetric.LifecycleState lifecycleState : requiredStatesList) {
                                    if ((lifecycleState == null ? -1 : eb8.$EnumSwitchMapping$1[lifecycleState.ordinal()]) == 1) {
                                        viewabilityLifecycleMetric$State = ViewabilityLifecycleMetric$State.HAS_WINDOW_FOCUS;
                                    } else {
                                        az5.e(new da8(lifecycleState, 5));
                                        viewabilityLifecycleMetric$State = null;
                                    }
                                    if (viewabilityLifecycleMetric$State != null) {
                                        arrayList.add(viewabilityLifecycleMetric$State);
                                    }
                                }
                            } else {
                                arrayList = null;
                            }
                            if (arrayList != null && !arrayList.isEmpty()) {
                                bVar = new b(arrayList);
                            }
                        } else if (metricRequirement.hasOverlap()) {
                            OverlapMetric overlap = metricRequirement.getOverlap();
                            overlap.getClass();
                            OverlapMetric.OverlapScope scope2 = overlap.getScope();
                            scope2.getClass();
                            int i5 = eb8.$EnumSwitchMapping$2[scope2.ordinal()];
                            if (i5 == 1) {
                                viewabilityOverlapMetric$Scope = ViewabilityOverlapMetric$Scope.VIEW_SIBLINGS;
                            } else if (i5 == 2) {
                                viewabilityOverlapMetric$Scope = ViewabilityOverlapMetric$Scope.ALL_VIEWS;
                            } else if (i5 != 3) {
                                az5.e(new da8(scope2, 4));
                            } else {
                                viewabilityOverlapMetric$Scope = ViewabilityOverlapMetric$Scope.WINDOWS;
                            }
                            cVar = new c(viewabilityOverlapMetric$Scope, (float) overlap.getMaxOverlapPercentage());
                            bVar = cVar;
                        } else {
                            az5.e(new da8(metricRequirement, i2));
                        }
                        bVar = null;
                    }
                }
                if (bVar != null) {
                    arrayList3.add(bVar);
                }
            }
            arrayList2.add(new yfb(m5Var, n21Var, arrayList3));
        }
        return new fq(arrayList2);
    }

    public static Object e(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(jr0.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    public static final void e0(androidx.compose.ui.focus.d dVar) {
        f.a(dVar);
        es6 es6Var = dVar.d;
        int i2 = es6Var.c;
        if (i2 > 0) {
            Object[] objArr = es6Var.a;
            int i3 = 0;
            do {
                e0((androidx.compose.ui.focus.d) objArr[i3]);
                i3++;
            } while (i3 < i2);
        }
    }

    public static void f(Context context) {
        if (q == null) {
            glb glbVar = new glb(context);
            q = glbVar;
            synchronized (glbVar.a) {
                glbVar.g = true;
            }
        }
    }

    public static final evb f0(List list, evb evbVar) {
        evb evbVarB;
        list.getClass();
        evbVar.getClass();
        boolean zC = evbVar.e.c("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME");
        boolean zC2 = evbVar.e.c("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME");
        boolean zC3 = evbVar.e.c("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME");
        if (!zC && zC2 && zC3) {
            String str = evbVar.c;
            l02 l02Var = new l02(0);
            androidx.work.a aVar = evbVar.e;
            aVar.getClass();
            l02Var.c(aVar.a);
            l02Var.a.put("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", str);
            evbVarB = evb.b(evbVar, null, null, "androidx.work.multiprocess.RemoteListenableDelegatingWorker", l02Var.a(), 0, 0L, 0, 0, 0L, 0, 16777195);
        } else {
            evbVarB = evbVar;
        }
        if (Build.VERSION.SDK_INT < 26) {
            oo1 oo1Var = evbVarB.j;
            String str2 = evbVarB.c;
            if (!Intrinsics.b(str2, ConstraintTrackingWorker.class.getName()) && (oo1Var.e || oo1Var.f)) {
                l02 l02Var2 = new l02(0);
                androidx.work.a aVar2 = evbVarB.e;
                aVar2.getClass();
                l02Var2.c(aVar2.a);
                l02Var2.a.put("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str2);
                return evb.b(evbVarB, null, null, ConstraintTrackingWorker.class.getName(), l02Var2.a(), 0, 0L, 0, 0, 0L, 0, 16777195);
            }
        }
        return evbVarB;
    }

    public static final void g(WorkDatabase workDatabase, tm1 tm1Var, nub nubVar) {
        int i2;
        workDatabase.getClass();
        tm1Var.getClass();
        ArrayList arrayListK = cd1.k(nubVar);
        int i3 = 0;
        while (!arrayListK.isEmpty()) {
            List list = ((nub) hd1.x(arrayListK)).d;
            list.getClass();
            List list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                i2 = 0;
            } else {
                Iterator it = list2.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    if (((cvb) it.next()).b.j.g() && (i2 = i2 + 1) < 0) {
                        cd1.m();
                        throw null;
                    }
                }
            }
            i3 += i2;
        }
        if (i3 == 0) {
            return;
        }
        jvb jvbVar = (jvb) workDatabase.workSpecDao();
        jvbVar.getClass();
        e09 e09VarA = e09.a(0, "Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)");
        WorkDatabase_Impl workDatabase_Impl = jvbVar.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor cursorQuery = workDatabase_Impl.query(e09VarA, (CancellationSignal) null);
        try {
            int i4 = cursorQuery.moveToFirst() ? cursorQuery.getInt(0) : 0;
            cursorQuery.close();
            e09VarA.release();
            int i5 = tm1Var.k;
            if (i4 + i3 <= i5) {
                return;
            }
            zg0.p(js1.k(jl5.m(i5, i4, "Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: ", ";\nalready enqueued count: ", ";\ncurrent enqueue operation count: "), ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed.", i3));
        } catch (Throwable th) {
            cursorQuery.close();
            e09VarA.release();
            throw th;
        }
    }

    public static void h(Intent intent) {
        synchronized (p) {
            try {
                if (q != null && intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false)) {
                    intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                    q.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean i(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static final androidx.compose.ui.focus.d j(androidx.compose.ui.focus.d dVar) {
        androidx.compose.ui.focus.d dVarJ;
        switch (tt3.$EnumSwitchMapping$0[dVar.e.ordinal()]) {
            case 1:
            case 2:
                return dVar;
            case 3:
            case 4:
                androidx.compose.ui.focus.d dVar2 = dVar.f;
                if (dVar2 != null && (dVarJ = j(dVar2)) != null) {
                    return dVarJ;
                }
                j2b.h("no child");
                return null;
            default:
                l2c.g();
            case 5:
            case 6:
                return null;
        }
    }

    public static final tub k(evb evbVar) {
        evbVar.getClass();
        return new tub(evbVar.a, evbVar.t);
    }

    public static int l(int i2, int i3) {
        int i4 = i3 / 2;
        if (i2 < 0 || i2 >= 3 || i3 < 0 || i4 >= 19) {
            return -1;
        }
        int i5 = b[i2];
        if (i5 == 44100) {
            return ((i3 % 2) + f[i4]) * 2;
        }
        int i6 = e[i4];
        return i5 == 32000 ? i6 * 6 : i6 * 4;
    }

    public static ColorStateList m(Context context, jw jwVar, int i2) {
        int resourceId;
        ColorStateList colorStateList;
        TypedArray typedArray = (TypedArray) jwVar.b;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (colorStateList = pq1.getColorStateList(context, resourceId)) == null) ? jwVar.g(i2) : colorStateList;
    }

    public static ColorStateList n(Context context, TypedArray typedArray, int i2) {
        int resourceId;
        ColorStateList colorStateList;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (colorStateList = pq1.getColorStateList(context, resourceId)) == null) ? typedArray.getColorStateList(i2) : colorStateList;
    }

    public static int o(Context context, TypedArray typedArray, int i2, int i3) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i2, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i2, i3);
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i3);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    public static FileInputStream p(Context context, Uri uri) throws IOException {
        File fileCreateTempFile = File.createTempFile("RequestBodyUtil", "temp", context.getApplicationContext().getCacheDir());
        fileCreateTempFile.deleteOnExit();
        URL url = new URL(uri.toString());
        FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
        try {
            InputStream inputStreamOpenStream = url.openStream();
            try {
                ReadableByteChannel readableByteChannelNewChannel = Channels.newChannel(inputStreamOpenStream);
                try {
                    fileOutputStream.getChannel().transferFrom(readableByteChannelNewChannel, 0L, Long.MAX_VALUE);
                    FileInputStream fileInputStream = new FileInputStream(fileCreateTempFile);
                    l8c.b(readableByteChannelNewChannel, null);
                    l8c.b(inputStreamOpenStream, null);
                    fileOutputStream.close();
                    return fileInputStream;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        l8c.b(readableByteChannelNewChannel, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    l8c.b(inputStreamOpenStream, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                l8c.b(fileOutputStream, th5);
                throw th6;
            }
        }
    }

    public static Drawable q(Context context, TypedArray typedArray, int i2) {
        int resourceId;
        Drawable drawableP;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (drawableP = jx6.p(context, resourceId)) == null) ? typedArray.getDrawable(i2) : drawableP;
    }

    public static final qu8 r(String str) {
        str.getClass();
        int iHashCode = str.hashCode();
        cg6 cg6Var = null;
        if (iHashCode == 79599 ? !str.equals("PUT") : !(iHashCode == 2461856 ? str.equals("POST") : iHashCode == 75900968 && str.equals("PATCH"))) {
            return null;
        }
        su8 su8Var = tu8.Companion;
        ByteString byteString = ByteString.EMPTY;
        su8Var.getClass();
        byteString.getClass();
        return new qu8(cg6Var, byteString, 1);
    }

    public static final EventDispatcher s(ReactContext reactContext, int i2) {
        EventDispatcher eventDispatcher;
        reactContext.getClass();
        int iX = e94.x(i2);
        if (reactContext.isBridgeless()) {
            if (reactContext instanceof qba) {
                reactContext = ((qba) reactContext).a;
            }
            reactContext.getClass();
            ReactInstance reactInstance = ((es0) reactContext).a.j;
            if (reactInstance != null) {
                eventDispatcher = reactInstance.f.getEventDispatcher();
                eventDispatcher.getClass();
            } else {
                eventDispatcher = h36.f;
            }
        } else {
            UIManager uIManagerZ = z(reactContext, iX, false);
            if (uIManagerZ == null) {
                ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new ReactNoCrashSoftException(dv9.h("Unable to find UIManager for UIManagerType ", iX)));
                eventDispatcher = null;
            } else {
                eventDispatcher = uIManagerZ.getEventDispatcher();
                if (eventDispatcher == null) {
                    ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new IllegalStateException(dv9.h("Cannot get EventDispatcher for UIManagerType ", iX)));
                }
            }
        }
        if (eventDispatcher == null) {
            ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new IllegalStateException(dv9.h("Cannot get EventDispatcher for reactTag ", i2)));
        }
        return eventDispatcher;
    }

    public static final InputStream t(ReactApplicationContext reactApplicationContext, String str) {
        Collection collectionL0;
        reactApplicationContext.getClass();
        try {
            Uri uri = Uri.parse(str);
            String scheme = uri.getScheme();
            if (scheme != null && kotlin.text.d.y(scheme, HttpHost.DEFAULT_SCHEME_NAME, false)) {
                return p(reactApplicationContext, uri);
            }
            if (!kotlin.text.d.y(str, "data:", false)) {
                return reactApplicationContext.getContentResolver().openInputStream(uri);
            }
            List<String> listSplit = new Regex(",").split(str, 0);
            if (listSplit.isEmpty()) {
                collectionL0 = EmptyList.INSTANCE;
            } else {
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        break;
                    }
                    if (listIterator.previous().length() != 0) {
                        collectionL0 = CollectionsKt.l0(listSplit, listIterator.nextIndex() + 1);
                    }
                }
                collectionL0 = EmptyList.INSTANCE;
            }
            return new ByteArrayInputStream(Base64.decode(((String[]) collectionL0.toArray(new String[0]))[1], 0));
        } catch (Exception e2) {
            xi3.g("ReactNative", "Could not retrieve file for contentUri ".concat(str), e2);
            return null;
        }
    }

    public static ci4 v(ReactContext reactContext) {
        reactContext.getClass();
        WeakHashMap weakHashMap = ci4.e;
        Object ci4Var = weakHashMap.get(reactContext);
        if (ci4Var == null) {
            ci4Var = new ci4(reactContext);
            weakHashMap.put(reactContext, ci4Var);
        }
        return (ci4) ci4Var;
    }

    public static final ReactContext w(View view) {
        view.getClass();
        Context context = view.getContext();
        if (!(context instanceof ReactContext) && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        context.getClass();
        return (ReactContext) context;
    }

    public static final int x(Context context) {
        if (context instanceof qba) {
            return ((qba) context).b;
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final int y(View view) {
        view.getClass();
        if (view instanceof fk8) {
            fk8 fk8Var = (fk8) view;
            if (fk8Var.getUIManagerType() == 2) {
                return fk8Var.getRootViewTag();
            }
        } else {
            int id = view.getId();
            if (e94.x(id) != 1) {
                Context context = view.getContext();
                if (!(context instanceof qba) && (context instanceof ContextWrapper)) {
                    context = ((ContextWrapper) context).getBaseContext();
                }
                int iX = x(context);
                if (iX == -1) {
                    ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new IllegalStateException(ij6.k(id, "Fabric View [", "] does not have SurfaceId associated with it")));
                }
                return iX;
            }
        }
        return -1;
    }

    public static final UIManager z(ReactContext reactContext, int i2, boolean z) {
        if (reactContext.isBridgeless()) {
            UIManager fabricUIManager = reactContext.getFabricUIManager();
            if (fabricUIManager != null) {
                return fabricUIManager;
            }
            ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new ReactNoCrashSoftException("Cannot get UIManager because the instance hasn't been initialized yet."));
            return null;
        }
        LegacyArchitectureLogLevel.ERROR.getClass();
        if (!reactContext.hasCatalystInstance()) {
            ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new ReactNoCrashSoftException("Cannot get UIManager because the context doesn't contain a CatalystInstance."));
            return null;
        }
        if (!reactContext.hasActiveReactInstance()) {
            ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new ReactNoCrashSoftException("Cannot get UIManager because the context doesn't contain an active CatalystInstance."));
            if (z) {
                return null;
            }
        }
        CatalystInstance catalystInstance = reactContext.getCatalystInstance();
        catalystInstance.getClass();
        try {
            return i2 == 2 ? reactContext.getFabricUIManager() : (UIManager) catalystInstance.getNativeModule(UIManagerModule.class);
        } catch (IllegalArgumentException unused) {
            ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new ReactNoCrashSoftException(dv9.h("Cannot get UIManager for UIManagerType: ", i2)));
            return (UIManager) catalystInstance.getNativeModule(UIManagerModule.class);
        }
    }

    public abstract String u();
}
