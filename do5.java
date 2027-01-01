package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemClock;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.google.android.gms.fido.u2f.api.common.ErrorResponseData;
import com.google.android.gms.internal.playcore_hsdp.zzg;
import com.google.android.play.core.hsdp.service.HsdpLoadingPanelContainer;
import com.google.android.play.core.hsdp.service.HsdpShimActivity;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.newleaf.app.android.victor.R;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class do5 implements fl4 {
    public boolean a;
    public boolean b;
    public boolean c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f2638h;

    public do5(Context context, zzg zzgVar, zzg zzgVar2, boolean z, boolean z2, boolean z3) {
        boolean z4 = false;
        if (z3 && (context instanceof Activity)) {
            z4 = true;
        }
        sac sacVar = context instanceof Activity ? new sac((Activity) context) : null;
        this.f2638h = null;
        this.d = context;
        this.e = zzgVar;
        this.f = zzgVar2;
        this.a = z;
        this.b = z2;
        this.c = z4;
        this.g = sacVar;
    }

    public static void h(String str, dl4 dl4Var, Map map, scc sccVar, Activity activity) {
        int iM = n39.M(activity, activity.getResources().getConfiguration().screenWidthDp);
        int iN = n39.N(activity);
        bhc bhcVar = (bhc) sccVar;
        Activity activity2 = bhcVar.b;
        String packageName = activity2.getPackageName();
        IBinder windowToken = activity2.getWindow().getDecorView().getWindowToken();
        if (windowToken == null) {
            j2b.h("Window token is null, cannot open HPOA service.");
            return;
        }
        gfc gfcVar = new gfc(bhcVar, str, packageName, windowToken, iM, iN, dl4Var, map);
        wbc wbcVar = bhcVar.a;
        if (wbcVar == null) {
            Log.e("HpoaClientImpl", "HPOA service is not available");
            return;
        }
        Bundle bundleC = yz0.c("appId", str, "callerId", packageName);
        bundleC.putBinder("windowToken", windowToken);
        wbcVar.a(new ky0(bhcVar, 18, bundleC, gfcVar));
    }

    public float[] a(Object obj) {
        float[] fArrJ = (float[]) this.f2638h;
        if (fArrJ == null) {
            fArrJ = c94.j();
            this.f2638h = fArrJ;
        }
        if (this.b) {
            this.c = f94.w(b(obj), fArrJ);
            this.b = false;
        }
        if (this.c) {
            return fArrJ;
        }
        return null;
    }

    public float[] b(Object obj) {
        float[] fArrJ = (float[]) this.g;
        if (fArrJ == null) {
            fArrJ = c94.j();
            this.g = fArrJ;
        }
        if (!this.a) {
            return fArrJ;
        }
        Matrix matrix = (Matrix) this.e;
        if (matrix == null) {
            matrix = new Matrix();
            this.e = matrix;
        }
        ((Function2) this.d).invoke(obj, matrix);
        Matrix matrix2 = (Matrix) this.f;
        if (matrix2 == null || !matrix.equals(matrix2)) {
            hya.o0(fArrJ, matrix);
            this.e = matrix2;
            this.f = matrix;
        }
        this.a = false;
        return fArrJ;
    }

    public void c(String str) {
        eac eacVar = (eac) ((ohc) ((zzg) this.f).zza());
        if (((tac) eacVar.c.get(str)) != null) {
            Bundle bundle = new Bundle();
            bundle.putString("callingPackage", eacVar.a.getPackageName());
            bundle.putString("targetPackage", str);
            bundle.putString("sdkVersion", "2.0.0");
            bundle.putLong("requestTimestampMs", SystemClock.elapsedRealtime());
            eacVar.b.a(new y7a(26, eacVar, bundle));
        }
        f();
    }

    public void d() {
        this.a = true;
        this.b = true;
    }

    public void e(String str, String str2, dl4 dl4Var, Map map, boolean z) throws PackageManager.NameNotFoundException {
        zzg zzgVar = (zzg) this.e;
        Context context = (Context) this.d;
        Intent intentY0 = hya.y0(str, str2, context.getPackageName(), map);
        if (!this.b) {
            Activity activity = (Activity) context;
            if (((sac) this.g) == null) {
                j2b.h("hsdpLoadingPanel cannot be null when using activity-based HSDP.");
                return;
            }
            intentY0.addFlags(536870912);
            intentY0.addFlags(262144);
            if (activity.getPackageManager().resolveActivity(intentY0, 65536) != null) {
                g();
                Log.i("HsdpDeepLinkServiceImpl", "HSDP Activity found.");
                activity.startActivityForResult(intentY0, 0);
                dl4Var.onDeepLinkStarted();
                h(str, dl4Var, map, (scc) zzgVar.zza(), activity);
                return;
            }
            if (!this.a) {
                activity.startActivityForResult(hya.x0(str, str2, map), 0);
                return;
            } else {
                Log.i("HsdpDeepLinkServiceImpl", "HSDP Activity not found. Ignoring error and still showing HPOA affordance.");
                h(str, dl4Var, map, (scc) zzgVar.zza(), activity);
                return;
            }
        }
        Uri data = intentY0.getData();
        if (data == null) {
            Bundle bundle = new Bundle();
            bundle.putString(ErrorResponseData.JSON_ERROR_MESSAGE, "Deeplink URL is null.");
            dl4Var.onError(bundle);
            return;
        }
        String string = data.toString();
        if (context instanceof Activity) {
            zzg zzgVar2 = (zzg) this.f;
            Activity activity2 = (Activity) context;
            wdc wdcVar = (wdc) ((eac) ((ohc) zzgVar2.zza())).b.k;
            if (wdcVar == null || !wdcVar.asBinder().isBinderAlive()) {
                g();
            }
            ((eac) ((ohc) zzgVar2.zza())).a(str, string, activity2.getWindow().getDecorView().getWindowToken(), n39.M(activity2, activity2.getResources().getConfiguration().screenWidthDp), n39.N(activity2), z, !this.c ? new iac(this, dl4Var, activity2, str, str2, map) : new lac(this, dl4Var, activity2, str, str2, map));
            return;
        }
        Intent intent = new Intent(context, (Class<?>) HsdpShimActivity.class);
        intent.putExtra("target_package_name", str);
        intent.putExtra("referrer", str2);
        intent.putExtra("auto_trigger", z);
        intent.putExtra("deeplink_url", string);
        if (map != null) {
            Bundle bundle2 = new Bundle();
            for (Map.Entry entry : map.entrySet()) {
                bundle2.putString((String) entry.getKey(), (String) entry.getValue());
            }
            intent.putExtra("extra_query_params_bundle", bundle2);
        }
        intent.addFlags(262144);
        intent.addFlags(268435456);
        Log.i("HsdpDeepLinkServiceImpl", "Starting HSDP Shim Activity.");
        context.startActivity(intent);
    }

    public void f() {
        if (this.c) {
            Context context = (Context) this.d;
            sac sacVar = (sac) this.g;
            Activity activity = (Activity) context;
            if (sacVar == null) {
                j2b.h("hsdpLoadingPanel cannot be null when loading panel is enabled.");
                return;
            }
            sacVar.c();
            if (((kea) this.f2638h) != null) {
                activity.getApplication().unregisterActivityLifecycleCallbacks((kea) this.f2638h);
                this.f2638h = null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:60:0x012f A[PHI: r16
      0x012f: PHI (r16v4 int) = (r16v0 int), (r16v1 int), (r16v2 int) binds: [B:46:0x00fc, B:61:0x0134, B:55:0x011f] A[DONT_GENERATE, DONT_INLINE]] */
    public void g() throws PackageManager.NameNotFoundException {
        Resources resourcesForApplication;
        int i2;
        Drawable drawable;
        boolean z;
        int i3;
        if (this.c) {
            Context context = (Context) this.d;
            sac sacVar = (sac) this.g;
            Activity activity = (Activity) context;
            if (sacVar == null) {
                j2b.h("hsdpLoadingPanel cannot be null when enabling loading panel.");
                return;
            }
            if (((View) sacVar.d) == null) {
                if (((kea) this.f2638h) != null) {
                    activity.getApplication().unregisterActivityLifecycleCallbacks((kea) this.f2638h);
                }
                this.f2638h = new kea(this, activity);
                activity.getApplication().registerActivityLifecycleCallbacks((kea) this.f2638h);
                Activity activity2 = (Activity) sacVar.b;
                Log.i("HsdpLoadingPanel", "try to showLoading");
                if (((View) sacVar.d) != null) {
                    return;
                }
                Log.i("HsdpLoadingPanel", "showLoading");
                View viewInflate = LayoutInflater.from(activity2).inflate(R.layout.sdk_loading_panel, (ViewGroup) null);
                if (viewInflate == null) {
                    Log.e("HsdpLoadingPanel", "Failed to inflate loading panel layout.");
                    return;
                }
                sacVar.d = viewInflate;
                ((HsdpLoadingPanelContainer) viewInflate).setOnConfigurationChangedListener(new cfa(sacVar, 13));
                View viewFindViewById = viewInflate.findViewById(R.id.hsdp_service_prism_with_loading_indicator);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(0);
                }
                try {
                    resourcesForApplication = activity2.getPackageManager().getResourcesForApplication("com.android.vending");
                } catch (Exception e) {
                    Log.e("HsdpLoadingPanel", "Error getting resources for com.android.vending", e);
                    resourcesForApplication = null;
                }
                ImageView imageView = (ImageView) viewInflate.findViewById(R.id.play_prism);
                if (imageView != null) {
                    if (resourcesForApplication != null) {
                        try {
                            int identifier = resourcesForApplication.getIdentifier("product_logo_play_prism_color_24", "drawable", "com.android.vending");
                            if (identifier != 0) {
                                imageView.setImageDrawable(resourcesForApplication.getDrawable(identifier, activity2.getTheme()));
                                Log.i("HsdpLoadingPanel", "Successfully loaded Play Prism icon as drawable from com.android.vending.");
                            } else {
                                try {
                                    imageView.setImageResource(R.drawable.logo_play_prism_24dp);
                                    Log.i("HsdpLoadingPanel", "Successfully loaded Play Prism icon from local resources.");
                                } catch (RuntimeException e2) {
                                    Log.e("HsdpLoadingPanel", "Error loading Play Prism icon from local resources.", e2);
                                    Log.e("HsdpLoadingPanel", "Failed to load Play Prism icon.");
                                    sacVar.d = null;
                                    return;
                                }
                            }
                        } catch (RuntimeException e3) {
                            Log.e("HsdpLoadingPanel", "Error loading Play Prism icon from com.android.vending.", e3);
                        }
                    } else {
                        imageView.setImageResource(R.drawable.logo_play_prism_24dp);
                        Log.i("HsdpLoadingPanel", "Successfully loaded Play Prism icon from local resources.");
                    }
                }
                ImageButton imageButton = (ImageButton) viewInflate.findViewById(R.id.sdk_dismiss_button);
                if (imageButton != null) {
                    int color = pq1.getColor(activity2, sacVar.d() ? R.color.dismiss_icon_grey_500 : R.color.dismiss_icon_grey_700);
                    if (resourcesForApplication != null) {
                        try {
                            int identifier2 = resourcesForApplication.getIdentifier(sacVar.d() ? "grey_500" : "grey_700", TtmlNode.ATTR_TTS_COLOR, "com.android.vending");
                            if (identifier2 != 0) {
                                color = resourcesForApplication.getColor(identifier2, activity2.getTheme());
                            }
                            int identifier3 = resourcesForApplication.getIdentifier("gs_close_rond100_vd_theme_24", "drawable", "com.android.vending");
                            if (identifier3 != 0) {
                                drawable = resourcesForApplication.getDrawable(identifier3, activity2.getTheme());
                                z = true;
                                i3 = color;
                            } else {
                                z = false;
                                i3 = color;
                                drawable = null;
                            }
                        } catch (RuntimeException e4) {
                            Log.e("HsdpLoadingPanel", "Error loading dismiss icon from com.android.vending.", e4);
                        }
                    } else {
                        z = false;
                        i3 = color;
                        drawable = null;
                    }
                    if (drawable == null) {
                        drawable = jx6.p(activity2, android.R.drawable.ic_menu_close_clear_cancel);
                        z = false;
                    }
                    if (drawable == null) {
                        Log.e("HsdpLoadingPanel", "Failed to load dismiss button.");
                        sacVar.d = null;
                        return;
                    } else {
                        n03.g(drawable, i3);
                        imageButton.setImageDrawable(drawable);
                        imageButton.setOnClickListener(new g5(sacVar));
                        Log.i("HsdpLoadingPanel", "Successfully loaded and tinted dismiss icon from ".concat(true != z ? "local resources." : "com.android.vending."));
                    }
                }
                FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(R.id.content_frame);
                if (frameLayout == null) {
                    Log.e("HsdpLoadingPanel", "content_frame not found in the layout.");
                    i2 = 0;
                } else {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    i2 = 0;
                    gradientDrawable.setCornerRadii(new float[]{n39.M(activity2, 28), n39.M(activity2, 28), n39.M(activity2, 28), n39.M(activity2, 28), 0.0f, 0.0f, 0.0f, 0.0f});
                    gradientDrawable.setColor(pq1.getColor(activity2, sacVar.d() ? R.color.background_dark : R.color.background_light));
                    frameLayout.setBackground(gradientDrawable);
                    frameLayout.setClipToOutline(true);
                }
                View viewFindViewById2 = viewInflate.findViewById(R.id.placeholder_loading);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setVisibility(i2);
                }
                try {
                    int iN = n39.N(activity2);
                    int dimensionPixelSize = activity2.getResources().getDimensionPixelSize(R.dimen.sdk_hsdp_loading_ui_height);
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -2, 2, 40, -3);
                    layoutParams.height = Math.min(activity2.getResources().getDimensionPixelSize(R.dimen.sdk_hsdp_loading_ui_height), (int) (n39.N(activity2) * 0.6f));
                    if (activity2.getResources().getConfiguration().screenWidthDp > 640) {
                        layoutParams.width = n39.M(activity2, 640);
                    }
                    layoutParams.gravity = 81;
                    Log.i("HsdpLoadingPanel", "screenHeight: " + iN + ", loadingUiHeight: " + dimensionPixelSize + ", wmParams.y: " + layoutParams.y);
                    ((WindowManager) sacVar.c).addView(viewInflate, layoutParams);
                    Log.i("HsdpLoadingPanel", "Successfully added view to WindowManager. loadingView size: " + viewInflate.getWidth() + "x" + viewInflate.getHeight());
                    FrameLayout frameLayout2 = (FrameLayout) viewInflate.findViewById(R.id.content_frame);
                    if (frameLayout2 != null) {
                        Log.i("HsdpLoadingPanel", "contentFrame size: " + frameLayout2.getWidth() + "x" + frameLayout2.getHeight());
                    }
                } catch (RuntimeException e5) {
                    Log.e("HsdpLoadingPanel", "Error adding view to WindowManager", e5);
                    sacVar.d = null;
                }
            }
        }
    }

    public do5(Function2 function2) {
        function2.getClass();
        this.d = function2;
        this.a = true;
        this.b = true;
        this.c = true;
    }
}
