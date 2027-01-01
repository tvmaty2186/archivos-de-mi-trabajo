package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tapjoy.TJAdUnitConstants;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcyk extends FrameLayout implements ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    private final Context zza;
    private View zzb;

    private zzcyk(Context context) {
        super(context);
        this.zza = context;
    }

    public static zzcyk zza(Context context, View view, zzflq zzflqVar) {
        Resources resources;
        DisplayMetrics displayMetrics;
        zzcyk zzcykVar = new zzcyk(context);
        List list = zzflqVar.zzu;
        if (!list.isEmpty() && (resources = zzcykVar.zza.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            zzflr zzflrVar = (zzflr) list.get(0);
            float f = zzflrVar.zza;
            float f2 = displayMetrics.density;
            zzcykVar.setLayoutParams(new FrameLayout.LayoutParams((int) (f * f2), (int) (zzflrVar.zzb * f2)));
        }
        zzcykVar.zzb = view;
        zzcykVar.addView(view);
        com.google.android.gms.ads.internal.zzt.zzC();
        zzchi.zzb(zzcykVar, zzcykVar);
        com.google.android.gms.ads.internal.zzt.zzC();
        zzchi.zza(zzcykVar, zzcykVar);
        JSONObject jSONObject = zzflqVar.zzah;
        RelativeLayout relativeLayout = new RelativeLayout(zzcykVar.zza);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("header");
        if (jSONObjectOptJSONObject != null) {
            zzcykVar.zzb(jSONObjectOptJSONObject, relativeLayout, 10);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("footer");
        if (jSONObjectOptJSONObject2 != null) {
            zzcykVar.zzb(jSONObjectOptJSONObject2, relativeLayout, 12);
        }
        zzcykVar.addView(relativeLayout);
        return zzcykVar;
    }

    private final void zzb(JSONObject jSONObject, RelativeLayout relativeLayout, int i2) {
        TextView textView = new TextView(this.zza);
        textView.setTextColor(-1);
        textView.setBackgroundColor(-16777216);
        textView.setGravity(17);
        textView.setText(jSONObject.optString("text", ""));
        textView.setTextSize((float) jSONObject.optDouble("text_size", 11.0d));
        int iZzc = zzc(jSONObject.optDouble("padding", 0.0d));
        textView.setPadding(0, iZzc, 0, iZzc);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, zzc(jSONObject.optDouble(TJAdUnitConstants.String.HEIGHT, 15.0d)));
        layoutParams.addRule(i2);
        relativeLayout.addView(textView, layoutParams);
    }

    private final int zzc(double d) {
        com.google.android.gms.ads.internal.client.zzay.zza();
        return com.google.android.gms.ads.internal.util.client.zzf.zzE(this.zza, (int) d);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        this.zzb.setY(-iArr[1]);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        this.zzb.setY(-iArr[1]);
    }
}
