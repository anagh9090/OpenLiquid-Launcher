package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import android.text.TextUtils;

/* loaded from: classes.dex */
public final class PC extends AbstractC0320La {

    /* renamed from: m, reason: collision with root package name */
    public final int f9696m;

    /* renamed from: n, reason: collision with root package name */
    public final String f9697n;

    /* renamed from: o, reason: collision with root package name */
    public final int f9698o;

    /* renamed from: p, reason: collision with root package name */
    public final A0 f9699p;

    /* renamed from: q, reason: collision with root package name */
    public final int f9700q;

    /* renamed from: r, reason: collision with root package name */
    public final C1389wF f9701r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f9702s;

    static {
        Integer.toString(1001, 36);
        Integer.toString(1002, 36);
        Integer.toString(1003, 36);
        Integer.toString(1004, 36);
        Integer.toString(1005, 36);
        Integer.toString(1006, 36);
    }

    public PC(int i6, Exception exc, int i7) {
        this(i6, exc, i7, null, -1, null, 4, false);
    }

    public final PC a(C1389wF c1389wF) {
        String message = getMessage();
        int i6 = AbstractC1230sp.f14158a;
        return new PC(message, getCause(), this.f9166k, this.f9696m, this.f9697n, this.f9698o, this.f9699p, this.f9700q, c1389wF, this.f9167l, this.f9702s);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PC(int i6, Exception exc, int i7, String str, int i8, A0 a02, int i9, boolean z5) {
        this(TextUtils.isEmpty(null) ? r0 : r0.concat(": null"), exc, i7, i6, r5, r6, a02, i9, null, SystemClock.elapsedRealtime(), z5);
        String str2;
        int i10;
        String str3;
        String str4;
        if (i6 == 0) {
            str2 = str;
            i10 = i8;
            str3 = "Source error";
        } else if (i6 != 1) {
            str3 = "Unexpected runtime error";
            str2 = str;
            i10 = i8;
        } else {
            String valueOf = String.valueOf(a02);
            int i11 = AbstractC1230sp.f14158a;
            if (i9 == 0) {
                str4 = "NO";
            } else if (i9 == 1) {
                str4 = "NO_UNSUPPORTED_TYPE";
            } else if (i9 == 2) {
                str4 = "NO_UNSUPPORTED_DRM";
            } else if (i9 == 3) {
                str4 = "NO_EXCEEDS_CAPABILITIES";
            } else {
                if (i9 != 4) {
                    throw new IllegalStateException();
                }
                str4 = "YES";
            }
            StringBuilder sb = new StringBuilder();
            str2 = str;
            sb.append(str2);
            sb.append(" error, index=");
            i10 = i8;
            sb.append(i10);
            sb.append(", format=");
            sb.append(valueOf);
            str3 = Up.q(sb, ", format_supported=", str4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PC(String str, Throwable th, int i6, int i7, String str2, int i8, A0 a02, int i9, C1389wF c1389wF, long j6, boolean z5) {
        super(str, th, i6, j6);
        boolean z6;
        if (z5) {
            if (i7 != 1) {
                z6 = false;
                K.M(z6);
                K.M(th != null);
                this.f9696m = i7;
                this.f9697n = str2;
                this.f9698o = i8;
                this.f9699p = a02;
                this.f9700q = i9;
                this.f9701r = c1389wF;
                this.f9702s = z5;
            }
            i7 = 1;
        }
        z6 = true;
        K.M(z6);
        K.M(th != null);
        this.f9696m = i7;
        this.f9697n = str2;
        this.f9698o = i8;
        this.f9699p = a02;
        this.f9700q = i9;
        this.f9701r = c1389wF;
        this.f9702s = z5;
    }
}
