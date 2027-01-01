package com.google.auto.common;

import com.google.common.base.Optional;
import com.google.common.collect.c2;
import defpackage.ia3;
import java.lang.ref.WeakReference;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import javax.lang.model.element.Element;
import javax.lang.model.element.ElementKind;
import javax.lang.model.element.Modifier;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public enum Visibility {
    PRIVATE,
    DEFAULT,
    PROTECTED,
    PUBLIC;

    private static final ElementKind MODULE;

    static {
        Map map;
        WeakHashMap weakHashMap = ia3.a;
        synchronized (weakHashMap) {
            Map map2 = (Map) weakHashMap.get(ElementKind.class);
            map = map2;
            if (map2 == null) {
                HashMap map3 = new HashMap();
                for (Enum r5 : EnumSet.allOf(ElementKind.class)) {
                    map3.put(r5.name(), new WeakReference(r5));
                }
                ia3.a.put(ElementKind.class, map3);
                map = map3;
            }
        }
        WeakReference weakReference = (WeakReference) map.get("MODULE");
        MODULE = (ElementKind) (weakReference == null ? Optional.absent() : Optional.fromNullable((Enum) ElementKind.class.cast(weakReference.get()))).orNull();
    }

    public static Visibility effectiveVisibilityOfElement(Element element) {
        element.getClass();
        Visibility visibility = PUBLIC;
        while (element != null) {
            visibility = (Visibility) c2.natural().min(visibility, ofElement(element));
            element = element.getEnclosingElement();
        }
        return visibility;
    }

    public static Visibility ofElement(Element element) {
        element.getClass();
        if (element.getKind().equals(ElementKind.PACKAGE) || element.getKind().equals(MODULE)) {
            return PUBLIC;
        }
        Set modifiers = element.getModifiers();
        if (modifiers.contains(Modifier.PRIVATE)) {
            return PRIVATE;
        }
        if (modifiers.contains(Modifier.PROTECTED)) {
            return PROTECTED;
        }
        return modifiers.contains(Modifier.PUBLIC) ? PUBLIC : DEFAULT;
    }
}
