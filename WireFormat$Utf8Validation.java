package com.explorestack.protobuf;

import defpackage.eub;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
enum WireFormat$Utf8Validation {
    LOOSE { // from class: com.explorestack.protobuf.WireFormat$Utf8Validation.1
        @Override // com.explorestack.protobuf.WireFormat$Utf8Validation
        public Object readString(j jVar) throws IOException {
            return jVar.D();
        }
    },
    STRICT { // from class: com.explorestack.protobuf.WireFormat$Utf8Validation.2
        @Override // com.explorestack.protobuf.WireFormat$Utf8Validation
        public Object readString(j jVar) throws IOException {
            return jVar.E();
        }
    },
    LAZY { // from class: com.explorestack.protobuf.WireFormat$Utf8Validation.3
        @Override // com.explorestack.protobuf.WireFormat$Utf8Validation
        public Object readString(j jVar) throws IOException {
            return jVar.m();
        }
    };

    WireFormat$Utf8Validation(eub eubVar) {
    }

    public abstract Object readString(j jVar) throws IOException;
}
