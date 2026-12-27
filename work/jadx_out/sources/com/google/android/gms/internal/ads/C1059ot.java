package com.google.android.gms.internal.ads;

import java.io.IOException;

/* renamed from: com.google.android.gms.internal.ads.ot, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1059ot extends IOException {

    /* renamed from: k, reason: collision with root package name */
    public final int f13475k;

    public C1059ot() {
        this.f13475k = 2008;
    }

    public C1059ot(String str, int i6) {
        super(str);
        this.f13475k = i6;
    }

    public C1059ot(String str, Exception exc, int i6) {
        super(str, exc);
        this.f13475k = i6;
    }

    public C1059ot(int i6, Exception exc) {
        super(exc);
        this.f13475k = i6;
    }
}
