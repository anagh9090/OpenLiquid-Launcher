package com.google.android.gms.internal.ads;

import java.io.IOException;
import y1.C2250b;

/* loaded from: classes.dex */
public final class W4 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f10775k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ X4 f10776l;

    public /* synthetic */ W4(X4 x42, int i6) {
        this.f10775k = i6;
        this.f10776l = x42;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10775k) {
            case 0:
                X4 x42 = this.f10776l;
                try {
                    if (x42.f10903f == null && x42.f10905i) {
                        C2250b c2250b = new C2250b(x42.f10899a, 30000L, false);
                        c2250b.d(true);
                        x42.f10903f = c2250b;
                        return;
                    }
                    return;
                } catch (T1.g | T1.h | IOException unused) {
                    x42.f10903f = null;
                    return;
                }
            default:
                AbstractC1293u7.a(this.f10776l.f10899a);
                return;
        }
    }
}
