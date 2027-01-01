package com.facebook.react.animated;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"com/facebook/react/animated/InterpolationAnimatedNode$OutputType", "", "Lcom/facebook/react/animated/InterpolationAnimatedNode$OutputType;", "Number", "Color", "String", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class InterpolationAnimatedNode$OutputType {
    public static final InterpolationAnimatedNode$OutputType Color;
    public static final InterpolationAnimatedNode$OutputType Number;
    public static final InterpolationAnimatedNode$OutputType String;
    public static final /* synthetic */ InterpolationAnimatedNode$OutputType[] a;
    public static final /* synthetic */ EnumEntries b;

    static {
        InterpolationAnimatedNode$OutputType interpolationAnimatedNode$OutputType = new InterpolationAnimatedNode$OutputType("Number", 0);
        Number = interpolationAnimatedNode$OutputType;
        InterpolationAnimatedNode$OutputType interpolationAnimatedNode$OutputType2 = new InterpolationAnimatedNode$OutputType("Color", 1);
        Color = interpolationAnimatedNode$OutputType2;
        InterpolationAnimatedNode$OutputType interpolationAnimatedNode$OutputType3 = new InterpolationAnimatedNode$OutputType("String", 2);
        String = interpolationAnimatedNode$OutputType3;
        InterpolationAnimatedNode$OutputType[] interpolationAnimatedNode$OutputTypeArr = {interpolationAnimatedNode$OutputType, interpolationAnimatedNode$OutputType2, interpolationAnimatedNode$OutputType3};
        a = interpolationAnimatedNode$OutputTypeArr;
        b = kotlin.enums.a.a(interpolationAnimatedNode$OutputTypeArr);
    }

    @NotNull
    public static EnumEntries getEntries() {
        return b;
    }

    public static InterpolationAnimatedNode$OutputType valueOf(String str) {
        return (InterpolationAnimatedNode$OutputType) Enum.valueOf(InterpolationAnimatedNode$OutputType.class, str);
    }

    public static InterpolationAnimatedNode$OutputType[] values() {
        return (InterpolationAnimatedNode$OutputType[]) a.clone();
    }
}
