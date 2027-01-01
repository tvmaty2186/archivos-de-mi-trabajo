package com.google.firebase.components;

import defpackage.bk1;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class DependencyCycleException extends DependencyException {
    private final List<bk1> componentsInCycle;

    public DependencyCycleException(List<bk1> list) {
        super("Dependency cycle detected: " + Arrays.toString(list.toArray()));
        this.componentsInCycle = list;
    }

    public List<bk1> getComponentsInCycle() {
        return this.componentsInCycle;
    }
}
