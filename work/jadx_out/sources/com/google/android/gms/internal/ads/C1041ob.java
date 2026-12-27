package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.text.TextUtils;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.ob, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1041ob extends C0339Ob {

    /* renamed from: o, reason: collision with root package name */
    public final Map f13373o;

    /* renamed from: p, reason: collision with root package name */
    public final Activity f13374p;

    /* renamed from: q, reason: collision with root package name */
    public final String f13375q;

    /* renamed from: r, reason: collision with root package name */
    public final long f13376r;

    /* renamed from: s, reason: collision with root package name */
    public final long f13377s;

    /* renamed from: t, reason: collision with root package name */
    public final String f13378t;

    /* renamed from: u, reason: collision with root package name */
    public final String f13379u;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1041ob(InterfaceC0306Ie interfaceC0306Ie, Map map) {
        super(8, interfaceC0306Ie, "createCalendarEvent");
        long j6;
        String str;
        this.f13373o = map;
        this.f13374p = interfaceC0306Ie.d();
        this.f13375q = t("description");
        this.f13378t = t("summary");
        String str2 = (String) map.get("start_ticks");
        long j7 = -1;
        if (str2 != null) {
            try {
                j6 = Long.parseLong(str2);
            } catch (NumberFormatException unused) {
                j6 = -1;
            }
            this.f13376r = j6;
            str = (String) this.f13373o.get("end_ticks");
            if (str != null) {
                try {
                    j7 = Long.parseLong(str);
                } catch (NumberFormatException unused2) {
                }
            }
            this.f13377s = j7;
            this.f13379u = t("location");
        }
        j6 = -1;
        this.f13376r = j6;
        str = (String) this.f13373o.get("end_ticks");
        if (str != null) {
        }
        this.f13377s = j7;
        this.f13379u = t("location");
    }

    public final String t(String str) {
        Map map = this.f13373o;
        if (TextUtils.isEmpty((CharSequence) map.get(str))) {
            return "";
        }
        return (String) map.get(str);
    }
}
