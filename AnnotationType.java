package androidx.compose.ui.text;

import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/text/AnnotationType;", "", "Paragraph", "Span", "VerbatimTts", "String", "ui-text_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
final class AnnotationType {
    public static final AnnotationType Paragraph;
    public static final AnnotationType Span;
    public static final AnnotationType String;
    public static final AnnotationType VerbatimTts;
    public static final /* synthetic */ AnnotationType[] a;

    static {
        AnnotationType annotationType = new AnnotationType("Paragraph", 0);
        Paragraph = annotationType;
        AnnotationType annotationType2 = new AnnotationType("Span", 1);
        Span = annotationType2;
        AnnotationType annotationType3 = new AnnotationType("VerbatimTts", 2);
        VerbatimTts = annotationType3;
        AnnotationType annotationType4 = new AnnotationType("String", 3);
        String = annotationType4;
        a = new AnnotationType[]{annotationType, annotationType2, annotationType3, annotationType4};
    }

    public static AnnotationType valueOf(String str) {
        return (AnnotationType) Enum.valueOf(AnnotationType.class, str);
    }

    public static AnnotationType[] values() {
        return (AnnotationType[]) a.clone();
    }
}
