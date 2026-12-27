package com.google.android.gms.internal.ads;

import android.os.IBinder;

/* renamed from: com.google.android.gms.internal.ads.kt, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0883kt {

    /* renamed from: a, reason: collision with root package name */
    public IBinder f12847a;

    /* renamed from: b, reason: collision with root package name */
    public String f12848b;

    /* renamed from: c, reason: collision with root package name */
    public int f12849c;

    /* renamed from: d, reason: collision with root package name */
    public float f12850d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public String f12851f;
    public byte g;

    public final C0927lt a() {
        IBinder iBinder;
        if (this.g == 31 && (iBinder = this.f12847a) != null) {
            return new C0927lt(iBinder, this.f12848b, this.f12849c, this.f12850d, this.e, this.f12851f);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f12847a == null) {
            sb.append(" windowToken");
        }
        if ((this.g & 1) == 0) {
            sb.append(" layoutGravity");
        }
        if ((this.g & 2) == 0) {
            sb.append(" layoutVerticalMargin");
        }
        if ((this.g & 4) == 0) {
            sb.append(" displayMode");
        }
        if ((this.g & 8) == 0) {
            sb.append(" triggerMode");
        }
        if ((this.g & 16) == 0) {
            sb.append(" windowWidthPx");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }
}
