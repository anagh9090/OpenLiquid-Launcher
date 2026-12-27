package com.google.android.gms.internal.ads;

import java.io.IOException;

/* renamed from: com.google.android.gms.internal.ads.ua, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1303ua extends IOException {

    /* renamed from: k, reason: collision with root package name */
    public final boolean f14784k;

    /* renamed from: l, reason: collision with root package name */
    public final int f14785l;

    public C1303ua(String str, RuntimeException runtimeException, boolean z5, int i6) {
        super(str, runtimeException);
        this.f14784k = z5;
        this.f14785l = i6;
    }

    public static C1303ua a(RuntimeException runtimeException, String str) {
        return new C1303ua(str, runtimeException, true, 1);
    }

    public static C1303ua b(String str) {
        return new C1303ua(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder();
        sb.append(message);
        sb.append("{contentIsMalformed=");
        sb.append(this.f14784k);
        sb.append(", dataType=");
        return Up.p(sb, this.f14785l, "}");
    }
}
