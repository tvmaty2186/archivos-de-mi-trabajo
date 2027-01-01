package io.bidmachine.iab.script;

import defpackage.a79;
import defpackage.b79;
import defpackage.bg9;
import defpackage.bxb;
import defpackage.fp6;
import defpackage.l92;
import defpackage.mqb;
import defpackage.qhc;
import defpackage.zy9;
import io.bidmachine.iab.mraid.MraidWebView;
import io.bidmachine.iab.mraid.e;
import io.bidmachine.rendering.model.ScriptConfig$Type;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.PropertyReference1Impl;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b {
    public final MraidWebView a;
    public final LinkedHashSet b = new LinkedHashSet();

    public b(MraidWebView mraidWebView) {
        this.a = mraidWebView;
    }

    public static String e(String str, List list) {
        list.getClass();
        return CollectionsKt.U(qhc.c(list, ScriptConfig$Type.InlineTag), "", null, null, new PropertyReference1Impl() { // from class: io.bidmachine.iab.script.ScriptInjector$l
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((a79) obj).e;
            }
        }, 30).concat(str);
    }

    public final void a() {
        boolean zF = bxb.F("WEB_MESSAGE_LISTENER");
        fp6 fp6Var = e.a;
        if (!zF) {
            ScriptInjector$b scriptInjector$b = new Function0() { // from class: io.bidmachine.iab.script.ScriptInjector$b
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return "WEB_MESSAGE_LISTENER not supported, skipping";
                }
            };
            scriptInjector$b.getClass();
            fp6Var.getClass();
            l92.f(fp6Var, 5, "ScriptInjector", scriptInjector$b, null, 8);
            return;
        }
        LinkedHashSet<String> linkedHashSet = this.b;
        for (final String str : linkedHashSet) {
            try {
                mqb.g(this.a, str);
                Function0 function0 = new Function0() { // from class: io.bidmachine.iab.script.ScriptInjector$c
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final String invoke() {
                        return "unregistered message listener: " + str;
                    }
                };
                fp6Var.getClass();
                l92.f(fp6Var, 3, "ScriptInjector", function0, null, 8);
            } catch (Throwable th) {
                e.d("ScriptInjector", th);
            }
        }
        linkedHashSet.clear();
    }

    public final void b(final String str) {
        MraidWebView mraidWebView = this.a;
        if (mraidWebView.e) {
            e.b("ScriptInjector", new Function0() { // from class: io.bidmachine.iab.script.ScriptInjector$d
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return "can't evaluate js: WebView is destroyed";
                }
            });
            return;
        }
        if (str == null || str.length() == 0) {
            e.b("ScriptInjector", new Function0() { // from class: io.bidmachine.iab.script.ScriptInjector$e
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return "can't evaluate js: js is empty";
                }
            });
            return;
        }
        try {
            Function0 function0 = new Function0() { // from class: io.bidmachine.iab.script.ScriptInjector$f
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return "evaluating js (" + str.length() + " chars)";
                }
            };
            fp6 fp6Var = e.a;
            fp6Var.getClass();
            l92.f(fp6Var, 3, "ScriptInjector", function0, null, 8);
            mraidWebView.evaluateJavascript(str, new a());
        } catch (Throwable th) {
            e.d("ScriptInjector", th);
            e.b("ScriptInjector", new Function0() { // from class: io.bidmachine.iab.script.ScriptInjector$h
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return "loading url via javascript:";
                }
            });
            mraidWebView.loadUrl("javascript:".concat(str));
        }
    }

    public final void c(String str, final a79 a79Var) {
        Set setA;
        a79Var.getClass();
        boolean zF = bxb.F("DOCUMENT_START_SCRIPT");
        fp6 fp6Var = e.a;
        if (!zF) {
            Function0 function0 = new Function0() { // from class: io.bidmachine.iab.script.ScriptInjector$j
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return "DOCUMENT_START_SCRIPT not supported, skipping: " + a79Var.a;
                }
            };
            fp6Var.getClass();
            l92.f(fp6Var, 5, "ScriptInjector", function0, null, 8);
            return;
        }
        boolean z = a79Var.d;
        if (str == null || !z) {
            setA = z ? bg9.a("https://localhost") : bg9.a(Marker.ANY_MARKER);
        } else {
            setA = bg9.a(str);
        }
        ScriptConfig$Type scriptConfig$Type = a79Var.c;
        String strC = a79Var.e;
        if ((scriptConfig$Type == null ? -1 : b79.$EnumSwitchMapping$0[scriptConfig$Type.ordinal()]) == 1) {
            strC = zy9.c("\n        (function() {\n          if (document.readyState === 'loading') {\n            document.addEventListener('DOMContentLoaded', function() {\n              " + strC + "\n            });\n          } else {\n            " + strC + "\n          }\n        })();\n    ");
        }
        mqb.a(this.a, strC, setA);
        Function0 function1 = new Function0() { // from class: io.bidmachine.iab.script.ScriptInjector$k
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "injected document-start script: " + a79Var.a;
            }
        };
        fp6Var.getClass();
        l92.f(fp6Var, 3, "ScriptInjector", function1, null, 8);
    }

    public final void d(String str, List list) {
        list.getClass();
        try {
            final List listC = qhc.c(list, ScriptConfig$Type.DocumentStart, ScriptConfig$Type.DocumentEnd);
            Iterator it = listC.iterator();
            while (it.hasNext()) {
                c(str, (a79) it.next());
            }
            Function0 function0 = new Function0() { // from class: io.bidmachine.iab.script.ScriptInjector$i
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return "installed " + listC.size() + " document-start scripts";
                }
            };
            fp6 fp6Var = e.a;
            fp6Var.getClass();
            l92.f(fp6Var, 3, "ScriptInjector", function0, null, 8);
        } catch (Throwable th) {
            e.d("ScriptInjector", th);
        }
    }
}
