package io.adjoe.core.net;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import defpackage.d5c;
import defpackage.qub;
import defpackage.s09;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.sdk.R;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class kf {
    public static final void a(Context context, qg qgVar) {
        context.getClass();
        qgVar.getClass();
        try {
            Bitmap bitmapA = o1.a(context, qgVar.d);
            Bitmap bitmapA2 = o1.a(context, context.getPackageName());
            if (bitmapA != null && bitmapA2 != null) {
                View viewInflate = LayoutInflater.from(context).inflate(R.layout.adjoe_sdk_reward_toast, (ViewGroup) null);
                try {
                    viewInflate.getBackground().setColorFilter(Color.parseColor("#FFFFFF"), PorterDuff.Mode.SRC_ATOP);
                } catch (Exception e) {
                    JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Could not parse color ".concat("#FFFFFF"));
                    logWarn.withTag(f7.s);
                    logWarn.withError(e);
                    logWarn.log();
                }
                ImageView imageView = (ImageView) viewInflate.findViewById(R.id.publisher_icon_view);
                s09 s09Var = new s09(context.getResources(), bitmapA2);
                s09Var.a();
                imageView.setImageDrawable(s09Var);
                ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.partner_icon_view);
                s09 s09Var2 = new s09(context.getResources(), bitmapA);
                s09Var2.a();
                imageView2.setImageDrawable(s09Var2);
                ((TextView) viewInflate.findViewById(R.id.reward_amount_view)).setText(String.format(Locale.getDefault(), "+%s", Arrays.copyOf(new Object[]{qgVar.b}, 1)));
                ((TextView) viewInflate.findViewById(R.id.currency_view)).setText(qgVar.a);
                a(context, viewInflate);
            }
        } catch (Exception e2) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Unexpected error in toastReward"), new LogTag[]{f7.s}, e2);
        }
    }

    public static final void b(Context context, View view) {
        context.getClass();
        try {
            Toast toast = new Toast(context.getApplicationContext());
            toast.setView(view);
            toast.setGravity(49, 0, 0);
            toast.setDuration(1);
            toast.show();
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Unexpected error in toast"), new LogTag[]{f7.s}, e);
        }
    }

    public static void a(Context context, View view) {
        new Handler(context.getMainLooper()).post(new d5c(4, context, (Object) view));
    }
}
