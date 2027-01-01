package com.alibaba.sdk.android.oss.model;

import android.net.Uri;
import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import defpackage.zg0;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ResumableUploadRequest extends MultipartUploadRequest {
    private Boolean deleteUploadOnCancelling;
    private String recordDirectory;

    public ResumableUploadRequest(String str, String str2, String str3, ObjectMetadata objectMetadata, String str4) {
        super(str, str2, str3, objectMetadata);
        this.deleteUploadOnCancelling = Boolean.TRUE;
        setRecordDirectory(str4);
    }

    public Boolean deleteUploadOnCancelling() {
        return this.deleteUploadOnCancelling;
    }

    public String getRecordDirectory() {
        return this.recordDirectory;
    }

    public void setDeleteUploadOnCancelling(Boolean bool) {
        this.deleteUploadOnCancelling = bool;
    }

    public void setRecordDirectory(String str) {
        if (!OSSUtils.isEmptyString(str)) {
            File file = new File(str);
            if (!file.exists() || !file.isDirectory()) {
                zg0.p("Record directory must exist, and it should be a directory!");
                return;
            }
        }
        this.recordDirectory = str;
    }

    public ResumableUploadRequest(String str, String str2, String str3, ObjectMetadata objectMetadata) {
        this(str, str2, str3, objectMetadata, (String) null);
    }

    public ResumableUploadRequest(String str, String str2, String str3, String str4) {
        this(str, str2, str3, (ObjectMetadata) null, str4);
    }

    public ResumableUploadRequest(String str, String str2, String str3) {
        this(str, str2, str3, (ObjectMetadata) null, (String) null);
    }

    public ResumableUploadRequest(String str, String str2, Uri uri) {
        this(str, str2, uri, (ObjectMetadata) null, (String) null);
    }

    public ResumableUploadRequest(String str, String str2, Uri uri, ObjectMetadata objectMetadata) {
        this(str, str2, uri, objectMetadata, (String) null);
    }

    public ResumableUploadRequest(String str, String str2, Uri uri, String str3) {
        this(str, str2, uri, (ObjectMetadata) null, str3);
    }

    public ResumableUploadRequest(String str, String str2, Uri uri, ObjectMetadata objectMetadata, String str3) {
        super(str, str2, uri, objectMetadata);
        this.deleteUploadOnCancelling = Boolean.TRUE;
        setRecordDirectory(str3);
    }
}
