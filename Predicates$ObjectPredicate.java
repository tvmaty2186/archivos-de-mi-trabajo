package com.google.common.base;

import defpackage.k48;
import defpackage.n48;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
enum Predicates$ObjectPredicate implements k48 {
    ALWAYS_TRUE { // from class: com.google.common.base.Predicates$ObjectPredicate.1
        @Override // com.google.common.base.Predicates$ObjectPredicate, defpackage.k48
        public boolean apply(Object obj) {
            return true;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Predicates.alwaysTrue()";
        }
    },
    ALWAYS_FALSE { // from class: com.google.common.base.Predicates$ObjectPredicate.2
        @Override // com.google.common.base.Predicates$ObjectPredicate, defpackage.k48
        public boolean apply(Object obj) {
            return false;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Predicates.alwaysFalse()";
        }
    },
    IS_NULL { // from class: com.google.common.base.Predicates$ObjectPredicate.3
        @Override // com.google.common.base.Predicates$ObjectPredicate, defpackage.k48
        public boolean apply(Object obj) {
            return obj == null;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Predicates.isNull()";
        }
    },
    NOT_NULL { // from class: com.google.common.base.Predicates$ObjectPredicate.4
        @Override // com.google.common.base.Predicates$ObjectPredicate, defpackage.k48
        public boolean apply(Object obj) {
            return obj != null;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Predicates.notNull()";
        }
    };

    Predicates$ObjectPredicate(n48 n48Var) {
    }

    @Override // defpackage.k48
    public abstract /* synthetic */ boolean apply(Object obj);

    public <T> k48 withNarrowedType() {
        return this;
    }
}
