package io.adjoe.sdk.studio.helper;

import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import com.appsflyer.AdRevenueScheme;
import io.adjoe.core.net.cf;
import io.adjoe.core.net.q5;
import io.adjoe.core.net.z3;
import io.adjoe.sdk.Playtime;
import io.adjoe.sdk.internal.o;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lio/adjoe/sdk/studio/helper/MediaUrlBuilder;", "", "<init>", "()V", "", "url", "normalize", "(Ljava/lang/String;)Ljava/lang/String;", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MediaUrlBuilder {

    @NotNull
    public static final MediaUrlBuilder INSTANCE = new MediaUrlBuilder();

    private MediaUrlBuilder() {
    }

    @Nullable
    public final String normalize(@Nullable String url) {
        if (url == null) {
            return null;
        }
        try {
            if (new URL(url).getHost() != null) {
                return url;
            }
        } catch (MalformedURLException unused) {
        }
        try {
            URI uriResolve = new URI("https://prod.adjoe.zone/").resolve(url);
            cf cfVar = (cf) z3.Z.getValue();
            Uri.Builder builderBuildUpon = Uri.parse(uriResolve.toString()).buildUpon();
            String packageName = z3.a().getPackageName();
            packageName.getClass();
            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("Adjoe-AppID", packageName);
            Playtime playtime = Playtime.INSTANCE;
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("Adjoe-SDKVersion", String.valueOf(40502200)).appendQueryParameter("Adjoe-SDKSemVersion", "4.5.2");
            String str = Build.MODEL;
            str.getClass();
            Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("Adjoe-DeviceModelIdentifier", str).appendQueryParameter("Adjoe-DeviceModel", str).appendQueryParameter("Adjoe-ExternalUserID", (String) cfVar.a("g", String.class, null));
            String str2 = Build.VERSION.RELEASE;
            str2.getClass();
            Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("Adjoe-OSVersion", str2).appendQueryParameter("Adjoe-OS", "Android");
            String str3 = (String) CollectionsKt.firstOrNull(StringsKt__StringsKt.split$default(o.b(z3.a()), new String[]{"_"}, false, 0, 6, null));
            if (str3 == null) {
                str3 = "";
            }
            Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("Adjoe-AppLocale", str3).appendQueryParameter("Adjoe-Locale", o.b(z3.a()));
            String str4 = Build.DEVICE;
            str4.getClass();
            Uri.Builder builderAppendQueryParameter6 = builderAppendQueryParameter5.appendQueryParameter("Adjoe-DeviceName", str4).appendQueryParameter("Adjoe-Deviceid", (String) cfVar.a("c", String.class, null)).appendQueryParameter("Adjoe-AppVersion", String.valueOf(o.k(z3.a()))).appendQueryParameter("Adjoe-BrowserUserAgent", (String) cfVar.a("AJDOE_BROWSER_USER_AGENT", String.class, null)).appendQueryParameter("Adjoe-NetworkCountry", o.h(z3.a())).appendQueryParameter("ua_network", (String) cfVar.a("ah", String.class, null)).appendQueryParameter("ua_channel", (String) cfVar.a("ai", String.class, null)).appendQueryParameter("ua_subpublisher_cleartext", (String) cfVar.a("auspc", String.class, null)).appendQueryParameter("ua_subpublisher_encrypted", (String) cfVar.a("auspe", String.class, null)).appendQueryParameter(AdRevenueScheme.PLACEMENT, (String) cfVar.a("aop", String.class, null));
            Point pointM = o.m(z3.a());
            StringBuilder sb = new StringBuilder();
            sb.append(pointM.x);
            sb.append('X');
            sb.append(pointM.y);
            Uri.Builder builderAppendQueryParameter7 = builderAppendQueryParameter6.appendQueryParameter("display_resolution", sb.toString());
            q5 q5Var = q5.BASIC;
            return builderAppendQueryParameter7.appendQueryParameter("Adjoe-IntegrationType", "studio").build().toString();
        } catch (Exception unused2) {
            return null;
        }
    }
}
