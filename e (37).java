package io.bidmachine.iab.mraid;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import defpackage.dv9;
import defpackage.ep6;
import defpackage.fp6;
import defpackage.kp6;
import defpackage.l92;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class e {
    public static final fp6 a = new fp6("MraidLog");
    public static int b = 6;
    public static String c;
    public static String d;

    public static final void a(String str, final String str2, final Object... objArr) {
        Function0 function0 = new Function0() { // from class: io.bidmachine.iab.mraid.MraidLog$a
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                String str3 = str2;
                if (str3 == null) {
                    str3 = "";
                }
                Object[] objArr2 = objArr;
                Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
                return String.format(str3, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            }
        };
        fp6 fp6Var = a;
        fp6Var.getClass();
        l92.f(fp6Var, 3, str, function0, null, 8);
    }

    public static final void b(String str, Function0 function0) {
        function0.getClass();
        fp6 fp6Var = a;
        fp6Var.getClass();
        l92.f(fp6Var, 3, str, function0, null, 8);
    }

    public static final void c(String str, final String str2, final Object... objArr) {
        Function0 function0 = new Function0() { // from class: io.bidmachine.iab.mraid.MraidLog$b
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                String str3 = str2;
                if (str3 == null) {
                    str3 = "";
                }
                Object[] objArr2 = objArr;
                Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
                return String.format(str3, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            }
        };
        fp6 fp6Var = a;
        fp6Var.getClass();
        l92.f(fp6Var, 6, str, function0, null, 8);
    }

    public static final void d(String str, Throwable th) {
        fp6 fp6Var = a;
        fp6Var.getClass();
        l92.f(fp6Var, 6, str, null, th, 4);
    }

    public static final View e(Context context, View view) {
        List list = kp6.a;
        View viewFindViewById = context instanceof Activity ? ((Activity) context).getWindow().getDecorView().findViewById(R.id.content) : null;
        if (viewFindViewById != null) {
            return viewFindViewById;
        }
        View rootView = view.getRootView();
        if (rootView == null) {
            return null;
        }
        View viewFindViewById2 = rootView.findViewById(R.id.content);
        return viewFindViewById2 == null ? rootView : viewFindViewById2;
    }

    public static final Map f(final String str, ep6 ep6Var) {
        Map mapD;
        ep6Var.getClass();
        Function0 function0 = new Function0() { // from class: io.bidmachine.iab.mraid.MraidUtils$a
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return str;
            }
        };
        fp6 fp6Var = a;
        fp6Var.getClass();
        l92.f(fp6Var, 3, "parseCommandUrl", function0, null, 8);
        final String strE = ep6Var.e(str);
        int iS = StringsKt.S(strE, '?', 0, 6);
        if (kp6.a(iS)) {
            String strSubstring = strE.substring(0, iS);
            MapBuilder mapBuilder = new MapBuilder();
            Iterator it = StringsKt.d0(strE.substring(iS + 1), new char[]{'&'}, 6).iterator();
            while (it.hasNext()) {
                List listD0 = StringsKt.d0((String) it.next(), new char[]{'='}, 2);
                if (listD0.size() == 2) {
                    mapBuilder.put(listD0.get(0), listD0.get(1));
                }
            }
            mapD = mapBuilder.build();
            strE = strSubstring;
        } else {
            mapD = kotlin.collections.b.d();
        }
        if (!ep6Var.m(strE)) {
            Function0 function1 = new Function0() { // from class: io.bidmachine.iab.mraid.MraidUtils$b
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return dv9.l(new StringBuilder(), strE, " is unknown");
                }
            };
            fp6Var.getClass();
            l92.f(fp6Var, 5, "command", function1, null, 8);
            return null;
        }
        if (ep6Var.a(strE, mapD)) {
            MapBuilder mapBuilder2 = new MapBuilder();
            mapBuilder2.put("command", strE);
            mapBuilder2.putAll(mapD);
            return mapBuilder2.build();
        }
        Function0 function2 = new Function0() { // from class: io.bidmachine.iab.mraid.MraidUtils$c
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return dv9.l(new StringBuilder("URL "), str, " is missing parameters");
            }
        };
        fp6Var.getClass();
        l92.f(fp6Var, 5, "command", function2, null, 8);
        return null;
    }

    public static final String g(String str) {
        str.getClass();
        List listB = kp6.b(str);
        int iC = kp6.c(str, TJAdUnitConstants.String.HTML, listB);
        boolean zA = kp6.a(iC);
        boolean zA2 = kp6.a(kp6.c(str, TtmlNode.TAG_HEAD, listB));
        boolean zA3 = kp6.a(kp6.c(str, TtmlNode.TAG_BODY, listB));
        if ((!zA && (zA2 || zA3)) || (zA && !zA3)) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        if (!zA) {
            sb.insert(0, "<html><head></head><body><div align=\"center\">");
            sb.append("</div></body></html>");
        } else if (!zA2) {
            sb.insert(iC, "<head></head>");
        }
        if (sb.length() != 0) {
            String string = sb.toString();
            int iC2 = kp6.c(string, TtmlNode.TAG_HEAD, kp6.b(string));
            if (kp6.a(iC2)) {
                sb.insert(iC2, "<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0, minimum-scale=1.0, maximum-scale=1.0, user-scalable=no\" /><style>body { margin:0; padding:0;}*:not(input) { -webkit-touch-callout:none; -webkit-user-select:none; -webkit-text-size-adjust:none; -webkit-tap-highlight-color: rgba(0, 0, 0, 0); }</style>");
            }
        }
        return sb.toString();
    }
}
