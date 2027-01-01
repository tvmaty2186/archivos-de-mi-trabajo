package com.google.android.gms.common.data;

import androidx.annotation.NonNull;
import io.bidmachine.iab.vast.VastUrlProcessorRegistry$a;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class FreezableUtils {
    @NonNull
    public static <T, E extends Freezable<T>> ArrayList<T> freeze(@NonNull ArrayList<E> arrayList) {
        VastUrlProcessorRegistry$a vastUrlProcessorRegistry$a = (ArrayList<T>) new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            vastUrlProcessorRegistry$a.add(arrayList.get(i2).freeze());
        }
        return vastUrlProcessorRegistry$a;
    }

    @NonNull
    public static <T, E extends Freezable<T>> ArrayList<T> freezeIterable(@NonNull Iterable<E> iterable) {
        VastUrlProcessorRegistry$a vastUrlProcessorRegistry$a = (ArrayList<T>) new ArrayList();
        Iterator<E> it = iterable.iterator();
        while (it.hasNext()) {
            vastUrlProcessorRegistry$a.add(it.next().freeze());
        }
        return vastUrlProcessorRegistry$a;
    }

    @NonNull
    public static <T, E extends Freezable<T>> ArrayList<T> freeze(@NonNull E[] eArr) {
        VastUrlProcessorRegistry$a vastUrlProcessorRegistry$a = (ArrayList<T>) new ArrayList(eArr.length);
        for (E e : eArr) {
            vastUrlProcessorRegistry$a.add(e.freeze());
        }
        return vastUrlProcessorRegistry$a;
    }
}
