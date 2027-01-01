package io.adjoe.core.net;

import android.app.Activity;
import android.graphics.Color;
import defpackage.qub;
import io.adjoe.R;
import io.adjoe.localization.Localization;
import io.adjoe.localization.LocalizationKey;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.utils.widget.notification.AdjoeNotification;
import io.adjoe.utils.widget.notification.AdjoeNotificationParam;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class dd {
    public final Localization a;
    public final x1 b;
    public final AdjoeNotification c;

    public dd(Localization localization, x1 x1Var, AdjoeNotification adjoeNotification) {
        localization.getClass();
        x1Var.getClass();
        adjoeNotification.getClass();
        this.a = localization;
        this.b = x1Var;
        this.c = adjoeNotification;
    }

    public final void a(Activity activity, LocalizationKey localizationKey, LocalizationKey localizationKey2) {
        boolean z = this.b.a.get("config_LoginNotificationShowIcon", true);
        String str = this.b.a.get("config_LoginNotificationIconURL");
        String str2 = this.b.a.get("config_bundle_highlightColor");
        int color = Color.parseColor("#390754");
        if (str2 != null) {
            try {
                color = Color.parseColor(str2);
            } catch (Exception e) {
                qub.r(((JoeLogger) e7.a.getValue()).warn("Error parsing color"), new LogTag[]{f7.f}, e);
            }
        }
        AdjoeNotificationParam.Builder builder = new AdjoeNotificationParam.Builder();
        String strLocalizedStringFor = this.a.localizedStringFor(localizationKey);
        strLocalizedStringFor.getClass();
        builder.a = strLocalizedStringFor;
        String strLocalizedStringFor2 = this.a.localizedStringFor(localizationKey2);
        strLocalizedStringFor2.getClass();
        builder.b = strLocalizedStringFor2;
        builder.f = Integer.valueOf(color);
        if (z) {
            builder.c = Integer.valueOf(R.drawable.rc_small);
            builder.d = str;
        }
        this.c.show(activity, builder.build());
    }
}
