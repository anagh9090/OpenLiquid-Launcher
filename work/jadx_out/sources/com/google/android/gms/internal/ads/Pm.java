package com.google.android.gms.internal.ads;

import android.app.Activity;

/* loaded from: classes.dex */
public final class Pm {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f9770a;

    /* renamed from: b, reason: collision with root package name */
    public final D1.b f9771b;

    /* renamed from: c, reason: collision with root package name */
    public final String f9772c;

    /* renamed from: d, reason: collision with root package name */
    public final String f9773d;

    public Pm(Activity activity, D1.b bVar, String str, String str2) {
        this.f9770a = activity;
        this.f9771b = bVar;
        this.f9772c = str;
        this.f9773d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Pm) {
            Pm pm = (Pm) obj;
            if (this.f9770a.equals(pm.f9770a)) {
                D1.b bVar = pm.f9771b;
                D1.b bVar2 = this.f9771b;
                if (bVar2 != null ? bVar2.equals(bVar) : bVar == null) {
                    String str = pm.f9772c;
                    String str2 = this.f9772c;
                    if (str2 != null ? str2.equals(str) : str == null) {
                        String str3 = pm.f9773d;
                        String str4 = this.f9773d;
                        if (str4 != null ? str4.equals(str3) : str3 == null) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3 = this.f9770a.hashCode() ^ 1000003;
        int i6 = 0;
        D1.b bVar = this.f9771b;
        if (bVar == null) {
            hashCode = 0;
        } else {
            hashCode = bVar.hashCode();
        }
        int i7 = ((hashCode3 * 1000003) ^ hashCode) * 1000003;
        String str = this.f9772c;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i8 = (i7 ^ hashCode2) * 1000003;
        String str2 = this.f9773d;
        if (str2 != null) {
            i6 = str2.hashCode();
        }
        return i8 ^ i6;
    }

    public final String toString() {
        String obj = this.f9770a.toString();
        String valueOf = String.valueOf(this.f9771b);
        StringBuilder sb = new StringBuilder("OfflineUtilsParams{activity=");
        sb.append(obj);
        sb.append(", adOverlay=");
        sb.append(valueOf);
        sb.append(", gwsQueryId=");
        sb.append(this.f9772c);
        sb.append(", uri=");
        return Up.q(sb, this.f9773d, "}");
    }
}
