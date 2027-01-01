package com.facebook.react.uimanager.style;

import defpackage.lz5;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/facebook/react/uimanager/style/LogicalEdge;", "", "<init>", "(Ljava/lang/String;I)V", "", "toSpacingType", "()I", "Companion", "lz5", "ALL", "LEFT", "RIGHT", "TOP", "BOTTOM", "START", "END", "HORIZONTAL", "VERTICAL", "BLOCK_START", "BLOCK_END", "BLOCK", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum LogicalEdge {
    ALL { // from class: com.facebook.react.uimanager.style.LogicalEdge.ALL
        @Override // com.facebook.react.uimanager.style.LogicalEdge
        public int toSpacingType() {
            return 8;
        }
    },
    LEFT { // from class: com.facebook.react.uimanager.style.LogicalEdge.LEFT
        @Override // com.facebook.react.uimanager.style.LogicalEdge
        public int toSpacingType() {
            return 0;
        }
    },
    RIGHT { // from class: com.facebook.react.uimanager.style.LogicalEdge.RIGHT
        @Override // com.facebook.react.uimanager.style.LogicalEdge
        public int toSpacingType() {
            return 2;
        }
    },
    TOP { // from class: com.facebook.react.uimanager.style.LogicalEdge.TOP
        @Override // com.facebook.react.uimanager.style.LogicalEdge
        public int toSpacingType() {
            return 1;
        }
    },
    BOTTOM { // from class: com.facebook.react.uimanager.style.LogicalEdge.BOTTOM
        @Override // com.facebook.react.uimanager.style.LogicalEdge
        public int toSpacingType() {
            return 3;
        }
    },
    START { // from class: com.facebook.react.uimanager.style.LogicalEdge.START
        @Override // com.facebook.react.uimanager.style.LogicalEdge
        public int toSpacingType() {
            return 4;
        }
    },
    END { // from class: com.facebook.react.uimanager.style.LogicalEdge.END
        @Override // com.facebook.react.uimanager.style.LogicalEdge
        public int toSpacingType() {
            return 5;
        }
    },
    HORIZONTAL { // from class: com.facebook.react.uimanager.style.LogicalEdge.HORIZONTAL
        @Override // com.facebook.react.uimanager.style.LogicalEdge
        public int toSpacingType() {
            return 6;
        }
    },
    VERTICAL { // from class: com.facebook.react.uimanager.style.LogicalEdge.VERTICAL
        @Override // com.facebook.react.uimanager.style.LogicalEdge
        public int toSpacingType() {
            return 7;
        }
    },
    BLOCK_START { // from class: com.facebook.react.uimanager.style.LogicalEdge.BLOCK_START
        @Override // com.facebook.react.uimanager.style.LogicalEdge
        public int toSpacingType() {
            return 11;
        }
    },
    BLOCK_END { // from class: com.facebook.react.uimanager.style.LogicalEdge.BLOCK_END
        @Override // com.facebook.react.uimanager.style.LogicalEdge
        public int toSpacingType() {
            return 10;
        }
    },
    BLOCK { // from class: com.facebook.react.uimanager.style.LogicalEdge.BLOCK
        @Override // com.facebook.react.uimanager.style.LogicalEdge
        public int toSpacingType() {
            return 9;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

    @NotNull
    public static final lz5 Companion = new lz5();

    /* synthetic */ LogicalEdge(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public static final LogicalEdge fromSpacingType(int i2) {
        Companion.getClass();
        return lz5.a(i2);
    }

    @NotNull
    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public abstract int toSpacingType();
}
