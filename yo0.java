package defpackage;

import android.graphics.Color;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.cmsrn.bundle.f;
import com.newleaf.app.android.victor.config.CommonWebViewConfigKt;
import com.newleaf.app.android.victor.download.d;
import com.newleaf.app.android.victor.hall.discover.ContinuousWatchView2;
import com.newleaf.app.android.victor.hall.discover.floating.ComebackFloatingView;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.view.BookCoverView;
import com.newleaf.app.android.victor.webReward.WebProtocol;
import io.ktor.http.CookieKt;
import io.ktor.http.CookieUtilsKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.cio.ConnectionOptions;
import io.ktor.http.cio.internals.AsciiCharTree;
import io.ktor.http.cio.internals.CharsKt;
import io.ktor.util.CaseInsensitiveString;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class yo0 implements Function1 {
    public final /* synthetic */ int a;

    public /* synthetic */ yo0(int i2) {
        this.a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        Object objH;
        File parentFile;
        String str;
        String str2;
        String str3;
        String str4 = "";
        switch (this.a) {
            case 0:
                u23 u23Var = (u23) obj;
                LinkedHashMap linkedHashMap = BookCoverView.I;
                u23Var.getClass();
                u23Var.a(ji1.g(R.color.rs_texticon_default_primary));
                return Unit.a;
            case 1:
                u23 u23Var2 = (u23) obj;
                LinkedHashMap linkedHashMap2 = BookCoverView.I;
                u23Var2.getClass();
                u23Var2.a(ji1.g(R.color.rs_texticon_default_tertiary));
                return Unit.a;
            case 2:
                u23 u23Var3 = (u23) obj;
                u23Var3.getClass();
                u23Var3.a(Color.parseColor("#FFFFFF"));
                return Unit.a;
            case 3:
                u23 u23Var4 = (u23) obj;
                u23Var4.getClass();
                u23Var4.a(Color.parseColor("#E83A57"));
                return Unit.a;
            case 4:
                u23 u23Var5 = (u23) obj;
                u23Var5.getClass();
                u23Var5.a(Color.parseColor("#FFFFFF"));
                return Unit.a;
            case 5:
                ((String) obj).getClass();
                try {
                    px8 px8Var = Result.Companion;
                    File file = new File(AppConfig.INSTANCE.getApplication().getFilesDir(), "cmsrn");
                    if (!file.exists() && !file.mkdirs() && (parentFile = file.getParentFile()) != null) {
                        file = parentFile;
                    }
                    objH = Result.m806constructorimpl(Boolean.valueOf(file.getUsableSpace() > 10485760));
                    break;
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th);
                }
                Boolean bool = Boolean.TRUE;
                if (Result.m812isFailureimpl(objH)) {
                    objH = bool;
                }
                Boolean bool2 = (Boolean) objH;
                bool2.booleanValue();
                return bool2;
            case 6:
                au0 au0Var = (au0) obj;
                au0Var.getClass();
                return f.h(au0Var);
            case 7:
                String str5 = (String) obj;
                str5.getClass();
                d.a(str5);
                return Unit.a;
            case 8:
                String str6 = (String) obj;
                str6.getClass();
                zy5.a.f("CMSRN-Downloader", str6);
                return Unit.a;
            case 9:
                CharSequence charSequence = (CharSequence) obj;
                charSequence.getClass();
                return charSequence.toString();
            case 10:
                CaseInsensitiveString caseInsensitiveString = (CaseInsensitiveString) obj;
                caseInsensitiveString.getClass();
                return caseInsensitiveString.a;
            case 11:
                String str7 = (String) obj;
                str7.getClass();
                return new CaseInsensitiveString(str7);
            case 12:
                b21 b21Var = (b21) obj;
                b21Var.getClass();
                z11 z11Var = b21Var.d;
                return (z11Var == null || (str = z11Var.c) == null) ? "" : str;
            case 13:
                HttpMethod httpMethod = (HttpMethod) obj;
                AsciiCharTree asciiCharTree = CharsKt.a;
                httpMethod.getClass();
                return Integer.valueOf(httpMethod.a.length());
            case 14:
                String str8 = (String) obj;
                int i2 = ComebackFloatingView.E;
                str8.getClass();
                int iHashCode = str8.hashCode();
                if (iHashCode == -1126242307) {
                    return !str8.equals("_scene_name") ? "" : "main_scene";
                }
                if (iHashCode != -605221700) {
                    if (iHashCode != 1143655121 || !str8.equals("appEntry")) {
                        return "";
                    }
                } else if (!str8.equals("_page_name")) {
                    return "";
                }
                return "discover";
            case 15:
                int i3 = ComebackFloatingView.E;
                ((WebProtocol) obj).getClass();
                return Boolean.FALSE;
            case 16:
                rea.j(((ErrException) obj).getMsg());
                return Unit.a;
            case 17:
                rea.j(((ErrException) obj).getMsg());
                return Unit.a;
            case 18:
                ((Boolean) obj).booleanValue();
                return Unit.a;
            case 19:
                ErrException errException = (ErrException) obj;
                errException.getClass();
                rv.C("RS_COMIC", "comic heartbeat->>> " + errException);
                return Unit.a;
            case 20:
                return CommonWebViewConfigKt.buildWebViewDiagnostic$lambda$0((Pair) obj);
            case 21:
                u23 u23Var6 = (u23) obj;
                u23Var6.getClass();
                u23Var6.b(1.5f);
                u23Var6.g = true;
                u23Var6.f4253h = 1;
                return Unit.a;
            case 22:
                u23 u23Var7 = (u23) obj;
                u23Var7.getClass();
                u23Var7.b(1.5f);
                u23Var7.g = true;
                u23Var7.f4253h = 1;
                return Unit.a;
            case 23:
                Pair pair = (Pair) obj;
                int i4 = ConnectionOptions.e;
                pair.getClass();
                return Integer.valueOf(((String) pair.getFirst()).length());
            case 24:
                u23 u23Var8 = (u23) obj;
                int i5 = ContinuousWatchView2.M;
                u23Var8.getClass();
                u23Var8.a(ji1.g(R.color.color_ffffff_alpha_50));
                return Unit.a;
            case 25:
                return Boolean.valueOf(CookieUtilsKt.a(((Character) obj).charValue()));
            case 26:
                return Boolean.valueOf(CookieUtilsKt.c(((Character) obj).charValue()));
            case 27:
                return Boolean.valueOf(CookieUtilsKt.a(((Character) obj).charValue()));
            case 28:
                MatchResult matchResult = (MatchResult) obj;
                Set set = CookieKt.a;
                matchResult.getClass();
                MatchGroup matchGroupB = matchResult.b().b(2);
                if (matchGroupB == null || (str2 = matchGroupB.a) == null) {
                    str2 = "";
                }
                MatchGroup matchGroupB2 = matchResult.b().b(4);
                if (matchGroupB2 != null && (str3 = matchGroupB2.a) != null) {
                    str4 = str3;
                }
                return new Pair(str2, str4);
            default:
                Pair pair2 = (Pair) obj;
                Set set2 = CookieKt.a;
                pair2.getClass();
                return (kotlin.text.d.y((String) pair2.getSecond(), "\"", false) && kotlin.text.d.o((String) pair2.getSecond(), "\"", false)) ? Pair.copy$default(pair2, null, StringsKt.c0((String) pair2.getSecond()), 1, null) : pair2;
        }
    }
}
