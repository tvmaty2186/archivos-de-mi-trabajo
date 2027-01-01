package defpackage;

import android.app.ActivityManager;
import android.app.Application;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Size;
import android.view.Display;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.inputmethod.EditorInfo;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import io.bidmachine.util.e;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class ci2 {
    public static final ViewGroup.LayoutParams a() {
        return new ViewGroup.LayoutParams(-1, -1);
    }

    public static void b(Application application, File file) {
        application.getClass();
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file), 8192));
            try {
                String string = new JSONObject().put("format", "reelshort_system_anr_v1").put("created_at_ms", System.currentTimeMillis()).put("system_anr_history", Build.VERSION.SDK_INT >= 30 ? c(application, zipOutputStream) : new JSONObject().put(NotificationCompat.CATEGORY_STATUS, "unsupported_api")).toString();
                string.getClass();
                byte[] bytes = string.getBytes(Charsets.UTF_8);
                bytes.getClass();
                zipOutputStream.putNextEntry(new ZipEntry("manifest.json"));
                zipOutputStream.write(bytes);
                zipOutputStream.closeEntry();
                Unit unit = Unit.a;
                zipOutputStream.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(zipOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            file.delete();
            throw th3;
        }
    }

    public static JSONObject c(Context context, ZipOutputStream zipOutputStream) throws JSONException, IOException {
        byte[] bArr;
        byte[] bArrCopyOf;
        int i2;
        JSONObject jSONObjectPut = new JSONObject().put("source", "application_exit_info");
        try {
            Object systemService = context.getSystemService((Class<Object>) ActivityManager.class);
            if (systemService == null) {
                throw new IllegalStateException("Required value was null.");
            }
            List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) systemService).getHistoricalProcessExitReasons(context.getPackageName(), 0, 32);
            historicalProcessExitReasons.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj : historicalProcessExitReasons) {
                if (((ApplicationExitInfo) obj).getReason() == 6) {
                    arrayList.add(obj);
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList.get(i3);
                i3++;
                ApplicationExitInfo applicationExitInfo = (ApplicationExitInfo) obj2;
                if (hashSet.add(new Pair(Long.valueOf(applicationExitInfo.getTimestamp()), Integer.valueOf(applicationExitInfo.getPid())))) {
                    arrayList2.add(obj2);
                }
            }
            List listI0 = CollectionsKt.i0(arrayList2, new sq8());
            jSONObjectPut.put(NotificationCompat.CATEGORY_STATUS, "available").put("matched_anrs", listI0.size()).put("record_limit_reached", listI0.size() > 5).put("query_limit_reached", historicalProcessExitReasons.size() >= 32);
            for (ApplicationExitInfo applicationExitInfo2 : CollectionsKt.l0(listI0, 5)) {
                JSONObject jSONObjectPut2 = new JSONObject().put("timestamp_ms", applicationExitInfo2.getTimestamp()).put("pid", applicationExitInfo2.getPid()).put("process_name", applicationExitInfo2.getProcessName()).put("reason", applicationExitInfo2.getReason()).put("pss_kb", applicationExitInfo2.getPss()).put("rss_kb", applicationExitInfo2.getRss()).put("importance", applicationExitInfo2.getImportance());
                jSONObjectPut2.getClass();
                try {
                    InputStream traceInputStream = applicationExitInfo2.getTraceInputStream();
                    if (traceInputStream == null) {
                        jSONObjectPut2.put("trace_status", "unavailable");
                        bArr = null;
                    } else {
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            byte[] bArr2 = new byte[8192];
                            while (byteArrayOutputStream.size() <= 1048576 && (i2 = traceInputStream.read(bArr2, 0, Math.min(8192, 1048577 - byteArrayOutputStream.size()))) >= 0) {
                                if (i2 == 0) {
                                    throw new IOException("Empty trace read");
                                }
                                byteArrayOutputStream.write(bArr2, 0, i2);
                                jSONObjectPut2.put("trace_status", "read_failed").put("error", e.getClass().getSimpleName());
                                bArr = null;
                            }
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            jSONObjectPut2.put("trace_truncated", byteArray.length > 1048576).put("trace_status", byteArray.length == 0 ? "empty" : "available");
                            if (byteArray.length == 0) {
                                bArrCopyOf = null;
                            } else {
                                bArrCopyOf = Arrays.copyOf(byteArray, Math.min(byteArray.length, ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES));
                                jSONObjectPut2.put("trace_file", "anr.trace").put("trace_bytes", bArrCopyOf.length);
                            }
                            traceInputStream.close();
                            bArr = bArrCopyOf;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                l8c.b(traceInputStream, th);
                                throw th2;
                            }
                        }
                    }
                } catch (Exception e) {
                    jSONObjectPut2.put("trace_status", "read_failed").put("error", e.getClass().getSimpleName());
                    bArr = null;
                }
                String str = "system-anr/" + applicationExitInfo2.getTimestamp() + "-" + applicationExitInfo2.getPid();
                if (bArr != null) {
                    zipOutputStream.putNextEntry(new ZipEntry(str.concat("/anr.trace")));
                    zipOutputStream.write(bArr);
                    zipOutputStream.closeEntry();
                }
                String strConcat = str.concat("/metadata.json");
                String string = jSONObjectPut2.toString();
                string.getClass();
                byte[] bytes = string.getBytes(Charsets.UTF_8);
                bytes.getClass();
                zipOutputStream.putNextEntry(new ZipEntry(strConcat));
                zipOutputStream.write(bytes);
                zipOutputStream.closeEntry();
            }
            return jSONObjectPut;
        } catch (Exception e2) {
            JSONObject jSONObjectPut3 = jSONObjectPut.put(NotificationCompat.CATEGORY_STATUS, "query_failed").put("error", e2.getClass().getSimpleName());
            jSONObjectPut3.getClass();
            return jSONObjectPut3;
        }
    }

    public static Rect d(WindowManager windowManager) {
        return windowManager.getCurrentWindowMetrics().getBounds();
    }

    public static final DisplayMetrics e(Context context) {
        context.getClass();
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        displayMetrics.getClass();
        return displayMetrics;
    }

    public static final ap8 f(ViewGroup viewGroup, View view) {
        if (view.getParent() == null) {
            return null;
        }
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        try {
            viewGroup.offsetDescendantRectToMyCoords(view, rect);
            return new ap8(rect.left, rect.top, view.getWidth(), view.getHeight());
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0052  */
    public static final e53 g(View view) {
        e53 e53Var;
        Insets insets;
        view.getClass();
        if (view.getHeight() == 0) {
            return null;
        }
        View rootView = view.getRootView();
        rootView.getClass();
        if (Build.VERSION.SDK_INT >= 30) {
            WindowInsets rootWindowInsets = rootView.getRootWindowInsets();
            if (rootWindowInsets == null || (insets = rootWindowInsets.getInsets(WindowInsets.Type.statusBars() | WindowInsets.Type.displayCutout() | WindowInsets.Type.navigationBars() | WindowInsets.Type.captionBar())) == null) {
                e53Var = null;
            } else {
                e53Var = new e53(insets.top, insets.right, insets.bottom, insets.left);
            }
        } else {
            WindowInsets rootWindowInsets2 = rootView.getRootWindowInsets();
            if (rootWindowInsets2 == null) {
                e53Var = null;
            } else {
                e53Var = new e53(rootWindowInsets2.getSystemWindowInsetTop(), rootWindowInsets2.getSystemWindowInsetRight(), Math.min(rootWindowInsets2.getSystemWindowInsetBottom(), rootWindowInsets2.getStableInsetBottom()), rootWindowInsets2.getSystemWindowInsetLeft());
            }
        }
        if (e53Var == null) {
            return null;
        }
        float width = rootView.getWidth();
        float height = rootView.getHeight();
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return new e53(Math.max(e53Var.a - rect.top, 0.0f), Math.max(Math.min((view.getWidth() + rect.left) - width, 0.0f) + e53Var.b, 0.0f), Math.max(Math.min((view.getHeight() + rect.top) - height, 0.0f) + e53Var.c, 0.0f), Math.max(e53Var.d - rect.left, 0.0f));
    }

    public static final float h(Context context) {
        context.getClass();
        return e(context).density;
    }

    public static final Size i(Context context) {
        WindowManager windowManager;
        Size size;
        context.getClass();
        Size size2 = null;
        try {
            context.getClass();
            try {
                Object systemService = context.getSystemService("window");
                if (!(systemService instanceof WindowManager)) {
                    systemService = null;
                }
                windowManager = (WindowManager) systemService;
            } catch (Throwable unused) {
                windowManager = null;
            }
            if (windowManager != null) {
                if (Build.VERSION.SDK_INT >= 30) {
                    Rect bounds = windowManager.getMaximumWindowMetrics().getBounds();
                    size = new Size(bounds.width(), bounds.height());
                } else {
                    Display defaultDisplay = windowManager.getDefaultDisplay();
                    if (defaultDisplay != null) {
                        Point point = new Point();
                        defaultDisplay.getRealSize(point);
                        size = new Size(point.x, point.y);
                    } else {
                        size = null;
                    }
                }
                if (size != null && size.getWidth() > 0 && size.getHeight() > 0) {
                    size2 = size;
                }
            }
        } catch (Throwable unused2) {
        }
        if (size2 != null) {
            return size2;
        }
        DisplayMetrics displayMetricsE = e(context);
        return new Size(displayMetricsE.widthPixels, displayMetricsE.heightPixels);
    }

    public static void j(EditorInfo editorInfo, CharSequence charSequence) {
        editorInfo.setInitialSurroundingSubText(charSequence, 0);
    }

    public static final void k(View view) {
        final int iSystemBars = WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout();
        view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: jfb
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                e.a(iSystemBars, view2, windowInsets);
                return windowInsets;
            }
        });
    }

    public static void l(Surface surface, float f) {
        try {
            surface.setFrameRate(f, f == 0.0f ? 0 : 1);
        } catch (IllegalStateException e) {
            te6.c0("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e);
        }
    }
}
