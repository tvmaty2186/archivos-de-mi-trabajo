package defpackage;

import androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1;
import androidx.compose.ui.semantics.f;
import defpackage.o3;
import defpackage.x44;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class sa9 {
    public static final f a;
    public static final f b;
    public static final f c;
    public static final f d;
    public static final f e;
    public static final f f;
    public static final f g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final f f4110h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final f f4111i;
    public static final f j;
    public static final f k;
    public static final f l;
    public static final f m;
    public static final f n;
    public static final f o;

    static {
        SemanticsPropertiesKt$ActionPropertyKey$1 semanticsPropertiesKt$ActionPropertyKey$1 = new Function2<o3, o3, o3>() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1
            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final o3 invoke(@Nullable o3 o3Var, @NotNull o3 o3Var2) {
                String str;
                x44 x44Var;
                o3Var2.getClass();
                if (o3Var == null || (str = o3Var.a) == null) {
                    str = o3Var2.a;
                }
                if (o3Var == null || (x44Var = o3Var.b) == null) {
                    x44Var = o3Var2.b;
                }
                return new o3(str, x44Var);
            }
        };
        a = new f("GetTextLayoutResult", semanticsPropertiesKt$ActionPropertyKey$1);
        b = new f("OnClick", semanticsPropertiesKt$ActionPropertyKey$1);
        c = new f("OnLongClick", semanticsPropertiesKt$ActionPropertyKey$1);
        d = new f("ScrollBy", semanticsPropertiesKt$ActionPropertyKey$1);
        e = new f("SetProgress", semanticsPropertiesKt$ActionPropertyKey$1);
        f = new f("SetSelection", semanticsPropertiesKt$ActionPropertyKey$1);
        g = new f("SetText", semanticsPropertiesKt$ActionPropertyKey$1);
        f4110h = new f("CopyText", semanticsPropertiesKt$ActionPropertyKey$1);
        f4111i = new f("CutText", semanticsPropertiesKt$ActionPropertyKey$1);
        j = new f("PasteText", semanticsPropertiesKt$ActionPropertyKey$1);
        k = new f("Expand", semanticsPropertiesKt$ActionPropertyKey$1);
        l = new f("Collapse", semanticsPropertiesKt$ActionPropertyKey$1);
        m = new f("Dismiss", semanticsPropertiesKt$ActionPropertyKey$1);
        n = new f("RequestFocus", semanticsPropertiesKt$ActionPropertyKey$1);
        o = new f("CustomActions");
    }
}
