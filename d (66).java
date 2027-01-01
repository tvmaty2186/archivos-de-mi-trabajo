package androidx.compose.ui.semantics;

import defpackage.mz8;
import defpackage.so;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    public static final f a = new f("ContentDescription", new Function2<List<? extends String>, List<? extends String>, List<? extends String>>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$ContentDescription$1
        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final List<String> invoke(@Nullable List<String> list, @NotNull List<String> list2) {
            list2.getClass();
            if (list == null) {
                return list2;
            }
            ArrayList arrayList = new ArrayList(list);
            arrayList.addAll(list2);
            return arrayList;
        }
    });
    public static final f b = new f("StateDescription");
    public static final f c = new f("ProgressBarRangeInfo");
    public static final f d = new f("PaneTitle", new Function2<String, String, String>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$PaneTitle$1
        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final String invoke(@Nullable String str, @NotNull String str2) {
            str2.getClass();
            throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
        }
    });
    public static final f e = new f("SelectableGroup");
    public static final f f = new f("CollectionInfo");
    public static final f g = new f("CollectionItemInfo");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final f f165h = new f("Heading");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final f f166i = new f("Disabled");
    public static final f j = new f("LiveRegion");
    public static final f k = new f("Focused");
    public static final f l = new f("InvisibleToUser", new Function2<Unit, Unit, Unit>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$InvisibleToUser$1
        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Unit invoke(@Nullable Unit unit, @NotNull Unit unit2) {
            unit2.getClass();
            return unit;
        }
    });
    public static final f m = new f("HorizontalScrollAxisRange");
    public static final f n = new f("VerticalScrollAxisRange");
    public static final f o;
    public static final f p;
    public static final f q;
    public static final f r;
    public static final f s;
    public static final f t;
    public static final f u;
    public static final f v;
    public static final f w;

    static {
        new Function2<Unit, Unit, Unit>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$IsPopup$1
            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Unit invoke(@Nullable Unit unit, @NotNull Unit unit2) {
                unit2.getClass();
                throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
            }
        }.getClass();
        new Function2<Unit, Unit, Unit>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$IsDialog$1
            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Unit invoke(@Nullable Unit unit, @NotNull Unit unit2) {
                unit2.getClass();
                throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
            }
        }.getClass();
        o = new f("Role", new Function2<mz8, mz8, mz8>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$Role$1
            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m100invokeqtAw6s((mz8) obj, ((mz8) obj2).a);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke-qtA-w6s, reason: not valid java name */
            public final mz8 m100invokeqtAw6s(@Nullable mz8 mz8Var, int i2) {
                return mz8Var;
            }
        });
        p = new f("TestTag", new Function2<String, String, String>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$TestTag$1
            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final String invoke(@Nullable String str, @NotNull String str2) {
                str2.getClass();
                return str;
            }
        });
        q = new f("Text", new Function2<List<? extends so>, List<? extends so>, List<? extends so>>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$Text$1
            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final List<so> invoke(@Nullable List<so> list, @NotNull List<so> list2) {
                list2.getClass();
                if (list == null) {
                    return list2;
                }
                ArrayList arrayList = new ArrayList(list);
                arrayList.addAll(list2);
                return arrayList;
            }
        });
        r = new f("EditableText");
        s = new f("TextSelectionRange");
        SemanticsPropertyKey$1.INSTANCE.getClass();
        t = new f("Selected");
        u = new f("ToggleableState");
        v = new f("Password");
        w = new f("Error");
        SemanticsPropertyKey$1.INSTANCE.getClass();
    }
}
