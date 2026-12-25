package com.bigbee.bean.request;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class EventNameValueBean implements Serializable {
    private String name;
    private Object value;

    public static /* synthetic */ EventNameValueBean copy$default(EventNameValueBean eventNameValueBean, String str, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = eventNameValueBean.name;
        }
        if ((i & 2) != 0) {
            obj = eventNameValueBean.value;
        }
        return eventNameValueBean.copy(str, obj);
    }

    public final String component1() {
        return this.name;
    }

    public final Object component2() {
        return this.value;
    }

    public final EventNameValueBean copy(String str, Object obj) {
        k.f(str, "name");
        k.f(obj, "value");
        return new EventNameValueBean(str, obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EventNameValueBean)) {
            return false;
        }
        EventNameValueBean eventNameValueBean = (EventNameValueBean) obj;
        return k.a(this.name, eventNameValueBean.name) && k.a(this.value, eventNameValueBean.value);
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.value.hashCode();
    }

    public String toString() {
        return "EventNameValueBean(name=" + this.name + ", value=" + this.value + ')';
    }

    public EventNameValueBean(String str, Object obj) {
        k.f(str, "name");
        k.f(obj, "value");
        this.name = str;
        this.value = obj;
    }

    public final String getName() {
        return this.name;
    }

    public final Object getValue() {
        return this.value;
    }

    public final void setName(String str) {
        k.f(str, "<set-?>");
        this.name = str;
    }

    public final void setValue(Object obj) {
        k.f(obj, "<set-?>");
        this.value = obj;
    }
}
