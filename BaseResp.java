package com.newleaf.app.android.victor.base;

import defpackage.ij6;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class BaseResp<T> implements Serializable {
    public int code;
    public T data;
    public String msg;
    public int server_time;

    public int getCode() {
        return this.code;
    }

    public T getData() {
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getServerTime() {
        return this.server_time;
    }

    public boolean isResponceOk() {
        return this.code == 0 && this.data != null;
    }

    public boolean isSuccess() {
        return this.code == 0;
    }

    public void setCode(int i2) {
        this.code = i2;
    }

    public void setData(T t) {
        this.data = t;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setServerTime(int i2) {
        this.server_time = i2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BaseResp{server_time=");
        sb.append(this.server_time);
        sb.append(",code=");
        sb.append(this.code);
        sb.append(",msg=");
        return ij6.i('}', this.msg, sb);
    }
}
