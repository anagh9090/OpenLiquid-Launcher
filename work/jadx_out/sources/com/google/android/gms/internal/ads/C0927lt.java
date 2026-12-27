package com.google.android.gms.internal.ads;

import android.os.IBinder;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.lt, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0927lt {

    /* renamed from: a, reason: collision with root package name */
    public final IBinder f13041a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13042b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13043c;

    /* renamed from: d, reason: collision with root package name */
    public final float f13044d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final String f13045f;

    public C0927lt(IBinder iBinder, String str, int i6, float f6, int i7, String str2) {
        this.f13041a = iBinder;
        this.f13042b = str;
        this.f13043c = i6;
        this.f13044d = f6;
        this.e = i7;
        this.f13045f = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0927lt) {
            C0927lt c0927lt = (C0927lt) obj;
            if (this.f13041a.equals(c0927lt.f13041a)) {
                String str = c0927lt.f13042b;
                String str2 = this.f13042b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.f13043c == c0927lt.f13043c && Float.floatToIntBits(this.f13044d) == Float.floatToIntBits(c0927lt.f13044d) && this.e == c0927lt.e) {
                        String str3 = c0927lt.f13045f;
                        String str4 = this.f13045f;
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
        int hashCode2 = this.f13041a.hashCode() ^ 1000003;
        int i6 = 0;
        String str = this.f13042b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int floatToIntBits = (((((hashCode2 * 1000003) ^ hashCode) * 1000003) ^ this.f13043c) * 1000003) ^ Float.floatToIntBits(this.f13044d);
        String str2 = this.f13045f;
        if (str2 != null) {
            i6 = str2.hashCode();
        }
        return ((((floatToIntBits * 1525764945) ^ this.e) * (-721379959)) ^ i6) * 1000003;
    }

    public final String toString() {
        StringBuilder p5 = AbstractC1854a.p("OverlayDisplayShowRequest{windowToken=", this.f13041a.toString(), ", appId=");
        p5.append(this.f13042b);
        p5.append(", layoutGravity=");
        p5.append(this.f13043c);
        p5.append(", layoutVerticalMargin=");
        p5.append(this.f13044d);
        p5.append(", displayMode=0, triggerMode=0, sessionToken=null, windowWidthPx=");
        p5.append(this.e);
        p5.append(", deeplinkUrl=null, adFieldEnifd=");
        return Up.q(p5, this.f13045f, ", thirdPartyAuthCallerId=null}");
    }
}
